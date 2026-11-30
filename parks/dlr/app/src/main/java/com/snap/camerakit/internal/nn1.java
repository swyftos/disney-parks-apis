package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nn1 extends dx2 {
    public int c = 0;
    public int[] d = vr5.a;
    public String e = Utils.Str.EMPTY_STRING;

    public nn1() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int[] iArr;
        int iA = super.a();
        int[] iArr2 = this.d;
        if (iArr2 != null && iArr2.length > 0) {
            int i = 0;
            int iA2 = 0;
            while (true) {
                iArr = this.d;
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                iA2 += i2 >= 0 ? py4.a(i2) : 10;
                i++;
            }
            iA = iA + iA2 + iArr.length;
        }
        return (this.c & 1) != 0 ? py4.g(2, this.e) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iA = vr5.a(sw2Var, 8);
                    int[] iArr = new int[iA];
                    int i = 0;
                    for (int i2 = 0; i2 < iA; i2++) {
                        if (i2 != 0) {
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
                                iArr[i] = iM;
                                i++;
                                break;
                        }
                    }
                    if (i != 0) {
                        int[] iArr2 = this.d;
                        int length = iArr2.length;
                        if (length == 0 && i == iA) {
                            this.d = iArr;
                        } else {
                            int[] iArr3 = new int[length + i];
                            if (length != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length);
                            }
                            System.arraycopy(iArr, 0, iArr3, length, i);
                            this.d = iArr3;
                        }
                    }
                } else if (iP == 10) {
                    int iB = sw2Var.b(sw2Var.m());
                    int i3 = sw2Var.d;
                    int i4 = 0;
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
                                i4++;
                                break;
                        }
                    }
                    if (i4 != 0) {
                        sw2Var.f(i3);
                        int[] iArr4 = this.d;
                        int length2 = iArr4.length;
                        int[] iArr5 = new int[i4 + length2];
                        if (length2 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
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
                                    iArr5[length2] = iM2;
                                    length2++;
                                    break;
                            }
                        }
                        this.d = iArr5;
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                } else if (iP == 18) {
                    this.e = sw2Var.o();
                    this.c |= 1;
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        int[] iArr = this.d;
        if (iArr != null && iArr.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr2 = this.d;
                if (i >= iArr2.length) {
                    break;
                }
                int i2 = iArr2[i];
                py4Var.w(1, 0);
                py4Var.z(i2);
                i++;
            }
        }
        if ((this.c & 1) != 0) {
            String str = this.e;
            py4Var.w(2, 2);
            py4Var.t(str);
        }
        super.c(py4Var);
    }
}
