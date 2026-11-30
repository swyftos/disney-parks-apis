package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JY\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/id/android/model/UpdateMarketingInput;", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, C4Constants.LogDomain.DEFAULT, "countryCodeDetected", "marketingStatus", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/MarketingStatus;", "legalAssertions", "campaign", "marketingSource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getCountryCodeDetected", "getMarketingStatus", "()Ljava/util/List;", "getLegalAssertions", "getCampaign", "getMarketingSource", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UpdateMarketingInput {
    public static final int $stable = 8;

    @SerializedName("campaign")
    @Nullable
    private final String campaign;

    @SerializedName("countryCodeDetected")
    @NotNull
    private final String countryCodeDetected;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    @NotNull
    private final String email;

    @SerializedName("legalAssertions")
    @Nullable
    private final List<String> legalAssertions;

    @SerializedName("marketingSource")
    @Nullable
    private final String marketingSource;

    @SerializedName("marketingStatus")
    @Nullable
    private final List<MarketingStatus> marketingStatus;

    public UpdateMarketingInput(@NotNull String str, @NotNull String str2, @Nullable List<MarketingStatus> list, @Nullable List<String> list2, @Nullable String str3, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(str2, "countryCodeDetected");
        this.email = str;
        this.countryCodeDetected = str2;
        this.marketingStatus = list;
        this.legalAssertions = list2;
        this.campaign = str3;
        this.marketingSource = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateMarketingInput copy$default(UpdateMarketingInput updateMarketingInput, String str, String str2, List list, List list2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateMarketingInput.email;
        }
        if ((i & 2) != 0) {
            str2 = updateMarketingInput.countryCodeDetected;
        }
        if ((i & 4) != 0) {
            list = updateMarketingInput.marketingStatus;
        }
        if ((i & 8) != 0) {
            list2 = updateMarketingInput.legalAssertions;
        }
        if ((i & 16) != 0) {
            str3 = updateMarketingInput.campaign;
        }
        if ((i & 32) != 0) {
            str4 = updateMarketingInput.marketingSource;
        }
        String str5 = str3;
        String str6 = str4;
        return updateMarketingInput.copy(str, str2, list, list2, str5, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    @Nullable
    public final List<MarketingStatus> component3() {
        return this.marketingStatus;
    }

    @Nullable
    public final List<String> component4() {
        return this.legalAssertions;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCampaign() {
        return this.campaign;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMarketingSource() {
        return this.marketingSource;
    }

    @NotNull
    public final UpdateMarketingInput copy(@NotNull String email, @NotNull String countryCodeDetected, @Nullable List<MarketingStatus> marketingStatus, @Nullable List<String> legalAssertions, @Nullable String campaign, @Nullable String marketingSource) {
        Intrinsics.checkNotNullParameter(email, SensitiveDataObfuscator.SharedKeys.EMAIL);
        Intrinsics.checkNotNullParameter(countryCodeDetected, "countryCodeDetected");
        return new UpdateMarketingInput(email, countryCodeDetected, marketingStatus, legalAssertions, campaign, marketingSource);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateMarketingInput)) {
            return false;
        }
        UpdateMarketingInput updateMarketingInput = (UpdateMarketingInput) other;
        return Intrinsics.areEqual(this.email, updateMarketingInput.email) && Intrinsics.areEqual(this.countryCodeDetected, updateMarketingInput.countryCodeDetected) && Intrinsics.areEqual(this.marketingStatus, updateMarketingInput.marketingStatus) && Intrinsics.areEqual(this.legalAssertions, updateMarketingInput.legalAssertions) && Intrinsics.areEqual(this.campaign, updateMarketingInput.campaign) && Intrinsics.areEqual(this.marketingSource, updateMarketingInput.marketingSource);
    }

    @Nullable
    public final String getCampaign() {
        return this.campaign;
    }

    @NotNull
    public final String getCountryCodeDetected() {
        return this.countryCodeDetected;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final List<String> getLegalAssertions() {
        return this.legalAssertions;
    }

    @Nullable
    public final String getMarketingSource() {
        return this.marketingSource;
    }

    @Nullable
    public final List<MarketingStatus> getMarketingStatus() {
        return this.marketingStatus;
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

    @NotNull
    public String toString() {
        return "UpdateMarketingInput(email=" + this.email + ", countryCodeDetected=" + this.countryCodeDetected + ", marketingStatus=" + this.marketingStatus + ", legalAssertions=" + this.legalAssertions + ", campaign=" + this.campaign + ", marketingSource=" + this.marketingSource + ")";
    }
}
