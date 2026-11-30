package com.disney.wdpro.ma.orion.pam.payments.domain;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.my_plans_ui.ui.activity.ItineraryHybridActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/domain/OrionPayments;", "", "id", "", ItineraryHybridActivity.TITlE_PARAM, "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getId", "()Ljava/lang/String;", "getTitle", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPayments {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType icon;

    @NotNull
    private final String id;

    @NotNull
    private final String title;

    public OrionPayments(@NotNull String str, @NotNull String str2, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, ItineraryHybridActivity.TITlE_PARAM);
        this.id = str;
        this.title = str2;
        this.icon = mAAssetType;
    }

    public static /* synthetic */ OrionPayments copy$default(OrionPayments orionPayments, String str, String str2, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPayments.id;
        }
        if ((i & 2) != 0) {
            str2 = orionPayments.title;
        }
        if ((i & 4) != 0) {
            mAAssetType = orionPayments.icon;
        }
        return orionPayments.copy(str, str2, mAAssetType);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    public final OrionPayments copy(@NotNull String id, @NotNull String title, @Nullable MAAssetType icon) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, ItineraryHybridActivity.TITlE_PARAM);
        return new OrionPayments(id, title, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPayments)) {
            return false;
        }
        OrionPayments orionPayments = (OrionPayments) other;
        return Intrinsics.areEqual(this.id, orionPayments.id) && Intrinsics.areEqual(this.title, orionPayments.title) && Intrinsics.areEqual(this.icon, orionPayments.icon);
    }

    @Nullable
    public final MAAssetType getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.title.hashCode()) * 31;
        MAAssetType mAAssetType = this.icon;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "OrionPayments(id=" + this.id + ", title=" + this.title + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ OrionPayments(String str, String str2, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : mAAssetType);
    }
}
