package eist;

import java.util.*;

public class AccessControlList {
    private Map<String, Set<String>> accessControlMap;


    public AccessControlList() {
        accessControlMap = new HashMap<>();
    }

    //TODO: fill accessControlMap instance with the given user and permission information.
    public void grantAccess(String user, String permission) {
//        Set<String> permissions = new HashSet<>();
//        if (user.equals("SalesManager")) {
//            if (permission.equals("Add") || permission.equals("Sell") || permission.equals("Check")) {
//                permissions.add(permission);
//                accessControlMap.putIfAbsent(user, permissions);
//            }
//        } else if (user.equals("SalesIntern")) {
//            if (permission.equals("Add") || permission.equals("Check")) {
//                permissions.add(permission);
//                accessControlMap.putIfAbsent(user, permissions);
//            }
//        } else if (user.equals("MarketingManager")) {
//            if (permission.equals("Check")) {
//                permissions.add(permission);
//                accessControlMap.putIfAbsent(user, permissions);
//            }
//        }
        if (accessControlMap.containsKey(user)) {
            accessControlMap.get(user).add(permission);
        } else {
            Set<String> permissions = new HashSet<>();
            permissions.add(permission);
            accessControlMap.put(user, permissions);
        }
    }

    //TODO: check if accessControlMap instance has given user and permission. Return result in a boolean.
    public boolean hasAccess(String user, String permission) {
//        if (user.equals("SalesManager")) {
//            if (permission.equals("Add") || permission.equals("Sell") || permission.equals("Check")) {
//                return true;
//            }
//        } else if (user.equals("SalesIntern")) {
//            if (permission.equals("Add") || permission.equals("Check")) {
//                return true;
//            }
//        } else if (user.equals("MarketingManager")) {
//            if (permission.equals("Check")) {
//                return true;
//            }
//        }
//        return false;
        if (accessControlMap.containsKey(user)) {
            Set<String> permissions = accessControlMap.get(user);
            return permissions.contains(permission);
        }
        return false;
    }

    @Override
    public String toString() {
        return accessControlMap.toString();
    }

    public Map<String, Set<String>> getAccessControlMap() {
        return accessControlMap;
    }

    public void setAccessControlMap(Map<String, Set<String>> accessControlMap) {
        this.accessControlMap = accessControlMap;
    }
}