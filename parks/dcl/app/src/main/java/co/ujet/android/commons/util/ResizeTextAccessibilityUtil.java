package co.ujet.android.commons.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.amp.packet.AMPExtension;

/* JADX INFO: compiled from: ResizeTextAccessibilityUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010 \u001a\u00020!J\u0018\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0002J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J\u000e\u0010-\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!H\u0002J\u000e\u0010/\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J\u000e\u00100\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J\u000e\u00101\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!J(\u00102\u001a\u0002032\u0006\u0010 \u001a\u00020!2\u0006\u0010)\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u00066"}, d2 = {"Lco/ujet/android/commons/util/ResizeTextAccessibilityUtil;", "", "()V", "DEFAULT_FONT_SIZE", "", "FONT_DISPLAY_SIZE_TO_HIDE_ICON", "FONT_SIZE_SUFFIX", "FONT_SIZE_WITH_MAX_DISPLAY_SIZE", "FONT_SIZE_WITH_MEDIUM_DISPLAY_SIZE", "FONT_SIZE_WITH_MIN_DISPLAY_SIZE", "MAX_DISPLAY_SIZE", "MAX_FONT_SIZE", "MEDIUM_DISPLAY_SIZE", "MIN_DISPLAY_SIZE", "MIN_FONT_SIZE", "RESIZE_DISPLAY_SIZE_KEY", "", "RESIZE_FONT_SIZE_KEY", "SHARED_PREFERENCE_KEY", "chatTimestampFontSize", "getChatTimestampFontSize", "()F", "setChatTimestampFontSize", "(F)V", "isFontSizeAdjustedAfterExceeding", "", "()Z", "setFontSizeAdjustedAfterExceeding", "(Z)V", "isFontSizeAdjustedAfterShrunken", "setFontSizeAdjustedAfterShrunken", "getCachedDisplaySize", "context", "Landroid/content/Context;", "getCachedFontSize", "getCachedPreferences", "Landroid/content/SharedPreferences;", "getDisplayDensityScaleFactor", "getFontAndDisplaySize", "getFontScale", "getMaxFontSize", OTUXParamsKeys.OT_UX_FONT_SIZE, AMPExtension.Condition.ATTRIBUTE_NAME, "isDisplaySizeIncreased", "isFontAndDisplaySizeMaxedOut", "isFontSizeExceededLimit", "isFontSizeIncreased", "isFontSizeShrunkenBelowLimit", "isLargeTextAccessibilityEnabled", "isResizeAccessibilityConfigUpdated", "saveResizeAccessibilityConfig", "", "displaySize", "appendFontSuffix", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResizeTextAccessibilityUtil {
    private static final float DEFAULT_FONT_SIZE = 0.0f;
    public static final float FONT_DISPLAY_SIZE_TO_HIDE_ICON = 2.75f;
    private static final float FONT_SIZE_SUFFIX = 1.0E-4f;
    private static final float FONT_SIZE_WITH_MAX_DISPLAY_SIZE = 1.5f;
    private static final float FONT_SIZE_WITH_MEDIUM_DISPLAY_SIZE = 1.6f;
    private static final float FONT_SIZE_WITH_MIN_DISPLAY_SIZE = 1.8f;
    public static final ResizeTextAccessibilityUtil INSTANCE = new ResizeTextAccessibilityUtil();
    private static final float MAX_DISPLAY_SIZE = 1.2f;
    public static final float MAX_FONT_SIZE = 2.0f;
    private static final float MEDIUM_DISPLAY_SIZE = 1.1f;
    private static final float MIN_DISPLAY_SIZE = 1.0f;
    private static final float MIN_FONT_SIZE = 1.0f;
    private static final String RESIZE_DISPLAY_SIZE_KEY = "resize_display_size";
    private static final String RESIZE_FONT_SIZE_KEY = "resize_font_size";
    private static final String SHARED_PREFERENCE_KEY = "co.ujet.android.preferences.app.internal_data";
    private static float chatTimestampFontSize;
    private static boolean isFontSizeAdjustedAfterExceeding;
    private static boolean isFontSizeAdjustedAfterShrunken;

    private final float getMaxFontSize(float fontSize, float condition) {
        return fontSize >= condition ? condition : fontSize;
    }

    private ResizeTextAccessibilityUtil() {
    }

    public final boolean isFontSizeAdjustedAfterExceeding() {
        return isFontSizeAdjustedAfterExceeding;
    }

    public final void setFontSizeAdjustedAfterExceeding(boolean z) {
        isFontSizeAdjustedAfterExceeding = z;
    }

    public final boolean isFontSizeAdjustedAfterShrunken() {
        return isFontSizeAdjustedAfterShrunken;
    }

    public final void setFontSizeAdjustedAfterShrunken(boolean z) {
        isFontSizeAdjustedAfterShrunken = z;
    }

    public final float getChatTimestampFontSize() {
        return chatTimestampFontSize;
    }

    public final void setChatTimestampFontSize(float f) {
        chatTimestampFontSize = f;
    }

    public final boolean isLargeTextAccessibilityEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isFontSizeIncreased(context) || isDisplaySizeIncreased(context);
    }

    public final boolean isFontSizeExceededLimit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fontScale = getFontScale(context);
        float displayDensityScaleFactor = getDisplayDensityScaleFactor(context);
        if (isFontSizeAdjustedAfterExceeding) {
            return true;
        }
        if (fontScale < 2.0f || displayDensityScaleFactor <= 1.0f) {
            return fontScale > 1.0f && displayDensityScaleFactor > MAX_DISPLAY_SIZE;
        }
        return true;
    }

    public final boolean isFontSizeShrunkenBelowLimit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return isFontSizeAdjustedAfterShrunken || getFontScale(context) < 1.0f || getDisplayDensityScaleFactor(context) < 1.0f;
    }

    public final float getMaxFontSize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fontScale = getFontScale(context);
        float displayDensityScaleFactor = getDisplayDensityScaleFactor(context);
        if (displayDensityScaleFactor >= MAX_DISPLAY_SIZE) {
            return getMaxFontSize(fontScale, FONT_SIZE_WITH_MAX_DISPLAY_SIZE);
        }
        if (displayDensityScaleFactor > MEDIUM_DISPLAY_SIZE) {
            return getMaxFontSize(fontScale, FONT_SIZE_WITH_MEDIUM_DISPLAY_SIZE);
        }
        if (displayDensityScaleFactor > 1.0f) {
            return getMaxFontSize(fontScale, FONT_SIZE_WITH_MIN_DISPLAY_SIZE);
        }
        return getMaxFontSize(fontScale, 2.0f);
    }

    public final boolean isFontAndDisplaySizeMaxedOut(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fontScale = getFontScale(context);
        float displayDensityScaleFactor = getDisplayDensityScaleFactor(context);
        if (isFontSizeAdjustedAfterExceeding) {
            return fontScale >= FONT_SIZE_WITH_MAX_DISPLAY_SIZE && displayDensityScaleFactor >= MAX_DISPLAY_SIZE;
        }
        return fontScale >= 2.0f && displayDensityScaleFactor > MAX_DISPLAY_SIZE;
    }

    public final float getFontAndDisplaySize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getDisplayDensityScaleFactor(context) + getFontScale(context);
    }

    public final float getDisplayDensityScaleFactor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().densityDpi / DisplayMetrics.DENSITY_DEVICE_STABLE;
    }

    public final boolean isResizeAccessibilityConfigUpdated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (getCachedFontSize(context) == getFontScale(context) && getCachedDisplaySize(context) == getDisplayDensityScaleFactor(context)) ? false : true;
    }

    public static /* synthetic */ void saveResizeAccessibilityConfig$default(ResizeTextAccessibilityUtil resizeTextAccessibilityUtil, Context context, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        resizeTextAccessibilityUtil.saveResizeAccessibilityConfig(context, f, f2, z);
    }

    public final void saveResizeAccessibilityConfig(Context context, float fontSize, float displaySize, boolean appendFontSuffix) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences cachedPreferences = getCachedPreferences(context);
        if (appendFontSuffix) {
            fontSize += FONT_SIZE_SUFFIX;
        }
        cachedPreferences.edit().putFloat(RESIZE_FONT_SIZE_KEY, fontSize).putFloat(RESIZE_DISPLAY_SIZE_KEY, displaySize).apply();
    }

    private final float getCachedFontSize(Context context) {
        return getCachedPreferences(context).getFloat(RESIZE_FONT_SIZE_KEY, 0.0f);
    }

    private final float getCachedDisplaySize(Context context) {
        return getCachedPreferences(context).getFloat(RESIZE_DISPLAY_SIZE_KEY, 0.0f);
    }

    private final SharedPreferences getCachedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(SHARED_PREFERENCE_KEY, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    private final boolean isDisplaySizeIncreased(Context context) {
        return getDisplayDensityScaleFactor(context) > 1.0f;
    }

    private final boolean isFontSizeIncreased(Context context) {
        return getFontScale(context) > 1.0f;
    }

    private final float getFontScale(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration != null) {
            return configuration.fontScale;
        }
        return 0.0f;
    }
}
