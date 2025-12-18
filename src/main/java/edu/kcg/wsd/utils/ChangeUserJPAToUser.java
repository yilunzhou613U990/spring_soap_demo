package edu.kcg.wsd.utils;

import edu.kcg.wsd.models.User;

public class ChangeUserJPAToUser {
    public static User changeUserJPAToUser(
            edu.kcg.wsd.pojo.UserJPA userJPA) {
        if (userJPA == null) {
            return null;
        }

        User user = new User();
        user.setUserId(userJPA.getUserId());
        user.setName(userJPA.getName());
        user.setBirthday(userJPA.getBirthday());
        user.setOccupation(userJPA.getOccupation());

        return user;
    }
}
