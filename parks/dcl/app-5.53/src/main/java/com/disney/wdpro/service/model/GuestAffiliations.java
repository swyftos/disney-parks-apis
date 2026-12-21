package com.disney.wdpro.service.model;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GuestAffiliations.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0002\f\rB\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations;", "Ljava/io/Serializable;", "()V", "affiliations", "", "Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation;", "guestAffiliations", "getGuestAffiliations", "()Ljava/util/List;", "isMepPartner", "", "()Z", "Companion", "GuestAffiliation", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuestAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1747#2,3:49\n*S KotlinDebug\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations\n*L\n16#1:49,3\n*E\n"})
public final class GuestAffiliations implements Serializable {
    private static final String STATUS_ACTIVE = "ACTIVE";
    private static final String SUBTYPE_PARTNER = "PARTNER";
    private final List<GuestAffiliation> affiliations;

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

    /* JADX INFO: compiled from: GuestAffiliations.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000e\u000fB\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation;", "Ljava/io/Serializable;", "()V", "affiliationIds", "", "Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation$AffiliationID;", "pernr", "", "getPernr", "()Ljava/lang/String;", "status", "getStatus", "subType", "getSubType", "AffiliationID", "Companion", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nGuestAffiliations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n223#2,2:49\n*S KotlinDebug\n*F\n+ 1 GuestAffiliations.kt\ncom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation\n*L\n29#1:49,2\n*E\n"})
    public static final class GuestAffiliation implements Serializable {
        public static final String PERNR = "PERNR";
        private final List<AffiliationID> affiliationIds;
        private final String status;
        private final String subType;

        public final String getSubType() {
            return this.subType;
        }

        public final String getStatus() {
            return this.status;
        }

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

        /* JADX INFO: compiled from: GuestAffiliations.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/service/model/GuestAffiliations$GuestAffiliation$AffiliationID;", "Ljava/io/Serializable;", "()V", FeatureFlag.ID, "", "getId", "()Ljava/lang/String;", "type", "getType", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class AffiliationID implements Serializable {
            private final String id;
            private final String type;

            public final String getId() {
                return this.id;
            }

            public final String getType() {
                return this.type;
            }
        }
    }
}
