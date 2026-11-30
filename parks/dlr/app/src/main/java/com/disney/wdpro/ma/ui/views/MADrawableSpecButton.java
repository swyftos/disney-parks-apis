package com.disney.wdpro.ma.ui.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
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
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.ui.databinding.MaLayoutDrawableSpecButtonBinding;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H\u0002J\u0006\u0010#\u001a\u00020$J\u0012\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000eH\u0002J(\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\bH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaLayoutDrawableSpecButtonBinding;", "iconAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "configure", "", "drawableFactoryProvider", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "config", "Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config;", "makeSelector", "Landroid/graphics/drawable/StateListDrawable;", "drawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "drawableSpecPressed", "setUpIcon", "iconConfig", "Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;", "setIcon", "assetType", "getIcon", "setTextStyle", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getText", "", "setButtonBackgroundDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "showBtnIcon", "setPadding", "left", "top", "right", "bottom", "Config", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMADrawableSpecButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADrawableSpecButton.kt\ncom/disney/wdpro/ma/ui/views/MADrawableSpecButton\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
public final class MADrawableSpecButton extends FrameLayout implements MAViewAccessibilityExtensions {

    @NotNull
    private MaLayoutDrawableSpecButtonBinding binding;

    @Nullable
    private MAAssetType iconAssetType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MADrawableSpecButton(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final StateListDrawable makeSelector(MADrawableFactoryProvider drawableFactoryProvider, MADrawableSpec drawableSpec, MADrawableSpec drawableSpecPressed) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableFactoryProvider.create(drawableSpecPressed));
        stateListDrawable.addState(new int[]{R.attr.state_enabled}, drawableFactoryProvider.create(drawableSpec));
        return stateListDrawable;
    }

    private final void setButtonBackgroundDrawable(Drawable drawable) {
        this.binding.widgetsContainerCl.setBackground(drawable);
    }

    private final void setIcon(MAAssetType assetType) {
        this.iconAssetType = assetType;
        showBtnIcon(assetType);
    }

    private final void setTextStyle(MATextStyleConfig textConfig) {
        setContentDescription(textConfig.getTextWithAccessibility().getAccessibilityText());
        this.binding.buttonText.setText(textConfig.getTextWithAccessibility().getText());
        Integer textStyle = textConfig.getTextStyle();
        if (textStyle != null) {
            TextView textView = this.binding.buttonText;
            Intrinsics.checkNotNullExpressionValue(textView, "buttonText");
            textView.setTextAppearance(textStyle.intValue());
        }
    }

    private final void setUpIcon(Config.IconConfig iconConfig) {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer = iconConfig.getDimensionSpecTransformer();
        MASize size = iconConfig.getSize();
        ViewGroup.LayoutParams layoutParams = this.binding.buttonIcon.getLayoutParams();
        if (layoutParams != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = dimensionSpecTransformer.transform(context, size.getHeight()).getPx();
        }
        ViewGroup.LayoutParams layoutParams2 = this.binding.buttonIcon.getLayoutParams();
        if (layoutParams2 != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            layoutParams2.width = dimensionSpecTransformer.transform(context2, size.getWidth()).getPx();
        }
        MADimensionSpec iconTextSeparation = iconConfig.getIconTextSeparation();
        if (iconTextSeparation != null) {
            Flow flow = this.binding.flowHelper;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            flow.setHorizontalGap(dimensionSpecTransformer.transform(context3, iconTextSeparation).getPx());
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

    public final void configure(@NotNull MADrawableFactoryProvider drawableFactoryProvider, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(drawableFactoryProvider, "drawableFactoryProvider");
        Intrinsics.checkNotNullParameter(config, "config");
        setButtonBackgroundDrawable(makeSelector(drawableFactoryProvider, config.getBackgroundDrawableSpec(), config.getBackgroundDrawableSpecPressed()));
        setTextStyle(config.getTextStyle());
        r0.n0(this, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.ui.views.MADrawableSpecButton.configure.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.q0(Button.class.getName());
            }
        });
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MADrawableSpecButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MADrawableSpecButton(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaLayoutDrawableSpecButtonBinding maLayoutDrawableSpecButtonBindingInflate = MaLayoutDrawableSpecButtonBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maLayoutDrawableSpecButtonBindingInflate, "inflate(...)");
        this.binding = maLayoutDrawableSpecButtonBindingInflate;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(true);
        setFocusable(true);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config;", "", "textStyle", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "backgroundDrawableSpec", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "backgroundDrawableSpecPressed", "iconConfig", "Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;)V", "getTextStyle", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getBackgroundDrawableSpec", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableSpec;", "getBackgroundDrawableSpecPressed", "getIconConfig", "()Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IconConfig", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final MADrawableSpec backgroundDrawableSpec;

        @NotNull
        private final MADrawableSpec backgroundDrawableSpecPressed;

        @Nullable
        private final IconConfig iconConfig;

        @NotNull
        private final MATextStyleConfig textStyle;

        public Config(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MADrawableSpec mADrawableSpec, @NotNull MADrawableSpec mADrawableSpec2, @Nullable IconConfig iconConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textStyle");
            Intrinsics.checkNotNullParameter(mADrawableSpec, "backgroundDrawableSpec");
            Intrinsics.checkNotNullParameter(mADrawableSpec2, "backgroundDrawableSpecPressed");
            this.textStyle = mATextStyleConfig;
            this.backgroundDrawableSpec = mADrawableSpec;
            this.backgroundDrawableSpecPressed = mADrawableSpec2;
            this.iconConfig = iconConfig;
        }

        public static /* synthetic */ Config copy$default(Config config, MATextStyleConfig mATextStyleConfig, MADrawableSpec mADrawableSpec, MADrawableSpec mADrawableSpec2, IconConfig iconConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = config.textStyle;
            }
            if ((i & 2) != 0) {
                mADrawableSpec = config.backgroundDrawableSpec;
            }
            if ((i & 4) != 0) {
                mADrawableSpec2 = config.backgroundDrawableSpecPressed;
            }
            if ((i & 8) != 0) {
                iconConfig = config.iconConfig;
            }
            return config.copy(mATextStyleConfig, mADrawableSpec, mADrawableSpec2, iconConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTextStyle() {
            return this.textStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MADrawableSpec getBackgroundDrawableSpec() {
            return this.backgroundDrawableSpec;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MADrawableSpec getBackgroundDrawableSpecPressed() {
            return this.backgroundDrawableSpecPressed;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final IconConfig getIconConfig() {
            return this.iconConfig;
        }

        @NotNull
        public final Config copy(@NotNull MATextStyleConfig textStyle, @NotNull MADrawableSpec backgroundDrawableSpec, @NotNull MADrawableSpec backgroundDrawableSpecPressed, @Nullable IconConfig iconConfig) {
            Intrinsics.checkNotNullParameter(textStyle, "textStyle");
            Intrinsics.checkNotNullParameter(backgroundDrawableSpec, "backgroundDrawableSpec");
            Intrinsics.checkNotNullParameter(backgroundDrawableSpecPressed, "backgroundDrawableSpecPressed");
            return new Config(textStyle, backgroundDrawableSpec, backgroundDrawableSpecPressed, iconConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.textStyle, config.textStyle) && Intrinsics.areEqual(this.backgroundDrawableSpec, config.backgroundDrawableSpec) && Intrinsics.areEqual(this.backgroundDrawableSpecPressed, config.backgroundDrawableSpecPressed) && Intrinsics.areEqual(this.iconConfig, config.iconConfig);
        }

        @NotNull
        public final MADrawableSpec getBackgroundDrawableSpec() {
            return this.backgroundDrawableSpec;
        }

        @NotNull
        public final MADrawableSpec getBackgroundDrawableSpecPressed() {
            return this.backgroundDrawableSpecPressed;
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
            int iHashCode = ((((this.textStyle.hashCode() * 31) + this.backgroundDrawableSpec.hashCode()) * 31) + this.backgroundDrawableSpecPressed.hashCode()) * 31;
            IconConfig iconConfig = this.iconConfig;
            return iHashCode + (iconConfig == null ? 0 : iconConfig.hashCode());
        }

        @NotNull
        public String toString() {
            return "Config(textStyle=" + this.textStyle + ", backgroundDrawableSpec=" + this.backgroundDrawableSpec + ", backgroundDrawableSpecPressed=" + this.backgroundDrawableSpecPressed + ", iconConfig=" + this.iconConfig + ")";
        }

        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JC\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MADrawableSpecButton$Config$IconConfig;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "size", "Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "iconTextSeparation", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "dimensionSpecTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/view_commons/dimension/MASize;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getSize", "()Lcom/disney/wdpro/ma/view_commons/dimension/MASize;", "getIconTextSeparation", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getDimensionSpecTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                if ((i & 4) != 0) {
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
                this(mAAssetType, mASize, (i & 4) != 0 ? null : mADimensionSpec, mAAssetTypeRendererFactory, mADimensionSpecTransformer);
            }
        }

        public /* synthetic */ Config(MATextStyleConfig mATextStyleConfig, MADrawableSpec mADrawableSpec, MADrawableSpec mADrawableSpec2, IconConfig iconConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mATextStyleConfig, mADrawableSpec, mADrawableSpec2, (i & 8) != 0 ? null : iconConfig);
        }
    }

    public /* synthetic */ MADrawableSpecButton(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
