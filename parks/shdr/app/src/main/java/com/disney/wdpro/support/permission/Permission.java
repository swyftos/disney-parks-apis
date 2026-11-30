package com.disney.wdpro.support.permission;

import android.content.Context;
import com.disney.wdpro.support.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class Permission {
    public static final String ACCESS_COARSE_LOCATION = "android.permission.ACCESS_COARSE_LOCATION";
    public static final String ACCESS_FINE_LOCATION = "android.permission.ACCESS_FINE_LOCATION";
    public static final String ADD_VOICEMAIL = "com.android.voicemail.permission.ADD_VOICEMAIL";
    public static final String CALL_PHONE = "android.permission.CALL_PHONE";
    public static final String CAMERA = "android.permission.CAMERA";
    public static final String GET_ACCOUNTS = "android.permission.GET_ACCOUNTS";
    public static final String NETWORK = "android.permission.INTERNET";
    public static final String POST_NOTIFICATIONS = "android.permission.POST_NOTIFICATIONS";
    public static final String PROCESS_OUTGOING_CALLS = "android.permission.PROCESS_OUTGOING_CALLS";
    public static final String READ_CALENDAR = "android.permission.READ_CALENDAR";
    public static final String READ_CALL_LOG = "android.permission.READ_CALL_LOG";
    public static final String READ_CONTACTS = "android.permission.READ_CONTACTS";
    public static final String READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE";
    public static final String READ_MEDIA_IMAGES = "android.permission.READ_MEDIA_IMAGES";
    public static final String READ_PHONE_STATE = "android.permission.READ_PHONE_STATE";
    public static final String READ_SMS = "android.permission.READ_SMS";
    public static final String RECEIVE_MMS = "android.permission.RECEIVE_MMS";
    public static final String RECEIVE_SMS = "android.permission.RECEIVE_SMS";
    public static final String RECEIVE_WAP_PUSH = "android.permission.RECEIVE_WAP_PUSH";
    public static final String RECORD_AUDIO = "android.permission.RECORD_AUDIO";
    public static final String SEND_SMS = "android.permission.SEND_SMS";
    public static final String USE_SIP = "android.permission.USE_SIP";
    public static final String WRITE_CALENDAR = "android.permission.WRITE_CALENDAR";
    public static final String WRITE_CALL_LOG = "android.permission.WRITE_CALL_LOG";
    public static final String WRITE_CONTACTS = "android.permission.WRITE_CONTACTS";
    public static final String WRITE_EXTERNAL_STORAGE = "android.permission.WRITE_EXTERNAL_STORAGE";

    public static final class Group {
        public static final String[] CALENDAR = {Permission.READ_CALENDAR, Permission.WRITE_CALENDAR};
        public static final String[] CAMERA = {Permission.CAMERA};
        public static final String[] CONTACTS = {Permission.READ_CONTACTS, Permission.WRITE_CONTACTS, Permission.GET_ACCOUNTS};
        public static final String[] LOCATION = {"android.permission.ACCESS_FINE_LOCATION", Permission.ACCESS_COARSE_LOCATION};
        public static final String[] RUNTIMELOCATION = {"android.permission.ACCESS_FINE_LOCATION", Permission.ACCESS_COARSE_LOCATION};
        public static final String[] MICROPHONE = {Permission.RECORD_AUDIO};
        public static final String[] PHONE = {Permission.READ_PHONE_STATE, Permission.CALL_PHONE, Permission.READ_CALL_LOG, Permission.WRITE_CALL_LOG, Permission.ADD_VOICEMAIL, Permission.USE_SIP, Permission.PROCESS_OUTGOING_CALLS};
        public static final String[] SMS = {Permission.SEND_SMS, Permission.RECEIVE_SMS, Permission.READ_SMS, Permission.RECEIVE_WAP_PUSH, Permission.RECEIVE_MMS};
        public static final String[] STORAGE = {Permission.READ_EXTERNAL_STORAGE, "android.permission.WRITE_EXTERNAL_STORAGE"};
        public static final String[] IMAGE = {Permission.READ_MEDIA_IMAGES};
    }

    public enum Permissions {
        PERMISSION_READ_CALENDAR(Permission.READ_CALENDAR, R.string.permission_name_calendar),
        PERMISSION_WRITE_CALENDAR(Permission.WRITE_CALENDAR, R.string.permission_name_calendar),
        PERMISSION_CAMERA(Permission.CAMERA, R.string.permission_name_camera),
        PERMISSION_READ_CONTACTS(Permission.READ_CONTACTS, R.string.permission_name_contacts),
        PERMISSION_WRITE_CONTACTS(Permission.WRITE_CONTACTS, R.string.permission_name_contacts),
        PERMISSION_GET_ACCOUNTS(Permission.GET_ACCOUNTS, R.string.permission_name_contacts),
        PERMISSION_ACCESS_FINE_LOCATION("android.permission.ACCESS_FINE_LOCATION", R.string.permission_name_location),
        PERMISSION_ACCESS_COARSE_LOCATION(Permission.ACCESS_COARSE_LOCATION, R.string.permission_name_location),
        PERMISSION_RECORD_AUDIO(Permission.RECORD_AUDIO, R.string.permission_name_microphone),
        PERMISSION_READ_PHONE_STATE(Permission.READ_PHONE_STATE, R.string.permission_name_phone),
        PERMISSION_CALL_PHONE(Permission.CALL_PHONE, R.string.permission_name_phone),
        PERMISSION_READ_CALL_LOG(Permission.READ_CALL_LOG, R.string.permission_name_phone),
        PERMISSION_WRITE_CALL_LOG(Permission.WRITE_CALL_LOG, R.string.permission_name_phone),
        PERMISSION_USE_SIP(Permission.USE_SIP, R.string.permission_name_phone),
        PERMISSION_PROCESS_OUTGOING_CALLS(Permission.PROCESS_OUTGOING_CALLS, R.string.permission_name_phone),
        PERMISSION_SEND_SMS(Permission.SEND_SMS, R.string.permission_name_sms),
        PERMISSION_RECEIVE_SMS(Permission.RECEIVE_SMS, R.string.permission_name_sms),
        PERMISSION_READ_SMS(Permission.READ_SMS, R.string.permission_name_sms),
        PERMISSION_RECEIVE_WAP_PUSH(Permission.RECEIVE_WAP_PUSH, R.string.permission_name_sms),
        PERMISSION_RECEIVE_MMS(Permission.RECEIVE_MMS, R.string.permission_name_sms),
        PERMISSION_READ_EXTERNAL_STORAGE(Permission.READ_EXTERNAL_STORAGE, R.string.permission_name_storage),
        PERMISSION_WRITE_EXTERNAL_STORAGE("android.permission.WRITE_EXTERNAL_STORAGE", R.string.permission_name_storage);

        private int permissionMsg;
        private String permissionName;

        Permissions(String str, int i) {
            this.permissionName = str;
            this.permissionMsg = i;
        }

        public static List<String> getPermissonMsgs(Context context, List<String> list) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                for (Permissions permissions : values()) {
                    if (str.equalsIgnoreCase(permissions.getPermissionName())) {
                        String string = context.getString(permissions.getPermissionMsg());
                        if (!arrayList.contains(string)) {
                            arrayList.add(string);
                        }
                    }
                }
            }
            return arrayList;
        }

        public int getPermissionMsg() {
            return this.permissionMsg;
        }

        public String getPermissionName() {
            return this.permissionName;
        }
    }

    public static List<String> transformText(Context context, List<String> list) {
        return Permissions.getPermissonMsgs(context, list);
    }

    public static List<String> transformText(Context context, String... strArr) {
        return transformText(context, (List<String>) Arrays.asList(strArr));
    }

    public static List<String> transformText(Context context, String[]... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String[] strArr2 : strArr) {
            arrayList.addAll(Arrays.asList(strArr2));
        }
        return transformText(context, arrayList);
    }
}
