package com.disney.wdpro.ma.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.ui.databinding.MaLayoutIconWithTextViewBinding;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaLayoutIconWithTextViewBinding;", "configure", "", "config", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "applyTextConfig", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "applyIconConfig", "iconConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "Config", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAIconWithTextCompoundView extends LinearLayoutCompat {

    @NotNull
    private MaLayoutIconWithTextViewBinding binding;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "iconConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;)V", "getTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getIconConfig", "()Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Config {

        @NotNull
        private final MAAssetTypeConfig iconConfig;

        @NotNull
        private final MATextStyleConfig textConfig;

        public Config(@NotNull MATextStyleConfig mATextStyleConfig, @NotNull MAAssetTypeConfig mAAssetTypeConfig) {
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "textConfig");
            Intrinsics.checkNotNullParameter(mAAssetTypeConfig, "iconConfig");
            this.textConfig = mATextStyleConfig;
            this.iconConfig = mAAssetTypeConfig;
        }

        public static /* synthetic */ Config copy$default(Config config, MATextStyleConfig mATextStyleConfig, MAAssetTypeConfig mAAssetTypeConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mATextStyleConfig = config.textConfig;
            }
            if ((i & 2) != 0) {
                mAAssetTypeConfig = config.iconConfig;
            }
            return config.copy(mATextStyleConfig, mAAssetTypeConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetTypeConfig getIconConfig() {
            return this.iconConfig;
        }

        @NotNull
        public final Config copy(@NotNull MATextStyleConfig textConfig, @NotNull MAAssetTypeConfig iconConfig) {
            Intrinsics.checkNotNullParameter(textConfig, "textConfig");
            Intrinsics.checkNotNullParameter(iconConfig, "iconConfig");
            return new Config(textConfig, iconConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.textConfig, config.textConfig) && Intrinsics.areEqual(this.iconConfig, config.iconConfig);
        }

        @NotNull
        public final MAAssetTypeConfig getIconConfig() {
            return this.iconConfig;
        }

        @NotNull
        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        public int hashCode() {
            return (this.textConfig.hashCode() * 31) + this.iconConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(textConfig=" + this.textConfig + ", iconConfig=" + this.iconConfig + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAIconWithTextCompoundView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyIconConfig(MAAssetTypeConfig iconConfig) {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer = iconConfig.getDimensionSpecTransformer();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionSpecTransformer.transform(context, iconConfig.getSize().getWidth());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Pair pair = TuplesKt.to(mADimensionInPxTransform, dimensionSpecTransformer.transform(context2, iconConfig.getSize().getHeight()));
        MADimensionSpec.MADimensionInPx mADimensionInPx = (MADimensionSpec.MADimensionInPx) pair.component1();
        MADimensionSpec.MADimensionInPx mADimensionInPx2 = (MADimensionSpec.MADimensionInPx) pair.component2();
        this.binding.iconAssetView.getLayoutParams().width = mADimensionInPx.getPx();
        this.binding.iconAssetView.getLayoutParams().height = mADimensionInPx2.getPx();
        this.binding.iconAssetView.configure(new MAAssetView.MAAssetViewConfig(iconConfig.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        this.binding.iconAssetView.drawAsset(iconConfig.getAsset());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyTextConfig(MATextStyleConfig textConfig) {
        TextView textView = this.binding.textTv;
        Intrinsics.checkNotNullExpressionValue(textView, "textTv");
        MATextStyleConfigKt.applyTextConfig(textView, textConfig);
        setContentDescription(textConfig.getTextWithAccessibility().getAccessibilityText());
    }

    public final void configure(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        applyTextConfig(config.getTextConfig());
        applyIconConfig(config.getIconConfig());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAIconWithTextCompoundView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAIconWithTextCompoundView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        MaLayoutIconWithTextViewBinding maLayoutIconWithTextViewBindingInflate = MaLayoutIconWithTextViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maLayoutIconWithTextViewBindingInflate, "inflate(...)");
        this.binding = maLayoutIconWithTextViewBindingInflate;
    }

    public /* synthetic */ MAIconWithTextCompoundView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
