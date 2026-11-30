package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OrchestrationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/id/android/network/UpdateMarketingRequestBody;", "", "email", "", "countryCodeDetected", "marketingStatus", "", "Lcom/disney/id/android/network/MarketingStatus;", "legalAssertions", "campaign", "marketingSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getCountryCodeDetected", "getMarketingStatus", "()Ljava/util/List;", "getLegalAssertions", "getCampaign", "getMarketingSource", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class UpdateMarketingRequestBody {
    public static final int $stable = 8;
    private final String campaign;
    private final String countryCodeDetected;
    private final String email;
    private final List<String> legalAssertions;
    private final String marketingSource;
    private final List<MarketingStatus> marketingStatus;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateMarketingRequestBody copy$default(UpdateMarketingRequestBody updateMarketingRequestBody, String str, String str2, List list, List list2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateMarketingRequestBody.email;
        }
        if ((i & 2) != 0) {
            str2 = updateMarketingRequestBody.countryCodeDetected;
        }
        if ((i & 4) != 0) {
            list = updateMarketingRequestBody.marketingStatus;
        }
        if ((i & 8) != 0) {
            list2 = updateMarketingRequestBody.legalAssertions;
        }
        if ((i & 16) != 0) {
            str3 = updateMarketingRequestBody.campaign;
        }
        if ((i & 32) != 0) {
            str4 = updateMarketingRequestBody.marketingSource;
        }
        String str5 = str3;
        String str6 = str4;
        return updateMarketingRequestBody.copy(str, str2, list, list2, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    public final List<MarketingStatus> component3() {
        return this.marketingStatus;
    }

    public final List<String> component4() {
        return this.legalAssertions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampaign() {
        return this.campaign;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMarketingSource() {
        return this.marketingSource;
    }

    public final UpdateMarketingRequestBody copy(String email, String countryCodeDetected, List<MarketingStatus> marketingStatus, List<String> legalAssertions, String campaign, String marketingSource) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(countryCodeDetected, "countryCodeDetected");
        return new UpdateMarketingRequestBody(email, countryCodeDetected, marketingStatus, legalAssertions, campaign, marketingSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateMarketingRequestBody)) {
            return false;
        }
        UpdateMarketingRequestBody updateMarketingRequestBody = (UpdateMarketingRequestBody) other;
        return Intrinsics.areEqual(this.email, updateMarketingRequestBody.email) && Intrinsics.areEqual(this.countryCodeDetected, updateMarketingRequestBody.countryCodeDetected) && Intrinsics.areEqual(this.marketingStatus, updateMarketingRequestBody.marketingStatus) && Intrinsics.areEqual(this.legalAssertions, updateMarketingRequestBody.legalAssertions) && Intrinsics.areEqual(this.campaign, updateMarketingRequestBody.campaign) && Intrinsics.areEqual(this.marketingSource, updateMarketingRequestBody.marketingSource);
    }

    public int hashCode() {
        int iHashCode = ((this.email.hashCode() * 31) + this.countryCodeDetected.hashCode()) * 31;
        List<MarketingStatus> list = this.marketingStatus;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.legalAssertions;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.campaign;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.marketingSource;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UpdateMarketingRequestBody(email=" + this.email + ", countryCodeDetected=" + this.countryCodeDetected + ", marketingStatus=" + this.marketingStatus + ", legalAssertions=" + this.legalAssertions + ", campaign=" + this.campaign + ", marketingSource=" + this.marketingSource + ")";
    }

    public UpdateMarketingRequestBody(String str, String str2, List<MarketingStatus> list, List<String> list2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "countryCodeDetected");
        this.email = str;
        this.countryCodeDetected = str2;
        this.marketingStatus = list;
        this.legalAssertions = list2;
        this.campaign = str3;
        this.marketingSource = str4;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    public final List<MarketingStatus> getMarketingStatus() {
        return this.marketingStatus;
    }

    public final List<String> getLegalAssertions() {
        return this.legalAssertions;
    }

    public final String getCampaign() {
        return this.campaign;
    }

    public final String getMarketingSource() {
        return this.marketingSource;
    }
}
