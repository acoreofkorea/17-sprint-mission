package com.sprint.mission.discodeit;

import com.sprint.mission.discodeit.entity.Channel;
import com.sprint.mission.discodeit.entity.ChannelType;
import com.sprint.mission.discodeit.entity.Message;
import com.sprint.mission.discodeit.entity.User;
import com.sprint.mission.discodeit.service.ChannelService;
import com.sprint.mission.discodeit.service.MessageService;
import com.sprint.mission.discodeit.service.UserService;
import com.sprint.mission.discodeit.service.file.FileUserService;
import com.sprint.mission.discodeit.service.jcf.JCFChannelService;
import com.sprint.mission.discodeit.service.jcf.JCFMessageService;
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

        User buzz = userService.create("buzz", "buzz@codeit.com", "buzz1234");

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

        Channel notice = channelService.create(ChannelType.PUBLIC, "공지", "공지 채널입니다.");

        Channel memo = channelService.create(ChannelType.PRIVATE, "메모", "비공개 채널입니다.");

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

        MessageService messageService = new JCFMessageService();

        Message hello = messageService.create("Rice 투 美츄.", memo.getId(), buzz.getId());

        Message foundMessage = messageService.find(hello.getId());

        System.out.println(foundMessage.getId());
        System.out.println(foundMessage.getContent());
        System.out.println(hello.getId().equals(foundMessage.getId()));
        System.out.println(memo.getId().equals(foundMessage.getChannelId()));
        System.out.println(buzz.getId().equals(foundMessage.getAuthorId()));

        messageService.create("Nice to meet you.", memo.getId(), buzz.getId());

        System.out.println("전체 메시지 수: " + messageService.findAll().size());

        messageService.update(hello.getId(), "반갑습니다.");

        System.out.println("수정 후 메시지: " + messageService.find(hello.getId()).getContent());

        messageService.delete(hello.getId());

        System.out.println("삭제 후 메시지 수: " + messageService.findAll().size());

        try {
            messageService.find(hello.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("삭제 확인: " + e.getMessage());
        }

        fileUserServiceTest();
    }

    private static void fileUserServiceTest() {
        UserService userService = new FileUserService();

        System.out.printf("\n--- FileUserService Test ---\n");

        int beforeCount = userService.findAll().size();

        // 1. 등록
        User woody = userService.create("woody", "woody@codeit.com", "woody1234");

        System.out.println("생성된 사용자 ID: " + woody.getId());

        // 2. 단건 조회
        User foundUser = userService.find(woody.getId());

        System.out.println("조회된 사용자 이름: " + foundUser.getUsername());
        System.out.println("UUID 일치: " + woody.getId().equals(foundUser.getId()));

        // 3. 전체 조회
        System.out.println("등록 전 사용자 수: " + beforeCount);
        System.out.println("등록 후 사용자 수: " + userService.findAll().size());

        // 4. 수정
        userService.update(woody.getId(), "woody2", "woody@codeit.com", "newpass");

        // 5. 수정된 데이터 조회
        System.out.println("수정 후 이름: " + userService.find(woody.getId()).getUsername());

        // 6. 삭제
        userService.delete(woody.getId());

        System.out.println("삭제 후 사용자 수: " + userService.findAll().size());

        // 7. 삭제 여부 확인
        try {
            userService.find(woody.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("삭제 확인: " + e.getMessage());
        }
    }
}
