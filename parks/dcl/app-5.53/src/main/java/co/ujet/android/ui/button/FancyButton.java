package co.ujet.android.ui.button;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.ui.R;
import co.ujet.android.ui.extensions.ListExtensionsKt;
import co.ujet.android.ui.textview.AutoResizeTextView;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.TextViewWithoutClipping;
import co.ujet.android.ui.widgets.UjetProgressBar;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FancyButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \u0018\u0000 \u0083\u00012\u00020\u0001:\u0002\u0083\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002J \u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0002J\u0010\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020\u001fH\u0002J\u0018\u0010]\u001a\u0002062\u0006\u0010^\u001a\u0002062\u0006\u0010_\u001a\u000206H\u0002J\b\u0010`\u001a\u00020aH\u0002J\u0010\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020dH\u0002J\b\u0010e\u001a\u00020aH\u0002J\b\u0010f\u001a\u00020aH\u0002J\u0010\u0010g\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017H\u0016J\u000e\u0010h\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\u000e\u0010i\u001a\u00020a2\u0006\u0010j\u001a\u00020\u0017J\u0010\u0010k\u001a\u00020a2\b\u0010l\u001a\u0004\u0018\u000108J\u000e\u0010m\u001a\u00020a2\u0006\u0010%\u001a\u00020\u0017J\u000e\u0010n\u001a\u00020a2\u0006\u0010&\u001a\u00020\u0017J\u000e\u0010o\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\b\u0010p\u001a\u00020aH\u0002J\u000e\u0010q\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\u000e\u0010r\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\u000e\u0010s\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\u0016\u0010t\u001a\u00020a2\u0006\u0010S\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\u0017J\u000e\u0010u\u001a\u00020a2\u0006\u0010v\u001a\u00020\u0010J\u000e\u0010w\u001a\u00020a2\u0006\u0010x\u001a\u00020\u0017J\u0010\u0010M\u001a\u00020a2\b\u0010J\u001a\u0004\u0018\u00010\u001fJ\u000e\u0010y\u001a\u00020a2\u0006\u0010S\u001a\u00020\u0017J\u000e\u0010z\u001a\u00020a2\u0006\u0010{\u001a\u00020$J\b\u0010|\u001a\u00020aH\u0003J\n\u0010}\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010~\u001a\u0004\u0018\u00010:H\u0002J\b\u0010\u007f\u001a\u00020<H\u0002J\u000b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\t\u0010\u0081\u0001\u001a\u00020\u001aH\u0002J\u000b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020$X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020I8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010O\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u000e¨\u0006\u0084\u0001"}, d2 = {"Lco/ujet/android/ui/button/FancyButton;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "handler", "Landroid/os/Handler;", "<set-?>", "Landroid/widget/TextView;", "iconFontObject", "getIconFontObject", "()Landroid/widget/TextView;", "textAllCaps", "", "isTextAllCaps", "()Z", "setTextAllCaps", "(Z)V", "mAutoResizeText", "mBorderColor", "", "mBorderWidth", "mButtonContainer", "Landroid/widget/LinearLayout;", "mContentGravity", "mDefaultBackgroundColor", "mDefaultIconColor", "mDefaultIconFont", "", "mDefaultTextColor", "mDefaultTextFont", "mDefaultTextGravity", "mDefaultTextSizeInSp", "", "mDisabledBackgroundColor", "mDisabledBorderColor", "mDisabledTextColor", "mEnableRipple", "mFocusBackgroundColor", "mFocusBorderColor", "mFocusIconColor", "mFocusTextColor", "mFontIcon", "mFontIconSizeInSp", "mGhost", "mIconPaddingBottom", "mIconPaddingLeft", "mIconPaddingRight", "mIconPaddingTop", "mIconPosition", "mIconResource", "Landroid/graphics/drawable/Drawable;", "mIconTypeFace", "Landroid/graphics/Typeface;", "mIconView", "Landroidx/appcompat/widget/AppCompatImageView;", "mIndicator", "Lco/ujet/android/ui/widgets/UjetProgressBar;", "mIndicatorSize", "mIndicatorVisible", "mRadius", "mSmallTextSizeInSp", "mSubText", "mSubTextView", "mText", "mTextAllCaps", "mTextBold", "mTextPadding", "mTextTypeFace", "value", "", MessagingConstants.ContentCard.UIKeys.TEXT, "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "textViewObject", "getTextViewObject", "createBackgroundDrawable", "Landroid/graphics/drawable/GradientDrawable;", "color", "borderColor", "getColorStateList", "Landroid/content/res/ColorStateList;", "defaultColor", "focusColor", "disabledColor", "getDisplayableTextFromHtml", "Landroid/text/Spanned;", "htmlText", "getRippleDrawable", "defaultDrawable", "focusDrawable", "handleAccessibilityChanges", "", "initAttributesArray", "attrsArray", "Landroid/content/res/TypedArray;", "initializeButtonContainer", "initializeFancyButton", PushTemplateConstants.MethodNames.SET_BACKGROUND_COLOR, "setBorderColor", "setBorderWidth", "width", "setCustomTypeFace", "typeFace", "setDisabledBackgroundColor", "setDisabledBorderColor", "setDisabledTextColor", "setDrawableIconColor", "setFocusBackgroundColor", "setFocusBorderColor", "setFocusTextColor", "setIconColor", "setIndicatorVisible", "visible", "setRadius", "radius", PushTemplateConstants.MethodNames.SET_TEXT_COLOR, "setTextSize", "textSize", "setupBackground", "setupFontIconView", "setupIconView", "setupIndicator", "setupSubTextView", "setupTextContainer", "setupTextView", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFancyButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FancyButton.kt\nco/ujet/android/ui/button/FancyButton\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,799:1\n1855#2,2:800\n1#3:802\n*S KotlinDebug\n*F\n+ 1 FancyButton.kt\nco/ujet/android/ui/button/FancyButton\n*L\n192#1:800,2\n*E\n"})
public final class FancyButton extends RelativeLayout {
    private static final float DEFAULT_ICON_SIZE = 15.0f;
    private static final float DEFAULT_SMALL_TEXT_SIZE = 12.0f;
    private static final float DEFAULT_TEXT_SIZE = 15.0f;
    private static final int POSITION_BOTTOM = 4;
    private static final int POSITION_LEFT = 1;
    private static final int POSITION_TOP = 3;
    private final Handler handler;
    private TextView iconFontObject;
    private boolean mAutoResizeText;
    private int mBorderColor;
    private int mBorderWidth;
    private LinearLayout mButtonContainer;
    private int mContentGravity;
    private int mDefaultBackgroundColor;
    private int mDefaultIconColor;
    private final String mDefaultIconFont;
    private int mDefaultTextColor;
    private final String mDefaultTextFont;
    private int mDefaultTextGravity;
    private float mDefaultTextSizeInSp;
    private int mDisabledBackgroundColor;
    private int mDisabledBorderColor;
    private int mDisabledTextColor;
    private boolean mEnableRipple;
    private int mFocusBackgroundColor;
    private int mFocusBorderColor;
    private int mFocusIconColor;
    private int mFocusTextColor;
    private String mFontIcon;
    private float mFontIconSizeInSp;
    private boolean mGhost;
    private int mIconPaddingBottom;
    private int mIconPaddingLeft;
    private int mIconPaddingRight;
    private int mIconPaddingTop;
    private int mIconPosition;
    private Drawable mIconResource;
    private Typeface mIconTypeFace;
    private AppCompatImageView mIconView;
    private UjetProgressBar mIndicator;
    private int mIndicatorSize;
    private boolean mIndicatorVisible;
    private int mRadius;
    private final float mSmallTextSizeInSp;
    private String mSubText;
    private TextView mSubTextView;
    private String mText;
    private boolean mTextAllCaps;
    private boolean mTextBold;
    private int mTextPadding;
    private Typeface mTextTypeFace;
    private TextView textViewObject;

    public final TextView getIconFontObject() {
        return this.iconFontObject;
    }

    public final TextView getTextViewObject() {
        return this.textViewObject;
    }

    /* JADX INFO: renamed from: isTextAllCaps, reason: from getter */
    public final boolean getMTextAllCaps() {
        return this.mTextAllCaps;
    }

    public final void setTextAllCaps(boolean z) {
        this.mTextAllCaps = z;
        setText(this.mText);
    }

    public final CharSequence getText() {
        TextView textView = this.textViewObject;
        CharSequence text = textView != null ? textView.getText() : null;
        return text == null ? "" : text;
    }

    public final void setText(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "value");
        TextView textView = this.textViewObject;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public FancyButton(Context context) {
        super(context);
        this.mContentGravity = 17;
        this.mDefaultBackgroundColor = -16777216;
        this.mEnableRipple = true;
        this.mDefaultTextColor = -1;
        this.mDefaultIconColor = -1;
        this.mFocusTextColor = -1;
        this.mFocusIconColor = -1;
        this.mDisabledTextColor = -1;
        this.mDefaultTextSizeInSp = 15.0f;
        this.mSmallTextSizeInSp = DEFAULT_SMALL_TEXT_SIZE;
        this.mDefaultTextGravity = 17;
        this.mFontIconSizeInSp = 15.0f;
        this.mIconPosition = 1;
        this.mIconPaddingLeft = 10;
        this.mIconPaddingRight = 10;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.mIndicatorSize = DesignUtil.spToPx(context2, 25.0f);
        this.mDefaultIconFont = "fontawesome.ttf";
        this.mDefaultTextFont = "robotoregular.ttf";
        this.handler = new Handler(Looper.getMainLooper());
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext()");
        this.mTextTypeFace = DesignUtil.findFont$default(context3, "robotoregular.ttf", null, null, 8, null);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext()");
        this.mIconTypeFace = DesignUtil.findFont$default(context4, "fontawesome.ttf", null, null, 8, null);
        this.mEnableRipple = false;
        this.mTextPadding = 12;
        initializeFancyButton();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FancyButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContentGravity = 17;
        this.mDefaultBackgroundColor = -16777216;
        this.mEnableRipple = true;
        this.mDefaultTextColor = -1;
        this.mDefaultIconColor = -1;
        this.mFocusTextColor = -1;
        this.mFocusIconColor = -1;
        this.mDisabledTextColor = -1;
        this.mDefaultTextSizeInSp = 15.0f;
        this.mSmallTextSizeInSp = DEFAULT_SMALL_TEXT_SIZE;
        this.mDefaultTextGravity = 17;
        this.mFontIconSizeInSp = 15.0f;
        this.mIconPosition = 1;
        this.mIconPaddingLeft = 10;
        this.mIconPaddingRight = 10;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.mIndicatorSize = DesignUtil.spToPx(context2, 25.0f);
        this.mDefaultIconFont = "fontawesome.ttf";
        this.mDefaultTextFont = "robotoregular.ttf";
        this.handler = new Handler(Looper.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.UjetFancyButtonsAttrs, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…tFancyButtonsAttrs, 0, 0)");
        initAttributesArray(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        initializeFancyButton();
    }

    private final void initializeFancyButton() {
        initializeButtonContainer();
        removeAllViews();
        addView(this.mButtonContainer);
        this.textViewObject = setupTextView();
        this.mSubTextView = setupSubTextView();
        this.mIconView = setupIconView();
        this.iconFontObject = setupFontIconView();
        this.mIndicator = setupIndicator();
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            Button button = new Button(getContext());
            button.setText("Fancy Button");
            LinearLayout linearLayout = this.mButtonContainer;
            if (linearLayout != null) {
                linearLayout.addView(button);
            }
        } else {
            setupBackground();
            ArrayList<View> arrayList = new ArrayList();
            int i = this.mIconPosition;
            if (i == 1 || i == 3) {
                ListExtensionsKt.addNotNull(arrayList, this.mIconView);
                ListExtensionsKt.addNotNull(arrayList, this.iconFontObject);
                TextView textView = this.textViewObject;
                if (textView != null && this.mSubTextView != null) {
                    ListExtensionsKt.addNotNull(arrayList, setupTextContainer());
                } else {
                    ListExtensionsKt.addNotNull(arrayList, textView);
                    ListExtensionsKt.addNotNull(arrayList, this.mSubTextView);
                }
            } else {
                TextView textView2 = this.textViewObject;
                if (textView2 != null && this.mSubTextView != null) {
                    ListExtensionsKt.addNotNull(arrayList, setupTextContainer());
                } else {
                    ListExtensionsKt.addNotNull(arrayList, textView2);
                    ListExtensionsKt.addNotNull(arrayList, this.mSubTextView);
                }
                ListExtensionsKt.addNotNull(arrayList, this.mIconView);
                ListExtensionsKt.addNotNull(arrayList, this.iconFontObject);
            }
            for (View view : arrayList) {
                LinearLayout linearLayout2 = this.mButtonContainer;
                if (linearLayout2 != null) {
                    linearLayout2.addView(view);
                }
            }
        }
        addView(this.mIndicator);
        setIndicatorVisible(this.mIndicatorVisible);
        handleAccessibilityChanges();
    }

    private final void handleAccessibilityChanges() {
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        accessibilityUtil.addButtonRole(this);
        this.handler.postDelayed(new Runnable() { // from class: co.ujet.android.ui.button.FancyButton$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FancyButton.handleAccessibilityChanges$lambda$1(this.f$0);
            }
        }, accessibilityUtil.getACCESSIBILITY_WAIT_TIMER());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAccessibilityChanges$lambda$1(FancyButton fancyButton) {
        Intrinsics.checkNotNullParameter(fancyButton, "this$0");
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        if (accessibilityUtil.isBackButtonClicked()) {
            if (accessibilityUtil.getIgnoreNextButtonFocus()) {
                accessibilityUtil.setIgnoreNextButtonFocus(false);
                return;
            }
            fancyButton.requestFocus();
            Object systemService = fancyButton.getContext().getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            accessibilityUtil.setupInitialFocus((AccessibilityManager) systemService, fancyButton);
            accessibilityUtil.addButtonRole(fancyButton);
            accessibilityUtil.setBackButtonClicked(false);
        }
    }

    private final LinearLayout setupTextContainer() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        linearLayout.addView(this.textViewObject);
        linearLayout.addView(this.mSubTextView);
        return linearLayout;
    }

    private final TextView setupTextView() {
        AppCompatTextView textViewWithoutClipping;
        Typeface typeface;
        String str = this.mText;
        if (str == null) {
            return null;
        }
        setContentDescription(str);
        if (this.mAutoResizeText) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            textViewWithoutClipping = new AutoResizeTextView(context, null, 0, 6, null);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            textViewWithoutClipping = new TextViewWithoutClipping(context2, null, 2, null);
        }
        String str2 = this.mText;
        textViewWithoutClipping.setText(str2 != null ? getDisplayableTextFromHtml(str2) : null);
        textViewWithoutClipping.setGravity(this.mDefaultTextGravity);
        textViewWithoutClipping.setFocusable(true);
        textViewWithoutClipping.setDuplicateParentStateEnabled(true);
        textViewWithoutClipping.setTextColor(getColorStateList(this.mDefaultTextColor, this.mFocusTextColor, this.mDisabledTextColor));
        textViewWithoutClipping.setTextSize(2, this.mDefaultTextSizeInSp);
        int i = this.mTextPadding;
        textViewWithoutClipping.setPadding(i, 0, i, 0);
        textViewWithoutClipping.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        if (!isInEditMode() && (typeface = this.mTextTypeFace) != null) {
            textViewWithoutClipping.setTypeface(typeface);
        }
        if (this.mTextBold) {
            textViewWithoutClipping.setTypeface((Typeface) null, 1);
        }
        textViewWithoutClipping.setImportantForAccessibility(2);
        return textViewWithoutClipping;
    }

    private final TextView setupSubTextView() {
        Typeface typeface;
        if (this.mSubText == null) {
            return null;
        }
        TextView textView = new TextView(getContext());
        String str = this.mSubText;
        textView.setText(str != null ? getDisplayableTextFromHtml(str) : null);
        textView.setGravity(this.mDefaultTextGravity);
        textView.setFocusable(true);
        textView.setDuplicateParentStateEnabled(true);
        textView.setTextColor(getColorStateList(this.mDefaultTextColor, this.mFocusTextColor, this.mDisabledTextColor));
        textView.setTextSize(2, this.mSmallTextSizeInSp);
        textView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        if (!isInEditMode() && (typeface = this.mTextTypeFace) != null) {
            textView.setTypeface(typeface);
        }
        textView.setImportantForAccessibility(2);
        return textView;
    }

    private final TextView setupFontIconView() {
        if (this.mFontIcon == null) {
            return null;
        }
        TextView textView = new TextView(getContext());
        textView.setFocusable(true);
        textView.setDuplicateParentStateEnabled(true);
        textView.setTextColor(DesignUtil.getColorStateList(this.mDefaultIconColor, this.mFocusIconColor));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = this.mIconPaddingRight;
        layoutParams.leftMargin = this.mIconPaddingLeft;
        layoutParams.topMargin = this.mIconPaddingTop;
        layoutParams.bottomMargin = this.mIconPaddingBottom;
        if (this.textViewObject != null) {
            int i = this.mIconPosition;
            if (i == 3 || i == 4) {
                layoutParams.gravity = 17;
                textView.setGravity(17);
            } else {
                textView.setGravity(16);
                layoutParams.gravity = 16;
            }
        } else {
            layoutParams.gravity = 17;
            textView.setGravity(16);
        }
        textView.setLayoutParams(layoutParams);
        if (!isInEditMode()) {
            textView.setText(this.mFontIcon);
            textView.setTypeface(this.mIconTypeFace);
        } else {
            textView.setText("O");
        }
        textView.setTextSize(2, this.mFontIconSizeInSp);
        return textView;
    }

    private final AppCompatImageView setupIconView() {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawable = this.mIconResource;
        if (drawable == null) {
            return null;
        }
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        Drawable drawable2 = this.mIconResource;
        if (drawable2 != null && (constantState = drawable2.getConstantState()) != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
            drawableNewDrawable.setColorFilter(this.mFocusIconColor, PorterDuff.Mode.SRC_ATOP);
            appCompatImageView.setImageDrawable(DesignUtil.getStateListDrawable(drawable, drawableNewDrawable));
        }
        appCompatImageView.setFocusable(true);
        appCompatImageView.setDuplicateParentStateEnabled(true);
        appCompatImageView.setPadding(this.mIconPaddingLeft, this.mIconPaddingTop, this.mIconPaddingRight, this.mIconPaddingBottom);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.textViewObject != null) {
            int i = this.mIconPosition;
            if (i == 3 || i == 4) {
                layoutParams.gravity = 17;
            } else {
                layoutParams.gravity = 8388627;
            }
            layoutParams.rightMargin = 10;
            layoutParams.leftMargin = 10;
        } else {
            layoutParams.gravity = 16;
        }
        appCompatImageView.setLayoutParams(layoutParams);
        return appCompatImageView;
    }

    private final UjetProgressBar setupIndicator() {
        int i = this.mIndicatorSize;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(13);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        UjetProgressBar ujetProgressBar = new UjetProgressBar(context, null, 2, null);
        ujetProgressBar.setVisibility(8);
        ujetProgressBar.setLayoutParams(layoutParams);
        ujetProgressBar.setClickable(false);
        ujetProgressBar.setFocusable(false);
        return ujetProgressBar;
    }

    private final void initAttributesArray(TypedArray attrsArray) {
        Drawable drawable;
        Typeface typefaceFindFont$default;
        Typeface typefaceFindFont$default2;
        this.mContentGravity = attrsArray.getInt(R.styleable.UjetFancyButtonsAttrs_ujet_fb_contentGravity, 17);
        this.mDefaultBackgroundColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_defaultColor, this.mDefaultBackgroundColor);
        this.mFocusBackgroundColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_focusColor, this.mFocusBackgroundColor);
        this.mEnableRipple = attrsArray.getBoolean(R.styleable.UjetFancyButtonsAttrs_ujet_fb_enableRipple, true);
        int color = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textColor, this.mDefaultTextColor);
        this.mDefaultTextColor = color;
        this.mDefaultIconColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconColor, color);
        this.mFocusTextColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_focusTextColor, this.mDefaultTextColor);
        this.mFocusIconColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_focusIconColor, this.mDefaultTextColor);
        this.mDisabledTextColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_disabledTextColor, this.mDefaultTextColor);
        int i = R.styleable.UjetFancyButtonsAttrs_ujet_fb_textSize;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        float dimension = attrsArray.getDimension(i, DesignUtil.spToPx(context, this.mDefaultTextSizeInSp));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        this.mDefaultTextSizeInSp = DesignUtil.pxToSp(context2, dimension);
        this.mDefaultTextGravity = attrsArray.getInt(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textGravity, this.mDefaultTextGravity);
        this.mBorderColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_borderColor, this.mBorderColor);
        this.mBorderWidth = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_borderWidth, this.mBorderWidth);
        this.mFocusBorderColor = attrsArray.getColor(R.styleable.UjetFancyButtonsAttrs_ujet_fb_focusBorderColor, this.mBorderColor);
        this.mRadius = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_radius, this.mRadius);
        int i2 = R.styleable.UjetFancyButtonsAttrs_ujet_fb_fontIconSize;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        float dimension2 = attrsArray.getDimension(i2, DesignUtil.spToPx(context3, this.mFontIconSizeInSp));
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        this.mFontIconSizeInSp = DesignUtil.pxToSp(context4, dimension2);
        this.mIconPaddingLeft = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconPaddingLeft, this.mIconPaddingLeft);
        this.mIconPaddingRight = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconPaddingRight, this.mIconPaddingRight);
        this.mIconPaddingTop = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconPaddingTop, this.mIconPaddingTop);
        this.mIconPaddingBottom = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconPaddingBottom, this.mIconPaddingBottom);
        this.mTextAllCaps = attrsArray.getBoolean(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textAllCaps, false);
        this.mTextBold = attrsArray.getBoolean(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textBold, true);
        this.mAutoResizeText = attrsArray.getBoolean(R.styleable.UjetFancyButtonsAttrs_ujet_fb_autoResizeText, false);
        String string = attrsArray.getString(R.styleable.UjetFancyButtonsAttrs_ujet_fb_text);
        String string2 = attrsArray.getString(R.styleable.UjetFancyButtonsAttrs_ujet_fb_subText);
        this.mIconPosition = attrsArray.getInt(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconPosition, this.mIconPosition);
        String string3 = attrsArray.getString(R.styleable.UjetFancyButtonsAttrs_ujet_fb_fontIconResource);
        String string4 = attrsArray.getString(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconFont);
        String string5 = attrsArray.getString(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textFont);
        this.mTextPadding = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_textPadding, this.mTextPadding);
        try {
            drawable = attrsArray.getDrawable(R.styleable.UjetFancyButtonsAttrs_ujet_fb_iconResource);
        } catch (Exception unused) {
            drawable = null;
        }
        this.mIconResource = drawable;
        if (string3 != null) {
            this.mFontIcon = string3;
        }
        if (string != null) {
            if (this.mTextAllCaps) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                string = string.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(string, "this as java.lang.String).toUpperCase(locale)");
            }
            this.mText = string;
        }
        if (string2 != null) {
            this.mSubText = string2;
        }
        if (!isInEditMode()) {
            if (string4 != null) {
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "context");
                typefaceFindFont$default = DesignUtil.findFont$default(context5, string4, this.mDefaultIconFont, null, 8, null);
            } else {
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "context");
                typefaceFindFont$default = DesignUtil.findFont$default(context6, this.mDefaultIconFont, null, null, 8, null);
            }
            this.mIconTypeFace = typefaceFindFont$default;
            if (string5 != null) {
                Context context7 = getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "context");
                typefaceFindFont$default2 = DesignUtil.findFont$default(context7, string5, this.mDefaultTextFont, null, 8, null);
            } else {
                Context context8 = getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "context");
                typefaceFindFont$default2 = DesignUtil.findFont$default(context8, this.mDefaultTextFont, null, null, 8, null);
            }
            this.mTextTypeFace = typefaceFindFont$default2;
        }
        this.mIndicatorVisible = attrsArray.getBoolean(R.styleable.UjetFancyButtonsAttrs_ujet_fb_indicator_visible, false);
        this.mIndicatorSize = (int) attrsArray.getDimension(R.styleable.UjetFancyButtonsAttrs_ujet_fb_indicator_size, this.mIndicatorSize);
    }

    private final Drawable getRippleDrawable(Drawable defaultDrawable, Drawable focusDrawable) {
        RippleDrawable rippleDrawable = new RippleDrawable(ColorStateList.valueOf(this.mFocusBackgroundColor), defaultDrawable, focusDrawable);
        rippleDrawable.setOpacity(255);
        return rippleDrawable;
    }

    private final ColorStateList getColorStateList(int defaultColor, int focusColor, int disabledColor) {
        return new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, new int[]{android.R.attr.state_focused}, new int[]{android.R.attr.state_enabled}, new int[]{-16842910}}, new int[]{focusColor, focusColor, defaultColor, disabledColor});
    }

    @SuppressLint({"NewApi"})
    private final void setupBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.mRadius);
        if (this.mGhost) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            gradientDrawable.setColor(DesignUtil.getColor(context, android.R.color.transparent));
        } else {
            gradientDrawable.setColor(this.mDefaultBackgroundColor);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.mRadius);
        gradientDrawable2.setColor(this.mFocusBackgroundColor);
        int i = this.mBorderColor;
        if (i != 0) {
            gradientDrawable.setStroke(this.mBorderWidth, i);
        }
        int i2 = this.mFocusBorderColor;
        if (i2 != 0) {
            gradientDrawable2.setStroke(this.mBorderWidth, i2);
        }
        if (this.mEnableRipple) {
            setBackground(getRippleDrawable(gradientDrawable, gradientDrawable2));
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawableCreateBackgroundDrawable = createBackgroundDrawable(this.mFocusBackgroundColor, this.mFocusBorderColor);
        if (this.mFocusBackgroundColor != 0) {
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, gradientDrawableCreateBackgroundDrawable);
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, gradientDrawableCreateBackgroundDrawable);
        }
        int i3 = this.mDisabledBackgroundColor;
        if (i3 != 0 || this.mDisabledBorderColor != 0) {
            stateListDrawable.addState(new int[]{-16842910}, createBackgroundDrawable(i3, this.mDisabledBorderColor));
        }
        stateListDrawable.addState(new int[0], gradientDrawable);
        setBackground(stateListDrawable);
    }

    private final GradientDrawable createBackgroundDrawable(int color, int borderColor) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.mRadius);
        if (this.mGhost) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            gradientDrawable.setColor(DesignUtil.getColor(context, android.R.color.transparent));
        } else {
            gradientDrawable.setColor(color);
        }
        if (borderColor != 0) {
            if (this.mGhost) {
                gradientDrawable.setStroke(this.mBorderWidth, color);
                return gradientDrawable;
            }
            gradientDrawable.setStroke(this.mBorderWidth, borderColor);
        }
        return gradientDrawable;
    }

    private final void initializeButtonContainer() {
        setClickable(true);
        setFocusable(true);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        setLayoutParams(layoutParams);
        int i = this.mContentGravity;
        if (i == 3) {
            layoutParams.addRule(9);
        } else if (i == 5) {
            layoutParams.addRule(11);
        } else {
            layoutParams.addRule(13);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.mButtonContainer = linearLayout;
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = this.mButtonContainer;
        if (linearLayout2 != null) {
            linearLayout2.setClickable(false);
        }
        LinearLayout linearLayout3 = this.mButtonContainer;
        if (linearLayout3 != null) {
            linearLayout3.setFocusable(false);
        }
        LinearLayout linearLayout4 = this.mButtonContainer;
        if (linearLayout4 != null) {
            linearLayout4.setDuplicateParentStateEnabled(true);
        }
        int i2 = this.mIconPosition;
        if (i2 == 3 || i2 == 4) {
            LinearLayout linearLayout5 = this.mButtonContainer;
            if (linearLayout5 != null) {
                linearLayout5.setOrientation(1);
            }
        } else {
            LinearLayout linearLayout6 = this.mButtonContainer;
            if (linearLayout6 != null) {
                linearLayout6.setOrientation(0);
            }
        }
        if (this.mIconResource == null && this.mFontIcon == null && getPaddingLeft() == 0 && getPaddingRight() == 0 && getPaddingTop() == 0 && getPaddingBottom() == 0) {
            setPadding(20, 20, 20, 20);
        }
    }

    public final void setText(String text) {
        String upperCase;
        if (!this.mTextAllCaps) {
            upperCase = text;
        } else if (text != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
            upperCase = text.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
        } else {
            upperCase = null;
        }
        this.mText = upperCase;
        setContentDescription(text);
        TextView textView = this.textViewObject;
        if (textView == null) {
            initializeFancyButton();
        } else {
            if (textView == null) {
                return;
            }
            textView.setText(this.mText);
        }
    }

    public final void setTextColor(int color) {
        this.mDefaultTextColor = color;
        TextView textView = this.textViewObject;
        if (textView == null) {
            initializeFancyButton();
        } else if (textView != null) {
            textView.setTextColor(getColorStateList(color, this.mFocusTextColor, this.mDisabledTextColor));
        }
    }

    public final void setTextSize(float textSize) {
        this.mDefaultTextSizeInSp = textSize;
        TextView textView = this.textViewObject;
        if (textView == null || textView == null) {
            return;
        }
        textView.setTextSize(2, textSize);
    }

    public final void setFocusTextColor(int color) {
        this.mFocusTextColor = color;
        TextView textView = this.textViewObject;
        if (textView == null) {
            initializeFancyButton();
        } else if (textView != null) {
            textView.setTextColor(getColorStateList(this.mDefaultTextColor, color, this.mDisabledTextColor));
        }
    }

    public final void setDisabledTextColor(int color) {
        this.mDisabledTextColor = color;
        TextView textView = this.textViewObject;
        if (textView == null) {
            initializeFancyButton();
        } else if (textView != null) {
            textView.setTextColor(getColorStateList(this.mDefaultTextColor, this.mFocusTextColor, color));
        }
    }

    public final void setIconColor(int color, int focusColor) {
        this.mDefaultIconColor = color;
        this.mFocusIconColor = focusColor;
        TextView textView = this.iconFontObject;
        if (textView != null) {
            textView.setTextColor(DesignUtil.getColorStateList(color, focusColor));
        }
        setDrawableIconColor();
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.mDefaultBackgroundColor = color;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setFocusBackgroundColor(int color) {
        this.mFocusBackgroundColor = color;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setDisabledBackgroundColor(int mDisabledBackgroundColor) {
        this.mDisabledBackgroundColor = mDisabledBackgroundColor;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    private final void setDrawableIconColor() {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawable;
        Drawable.ConstantState constantState2;
        Drawable drawableNewDrawable2;
        Drawable drawable2 = this.mIconResource;
        if (drawable2 == null || (constantState = drawable2.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawable = this.mIconResource) == null || (constantState2 = drawable.getConstantState()) == null || (drawableNewDrawable2 = constantState2.newDrawable()) == null) {
            return;
        }
        int i = this.mDefaultIconColor;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        drawableNewDrawable.setColorFilter(i, mode);
        drawableNewDrawable2.setColorFilter(this.mFocusIconColor, mode);
        AppCompatImageView appCompatImageView = this.mIconView;
        if (appCompatImageView != null) {
            appCompatImageView.setImageDrawable(DesignUtil.getStateListDrawable(drawableNewDrawable, drawableNewDrawable2));
        }
    }

    public final void setBorderColor(int color) {
        this.mBorderColor = color;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setFocusBorderColor(int color) {
        this.mFocusBorderColor = color;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setDisabledBorderColor(int mDisabledBorderColor) {
        this.mDisabledBorderColor = mDisabledBorderColor;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setBorderWidth(int width) {
        this.mBorderWidth = width;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setRadius(int radius) {
        this.mRadius = radius;
        if (this.mIconView == null && this.iconFontObject == null && this.textViewObject == null) {
            return;
        }
        setupBackground();
    }

    public final void setCustomTypeFace(Typeface typeFace) {
        TextView textView;
        this.mTextTypeFace = typeFace;
        TextView textView2 = this.textViewObject;
        if (textView2 == null) {
            initializeFancyButton();
            return;
        }
        if (textView2 != null) {
            textView2.setTypeface(typeFace);
        }
        if (!this.mTextBold || (textView = this.textViewObject) == null) {
            return;
        }
        textView.setTypeface(this.mTextTypeFace, 1);
    }

    public final void setIndicatorVisible(boolean visible) {
        this.mIndicatorVisible = visible;
        if (this.mIndicator == null) {
            return;
        }
        LinearLayout linearLayout = this.mButtonContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(visible ? 4 : 0);
        }
        UjetProgressBar ujetProgressBar = this.mIndicator;
        if (ujetProgressBar != null) {
            ujetProgressBar.setVisibility(visible ? 0 : 4);
        }
        AccessibilityUtil.updateAccessibilityAction$default(AccessibilityUtil.INSTANCE, this, visible, null, 4, null);
    }

    private final Spanned getDisplayableTextFromHtml(String htmlText) {
        Spanned spannedFromHtml = Html.fromHtml(htmlText, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "{\n            Html.fromH…el 24 and above\n        }");
        return spannedFromHtml;
    }
}
