package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/SupportedCardList;", MAAnalyticsSList.EMPTY, "accessibility", MAAnalyticsSList.EMPTY, "icons", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getAccessibility", "()Ljava/lang/String;", "getIcons", "()Ljava/util/List;", "component1", "component2", "copy", "equals", MAAnalyticsSList.EMPTY, "other", "hashCode", MAAnalyticsSList.EMPTY, "toString", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SupportedCardList {

    @NotNull
    private final String accessibility;

    @NotNull
    private final List<MAAssetType> icons;

    public SupportedCardList(@NotNull String str, @NotNull List<? extends MAAssetType> list) {
        Intrinsics.checkNotNullParameter(str, "accessibility");
        Intrinsics.checkNotNullParameter(list, "icons");
        this.accessibility = str;
        this.icons = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SupportedCardList copy$default(SupportedCardList supportedCardList, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = supportedCardList.accessibility;
        }
        if ((i & 2) != 0) {
            list = supportedCardList.icons;
        }
        return supportedCardList.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final List<MAAssetType> component2() {
        return this.icons;
    }

    @NotNull
    public final SupportedCardList copy(@NotNull String accessibility, @NotNull List<? extends MAAssetType> icons) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(icons, "icons");
        return new SupportedCardList(accessibility, icons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SupportedCardList)) {
            return false;
        }
        SupportedCardList supportedCardList = (SupportedCardList) other;
        return Intrinsics.areEqual(this.accessibility, supportedCardList.accessibility) && Intrinsics.areEqual(this.icons, supportedCardList.icons);
    }

    @NotNull
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final List<MAAssetType> getIcons() {
        return this.icons;
    }

    public int hashCode() {
        return (this.accessibility.hashCode() * 31) + this.icons.hashCode();
    }

    @NotNull
    public String toString() {
        return "SupportedCardList(accessibility=" + this.accessibility + ", icons=" + this.icons + ")";
    }
}
