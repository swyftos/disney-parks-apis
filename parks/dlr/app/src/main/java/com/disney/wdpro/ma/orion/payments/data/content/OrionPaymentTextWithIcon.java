package com.disney.wdpro.ma.orion.payments.data.content;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/data/content/OrionPaymentTextWithIcon;", MAAnalyticsSList.EMPTY, "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", MAAnalyticsSList.EMPTY, "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentTextWithIcon {

    @NotNull
    private final MAAssetType icon;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public OrionPaymentTextWithIcon(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mAAssetType, "icon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.icon = mAAssetType;
        this.textWithAccessibility = textWithAccessibility;
    }

    public static /* synthetic */ OrionPaymentTextWithIcon copy$default(OrionPaymentTextWithIcon orionPaymentTextWithIcon, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = orionPaymentTextWithIcon.icon;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = orionPaymentTextWithIcon.textWithAccessibility;
        }
        return orionPaymentTextWithIcon.copy(mAAssetType, textWithAccessibility);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @NotNull
    public final OrionPaymentTextWithIcon copy(@NotNull MAAssetType icon, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        return new OrionPaymentTextWithIcon(icon, textWithAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentTextWithIcon)) {
            return false;
        }
        OrionPaymentTextWithIcon orionPaymentTextWithIcon = (OrionPaymentTextWithIcon) other;
        return Intrinsics.areEqual(this.icon, orionPaymentTextWithIcon.icon) && Intrinsics.areEqual(this.textWithAccessibility, orionPaymentTextWithIcon.textWithAccessibility);
    }

    @NotNull
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        return (this.icon.hashCode() * 31) + this.textWithAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPaymentTextWithIcon(icon=" + this.icon + ", textWithAccessibility=" + this.textWithAccessibility + ")";
    }
}
