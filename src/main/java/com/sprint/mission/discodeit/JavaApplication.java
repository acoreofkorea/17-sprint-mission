package com.sprint.mission.discodeit;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.ChannelType;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.service.ChannelService;
import com.sprint.mission.discodeit.service.UserService;
import com.sprint.mission.discodeit.service.jcf.JCFChannelService;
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

        ChannelService channelService = new JCFChannelService();

        Channel notice = channelService.create(
                ChannelType.PUBLIC, "공지", "공지 채널입니다."
        );

        Channel memo = channelService.create(
                ChannelType.PRIVATE, "메모", "비공개 채널입니다."
        );

        Channel foundChannel = channelService.find(notice.getId());

        System.out.println(foundChannel.getId());
        System.out.println(foundChannel.getName());
        System.out.println(foundChannel.getDescription());

        channelService.create(ChannelType.PUBLIC, "자기소개", "자기소개 채널입니다.");

        System.out.println("전체 채널 수: " + channelService.findAll().size());

        channelService.update(notice.getId(), "장기자랑", "장기자랑 채널입니다.");

        System.out.println("수정 후 채널: " + channelService.find(notice.getId()).getName());

        channelService.delete(notice.getId());

        System.out.println("삭제 후 채널 수: " + channelService.findAll().size());

        try {
            channelService.find(notice.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("삭제 확인: " + e.getMessage());
        }
    }
}
