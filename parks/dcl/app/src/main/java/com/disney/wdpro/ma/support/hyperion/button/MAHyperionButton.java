package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import co.ujet.android.commons.util.AccessibilityUtil;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.hyperion.R$attr;
import com.disney.wdpro.ma.support.hyperion.R$color;
import com.disney.wdpro.ma.support.hyperion.R$style;
import com.disney.wdpro.ma.support.hyperion.R$styleable;
import com.disney.wdpro.ma.support.hyperion.databinding.MaLayoutHyperionButtonBinding;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.service.model.cag.AffiliatedGuestsResponse;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAHyperionButton.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00041234B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u0018\u001a\u00020\u000f2\b\b\u0001\u0010\u001b\u001a\u00020\bJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001c\u001a\u00020\u000f2\b\b\u0001\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\rJ(\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0007J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/hyperion/databinding/MaLayoutHyperionButtonBinding;", "iconAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "applyStyle", "", "buttonStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "configure", ConfigurationDownloader.CONFIG_CACHE_NAME, "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "getIcon", "getText", "", "setButtonBackgroundColor", "colorStateList", "Landroid/content/res/ColorStateList;", "color", "setButtonStrokeColor", "setButtonStyle", "style", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "setCustomStyle", "typedArray", "Landroid/content/res/TypedArray;", "setIcon", "assetType", "setPadding", "left", "top", "right", "bottom", "setTextStyle", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "setUpIcon", "iconConfig", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "showBtnIcon", "ButtonStyleResourceHolder", "Companion", "Config", "Style", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionButton.kt\ncom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
public final class MAHyperionButton extends FrameLayout implements MAViewAccessibilityExtensions {
    private MaLayoutHyperionButtonBinding binding;
    private MAAssetType iconAssetType;

    /* JADX INFO: compiled from: MAHyperionButton.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "", "(Ljava/lang/String;I)V", AffiliatedGuestsResponse.Guest.SUBTYPE_PRIMARY, "SECONDARY", "TERTIARY", "TRANSACTIONAL", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Style {
        PRIMARY,
        SECONDARY,
        TERTIARY,
        TRANSACTIONAL
    }

    /* JADX INFO: compiled from: MAHyperionButton.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Style.values().length];
            try {
                iArr[Style.PRIMARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Style.SECONDARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Style.TERTIARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Style.TRANSACTIONAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAHyperionButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public void setRoleDescription(View view, String str) {
        MAViewAccessibilityExtensions.DefaultImpls.setRoleDescription(this, view, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaLayoutHyperionButtonBinding maLayoutHyperionButtonBindingInflate = MaLayoutHyperionButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maLayoutHyperionButtonBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maLayoutHyperionButtonBindingInflate;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(true);
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MAHyperionButton, R$attr.buttonType, R$style.DefaultMAHyperionButtonStyle);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…rionButtonStyle\n        )");
        try {
            String string = typedArrayObtainStyledAttributes.getString(R$styleable.MAHyperionButton_android_text);
            string = string == null ? "" : string;
            String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.MAHyperionButton_android_contentDescription);
            string2 = string2 == null ? string : string2;
            this.binding.buttonText.setText(string);
            setContentDescription(string2);
            setRoleDescription(this, AccessibilityUtil.BUTTON_ROLE);
            Style[] styleArrValues = Style.values();
            int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.MAHyperionButton_buttonType, 0);
            if (i2 == 4) {
                setCustomStyle(typedArrayObtainStyledAttributes);
            } else {
                setButtonStyle(styleArrValues[i2]);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: MAHyperionButton.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u000b\f\r\u000eB%\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u0082\u0001\u0004\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "", "textAppearance", "", OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "strokeColor", "(III)V", "getBackgroundColor", "()I", "getStrokeColor", "getTextAppearance", "PrimaryStyle", "SecondaryStyle", "TertiaryStyle", "TransactionalStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$PrimaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$SecondaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TertiaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TransactionalStyle;", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static abstract class ButtonStyleResourceHolder {
        private final int backgroundColor;
        private final int strokeColor;
        private final int textAppearance;

        public /* synthetic */ ButtonStyleResourceHolder(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3);
        }

        private ButtonStyleResourceHolder(int i, int i2, int i3) {
            this.textAppearance = i;
            this.backgroundColor = i2;
            this.strokeColor = i3;
        }

        public final int getTextAppearance() {
            return this.textAppearance;
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getStrokeColor() {
            return this.strokeColor;
        }

        /* JADX INFO: compiled from: MAHyperionButton.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$PrimaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "()V", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class PrimaryStyle extends ButtonStyleResourceHolder {
            public static final PrimaryStyle INSTANCE = new PrimaryStyle();

            private PrimaryStyle() {
                super(R$style.MADefaultHyperionButtonTextStyle, R$color.ma_bg_selector_hyperion_btn_primary, R$color.ma_stroke_selector_hyperion_btn_primary, null);
            }
        }

        /* JADX INFO: compiled from: MAHyperionButton.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$SecondaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "()V", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class SecondaryStyle extends ButtonStyleResourceHolder {
            public static final SecondaryStyle INSTANCE = new SecondaryStyle();

            private SecondaryStyle() {
                super(R$style.MAHyperionButtonSecondaryTextStyle, R$color.ma_bg_selector_hyperion_btn_secondary, R$color.ma_stroke_selector_hyperion_btn_secondary, null);
            }
        }

        /* JADX INFO: compiled from: MAHyperionButton.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TertiaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "()V", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class TertiaryStyle extends ButtonStyleResourceHolder {
            public static final TertiaryStyle INSTANCE = new TertiaryStyle();

            private TertiaryStyle() {
                super(R$style.MAHyperionButtonTertiaryTextStyle, R$color.ma_bg_selector_hyperion_btn_tertiary, R$color.ma_stroke_selector_hyperion_btn_tertiary, null);
            }
        }

        /* JADX INFO: compiled from: MAHyperionButton.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TransactionalStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "()V", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class TransactionalStyle extends ButtonStyleResourceHolder {
            public static final TransactionalStyle INSTANCE = new TransactionalStyle();

            private TransactionalStyle() {
                super(R$style.MADefaultHyperionButtonTextStyle, R$color.ma_bg_selector_hyperion_btn_transactional, R$color.ma_stroke_selector_hyperion_btn_transactional, null);
            }
        }
    }

    @Deprecated(message = "This function will be private in the future. Please use the configure function")
    public final void setButtonStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i = WhenMappings.$EnumSwitchMapping$0[style.ordinal()];
        if (i == 1) {
            applyStyle(ButtonStyleResourceHolder.PrimaryStyle.INSTANCE);
            return;
        }
        if (i == 2) {
            applyStyle(ButtonStyleResourceHolder.SecondaryStyle.INSTANCE);
        } else if (i == 3) {
            applyStyle(ButtonStyleResourceHolder.TertiaryStyle.INSTANCE);
        } else {
            if (i != 4) {
                return;
            }
            applyStyle(ButtonStyleResourceHolder.TransactionalStyle.INSTANCE);
        }
    }

    private final void applyStyle(ButtonStyleResourceHolder buttonStyle) {
        this.binding.buttonText.setTextAppearance(buttonStyle.getTextAppearance());
        ColorStateList colorStateList = getResources().getColorStateList(buttonStyle.getBackgroundColor(), getContext().getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList, "resources.getColorStateL…oundColor, context.theme)");
        this.binding.buttonContainerCard.setCardBackgroundColor(colorStateList);
        ColorStateList colorStateList2 = getResources().getColorStateList(buttonStyle.getStrokeColor(), getContext().getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList2, "resources.getColorStateL…rokeColor, context.theme)");
        this.binding.buttonContainerCard.setStrokeColor(colorStateList2);
    }

    private final void setCustomStyle(TypedArray typedArray) {
        this.binding.buttonText.setTextAppearance(typedArray.getResourceId(R$styleable.MAHyperionButton_buttonTextStyle, R$style.MADefaultHyperionButtonTextStyle));
        this.binding.buttonContainerCard.setStrokeColor(typedArray.getColorStateList(R$styleable.MAHyperionButton_buttonStrokeColor));
        this.binding.buttonContainerCard.setCardBackgroundColor(typedArray.getColorStateList(R$styleable.MAHyperionButton_buttonBackgroundColor));
    }

    /* JADX INFO: compiled from: MAHyperionButton.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001dB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "buttonStyle", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "iconConfig", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getButtonStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextStyle", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "getIconConfig", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "IconConfig", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Config {
        private final Style buttonStyle;
        private final MATextStyleConfig textStyle;

        /* JADX INFO: compiled from: MAHyperionButton.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "", "ma-hyperion_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class IconConfig {
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.buttonStyle == config.buttonStyle && Intrinsics.areEqual(this.textStyle, config.textStyle) && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public final IconConfig getIconConfig() {
            return null;
        }

        public int hashCode() {
            return ((this.buttonStyle.hashCode() * 31) + this.textStyle.hashCode()) * 31;
        }

        public String toString() {
            return "Config(buttonStyle=" + this.buttonStyle + ", textStyle=" + this.textStyle + ", iconConfig=" + ((Object) null) + ")";
        }

        public Config(Style buttonStyle, MATextStyleConfig textStyle, IconConfig iconConfig) {
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            Intrinsics.checkNotNullParameter(textStyle, "textStyle");
            this.buttonStyle = buttonStyle;
            this.textStyle = textStyle;
        }

        public /* synthetic */ Config(Style style, MATextStyleConfig mATextStyleConfig, IconConfig iconConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, mATextStyleConfig, (i & 4) != 0 ? null : iconConfig);
        }

        public final Style getButtonStyle() {
            return this.buttonStyle;
        }

        public final MATextStyleConfig getTextStyle() {
            return this.textStyle;
        }
    }

    public final void configure(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        setButtonStyle(config.getButtonStyle());
        setTextStyle(config.getTextStyle());
        config.getIconConfig();
        this.binding.buttonIcon.setVisibility(8);
        this.iconAssetType = null;
    }

    private final void setUpIcon(Config.IconConfig iconConfig) {
        throw null;
    }

    public final void setIcon(MAAssetType assetType) throws MAAssetView.MARendererFactoryNotSetException {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.iconAssetType = assetType;
        showBtnIcon(assetType);
    }

    /* JADX INFO: renamed from: getIcon, reason: from getter */
    public final MAAssetType getIconAssetType() {
        return this.iconAssetType;
    }

    @Deprecated(message = "This function will be private in the future. Please use the configure function")
    public final void setTextStyle(MATextStyleConfig textConfig) {
        Intrinsics.checkNotNullParameter(textConfig, "textConfig");
        String text = textConfig.getTextWithAccessibility().getText();
        String accessibilityText = textConfig.getTextWithAccessibility().getAccessibilityText();
        if (accessibilityText.length() == 0) {
            accessibilityText = text;
        }
        setContentDescription(accessibilityText);
        this.binding.buttonText.setText(text);
        Integer textStyle = textConfig.getTextStyle();
        if (textStyle != null) {
            TextView textView = this.binding.buttonText;
            Intrinsics.checkNotNullExpressionValue(textView, "binding.buttonText");
            textView.setTextAppearance(textStyle.intValue());
        }
    }

    public final String getText() {
        return this.binding.buttonText.getText().toString();
    }

    public final void setButtonBackgroundColor(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        this.binding.buttonContainerCard.setCardBackgroundColor(colorStateList);
    }

    public final void setButtonBackgroundColor(int color) {
        this.binding.buttonContainerCard.setCardBackgroundColor(color);
    }

    public final void setButtonStrokeColor(ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        this.binding.buttonContainerCard.setStrokeColor(colorStateList);
    }

    public final void setButtonStrokeColor(int color) {
        this.binding.buttonContainerCard.setStrokeColor(color);
    }

    private final void showBtnIcon(MAAssetType assetType) throws MAAssetView.MARendererFactoryNotSetException {
        this.binding.buttonIcon.setVisibility(0);
        this.binding.buttonIcon.drawAsset(assetType);
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        this.binding.widgetsContainerCl.setPadding(left, top, right, bottom);
    }
}
