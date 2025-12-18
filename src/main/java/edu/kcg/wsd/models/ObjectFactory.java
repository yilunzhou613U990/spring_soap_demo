//
// 此文件是由 Eclipse Implementation of JAXB v4.0.6 生成的
// 请访问 https://eclipse-ee4j.github.io/jaxb-ri 
// 在重新编译源模式时, 对此文件的所有修改都将丢失。
//


package edu.kcg.wsd.models;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the edu.kcg.wsd.models package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: edu.kcg.wsd.models
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RegisterUserRequest }
     * 
     * @return
     *     the new instance of {@link RegisterUserRequest }
     */
    public RegisterUserRequest createRegisterUserRequest() {
        return new RegisterUserRequest();
    }

    /**
     * Create an instance of {@link RegisterUserResponse }
     * 
     * @return
     *     the new instance of {@link RegisterUserResponse }
     */
    public RegisterUserResponse createRegisterUserResponse() {
        return new RegisterUserResponse();
    }

    /**
     * Create an instance of {@link GetUserInfoRequest }
     * 
     * @return
     *     the new instance of {@link GetUserInfoRequest }
     */
    public GetUserInfoRequest createGetUserInfoRequest() {
        return new GetUserInfoRequest();
    }

    /**
     * Create an instance of {@link GetUserInfoResponse }
     * 
     * @return
     *     the new instance of {@link GetUserInfoResponse }
     */
    public GetUserInfoResponse createGetUserInfoResponse() {
        return new GetUserInfoResponse();
    }

    /**
     * Create an instance of {@link User }
     * 
     * @return
     *     the new instance of {@link User }
     */
    public User createUser() {
        return new User();
    }

    /**
     * Create an instance of {@link GetAllUsersRequest }
     * 
     * @return
     *     the new instance of {@link GetAllUsersRequest }
     */
    public GetAllUsersRequest createGetAllUsersRequest() {
        return new GetAllUsersRequest();
    }

    /**
     * Create an instance of {@link GetAllUsersResponse }
     * 
     * @return
     *     the new instance of {@link GetAllUsersResponse }
     */
    public GetAllUsersResponse createGetAllUsersResponse() {
        return new GetAllUsersResponse();
    }

    /**
     * Create an instance of {@link DeleteUserByIDRequest }
     * 
     * @return
     *     the new instance of {@link DeleteUserByIDRequest }
     */
    public DeleteUserByIDRequest createDeleteUserByIDRequest() {
        return new DeleteUserByIDRequest();
    }

    /**
     * Create an instance of {@link DeleteUserByIDResponse }
     * 
     * @return
     *     the new instance of {@link DeleteUserByIDResponse }
     */
    public DeleteUserByIDResponse createDeleteUserByIDResponse() {
        return new DeleteUserByIDResponse();
    }

}
