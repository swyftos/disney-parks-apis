package com.disney.wdpro.service.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations;", "Ljava/io/Serializable;", "<init>", "()V", "affiliations", "", "Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation;", "guestAffiliations", "getGuestAffiliations", "()Ljava/util/List;", "isMepPartner", "", "()Z", "GuestAffiliation", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGuestAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1761#2,3:49\n*S KotlinDebug\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations\n*L\n16#1:49,3\n*E\n"})
public final class GuestAffiliations implements Serializable {

    @NotNull
    private static final String STATUS_ACTIVE = "ACTIVE";

    @NotNull
    private static final String SUBTYPE_PARTNER = "PARTNER";

    @Nullable
    private final List<GuestAffiliation> affiliations;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation;", "Ljava/io/Serializable;", "<init>", "()V", "affiliationIds", "", "Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation$AffiliationID;", "subType", "", "getSubType", "()Ljava/lang/String;", "status", "getStatus", "pernr", "getPernr", "AffiliationID", "Companion", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGuestAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n230#2,2:49\n*S KotlinDebug\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation\n*L\n29#1:49,2\n*E\n"})
    public static final class GuestAffiliation implements Serializable {

        @NotNull
        public static final String PERNR = "PERNR";

        @Nullable
        private final List<AffiliationID> affiliationIds;

        @Nullable
        private final String status;

        @Nullable
        private final String subType;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation$AffiliationID;", "Ljava/io/Serializable;", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "type", "getType", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class AffiliationID implements Serializable {

            @Nullable
            private final String id;

            @Nullable
            private final String type;

            @Nullable
            public final String getId() {
                return this.id;
            }

            @Nullable
            public final String getType() {
                return this.type;
            }
        }

        @NotNull
        public final String getPernr() {
            String id;
            List<AffiliationID> list = this.affiliationIds;
            if (list == null) {
                return "";
            }
            for (AffiliationID affiliationID : list) {
                if (Intrinsics.areEqual(PERNR, affiliationID.getType())) {
                    return (affiliationID == null || (id = affiliationID.getId()) == null) ? "" : id;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final String getSubType() {
            return this.subType;
        }
    }

    @NotNull
    public final List<GuestAffiliation> getGuestAffiliations() {
        List<GuestAffiliation> list = this.affiliations;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final boolean isMepPartner() {
        List<GuestAffiliation> list = this.affiliations;
        if (list != null) {
            List<GuestAffiliation> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (GuestAffiliation guestAffiliation : list2) {
                if (Intrinsics.areEqual(STATUS_ACTIVE, guestAffiliation.getStatus()) && Intrinsics.areEqual("PARTNER", guestAffiliation.getSubType())) {
                    return true;
                }
            }
        }
        return false;
    }
}
