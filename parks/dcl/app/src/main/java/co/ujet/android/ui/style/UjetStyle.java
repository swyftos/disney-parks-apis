package co.ujet.android.ui.style;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.core.graphics.ColorUtils;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.R;
import co.ujet.android.ui.util.DesignUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jivesoftware.smackx.reference.element.ReferenceElement;

/* JADX INFO: compiled from: UjetStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b)\u0018\u0000 «\u00012\u00020\u0001:\u0002«\u0001B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u008d\u0001\u001a\u00020\r2\u0007\u0010\u008e\u0001\u001a\u00020\rJ\u0010\u0010\u008d\u0001\u001a\u00020\r2\u0007\u0010\u008e\u0001\u001a\u00020\u0013J\u0010\u0010\u008f\u0001\u001a\u00020\u00132\u0007\u0010\u0090\u0001\u001a\u00020\u0013J\u0007\u0010\u0091\u0001\u001a\u00020\rJ\u0007\u0010\u0092\u0001\u001a\u00020\u0013J\u0007\u0010\u0093\u0001\u001a\u00020\u0013J\u0007\u0010\u0094\u0001\u001a\u00020\u0013J\u0007\u0010\u0095\u0001\u001a\u00020\u0013J\u0007\u0010\u0096\u0001\u001a\u00020\u0013J\u0007\u0010\u0097\u0001\u001a\u00020\u0013J\u0007\u0010\u0098\u0001\u001a\u00020\u0013J\u0007\u0010\u0099\u0001\u001a\u00020\u0013J\u0007\u0010\u009a\u0001\u001a\u00020\u0013J\u0007\u0010\u009b\u0001\u001a\u00020\u0013J\u0007\u0010\u009c\u0001\u001a\u00020\u0013J\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0083\u0001J\u0007\u0010\u009e\u0001\u001a\u00020\u0013J\u0010\u0010\u009f\u0001\u001a\u00020\u00132\u0007\u0010 \u0001\u001a\u00020\u0013J\u000f\u00101\u001a\u00020\u00132\u0007\u0010¡\u0001\u001a\u00020\u0013J\u0012\u0010¢\u0001\u001a\u00020\u00132\u0007\u0010£\u0001\u001a\u00020\u0013H\u0002J\u0010\u0010¤\u0001\u001a\u00020\u00132\u0007\u0010¥\u0001\u001a\u00020[J\u001d\u0010¦\u0001\u001a\u0004\u0018\u00010=2\u0007\u0010§\u0001\u001a\u00020\u00072\u0007\u0010¨\u0001\u001a\u00020\u0013H\u0002J\u0010\u0010©\u0001\u001a\u00020\r2\u0007\u0010ª\u0001\u001a\u00020\rR\u0016\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u001c\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u001e\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010 \u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b#\u0010\u0015R\u0011\u0010$\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b%\u0010\u0015R\u0011\u0010&\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0015R\u0014\u0010*\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u0011\u0010,\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b-\u0010\u0015R\u0011\u0010.\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b/\u0010\u0015R\u0011\u00100\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b1\u0010\u0015R\u0011\u00102\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b3\u0010\u0015R\u0011\u00104\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b5\u0010\u0015R\u0011\u00106\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0014\u00108\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u0014\u0010:\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0015R\u0013\u0010<\u001a\u0004\u0018\u00010=8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010@\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bA\u0010\u0015R\u0011\u0010B\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bC\u0010\u0015R\u0013\u0010D\u001a\u0004\u0018\u00010E8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0013\u0010H\u001a\u0004\u0018\u00010=8F¢\u0006\u0006\u001a\u0004\bI\u0010?R\u0011\u0010J\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bK\u0010\u0015R\u0011\u0010L\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bM\u0010\u0015R\u0011\u0010N\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bO\u0010\u0015R\u0011\u0010P\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bQ\u0010\u0015R\u0016\u0010R\u001a\n \u000b*\u0004\u0018\u00010S0SX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010T\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bU\u0010\u0015R\u0011\u0010V\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bW\u0010\u0015R\u0011\u0010X\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bY\u0010\u0015R\u0011\u0010Z\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\bZ\u0010\\R\u0011\u0010]\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\b]\u0010\\R\u0011\u0010^\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b_\u0010\u0015R\u0011\u0010`\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\ba\u0010\u0015R\u0011\u0010b\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bc\u0010\u0015R\u0011\u0010d\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\be\u0010\u0015R\u0011\u0010f\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bg\u0010\u0015R\u0011\u0010h\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bi\u0010\u0015R\u0011\u0010j\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bk\u0010\u0015R\u0011\u0010l\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bm\u0010\u0015R\u0011\u0010n\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bo\u0010\u0015R\u0011\u0010p\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bq\u0010\u0015R\u0011\u0010r\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bs\u0010\u0015R\u0011\u0010t\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bu\u0010\u0015R\u0011\u0010v\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\bw\u0010\u0015R\u0011\u0010x\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\by\u0010\u0015R\u0011\u0010z\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b{\u0010\u0015R\u0011\u0010|\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b}\u0010\u0015R\u0011\u0010~\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0015R\u0013\u0010\u0080\u0001\u001a\u00020\u00138F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0015R\u0017\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0083\u00018F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0013\u0010\u0089\u0001\u001a\u00020\u00138F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010\u0015R\u0013\u0010\u008b\u0001\u001a\u00020\u00138F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010\u0015¨\u0006¬\u0001"}, d2 = {"Lco/ujet/android/ui/style/UjetStyle;", "", "context", "Landroid/content/Context;", "configuration", "Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;", "attrsArrayLight", "Landroid/content/res/TypedArray;", "attrsArrayDark", "(Landroid/content/Context;Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;Landroid/content/res/TypedArray;Landroid/content/res/TypedArray;)V", "applicationContext", "kotlin.jvm.PlatformType", "buttonRadius", "", "getButtonRadius", "()F", "cachedDimensions", "", "channelBorderColor", "", "getChannelBorderColor", "()I", "channelIconColor", "getChannelIconColor", "chatEndUserMessageTopBubbleColor", "getChatEndUserMessageTopBubbleColor", "chatFooterBackgroundColor", "getChatFooterBackgroundColor", "chatHumanAgentMessageBubbleBorderColor", "getChatHumanAgentMessageBubbleBorderColor", "chatHumanAgentMessageBubbleColor", "getChatHumanAgentMessageBubbleColor", "chatTypingIndicatorColor", "getChatTypingIndicatorColor", "chatVirtualAgentInlineButtonBackgroundColor", "getChatVirtualAgentInlineButtonBackgroundColor", "chatVirtualAgentMessageBubbleBorderColor", "getChatVirtualAgentMessageBubbleBorderColor", "chatVirtualAgentMessageBubbleColor", "getChatVirtualAgentMessageBubbleColor", "colorBackground", "getColorBackground", "colorBackgroundDark", "getColorBackgroundDark", "colorDanger", "getColorDanger", "colorError", "getColorError", "colorPrimary", "getColorPrimary", "colorPrimaryDark", "getColorPrimaryDark", "colorPrimaryLight", "getColorPrimaryLight", "colorText", "getColorText", "colorWindowBackground", "getColorWindowBackground", "colorWindowBackgroundDark", "getColorWindowBackgroundDark", "companyLogo", "Landroid/graphics/drawable/Drawable;", "getCompanyLogo", "()Landroid/graphics/drawable/Drawable;", "contentCardButtonDisableSecondaryBackgroundColor", "getContentCardButtonDisableSecondaryBackgroundColor", "contentCardButtonSecondaryBackgroundColor", "getContentCardButtonSecondaryBackgroundColor", "customStylesOptions", "Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "getCustomStylesOptions", "()Lco/ujet/android/modulemanager/common/ui/UjetStylesOptions;", "defaultAvatar", "getDefaultAvatar", "dialogBackgroundColor", "getDialogBackgroundColor", "dialogTextColor", "getDialogTextColor", "disabledChannelViewColor", "getDisabledChannelViewColor", "disabledTextColor", "getDisabledTextColor", "displayMetrics", "Landroid/util/DisplayMetrics;", "dividerBackgroundColor", "getDividerBackgroundColor", "emailSuccessIcon", "getEmailSuccessIcon", "imageTintColor", "getImageTintColor", "isDarkModeEnabled", "", "()Z", "isRemoveAgentIconBorderEnabled", "localMessageTextColor", "getLocalMessageTextColor", "pickerBackgroundColor", "getPickerBackgroundColor", "pickerSeparatorColor", "getPickerSeparatorColor", "pickerTextCenterColor", "getPickerTextCenterColor", "pickerTextNoCenterColor", "getPickerTextNoCenterColor", "primaryBackgroundColor", "getPrimaryBackgroundColor", "primaryBackgroundOverlayColor", "getPrimaryBackgroundOverlayColor", "ratingStarBackgroundColor", "getRatingStarBackgroundColor", "remoteMessageTextColor", "getRemoteMessageTextColor", "surveyFreeFormBackgroundColor", "getSurveyFreeFormBackgroundColor", "surveyOutlineColor", "getSurveyOutlineColor", "surveyStarColor", "getSurveyStarColor", "surveyTitleColor", "getSurveyTitleColor", "textFocusBackgroundColor", "getTextFocusBackgroundColor", "textLoadingViewColor", "getTextLoadingViewColor", "textPrimaryColor", "getTextPrimaryColor", "textSecondaryColor", "getTextSecondaryColor", "textTertiaryColor", "getTextTertiaryColor", "typeFace", "Landroid/graphics/Typeface;", "getTypeFace", "()Landroid/graphics/Typeface;", "ujetAttrs", "getUjetAttrs", "()Landroid/content/res/TypedArray;", "webFormErrorTextColor", "getWebFormErrorTextColor", "webFormTitleTextColor", "getWebFormTitleTextColor", "dpToPx", "dp", "getChatCustomTitleTextColor", "defaultColor", "getChatCustomTitleTextSize", "getChatCustomTitleTextStyle", "getChatQuickReplyBackgroundColor", "getChatQuickReplyButtonCornerRadius", "getChatQuickReplyButtonPressedBackgroundColorPrimary", "getChatQuickReplyButtonPressedTextColor", "getChatQuickReplyButtonStrokeColor", "getChatQuickReplyButtonStrokeWidth", "getChatQuickReplyButtonTextColor", "getChatQuickReplyButtonVerticalMargins", "getChatQuickReplyGravity", "getChatQuickReplyHorizontalPadding", "getChatQuickReplyTypeFace", "getChatQuickReplyVerticalPadding", "getColor", "colorResource", "alpha", "getDarkModePrimaryColor", "colorResourceId", "getRemoteMessageLinkTextColor", "isBackgroundDarkColored", "loadDrawable", "typedArray", "resId", "pxToSp", "px", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetStyle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DARK_THEME = "Dark";
    private static final String LIGHT_THEME = "Light";
    private static WeakReference<UjetStyle> reference;
    private final Context applicationContext;
    private final TypedArray attrsArrayDark;
    private final TypedArray attrsArrayLight;
    private final Map<Float, Float> cachedDimensions;
    private final Configuration configuration;
    private final DisplayMetrics displayMetrics;

    public /* synthetic */ UjetStyle(Context context, Configuration configuration, TypedArray typedArray, TypedArray typedArray2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, configuration, typedArray, typedArray2);
    }

    @JvmStatic
    public static final UjetStyle getInstance(Context context, Configuration configuration) {
        return INSTANCE.getInstance(context, configuration);
    }

    private UjetStyle(Context context, Configuration configuration, TypedArray typedArray, TypedArray typedArray2) {
        this.configuration = configuration;
        this.attrsArrayLight = typedArray;
        this.attrsArrayDark = typedArray2;
        Context applicationContext = context.getApplicationContext();
        this.applicationContext = applicationContext;
        this.displayMetrics = applicationContext.getResources().getDisplayMetrics();
        this.cachedDimensions = new LinkedHashMap();
    }

    public final float dpToPx(float dp) {
        Float f = this.cachedDimensions.get(Float.valueOf(dp));
        if (f != null) {
            return f.floatValue();
        }
        float fApplyDimension = TypedValue.applyDimension(1, dp, this.displayMetrics);
        this.cachedDimensions.put(Float.valueOf(dp), Float.valueOf(fApplyDimension));
        return fApplyDimension;
    }

    public final float dpToPx(int dp) {
        return dpToPx(dp);
    }

    public final float pxToSp(float px) {
        return TypedValue.applyDimension(0, px, this.displayMetrics);
    }

    public final int getColor(int colorResource) {
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return DesignUtil.getColor(applicationContext, colorResource);
    }

    public final Typeface getTypeFace() {
        String string = getUjetAttrs().getString(R.styleable.UjetAttrs_ujet_typeFace);
        if (string == null) {
            return null;
        }
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return DesignUtil.findFont$default(applicationContext, string, null, null, 8, null);
    }

    public final int getColorPrimary() {
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_colorPrimary, getColor(R.color.ujet_primary));
    }

    public final int getColorPrimary(int alpha) {
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_colorBackground, ColorUtils.setAlphaComponent(getColorPrimary(), alpha));
    }

    public final int getColorPrimaryDark() {
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_colorPrimaryDark, getColor(R.color.ujet_primary_dark));
    }

    private final int getColorBackground() {
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_colorBackground, (int) (((long) (getColorPrimary() & 16777215)) + 2281701376L));
    }

    private final int getColorBackgroundDark() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = R.styleable.UjetAttrs_ujet_colorBackgroundDark;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_background_overlay_color_dark));
    }

    private final int getColorWindowBackground() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = R.styleable.UjetAttrs_ujet_colorWindowBackground;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_white));
    }

    private final int getColorWindowBackgroundDark() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = R.styleable.UjetAttrs_ujet_colorWindowBackgroundDark;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_picker_background_color_dark));
    }

    public final int getColorText() {
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_colorText, getColor(R.color.ujet_text_secondary_light));
    }

    public final int getColorError() {
        return getColor(R.color.ujet_error);
    }

    public final int getColorDanger() {
        return getColor(R.color.ujet_danger);
    }

    public final Drawable getCompanyLogo() {
        return loadDrawable(getUjetAttrs(), R.styleable.UjetAttrs_ujet_companyLogo);
    }

    public final Drawable getDefaultAvatar() {
        return loadDrawable(getUjetAttrs(), R.styleable.UjetAttrs_ujet_defaultAvatar);
    }

    public final int getColorPrimaryLight() {
        return ColorUtils.blendARGB(getColorPrimary(), -1, 0.2f);
    }

    public final float getButtonRadius() {
        return getUjetAttrs().getDimension(R.styleable.UjetAttrs_ujet_buttonRadius, this.applicationContext.getResources().getDimension(R.dimen.ujet_button_radius));
    }

    public final int getPrimaryBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_background_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_white);
    }

    public final int getContentCardButtonSecondaryBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_content_card_button_secondary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_content_card_button_secondary_light);
    }

    public final int getContentCardButtonDisableSecondaryBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_content_card_button_secondary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_content_card_button_secondary_light);
    }

    public final int getPrimaryBackgroundOverlayColor() {
        if (isDarkModeEnabled()) {
            return getColorBackgroundDark();
        }
        return getColorBackground();
    }

    public final int getDialogBackgroundColor() {
        if (isDarkModeEnabled()) {
            return getColorWindowBackgroundDark();
        }
        return getColorWindowBackground();
    }

    public final int getTextPrimaryColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_primary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_primary_light);
    }

    public final int getTextSecondaryColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_secondary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_secondary_light);
    }

    public final int getTextTertiaryColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_tertiary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_tertiary_light);
    }

    public final int getRemoteMessageTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_remote_message_text_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_chat_remote_message_text_color);
    }

    public final int getLocalMessageTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_local_message_text_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_chat_local_message_text_color);
    }

    public final int getTextFocusBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_focus_background_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_focus_background);
    }

    public final int getPickerBackgroundColor() {
        if (isDarkModeEnabled()) {
            return getColorWindowBackgroundDark();
        }
        return getColorWindowBackground();
    }

    public final int getPickerTextCenterColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_picker_highlighted_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_primary_light);
    }

    public final int getPickerTextNoCenterColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_picker_disabled_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_disabled);
    }

    public final int getPickerSeparatorColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_picker_separator_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_disabled);
    }

    public final int getChannelIconColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_channel_icon_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_white);
    }

    public final int getChannelBorderColor() {
        if (isDarkModeEnabled()) {
            return getDarkModePrimaryColor(R.color.ujet_channel_border_color_dark);
        }
        return getColorPrimary();
    }

    public final int getRatingStarBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_picker_disabled_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_picker_disabled_color_light);
    }

    public final int getChatFooterBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_message_background_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_chat_message_background);
    }

    public final int getChatHumanAgentMessageBubbleColor() {
        if (isDarkModeEnabled()) {
            return getColorPrimary();
        }
        return getColorPrimary(25);
    }

    public final int getChatHumanAgentMessageBubbleBorderColor() {
        return getColorPrimary();
    }

    public final int getChatVirtualAgentMessageBubbleColor() {
        Context applicationContext;
        int i;
        if (isDarkModeEnabled()) {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_chat_message_background_dark;
        } else {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_white;
        }
        return DesignUtil.getColor(applicationContext, i);
    }

    public final int getChatVirtualAgentInlineButtonBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_message_background_dark);
        }
        return getColorPrimary(10);
    }

    public final int getChatVirtualAgentMessageBubbleBorderColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_remote_virtual_agent_message_border_dark);
        }
        return getColorPrimary();
    }

    public final int getChatEndUserMessageTopBubbleColor() {
        Context applicationContext;
        int i;
        if (isDarkModeEnabled()) {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_chat_local_message_background_dark;
        } else {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_chat_local_message_background;
        }
        return DesignUtil.getColor(applicationContext, i);
    }

    public final int getChatTypingIndicatorColor() {
        Context applicationContext;
        int i;
        if (isDarkModeEnabled()) {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_white;
        } else {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_black;
        }
        return DesignUtil.getColor(applicationContext, i);
    }

    public final int getImageTintColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_channel_icon_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_secondary_light);
    }

    public final int getDividerBackgroundColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_gray);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_gray_light);
    }

    public final int getTextLoadingViewColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_tertiary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_disabled_text_mask);
    }

    public final int getDisabledChannelViewColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_focus_background_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_disabled_background);
    }

    public final int getDisabledTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_text_tertiary_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_disabled_text);
    }

    public final int getSurveyTitleColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_survey_gray);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_text_secondary_light);
    }

    public final int getSurveyStarColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_survey_gray_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_survey_stars_gray);
    }

    public final int getSurveyOutlineColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_survey_gray_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_survey_gray);
    }

    public final int getSurveyFreeFormBackgroundColor() {
        Context applicationContext;
        int i;
        if (isDarkModeEnabled()) {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_survey_free_form_gray_dark;
        } else {
            applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            i = R.color.ujet_survey_free_form_gray_light;
        }
        return DesignUtil.getColor(applicationContext, i);
    }

    public final int getDialogTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_gray_light);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_gray);
    }

    public final int getEmailSuccessIcon() {
        if (isDarkModeEnabled()) {
            return R.drawable.ujet_email_success_icon_dark_mode;
        }
        return R.drawable.ujet_email_success_icon_light_mode;
    }

    public final boolean isDarkModeEnabled() {
        return this.configuration.isDarkModeEnabled() && (this.applicationContext.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final boolean isRemoveAgentIconBorderEnabled() {
        return this.configuration.isRemoveAgentIconBorderEnabled();
    }

    public final UjetStylesOptions getCustomStylesOptions() {
        return this.configuration.getUjetStylesOptions();
    }

    public final int getWebFormTitleTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_web_form_title_text_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_chat_web_form_title_text_color);
    }

    public final int getWebFormErrorTextColor() {
        if (isDarkModeEnabled()) {
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, R.color.ujet_chat_web_form_error_text_color_dark);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_chat_web_form_error_text_color);
    }

    public final int getRemoteMessageLinkTextColor(boolean isBackgroundDarkColored) {
        int i;
        if (isDarkModeEnabled()) {
            if (isBackgroundDarkColored) {
                i = R.color.ujet_message_link_text_color;
            } else {
                i = R.color.ujet_message_link_text_color_dark;
            }
            Context applicationContext = this.applicationContext;
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            return DesignUtil.getColor(applicationContext, i);
        }
        Context applicationContext2 = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "applicationContext");
        return DesignUtil.getColor(applicationContext2, R.color.ujet_message_link_text_color);
    }

    public final Typeface getChatQuickReplyTypeFace() {
        String string = getUjetAttrs().getString(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonTypeFace);
        if (string == null) {
            return null;
        }
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return DesignUtil.findFont$default(applicationContext, string, null, null, 8, null);
    }

    public final int getChatQuickReplyButtonTextColor() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = isDarkModeEnabled() ? R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonTextDark : R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonText;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_chat_quick_reply_buttons_text_color));
    }

    public final int getChatQuickReplyButtonPressedTextColor() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = isDarkModeEnabled() ? R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonPressedTextDark : R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonPressedText;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_chat_quick_reply_buttons_text_color));
    }

    public final int getChatQuickReplyBackgroundColor() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = isDarkModeEnabled() ? R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonBackgroundDark : R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonBackground;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_chat_quick_reply_buttons_background_color));
    }

    public final int getChatQuickReplyButtonPressedBackgroundColorPrimary() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = isDarkModeEnabled() ? R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonPressedBackgroundDark : R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonPressedBackground;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_chat_quick_reply_buttons_background_color));
    }

    public final int getChatQuickReplyButtonStrokeColor() {
        TypedArray ujetAttrs = getUjetAttrs();
        int i = isDarkModeEnabled() ? R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonStrokeDark : R.styleable.UjetAttrs_ujet_colorChatQuickReplyButtonStroke;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return ujetAttrs.getColor(i, DesignUtil.getColor(applicationContext, R.color.ujet_chat_quick_reply_buttons_stroke_color));
    }

    public final int getChatQuickReplyButtonStrokeWidth() {
        return getUjetAttrs().getDimensionPixelSize(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonStrokeWidth, (int) dpToPx(1.0f));
    }

    public final int getChatQuickReplyButtonCornerRadius() {
        return getUjetAttrs().getDimensionPixelSize(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonCornerRadius, this.applicationContext.getResources().getDimensionPixelSize(R.dimen.ujet_chat_quick_reply_buttons_corner_radius));
    }

    public final int getChatQuickReplyButtonVerticalMargins() {
        return getUjetAttrs().getDimensionPixelSize(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonVerticalMargin, this.applicationContext.getResources().getDimensionPixelSize(R.dimen.ujet_chat_quick_reply_buttons_vertical_margin));
    }

    public final int getChatQuickReplyGravity() {
        return getUjetAttrs().getInt(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonAlignment, 3);
    }

    public final int getChatQuickReplyHorizontalPadding() {
        return getUjetAttrs().getDimensionPixelSize(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonHorizontalPadding, this.applicationContext.getResources().getDimensionPixelSize(R.dimen.ujet_chat_quick_reply_buttons_horizontal_padding));
    }

    public final int getChatQuickReplyVerticalPadding() {
        return getUjetAttrs().getDimensionPixelSize(R.styleable.UjetAttrs_ujet_chatQuickReplyButtonVerticalPadding, this.applicationContext.getResources().getDimensionPixelSize(R.dimen.ujet_chat_quick_reply_buttons_vertical_padding));
    }

    private final int getDarkModePrimaryColor(int colorResourceId) {
        TypedArray typedArray = this.attrsArrayDark;
        int i = R.styleable.UjetAttrs_ujet_colorPrimary;
        Context applicationContext = this.applicationContext;
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        return typedArray.getColor(i, DesignUtil.getColor(applicationContext, colorResourceId));
    }

    public final int getChatCustomTitleTextColor(int defaultColor) {
        if (isDarkModeEnabled()) {
            return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_chatCustomHeaderTextColorDark, defaultColor);
        }
        return getUjetAttrs().getColor(R.styleable.UjetAttrs_ujet_chatCustomHeaderTextColor, defaultColor);
    }

    public final int getChatCustomTitleTextStyle() {
        return getUjetAttrs().getInt(R.styleable.UjetAttrs_ujet_chatCustomHeaderTextStyle, 0);
    }

    public final float getChatCustomTitleTextSize() {
        return getUjetAttrs().getDimension(R.styleable.UjetAttrs_ujet_chatCustomHeaderTextSize, this.applicationContext.getResources().getDimensionPixelSize(R.dimen.ujet_heading_3));
    }

    private final TypedArray getUjetAttrs() {
        if (isDarkModeEnabled()) {
            return this.attrsArrayDark;
        }
        return this.attrsArrayLight;
    }

    private final Drawable loadDrawable(TypedArray typedArray, int resId) {
        try {
            return typedArray.getDrawable(resId);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: compiled from: UjetStyle.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lco/ujet/android/ui/style/UjetStyle$Companion;", "", "()V", "DARK_THEME", "", "LIGHT_THEME", ReferenceElement.ELEMENT, "Ljava/lang/ref/WeakReference;", "Lco/ujet/android/ui/style/UjetStyle;", "getInstance", "context", "Landroid/content/Context;", "configuration", "Lco/ujet/android/modulemanager/entrypoints/configuration/Configuration;", "getUjetStyleId", "", "theme", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final UjetStyle getInstance(Context context, Configuration configuration) {
            UjetStyle ujetStyle;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            WeakReference weakReference = UjetStyle.reference;
            if (weakReference != null && (ujetStyle = (UjetStyle) weakReference.get()) != null) {
                return ujetStyle;
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(getUjetStyleId(context, UjetStyle.LIGHT_THEME, configuration), R.styleable.UjetAttrs);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…), R.styleable.UjetAttrs)");
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(getUjetStyleId(context, UjetStyle.DARK_THEME, configuration), R.styleable.UjetAttrs);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "context.obtainStyledAttr…), R.styleable.UjetAttrs)");
            UjetStyle ujetStyle2 = new UjetStyle(context, configuration, typedArrayObtainStyledAttributes, typedArrayObtainStyledAttributes2, null);
            UjetStyle.reference = new WeakReference(ujetStyle2);
            return ujetStyle2;
        }

        private final int getUjetStyleId(Context context, String theme, Configuration configuration) {
            int ujetStyleId = configuration.getUjetStyleId();
            Resources resources = context.getResources();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s.%s", Arrays.copyOf(new Object[]{context.getResources().getResourceName(ujetStyleId), theme}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            int identifier = resources.getIdentifier(str, "style", context.getPackageName());
            return identifier == 0 ? ujetStyleId : identifier;
        }
    }
}
