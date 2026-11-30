package com.disney.wdpro.service.model;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.utils.Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8F¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation;", "", "<init>", "()V", "profile", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "getProfile", "()Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "affiliations", "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "getAffiliations", "()Ljava/util/List;", "ManagedGuestProfile", "ManagedGuestProfileName", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ManagedGuestAffiliation {

    @Nullable
    private final List<Affiliations.Affiliation> affiliations;

    @Nullable
    private final ManagedGuestProfile profile;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfile;", "", "<init>", "()V", "xid", "", "getXid", "()Ljava/lang/String;", Constants.GUID, "getGuid", "fullName", "getFullName", Constants.AGE, "", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "status", "getStatus", APIConstants.JsonKeys.AVATAR_ID, "getAvatarId", "managedGuestProfileName", "Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "getManagedGuestProfileName", "()Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManagedGuestProfile {

        @Nullable
        private final Integer age;

        @Nullable
        private final String avatarId;

        @Nullable
        private final String fullName;

        @Nullable
        private final String guid;

        @SerializedName(APIConstants.JsonKeys.NAME)
        @Nullable
        private final ManagedGuestProfileName managedGuestProfileName;

        @Nullable
        private final String status;

        @Nullable
        private final String xid;

        @Nullable
        public final Integer getAge() {
            return this.age;
        }

        @Nullable
        public final String getAvatarId() {
            return this.avatarId;
        }

        @Nullable
        public final String getFullName() {
            return this.fullName;
        }

        @Nullable
        public final String getGuid() {
            return this.guid;
        }

        @Nullable
        public final ManagedGuestProfileName getManagedGuestProfileName() {
            return this.managedGuestProfileName;
        }

        @Nullable
        public final String getStatus() {
            return this.status;
        }

        @Nullable
        public final String getXid() {
            return this.xid;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/service/model/ManagedGuestAffiliation$ManagedGuestProfileName;", "", "<init>", "()V", CBSpecialEventsConstants.TITLE, "", "getTitle", "()Ljava/lang/String;", Constants.FIRST_NAME, "getFirstName", "middleName", "getMiddleName", Constants.LAST_NAME, "getLastName", "suffix", "getSuffix", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ManagedGuestProfileName {

        @Nullable
        private final String firstName;

        @Nullable
        private final String lastName;

        @Nullable
        private final String middleName;

        @Nullable
        private final String suffix;

        @Nullable
        private final String title;

        @Nullable
        public final String getFirstName() {
            return this.firstName;
        }

        @Nullable
        public final String getLastName() {
            return this.lastName;
        }

        @Nullable
        public final String getMiddleName() {
            return this.middleName;
        }

        @Nullable
        public final String getSuffix() {
            return this.suffix;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Nullable
    public final List<Affiliations.Affiliation> getAffiliations() {
        List<Affiliations.Affiliation> list = this.affiliations;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final ManagedGuestProfile getProfile() {
        return this.profile;
    }
}
