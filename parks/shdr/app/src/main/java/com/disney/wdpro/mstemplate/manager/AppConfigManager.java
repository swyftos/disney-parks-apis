package com.disney.wdpro.mstemplate.manager;

import android.app.LocaleManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\"J\u000e\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020+J\u000e\u00100\u001a\u0002012\u0006\u0010-\u001a\u00020\"J\u0006\u00102\u001a\u00020\u001eJ\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u001eJ\u0006\u00106\u001a\u00020\fJ\u000e\u00107\u001a\u0002042\u0006\u00108\u001a\u00020\fJ\u0006\u00109\u001a\u00020\fJ\u000e\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020\fJ\u0006\u0010<\u001a\u00020\u0010J\u000e\u0010=\u001a\u0002042\u0006\u0010>\u001a\u00020\u0010J\u0006\u0010?\u001a\u00020\u0013J\u000e\u0010@\u001a\u0002042\u0006\u0010A\u001a\u00020\u0013J\u0006\u0010B\u001a\u00020\u0013J\u000e\u0010C\u001a\u0002042\u0006\u0010D\u001a\u00020\u0013J\u0006\u0010E\u001a\u00020\fJ\u000e\u0010F\u001a\u0002042\u0006\u0010G\u001a\u00020\fJ\u0006\u0010H\u001a\u00020\u001eJ\u0006\u0010I\u001a\u000204R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 *\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'¨\u0006J"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/AppConfigManager;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_LANGUAGE", "KEY_HAS_READ_AGREEMENT", "COMPILE_VIDEO_BITRATE_GRADE", "COMPILE_VIDEO_RESOLUTION_GRADE", "COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT_KEY", "COMPILE_DEFAULT_BITRATE_GRADE_MEDIUM", "", "COMPILE_VIDEO_DEFAULT_RESOLUTION_GRADE", "COMPILE_VIDEO_FRAME_INTERVAL_SEC", "COMPILE_VIDEO_FRAME_INTERVAL_SEC_NUM", "", "COMPILE_VIDEO_PROGRESS_RATIO", "COMPILE_VIDEO_DEFAULT_PROGRESS_RATIO", "", "COMPILE_VIDEO_DEFAULT_COVER_TRIM_OUT", "COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT", "COMPILE_VIDEO_COMPILE_FPS", "COMPILE_VIDEO_COMPILE_FPS_20", "COMPILE_VIDEO_COMPILE_FPS_25", "COMPILE_VIDEO_COMPILE_FPS_30", "COMPILE_VIDEO_COMPILE_FPS_40", "COMPILE_VIDEO_COMPILE_FPS_60", "getLicPath", "needConvert", "", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "getPrefs", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "sharedPreferences", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "Lkotlin/Lazy;", "init", "Ljava/util/Locale;", "getCurrentLanguage", "context", "updateLanguage", "newLocale", "setAppLocale", "Landroid/content/ContextWrapper;", "hasReadAgreement", "setReadAgreement", "", "read", "getCompileVideoBitrateGrade", "setCompileVideoBitrateGrade", "videoBitrateGrade", "getCompileVideoResolutionGrade", "setCompileVideoResolutionGrade", "videoResolutionGrade", "getCompileVideoFrameIntervalSec", "setCompileVideoFrameIntervalSec", "compileVideoFrameIntervalSecNum", "getCompileVideoProgressRatio", "setCompileVideoProgressRatio", "compileVideoProgressRatio", "getCompileDefaultImageMaxWidthHeightKey", "setCompileDefaultImageMaxWidthHeightKey", "defaultImageMaxWidthHeight", "getCompileVideoCompileFps", "setCompileVideoCompileFps", "compileVideoCompileFps", "isZh", "reset", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppConfigManager {
    private static final int COMPILE_DEFAULT_BITRATE_GRADE_MEDIUM = 1;
    public static final float COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT = 500.0f;
    private static final String COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT_KEY = "default_image_max_width_height";
    private static final String COMPILE_VIDEO_BITRATE_GRADE = "video_bitrate_grade";
    private static final String COMPILE_VIDEO_COMPILE_FPS = "compile_video_compile_fps";
    public static final int COMPILE_VIDEO_COMPILE_FPS_20 = 20;
    public static final int COMPILE_VIDEO_COMPILE_FPS_25 = 25;
    public static final int COMPILE_VIDEO_COMPILE_FPS_30 = 30;
    public static final int COMPILE_VIDEO_COMPILE_FPS_40 = 40;
    public static final int COMPILE_VIDEO_COMPILE_FPS_60 = 60;
    public static final long COMPILE_VIDEO_DEFAULT_COVER_TRIM_OUT = 500000;
    private static final float COMPILE_VIDEO_DEFAULT_PROGRESS_RATIO = 0.9f;
    private static final int COMPILE_VIDEO_DEFAULT_RESOLUTION_GRADE = 3;
    private static final String COMPILE_VIDEO_FRAME_INTERVAL_SEC = "video_frame_interval_sec";
    private static final long COMPILE_VIDEO_FRAME_INTERVAL_SEC_NUM = 1000000;
    private static final String COMPILE_VIDEO_PROGRESS_RATIO = "compile_video_progress_ratio";
    private static final String COMPILE_VIDEO_RESOLUTION_GRADE = "video_resolution_grade";
    private static final String KEY_HAS_READ_AGREEMENT = "has_read_agreement";
    private static final String KEY_LANGUAGE = "language_code";
    private static final String PREFS_NAME = "app_config_manager_prefs";
    public static final AppConfigManager INSTANCE = new AppConfigManager();

    /* JADX INFO: renamed from: sharedPreferences$delegate, reason: from kotlin metadata */
    private static final Lazy sharedPreferences = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mstemplate.manager.AppConfigManager$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: invoke */
        public final Object mo3339invoke() {
            return AppConfigManager.sharedPreferences_delegate$lambda$0();
        }
    });

    private AppConfigManager() {
    }

    private final SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences(PREFS_NAME, 0);
    }

    private final SharedPreferences getSharedPreferences() {
        Object value = sharedPreferences.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences sharedPreferences_delegate$lambda$0() {
        return INSTANCE.getPrefs(VideoTemplateContext.INSTANCE.getInstance().getContext());
    }

    public final float getCompileDefaultImageMaxWidthHeightKey() {
        return getSharedPreferences().getFloat(COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT_KEY, 500.0f);
    }

    public final int getCompileVideoBitrateGrade() {
        return getSharedPreferences().getInt(COMPILE_VIDEO_BITRATE_GRADE, 1);
    }

    public final int getCompileVideoCompileFps() {
        return getSharedPreferences().getInt(COMPILE_VIDEO_COMPILE_FPS, 30);
    }

    public final long getCompileVideoFrameIntervalSec() {
        return getSharedPreferences().getLong(COMPILE_VIDEO_FRAME_INTERVAL_SEC, 1000000L);
    }

    public final float getCompileVideoProgressRatio() {
        return getSharedPreferences().getFloat(COMPILE_VIDEO_PROGRESS_RATIO, COMPILE_VIDEO_DEFAULT_PROGRESS_RATIO);
    }

    public final int getCompileVideoResolutionGrade() {
        return getSharedPreferences().getInt(COMPILE_VIDEO_RESOLUTION_GRADE, 3);
    }

    public final Locale getCurrentLanguage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = getPrefs(context).getString(KEY_LANGUAGE, null);
        if (string != null) {
            return new Locale(string);
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    public final String getLicPath() {
        return "assets:/meishesdk.lic";
    }

    public final boolean hasReadAgreement() {
        return getSharedPreferences().getBoolean(KEY_HAS_READ_AGREEMENT, false);
    }

    public final Locale init() {
        String string = getSharedPreferences().getString(KEY_LANGUAGE, null);
        if (string != null) {
            return new Locale(string);
        }
        Locale locale = Locale.getDefault();
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putString(KEY_LANGUAGE, locale.getLanguage());
        editor.apply();
        Intrinsics.checkNotNull(locale);
        return locale;
    }

    public final boolean isZh() {
        String language = getCurrentLanguage(VideoTemplateContext.INSTANCE.getInstance().getContext()).getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return StringsKt.endsWith$default(language, "zh", false, 2, (Object) null);
    }

    public final boolean needConvert() {
        return true;
    }

    public final void reset() {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.clear();
        editor.apply();
    }

    public final ContextWrapper setAppLocale(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Locale currentLanguage = getCurrentLanguage(context);
        if (Build.VERSION.SDK_INT < 33) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(currentLanguage);
            return new ContextWrapper(context.createConfigurationContext(configuration));
        }
        LocaleManager localeManagerM = AppConfigManager$$ExternalSyntheticApiModelOutline1.m(context.getSystemService(AppConfigManager$$ExternalSyntheticApiModelOutline0.m()));
        if (localeManagerM != null) {
            localeManagerM.setApplicationLocales(new LocaleList(currentLanguage));
        }
        return new ContextWrapper(context);
    }

    public final void setCompileDefaultImageMaxWidthHeightKey(float defaultImageMaxWidthHeight) {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        if (defaultImageMaxWidthHeight < 0.0f) {
            defaultImageMaxWidthHeight = 0.0f;
        }
        editor.putFloat(COMPILE_DEFAULT_IMAGE_MAX_WIDTH_HEIGHT_KEY, defaultImageMaxWidthHeight);
        editor.apply();
    }

    public final void setCompileVideoBitrateGrade(int videoBitrateGrade) {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(COMPILE_VIDEO_BITRATE_GRADE, videoBitrateGrade);
        editor.apply();
    }

    public final void setCompileVideoCompileFps(int compileVideoCompileFps) {
        if (compileVideoCompileFps != 20 && compileVideoCompileFps != 25 && compileVideoCompileFps != 30 && compileVideoCompileFps != 40 && compileVideoCompileFps != 60) {
            compileVideoCompileFps = 30;
        }
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(COMPILE_VIDEO_COMPILE_FPS, compileVideoCompileFps);
        editor.apply();
    }

    public final void setCompileVideoFrameIntervalSec(long compileVideoFrameIntervalSecNum) {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putLong(COMPILE_VIDEO_FRAME_INTERVAL_SEC, compileVideoFrameIntervalSecNum);
        editor.apply();
    }

    public final void setCompileVideoProgressRatio(float compileVideoProgressRatio) {
        float f = compileVideoProgressRatio <= 0.0f ? 0.1f : compileVideoProgressRatio;
        if (compileVideoProgressRatio >= 1.0f) {
            f = 1.0f;
        }
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putFloat(COMPILE_VIDEO_PROGRESS_RATIO, f);
        editor.apply();
    }

    public final void setCompileVideoResolutionGrade(int videoResolutionGrade) {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(COMPILE_VIDEO_RESOLUTION_GRADE, videoResolutionGrade);
        editor.apply();
    }

    public final void setReadAgreement(boolean read) {
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean(KEY_HAS_READ_AGREEMENT, read);
        editor.apply();
    }

    public final boolean updateLanguage(Locale newLocale) {
        Intrinsics.checkNotNullParameter(newLocale, "newLocale");
        if (Intrinsics.areEqual(getSharedPreferences().getString(KEY_LANGUAGE, null), newLocale.getLanguage())) {
            return false;
        }
        SharedPreferences.Editor editor = getSharedPreferences().edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putString(KEY_LANGUAGE, newLocale.getLanguage());
        editor.apply();
        setAppLocale(VideoTemplateContext.INSTANCE.getInstance().getContext());
        return true;
    }
}
