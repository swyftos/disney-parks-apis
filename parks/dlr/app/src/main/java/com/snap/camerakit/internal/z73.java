package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z73 extends dx2 {
    public boolean A;
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public long G;
    public nx H;
    public String I;
    public int J;
    public p8 K;
    public String[] L;
    public boolean M;
    public boolean N;
    public int O;
    public String P;
    public zd5 Q;
    public boolean R;
    public int c = 0;
    public int d = 0;
    public String e = Utils.Str.EMPTY_STRING;
    public int[] f = vr5.a;
    public String g = Utils.Str.EMPTY_STRING;
    public String h = Utils.Str.EMPTY_STRING;
    public int i = 0;
    public int j = 0;
    public hj3 k = null;
    public int l = 0;
    public int m = 0;
    public cx5[] n;
    public boolean o;
    public String p;
    public int q;
    public int r;
    public String s;
    public String t;
    public String u;
    public String v;
    public boolean w;
    public String x;
    public int y;
    public long z;

    public z73() {
        if (cx5.f == null) {
            synchronized (a12.b) {
                try {
                    if (cx5.f == null) {
                        cx5.f = new cx5[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.n = cx5.f;
        this.o = false;
        this.p = Utils.Str.EMPTY_STRING;
        this.q = 0;
        this.r = 0;
        this.s = Utils.Str.EMPTY_STRING;
        this.t = Utils.Str.EMPTY_STRING;
        this.u = Utils.Str.EMPTY_STRING;
        this.v = Utils.Str.EMPTY_STRING;
        this.w = false;
        this.x = Utils.Str.EMPTY_STRING;
        this.y = 0;
        this.z = 0L;
        this.A = false;
        this.B = Utils.Str.EMPTY_STRING;
        this.C = Utils.Str.EMPTY_STRING;
        this.D = Utils.Str.EMPTY_STRING;
        this.E = 0;
        this.F = 0;
        this.G = 0L;
        this.H = null;
        this.I = Utils.Str.EMPTY_STRING;
        this.J = 0;
        this.K = null;
        this.L = vr5.b;
        this.M = false;
        this.N = false;
        this.O = 0;
        this.P = Utils.Str.EMPTY_STRING;
        this.Q = null;
        this.R = false;
        this.b = null;
        this.a = -1;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int[] iArr;
        int iA = super.a();
        if ((this.c & 1) != 0) {
            String str = this.e;
            int iN = py4.n(1);
            int i = py4.i(str);
            iA += py4.a(i) + i + iN;
        }
        int i2 = 0;
        if (this.f.length > 0) {
            int i3 = 0;
            int iA2 = 0;
            while (true) {
                iArr = this.f;
                if (i3 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i3];
                iA2 += i4 >= 0 ? py4.a(i4) : 10;
                i3++;
            }
            iA = iA + iA2 + iArr.length;
        }
        if ((this.c & 2) != 0) {
            String str2 = this.g;
            int iN2 = py4.n(3);
            int i5 = py4.i(str2);
            iA += py4.a(i5) + i5 + iN2;
        }
        if ((this.c & 4) != 0) {
            String str3 = this.h;
            int iN3 = py4.n(4);
            int i6 = py4.i(str3);
            iA += py4.a(i6) + i6 + iN3;
        }
        if ((this.c & 8) != 0) {
            iA += py4.b(5, this.i);
        }
        if ((this.c & 16) != 0) {
            iA += py4.b(6, this.j);
        }
        hj3 hj3Var = this.k;
        if (hj3Var != null) {
            iA += py4.f(7, hj3Var);
        }
        if ((this.c & 32) != 0) {
            iA += py4.b(8, this.l);
        }
        if ((this.c & 64) != 0) {
            iA += py4.b(9, this.m);
        }
        cx5[] cx5VarArr = this.n;
        if (cx5VarArr != null && cx5VarArr.length > 0) {
            int i7 = 0;
            while (true) {
                cx5[] cx5VarArr2 = this.n;
                if (i7 >= cx5VarArr2.length) {
                    break;
                }
                cx5 cx5Var = cx5VarArr2[i7];
                if (cx5Var != null) {
                    iA = py4.f(10, cx5Var) + iA;
                }
                i7++;
            }
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA = s90.a(11, 1, iA);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA += py4.g(12, this.p);
        }
        if ((this.c & 512) != 0) {
            iA += py4.b(13, this.q);
        }
        if ((this.c & 1024) != 0) {
            iA += py4.b(14, this.r);
        }
        if ((this.c & 2048) != 0) {
            iA += py4.g(15, this.s);
        }
        if ((this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            iA += py4.g(16, this.t);
        }
        if ((this.c & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            iA += py4.g(17, this.u);
        }
        if ((this.c & 16384) != 0) {
            iA += py4.g(18, this.v);
        }
        if ((this.c & 32768) != 0) {
            iA = s90.a(19, 1, iA);
        }
        if ((this.c & 65536) != 0) {
            iA += py4.g(20, this.x);
        }
        if ((this.c & 131072) != 0) {
            iA += py4.b(21, this.y);
        }
        if ((this.c & 262144) != 0) {
            iA += py4.e(22, this.z);
        }
        if ((this.c & 524288) != 0) {
            iA = s90.a(23, 1, iA);
        }
        if ((this.c & 1048576) != 0) {
            iA += py4.g(24, this.B);
        }
        if ((this.c & 2097152) != 0) {
            iA += py4.g(25, this.C);
        }
        if ((this.c & 4194304) != 0) {
            iA += py4.g(26, this.D);
        }
        if ((this.c & 8388608) != 0) {
            iA += py4.b(27, this.E);
        }
        if ((this.c & 16777216) != 0) {
            iA += py4.b(28, this.F);
        }
        if ((this.c & 33554432) != 0) {
            iA += py4.e(29, this.G);
        }
        nx nxVar = this.H;
        if (nxVar != null) {
            iA += py4.f(30, nxVar);
        }
        if ((this.c & 67108864) != 0) {
            iA += py4.g(31, this.I);
        }
        if ((this.c & 134217728) != 0) {
            iA += py4.b(32, this.J);
        }
        p8 p8Var = this.K;
        if (p8Var != null) {
            iA += py4.f(33, p8Var);
        }
        String[] strArr = this.L;
        if (strArr != null && strArr.length > 0) {
            int i8 = 0;
            int iA3 = 0;
            while (true) {
                String[] strArr2 = this.L;
                if (i2 >= strArr2.length) {
                    break;
                }
                String str4 = strArr2[i2];
                if (str4 != null) {
                    i8++;
                    int i9 = py4.i(str4);
                    iA3 = py4.a(i9) + i9 + iA3;
                }
                i2++;
            }
            iA = iA + iA3 + (i8 * 2);
        }
        if ((this.c & 268435456) != 0) {
            iA = s90.a(36, 1, iA);
        }
        if ((this.c & 536870912) != 0) {
            iA = s90.a(37, 1, iA);
        }
        if ((this.c & 1073741824) != 0) {
            iA += py4.b(38, this.O);
        }
        if ((this.c & IntCompanionObject.MIN_VALUE) != 0) {
            iA += py4.g(39, this.P);
        }
        zd5 zd5Var = this.Q;
        if (zd5Var != null) {
            iA += py4.f(40, zd5Var);
        }
        return (this.d & 1) != 0 ? s90.a(41, 1, iA) : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 10:
                    this.e = sw2Var.o();
                    this.c |= 1;
                    break;
                case 16:
                    int iA = vr5.a(sw2Var, 16);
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
                        int[] iArr2 = this.f;
                        int length = iArr2.length;
                        if (length == 0 && i == iA) {
                            this.f = iArr;
                        } else {
                            int[] iArr3 = new int[length + i];
                            if (length != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length);
                            }
                            System.arraycopy(iArr, 0, iArr3, length, i);
                            this.f = iArr3;
                        }
                    }
                    break;
                case 18:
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
                        int[] iArr4 = this.f;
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
                        this.f = iArr5;
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                    break;
                case 26:
                    this.g = sw2Var.o();
                    this.c |= 2;
                    break;
                case 34:
                    this.h = sw2Var.o();
                    this.c |= 4;
                    break;
                case n36.GALLERY_COLLECTION_CREATE_SERVER_FIELD_NUMBER /* 40 */:
                    this.i = sw2Var.m();
                    this.c |= 8;
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    this.j = sw2Var.m();
                    this.c |= 16;
                    break;
                case n36.EMAIL_CAMPAIGN_EVENT_FIELD_NUMBER /* 58 */:
                    if (this.k == null) {
                        this.k = new hj3();
                    }
                    sw2Var.c(this.k);
                    break;
                case 64:
                    this.l = sw2Var.m();
                    this.c |= 32;
                    break;
                case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                    this.m = sw2Var.m();
                    this.c |= 64;
                    break;
                case n36.FRIEND_STORIES_RANKING_CANDIDATE_FEATURES_FIELD_NUMBER /* 82 */:
                    int iA2 = vr5.a(sw2Var, 82);
                    cx5[] cx5VarArr = this.n;
                    int length3 = cx5VarArr == null ? 0 : cx5VarArr.length;
                    int i5 = iA2 + length3;
                    cx5[] cx5VarArr2 = new cx5[i5];
                    if (length3 != 0) {
                        System.arraycopy(cx5VarArr, 0, cx5VarArr2, 0, length3);
                    }
                    while (length3 < i5 - 1) {
                        cx5 cx5Var = new cx5();
                        cx5VarArr2[length3] = cx5Var;
                        sw2Var.c(cx5Var);
                        sw2Var.p();
                        length3++;
                    }
                    cx5 cx5Var2 = new cx5();
                    cx5VarArr2[length3] = cx5Var2;
                    sw2Var.c(cx5Var2);
                    this.n = cx5VarArr2;
                    break;
                case 88:
                    this.o = sw2Var.d();
                    this.c |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    break;
                case 98:
                    this.p = sw2Var.o();
                    this.c |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    break;
                case 104:
                    int iM3 = sw2Var.m();
                    if (iM3 == 0 || iM3 == 1 || iM3 == 2 || iM3 == 3 || iM3 == 4) {
                        this.q = iM3;
                        this.c |= 512;
                    }
                    break;
                case 112:
                    int iM4 = sw2Var.m();
                    if (iM4 == 0 || iM4 == 1 || iM4 == 2) {
                        this.r = iM4;
                        this.c |= 1024;
                    }
                    break;
                case n36.SERVER_REQUEST_COF_FIELD_NUMBER /* 122 */:
                    this.s = sw2Var.o();
                    this.c |= 2048;
                    break;
                case 130:
                    this.t = sw2Var.o();
                    this.c |= ConstantsKt.DEFAULT_BLOCK_SIZE;
                    break;
                case n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER /* 138 */:
                    this.u = sw2Var.o();
                    this.c |= ConstantsKt.DEFAULT_BUFFER_SIZE;
                    break;
                case n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER /* 146 */:
                    this.v = sw2Var.o();
                    this.c |= 16384;
                    break;
                case n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER /* 152 */:
                    this.w = sw2Var.d();
                    this.c |= 32768;
                    break;
                case n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER /* 162 */:
                    this.x = sw2Var.o();
                    this.c |= 65536;
                    break;
                case n36.MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER /* 168 */:
                    int iM5 = sw2Var.m();
                    if (iM5 == 0 || iM5 == 1) {
                        this.y = iM5;
                        this.c |= 131072;
                    }
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER /* 176 */:
                    this.z = sw2Var.n();
                    this.c |= 262144;
                    break;
                case n36.BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER /* 184 */:
                    this.A = sw2Var.d();
                    this.c |= 524288;
                    break;
                case n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER /* 194 */:
                    this.B = sw2Var.o();
                    this.c |= 1048576;
                    break;
                case n36.BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER /* 202 */:
                    this.C = sw2Var.o();
                    this.c |= 2097152;
                    break;
                case n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER /* 210 */:
                    this.D = sw2Var.o();
                    this.c |= 4194304;
                    break;
                case n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER /* 216 */:
                    this.E = sw2Var.m();
                    this.c |= 8388608;
                    break;
                case n36.VERIFY_KIT_EVENT_FIELD_NUMBER /* 224 */:
                    this.F = sw2Var.m();
                    this.c |= 16777216;
                    break;
                case n36.SKATE_EVENT_FIELD_NUMBER /* 232 */:
                    this.G = sw2Var.n();
                    this.c |= 33554432;
                    break;
                case n36.CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER /* 242 */:
                    if (this.H == null) {
                        this.H = new nx();
                    }
                    sw2Var.c(this.H);
                    break;
                case n36.TALK_STREAMER_SESSION_FIELD_NUMBER /* 250 */:
                    this.I = sw2Var.o();
                    this.c |= 67108864;
                    break;
                case n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER /* 256 */:
                    this.J = sw2Var.m();
                    this.c |= 134217728;
                    break;
                case n36.CAMERA_KIT_SESSION_FIELD_NUMBER /* 266 */:
                    if (this.K == null) {
                        this.K = new p8();
                    }
                    sw2Var.c(this.K);
                    break;
                case n36.BITMOJI_APP_AVATAR_TRAIT_ACTION_FIELD_NUMBER /* 274 */:
                    int iA3 = vr5.a(sw2Var, n36.BITMOJI_APP_AVATAR_TRAIT_ACTION_FIELD_NUMBER);
                    String[] strArr = this.L;
                    int length4 = strArr == null ? 0 : strArr.length;
                    int i6 = iA3 + length4;
                    String[] strArr2 = new String[i6];
                    if (length4 != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length4);
                    }
                    while (length4 < i6 - 1) {
                        strArr2[length4] = sw2Var.o();
                        sw2Var.p();
                        length4++;
                    }
                    strArr2[length4] = sw2Var.o();
                    this.L = strArr2;
                    break;
                case n36.CANVAS_API_AGE_GATE_QUERY_FIELD_NUMBER /* 288 */:
                    this.M = sw2Var.d();
                    this.c |= 268435456;
                    break;
                case 296:
                    this.N = sw2Var.d();
                    this.c |= 536870912;
                    break;
                case n36.SNAP_KIT_DATA_FETCH_EVENT_FIELD_NUMBER /* 304 */:
                    this.O = sw2Var.m();
                    this.c |= 1073741824;
                    break;
                case n36.MINI_FORM_PROGRESS_EVENT_FIELD_NUMBER /* 314 */:
                    this.P = sw2Var.o();
                    this.c |= IntCompanionObject.MIN_VALUE;
                    break;
                case n36.AB_WEB_USER_EVENT_FIELD_NUMBER /* 322 */:
                    if (this.Q == null) {
                        this.Q = new zd5();
                    }
                    sw2Var.c(this.Q);
                    break;
                case n36.AB_WEB_PLATFORM_SERVER_TRIGGER_SHADOW_FIELD_NUMBER /* 328 */:
                    this.R = sw2Var.d();
                    this.d |= 1;
                    break;
                default:
                    if (d(sw2Var, iP)) {
                    }
                    break;
            }
        }
        return this;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final void c(py4 py4Var) throws qo4 {
        if ((this.c & 1) != 0) {
            String str = this.e;
            py4Var.w(1, 2);
            py4Var.t(str);
        }
        if (this.f.length > 0) {
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                py4Var.w(2, 0);
                py4Var.z(i2);
                i++;
            }
        }
        if ((this.c & 2) != 0) {
            String str2 = this.g;
            py4Var.w(3, 2);
            py4Var.t(str2);
        }
        if ((this.c & 4) != 0) {
            String str3 = this.h;
            py4Var.w(4, 2);
            py4Var.t(str3);
        }
        if ((this.c & 8) != 0) {
            int i3 = this.i;
            py4Var.w(5, 0);
            py4Var.z(i3);
        }
        if ((this.c & 16) != 0) {
            int i4 = this.j;
            py4Var.w(6, 0);
            py4Var.z(i4);
        }
        hj3 hj3Var = this.k;
        if (hj3Var != null) {
            py4Var.s(7, hj3Var);
        }
        if ((this.c & 32) != 0) {
            int i5 = this.l;
            py4Var.w(8, 0);
            py4Var.z(i5);
        }
        if ((this.c & 64) != 0) {
            int i6 = this.m;
            py4Var.w(9, 0);
            py4Var.z(i6);
        }
        cx5[] cx5VarArr = this.n;
        if (cx5VarArr != null && cx5VarArr.length > 0) {
            int i7 = 0;
            while (true) {
                cx5[] cx5VarArr2 = this.n;
                if (i7 >= cx5VarArr2.length) {
                    break;
                }
                cx5 cx5Var = cx5VarArr2[i7];
                if (cx5Var != null) {
                    py4Var.s(10, cx5Var);
                }
                i7++;
            }
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            py4Var.k(11, this.o);
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            String str4 = this.p;
            py4Var.w(12, 2);
            py4Var.t(str4);
        }
        if ((this.c & 512) != 0) {
            int i8 = this.q;
            py4Var.w(13, 0);
            py4Var.z(i8);
        }
        if ((this.c & 1024) != 0) {
            int i9 = this.r;
            py4Var.w(14, 0);
            py4Var.z(i9);
        }
        if ((this.c & 2048) != 0) {
            String str5 = this.s;
            py4Var.w(15, 2);
            py4Var.t(str5);
        }
        if ((this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            String str6 = this.t;
            py4Var.w(16, 2);
            py4Var.t(str6);
        }
        if ((this.c & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0) {
            String str7 = this.u;
            py4Var.w(17, 2);
            py4Var.t(str7);
        }
        if ((this.c & 16384) != 0) {
            String str8 = this.v;
            py4Var.w(18, 2);
            py4Var.t(str8);
        }
        if ((this.c & 32768) != 0) {
            py4Var.k(19, this.w);
        }
        if ((this.c & 65536) != 0) {
            String str9 = this.x;
            py4Var.w(20, 2);
            py4Var.t(str9);
        }
        if ((this.c & 131072) != 0) {
            int i10 = this.y;
            py4Var.w(21, 0);
            py4Var.z(i10);
        }
        if ((this.c & 262144) != 0) {
            py4Var.x(22, this.z);
        }
        if ((this.c & 524288) != 0) {
            py4Var.k(23, this.A);
        }
        if ((this.c & 1048576) != 0) {
            String str10 = this.B;
            py4Var.w(24, 2);
            py4Var.t(str10);
        }
        if ((this.c & 2097152) != 0) {
            String str11 = this.C;
            py4Var.w(25, 2);
            py4Var.t(str11);
        }
        if ((this.c & 4194304) != 0) {
            String str12 = this.D;
            py4Var.w(26, 2);
            py4Var.t(str12);
        }
        if ((this.c & 8388608) != 0) {
            int i11 = this.E;
            py4Var.w(27, 0);
            py4Var.z(i11);
        }
        if ((this.c & 16777216) != 0) {
            int i12 = this.F;
            py4Var.w(28, 0);
            py4Var.z(i12);
        }
        if ((this.c & 33554432) != 0) {
            py4Var.x(29, this.G);
        }
        nx nxVar = this.H;
        if (nxVar != null) {
            py4Var.s(30, nxVar);
        }
        if ((this.c & 67108864) != 0) {
            String str13 = this.I;
            py4Var.w(31, 2);
            py4Var.t(str13);
        }
        if ((this.c & 134217728) != 0) {
            int i13 = this.J;
            py4Var.w(32, 0);
            py4Var.z(i13);
        }
        p8 p8Var = this.K;
        if (p8Var != null) {
            py4Var.s(33, p8Var);
        }
        String[] strArr = this.L;
        if (strArr != null && strArr.length > 0) {
            int i14 = 0;
            while (true) {
                String[] strArr2 = this.L;
                if (i14 >= strArr2.length) {
                    break;
                }
                String str14 = strArr2[i14];
                if (str14 != null) {
                    py4Var.w(34, 2);
                    py4Var.t(str14);
                }
                i14++;
            }
        }
        if ((this.c & 268435456) != 0) {
            py4Var.k(36, this.M);
        }
        if ((this.c & 536870912) != 0) {
            py4Var.k(37, this.N);
        }
        if ((this.c & 1073741824) != 0) {
            int i15 = this.O;
            py4Var.w(38, 0);
            py4Var.z(i15);
        }
        if ((this.c & IntCompanionObject.MIN_VALUE) != 0) {
            String str15 = this.P;
            py4Var.w(39, 2);
            py4Var.t(str15);
        }
        zd5 zd5Var = this.Q;
        if (zd5Var != null) {
            py4Var.s(40, zd5Var);
        }
        if ((this.d & 1) != 0) {
            py4Var.k(41, this.R);
        }
        super.c(py4Var);
    }
}
