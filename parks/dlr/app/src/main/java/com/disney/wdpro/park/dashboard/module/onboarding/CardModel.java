package com.disney.wdpro.park.dashboard.module.onboarding;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.module.onboarding.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010\u0013R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/b;", "", "", "id", "minAppVersion", "analyticsListValue", "", "shouldAutoPaginate", "closeButtonOnLastCard", "", "hoursBetweenShowing", "", "Lcom/disney/wdpro/park/dashboard/module/onboarding/p;", "items", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "f", "a", "Z", "g", "()Z", "b", "I", "c", "Ljava/util/List;", "e", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CardModel {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;
    private final boolean closeButtonOnLastCard;
    private final int hoursBetweenShowing;

    @NotNull
    private final String id;

    @NotNull
    private final List<PermissionModel> items;

    @NotNull
    private final String minAppVersion;
    private final boolean shouldAutoPaginate;

    public CardModel(@NotNull String str, @NotNull String str2, @Nullable String str3, boolean z, boolean z2, int i, @NotNull List<PermissionModel> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "minAppVersion");
        Intrinsics.checkNotNullParameter(list, "items");
        this.id = str;
        this.minAppVersion = str2;
        this.analyticsListValue = str3;
        this.shouldAutoPaginate = z;
        this.closeButtonOnLastCard = z2;
        this.hoursBetweenShowing = i;
        this.items = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getCloseButtonOnLastCard() {
        return this.closeButtonOnLastCard;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHoursBetweenShowing() {
        return this.hoursBetweenShowing;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<PermissionModel> e() {
        return this.items;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardModel)) {
            return false;
        }
        CardModel cardModel = (CardModel) other;
        return Intrinsics.areEqual(this.id, cardModel.id) && Intrinsics.areEqual(this.minAppVersion, cardModel.minAppVersion) && Intrinsics.areEqual(this.analyticsListValue, cardModel.analyticsListValue) && this.shouldAutoPaginate == cardModel.shouldAutoPaginate && this.closeButtonOnLastCard == cardModel.closeButtonOnLastCard && this.hoursBetweenShowing == cardModel.hoursBetweenShowing && Intrinsics.areEqual(this.items, cardModel.items);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getShouldAutoPaginate() {
        return this.shouldAutoPaginate;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.minAppVersion.hashCode()) * 31;
        String str = this.analyticsListValue;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.shouldAutoPaginate)) * 31) + Boolean.hashCode(this.closeButtonOnLastCard)) * 31) + Integer.hashCode(this.hoursBetweenShowing)) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "CardModel(id=" + this.id + ", minAppVersion=" + this.minAppVersion + ", analyticsListValue=" + this.analyticsListValue + ", shouldAutoPaginate=" + this.shouldAutoPaginate + ", closeButtonOnLastCard=" + this.closeButtonOnLastCard + ", hoursBetweenShowing=" + this.hoursBetweenShowing + ", items=" + this.items + ")";
    }
}
