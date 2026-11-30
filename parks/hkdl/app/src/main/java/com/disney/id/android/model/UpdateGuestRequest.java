package com.disney.id.android.model;

import com.disney.id.android.Guest;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0001HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\b\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/id/android/model/UpdateGuestRequest;", "", "marketing", "", "Lcom/disney/id/android/model/MarketingStatus;", Guest.ETAG, "", "marketingSource", "profile", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "getMarketing", "()Ljava/util/List;", "getEtag", "()Ljava/lang/String;", "getMarketingSource", "getProfile", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UpdateGuestRequest {
    public static final int $stable = 8;

    @SerializedName(Guest.ETAG)
    private final String etag;

    @SerializedName("marketing")
    private final List<MarketingStatus> marketing;

    @SerializedName("marketingSource")
    private final String marketingSource;

    @SerializedName("profile")
    private final Object profile;

    public UpdateGuestRequest(List<MarketingStatus> list, String str, String str2, Object obj) {
        Intrinsics.checkNotNullParameter(str, Guest.ETAG);
        Intrinsics.checkNotNullParameter(obj, "profile");
        this.marketing = list;
        this.etag = str;
        this.marketingSource = str2;
        this.profile = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateGuestRequest copy$default(UpdateGuestRequest updateGuestRequest, List list, String str, String str2, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            list = updateGuestRequest.marketing;
        }
        if ((i & 2) != 0) {
            str = updateGuestRequest.etag;
        }
        if ((i & 4) != 0) {
            str2 = updateGuestRequest.marketingSource;
        }
        if ((i & 8) != 0) {
            obj = updateGuestRequest.profile;
        }
        return updateGuestRequest.copy(list, str, str2, obj);
    }

    public final List<MarketingStatus> component1() {
        return this.marketing;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEtag() {
        return this.etag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMarketingSource() {
        return this.marketingSource;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getProfile() {
        return this.profile;
    }

    public final UpdateGuestRequest copy(List<MarketingStatus> marketing, String etag, String marketingSource, Object profile) {
        Intrinsics.checkNotNullParameter(etag, Guest.ETAG);
        Intrinsics.checkNotNullParameter(profile, "profile");
        return new UpdateGuestRequest(marketing, etag, marketingSource, profile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateGuestRequest)) {
            return false;
        }
        UpdateGuestRequest updateGuestRequest = (UpdateGuestRequest) other;
        return Intrinsics.areEqual(this.marketing, updateGuestRequest.marketing) && Intrinsics.areEqual(this.etag, updateGuestRequest.etag) && Intrinsics.areEqual(this.marketingSource, updateGuestRequest.marketingSource) && Intrinsics.areEqual(this.profile, updateGuestRequest.profile);
    }

    public final String getEtag() {
        return this.etag;
    }

    public final List<MarketingStatus> getMarketing() {
        return this.marketing;
    }

    public final String getMarketingSource() {
        return this.marketingSource;
    }

    public final Object getProfile() {
        return this.profile;
    }

    public int hashCode() {
        List<MarketingStatus> list = this.marketing;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.etag.hashCode()) * 31;
        String str = this.marketingSource;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.profile.hashCode();
    }

    public String toString() {
        return "UpdateGuestRequest(marketing=" + this.marketing + ", etag=" + this.etag + ", marketingSource=" + this.marketingSource + ", profile=" + this.profile + ")";
    }

    public /* synthetic */ UpdateGuestRequest(List list, String str, String str2, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, (i & 8) != 0 ? new Object() { // from class: com.disney.id.android.model.UpdateGuestRequest.1
        } : obj);
    }
}
