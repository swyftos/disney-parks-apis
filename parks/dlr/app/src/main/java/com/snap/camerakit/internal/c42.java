package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c42 extends dx2 {
    public static volatile c42[] u;
    public int c = 0;
    public String d = Utils.Str.EMPTY_STRING;
    public ra4 e = null;
    public po4 f = null;
    public long g = 0;
    public byte[] h = vr5.c;
    public int i = 0;
    public int j = 0;
    public String k = Utils.Str.EMPTY_STRING;
    public int l = 0;
    public boolean m = false;
    public int[] n = vr5.a;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public boolean r = false;
    public qt1 s = null;
    public int t = 0;

    public c42() {
        this.b = null;
        this.a = -1;
    }

    public static c42[] f() {
        if (u == null) {
            synchronized (a12.b) {
                try {
                    if (u == null) {
                        u = new c42[0];
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return u;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final int a() {
        int[] iArr;
        int iA = super.a();
        if ((this.c & 1) != 0) {
            iA += py4.g(1, this.d);
        }
        ra4 ra4Var = this.e;
        if (ra4Var != null) {
            iA += py4.f(2, ra4Var);
        }
        po4 po4Var = this.f;
        if (po4Var != null) {
            iA += py4.f(3, po4Var);
        }
        if ((this.c & 2) != 0) {
            iA += py4.e(4, this.g);
        }
        if ((this.c & 4) != 0) {
            iA += py4.j(this.h, 5);
        }
        if ((this.c & 8) != 0) {
            iA += py4.b(6, this.i);
        }
        if ((this.c & 16) != 0) {
            iA += py4.b(7, this.j);
        }
        if ((this.c & 32) != 0) {
            iA += py4.g(8, this.k);
        }
        if ((this.c & 64) != 0) {
            iA += py4.b(9, this.l);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            iA = s90.a(10, 1, iA);
        }
        int[] iArr2 = this.n;
        if (iArr2 != null && iArr2.length > 0) {
            int i = 0;
            int iA2 = 0;
            while (true) {
                iArr = this.n;
                if (i >= iArr.length) {
                    break;
                }
                int i2 = iArr[i];
                iA2 += i2 >= 0 ? py4.a(i2) : 10;
                i++;
            }
            iA = iA + iA2 + iArr.length;
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            iA += py4.b(12, this.o);
        }
        if ((this.c & 512) != 0) {
            iA += py4.b(13, this.p);
        }
        if ((this.c & 1024) != 0) {
            iA += py4.b(14, this.q);
        }
        if ((this.c & 2048) != 0) {
            iA = s90.a(15, 1, iA);
        }
        qt1 qt1Var = this.s;
        if (qt1Var != null) {
            iA += py4.f(16, qt1Var);
        }
        return (this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? py4.b(17, this.t) + iA : iA;
    }

    @Override // com.snap.camerakit.internal.dx2
    public final dx2 b(sw2 sw2Var) throws k12 {
        while (true) {
            int iP = sw2Var.p();
            switch (iP) {
                case 0:
                    break;
                case 10:
                    this.d = sw2Var.o();
                    this.c |= 1;
                    break;
                case 18:
                    if (this.e == null) {
                        this.e = new ra4();
                    }
                    sw2Var.c(this.e);
                    break;
                case 26:
                    if (this.f == null) {
                        this.f = new po4();
                    }
                    sw2Var.c(this.f);
                    break;
                case 32:
                    this.g = sw2Var.n();
                    this.c |= 2;
                    break;
                case n36.STREAK_SERVER_EVENT_FIELD_NUMBER /* 42 */:
                    this.h = sw2Var.g();
                    this.c |= 4;
                    break;
                case n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER /* 48 */:
                    this.i = sw2Var.m();
                    this.c |= 8;
                    break;
                case n36.PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 56 */:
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
                            this.j = iM;
                            this.c |= 16;
                            break;
                    }
                    break;
                case n36.CAMPAIGN_PUSH_NOTIFICATION_SUCCESS_FIELD_NUMBER /* 66 */:
                    this.k = sw2Var.o();
                    this.c |= 32;
                    break;
                case n36.SPECTACLES_CONTENT_CAPTURE_SERVER_FIELD_NUMBER /* 72 */:
                    this.l = sw2Var.m();
                    this.c |= 64;
                    break;
                case n36.BITMOJI_APP_OPEN_FIELD_NUMBER /* 80 */:
                    this.m = sw2Var.d();
                    this.c |= n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER;
                    break;
                case 88:
                    int iA = vr5.a(sw2Var, 88);
                    int[] iArr = new int[iA];
                    int i = 0;
                    for (int i2 = 0; i2 < iA; i2++) {
                        if (i2 != 0) {
                            sw2Var.p();
                        }
                        int iM2 = sw2Var.m();
                        if (iM2 == 0 || iM2 == 1 || iM2 == 2 || iM2 == 3) {
                            iArr[i] = iM2;
                            i++;
                        }
                    }
                    if (i != 0) {
                        int[] iArr2 = this.n;
                        int length = iArr2.length;
                        if (length == 0 && i == iA) {
                            this.n = iArr;
                        } else {
                            int[] iArr3 = new int[length + i];
                            if (length != 0) {
                                System.arraycopy(iArr2, 0, iArr3, 0, length);
                            }
                            System.arraycopy(iArr, 0, iArr3, length, i);
                            this.n = iArr3;
                        }
                    }
                    break;
                case 90:
                    int iB = sw2Var.b(sw2Var.m());
                    int i3 = sw2Var.d;
                    int i4 = 0;
                    while (sw2Var.a() > 0) {
                        int iM3 = sw2Var.m();
                        if (iM3 == 0 || iM3 == 1 || iM3 == 2 || iM3 == 3) {
                            i4++;
                        }
                    }
                    if (i4 != 0) {
                        sw2Var.f(i3);
                        int[] iArr4 = this.n;
                        int length2 = iArr4.length;
                        int[] iArr5 = new int[i4 + length2];
                        if (length2 != 0) {
                            System.arraycopy(iArr4, 0, iArr5, 0, length2);
                        }
                        while (sw2Var.a() > 0) {
                            int iM4 = sw2Var.m();
                            if (iM4 == 0 || iM4 == 1 || iM4 == 2 || iM4 == 3) {
                                iArr5[length2] = iM4;
                                length2++;
                            }
                        }
                        this.n = iArr5;
                    }
                    sw2Var.f = iB;
                    sw2Var.q();
                    break;
                case 96:
                    this.o = sw2Var.m();
                    this.c |= n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER;
                    break;
                case 104:
                    int iM5 = sw2Var.m();
                    switch (iM5) {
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
                            this.p = iM5;
                            this.c |= 512;
                            break;
                    }
                    break;
                case 112:
                    this.q = sw2Var.m();
                    this.c |= 1024;
                    break;
                case n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER /* 120 */:
                    this.r = sw2Var.d();
                    this.c |= 2048;
                    break;
                case 130:
                    if (this.s == null) {
                        this.s = new qt1();
                    }
                    sw2Var.c(this.s);
                    break;
                case n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER /* 136 */:
                    this.t = sw2Var.m();
                    this.c |= ConstantsKt.DEFAULT_BLOCK_SIZE;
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
            String str = this.d;
            py4Var.w(1, 2);
            py4Var.t(str);
        }
        ra4 ra4Var = this.e;
        if (ra4Var != null) {
            py4Var.s(2, ra4Var);
        }
        po4 po4Var = this.f;
        if (po4Var != null) {
            py4Var.s(3, po4Var);
        }
        if ((this.c & 2) != 0) {
            py4Var.x(4, this.g);
        }
        if ((this.c & 4) != 0) {
            py4Var.u(this.h, 5);
        }
        if ((this.c & 8) != 0) {
            int i = this.i;
            py4Var.w(6, 0);
            py4Var.z(i);
        }
        if ((this.c & 16) != 0) {
            int i2 = this.j;
            py4Var.w(7, 0);
            py4Var.z(i2);
        }
        if ((this.c & 32) != 0) {
            String str2 = this.k;
            py4Var.w(8, 2);
            py4Var.t(str2);
        }
        if ((this.c & 64) != 0) {
            int i3 = this.l;
            py4Var.w(9, 0);
            py4Var.z(i3);
        }
        if ((this.c & n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER) != 0) {
            py4Var.k(10, this.m);
        }
        if (this.n.length > 0) {
            int i4 = 0;
            while (true) {
                int[] iArr = this.n;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = iArr[i4];
                py4Var.w(11, 0);
                py4Var.z(i5);
                i4++;
            }
        }
        if ((this.c & n36.BITMOJI_APP_SHARE_LATENCY_FIELD_NUMBER) != 0) {
            int i6 = this.o;
            py4Var.w(12, 0);
            py4Var.z(i6);
        }
        if ((this.c & 512) != 0) {
            int i7 = this.p;
            py4Var.w(13, 0);
            py4Var.z(i7);
        }
        if ((this.c & 1024) != 0) {
            int i8 = this.q;
            py4Var.w(14, 0);
            py4Var.z(i8);
        }
        if ((this.c & 2048) != 0) {
            py4Var.k(15, this.r);
        }
        qt1 qt1Var = this.s;
        if (qt1Var != null) {
            py4Var.s(16, qt1Var);
        }
        if ((this.c & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0) {
            int i9 = this.t;
            py4Var.w(17, 0);
            py4Var.z(i9);
        }
        super.c(py4Var);
    }
}
