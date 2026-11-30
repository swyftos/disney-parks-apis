package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/PremierPassHomeBannerProduct;", "", "id", "", "type", "subType", RecommenderServiceConstants.DATE, "guestIdentifiers", "", "Lcom/disney/wdpro/recommender/services/model/GuestIdentifier;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getType", "getSubType", "getDate", "getGuestIdentifiers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class PremierPassHomeBannerProduct {

    @NotNull
    private final String date;

    @NotNull
    private final List<GuestIdentifier> guestIdentifiers;

    @NotNull
    private final String id;

    @NotNull
    private final String subType;

    @NotNull
    private final String type;

    public PremierPassHomeBannerProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<GuestIdentifier> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, "subType");
        Intrinsics.checkNotNullParameter(str4, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(list, "guestIdentifiers");
        this.id = str;
        this.type = str2;
        this.subType = str3;
        this.date = str4;
        this.guestIdentifiers = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PremierPassHomeBannerProduct copy$default(PremierPassHomeBannerProduct premierPassHomeBannerProduct, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = premierPassHomeBannerProduct.id;
        }
        if ((i & 2) != 0) {
            str2 = premierPassHomeBannerProduct.type;
        }
        if ((i & 4) != 0) {
            str3 = premierPassHomeBannerProduct.subType;
        }
        if ((i & 8) != 0) {
            str4 = premierPassHomeBannerProduct.date;
        }
        if ((i & 16) != 0) {
            list = premierPassHomeBannerProduct.guestIdentifiers;
        }
        List list2 = list;
        String str5 = str3;
        return premierPassHomeBannerProduct.copy(str, str2, str5, str4, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final List<GuestIdentifier> component5() {
        return this.guestIdentifiers;
    }

    @NotNull
    public final PremierPassHomeBannerProduct copy(@NotNull String id, @NotNull String type, @NotNull String subType, @NotNull String date, @NotNull List<GuestIdentifier> guestIdentifiers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(date, RecommenderServiceConstants.DATE);
        Intrinsics.checkNotNullParameter(guestIdentifiers, "guestIdentifiers");
        return new PremierPassHomeBannerProduct(id, type, subType, date, guestIdentifiers);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierPassHomeBannerProduct)) {
            return false;
        }
        PremierPassHomeBannerProduct premierPassHomeBannerProduct = (PremierPassHomeBannerProduct) other;
        return Intrinsics.areEqual(this.id, premierPassHomeBannerProduct.id) && Intrinsics.areEqual(this.type, premierPassHomeBannerProduct.type) && Intrinsics.areEqual(this.subType, premierPassHomeBannerProduct.subType) && Intrinsics.areEqual(this.date, premierPassHomeBannerProduct.date) && Intrinsics.areEqual(this.guestIdentifiers, premierPassHomeBannerProduct.guestIdentifiers);
    }

    @NotNull
    public final String getDate() {
        return this.date;
    }

    @NotNull
    public final List<GuestIdentifier> getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getSubType() {
        return this.subType;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.subType.hashCode()) * 31) + this.date.hashCode()) * 31) + this.guestIdentifiers.hashCode();
    }

    @NotNull
    public String toString() {
        return "PremierPassHomeBannerProduct(id=" + this.id + ", type=" + this.type + ", subType=" + this.subType + ", date=" + this.date + ", guestIdentifiers=" + this.guestIdentifiers + ")";
    }
}
