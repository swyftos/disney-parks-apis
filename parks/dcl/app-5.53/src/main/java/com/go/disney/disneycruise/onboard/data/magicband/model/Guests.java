package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Guests.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/Guests;", "", "guestName", "", "personId", OnBoardMetricsAnalyticsConstants.PRODUCTS, "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Products;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V", "getGuestName", "()Ljava/lang/String;", "setGuestName", "(Ljava/lang/String;)V", "getPersonId", "setPersonId", "getProducts", "()Ljava/util/ArrayList;", "setProducts", "(Ljava/util/ArrayList;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Guests {
    private String guestName;
    private String personId;
    private ArrayList<Products> products;

    public Guests() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Guests copy$default(Guests guests, String str, String str2, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guests.guestName;
        }
        if ((i & 2) != 0) {
            str2 = guests.personId;
        }
        if ((i & 4) != 0) {
            arrayList = guests.products;
        }
        return guests.copy(str, str2, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPersonId() {
        return this.personId;
    }

    public final ArrayList<Products> component3() {
        return this.products;
    }

    public final Guests copy(String guestName, String personId, ArrayList<Products> products) {
        Intrinsics.checkNotNullParameter(products, OnBoardMetricsAnalyticsConstants.PRODUCTS);
        return new Guests(guestName, personId, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guests)) {
            return false;
        }
        Guests guests = (Guests) other;
        return Intrinsics.areEqual(this.guestName, guests.guestName) && Intrinsics.areEqual(this.personId, guests.personId) && Intrinsics.areEqual(this.products, guests.products);
    }

    public int hashCode() {
        String str = this.guestName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.personId;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.products.hashCode();
    }

    public String toString() {
        return "Guests(guestName=" + this.guestName + ", personId=" + this.personId + ", products=" + this.products + ")";
    }

    public Guests(String str, String str2, ArrayList<Products> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, OnBoardMetricsAnalyticsConstants.PRODUCTS);
        this.guestName = str;
        this.personId = str2;
        this.products = arrayList;
    }

    public final String getGuestName() {
        return this.guestName;
    }

    public final void setGuestName(String str) {
        this.guestName = str;
    }

    public final String getPersonId() {
        return this.personId;
    }

    public final void setPersonId(String str) {
        this.personId = str;
    }

    public /* synthetic */ Guests(String str, String str2, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? new ArrayList() : arrayList);
    }

    public final ArrayList<Products> getProducts() {
        return this.products;
    }

    public final void setProducts(ArrayList<Products> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.products = arrayList;
    }
}
