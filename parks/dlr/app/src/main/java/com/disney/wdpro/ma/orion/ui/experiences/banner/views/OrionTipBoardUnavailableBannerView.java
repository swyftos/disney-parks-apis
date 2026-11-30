package com.disney.wdpro.ma.orion.ui.experiences.banner.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.databinding.OrionTipboardSmartBannerUnavailableViewBinding;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u000e\u001a\u00020\u0002H\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u000b\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView;", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardGenericBannerView;", "Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerUnavailableViewBinding;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/OrionTipboardSmartBannerUnavailableViewBinding;", "initViewBinding", "setUpView", "", "config", "Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "BannerConfig", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionTipBoardUnavailableBannerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionTipBoardUnavailableBannerView.kt\ncom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final class OrionTipBoardUnavailableBannerView extends OrionTipBoardGenericBannerView<OrionTipboardSmartBannerUnavailableViewBinding> {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardUnavailableBannerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final OrionTipboardSmartBannerUnavailableViewBinding getBinding() {
        return get_binding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setUpView(@NotNull BannerConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        TextView textView = getBinding().tvPurchaseBanner;
        TextWithAccessibility purchaseBannerText = config.getPurchaseBannerText();
        textView.setText(purchaseBannerText != null ? purchaseBannerText.getText() : null);
        Integer strokeColor = config.getStrokeColor();
        if (strokeColor != null) {
            getBinding().tvPurchaseBanner.setTextColor(strokeColor.intValue());
        }
        getBinding().ivGeniePlus.configure(config.getAssetViewConfiguration());
        getBinding().ivGeniePlus.drawAsset(config.getGenieAsset());
        View rootView = getRootView();
        TextWithAccessibility purchaseBannerText2 = config.getPurchaseBannerText();
        rootView.setContentDescription(purchaseBannerText2 != null ? purchaseBannerText2.getAccessibilityText() : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardUnavailableBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ma.orion.ui.experiences.banner.views.OrionTipBoardGenericBannerView
    @NotNull
    public OrionTipboardSmartBannerUnavailableViewBinding initViewBinding() {
        OrionTipboardSmartBannerUnavailableViewBinding orionTipboardSmartBannerUnavailableViewBindingInflate = OrionTipboardSmartBannerUnavailableViewBinding.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(orionTipboardSmartBannerUnavailableViewBindingInflate, "inflate(...)");
        return orionTipboardSmartBannerUnavailableViewBindingInflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OrionTipBoardUnavailableBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ OrionTipBoardUnavailableBannerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J:\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "", "assetViewConfiguration", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "purchaseBannerText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "strokeColor", "", "genieAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getAssetViewConfiguration", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "getPurchaseBannerText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getStrokeColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGenieAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "copy", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/ui/experiences/banner/views/OrionTipBoardUnavailableBannerView$BannerConfig;", "equals", "", "other", "hashCode", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BannerConfig {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetView.MAAssetViewConfig assetViewConfiguration;

        @NotNull
        private final MAAssetType genieAsset;

        @Nullable
        private final TextWithAccessibility purchaseBannerText;

        @Nullable
        private final Integer strokeColor;

        public BannerConfig(@NotNull MAAssetView.MAAssetViewConfig mAAssetViewConfig, @Nullable TextWithAccessibility textWithAccessibility, @Nullable Integer num, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetViewConfig, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(mAAssetType, "genieAsset");
            this.assetViewConfiguration = mAAssetViewConfig;
            this.purchaseBannerText = textWithAccessibility;
            this.strokeColor = num;
            this.genieAsset = mAAssetType;
        }

        public static /* synthetic */ BannerConfig copy$default(BannerConfig bannerConfig, MAAssetView.MAAssetViewConfig mAAssetViewConfig, TextWithAccessibility textWithAccessibility, Integer num, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetViewConfig = bannerConfig.assetViewConfiguration;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = bannerConfig.purchaseBannerText;
            }
            if ((i & 4) != 0) {
                num = bannerConfig.strokeColor;
            }
            if ((i & 8) != 0) {
                mAAssetType = bannerConfig.genieAsset;
            }
            return bannerConfig.copy(mAAssetViewConfig, textWithAccessibility, num, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getPurchaseBannerText() {
            return this.purchaseBannerText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getStrokeColor() {
            return this.strokeColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @NotNull
        public final BannerConfig copy(@NotNull MAAssetView.MAAssetViewConfig assetViewConfiguration, @Nullable TextWithAccessibility purchaseBannerText, @Nullable Integer strokeColor, @NotNull MAAssetType genieAsset) {
            Intrinsics.checkNotNullParameter(assetViewConfiguration, "assetViewConfiguration");
            Intrinsics.checkNotNullParameter(genieAsset, "genieAsset");
            return new BannerConfig(assetViewConfiguration, purchaseBannerText, strokeColor, genieAsset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BannerConfig)) {
                return false;
            }
            BannerConfig bannerConfig = (BannerConfig) other;
            return Intrinsics.areEqual(this.assetViewConfiguration, bannerConfig.assetViewConfiguration) && Intrinsics.areEqual(this.purchaseBannerText, bannerConfig.purchaseBannerText) && Intrinsics.areEqual(this.strokeColor, bannerConfig.strokeColor) && Intrinsics.areEqual(this.genieAsset, bannerConfig.genieAsset);
        }

        @NotNull
        public final MAAssetView.MAAssetViewConfig getAssetViewConfiguration() {
            return this.assetViewConfiguration;
        }

        @NotNull
        public final MAAssetType getGenieAsset() {
            return this.genieAsset;
        }

        @Nullable
        public final TextWithAccessibility getPurchaseBannerText() {
            return this.purchaseBannerText;
        }

        @Nullable
        public final Integer getStrokeColor() {
            return this.strokeColor;
        }

        public int hashCode() {
            int iHashCode = this.assetViewConfiguration.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.purchaseBannerText;
            int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
            Integer num = this.strokeColor;
            return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.genieAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "BannerConfig(assetViewConfiguration=" + this.assetViewConfiguration + ", purchaseBannerText=" + this.purchaseBannerText + ", strokeColor=" + this.strokeColor + ", genieAsset=" + this.genieAsset + ")";
        }

        public /* synthetic */ BannerConfig(MAAssetView.MAAssetViewConfig mAAssetViewConfig, TextWithAccessibility textWithAccessibility, Integer num, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetViewConfig, (i & 2) != 0 ? null : textWithAccessibility, (i & 4) != 0 ? null : num, mAAssetType);
        }
    }
}
