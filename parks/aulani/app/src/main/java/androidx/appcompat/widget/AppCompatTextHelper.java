package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.util.TypedValueCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
class AppCompatTextHelper {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    private boolean mAsyncFontPending;
    private final AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    private TintInfo mDrawableBottomTint;
    private TintInfo mDrawableEndTint;
    private TintInfo mDrawableLeftTint;
    private TintInfo mDrawableRightTint;
    private TintInfo mDrawableStartTint;
    private TintInfo mDrawableTint;
    private TintInfo mDrawableTopTint;
    private Typeface mFontTypeface;
    private int mFontWeight;
    private int mStyle;
    private final TextView mView;

    static class Api21Impl {
        private Api21Impl() {
        }

        static Locale forLanguageTag(String r0) {
            return Locale.forLanguageTag(r0);
        }
    }

    static class Api24Impl {
        private Api24Impl() {
        }

        static void setTextLocales(TextView r0, LocaleList r1) {
            r0.setTextLocales(r1);
        }

        static LocaleList forLanguageTags(String r0) {
            return LocaleList.forLanguageTags(r0);
        }
    }

    static class Api26Impl {
        private Api26Impl() {
        }

        static boolean setFontVariationSettings(TextView r0, String r1) {
            return r0.setFontVariationSettings(r1);
        }

        static int getAutoSizeStepGranularity(TextView r0) {
            return r0.getAutoSizeStepGranularity();
        }

        static void setAutoSizeTextTypeUniformWithConfiguration(TextView r0, int r1, int r2, int r3, int r4) {
            r0.setAutoSizeTextTypeUniformWithConfiguration(r1, r2, r3, r4);
        }

        static void setAutoSizeTextTypeUniformWithPresetSizes(TextView r0, int[] r1, int r2) {
            r0.setAutoSizeTextTypeUniformWithPresetSizes(r1, r2);
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static Typeface create(Typeface r0, int r1, boolean r2) {
            return Typeface.create(r0, r1, r2);
        }
    }

    void populateSurroundingTextIfNeeded(TextView r1, InputConnection r2, EditorInfo r3) {
    }

    AppCompatTextHelper(TextView r2) {
        this.mStyle = 0;
        this.mFontWeight = -1;
        this.mView = r2;
        this.mAutoSizeTextHelper = new AppCompatTextViewAutoSizeHelper(r2);
    }

