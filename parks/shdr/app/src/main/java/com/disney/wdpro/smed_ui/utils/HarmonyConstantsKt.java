package com.disney.wdpro.smed_ui.utils;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0013\u001a\u0010\u00103\u001a\u00020\u00012\b\u00104\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0018X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\"X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010%\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010&\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010'\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010(\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010)\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010*\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010+\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010,\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010-\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010.\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010/\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00100\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00101\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u00102\u001a\u00020\u001eX\u0086T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"REALLY_SESSION", "", "KEY_REQUEST_SWID", "KEY_REQUEST_VIDS", "WALLPAPERIMAGEULR", "WALLPAPERDATE", "PASTDETAILDATA", "PARTY_MEMBER_MODELS", "PARTY_MEMBER_CONFLICTS", "RESULTHEADERHEIGHT", "", "PIC_DIR_NAME", "RESPONSE_SUCCESS", "LUCKY_DRAW_HISTORY_SINGLE", "LUCKY_DRAW_HISTORY_BUNDLE", "LUCKY_DRAW_HISTORY_GENERAL", "LUCKY_DRAW_RESULT_SINGLE", "LUCKY_RESULT_GENERAL", "LUCKY_RESULT_WALLPAPER", "LUCKYHISTORYTYPE", "LUCKY_DRAW_PAST_PRIZE_WIDTH", "LUCKY_DRAW_PAST_PRIZE_HEIGHT", "WALL_PAPER_BG_RATE", "WALL_PAPER_AUTOGRAPH_RATE", "", "WALL_PAPER_TEXTY_RATE", "WALL_PAPER_AUTOGRAPH_HORIZONTAL_MARGIN", "WALL_PAPER_AUTOGRAPH_MIN_TEXTSIZE", "SHARE_DIALOG_TEXT_RATE", "THUMBNAIL_PADDING", "", "THUMBNAIL_DEFAULT_WIDTH", "BANNER_AUTO_CANCEL_TIME", "HISTORY_VIEW_SHOW_DELAY_TIME", "", "LUCKY_DRAW_STATUS_BOOKED", "LUCKY_DRAW_STATUS_EXPIRED", "LUCKY_DRAW_STATUS_REDEEMED", "LUCKY_DRAW_STATUS_ACTIVED", "LUCKY_DRAW_STATUS_REDEEMEDS", "LUCKY_DRAW_STATUS_EXCEPTION", "LUCKY_DRAW_STATUS_IN_QUEUE", "DATE_FORMAT_NORMAL", "TIME_FORMAT_NORMAL", "TIME_BRIEF", "STORAGE_PERMISSION_NAME", "WALLPAPER", "QUERY_HISTORY_KEY", "QUERY_CURRENT", "QUERY_HISTORY", "CURRENT_HISTORY_FRAGMENTS_SIZE", "getSmedServiceHost", NotificationCompat.CATEGORY_SERVICE, "smed-ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class HarmonyConstantsKt {
    public static final int BANNER_AUTO_CANCEL_TIME = 2000;
    public static final int CURRENT_HISTORY_FRAGMENTS_SIZE = 2;
    public static final String DATE_FORMAT_NORMAL = "yyyy-MM-dd";
    public static final long HISTORY_VIEW_SHOW_DELAY_TIME = 200;
    public static final String KEY_REQUEST_SWID = "swid";
    public static final String KEY_REQUEST_VIDS = "vids";
    public static final String LUCKYHISTORYTYPE = "Online";
    public static final String LUCKY_DRAW_HISTORY_BUNDLE = "BUNDLE_MAGIC_PASS";
    public static final String LUCKY_DRAW_HISTORY_GENERAL = "GENERAL";
    public static final String LUCKY_DRAW_HISTORY_SINGLE = "SINGLE_MAGIC_PASS";
    public static final float LUCKY_DRAW_PAST_PRIZE_HEIGHT = 16.0f;
    public static final float LUCKY_DRAW_PAST_PRIZE_WIDTH = 92.0f;
    public static final String LUCKY_DRAW_RESULT_SINGLE = "Single Magic Pass";
    public static final String LUCKY_DRAW_STATUS_ACTIVED = "ACTIVED";
    public static final String LUCKY_DRAW_STATUS_BOOKED = "BOOKED";
    public static final String LUCKY_DRAW_STATUS_EXCEPTION = "EXCEPTION";
    public static final String LUCKY_DRAW_STATUS_EXPIRED = "EXPIRED";
    public static final String LUCKY_DRAW_STATUS_IN_QUEUE = "In Queue";
    public static final String LUCKY_DRAW_STATUS_REDEEMED = "Redeemed";
    public static final String LUCKY_DRAW_STATUS_REDEEMEDS = "REDEEMED";
    public static final String LUCKY_RESULT_GENERAL = "Physical Prize";
    public static final String LUCKY_RESULT_WALLPAPER = "wallpaper Prize";
    public static final String PARTY_MEMBER_CONFLICTS = "party_member_conflicts";
    public static final String PARTY_MEMBER_MODELS = "party_member_models";
    public static final String PASTDETAILDATA = "past_detail_data";
    public static final String PIC_DIR_NAME = "MagicalPhotos";
    public static final String QUERY_CURRENT = "false";
    public static final String QUERY_HISTORY = "true";
    public static final String QUERY_HISTORY_KEY = "queryHistory";
    public static final String REALLY_SESSION = "requestId";
    public static final String RESPONSE_SUCCESS = "success";
    public static final float RESULTHEADERHEIGHT = 222.0f;
    public static final float SHARE_DIALOG_TEXT_RATE = 0.137f;
    public static final String STORAGE_PERMISSION_NAME = "android.permission.WRITE_EXTERNAL_STORAGE";
    public static final int THUMBNAIL_DEFAULT_WIDTH = 100;
    public static final int THUMBNAIL_PADDING = 12;
    public static final String TIME_BRIEF = "HH:mm";
    public static final String TIME_FORMAT_NORMAL = "yyyy-MM-dd'T'HH:mm:ss";
    public static final String WALLPAPER = "wallpaper";
    public static final String WALLPAPERDATE = "lucky_date";
    public static final String WALLPAPERIMAGEULR = "autograph";
    public static final float WALL_PAPER_AUTOGRAPH_HORIZONTAL_MARGIN = 88.0f;
    public static final float WALL_PAPER_AUTOGRAPH_MIN_TEXTSIZE = 48.0f;
    public static final double WALL_PAPER_AUTOGRAPH_RATE = 1.627d;
    public static final float WALL_PAPER_BG_RATE = 1.4f;
    public static final float WALL_PAPER_TEXTY_RATE = 0.882f;

    public static final String getSmedServiceHost(String str) {
        return Intrinsics.areEqual(SmedService.Harmony.getPath(), str) ? str : SmedService.Smed.getPath();
    }
}
