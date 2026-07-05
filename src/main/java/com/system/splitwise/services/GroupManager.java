package com.system.splitwise.services;

import com.system.splitwise.entities.Group;
import com.system.splitwise.entities.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class GroupManager {
    private Map<String, Group> groups;
    private Map<String, List<String>> userGroupMap;

    @Autowired
    private UserManager userManager;

    public GroupManager() {
        groups = new ConcurrentHashMap<>();
        userGroupMap = new ConcurrentHashMap<>();
    }

    public void addGroup(Group group) {
        groups.put(group.getGroupId(), group);
        for(String user: group.getMembers()) {
            userGroupMap.putIfAbsent(user, new java.util.ArrayList<>());
            userGroupMap.get(user).add(group.getGroupId());
        }
        log.info("Created group " + group.getGroupName());
    }


    public Group getGroup(String groupId) {
        if(groups.containsKey(groupId)) {
            return groups.get(groupId);
        }
        throw new RuntimeException("Group not found");
    }

    public List<String> getGroupsForUser(String userId) {
        if(userGroupMap.containsKey(userId)) {
            return  userGroupMap.get(userId);
        }
        throw new RuntimeException("User not found in any groups!");
    }
}
