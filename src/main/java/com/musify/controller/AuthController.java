package com.musify.controller;

import com.musify.dto.AdminRegisterRequest;
import com.musify.dto.AuthRequest;
import com.musify.dto.AuthResponse;
import com.musify.dto.RegisterRequest;
import com.musify.dto.UserResponse;
import com.musify.model.User;
import com.musify.services.UserService;
import com.musify.services.implementation.AppUserDetailService;
import com.musify.util.AppConstant;
import com.musify.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(AppConstant.API_AUTH)
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final AppUserDetailService appUserDetailService;
    private final JwtUtil jwtUtil;

    @PostMapping(AppConstant.LOGIN)
    public ResponseEntity<?> getLogin(@RequestBody AuthRequest authRequest){
        try{
            //Authenticate the User.
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    authRequest.getUserEmail(), authRequest.getUserPassword()
            ));

            //Load User Details.
            UserDetails userDetails = appUserDetailService
                    .loadUserByUsername(authRequest.getUserEmail());
            User existingUser = userService.findByEmail(authRequest.getUserEmail());

            //Generate JWT Token.
            String verificationToken = jwtUtil.generateToken(userDetails, existingUser.getRole().name());
            return ResponseEntity.status(HttpStatus.OK)
                    .body(AuthResponse
                            .success(verificationToken,
                                    authRequest.getUserEmail(),
                                    existingUser.getRole().name()));
        }
        catch (BadCredentialsException exception){
            return ResponseEntity.badRequest()
                    .body("Please try again !!" + exception.getMessage());
        }
        catch (Exception exception){
            return ResponseEntity.internalServerError()
                    .body("Something went wrong !!" + exception.getMessage());
        }
    }


    @PostMapping(AppConstant.ADMIN_REGISTER)
    public ResponseEntity<?> getAdminRegister(@RequestBody AdminRegisterRequest request){
        try{
            UserResponse newAdmin = userService.addAdminUser(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Admin created successfully :- " + newAdmin);
        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong !!");
        }
    }

    @PostMapping(AppConstant.REGISTER)
    public ResponseEntity<?> getRegister(@RequestBody RegisterRequest registerRequest){
        try{
            UserResponse newUser = userService.addUser(registerRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User create successfully :- " + newUser);
        } catch (RuntimeException exception) {
            return ResponseEntity.badRequest()
                    .body(exception.getMessage());
        }
        catch (Exception exception){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong !!");
        }
    }
}
