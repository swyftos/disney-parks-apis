package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z66 extends dx2 {
    public int c = 0;
    public String[] d;
    public int[] e;
    public String[] f;
    public boolean g;
    public boolean h;
    public boolean i;

    public z66() {
        String[] strArr = vr5.b;
        this.d = strArr;
        this.e = vr5.a;
        this.f = strArr;
        this.g = false;
        this.h = false;
        this.i = false;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int[] iArr;
        int iA = super.a();
        int i = 0;
        if (this.d.length > 0) {
            int i2 = 0;
            int iA2 = 0;
            int i3 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    break;
                }
                String str = strArr[i2];
                if (str != null) {
                    i3++;
                    int i4 = py4.i(str);
                    iA2 += py4.a(i4) + i4;
                }
                i2++;
            }
            iA = iA + iA2 + i3;
        }
        if (this.e.length > 0) {
            int i5 = 0;
            int iA3 = 0;
            while (true) {
                iArr = this.e;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = iArr[i5];
                iA3 += i6 >= 0 ? py4.a(i6) : 10;
                i5++;
            }
            iA = iA + iA3 + iArr.length;
        }
        if (this.f.length > 0) {
            int iA4 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr2 = this.f;
                if (i >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i];
                if (str2 != null) {
                    i7++;
                    int i8 = py4.i(str2);
                    iA4 = py4.a(i8) + i8 + iA4;
                }
                i++;
            }
            iA = iA + iA4 + i7;
        }
        if ((this.c & 1) != 0) {
            iA = s90.a(4, 1, iA);
        }
        if ((this.c & 2) != 0) {
            iA = s90.a(5, 1, iA);
        }
        return (this.c & 4) != 0 ? s90.a(13, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 10) {
                    int iA = vr5.a(sw2Var, 10);
                    String[] strArr = this.d;
                    int length = strArr.length;
                    int i = iA + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = sw2Var.o();
                        sw2Var.p();
                        length++;
                    }
                    strArr2[length] = sw2Var.o();
                    this.d = strArr2;
                } else if (iP == 16) {
                    int iA2 = vr5.a(sw2Var, 16);
                    int[] iArr = new int[iA2];
                    int i2 = 0;
                    for (int i3 = 0; i3 < iA2; i3++) {
                        if (i3 != 0) {
                            sw2Var.p();
                        }
                        int iM = sw2Var.m();
                        switch (iM) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                            case 38:
                            case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                            case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                            case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                            case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                            case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                            case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                            case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                            case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                            case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                            case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                            case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                            case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                            case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                            case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                            case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                            case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                            case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                            case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                            case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                            case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                            case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                            case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                            case 64:
                            case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 69 */:
                            case n36.FIND_FRIENDS_EVENT_FIELD_NUMBER /* 70 */:
                            case n36.SPECTACLES_FILE_TRANSFER_SERVER_FIELD_NUMBER /* 71 */:
                            case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                            case n36.BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER /* 73 */:
                            case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
                            case n36.FRIEND_ACTION_EVENT_FIELD_NUMBER /* 75 */:
                            case n36.KIT_HEARTBEAT_FIELD_NUMBER /* 76 */:
                            case n36.BITMOJI_KIT_PREVIEW_ICON_CHANGE_FIELD_NUMBER /* 77 */:
                            case n36.SUGGESTED_FRIEND_EVENT_FIELD_NUMBER /* 78 */:
                            case n36.SEARCH_REQUEST_SERVER_FIELD_NUMBER /* 79 */:
                            case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                            case n36.FRIEND_STORIES_RANKING_USER_FEATURES_FIELD_NUMBER /* 81 */:
                            case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                            case n36.BITMOJI_APP_SHARE_FIELD_NUMBER /* 83 */:
                            case n36.BITMOJI_APP_STICKER_SEARCH_FIELD_NUMBER /* 84 */:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case pf4.EVENT_DATA_FIELD_NUMBER /* 100 */:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case n36.STORY_EDIT_MOB_STORY_FIELD_NUMBER /* 105 */:
                            case pf4.USER_GUID_FIELD_NUMBER /* 106 */:
                            case 107:
                            case 108:
                            case pf4.COLLECTION_FIELD_NUMBER /* 109 */:
                            case n36.STORY_LEAVE_MOB_STORY_FIELD_NUMBER /* 110 */:
                            case pf4.SERVICE_ID_FIELD_NUMBER /* 111 */:
                            case 112:
                            case n36.STORY_DELETE_STORY_FIELD_NUMBER /* 113 */:
                            case pf4.APP_TYPE_FIELD_NUMBER /* 114 */:
                            case 115:
                            case 116:
                            case n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER /* 117 */:
                            case 118:
                            case n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER /* 119 */:
                            case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                            case n36.STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER /* 121 */:
                            case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
                            case n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 123 */:
                            case n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER /* 124 */:
                            case n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER /* 125 */:
                            case n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER /* 126 */:
                            case n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER /* 127 */:
                            case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
                            case n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER /* 129 */:
                            case 130:
                            case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                            case n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER /* 132 */:
                            case n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER /* 133 */:
                            case n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER /* 134 */:
                            case n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER /* 135 */:
                            case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                            case n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER /* 137 */:
                            case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                            case n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER /* 139 */:
                            case n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER /* 140 */:
                            case n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER /* 141 */:
                            case n36.BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER /* 142 */:
                            case n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER /* 143 */:
                            case n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 144 */:
                            case n36.MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER /* 145 */:
                            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                            case n36.BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER /* 147 */:
                            case n36.MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER /* 148 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER /* 149 */:
                            case n36.MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER /* 150 */:
                            case n36.MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER /* 151 */:
                            case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
                            case n36.MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER /* 153 */:
                            case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
                            case n36.MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER /* 156 */:
                            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER /* 157 */:
                            case n36.BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER /* 158 */:
                            case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                            case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER /* 161 */:
                            case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
                            case n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 163 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER /* 164 */:
                            case n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER /* 165 */:
                                iArr[i2] = iM;
                                i2++;
                                break;
                        }
                    }
                    if (i2 != 0) {
                        int[] iArr2 = this.e;
                        int length2 = iArr2.length;
                        if (length2 == 0 && i2 == iA2) {
                            this.e = iArr;
                        } else {
                            int[] iArr3 = new int[length2 + i2];
                            if (length2 != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length2);
                            }
                            System.arraycopy(iArr, 0, iArr3, length2, i2);
                            this.e = iArr3;
                        }
                    }
                } else if (iP == 18) {
                    int iB = sw2Var.b(sw2Var.m());
                    int i4 = sw2Var.d;
                    int i5 = 0;
                    while (sw2Var.a() > 0) {
                        switch (sw2Var.m()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                            case 38:
                            case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                            case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                            case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                            case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                            case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                            case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                            case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                            case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                            case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                            case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                            case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                            case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                            case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                            case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                            case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                            case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                            case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                            case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                            case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                            case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                            case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                            case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                            case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                            case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                            case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                            case 64:
                            case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                            case n36.CAMPAIGN_PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 69 */:
                            case n36.FIND_FRIENDS_EVENT_FIELD_NUMBER /* 70 */:
                            case n36.SPECTACLES_FILE_TRANSFER_SERVER_FIELD_NUMBER /* 71 */:
                            case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                            case n36.BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER /* 73 */:
                            case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
                            case n36.FRIEND_ACTION_EVENT_FIELD_NUMBER /* 75 */:
                            case n36.KIT_HEARTBEAT_FIELD_NUMBER /* 76 */:
                            case n36.BITMOJI_KIT_PREVIEW_ICON_CHANGE_FIELD_NUMBER /* 77 */:
                            case n36.SUGGESTED_FRIEND_EVENT_FIELD_NUMBER /* 78 */:
                            case n36.SEARCH_REQUEST_SERVER_FIELD_NUMBER /* 79 */:
                            case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                            case n36.FRIEND_STORIES_RANKING_USER_FEATURES_FIELD_NUMBER /* 81 */:
                            case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                            case n36.BITMOJI_APP_SHARE_FIELD_NUMBER /* 83 */:
                            case n36.BITMOJI_APP_STICKER_SEARCH_FIELD_NUMBER /* 84 */:
                            case 85:
                            case 86:
                            case 87:
                            case 88:
                            case 89:
                            case 90:
                            case 91:
                            case 92:
                            case 93:
                            case 94:
                            case 95:
                            case 96:
                            case 97:
                            case 98:
                            case 99:
                            case pf4.EVENT_DATA_FIELD_NUMBER /* 100 */:
                            case 101:
                            case 102:
                            case 103:
                            case 104:
                            case n36.STORY_EDIT_MOB_STORY_FIELD_NUMBER /* 105 */:
                            case pf4.USER_GUID_FIELD_NUMBER /* 106 */:
                            case 107:
                            case 108:
                            case pf4.COLLECTION_FIELD_NUMBER /* 109 */:
                            case n36.STORY_LEAVE_MOB_STORY_FIELD_NUMBER /* 110 */:
                            case pf4.SERVICE_ID_FIELD_NUMBER /* 111 */:
                            case 112:
                            case n36.STORY_DELETE_STORY_FIELD_NUMBER /* 113 */:
                            case pf4.APP_TYPE_FIELD_NUMBER /* 114 */:
                            case 115:
                            case 116:
                            case n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER /* 117 */:
                            case 118:
                            case n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER /* 119 */:
                            case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                            case n36.STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER /* 121 */:
                            case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
                            case n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 123 */:
                            case n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER /* 124 */:
                            case n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER /* 125 */:
                            case n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER /* 126 */:
                            case n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER /* 127 */:
                            case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
                            case n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER /* 129 */:
                            case 130:
                            case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                            case n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER /* 132 */:
                            case n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER /* 133 */:
                            case n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER /* 134 */:
                            case n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER /* 135 */:
                            case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                            case n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER /* 137 */:
                            case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                            case n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER /* 139 */:
                            case n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER /* 140 */:
                            case n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER /* 141 */:
                            case n36.BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER /* 142 */:
                            case n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER /* 143 */:
                            case n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 144 */:
                            case n36.MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER /* 145 */:
                            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                            case n36.BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER /* 147 */:
                            case n36.MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER /* 148 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER /* 149 */:
                            case n36.MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER /* 150 */:
                            case n36.MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER /* 151 */:
                            case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
                            case n36.MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER /* 153 */:
                            case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
                            case n36.MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER /* 156 */:
                            case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER /* 157 */:
                            case n36.BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER /* 158 */:
                            case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                            case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER /* 161 */:
                            case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
                            case n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 163 */:
                            case n36.BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER /* 164 */:
                            case n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER /* 165 */:
                                i5++;
                                break;
                        }
                    }
                    if (i5 != 0) {
                        sw2Var.f(i4);
                        int[] iArr4 = this.e;
                        int length3 = iArr4.length;
                        int[] iArr5 = new int[i5 + length3];
                        if (length3 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length3);
                        }
                        while (sw2Var.a() > 0) {
                            int iM2 = sw2Var.m();
                            switch (iM2) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case n36.LOGIN_KIT_AUTH_START_FIELD_NUMBER /* 37 */:
                                case 38:
                                case n36.BITMOJI_KIT_PERMISSION_UPDATE_FIELD_NUMBER /* 39 */:
                                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                                case n36.GALLERY_COLLECTION_ELIGIBILITY_SERVER_FIELD_NUMBER /* 41 */:
                                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                                case n36.PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 43 */:
                                case n36.LENSSTUDIO_GIPHY_SEARCH_FIELD_NUMBER /* 44 */:
                                case n36.LENSSTUDIO_GIPHY_SHOW_FIELD_NUMBER /* 45 */:
                                case n36.PUSH_NOTIFICATION_CAMPAIGN_FIELD_NUMBER /* 46 */:
                                case n36.LENSSTUDIO_LENSPREVIEW_UPLOAD_FIELD_NUMBER /* 47 */:
                                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                                case n36.LENSSTUDIO_CHECKFORUPDATES_PROCEED_FIELD_NUMBER /* 49 */:
                                case n36.LENSSTUDIO_CHECKFORUPDATES_OPEN_FIELD_NUMBER /* 50 */:
                                case n36.LENSSTUDIO_MYLENSES_FAILSUBMIT_FIELD_NUMBER /* 51 */:
                                case n36.PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 52 */:
                                case n36.PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 53 */:
                                case n36.LENSSTUDIO_APPLICATION_CRASH_FIELD_NUMBER /* 54 */:
                                case n36.LENSSTUDIO_MYLENSES_LOGIN_FIELD_NUMBER /* 55 */:
                                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
                                case n36.LENSSTUDIO_URL_OPEN_FIELD_NUMBER /* 57 */:
                                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                                case n36.PUSH_CAMPAIGN_GROUPING_EVENT_FIELD_NUMBER /* 59 */:
                                case n36.PUSH_CAMPAIGN_NOTIFICATION_EVENT_FIELD_NUMBER /* 60 */:
                                case n36.SNAPCAMERA_SESSION_ACTION_FIELD_NUMBER /* 61 */:
                                case n36.SNAPCAMERA_LENS_ACTION_FIELD_NUMBER /* 62 */:
                                case n36.SNAPCAMERA_EXTENTION_ACTION_FIELD_NUMBER /* 63 */:
                                case 64:
                                case n36.ACCOUNTS_LOGIN_SERVER_EVENT_FIELD_NUMBER /* 65 */:
                                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                                case n36.CAMPAIGN_PUSH_NOTIFICATION_FAILURE_FIELD_NUMBER /* 67 */:
                                case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_FIELD_NUMBER /* 68 */:
                                case n36.CAMPAIGN_PUSH_NOTIFICATION_DISPLAY_FIELD_NUMBER /* 69 */:
                                case n36.FIND_FRIENDS_EVENT_FIELD_NUMBER /* 70 */:
                                case n36.SPECTACLES_FILE_TRANSFER_SERVER_FIELD_NUMBER /* 71 */:
                                case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                                case n36.BITMOJI_KIT_STICKER_PICKER_MOUNT_FIELD_NUMBER /* 73 */:
                                case n36.SPECTACLES_IDLE_STATE_FIELD_NUMBER /* 74 */:
                                case n36.FRIEND_ACTION_EVENT_FIELD_NUMBER /* 75 */:
                                case n36.KIT_HEARTBEAT_FIELD_NUMBER /* 76 */:
                                case n36.BITMOJI_KIT_PREVIEW_ICON_CHANGE_FIELD_NUMBER /* 77 */:
                                case n36.SUGGESTED_FRIEND_EVENT_FIELD_NUMBER /* 78 */:
                                case n36.SEARCH_REQUEST_SERVER_FIELD_NUMBER /* 79 */:
                                case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                                case n36.FRIEND_STORIES_RANKING_USER_FEATURES_FIELD_NUMBER /* 81 */:
                                case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                                case n36.BITMOJI_APP_SHARE_FIELD_NUMBER /* 83 */:
                                case n36.BITMOJI_APP_STICKER_SEARCH_FIELD_NUMBER /* 84 */:
                                case 85:
                                case 86:
                                case 87:
                                case 88:
                                case 89:
                                case 90:
                                case 91:
                                case 92:
                                case 93:
                                case 94:
                                case 95:
                                case 96:
                                case 97:
                                case 98:
                                case 99:
                                case pf4.EVENT_DATA_FIELD_NUMBER /* 100 */:
                                case 101:
                                case 102:
                                case 103:
                                case 104:
                                case n36.STORY_EDIT_MOB_STORY_FIELD_NUMBER /* 105 */:
                                case pf4.USER_GUID_FIELD_NUMBER /* 106 */:
                                case 107:
                                case 108:
                                case pf4.COLLECTION_FIELD_NUMBER /* 109 */:
                                case n36.STORY_LEAVE_MOB_STORY_FIELD_NUMBER /* 110 */:
                                case pf4.SERVICE_ID_FIELD_NUMBER /* 111 */:
                                case 112:
                                case n36.STORY_DELETE_STORY_FIELD_NUMBER /* 113 */:
                                case pf4.APP_TYPE_FIELD_NUMBER /* 114 */:
                                case 115:
                                case 116:
                                case n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER /* 117 */:
                                case 118:
                                case n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER /* 119 */:
                                case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                                case n36.STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER /* 121 */:
                                case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
                                case n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 123 */:
                                case n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER /* 124 */:
                                case n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER /* 125 */:
                                case n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER /* 126 */:
                                case n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER /* 127 */:
                                case n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER /* 128 */:
                                case n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER /* 129 */:
                                case 130:
                                case n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER /* 131 */:
                                case n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER /* 132 */:
                                case n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER /* 133 */:
                                case n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER /* 134 */:
                                case n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER /* 135 */:
                                case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                                case n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER /* 137 */:
                                case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                                case n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER /* 139 */:
                                case n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER /* 140 */:
                                case n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER /* 141 */:
                                case n36.BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER /* 142 */:
                                case n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER /* 143 */:
                                case n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 144 */:
                                case n36.MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER /* 145 */:
                                case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                                case n36.BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER /* 147 */:
                                case n36.MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER /* 148 */:
                                case n36.BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER /* 149 */:
                                case n36.MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER /* 150 */:
                                case n36.MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER /* 151 */:
                                case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
                                case n36.MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER /* 153 */:
                                case n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER /* 154 */:
                                case n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER /* 155 */:
                                case n36.MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER /* 156 */:
                                case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER /* 157 */:
                                case n36.BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER /* 158 */:
                                case n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER /* 159 */:
                                case n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER /* 160 */:
                                case n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER /* 161 */:
                                case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
                                case n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER /* 163 */:
                                case n36.BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER /* 164 */:
                                case n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER /* 165 */:
                                    iArr5[length3] = iM2;
                                    length3++;
                                    break;
                            }
                        }
                        this.e = iArr5;
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                } else if (iP == 26) {
                    int iA3 = vr5.a(sw2Var, 26);
                    String[] strArr3 = this.f;
                    int length4 = strArr3.length;
                    int i6 = iA3 + length4;
                    String[] strArr4 = new String[i6];
                    if (length4 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length4);
                    }
                    while (length4 < i6 - 1) {
                        strArr4[length4] = sw2Var.o();
                        sw2Var.p();
                        length4++;
                    }
                    strArr4[length4] = sw2Var.o();
                    this.f = strArr4;
                } else if (iP == 32) {
                    this.g = sw2Var.d();
                    this.c |= 1;
                } else if (iP == 40) {
                    this.h = sw2Var.d();
                    this.c |= 2;
                } else if (iP == 104) {
                    this.i = sw2Var.d();
                    this.c |= 4;
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        int i = 0;
        if (this.d.length > 0) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.d;
                if (i2 >= strArr.length) {
                    break;
                }
                String str = strArr[i2];
                if (str != null) {
                    py4Var.w(1, 2);
                    py4Var.t(str);
                }
                i2++;
            }
        }
        if (this.e.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr = this.e;
                if (i3 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i3];
                py4Var.w(2, 0);
                py4Var.z(i4);
                i3++;
            }
        }
        if (this.f.length > 0) {
            while (true) {
                String[] strArr2 = this.f;
                if (i >= strArr2.length) {
                    break;
                }
                String str2 = strArr2[i];
                if (str2 != null) {
                    py4Var.w(3, 2);
                    py4Var.t(str2);
                }
                i++;
            }
        }
        if ((this.c & 1) != 0) {
            py4Var.k(4, this.g);
        }
        if ((this.c & 2) != 0) {
            py4Var.k(5, this.h);
        }
        if ((this.c & 4) != 0) {
            py4Var.k(13, this.i);
        }
        super.c(py4Var);
    }
}
