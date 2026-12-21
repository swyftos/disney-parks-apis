package com.disney.wdpro.ma.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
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

/* JADX INFO: compiled from: MAIconWithTextCompoundView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaLayoutIconWithTextViewBinding;", "applyIconConfig", "", "iconConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "applyTextConfig", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "configure", "config", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "Config", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAIconWithTextCompoundView extends LinearLayoutCompat {
    private MaLayoutIconWithTextViewBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAIconWithTextCompoundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAIconWithTextCompoundView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MAIconWithTextCompoundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        MaLayoutIconWithTextViewBinding maLayoutIconWithTextViewBindingInflate = MaLayoutIconWithTextViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maLayoutIconWithTextViewBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = maLayoutIconWithTextViewBindingInflate;
    }

    /* JADX INFO: compiled from: MAIconWithTextCompoundView.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView$Config;", "", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "textConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "iconConfig", "<init>", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "getIconConfig", "()Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Config {
        private final MAAssetTypeConfig iconConfig;
        private final MATextStyleConfig textConfig;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.textConfig, config.textConfig) && Intrinsics.areEqual(this.iconConfig, config.iconConfig);
        }

        public int hashCode() {
            return (this.textConfig.hashCode() * 31) + this.iconConfig.hashCode();
        }

        public String toString() {
            return "Config(textConfig=" + this.textConfig + ", iconConfig=" + this.iconConfig + ")";
        }

        public Config(MATextStyleConfig textConfig, MAAssetTypeConfig iconConfig) {
            Intrinsics.checkNotNullParameter(textConfig, "textConfig");
            Intrinsics.checkNotNullParameter(iconConfig, "iconConfig");
            this.textConfig = textConfig;
            this.iconConfig = iconConfig;
        }

        public final MATextStyleConfig getTextConfig() {
            return this.textConfig;
        }

        public final MAAssetTypeConfig getIconConfig() {
            return this.iconConfig;
        }
    }

    public final void configure(Config config) throws MAAssetView.MARendererFactoryNotSetException {
        Intrinsics.checkNotNullParameter(config, "config");
        applyTextConfig(config.getTextConfig());
        applyIconConfig(config.getIconConfig());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyTextConfig(MATextStyleConfig textConfig) {
        TextView textView = this.binding.textTv;
        Intrinsics.checkNotNullExpressionValue(textView, "binding.textTv");
        MATextStyleConfigKt.applyTextConfig(textView, textConfig);
        setContentDescription(textConfig.getTextWithAccessibility().getAccessibilityText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyIconConfig(MAAssetTypeConfig iconConfig) throws MAAssetView.MARendererFactoryNotSetException {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionSpecTransformer = iconConfig.getDimensionSpecTransformer();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        MADimensionSpec.MADimensionInPx mADimensionInPxTransform = dimensionSpecTransformer.transform(context, iconConfig.getSize().getWidth());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        Pair pair = TuplesKt.to(mADimensionInPxTransform, dimensionSpecTransformer.transform(context2, iconConfig.getSize().getHeight()));
        MADimensionSpec.MADimensionInPx mADimensionInPx = (MADimensionSpec.MADimensionInPx) pair.component1();
        MADimensionSpec.MADimensionInPx mADimensionInPx2 = (MADimensionSpec.MADimensionInPx) pair.component2();
        this.binding.iconAssetView.getLayoutParams().width = mADimensionInPx.getPx();
        this.binding.iconAssetView.getLayoutParams().height = mADimensionInPx2.getPx();
        this.binding.iconAssetView.configure(new MAAssetView.MAAssetViewConfig(iconConfig.getRendererFactory(), null, null, 6, null));
        this.binding.iconAssetView.drawAsset(iconConfig.getAsset());
    }
}