    void loadFromAttributes(AttributeSet r14, int r15) {
        Context r0 = this.mView.getContext();
        AppCompatDrawableManager r1 = AppCompatDrawableManager.get();
        TintTypedArray r2 = TintTypedArray.obtainStyledAttributes(r0, r14, R.styleable.AppCompatTextHelper, r15, 0);
        TextView r4 = this.mView;
        ViewCompat.saveAttributeDataForStyleable(r4, r4.getContext(), R.styleable.AppCompatTextHelper, r14, r2.getWrappedTypeArray(), r15, 0);
        int r16 = r2.getResourceId(R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableLeft) == false) goto L6;
        this.mDrawableLeftTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableLeft, 0));
    L6:
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableTop) == false) goto L9;
        this.mDrawableTopTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableTop, 0));
    L9:
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableRight) == false) goto L12;
        this.mDrawableRightTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableRight, 0));
    L12:
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableBottom) == false) goto L15;
        this.mDrawableBottomTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableBottom, 0));
    L15:
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableStart) == false) goto L18;
        this.mDrawableStartTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableStart, 0));
    L18:
        if (r2.hasValue(R.styleable.AppCompatTextHelper_android_drawableEnd) == false) goto L20;
        this.mDrawableEndTint = createTintInfo(r0, r1, r2.getResourceId(R.styleable.AppCompatTextHelper_android_drawableEnd, 0));
    L20:
        r2.recycle();
        boolean r3 = this.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean r5 = true;
        if (r16 == (-1)) goto L37;
        TintTypedArray r17 = TintTypedArray.obtainStyledAttributes(r0, r16, R.styleable.TextAppearance);
        if (r3 == false) goto L25;
    L27:
        boolean r6 = false;
        boolean r8 = false;
    L28:
        updateTypefaceAndStyle(r0, r17);
        if (r17.hasValue(R.styleable.TextAppearance_textLocale) == false) goto L31;
        String r10 = r17.getString(R.styleable.TextAppearance_textLocale);
    L33:
        if (r17.hasValue(R.styleable.TextAppearance_fontVariationSettings) == false) goto L35;
        String r11 = r17.getString(R.styleable.TextAppearance_fontVariationSettings);
    L36:
        r17.recycle();
    L38:
        TintTypedArray r18 = TintTypedArray.obtainStyledAttributes(r0, r14, R.styleable.TextAppearance, r15, 0);
        if (r3 == false) goto L41;
    L43:
        r5 = r8;
    L45:
        if (r18.hasValue(R.styleable.TextAppearance_textLocale) == false) goto L48;
        r10 = r18.getString(R.styleable.TextAppearance_textLocale);
    L48:
        if (r18.hasValue(R.styleable.TextAppearance_fontVariationSettings) == false) goto L51;
        r11 = r18.getString(R.styleable.TextAppearance_fontVariationSettings);
    L51:
        if (r18.hasValue(R.styleable.TextAppearance_android_textSize) == true) goto L53;
    L55:
        updateTypefaceAndStyle(r0, r18);
        r18.recycle();
        if (r3 == true) goto L59;
        if (r5 == false) goto L59;
        setAllCaps(r6);
    L59:
        Typeface r19 = this.mFontTypeface;
        if (r19 != null) goto L62;
    L65:
        if (r11 == null) goto L67;
        Api26Impl.setFontVariationSettings(this.mView, r11);
    L67:
        if (r10 == null) goto L69;
        Api24Impl.setTextLocales(this.mView, Api24Impl.forLanguageTags(r10));
    L69:
        this.mAutoSizeTextHelper.loadFromAttributes(r14, r15);
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE == true) goto L72;
    L79:
        TintTypedArray r110 = TintTypedArray.obtainStyledAttributes(r0, r14, R.styleable.AppCompatTextView);
        int r7 = r110.getResourceId(R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        if (r7 == (-1)) goto L82;
        Drawable r9 = r1.getDrawable(r0, r7);
    L83:
        int r12 = r110.getResourceId(R.styleable.AppCompatTextView_drawableTopCompat, -1);
        if (r12 == (-1)) goto L86;
        Drawable r13 = r1.getDrawable(r0, r12);
    L87:
        int r20 = r110.getResourceId(R.styleable.AppCompatTextView_drawableRightCompat, -1);
        if (r20 == (-1)) goto L90;
        Drawable r21 = r1.getDrawable(r0, r20);
    L91:
        int r22 = r110.getResourceId(R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        if (r22 == (-1)) goto L94;
        Drawable r111 = r1.getDrawable(r0, r22);
    L95:
        int r23 = r110.getResourceId(R.styleable.AppCompatTextView_drawableStartCompat, -1);
        if (r23 == (-1)) goto L98;
        Drawable r112 = r1.getDrawable(r0, r23);
    L99:
        int r24 = r110.getResourceId(R.styleable.AppCompatTextView_drawableEndCompat, -1);
        if (r24 == (-1)) goto L102;
        Drawable r113 = r1.getDrawable(r0, r24);
    L103:
        setCompoundDrawables(r9, r13, r21, r111, r112, r113);
        if (r110.hasValue(R.styleable.AppCompatTextView_drawableTint) == false) goto L107;
        TextViewCompat.setCompoundDrawableTintList(this.mView, r110.getColorStateList(R.styleable.AppCompatTextView_drawableTint));
    L107:
        if (r110.hasValue(R.styleable.AppCompatTextView_drawableTintMode) == false) goto L109;
        TextViewCompat.setCompoundDrawableTintMode(this.mView, DrawableUtils.parseTintMode(r110.getInt(R.styleable.AppCompatTextView_drawableTintMode, -1), null));
    L109:
        int r114 = r110.getDimensionPixelSize(R.styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int r25 = r110.getDimensionPixelSize(R.styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if (r110.hasValue(R.styleable.AppCompatTextView_lineHeight) == false) goto L117;
        TypedValue r26 = r110.peekValue(R.styleable.AppCompatTextView_lineHeight);
        if (r26 != null) goto L114;
    L116:
        float r27 = r110.getDimensionPixelSize(R.styleable.AppCompatTextView_lineHeight, -1);
        int r28 = -1;
    L118:
        r110.recycle();
        if (r114 == (-1)) goto L121;
        TextViewCompat.setFirstBaselineToTopHeight(this.mView, r114);
    L121:
        if (r25 == (-1)) goto L124;
        TextViewCompat.setLastBaselineToBottomHeight(this.mView, r25);
    L124:
        if (r27 == (-1.0f)) goto L130;
        if (r28 != (-1)) goto L128;
        TextViewCompat.setLineHeight(this.mView, (int) r27);
        return;
    L128:
        TextViewCompat.setLineHeight(this.mView, r28, r27);
        return;
    L130:
        return;
    L114:
        if (r26.type != 5) goto L116;
        r28 = TypedValueCompat.getUnitFromComplexDimension(r26.data);
        r27 = TypedValue.complexToFloat(r26.data);
        goto L118
    L117:
        r28 = -1;
        r27 = -1.0f;
        goto L118
    L102:
        r113 = null;
        goto L103
    L98:
        r112 = null;
        goto L99
    L94:
        r111 = null;
        goto L95
    L90:
        r21 = null;
        goto L91
    L86:
        r13 = null;
        goto L87
    L82:
        r9 = null;
        goto L83
    L72:
        if (this.mAutoSizeTextHelper.getAutoSizeTextType() == 0) goto L79;
        int[] r115 = this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
        if (r115.length <= 0) goto L79;
        if (Api26Impl.getAutoSizeStepGranularity(this.mView) == (-1.0f)) goto L78;
        Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(this.mView, this.mAutoSizeTextHelper.getAutoSizeMinTextSize(), this.mAutoSizeTextHelper.getAutoSizeMaxTextSize(), this.mAutoSizeTextHelper.getAutoSizeStepGranularity(), 0);
        goto L79
    L78:
        Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(this.mView, r115, 0);
        goto L79
    L62:
        if (this.mFontWeight != (-1)) goto L64;
        this.mView.setTypeface(r19, this.mStyle);
        goto L65
    L64:
        this.mView.setTypeface(r19);
        goto L65
    L53:
        if (r18.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) != 0) goto L55;
        this.mView.setTextSize(0, 0.0f);
        goto L55
    L41:
        if (r18.hasValue(R.styleable.TextAppearance_textAllCaps) == false) goto L43;
        r6 = r18.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
        goto L45
    L35:
        r11 = null;
        goto L36
    L31:
        r10 = null;
        goto L33
    L25:
        if (r17.hasValue(R.styleable.TextAppearance_textAllCaps) == false) goto L27;
        r6 = r17.getBoolean(R.styleable.TextAppearance_textAllCaps, false);
        r8 = true;
        goto L28
    L37:
        r6 = false;
        r8 = false;
        r10 = null;
        r11 = null;
        goto L38
    }

    private void updateTypefaceAndStyle(Context r9, TintTypedArray r10) {
        this.mStyle = r10.getInt(R.styleable.TextAppearance_android_textStyle, this.mStyle);
        int r0 = r10.getInt(R.styleable.TextAppearance_android_textFontWeight, -1);
        this.mFontWeight = r0;
        if (r0 == (-1)) goto L5;
        this.mStyle &= 2;
    L5:
        boolean r3 = true;
        if (r10.hasValue(R.styleable.TextAppearance_android_fontFamily) == false) goto L8;
    L24:
        this.mFontTypeface = null;
        if (r10.hasValue(R.styleable.TextAppearance_fontFamily) == false) goto L27;
        int r1 = R.styleable.TextAppearance_fontFamily;
    L28:
        final int r5 = this.mFontWeight;
        final int r6 = this.mStyle;
        if (r9.isRestricted() == true) goto L47;
        final WeakReference r11 = new WeakReference(this.mView);
        Typeface r12 = r10.getFont(r1, this.mStyle, new AnonymousClass1(this, r5, r6, r11));     // Catch: Throwable -> L59
        if (r12 == null) goto L42;
        if (this.mFontWeight == (-1)) goto L40;
        Typeface r13 = Typeface.create(r12, 0);     // Catch: Throwable -> L59
        int r7 = this.mFontWeight;     // Catch: Throwable -> L59
        if ((this.mStyle & 2) == 0) goto L38;
        boolean r8 = true;
    L39:
        this.mFontTypeface = Api28Impl.create(r13, r7, r8);     // Catch: Throwable -> L59
        goto L42
    L38:
        r8 = false;
        goto L39
    L40:
        this.mFontTypeface = r12;     // Catch: Throwable -> L59
    L42:
        if (this.mFontTypeface != null) goto L44;
        boolean r14 = true;
    L45:
        this.mAsyncFontPending = r14;     // Catch: Throwable -> L59
        goto L47
    L44:
        r14 = false;
    L47:
        if (this.mFontTypeface != null) goto L63;
        String r15 = r10.getString(r1);
        if (r15 != null) goto L51;
        return;
    L51:
        if (this.mFontWeight == (-1)) goto L57;
        Typeface r16 = Typeface.create(r15, 0);
        int r17 = this.mFontWeight;
        if ((this.mStyle & 2) != 0) goto L56;
        r3 = false;
    L56:
        this.mFontTypeface = Api28Impl.create(r16, r17, r3);
        return;
    L57:
        this.mFontTypeface = Typeface.create(r15, this.mStyle);
        return;
    L63:
        return;
    L27:
        r1 = R.styleable.TextAppearance_android_fontFamily;
        goto L28
    L8:
        if (r10.hasValue(R.styleable.TextAppearance_fontFamily) == true) goto L24;
        if (r10.hasValue(R.styleable.TextAppearance_android_typeface) == false) goto L62;
        this.mAsyncFontPending = false;
        int r18 = r10.getInt(R.styleable.TextAppearance_android_typeface, 1);
        if (r18 == 1) goto L22;
        if (r18 != 2) goto L16;
        this.mFontTypeface = Typeface.SERIF;
        return;
    L16:
        if (r18 != 3) goto L66;
        this.mFontTypeface = Typeface.MONOSPACE;
        return;
    L66:
        return;
    L22:
        this.mFontTypeface = Typeface.SANS_SERIF;
        return;
    }

    void onAsyncTypefaceReceived(WeakReference<TextView> r3, final Typeface r4) {
        if (this.mAsyncFontPending == false) goto L12;
        this.mFontTypeface = r4;
        final TextView r5 = r3.get();
        if (r5 != null) goto L7;
        return;
    L7:
        if (r5.isAttachedToWindow() == false) goto L10;
        final int r0 = this.mStyle;
        r5.post(new AnonymousClass2(this, r5, r4, r0));
        return;
    L10:
        r5.setTypeface(r4, this.mStyle);
        return;
    }

    void onSetTextAppearance(Context r4, int r5) {
        TintTypedArray r6 = TintTypedArray.obtainStyledAttributes(r4, r5, R.styleable.TextAppearance);
        if (r6.hasValue(R.styleable.TextAppearance_textAllCaps) == false) goto L6;
        setAllCaps(r6.getBoolean(R.styleable.TextAppearance_textAllCaps, false));
    L6:
        if (r6.hasValue(R.styleable.TextAppearance_android_textSize) == true) goto L8;
    L10:
        updateTypefaceAndStyle(r4, r6);
        if (r6.hasValue(R.styleable.TextAppearance_fontVariationSettings) == false) goto L15;
        String r7 = r6.getString(R.styleable.TextAppearance_fontVariationSettings);
        if (r7 == null) goto L15;
        Api26Impl.setFontVariationSettings(this.mView, r7);
    L15:
        r6.recycle();
        Typeface r8 = this.mFontTypeface;
        if (r8 == null) goto L19;
        this.mView.setTypeface(r8, this.mStyle);
        return;
    L19:
        return;
    L8:
        if (r6.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, -1) != 0) goto L10;
        this.mView.setTextSize(0, 0.0f);
        goto L10
    }

    void setAllCaps(boolean r1) {
        this.mView.setAllCaps(r1);
    }

    void onSetCompoundDrawables() {
        applyCompoundDrawablesTints();
    }

    void applyCompoundDrawablesTints() {
        if (this.mDrawableLeftTint == null) goto L5;
    L10:
        Drawable[] r0 = this.mView.getCompoundDrawables();
        applyCompoundDrawableTint(r0[0], this.mDrawableLeftTint);
        applyCompoundDrawableTint(r0[1], this.mDrawableTopTint);
        applyCompoundDrawableTint(r0[2], this.mDrawableRightTint);
        applyCompoundDrawableTint(r0[3], this.mDrawableBottomTint);
    L12:
        if (this.mDrawableStartTint == null) goto L14;
    L17:
        Drawable[] r1 = this.mView.getCompoundDrawablesRelative();
        applyCompoundDrawableTint(r1[0], this.mDrawableStartTint);
        applyCompoundDrawableTint(r1[2], this.mDrawableEndTint);
        return;
    L14:
        if (this.mDrawableEndTint != null) goto L17;
        return;
    L5:
        if (this.mDrawableTopTint != null) goto L10;
        if (this.mDrawableRightTint != null) goto L10;
        if (this.mDrawableBottomTint == null) goto L12;
        goto L10
    }

    private void applyCompoundDrawableTint(Drawable r1, TintInfo r2) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L7;
        AppCompatDrawableManager.tintDrawable(r1, r2, this.mView.getDrawableState());
        return;
    L7:
        return;
    }

    private static TintInfo createTintInfo(Context r0, AppCompatDrawableManager r1, int r2) {
        ColorStateList r3 = r1.getTintList(r0, r2);
        if (r3 == null) goto L6;
        TintInfo r4 = new TintInfo();
        r4.mHasTintList = true;
        r4.mTintList = r3;
        return r4;
    L6:
        return null;
    }

    void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE == true) goto L6;
        autoSizeText();
        return;
    }

    void setTextSize(int r2, float r3) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE == false) goto L5;
        return;
    L5:
        if (isAutoSizeEnabled() == true) goto L9;
        setTextSizeInternal(r2, r3);
        return;
    }

    void autoSizeText() {
        this.mAutoSizeTextHelper.autoSizeText();
    }

    boolean isAutoSizeEnabled() {
        return this.mAutoSizeTextHelper.isAutoSizeEnabled();
    }

    private void setTextSizeInternal(int r1, float r2) {
        this.mAutoSizeTextHelper.setTextSizeInternal(r1, r2);
    }

    void setAutoSizeTextTypeWithDefaults(int r1) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeWithDefaults(r1);
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int r1, int r2, int r3, int r4) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithConfiguration(r1, r2, r3, r4);
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] r1, int r2) throws IllegalArgumentException {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(r1, r2);
    }

    int getAutoSizeTextType() {
        return this.mAutoSizeTextHelper.getAutoSizeTextType();
    }

    int getAutoSizeStepGranularity() {
        return this.mAutoSizeTextHelper.getAutoSizeStepGranularity();
    }

    int getAutoSizeMinTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMinTextSize();
    }

    int getAutoSizeMaxTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMaxTextSize();
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
    }

    ColorStateList getCompoundDrawableTintList() {
        TintInfo r0 = this.mDrawableTint;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.mTintList;
    }

    void setCompoundDrawableTintList(ColorStateList r2) {
        if (this.mDrawableTint != null) goto L5;
        this.mDrawableTint = new TintInfo();
    L5:
        this.mDrawableTint.mTintList = r2;
        TintInfo r0 = this.mDrawableTint;
        if (r2 == null) goto L8;
        boolean r3 = true;
    L9:
        r0.mHasTintList = r3;
        setCompoundTints();
        return;
    L8:
        r3 = false;
        goto L9
    }

    PorterDuff.Mode getCompoundDrawableTintMode() {
        TintInfo r0 = this.mDrawableTint;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.mTintMode;
    }

    void setCompoundDrawableTintMode(PorterDuff.Mode r2) {
        if (this.mDrawableTint != null) goto L5;
        this.mDrawableTint = new TintInfo();
    L5:
        this.mDrawableTint.mTintMode = r2;
        TintInfo r0 = this.mDrawableTint;
        if (r2 == null) goto L8;
        boolean r3 = true;
    L9:
        r0.mHasTintMode = r3;
        setCompoundTints();
        return;
    L8:
        r3 = false;
        goto L9
    }

    private void setCompoundTints() {
        TintInfo r0 = this.mDrawableTint;
        this.mDrawableLeftTint = r0;
        this.mDrawableTopTint = r0;
        this.mDrawableRightTint = r0;
        this.mDrawableBottomTint = r0;
        this.mDrawableStartTint = r0;
        this.mDrawableEndTint = r0;
    }

    private void setCompoundDrawables(Drawable r6, Drawable r7, Drawable r8, Drawable r9, Drawable r10, Drawable r11) {
        if (r10 != null) goto L40;
        if (r11 != null) goto L40;
        if (r6 != null) goto L12;
        if (r7 != null) goto L12;
        if (r8 != null) goto L12;
        if (r9 != null) goto L12;
        return;
    L12:
        Drawable[] r12 = this.mView.getCompoundDrawablesRelative();
        Drawable r13 = r12[0];
        if (r13 == null) goto L15;
    L32:
        if (r7 != null) goto L35;
        r7 = r12[1];
    L35:
        if (r9 != null) goto L38;
        r9 = r12[3];
    L38:
        this.mView.setCompoundDrawablesRelativeWithIntrinsicBounds(r13, r7, r12[2], r9);
        return;
    L15:
        if (r12[2] != null) goto L32;
        Drawable[] r14 = this.mView.getCompoundDrawables();
        TextView r5 = this.mView;
        if (r6 != null) goto L21;
        r6 = r14[0];
    L21:
        if (r7 != null) goto L24;
        r7 = r14[1];
    L24:
        if (r8 != null) goto L27;
        r8 = r14[2];
    L27:
        if (r9 != null) goto L30;
        r9 = r14[3];
    L30:
        r5.setCompoundDrawablesWithIntrinsicBounds(r6, r7, r8, r9);
        return;
    L40:
        Drawable[] r15 = this.mView.getCompoundDrawablesRelative();
        if (r10 != null) goto L44;
        r10 = r15[0];
    L44:
        if (r7 != null) goto L47;
        r7 = r15[1];
    L47:
        if (r11 != null) goto L50;
        r11 = r15[2];
    L50:
        TextView r16 = this.mView;
        if (r9 != null) goto L54;
        r9 = r15[3];
    L54:
        r16.setCompoundDrawablesRelativeWithIntrinsicBounds(r10, r7, r11, r9);
    }
}
