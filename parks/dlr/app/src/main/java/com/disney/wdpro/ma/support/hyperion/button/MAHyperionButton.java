package com.disney.wdpro.ma.support.hyperion.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.core.view.r0;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.hyperion.R;
import com.disney.wdpro.ma.support.hyperion.databinding.MaLayoutHyperionButtonBinding;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00042345B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u000eJ\b\u0010!\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020$H\u0007J\u0006\u0010%\u001a\u00020&J\u000e\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)J\u0010\u0010'\u001a\u00020\u00102\b\b\u0001\u0010*\u001a\u00020\bJ\u000e\u0010+\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)J\u0010\u0010+\u001a\u00020\u00102\b\b\u0001\u0010*\u001a\u00020\bJ\u0010\u0010,\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u000eH\u0002J(\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/support/hyperion/databinding/MaLayoutHyperionButtonBinding;", "iconAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "setButtonStyle", "", "style", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "applyStyle", "buttonStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "setCustomStyle", "typedArray", "Landroid/content/res/TypedArray;", "configure", "config", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "setUpIcon", "iconConfig", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "setIcon", "assetType", "getIcon", "setTextStyle", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getText", "", "setButtonBackgroundColor", "colorStateList", "Landroid/content/res/ColorStateList;", "color", "setButtonStrokeColor", "showBtnIcon", "setPadding", "left", "top", "right", "bottom", "Style", "ButtonStyleResourceHolder", "Config", "Companion", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAHyperionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAHyperionButton.kt\ncom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n1#2:308\n*E\n"})
public final class MAHyperionButton extends FrameLayout implements MAViewAccessibilityExtensions {
    private static final int CUSTOM_STYLE_INDEX = 4;
    private static final int DEFAULT_BUTTON_STYLE = 0;

    @NotNull
    private MaLayoutHyperionButtonBinding binding;

