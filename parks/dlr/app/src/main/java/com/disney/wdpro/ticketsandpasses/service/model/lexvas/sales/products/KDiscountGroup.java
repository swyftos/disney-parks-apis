package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Affiliation;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003JK\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR%\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KDiscountGroup;", "Ljava/io/Serializable;", TicketsAndPassesConstants.KEY_ID, "", TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_AFFILIATIONS, "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Affiliation;", "Lkotlin/collections/ArrayList;", "name", "urlFriendlyId", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAffiliations", "()Ljava/util/ArrayList;", "getName", "getUrlFriendlyId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KDiscountGroup implements Serializable {

    @Nullable
    private final ArrayList<Affiliation> affiliations;

    @Nullable
    private final String id;

    @Nullable
    private final String name;

    @Nullable
    private final String urlFriendlyId;

    public KDiscountGroup() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KDiscountGroup copy$default(KDiscountGroup kDiscountGroup, String str, ArrayList arrayList, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kDiscountGroup.id;
        }
        if ((i & 2) != 0) {
            arrayList = kDiscountGroup.affiliations;
        }
        if ((i & 4) != 0) {
            str2 = kDiscountGroup.name;
        }
        if ((i & 8) != 0) {
            str3 = kDiscountGroup.urlFriendlyId;
        }
        return kDiscountGroup.copy(str, arrayList, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final ArrayList<Affiliation> component2() {
        return this.affiliations;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    @NotNull
    public final KDiscountGroup copy(@Nullable String id, @Nullable ArrayList<Affiliation> affiliations, @Nullable String name, @Nullable String urlFriendlyId) {
        return new KDiscountGroup(id, affiliations, name, urlFriendlyId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KDiscountGroup)) {
            return false;
        }
        KDiscountGroup kDiscountGroup = (KDiscountGroup) other;
        return Intrinsics.areEqual(this.id, kDiscountGroup.id) && Intrinsics.areEqual(this.affiliations, kDiscountGroup.affiliations) && Intrinsics.areEqual(this.name, kDiscountGroup.name) && Intrinsics.areEqual(this.urlFriendlyId, kDiscountGroup.urlFriendlyId);
    }

    @Nullable
    public final ArrayList<Affiliation> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<Affiliation> arrayList = this.affiliations;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.name;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.urlFriendlyId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "KDiscountGroup(id=" + this.id + ", affiliations=" + this.affiliations + ", name=" + this.name + ", urlFriendlyId=" + this.urlFriendlyId + ")";
    }

    public KDiscountGroup(@Nullable String str, @Nullable ArrayList<Affiliation> arrayList, @Nullable String str2, @Nullable String str3) {
        this.id = str;
        this.affiliations = arrayList;
        this.name = str2;
        this.urlFriendlyId = str3;
    }

    public /* synthetic */ KDiscountGroup(String str, ArrayList arrayList, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : arrayList, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
    }
}
