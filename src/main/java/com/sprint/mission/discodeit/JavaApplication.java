package com.sprint.mission.discodeit;

import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.service.UserService;
import com.sprint.mission.discodeit.service.jcf.JCFUserService;

public class JavaApplication {
    public static void main(String[] args) {

        UserService userService = new JCFUserService();

        User woody = userService.create("woody", "woody@codeit.com", "woody1234");

        User foundUser = userService.find(woody.getId());

        System.out.println(foundUser.getId());
        System.out.println(foundUser.getUsername());
        System.out.println(foundUser.getEmail());
        System.out.println(woody.getId().equals(foundUser.getId()));

        userService.create("buzz", "buzz@codeit.com", "buzz1234");

        System.out.println("전체 사용자 수: " + userService.findAll().size());

        userService.update(woody.getId(), "woody2", "woody@codeit.com", "newpass");

        System.out.println("수정 후 이름: " + userService.find(woody.getId()).getUsername());

        userService.delete(woody.getId());

        System.out.println("삭제 후 사용자 수: " + userService.findAll().size());

        try {
            userService.find(woody.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("삭제 확인: " + e.getMessage());
        }
    }
}
