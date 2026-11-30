package com.disney.wdpro.mmdp.services.models.get_passes;

import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestInfo;", "", "firstName", "", "lastName", MmdpAnalyticsConstants.KEY_AFFILIATION, "", "accountType", "Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestAccountType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestAccountType;)V", "getFirstName", "()Ljava/lang/String;", "getLastName", "getAffiliations", "()Ljava/util/List;", "getAccountType", "()Lcom/disney/wdpro/mmdp/services/models/get_passes/GuestAccountType;", "component1", "component2", "component3", "component4", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-services_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestInfo {

    @Nullable
    private final GuestAccountType accountType;

    @Nullable
    private final List<String> affiliations;

    @Nullable
    private final String firstName;

    @Nullable
    private final String lastName;

    public GuestInfo(@Nullable String str, @Nullable String str2, @Nullable List<String> list, @Nullable GuestAccountType guestAccountType) {
        this.firstName = str;
        this.lastName = str2;
        this.affiliations = list;
        this.accountType = guestAccountType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestInfo copy$default(GuestInfo guestInfo, String str, String str2, List list, GuestAccountType guestAccountType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guestInfo.firstName;
        }
        if ((i & 2) != 0) {
            str2 = guestInfo.lastName;
        }
        if ((i & 4) != 0) {
            list = guestInfo.affiliations;
        }
        if ((i & 8) != 0) {
            guestAccountType = guestInfo.accountType;
        }
        return guestInfo.copy(str, str2, list, guestAccountType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @Nullable
    public final List<String> component3() {
        return this.affiliations;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GuestAccountType getAccountType() {
        return this.accountType;
    }

    @NotNull
    public final GuestInfo copy(@Nullable String firstName, @Nullable String lastName, @Nullable List<String> affiliations, @Nullable GuestAccountType accountType) {
        return new GuestInfo(firstName, lastName, affiliations, accountType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestInfo)) {
            return false;
        }
        GuestInfo guestInfo = (GuestInfo) other;
        return Intrinsics.areEqual(this.firstName, guestInfo.firstName) && Intrinsics.areEqual(this.lastName, guestInfo.lastName) && Intrinsics.areEqual(this.affiliations, guestInfo.affiliations) && this.accountType == guestInfo.accountType;
    }

    @Nullable
    public final GuestAccountType getAccountType() {
        return this.accountType;
    }

    @Nullable
    public final List<String> getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    public int hashCode() {
        String str = this.firstName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lastName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.affiliations;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        GuestAccountType guestAccountType = this.accountType;
        return iHashCode3 + (guestAccountType != null ? guestAccountType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestInfo(firstName=" + this.firstName + ", lastName=" + this.lastName + ", affiliations=" + this.affiliations + ", accountType=" + this.accountType + ")";
    }
}
