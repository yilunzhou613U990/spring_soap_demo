package edu.kcg.wsd.soap;

import edu.kcg.wsd.models.*;
import edu.kcg.wsd.pojo.UserJPA;
import edu.kcg.wsd.soap.UserService;
import edu.kcg.wsd.utils.ChangeUserJPAToUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class UserEndpoint {
    private static final String NAMESPACE_URI =
            "http://wsd.kcg.edu/users";

    @Autowired
    private UserService userService;


    @PayloadRoot(namespace = NAMESPACE_URI,
            localPart = "registerUserRequest")
    @ResponsePayload
    public RegisterUserResponse registerUser(
            @RequestPayload RegisterUserRequest request) {

        int userId = userService.registerUser(
                request.getName(),
                request.getBirthday(),
                request.getOccupation()
        );

        RegisterUserResponse response =
                new RegisterUserResponse();
        response.setUserId(userId);
        response.setMessage("User registered successfully");
        System.out.println(response.toString());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI,
            localPart = "getUserInfoRequest")
    @ResponsePayload
    public GetUserInfoResponse getUserInfo(
            @RequestPayload GetUserInfoRequest request) {

        UserJPA user = userService.getUserInfo(request.getUserId());

        GetUserInfoResponse response = new GetUserInfoResponse();
        if (user != null) {
            response.setUser(ChangeUserJPAToUser.changeUserJPAToUser(user));
        } else {
            // Handle not found - could throw SoapFaultException
            response.setUser(null);
        }
        return response;
    }


    @PayloadRoot(namespace = NAMESPACE_URI,
            localPart = "getAllUsersRequest")
    @ResponsePayload
    public GetAllUsersResponse getAllUsers(
            @RequestPayload GetAllUsersRequest request) {

        List<UserJPA> users = userService.getAllUsers();

        GetAllUsersResponse response = new GetAllUsersResponse();
        response.getUsers().addAll(users.stream().map(ChangeUserJPAToUser::changeUserJPAToUser).toList());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI,
            localPart = "deleteUserByIDRequest")
    @ResponsePayload
    public DeleteUserByIDResponse deleteUserById(
            @RequestPayload DeleteUserByIDRequest request) {
        DeleteUserByIDResponse response = new DeleteUserByIDResponse();
        if (userService.getUserInfo(request.getUserId()) != null) {
            userService.deleteUserByID(request.getUserId());
            response.setMessage("User deleted successfully");
            return response;
        } else {
            response.setMessage("User not found");
            return response;
        }
    }
}