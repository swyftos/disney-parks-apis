package com.snap.camerakit.internal;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class up3 {
    public static final int a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final byte[] f;
    public static HashMap g;
    public static final String[] h;
    public static final String[] i;
    public static final int[] j;

    static {
        int i2 = Build.VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i2;
        f = new byte[0];
        Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        Pattern.compile(".*\\.isml?(?:/(manifest(.*))?)?");
        h = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        i = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        j = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, n36.DEVICE_TOKEN_EVENT_FIELD_NUMBER, n36.LENSSTUDIO_ONBOARDING_PAGE_VIEW_FIELD_NUMBER, n36.STORY_KIT_SNAP_PLAYBACK_PLAYER_SESSION_FIELD_NUMBER, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, n36.VERIFY_KIT_EVENT_FIELD_NUMBER, n36.BITMOJI_APP_ACCOUNT_EMAIL_EVENT_FIELD_NUMBER, n36.CAMERA_KIT_PROFILING_METRICS_EVENT_FIELD_NUMBER, n36.CAMERA_KIT_EXCEPTION_FIELD_NUMBER, n36.LENSSTUDIO_SCRIPTNODE_FAVORITE_FIELD_NUMBER, n36.LENSSTUDIO_MATERIALNODE_ADD_FIELD_NUMBER, n36.CAMERA_KIT_ASSET_VALIDATION_FAILED_FIELD_NUMBER, n36.BITMOJI_APP_FRIENDMOJI_FRIEND_PICKER_EVENT_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_ACTION_FIELD_NUMBER, n36.AB_USER_TRIGGER_FAKE_FIELD_NUMBER, n36.CAMPAIGN_PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_ADD_FRIENDS_TAP_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_DISMISS_FIELD_NUMBER, n36.BITMOJI_APP_SHOP_CONFIRM_CUSTOMIZATIONS_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_SWITCH_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_ONBOARDING_PAGE_EVENT_FIELD_NUMBER, n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER, n36.MERLIN_AUTH_CODE_EXPIRED_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_EMAIL_LOGIN_FIELD_NUMBER, n36.MERLIN_AUTH_GENERIC_ERROR_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER, 130, n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER, n36.MERLIN_AUTH_CONNECTION_ERROR_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_VIEW_FIELD_NUMBER, n36.MERLIN_AUTH_EMAIL_CODE_SUBMIT_FIELD_NUMBER, n36.BITMOJI_APP_B_S_LOGIN_SUCCESS_FIELD_NUMBER, n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER, n36.BITMOJI_APP_AUTH_EVENT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_SUCCESS_IN_P_N_S_FIELD_NUMBER, n36.PUSH_NOTIFICATION_FAILURE_IN_MESH_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_FRIEND_SELECT_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_OPEN_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_ENABLE_FULL_ACCESS_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_OPEN_EMOJI_PICKER_FIELD_NUMBER, n36.REGISTRATION_SERVER_CREATE_ACCOUNT_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_SEARCH_SEQUENCE_FIELD_NUMBER, n36.LENSSTUDIO_PANEL_OPEN_FIELD_NUMBER, n36.BITMOJI_APP_SHOP_OPEN_FIELD_NUMBER, 255, n36.BITMOJI_APP_SETTINGS_CONTACTS_EVENT_FIELD_NUMBER, n36.CAMERA_KIT_LENS_DOWNLOAD_FIELD_NUMBER, n36.BITMOJI_APP_CONTACT_FRIENDMOJI_EVENT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_STARTED_IN_MESH_FIELD_NUMBER, n36.SERVER_OUTBOUND_MESSAGE_FIELD_NUMBER, n36.CAMERA_KIT_SNAP_CREATE_FIELD_NUMBER, n36.CAMERA_KIT_LENS_SPIN_FIELD_NUMBER, n36.BITMOJI_APP_DOWNLOAD_LATENCY_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_FASHION_LAUNCH_FIELD_NUMBER, n36.BITMOJI_APP_CONTENT_PROVIDER_EVENT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_RECEIVED_IN_MESH_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_EXIT_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_SELFIE_ACTION_FIELD_NUMBER, n36.BITMOJI_APP_S_C_LOGIN_TAP_FIELD_NUMBER, n36.MERLIN_AUTH_NO_ACCOUNT_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_WELCOME_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER, n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER, n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER, n36.BITMOJI_APP_B_S_SIGNUP_SUCCESS_FIELD_NUMBER, n36.MERLIN_AUTH_EMAIL_ENTRY_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_BIRTHDAY_SIGNUP_SUCCESS_FIELD_NUMBER, n36.MERLIN_AUTH_SEND_EMAIL_SUBMIT_FIELD_NUMBER, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, pf4.SERVICE_ID_FIELD_NUMBER, 104, 97, 102, 115, 116, n36.LENSSTUDIO_ONBOARDING_COMPLETE_FIELD_NUMBER, n36.SERVER_REQUEST_COF_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER, n36.BITMOJI_APP_B_S_SIGNUP_TAP_FIELD_NUMBER, n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_B_S_LOGIN_TAP_FIELD_NUMBER, n36.BITMOJI_APP_BIRTHDAY_SIGNUP_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_B_S_LOGIN_PAGE_VIEW_FIELD_NUMBER, n36.MERLIN_AUTH_ACCOUNT_FOUND_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_MIRROR_PREDICT_FIELD_NUMBER, n36.BITMOJI_APP_PERCEIVED_OPEN_FIELD_NUMBER, n36.PUSH_NOTIFICATION_SUCCESS_IN_MESH_FIELD_NUMBER, n36.BITMOJI_APP_DISK_CACHE_UTILIZATION_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_GENDER_SELECT_FIELD_NUMBER, n36.SNAP_KIT_DOCS_PAGE_HELPFUL_FIELD_NUMBER, n36.BITMOJI_APP_RESET_PASSWORD_PAGE_VIEW_FIELD_NUMBER, n36.BITMOJI_APP_B_S_LOGIN_AUTHORIZE_USER_SUCCESS_FIELD_NUMBER, n36.TALK_STREAMER_RESOLVE_FIELD_NUMBER, n36.LENSSTUDIO_MATERIALNODE_FAVORITE_FIELD_NUMBER, n36.BITMOJI_APP_SEND_FRIENDMOJI_INVITE_EVENT_FIELD_NUMBER, n36.CAMERA_KIT_LENS_CONTENT_VALIDATION_FAILED_FIELD_NUMBER, n36.SERVER_INBOUND_MESSAGE_FIELD_NUMBER, 226, n36.CAMERA_KIT_ASSET_DOWNLOAD_FIELD_NUMBER, n36.CAMERA_KIT_POSSIBLE_LENS_CRASH_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_SEND_TEXT_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PERMISSIONS_OPEN_FIELD_NUMBER, n36.BITMOJI_APP_SHOP_PRODUCT_SELECT_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_FIELD_NUMBER, n36.BITMOJI_APP_NOTIFICATION_EVENT_FIELD_NUMBER, n36.REGISTRATION_SERVER_DNU_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PICKER_SEARCH_START_FIELD_NUMBER, n36.BITMOJI_APP_FRIEND_PERMISSIONS_ACCEPT_FIELD_NUMBER, n36.STORY_EDIT_MOB_STORY_FIELD_NUMBER, n36.STORY_LEAVE_MOB_STORY_FIELD_NUMBER, 103, 96, n36.LENSSTUDIO_FILEPERMISSIONS_HOME_FIELD_NUMBER, pf4.APP_TYPE_FIELD_NUMBER, n36.PUSH_NOTIFICATION_RECEIVED_IN_EXTENSION_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_BANNER_CLICK_ACTION_FIELD_NUMBER, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, n36.STORY_DELETE_STORY_FIELD_NUMBER, n36.STORY_KIT_SNAP_PLAYBACK_FIELD_NUMBER, n36.LENSSTUDIO_STARTSCREEN_PANEL_ACTION_FIELD_NUMBER, pf4.USER_GUID_FIELD_NUMBER, pf4.COLLECTION_FIELD_NUMBER, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_LAUNCH_FIELD_NUMBER, n36.MERLIN_AUTH_CHECK_EMAIL_PAGE_VIEW_FIELD_NUMBER, n36.MERLIN_AUTH_EMAIL_SUBMIT_FIELD_NUMBER, n36.BITMOJI_APP_S_C_LOGIN_MONO_USER_LOGIN_SUCCESS_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FIELD_NUMBER, n36.MERLIN_AUTH_EVENT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_FAILURE_IN_P_N_S_FIELD_NUMBER, n36.PUSH_NOTIFICATION_RECEIVED_IN_P_N_S_FIELD_NUMBER, n36.MERLIN_AUTH_PASSWORD_SUBMIT_FIELD_NUMBER, n36.MERLIN_AUTH_MAGIC_CODE_PAGE_VIEW_FIELD_NUMBER, n36.MERLIN_AUTH_CONTINUE_WITH_SNAPCHAT_FIELD_NUMBER, n36.BITMOJI_APP_S_C_LOGIN_SUCCESS_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER, n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER, n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER, n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER, n36.BITMOJI_APP_STICKER_IMPRESSION_FIELD_NUMBER, n36.OUR_STORY_SHOW_MY_NAME_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_AVATAR_SAVE_FROM_CREATE_FIELD_NUMBER, n36.BITMOJI_APP_AVATAR_BUILDER_OUTFIT_CHANGE_FIELD_NUMBER, n36.LENSSTUDIO_ISSUE_REPORT_FIELD_NUMBER, n36.BITMOJI_APP_KEYBOARD_EMOJI_SELECT_FIELD_NUMBER, n36.BITMOJI_APP_NAVIGATION_BUTTON_TAP_FIELD_NUMBER, n36.LENSSTUDIO_RESOURCE_EXTERNALEDITOR_FIELD_NUMBER, n36.BITMOJI_APP_ACCOUNT_PHONE_EVENT_FIELD_NUMBER, n36.PUSH_NOTIFICATION_ACCEPTED_IN_MESH_FIELD_NUMBER, n36.SKATE_EVENT_FIELD_NUMBER, n36.CAMERA_KIT_LENS_SWIPE_FIELD_NUMBER, n36.TALK_STREAMER_SESSION_FIELD_NUMBER, n36.LENSSTUDIO_SCRIPTNODE_ADD_FIELD_NUMBER, n36.BITMOJI_APP_FRIENDMOJI_ONBOARDING_EVENT_FIELD_NUMBER, n36.DATA_REWARD_STATUS_FIELD_NUMBER};
    }

    public static String A(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strA = xj3.a(str);
        int i2 = 0;
        String str2 = strA.split("-", 2)[0];
        if (g == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            HashMap map = new HashMap(iSOLanguages.length + h.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            int i3 = 0;
            while (true) {
                String[] strArr = h;
                if (i3 >= strArr.length) {
                    break;
                }
                map.put(strArr[i3], strArr[i3 + 1]);
                i3 += 2;
            }
            g = map;
        }
        String str4 = (String) g.get(str2);
        if (str4 != null) {
            strA = str4 + strA.substring(str2.length());
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strA;
        }
        while (true) {
            String[] strArr2 = i;
            if (i2 >= strArr2.length) {
                return strA;
            }
            if (strA.startsWith(strArr2[i2])) {
                return strArr2[i2 + 1] + strA.substring(strArr2[i2].length());
            }
            i2 += 2;
        }
    }

    public static int a(int i2) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 2;
        }
        if (i2 != 24) {
            return i2 != 32 ? 0 : 805306368;
        }
        return 536870912;
    }

    public static int b(int i2, int i3) {
        if (i2 != 2) {
            if (i2 == 3) {
                return i3;
            }
            if (i2 != 4) {
                if (i2 != 268435456) {
                    if (i2 == 536870912) {
                        return i3 * 3;
                    }
                    if (i2 != 805306368) {
                        throw new IllegalArgumentException();
                    }
                }
            }
            return i3 * 4;
        }
        return i3 * 2;
    }

    public static int c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return -1;
        }
        return audioManager.generateAudioSessionId();
    }

    public static int d(long[] jArr, long j2, boolean z) {
        int i2;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            return ~iBinarySearch;
        }
        while (true) {
            i2 = iBinarySearch + 1;
            if (i2 >= jArr.length || jArr[i2] != j2) {
                break;
            }
            iBinarySearch = i2;
        }
        return z ? iBinarySearch : i2;
    }

    public static long e(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    public static long f(long j2, long j3, long j4) {
        if (j4 >= j3 && j4 % j3 == 0) {
            return j2 / (j4 / j3);
        }
        if (j4 < j3 && j3 % j4 == 0) {
            return (j3 / j4) * j2;
        }
        return (long) (j2 * (j3 / j4));
    }

    public static Handler g() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return new Handler(looperMyLooper, null);
    }

    public static Handler h(Looper looper, e53 e53Var) {
        return new Handler(looper, e53Var);
    }

    public static Handler i(rk0 rk0Var) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            return new Handler(looperMyLooper, rk0Var);
        }
        throw new IllegalStateException();
    }

    public static String j(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            LogInstrumentation.e("Util", bn5.a("Failed to read system property ".concat(str), e2));
            return null;
        }
    }

    public static String k(Locale locale) {
        return a >= 21 ? locale.toLanguageTag() : locale.toString();
    }

    public static String l(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, ox0.b);
    }

    public static /* synthetic */ Thread m(String str, Runnable runnable) {
        return new Thread(null, runnable, str, 0L);
    }

    public static void n(Handler handler, Runnable runnable) {
        if (handler.getLooper().getThread().isAlive()) {
            if (handler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static void o(long[] jArr, long j2) {
        int i2 = 0;
        if (j2 >= 1000000 && j2 % 1000000 == 0) {
            long j3 = j2 / 1000000;
            while (i2 < jArr.length) {
                jArr[i2] = jArr[i2] / j3;
                i2++;
            }
            return;
        }
        if (j2 >= 1000000 || 1000000 % j2 != 0) {
            double d2 = 1000000 / j2;
            while (i2 < jArr.length) {
                jArr[i2] = (long) (jArr[i2] * d2);
                i2++;
            }
            return;
        }
        long j4 = 1000000 / j2;
        while (i2 < jArr.length) {
            jArr[i2] = jArr[i2] * j4;
            i2++;
        }
    }

    public static boolean p(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static Object[] q(int i2, Object[] objArr) {
        if (i2 <= objArr.length) {
            return Arrays.copyOf(objArr, i2);
        }
        throw new IllegalArgumentException();
    }

    public static Object[] r(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    public static int s(long[] jArr, long j2, boolean z) {
        int i2;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i2 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i3 = iBinarySearch - 1;
                if (i3 < 0 || jArr[i3] != j2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i2 = iBinarySearch;
        }
        return z ? Math.max(0, i2) : i2;
    }

    public static long t(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }

    public static Point u(Context context) {
        DisplayManager displayManager;
        int i2 = a;
        Display display = (i2 < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && z(context)) {
            String strJ = i2 < 28 ? j("sys.display-size") : j("vendor.display-size");
            if (!TextUtils.isEmpty(strJ)) {
                try {
                    String[] strArrSplit = strJ.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        if (i3 > 0 && i4 > 0) {
                            return new Point(i3, i4);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                LogInstrumentation.e("Util", "Invalid display size: " + strJ);
            }
            if ("Sony".equals(c) && d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        int i5 = a;
        if (i5 >= 23) {
            Display.Mode mode = display.getMode();
            point.x = mode.getPhysicalWidth();
            point.y = mode.getPhysicalHeight();
            return point;
        }
        if (i5 >= 17) {
            display.getRealSize(point);
            return point;
        }
        display.getSize(point);
        return point;
    }

    public static boolean v(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 536870912 || i2 == 805306368 || i2 == 4;
    }

    public static byte[] w(String str) {
        return str.getBytes(ox0.b);
    }

    public static String[] x() {
        Configuration configuration = Resources.getSystem().getConfiguration();
        String[] strArrSplit = a >= 24 ? configuration.getLocales().toLanguageTags().split(",", -1) : new String[]{k(configuration.locale)};
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            strArrSplit[i2] = A(strArrSplit[i2]);
        }
        return strArrSplit;
    }

    public static ExecutorService y(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.snap.camerakit.internal.tp3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return up3.m(str, runnable);
            }
        });
    }

    public static boolean z(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }
}
