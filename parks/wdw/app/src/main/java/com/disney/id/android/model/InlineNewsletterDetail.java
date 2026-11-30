package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003JE\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/model/InlineNewsletterDetail;", C4Constants.LogDomain.DEFAULT, "campaignId", C4Constants.LogDomain.DEFAULT, SensitiveDataObfuscator.SharedKeys.EMAIL, "disclosures", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/model/Disclosure;", UXProxyConstants.InvisibleChallenge.DETAILS_KEY, "Lcom/disney/id/android/model/Detail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getCampaignId", "()Ljava/lang/String;", "getEmail", "getDisclosures", "()Ljava/util/List;", "getDetails", "component1", "component2", "component3", "component4", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class InlineNewsletterDetail {
    public static final int $stable = 8;

    @SerializedName("campaignId")
    @Nullable
    private final String campaignId;

    @SerializedName("marketing")
    @Nullable
    private final List<Detail> details;

    @SerializedName("legal")
    @Nullable
    private final List<Disclosure> disclosures;

    @SerializedName(SensitiveDataObfuscator.SharedKeys.EMAIL)
    @Nullable
    private final String email;

    public InlineNewsletterDetail(@Nullable String str, @Nullable String str2, @Nullable List<Disclosure> list, @Nullable List<Detail> list2) {
        this.campaignId = str;
        this.email = str2;
        this.disclosures = list;
        this.details = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InlineNewsletterDetail copy$default(InlineNewsletterDetail inlineNewsletterDetail, String str, String str2, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inlineNewsletterDetail.campaignId;
        }
        if ((i & 2) != 0) {
            str2 = inlineNewsletterDetail.email;
        }
        if ((i & 4) != 0) {
            list = inlineNewsletterDetail.disclosures;
        }
        if ((i & 8) != 0) {
            list2 = inlineNewsletterDetail.details;
        }
        return inlineNewsletterDetail.copy(str, str2, list, list2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final List<Disclosure> component3() {
        return this.disclosures;
    }

    @Nullable
    public final List<Detail> component4() {
        return this.details;
    }

    @NotNull
    public final InlineNewsletterDetail copy(@Nullable String campaignId, @Nullable String email, @Nullable List<Disclosure> disclosures, @Nullable List<Detail> details) {
        return new InlineNewsletterDetail(campaignId, email, disclosures, details);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InlineNewsletterDetail)) {
            return false;
        }
        InlineNewsletterDetail inlineNewsletterDetail = (InlineNewsletterDetail) other;
        return Intrinsics.areEqual(this.campaignId, inlineNewsletterDetail.campaignId) && Intrinsics.areEqual(this.email, inlineNewsletterDetail.email) && Intrinsics.areEqual(this.disclosures, inlineNewsletterDetail.disclosures) && Intrinsics.areEqual(this.details, inlineNewsletterDetail.details);
    }

    @Nullable
    public final String getCampaignId() {
        return this.campaignId;
    }

    @Nullable
    public final List<Detail> getDetails() {
        return this.details;
    }

    @Nullable
    public final List<Disclosure> getDisclosures() {
        return this.disclosures;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        String str = this.campaignId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.email;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Disclosure> list = this.disclosures;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Detail> list2 = this.details;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InlineNewsletterDetail(campaignId=" + this.campaignId + ", email=" + this.email + ", disclosures=" + this.disclosures + ", details=" + this.details + ")";
    }

    public /* synthetic */ InlineNewsletterDetail(String str, String str2, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2, list, list2);
    }
}
