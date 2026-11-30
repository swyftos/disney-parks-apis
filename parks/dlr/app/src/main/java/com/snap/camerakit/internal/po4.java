package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class po4 extends dx2 {
    public static final po4[] j = new po4[0];
    public int c = 0;
    public int d = 0;
    public po4[] e = j;
    public int f = 0;
    public int g = 0;
    public ra4 h = null;
    public pc4 i = null;

    public po4() {
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.b(1, this.d);
        }
        po4[] po4VarArr = this.e;
        if (po4VarArr != null && po4VarArr.length > 0) {
            int i = 0;
            while (true) {
                po4[] po4VarArr2 = this.e;
                if (i >= po4VarArr2.length) {
                    break;
                }
                po4 po4Var = po4VarArr2[i];
                if (po4Var != null) {
                    iA = py4.f(2, po4Var) + iA;
                }
                i++;
            }
        }
        if ((this.c & 2) != 0) {
            iA += py4.b(3, this.f);
        }
        if ((this.c & 4) != 0) {
            iA += py4.b(4, this.g);
        }
        ra4 ra4Var = this.h;
        if (ra4Var != null) {
            iA += py4.f(5, ra4Var);
        }
        pc4 pc4Var = this.i;
        return pc4Var != null ? py4.f(6, pc4Var) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            if (iP != 0) {
                if (iP == 8) {
                    int iM = sw2Var.m();
                    if (iM == 0 || iM == 1 || iM == 2) {
                        this.d = iM;
                        this.c |= 1;
                    }
                } else if (iP == 18) {
                    int iA = vr5.a(sw2Var, 18);
                    po4[] po4VarArr = this.e;
                    int length = po4VarArr.length;
                    int i = iA + length;
                    po4[] po4VarArr2 = new po4[i];
                    if (length != 0) {
                        System.arraycopy(po4VarArr, 0, po4VarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        po4 po4Var = new po4();
                        po4VarArr2[length] = po4Var;
                        sw2Var.c(po4Var);
                        sw2Var.p();
                        length++;
                    }
                    po4 po4Var2 = new po4();
                    po4VarArr2[length] = po4Var2;
                    sw2Var.c(po4Var2);
                    this.e = po4VarArr2;
                } else if (iP == 24) {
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
                        case n36.MERLIN_AUTH_EMAIL_CODE_SUBMIT_FIELD_NUMBER /* 166 */:
                        case n36.BITMOJI_APP_S_C_LOGIN_MONO_USER_LOGIN_SUCCESS_FIELD_NUMBER /* 167 */:
                        case n36.MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER /* 168 */:
                        case n36.MERLIN_AUTH_CHECK_EMAIL_PAGE_VIEW_FIELD_NUMBER /* 169 */:
                        case n36.SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER /* 170 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_EXIT_FIELD_NUMBER /* 171 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_SELFIE_ACTION_FIELD_NUMBER /* 172 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_SELECT_FIELD_NUMBER /* 173 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_LAUNCH_FIELD_NUMBER /* 174 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_VIEW_FIELD_NUMBER /* 175 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_MIRROR_PREDICT_FIELD_NUMBER /* 177 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FIELD_NUMBER /* 178 */:
                        case n36.BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER /* 179 */:
                        case n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER /* 180 */:
                        case n36.MERLIN_AUTH_EVENT_FIELD_NUMBER /* 181 */:
                        case n36.BITMOJI_APP_PERCEIVED_OPEN_FIELD_NUMBER /* 182 */:
                        case n36.BITMOJI_APP_DOWNLOAD_LATENCY_FIELD_NUMBER /* 183 */:
                        case n36.BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER /* 184 */:
                        case n36.BITMOJI_APP_CONTENT_PROVIDER_EVENT_FIELD_NUMBER /* 185 */:
                        case n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER /* 186 */:
                        case n36.PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER /* 187 */:
                        case n36.PUSH_NOTIFICATION_FAILURE_IN_P_N_S_FIELD_NUMBER /* 188 */:
                        case n36.PUSH_NOTIFICATION_FAILURE_IN_MESH_FIELD_NUMBER /* 189 */:
                        case n36.PUSH_NOTIFICATION_RECEIVED_IN_MESH_FIELD_NUMBER /* 190 */:
                        case n36.PUSH_NOTIFICATION_SUCCESS_IN_MESH_FIELD_NUMBER /* 191 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER /* 192 */:
                        case n36.BITMOJI_APP_KEYBOARD_SEND_TEXT_FIELD_NUMBER /* 193 */:
                        case n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER /* 194 */:
                        case n36.BITMOJI_APP_SHOP_CONFIRM_CUSTOMIZATIONS_FIELD_NUMBER /* 195 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_DISMISS_FIELD_NUMBER /* 196 */:
                        case n36.BITMOJI_APP_KEYBOARD_EMOJI_SELECT_FIELD_NUMBER /* 197 */:
                        case n36.BITMOJI_APP_FRIEND_PERMISSIONS_OPEN_FIELD_NUMBER /* 198 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_FRIEND_SELECT_FIELD_NUMBER /* 199 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER /* 200 */:
                        case n36.BITMOJI_APP_KEYBOARD_ENABLE_FULL_ACCESS_FIELD_NUMBER /* 201 */:
                        case n36.BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER /* 202 */:
                        case n36.LENSSTUDIO_RESOURCE_EXTERNALEDITOR_FIELD_NUMBER /* 203 */:
                        case n36.BITMOJI_APP_NAVIGATION_BUTTON_TAP_FIELD_NUMBER /* 204 */:
                        case n36.BITMOJI_APP_KEYBOARD_ONBOARDING_PAGE_EVENT_FIELD_NUMBER /* 205 */:
                        case n36.BITMOJI_APP_KEYBOARD_OPEN_EMOJI_PICKER_FIELD_NUMBER /* 206 */:
                        case n36.BITMOJI_APP_SHOP_PRODUCT_SELECT_FIELD_NUMBER /* 207 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER /* 208 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_ADD_FRIENDS_TAP_FIELD_NUMBER /* 209 */:
                        case n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER /* 210 */:
                        case n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER /* 211 */:
                        case n36.BITMOJI_APP_FRIEND_PERMISSIONS_ACCEPT_FIELD_NUMBER /* 212 */:
                        case n36.LENSSTUDIO_PANEL_OPEN_FIELD_NUMBER /* 213 */:
                        case n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER /* 214 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER /* 215 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER /* 216 */:
                        case n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER /* 217 */:
                        case n36.REGISTRATION_SERVER_DNU_FIELD_NUMBER /* 218 */:
                        case n36.REGISTRATION_SERVER_CREATE_ACCOUNT_FIELD_NUMBER /* 219 */:
                        case n36.BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER /* 220 */:
                        case n36.BITMOJI_APP_NOTIFICATION_EVENT_FIELD_NUMBER /* 221 */:
                        case n36.BITMOJI_APP_STICKER_IMPRESSION_FIELD_NUMBER /* 222 */:
                        case n36.AB_USER_TRIGGER_FAKE_FIELD_NUMBER /* 223 */:
                        case n36.VERIFY_KIT_EVENT_FIELD_NUMBER /* 224 */:
                        case n36.PUSH_NOTIFICATION_ACCEPTED_IN_MESH_FIELD_NUMBER /* 225 */:
                        case 226:
                        case n36.PUSH_NOTIFICATION_STARTED_IN_MESH_FIELD_NUMBER /* 227 */:
                        case n36.SERVER_OUTBOUND_MESSAGE_FIELD_NUMBER /* 228 */:
                        case n36.SERVER_INBOUND_MESSAGE_FIELD_NUMBER /* 229 */:
                        case n36.BITMOJI_APP_ACCOUNT_PHONE_EVENT_FIELD_NUMBER /* 230 */:
                        case n36.BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER /* 231 */:
                        case n36.SKATE_EVENT_FIELD_NUMBER /* 232 */:
                        case n36.CAMERA_KIT_EXCEPTION_FIELD_NUMBER /* 233 */:
                        case n36.CAMERA_KIT_LENS_SPIN_FIELD_NUMBER /* 234 */:
                        case n36.CAMERA_KIT_ASSET_DOWNLOAD_FIELD_NUMBER /* 235 */:
                        case n36.CAMERA_KIT_POSSIBLE_LENS_CRASH_FIELD_NUMBER /* 236 */:
                        case n36.CAMERA_KIT_SNAP_CREATE_FIELD_NUMBER /* 237 */:
                        case n36.CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER /* 238 */:
                        case n36.CAMERA_KIT_LENS_SWIPE_FIELD_NUMBER /* 239 */:
                        case n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER /* 240 */:
                        case n36.CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER /* 241 */:
                        case n36.CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER /* 242 */:
                        case n36.DATA_REWARD_STATUS_FIELD_NUMBER /* 243 */:
                        case n36.BITMOJI_APP_FRIENDMOJI_ONBOARDING_EVENT_FIELD_NUMBER /* 244 */:
                        case n36.BITMOJI_APP_FRIENDMOJI_FRIEND_PICKER_EVENT_FIELD_NUMBER /* 245 */:
                        case n36.BITMOJI_APP_CONTACT_FRIENDMOJI_EVENT_FIELD_NUMBER /* 246 */:
                        case n36.BITMOJI_APP_SEND_FRIENDMOJI_INVITE_EVENT_FIELD_NUMBER /* 247 */:
                        case n36.BITMOJI_APP_SETTINGS_CONTACTS_EVENT_FIELD_NUMBER /* 248 */:
                        case n36.TALK_STREAMER_RESOLVE_FIELD_NUMBER /* 249 */:
                        case n36.TALK_STREAMER_SESSION_FIELD_NUMBER /* 250 */:
                        case n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER /* 251 */:
                        case n36.LENSSTUDIO_SCRIPTNODE_FAVORITE_FIELD_NUMBER /* 252 */:
                        case n36.LENSSTUDIO_SCRIPTNODE_ADD_FIELD_NUMBER /* 253 */:
                        case n36.LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER /* 254 */:
                        case 255:
                        case n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER /* 256 */:
                        case n36.BITMOJI_APP_STICKER_PICKER_VIEW_MORE_TAP_FIELD_NUMBER /* 257 */:
                        case n36.LENSSTUDIO_MYLENSES_ADJUST_FIELD_NUMBER /* 258 */:
                        case n36.LENSSTUDIO_MYLENSES_UPDATE_FIELD_NUMBER /* 259 */:
                        case n36.LENSSTUDIO_ASSETLIBRARY_CATEGORY_SELECT_FIELD_NUMBER /* 260 */:
                        case n36.LENSSTUDIO_ASSETLIBRARY_IMPORT_FIELD_NUMBER /* 261 */:
                        case n36.LENSSTUDIO_ASSETLIBRARY_OPEN_FIELD_NUMBER /* 262 */:
                        case n36.MYLENSES_MANAGEMENT_PAGE_OPEN_FIELD_NUMBER /* 263 */:
                        case n36.MYLENSES_MANAGEMENT_PAGE_ACTION_FIELD_NUMBER /* 264 */:
                        case n36.MYLENSES_MANAGEMENT_PAGE_VIEW_FIELD_NUMBER /* 265 */:
                        case n36.CAMERA_KIT_SESSION_FIELD_NUMBER /* 266 */:
                        case n36.KIT_ERROR_EVENT_FIELD_NUMBER /* 267 */:
                        case n36.BITMOJI_APP_DIRECT_AUTH_EVENT_FIELD_NUMBER /* 268 */:
                        case n36.BITMOJI_APP_KEYBOARD_EVENT_FIELD_NUMBER /* 269 */:
                        case n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER /* 270 */:
                        case n36.WEB_PAGE_VIEW_FIELD_NUMBER /* 271 */:
                        case n36.BITMOJI_APP_INSTALL_ATTRIBUTION_EVENT_FIELD_NUMBER /* 272 */:
                        case n36.MAP_ORBIS_STORIES_DATA_FIELD_NUMBER /* 273 */:
                        case n36.BITMOJI_APP_AVATAR_TRAIT_ACTION_FIELD_NUMBER /* 274 */:
                        case n36.BITMOJI_APP_SNAPCHAT_LINKAGE_FIELD_NUMBER /* 275 */:
                        case n36.APP_APPLICATION_LOGIN_FAILURE_SERVER_EVENT_FIELD_NUMBER /* 276 */:
                        case n36.CANVAS_CUSTOM_NOTIFICATION_STATUS_FIELD_NUMBER /* 277 */:
                        case n36.PHONE_VERIFY_SERVER_FAILURE_FIELD_NUMBER /* 278 */:
                        case n36.PHONE_MESSAGE_DELIVER_RANKING_METADATA_FIELD_NUMBER /* 279 */:
                        case n36.PHONE_VERIFY_SERVER_SUCCESS_FIELD_NUMBER /* 280 */:
                        case n36.AB_WEB_PLATFORM_SERVER_TRIGGER_FIELD_NUMBER /* 281 */:
                        case n36.SNAP_SESSION_SERVER_EVENT_FIELD_NUMBER /* 282 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_ATTEMPT_FIELD_NUMBER /* 283 */:
                        case n36.MYLENSES_INSIGHTS_PAGE_VIEW_FIELD_NUMBER /* 284 */:
                        case n36.SCAN_SESSION_SERVER_RESPONSE_SEND_FIELD_NUMBER /* 285 */:
                        case n36.SCAN_SESSION_SERVER_RESPONSE_READY_FIELD_NUMBER /* 286 */:
                        case n36.SCAN_SESSION_SERVER_REQUEST_RECEIVE_FIELD_NUMBER /* 287 */:
                        case n36.CANVAS_API_AGE_GATE_QUERY_FIELD_NUMBER /* 288 */:
                        case n36.CANVAS_API_CONNECTION_API_QUERY_FIELD_NUMBER /* 289 */:
                        case n36.LENSSTUDIO_TEMPLATE_LOADFAILED_FIELD_NUMBER /* 290 */:
                        case n36.USER_SESSION_LIFECYCLE_SERVER_EVENT_FIELD_NUMBER /* 291 */:
                        case n36.CREATOR_MARKETPLACE_UPSELL_CTA_FIELD_NUMBER /* 292 */:
                        case n36.PHONE_VERIFY_SERVER_RESULT_FIELD_NUMBER /* 293 */:
                        case n36.CREATIVE_KIT_WEB_SCAN_PAGE_OPEN_FIELD_NUMBER /* 294 */:
                        case n36.BITMOJI_APP_AVATAR_BUILDER_PAGE_VIEW_FIELD_NUMBER /* 295 */:
                        case 296:
                        case 297:
                        case 298:
                        case 299:
                        case n36.BITMOJI_APP_REGISTRATION_EVENT_FIELD_NUMBER /* 300 */:
                        case n36.WEB_OFF_PLATFORM_SHARE_FIELD_NUMBER /* 301 */:
                        case 302:
                        case n36.WEB_PAGE_SHARE_FIELD_NUMBER /* 303 */:
                        case n36.SNAP_KIT_DATA_FETCH_EVENT_FIELD_NUMBER /* 304 */:
                        case n36.DUMMY_SERVER_EVENT_FIELD_NUMBER /* 305 */:
                        case n36.CANVAS_API_STICKER_KIT_QUERY_FIELD_NUMBER /* 306 */:
                        case n36.CAMERA_KIT_EXTENSION_EVENT_STUB_FIELD_NUMBER /* 307 */:
                        case n36.MINI_ONBOARDING_START_EVENT_FIELD_NUMBER /* 308 */:
                        case n36.MINI_SELECTION_CHANGE_EVENT_FIELD_NUMBER /* 309 */:
                            this.f = iM2;
                            this.c |= 2;
                            break;
                        default:
                            switch (iM2) {
                                case n36.PUSH_CAMPAIGN_USER_VALIDATION_EVENT_FIELD_NUMBER /* 341 */:
                                case n36.PUSH_CAMPAIGN_SINGLE_CAMPAIGN_TARGETING_EVENT_FIELD_NUMBER /* 342 */:
                                case n36.PUSH_CAMPAIGN_POST_PUSH_EVENT_FIELD_NUMBER /* 343 */:
                                case n36.COF_ETAG_LOG_EVENT_FIELD_NUMBER /* 344 */:
                                case n36.SOCIAL_SMS_ACTION_FIELD_NUMBER /* 345 */:
                                case n36.PHONE_VERIFY_SERVER_DEBUG_FIELD_NUMBER /* 346 */:
                                case n36.HOSTING_STORAGE_WRITE_EVENT_FIELD_NUMBER /* 347 */:
                                case n36.HOSTING_STORAGE_READ_EVENT_FIELD_NUMBER /* 348 */:
                                case n36.HOSTING_STORAGE_DELETE_EVENT_FIELD_NUMBER /* 349 */:
                                case n36.CHEERIOS_LANDING_FAILURE_FIELD_NUMBER /* 350 */:
                                case n36.CHEERIOS_TAKE_OFF_FAILURE_FIELD_NUMBER /* 351 */:
                                case n36.CHEERIOS_SUBJECT_LOCK_SUCCESS_FIELD_NUMBER /* 352 */:
                                case n36.CHEERIOS_STABILIZE_FAILURE_FIELD_NUMBER /* 353 */:
                                case n36.CHEERIOS_FLIGHT_PATH_START_FIELD_NUMBER /* 354 */:
                                case n36.CHEERIOS_FW_UPDATE_SUCCESS_FIELD_NUMBER /* 355 */:
                                case n36.CHEERIOS_FW_CRASH_FIELD_NUMBER /* 356 */:
                                case n36.CHEERIOS_FLIGHT_COLLISION_FIELD_NUMBER /* 357 */:
                                case n36.CHEERIOS_FW_UPDATE_ERROR_FIELD_NUMBER /* 358 */:
                                case n36.CHEERIOS_FLIGHT_PATH_REST_FIELD_NUMBER /* 359 */:
                                case n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER /* 360 */:
                                case n36.CHEERIOS_FLIGHT_PATH_END_FIELD_NUMBER /* 361 */:
                                case n36.CHEERIOS_STABILIZE_START_FIELD_NUMBER /* 362 */:
                                    this.f = iM2;
                                    this.c |= 2;
                                    break;
                                default:
                                    switch (iM2) {
                                        case n36.CHEERIOS_CAPTURE_SUCCESS_FIELD_NUMBER /* 367 */:
                                        case n36.CHEERIOS_SUBJECT_LOCK_FAILURE_FIELD_NUMBER /* 368 */:
                                        case n36.CHEERIOS_CAPTURE_START_FIELD_NUMBER /* 369 */:
                                        case n36.CHEERIOS_FW_UPDATE_START_FIELD_NUMBER /* 370 */:
                                        case n36.CHEERIOS_CAPTURE_ERROR_FIELD_NUMBER /* 371 */:
                                        case n36.CHEERIOS_STABILIZE_SUCCESS_FIELD_NUMBER /* 372 */:
                                            break;
                                        default:
                                            continue;
                                    }
                                    this.f = iM2;
                                    this.c |= 2;
                                    break;
                            }
                            break;
                    }
                } else if (iP == 32) {
                    int iM3 = sw2Var.m();
                    if (iM3 == 0 || iM3 == 1 || iM3 == 2 || iM3 == 3 || iM3 == 4) {
                        this.g = iM3;
                        this.c |= 4;
                    }
                } else if (iP == 42) {
                    if (this.h == null) {
                        this.h = new ra4();
                    }
                    sw2Var.c(this.h);
                } else if (iP == 50) {
                    if (this.i == null) {
                        this.i = new pc4();
                    }
                    sw2Var.c(this.i);
                } else if (!d(sw2Var, iP)) {
                }
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            int i = this.d;
            py4Var.w(1, 0);
            py4Var.z(i);
        }
        po4[] po4VarArr = this.e;
        if (po4VarArr != null && po4VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                po4[] po4VarArr2 = this.e;
                if (i2 >= po4VarArr2.length) {
                    break;
                }
                po4 po4Var = po4VarArr2[i2];
                if (po4Var != null) {
                    py4Var.s(2, po4Var);
                }
                i2++;
            }
        }
        if ((this.c & 2) != 0) {
            int i3 = this.f;
            py4Var.w(3, 0);
            py4Var.z(i3);
        }
        if ((this.c & 4) != 0) {
            int i4 = this.g;
            py4Var.w(4, 0);
            py4Var.z(i4);
        }
        ra4 ra4Var = this.h;
        if (ra4Var != null) {
            py4Var.s(5, ra4Var);
        }
        pc4 pc4Var = this.i;
        if (pc4Var != null) {
            py4Var.s(6, pc4Var);
        }
        super.c(py4Var);
    }
}
