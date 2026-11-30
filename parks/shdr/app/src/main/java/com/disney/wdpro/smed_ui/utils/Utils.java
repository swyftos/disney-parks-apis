package com.disney.wdpro.smed_ui.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.create_party.model.ConfiguredConflictContent;
import com.disney.wdpro.smed_ui.create_party.model.ConflictType;
import com.disney.wdpro.smed_ui.service.model.ConflictMember;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyCreateParty;
import com.disney.wdpro.support.acp.model.HarmonyShare;
import com.disney.wdpro.support.acp.model.HarmonyWallpaper;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.sf.ui.view.UIProperty;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u0013\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\bJ\u0018\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bJ\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fJ:\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010)JB\u0010*\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)J\u0006\u0010.\u001a\u00020!JB\u0010/\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d2\b\u0010(\u001a\u0004\u0018\u00010)J\u001e\u00100\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u000203J\u0018\u00104\u001a\u00020!2\b\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00106\u001a\u00020&J*\u00104\u001a\u00020!2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\u001dJ(\u00108\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\b\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\u001dJ\u0016\u00109\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\bJ\u0016\u0010;\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\bJ\u0016\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020=J&\u0010@\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010A\u001a\u00020B2\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020=J*\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020B2\u0006\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020=2\b\u0010G\u001a\u0004\u0018\u00010)H\u0002J\u000e\u0010H\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u0012J\u0012\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010K\u001a\u00020!2\b\u00106\u001a\u0004\u0018\u00010&J\u0006\u0010O\u001a\u00020=J\u000e\u0010P\u001a\u00020=2\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010Q\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020\bJ\u0018\u0010V\u001a\u00020=2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010W\u001a\u0004\u0018\u00010\bJ\u0018\u0010X\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\u001dH\u0002JF\u0010[\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020]2\u000e\u0010_\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010`2\u0006\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\b2\u0006\u0010c\u001a\u00020\bJ\u0018\u0010d\u001a\u0004\u0018\u00010)2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010e\u001a\u00020fJ&\u0010g\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010e\u001a\u00020f2\u0006\u0010h\u001a\u00020&2\u0006\u0010i\u001a\u00020\u001dJ\u001e\u0010j\u001a\u00020k2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010e\u001a\u00020f2\u0006\u0010l\u001a\u00020mJ \u0010n\u001a\u00020!2\u0006\u0010o\u001a\u00020]2\u0006\u0010p\u001a\u00020q2\b\u0010r\u001a\u0004\u0018\u00010sJ\u000e\u0010t\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020NX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/disney/wdpro/smed_ui/utils/Utils;", "", "<init>", "()V", "PicDir", "Ljava/io/File;", "bitmapMap", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "Lkotlin/collections/HashMap;", "getNormalDate", "Ljava/util/Date;", FacialPassConstants.KEY_REQUEST_SOURCE, "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "context", "Landroid/content/Context;", "getDate", "getCurrentDate", RtspHeaders.DATE, "getVidSuffix", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "getDisplayName", "member", "Lcom/disney/wdpro/smed_ui/service/model/ConflictMember;", "guestName", "dipToPx", "", "dpValue", "", "setScaledImage", "", "itemLayout", "Landroid/widget/LinearLayout;", "iconUrl", "prizeThumbnail", "Landroid/widget/ImageView;", "placeHolder", "drawable", "Landroid/graphics/drawable/Drawable;", "showScaledImage", "imageUrl", UIProperty.width, UIProperty.height, "clearBitmapMap", "showPlaceHolder", "saveToLocal", "bitmap", ActionFloatingViewItem.a, "Landroidx/fragment/app/FragmentActivity;", "loadLocalImage", "path", "imageView", "id", "loadLocalHeaderImage", "getWeek", "pTime", "getMonth", "isCanClick", "", "status", "canRedeem", "setButtonStates", "redeem", "Landroid/widget/Button;", "setButtonState", "redeemButton", "buttonText", "isEnabled", "background", "getScreenRealWidth", "getDisplay", "Landroid/view/Display;", "releaseImageViewResource", "MIN_CLICK_DELAY_TIME", "lastClickTime", "", "isEffectiveClick", "isNetworkConnected", "getPaintTextSize", "paint", "Landroid/graphics/Paint;", "desiredWidth", "content", "hasPermission", "permission", "getPosition", "str", "times", "setMagicalPrizeTimeInfo", "dateTextViewName", "Landroid/widget/TextView;", "magicalDate", "timeBasedReasonCodesList", "", "reason", Constant.START_TIME, "endTime", "getConfigurableBackgroundColorForWallPaper", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "setConfigurableWallPaperImage", "wallPaperIcon", "placeHolderImage", "getConfigurableConflictContent", "Lcom/disney/wdpro/smed_ui/create_party/model/ConfiguredConflictContent;", "conflictType", "Lcom/disney/wdpro/smed_ui/create_party/model/ConflictType;", "setShareTitle", "sharingTitleText", "sharingLayout", "Landroidx/appcompat/widget/LinearLayoutCompat;", "harmonyShare", "Lcom/disney/wdpro/support/acp/model/HarmonyShare;", "showPermissionGuidanceDialog", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Utils {
    private static final int MIN_CLICK_DELAY_TIME = 1500;
    private static long lastClickTime;
    public static final Utils INSTANCE = new Utils();
    private static final File PicDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), HarmonyConstantsKt.PIC_DIR_NAME);
    private static HashMap<String, Bitmap> bitmapMap = new HashMap<>();

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConflictType.values().length];
            try {
                iArr[ConflictType.REPEAT_PARTICIPANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictType.NOT_ENTERED_PARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConflictType.SELF_ADMISSION_TICKET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConflictType.INVALID_TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConflictType.IN_BLACKLIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private Utils() {
    }

    private final Display getDisplay(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
            Intrinsics.checkNotNull(windowManager);
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        return windowManager.getDefaultDisplay();
    }

    private final int getPosition(String str, int times) {
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        int length = charArray.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (charArray[i2] == '/') {
                i++;
            }
            if (i == times) {
                return i2 + 1;
            }
        }
        return 1;
    }

    private final void setButtonState(Button redeemButton, String buttonText, boolean isEnabled, Drawable background) {
        if (redeemButton != null) {
            redeemButton.setText(buttonText);
            redeemButton.setEnabled(isEnabled);
            redeemButton.setBackground(background);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setScaledImage$lambda$1(LinearLayout linearLayout, Context context, String str, ImageView imageView, ImageView imageView2, Drawable drawable) {
        int height = linearLayout.getHeight();
        Utils utils = INSTANCE;
        utils.showScaledImage(context, str, imageView, imageView2, utils.dipToPx(context, 100.0f), height - (utils.dipToPx(context, 12.0f) * 2), drawable);
    }

    public final void clearBitmapMap() {
        HashMap<String, Bitmap> map = bitmapMap;
        if (map == null || map.isEmpty()) {
            return;
        }
        bitmapMap.clear();
    }

    public final int dipToPx(Context context, float dpValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final Drawable getConfigurableBackgroundColorForWallPaper(Context context, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Drawable drawable = context.getDrawable(R.drawable.wallpaper_item_bg);
        String backgroundColor = acpUtils.getHarmonyWallPaper().getBackgroundColor();
        if (TextUtils.isEmpty(backgroundColor)) {
            return drawable;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(backgroundColor));
        return gradientDrawable;
    }

    public final ConfiguredConflictContent getConfigurableConflictContent(Context context, ACPUtils acpUtils, ConflictType conflictType) {
        String string;
        String string2;
        HarmonyCreateParty.ConfigurableErrorMessage alreadyParticipatedErrorMessage;
        String content;
        HarmonyCreateParty.ConfigurableErrorMessage alreadyParticipatedErrorMessage2;
        HarmonyCreateParty.ConfigurableErrorMessage notEnteredErrorMessage;
        HarmonyCreateParty.ConfigurableErrorMessage notEnteredErrorMessage2;
        HarmonyCreateParty.ConfigurableErrorMessage notEligibleErrorMessage;
        HarmonyCreateParty.ConfigurableErrorMessage notEligibleErrorMessage2;
        HarmonyCreateParty.ConfigurableErrorMessage notEligibleErrorMessage3;
        HarmonyCreateParty.ConfigurableErrorMessage notEligibleErrorMessage4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        ConfiguredConflictContent configuredConflictContent = new ConfiguredConflictContent("", "");
        HarmonyCreateParty harmonyCreateParty = acpUtils.getHarmonyCreateParty();
        HarmonyCreateParty.ErrorMessage errorMessage = harmonyCreateParty != null ? harmonyCreateParty.getErrorMessage() : null;
        int i = WhenMappings.$EnumSwitchMapping$0[conflictType.ordinal()];
        if (i == 1) {
            if (errorMessage == null || (alreadyParticipatedErrorMessage2 = errorMessage.getAlreadyParticipatedErrorMessage()) == null || (string = alreadyParticipatedErrorMessage2.getTitle()) == null) {
                string = context.getString(R.string.harmony_conflicts_repeat_participant_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (errorMessage == null || (alreadyParticipatedErrorMessage = errorMessage.getAlreadyParticipatedErrorMessage()) == null || (content = alreadyParticipatedErrorMessage.getContent()) == null) {
                string2 = context.getString(R.string.harmony_conflicts_repeat_participant_description);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                content = string2;
            }
        } else if (i == 2) {
            if (errorMessage == null || (notEnteredErrorMessage2 = errorMessage.getNotEnteredErrorMessage()) == null || (string = notEnteredErrorMessage2.getTitle()) == null) {
                string = context.getString(R.string.harmony_conflicts_not_entered_park_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (errorMessage == null || (notEnteredErrorMessage = errorMessage.getNotEnteredErrorMessage()) == null || (content = notEnteredErrorMessage.getContent()) == null) {
                string2 = context.getString(R.string.harmony_conflicts_not_entered_park_description);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                content = string2;
            }
        } else if (i == 3 || i == 4 || i == 5) {
            if (errorMessage == null || (notEligibleErrorMessage2 = errorMessage.getNotEligibleErrorMessage()) == null || (string = notEligibleErrorMessage2.getTitle()) == null) {
                string = context.getString(R.string.harmony_conflicts_common_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (errorMessage == null || (notEligibleErrorMessage = errorMessage.getNotEligibleErrorMessage()) == null || (content = notEligibleErrorMessage.getContent()) == null) {
                string2 = context.getString(R.string.harmony_conflicts_common_description);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                content = string2;
            }
        } else {
            if (errorMessage == null || (notEligibleErrorMessage4 = errorMessage.getNotEligibleErrorMessage()) == null || (string = notEligibleErrorMessage4.getTitle()) == null) {
                string = context.getString(R.string.harmony_conflicts_common_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (errorMessage == null || (notEligibleErrorMessage3 = errorMessage.getNotEligibleErrorMessage()) == null || (content = notEligibleErrorMessage3.getContent()) == null) {
                content = context.getString(R.string.harmony_conflicts_common_description);
                Intrinsics.checkNotNullExpressionValue(content, "getString(...)");
            }
        }
        configuredConflictContent.setTitle(string);
        configuredConflictContent.setDescription(content);
        return configuredConflictContent;
    }

    public final String getCurrentDate(Context context, Date date) throws ParseException {
        Intrinsics.checkNotNullParameter(date, "date");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date2 = simpleDateFormat.parse(simpleDateFormat.format(date));
        Intrinsics.checkNotNullExpressionValue(date2, "parse(...)");
        String str = new SimpleDateFormat(context != null ? context.getString(R.string.harmony_date_format) : null).format(date2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getDate(Context context, String source) throws ParseException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (TextUtils.isEmpty(source)) {
            return "";
        }
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(source);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        String str = new SimpleDateFormat(context != null ? context.getString(R.string.harmony_date_format) : null).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String getDisplayName(Context context, ConflictMember member) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(member, "member");
        return getDisplayName(context, member.getGuestName(), member.getGuest_xid());
    }

    public final String getDisplayName(Context context, String guestName, String vid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vid, "vid");
        if (guestName == null) {
            guestName = null;
        } else if (guestName.length() == 0) {
            guestName = context.getString(R.string.harmony_vid_prefix);
            Intrinsics.checkNotNullExpressionValue(guestName, "getString(...)");
        }
        return guestName + " " + getVidSuffix(vid);
    }

    public final String getMonth(Context context, String source) throws ParseException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        if (TextUtils.isEmpty(source)) {
            return "";
        }
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(source);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        String str = new SimpleDateFormat(context.getString(R.string.harmony_month_format)).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Date getNormalDate(String source, Time time) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(time, "time");
        if (TextUtils.isEmpty(source)) {
            return null;
        }
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault()).parse(source);
    }

    public final float getPaintTextSize(Paint paint, float desiredWidth, String content) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(content, "content");
        paint.setTextSize(48.0f);
        Rect rect = new Rect();
        paint.getTextBounds(content, 0, content.length(), rect);
        return (desiredWidth * 48.0f) / rect.width();
    }

    public final int getScreenRealWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display display = getDisplay(context);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.x;
    }

    public final String getTime(Context context, String source) throws ParseException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (TextUtils.isEmpty(source)) {
            return "";
        }
        Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").parse(source);
        Intrinsics.checkNotNullExpressionValue(date, "parse(...)");
        if (DateFormat.is24HourFormat(context)) {
            String str = new SimpleDateFormat(HarmonyConstantsKt.TIME_BRIEF).format(date);
            Intrinsics.checkNotNull(str);
            return str;
        }
        String str2 = new SimpleDateFormat(context != null ? context.getString(R.string.harmony_time_slot) : null).format(date);
        Intrinsics.checkNotNull(str2);
        return str2;
    }

    public final String getVidSuffix(String vid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        int length = vid.length();
        if (length < 4) {
            return "";
        }
        String strSubstring = vid.substring(length - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String getWeek(Context context, String pTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pTime, "pTime");
        if (TextUtils.isEmpty(pTime)) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(simpleDateFormat.parse(pTime));
        } catch (ParseException e) {
            ExceptionHandler.normal(e).handleException();
        }
        String str = new SimpleDateFormat(context.getString(R.string.harmony_week_format)).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean hasPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numValueOf = permission != null ? Integer.valueOf(context.checkCallingOrSelfPermission(permission)) : null;
        return numValueOf != null && numValueOf.intValue() == 0;
    }

    public final boolean isCanClick(String status, boolean canRedeem) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true) && canRedeem) {
            return true;
        }
        return (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED, status, true) || StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMED, status, true) || !StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true) || canRedeem) ? false : true;
    }

    public final boolean isEffectiveClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - lastClickTime >= 1500;
        lastClickTime = jCurrentTimeMillis;
        return z;
    }

    public final boolean isNetworkConnected(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public final void loadLocalHeaderImage(Context context, String path, ImageView imageView, int id) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (TextUtils.isEmpty(path)) {
            imageView.setBackground(context.getDrawable(id));
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(path);
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
            if (bitmapDecodeStream != null) {
                int height = bitmapDecodeStream.getHeight();
                int width = bitmapDecodeStream.getWidth();
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                Utils utils = INSTANCE;
                int screenRealWidth = utils.getScreenRealWidth(context);
                layoutParams.width = screenRealWidth;
                if (height == 0 || width == 0) {
                    layoutParams.height = utils.dipToPx(context, 222.0f);
                } else {
                    layoutParams.height = (screenRealWidth * height) / width;
                }
                imageView.setLayoutParams(layoutParams);
                imageView.setBackground(new BitmapDrawable(bitmapDecodeStream));
            } else {
                imageView.setBackground(context.getDrawable(id));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final void loadLocalImage(Context context, String path, ImageView imageView, int id) throws IOException {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (TextUtils.isEmpty(path)) {
            imageView.setBackground(context != null ? context.getDrawable(id) : null);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(path);
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
            if (bitmapDecodeStream != null) {
                imageView.setBackground(new BitmapDrawable(bitmapDecodeStream));
            } else {
                imageView.setBackground(context != null ? context.getDrawable(id) : null);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final void loadLocalImage(String path, ImageView imageView) throws IOException {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (TextUtils.isEmpty(path)) {
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(path);
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
            if (bitmapDecodeStream != null) {
                imageView.setBackground(new BitmapDrawable(bitmapDecodeStream));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final void releaseImageViewResource(ImageView imageView) {
        Drawable drawable;
        Bitmap bitmap;
        if (imageView == null || (drawable = imageView.getDrawable()) == null || !(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled()) {
            return;
        }
        imageView.setImageBitmap(null);
        bitmap.recycle();
    }

    public final void saveToLocal(Context context, Bitmap bitmap, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = System.currentTimeMillis() + FacialPassConstants.PICTURE_FORMAT;
        OutputStream outputStreamOpenOutputStream = null;
        try {
            try {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", str);
                    contentValues.put("mime_type", "image/jpg");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = new StringBuilder();
                    sb.append(jCurrentTimeMillis);
                    contentValues.put("datetaken", sb.toString());
                    contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + HarmonyConstantsKt.PIC_DIR_NAME);
                    contentValues.put("is_pending", (Integer) 0);
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    ContentResolver contentResolver = context.getContentResolver();
                    Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
                    Uri uriInsert = contentResolver.insert(contentUri, contentValues);
                    if (uriInsert != null) {
                        outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                        }
                        MulanBanner.from(context.getString(R.string.harmony_save_success), activity).setBannerType(MulanBanner.BannerType.SUCCESS).setAutoCancelTime(2000).show();
                    }
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Throwable th) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e) {
                            ExceptionHandler.normal(e).handleException();
                        }
                    }
                    throw th;
                }
            } catch (Exception e2) {
                ExceptionHandler.normal(e2).handleException();
                if (outputStreamOpenOutputStream == null) {
                    return;
                }
                outputStreamOpenOutputStream.flush();
                outputStreamOpenOutputStream.close();
            }
        } catch (IOException e3) {
            ExceptionHandler.normal(e3).handleException();
        }
    }

    public final void setButtonStates(Context context, Button redeem, String status, boolean canRedeem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(redeem, "redeem");
        Intrinsics.checkNotNullParameter(status, "status");
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true) && canRedeem) {
            String string = context.getString(R.string.harmony_redeem);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            setButtonState(redeem, string, true, context.getDrawable(R.drawable.redeem_selector));
            return;
        }
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXPIRED, status, true)) {
            String string2 = context.getString(R.string.harmony_expired);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            setButtonState(redeem, string2, false, context.getDrawable(R.drawable.redeemed_button_bg));
            return;
        }
        if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_REDEEMED, status, true)) {
            String string3 = context.getString(R.string.harmony_redeemed);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            setButtonState(redeem, string3, false, context.getDrawable(R.drawable.redeemed_button_bg));
        } else if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_BOOKED, status, true) && !canRedeem) {
            String string4 = context.getString(R.string.harmony_see_detail);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            setButtonState(redeem, string4, true, context.getDrawable(R.drawable.redeem_selector));
        } else if (StringsKt.equals(HarmonyConstantsKt.LUCKY_DRAW_STATUS_EXCEPTION, status, true)) {
            String string5 = context.getString(R.string.harmony_redeem);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            setButtonState(redeem, string5, false, context.getDrawable(R.drawable.redeem_selector));
        }
    }

    public final void setConfigurableWallPaperImage(Context context, ACPUtils acpUtils, ImageView wallPaperIcon, int placeHolderImage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(wallPaperIcon, "wallPaperIcon");
        HarmonyWallpaper.ThumbImage wallpaperThumbImage = acpUtils.getHarmonyWallPaper().getWallpaperThumbImage();
        String imageUrl = wallpaperThumbImage != null ? wallpaperThumbImage.getImageUrl() : null;
        if (TextUtils.isEmpty(imageUrl)) {
            wallPaperIcon.setBackground(context.getDrawable(placeHolderImage));
        } else {
            Picasso.get().load(imageUrl).into(wallPaperIcon);
            wallPaperIcon.setBackground(null);
        }
    }

    public final void setMagicalPrizeTimeInfo(Context context, TextView dateTextViewName, TextView magicalDate, List<String> timeBasedReasonCodesList, String reason, String startTime, String endTime) throws ParseException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTextViewName, "dateTextViewName");
        Intrinsics.checkNotNullParameter(magicalDate, "magicalDate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        List<String> list = timeBasedReasonCodesList;
        if (list == null || list.isEmpty() || !timeBasedReasonCodesList.contains(reason)) {
            dateTextViewName.setText(context.getString(R.string.harmony_valid_util));
            magicalDate.setText(getDate(context, endTime));
            return;
        }
        dateTextViewName.setText(context.getString(R.string.harmony_arrive_between));
        magicalDate.setText(getTime(context, startTime) + " - " + getTime(context, endTime));
    }

    public final void setScaledImage(final Context context, final LinearLayout itemLayout, final String iconUrl, final ImageView prizeThumbnail, final ImageView placeHolder, final Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemLayout, "itemLayout");
        Intrinsics.checkNotNullParameter(prizeThumbnail, "prizeThumbnail");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        itemLayout.post(new Runnable() { // from class: com.disney.wdpro.smed_ui.utils.Utils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Utils.setScaledImage$lambda$1(itemLayout, context, iconUrl, prizeThumbnail, placeHolder, drawable);
            }
        });
    }

    public final void setShareTitle(TextView sharingTitleText, LinearLayoutCompat sharingLayout, HarmonyShare harmonyShare) {
        Intrinsics.checkNotNullParameter(sharingTitleText, "sharingTitleText");
        Intrinsics.checkNotNullParameter(sharingLayout, "sharingLayout");
        if (harmonyShare == null || Intrinsics.areEqual(harmonyShare.getEnableShare(), Boolean.FALSE)) {
            sharingLayout.setVisibility(8);
        } else {
            if (TextUtils.isEmpty(harmonyShare.getShareTitle())) {
                return;
            }
            sharingTitleText.setText(harmonyShare.getShareTitle());
        }
    }

    public final void showPermissionGuidanceDialog(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(context);
        builder.setTitle(context.getString(com.disney.wdpro.support.R.string.accessibility_pop_up_title));
        builder.setMessage(context.getString(R.string.harmony_permission_tip));
        builder.setPositiveButton(context.getString(com.disney.wdpro.support.R.string.mulan_dialog_positive));
        builder.setNegativeButton(context.getString(com.disney.wdpro.support.R.string.dialog_cancel));
        builder.setCancelable(true);
        builder.setHasHtmlText(false);
        builder.setButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.smed_ui.utils.Utils.showPermissionGuidanceDialog.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                com.disney.wdpro.support.util.Utils.goToSettingPage(context);
            }
        });
        builder.show();
    }

    public final void showPlaceHolder(Context context, ImageView prizeThumbnail, String imageUrl, ImageView placeHolder, int width, int height, Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prizeThumbnail, "prizeThumbnail");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        ViewGroup.LayoutParams layoutParams = prizeThumbnail.getLayoutParams();
        layoutParams.height = height;
        layoutParams.width = width;
        prizeThumbnail.setLayoutParams(layoutParams);
        prizeThumbnail.setImageDrawable(drawable);
        if (TextUtils.isEmpty(imageUrl) || !Intrinsics.areEqual(HarmonyConstantsKt.WALLPAPER, imageUrl)) {
            placeHolder.setVisibility(0);
        } else {
            placeHolder.setVisibility(8);
        }
    }

    public final void showScaledImage(final Context context, final String imageUrl, final ImageView prizeThumbnail, final ImageView placeHolder, final int width, final int height, final Drawable drawable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(prizeThumbnail, "prizeThumbnail");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        if (TextUtils.isEmpty(imageUrl) || Intrinsics.areEqual(HarmonyConstantsKt.WALLPAPER, imageUrl)) {
            showPlaceHolder(context, prizeThumbnail, imageUrl, placeHolder, width, height, drawable);
        } else {
            Picasso.get().load(imageUrl).config(Bitmap.Config.RGB_565).into(new Target() { // from class: com.disney.wdpro.smed_ui.utils.Utils$showScaledImage$imageTarget$1
                @Override // com.squareup.picasso.Target
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                    Utils.INSTANCE.showPlaceHolder(context, prizeThumbnail, imageUrl, placeHolder, width, height, drawable);
                }

                @Override // com.squareup.picasso.Target
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    int i;
                    if (bitmap != null) {
                        int width2 = bitmap.getWidth();
                        int height2 = bitmap.getHeight();
                        if (width2 <= 0 || height2 <= 0 || (i = height) <= 0) {
                            return;
                        }
                        int i2 = (i * width2) / height2;
                        if (bitmap.isRecycled()) {
                            ImageView imageView = prizeThumbnail;
                            HashMap map = Utils.bitmapMap;
                            String str = imageUrl;
                            Intrinsics.checkNotNull(str);
                            imageView.setImageBitmap((Bitmap) map.get(str));
                        } else {
                            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, height, true);
                            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                            HashMap map2 = Utils.bitmapMap;
                            String str2 = imageUrl;
                            Intrinsics.checkNotNull(str2);
                            map2.put(str2, bitmapCreateScaledBitmap);
                            prizeThumbnail.setImageBitmap(bitmapCreateScaledBitmap);
                        }
                        placeHolder.setVisibility(8);
                    }
                }

                @Override // com.squareup.picasso.Target
                public void onPrepareLoad(Drawable placeHolderDrawable) {
                }
            });
        }
    }
}