    @Nullable
    private MAAssetType iconAssetType;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fB'\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0004\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "", "textAppearance", "", "backgroundColor", "strokeColor", "<init>", "(III)V", "getTextAppearance", "()I", "getBackgroundColor", "getStrokeColor", "PrimaryStyle", "SecondaryStyle", "TertiaryStyle", "TransactionalStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$PrimaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$SecondaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TertiaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TransactionalStyle;", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class ButtonStyleResourceHolder {
        private final int backgroundColor;
        private final int strokeColor;
        private final int textAppearance;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$PrimaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class PrimaryStyle extends ButtonStyleResourceHolder {

            @NotNull
            public static final PrimaryStyle INSTANCE = new PrimaryStyle();

            private PrimaryStyle() {
                super(R.style.MADefaultHyperionButtonTextStyle, R.color.ma_bg_selector_hyperion_btn_primary, R.color.ma_stroke_selector_hyperion_btn_primary, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$SecondaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SecondaryStyle extends ButtonStyleResourceHolder {

            @NotNull
            public static final SecondaryStyle INSTANCE = new SecondaryStyle();

            private SecondaryStyle() {
                super(R.style.MAHyperionButtonSecondaryTextStyle, R.color.ma_bg_selector_hyperion_btn_secondary, R.color.ma_stroke_selector_hyperion_btn_secondary, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TertiaryStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TertiaryStyle extends ButtonStyleResourceHolder {

            @NotNull
            public static final TertiaryStyle INSTANCE = new TertiaryStyle();

            private TertiaryStyle() {
                super(R.style.MAHyperionButtonTertiaryTextStyle, R.color.ma_bg_selector_hyperion_btn_tertiary, R.color.ma_stroke_selector_hyperion_btn_tertiary, null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder$TransactionalStyle;", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$ButtonStyleResourceHolder;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class TransactionalStyle extends ButtonStyleResourceHolder {

            @NotNull
            public static final TransactionalStyle INSTANCE = new TransactionalStyle();

            private TransactionalStyle() {
                super(R.style.MADefaultHyperionButtonTextStyle, R.color.ma_bg_selector_hyperion_btn_transactional, R.color.ma_stroke_selector_hyperion_btn_transactional, null);
            }
        }

        public /* synthetic */ ButtonStyleResourceHolder(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, i2, i3);
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getStrokeColor() {
            return this.strokeColor;
        }

        public final int getTextAppearance() {
            return this.textAppearance;
        }

        private ButtonStyleResourceHolder(int i, int i2, int i3) {
            this.textAppearance = i;
            this.backgroundColor = i2;
            this.strokeColor = i3;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "", "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "SECONDARY", "TERTIARY", "TRANSACTIONAL", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Style {
        PRIMARY,
        SECONDARY,
        TERTIARY,
        TRANSACTIONAL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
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
                iArr[Style.TRANSACTIONAL.ordinal()] = MAHyperionButton.CUSTOM_STYLE_INDEX;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void applyStyle(ButtonStyleResourceHolder buttonStyle) {
        this.binding.buttonText.setTextAppearance(buttonStyle.getTextAppearance());
        ColorStateList colorStateList = getResources().getColorStateList(buttonStyle.getBackgroundColor(), getContext().getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList, "getColorStateList(...)");
        this.binding.buttonContainerCard.setCardBackgroundColor(colorStateList);
        ColorStateList colorStateList2 = getResources().getColorStateList(buttonStyle.getStrokeColor(), getContext().getTheme());
        Intrinsics.checkNotNullExpressionValue(colorStateList2, "getColorStateList(...)");
        this.binding.buttonContainerCard.setStrokeColor(colorStateList2);
    }

    private final void setCustomStyle(TypedArray typedArray) {
        this.binding.buttonText.setTextAppearance(typedArray.getResourceId(R.styleable.MAHyperionButton_buttonTextStyle, R.style.MADefaultHyperionButtonTextStyle));
        this.binding.buttonContainerCard.setStrokeColor(typedArray.getColorStateList(R.styleable.MAHyperionButton_buttonStrokeColor));
        this.binding.buttonContainerCard.setCardBackgroundColor(typedArray.getColorStateList(R.styleable.MAHyperionButton_buttonBackgroundColor));
    }

    private final void setUpIcon(Config.IconConfig iconConfig) {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer = iconConfig.getDimensionSpecTransformer();
        MASize size = iconConfig.getSize();
        ViewGroup.LayoutParams layoutParams = this.binding.buttonIcon.getLayoutParams();
        if (layoutParams != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = ((MADimensionSpec.MADimensionInPx) dimensionSpecTransformer.transform(context, size.getHeight())).getPx();
        }
        ViewGroup.LayoutParams layoutParams2 = this.binding.buttonIcon.getLayoutParams();
        if (layoutParams2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams2.width = ((MADimensionSpec.MADimensionInPx) dimensionSpecTransformer.transform(context2, size.getWidth())).getPx();
        }
        MADimensionSpec iconTextSeparation = iconConfig.getIconTextSeparation();
        if (iconTextSeparation != null) {
            Flow flow = this.binding.flowHelper;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            flow.setHorizontalGap(((MADimensionSpec.MADimensionInPx) dimensionSpecTransformer.transform(context3, iconTextSeparation)).getPx());
        }
        this.binding.buttonIcon.configure(new MAAssetView.MAAssetViewConfig(iconConfig.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        setIcon(iconConfig.getAsset());
    }

    private final void showBtnIcon(MAAssetType assetType) {
        this.binding.buttonIcon.setVisibility(0);
        this.binding.buttonIcon.drawAsset(assetType);
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void configure(@NotNull Config config) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(config, "config");
        setButtonStyle(config.getButtonStyle());
        setTextStyle(config.getTextStyle());
        if (config.getIconConfig() != null) {
            setUpIcon(config.getIconConfig());
        } else {
            this.binding.buttonIcon.setVisibility(8);
            this.iconAssetType = null;
        }
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    @Nullable
    /* JADX INFO: renamed from: getIcon, reason: from getter */
    public final MAAssetType getIconAssetType() {
        return this.iconAssetType;
    }

    @NotNull
    public final String getText() {
        return this.binding.buttonText.getText().toString();
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public final void setButtonBackgroundColor(@NotNull ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        this.binding.buttonContainerCard.setCardBackgroundColor(colorStateList);
    }

    public final void setButtonStrokeColor(@NotNull ColorStateList colorStateList) {
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        this.binding.buttonContainerCard.setStrokeColor(colorStateList);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Deprecated(message = "This function will be private in the future. Please use the configure function")
    public final void setButtonStyle(@NotNull Style style) throws NoWhenBranchMatchedException {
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
            if (i != CUSTOM_STYLE_INDEX) {
                throw new NoWhenBranchMatchedException();
            }
            applyStyle(ButtonStyleResourceHolder.TransactionalStyle.INSTANCE);
        }
    }

    public final void setIcon(@NotNull MAAssetType assetType) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        this.iconAssetType = assetType;
        showBtnIcon(assetType);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        this.binding.widgetsContainerCl.setPadding(left, top, right, bottom);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    @Deprecated(message = "This function will be private in the future. Please use the configure function")
    public final void setTextStyle(@NotNull MATextStyleConfig textConfig) {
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
            Intrinsics.checkNotNullExpressionValue(textView, "buttonText");
            textView.setTextAppearance(textStyle.intValue());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, CUSTOM_STYLE_INDEX, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setButtonBackgroundColor(int color) {
        this.binding.buttonContainerCard.setCardBackgroundColor(color);
    }

    public final void setButtonStrokeColor(int color) {
        this.binding.buttonContainerCard.setStrokeColor(color);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAHyperionButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaLayoutHyperionButtonBinding maLayoutHyperionButtonBindingInflate = MaLayoutHyperionButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maLayoutHyperionButtonBindingInflate, "inflate(...)");
        this.binding = maLayoutHyperionButtonBindingInflate;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(true);
        setFocusable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MAHyperionButton, R.attr.buttonType, R.style.DefaultMAHyperionButtonStyle);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.MAHyperionButton_android_text);
            string = string == null ? "" : string;
            String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MAHyperionButton_android_contentDescription);
            string2 = string2 == null ? string : string2;
            this.binding.buttonText.setText(string);
            setContentDescription(string2);
            r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton.1
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            Style[] styleArrValues = Style.values();
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.MAHyperionButton_buttonType, 0);
            if (i2 == CUSTOM_STYLE_INDEX) {
                setCustomStyle(typedArrayObtainStyledAttributes);
            } else {
                setButtonStyle(styleArrValues[i2]);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config;", "", "buttonStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "textStyle", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "iconConfig", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;)V", "getButtonStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "getTextStyle", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getIconConfig", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IconConfig", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final Style buttonStyle;

        @Nullable
        private final IconConfig iconConfig;

        @NotNull
        private final MATextStyleConfig textStyle;

        public Config(@NotNull Style style, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable IconConfig iconConfig) {
            Intrinsics.checkNotNullParameter(style, "buttonStyle");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyle");
            this.buttonStyle = style;
            this.textStyle = mATextStyleConfig;
            this.iconConfig = iconConfig;
        }

        public static /* synthetic */ Config copy$default(Config config, Style style, MATextStyleConfig mATextStyleConfig, IconConfig iconConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                style = config.buttonStyle;
            }
            if ((i & 2) != 0) {
                mATextStyleConfig = config.textStyle;
            }
            if ((i & MAHyperionButton.CUSTOM_STYLE_INDEX) != 0) {
                iconConfig = config.iconConfig;
            }
            return config.copy(style, mATextStyleConfig, iconConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Style getButtonStyle() {
            return this.buttonStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MATextStyleConfig getTextStyle() {
            return this.textStyle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final IconConfig getIconConfig() {
            return this.iconConfig;
        }

        @NotNull
        public final Config copy(@NotNull Style buttonStyle, @NotNull MATextStyleConfig textStyle, @Nullable IconConfig iconConfig) {
            Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
            Intrinsics.checkNotNullParameter(textStyle, "textStyle");
            return new Config(buttonStyle, textStyle, iconConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return this.buttonStyle == config.buttonStyle && Intrinsics.areEqual(this.textStyle, config.textStyle) && Intrinsics.areEqual(this.iconConfig, config.iconConfig);
        }

        @NotNull
        public final Style getButtonStyle() {
            return this.buttonStyle;
        }

        @Nullable
        public final IconConfig getIconConfig() {
            return this.iconConfig;
        }

        @NotNull
        public final MATextStyleConfig getTextStyle() {
            return this.textStyle;
        }

        public int hashCode() {
            int iHashCode = ((this.buttonStyle.hashCode() * 31) + this.textStyle.hashCode()) * 31;
            IconConfig iconConfig = this.iconConfig;
            return iHashCode + (iconConfig == null ? 0 : iconConfig.hashCode());
        }

        @NotNull
        public String toString() {
            return "Config(buttonStyle=" + this.buttonStyle + ", textStyle=" + this.textStyle + ", iconConfig=" + this.iconConfig + ")";
        }

        public /* synthetic */ Config(Style style, MATextStyleConfig mATextStyleConfig, IconConfig iconConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(style, mATextStyleConfig, (i & MAHyperionButton.CUSTOM_STYLE_INDEX) != 0 ? null : iconConfig);
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Config$IconConfig;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "size", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "iconTextSeparation", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dimensionSpecTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getIconTextSeparation", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getDimensionSpecTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class IconConfig {

            @NotNull
            private final MAAssetType asset;

            @NotNull
            private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer;

            @Nullable
            private final MADimensionSpec iconTextSeparation;

            @NotNull
            private final MAAssetTypeRendererFactory rendererFactory;

            @NotNull
            private final MASize size;

            public IconConfig(@NotNull MAAssetType mAAssetType, @NotNull MASize mASize, @Nullable MADimensionSpec mADimensionSpec, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
                Intrinsics.checkNotNullParameter(mAAssetType, "asset");
                Intrinsics.checkNotNullParameter(mASize, "size");
                Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionSpecTransformer");
                this.asset = mAAssetType;
                this.size = mASize;
                this.iconTextSeparation = mADimensionSpec;
                this.rendererFactory = mAAssetTypeRendererFactory;
                this.dimensionSpecTransformer = mADimensionSpecTransformer;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ IconConfig copy$default(IconConfig iconConfig, MAAssetType mAAssetType, MASize mASize, MADimensionSpec mADimensionSpec, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer mADimensionSpecTransformer, int i, Object obj) {
                if ((i & 1) != 0) {
                    mAAssetType = iconConfig.asset;
                }
                if ((i & 2) != 0) {
                    mASize = iconConfig.size;
                }
                if ((i & MAHyperionButton.CUSTOM_STYLE_INDEX) != 0) {
                    mADimensionSpec = iconConfig.iconTextSeparation;
                }
                if ((i & 8) != 0) {
                    mAAssetTypeRendererFactory = iconConfig.rendererFactory;
                }
                if ((i & 16) != 0) {
                    mADimensionSpecTransformer = iconConfig.dimensionSpecTransformer;
                }
                MADimensionSpecTransformer mADimensionSpecTransformer2 = mADimensionSpecTransformer;
                MADimensionSpec mADimensionSpec2 = mADimensionSpec;
                return iconConfig.copy(mAAssetType, mASize, mADimensionSpec2, mAAssetTypeRendererFactory, mADimensionSpecTransformer2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MASize getSize() {
                return this.size;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MADimensionSpec getIconTextSeparation() {
                return this.iconTextSeparation;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @NotNull
            public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> component5() {
                return this.dimensionSpecTransformer;
            }

            @NotNull
            public final IconConfig copy(@NotNull MAAssetType asset, @NotNull MASize size, @Nullable MADimensionSpec iconTextSeparation, @NotNull MAAssetTypeRendererFactory rendererFactory, @NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                Intrinsics.checkNotNullParameter(size, "size");
                Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
                Intrinsics.checkNotNullParameter(dimensionSpecTransformer, "dimensionSpecTransformer");
                return new IconConfig(asset, size, iconTextSeparation, rendererFactory, dimensionSpecTransformer);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof IconConfig)) {
                    return false;
                }
                IconConfig iconConfig = (IconConfig) other;
                return Intrinsics.areEqual(this.asset, iconConfig.asset) && Intrinsics.areEqual(this.size, iconConfig.size) && Intrinsics.areEqual(this.iconTextSeparation, iconConfig.iconTextSeparation) && Intrinsics.areEqual(this.rendererFactory, iconConfig.rendererFactory) && Intrinsics.areEqual(this.dimensionSpecTransformer, iconConfig.dimensionSpecTransformer);
            }

            @NotNull
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @NotNull
            public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionSpecTransformer() {
                return this.dimensionSpecTransformer;
            }

            @Nullable
            public final MADimensionSpec getIconTextSeparation() {
                return this.iconTextSeparation;
            }

            @NotNull
            public final MAAssetTypeRendererFactory getRendererFactory() {
                return this.rendererFactory;
            }

            @NotNull
            public final MASize getSize() {
                return this.size;
            }

            public int hashCode() {
                int iHashCode = ((this.asset.hashCode() * 31) + this.size.hashCode()) * 31;
                MADimensionSpec mADimensionSpec = this.iconTextSeparation;
                return ((((iHashCode + (mADimensionSpec == null ? 0 : mADimensionSpec.hashCode())) * 31) + this.rendererFactory.hashCode()) * 31) + this.dimensionSpecTransformer.hashCode();
            }

            @NotNull
            public String toString() {
                return "IconConfig(asset=" + this.asset + ", size=" + this.size + ", iconTextSeparation=" + this.iconTextSeparation + ", rendererFactory=" + this.rendererFactory + ", dimensionSpecTransformer=" + this.dimensionSpecTransformer + ")";
            }

            public /* synthetic */ IconConfig(MAAssetType mAAssetType, MASize mASize, MADimensionSpec mADimensionSpec, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADimensionSpecTransformer mADimensionSpecTransformer, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mAAssetType, mASize, (i & MAHyperionButton.CUSTOM_STYLE_INDEX) != 0 ? null : mADimensionSpec, mAAssetTypeRendererFactory, mADimensionSpecTransformer);
            }
        }
    }

    public /* synthetic */ MAHyperionButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & CUSTOM_STYLE_INDEX) != 0 ? 0 : i);
    }
}
