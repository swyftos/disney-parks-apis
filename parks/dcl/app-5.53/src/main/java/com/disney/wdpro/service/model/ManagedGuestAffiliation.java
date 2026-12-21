package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: ManagedGuestAffiliation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\f\rB\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048F¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "", "()V", "affiliations", "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "getAffiliations", "()Ljava/util/List;", Guest.PROFILE, "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "getProfile", "()Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "ManagedGuestProfile", "ManagedGuestProfileName", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ManagedGuestAffiliation {
    private final List<Affiliations.Affiliation> affiliations;
    private final ManagedGuestProfile profile;

    public final ManagedGuestProfile getProfile() {
        return this.profile;
    }

    public final List<Affiliations.Affiliation> getAffiliations() {
        List<Affiliations.Affiliation> list = this.affiliations;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    /* JADX INFO: compiled from: ManagedGuestAffiliation.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "", "()V", "age", "", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "avatarId", "", "getAvatarId", "()Ljava/lang/String;", "fullName", "getFullName", "guid", "getGuid", "managedGuestProfileName", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "getManagedGuestProfileName", "()Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "status", "getStatus", "xid", "getXid", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ManagedGuestProfile {
        private final Integer age;
        private final String avatarId;
        private final String fullName;
        private final String guid;

        @SerializedName("name")
        private final ManagedGuestProfileName managedGuestProfileName;
        private final String status;
        private final String xid;

        public final String getXid() {
            return this.xid;
        }

        public final String getGuid() {
            return this.guid;
        }

        public final String getFullName() {
            return this.fullName;
        }

        public final Integer getAge() {
            return this.age;
        }

        public final String getStatus() {
            return this.status;
        }

        public final String getAvatarId() {
            return this.avatarId;
        }

        public final ManagedGuestProfileName getManagedGuestProfileName() {
            return this.managedGuestProfileName;
        }
    }

    /* JADX INFO: compiled from: ManagedGuestAffiliation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "", "()V", "firstName", "", "getFirstName", "()Ljava/lang/String;", "lastName", "getLastName", "middleName", "getMiddleName", "suffix", "getSuffix", "title", "getTitle", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ManagedGuestProfileName {
        private final String firstName;
        private final String lastName;
        private final String middleName;
        private final String suffix;
        private final String title;

        public final String getTitle() {
            return this.title;
        }

        public final String getFirstName() {
            return this.firstName;
        }

        public final String getMiddleName() {
            return this.middleName;
        }

        public final String getLastName() {
            return this.lastName;
        }

        public final String getSuffix() {
            return this.suffix;
        }
    }
}
