package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.CouchbaseResourceConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003Ju\u0010\u001c\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\u001c\b\u0002\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R*\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProductData;", "Ljava/io/Serializable;", "adultProducts", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProduct;", "Lkotlin/collections/ArrayList;", "childProducts", "title", "", CouchbaseResourceConstants.DESCRIPTION, "parkSpecificDescription", CouchbaseResourceConstants.IMAGE_URL, "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAdultProducts", "()Ljava/util/ArrayList;", "getChildProducts", "getTitle", "()Ljava/lang/String;", "getDescription", "getParkSpecificDescription", "getImageUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KProductData implements Serializable {

    @SerializedName(TicketsAndPassesConstants.ADULT)
    @Nullable
    private final ArrayList<KProduct> adultProducts;

    @SerializedName(TicketsAndPassesConstants.CHILD)
    @Nullable
    private final ArrayList<KProduct> childProducts;

    @Nullable
    private final String description;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final String parkSpecificDescription;

    @Nullable
    private final String title;

    public KProductData() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KProductData copy$default(KProductData kProductData, ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = kProductData.adultProducts;
        }
        if ((i & 2) != 0) {
            arrayList2 = kProductData.childProducts;
        }
        if ((i & 4) != 0) {
            str = kProductData.title;
        }
        if ((i & 8) != 0) {
            str2 = kProductData.description;
        }
        if ((i & 16) != 0) {
            str3 = kProductData.parkSpecificDescription;
        }
        if ((i & 32) != 0) {
            str4 = kProductData.imageUrl;
        }
        String str5 = str3;
        String str6 = str4;
        return kProductData.copy(arrayList, arrayList2, str, str2, str5, str6);
    }

    @Nullable
    public final ArrayList<KProduct> component1() {
        return this.adultProducts;
    }

    @Nullable
    public final ArrayList<KProduct> component2() {
        return this.childProducts;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getParkSpecificDescription() {
        return this.parkSpecificDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final KProductData copy(@Nullable ArrayList<KProduct> adultProducts, @Nullable ArrayList<KProduct> childProducts, @Nullable String title, @Nullable String description, @Nullable String parkSpecificDescription, @Nullable String imageUrl) {
        return new KProductData(adultProducts, childProducts, title, description, parkSpecificDescription, imageUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KProductData)) {
            return false;
        }
        KProductData kProductData = (KProductData) other;
        return Intrinsics.areEqual(this.adultProducts, kProductData.adultProducts) && Intrinsics.areEqual(this.childProducts, kProductData.childProducts) && Intrinsics.areEqual(this.title, kProductData.title) && Intrinsics.areEqual(this.description, kProductData.description) && Intrinsics.areEqual(this.parkSpecificDescription, kProductData.parkSpecificDescription) && Intrinsics.areEqual(this.imageUrl, kProductData.imageUrl);
    }

    @Nullable
    public final ArrayList<KProduct> getAdultProducts() {
        return this.adultProducts;
    }

    @Nullable
    public final ArrayList<KProduct> getChildProducts() {
        return this.childProducts;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getParkSpecificDescription() {
        return this.parkSpecificDescription;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        ArrayList<KProduct> arrayList = this.adultProducts;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<KProduct> arrayList2 = this.childProducts;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.parkSpecificDescription;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageUrl;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KProductData(adultProducts=" + this.adultProducts + ", childProducts=" + this.childProducts + ", title=" + this.title + ", description=" + this.description + ", parkSpecificDescription=" + this.parkSpecificDescription + ", imageUrl=" + this.imageUrl + ")";
    }

    public KProductData(@Nullable ArrayList<KProduct> arrayList, @Nullable ArrayList<KProduct> arrayList2, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.adultProducts = arrayList;
        this.childProducts = arrayList2;
        this.title = str;
        this.description = str2;
        this.parkSpecificDescription = str3;
        this.imageUrl = str4;
    }

    public /* synthetic */ KProductData(ArrayList arrayList, ArrayList arrayList2, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : arrayList, (i & 2) != 0 ? null : arrayList2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }
}
