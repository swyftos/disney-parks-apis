package com.disney.wdpro.ma.orion.compose.ui.review.detail;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrderItemRemovalErrorModel;", "", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "reloadCta", "reloadCtaListener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getReloadCta", "getReloadCtaListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrderItemRemovalErrorModel {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType assetType;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final TextWithAccessibility reloadCta;

    @NotNull
    private final Function0<Unit> reloadCtaListener;

    @NotNull
    private final TextWithAccessibility title;

    public OrderItemRemovalErrorModel(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "reloadCta");
        Intrinsics.checkNotNullParameter(function0, "reloadCtaListener");
        this.assetType = mAAssetType;
        this.title = textWithAccessibility;
        this.description = textWithAccessibility2;
        this.reloadCta = textWithAccessibility3;
        this.reloadCtaListener = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderItemRemovalErrorModel copy$default(OrderItemRemovalErrorModel orderItemRemovalErrorModel, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = orderItemRemovalErrorModel.assetType;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = orderItemRemovalErrorModel.title;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = orderItemRemovalErrorModel.description;
        }
        if ((i & 8) != 0) {
            textWithAccessibility3 = orderItemRemovalErrorModel.reloadCta;
        }
        if ((i & 16) != 0) {
            function0 = orderItemRemovalErrorModel.reloadCtaListener;
        }
        Function0 function1 = function0;
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility2;
        return orderItemRemovalErrorModel.copy(mAAssetType, textWithAccessibility, textWithAccessibility4, textWithAccessibility3, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getReloadCta() {
        return this.reloadCta;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.reloadCtaListener;
    }

    @NotNull
    public final OrderItemRemovalErrorModel copy(@NotNull MAAssetType assetType, @NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility reloadCta, @NotNull Function0<Unit> reloadCtaListener) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(reloadCta, "reloadCta");
        Intrinsics.checkNotNullParameter(reloadCtaListener, "reloadCtaListener");
        return new OrderItemRemovalErrorModel(assetType, title, description, reloadCta, reloadCtaListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderItemRemovalErrorModel)) {
            return false;
        }
        OrderItemRemovalErrorModel orderItemRemovalErrorModel = (OrderItemRemovalErrorModel) other;
        return Intrinsics.areEqual(this.assetType, orderItemRemovalErrorModel.assetType) && Intrinsics.areEqual(this.title, orderItemRemovalErrorModel.title) && Intrinsics.areEqual(this.description, orderItemRemovalErrorModel.description) && Intrinsics.areEqual(this.reloadCta, orderItemRemovalErrorModel.reloadCta) && Intrinsics.areEqual(this.reloadCtaListener, orderItemRemovalErrorModel.reloadCtaListener);
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final TextWithAccessibility getReloadCta() {
        return this.reloadCta;
    }

    @NotNull
    public final Function0<Unit> getReloadCtaListener() {
        return this.reloadCtaListener;
    }

    @NotNull
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((this.assetType.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.reloadCta.hashCode()) * 31) + this.reloadCtaListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrderItemRemovalErrorModel(assetType=" + this.assetType + ", title=" + this.title + ", description=" + this.description + ", reloadCta=" + this.reloadCta + ", reloadCtaListener=" + this.reloadCtaListener + ")";
    }
}
