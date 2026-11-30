package com.disney.wdpro.opp.dine.mvvm.wasabi.data.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.util.OppSerializable;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/PickupTokenMaterialResponse;", "Lcom/disney/wdpro/opp/dine/data/services/util/OppSerializable;", "token", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "shortOrderId", "kid", "alg", "exp", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "nonce", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getShortOrderId", "getKid", "getAlg", "getExp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getNonce", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/wasabi/data/model/PickupTokenMaterialResponse;", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PickupTokenMaterialResponse implements OppSerializable {
    public static final int $stable = 0;

    @SerializedName("alg")
    @Nullable
    private final String alg;

    @SerializedName("exp")
    @Nullable
    private final Long exp;

    @SerializedName("kid")
    @Nullable
    private final String kid;

    @SerializedName("nonce")
    @Nullable
    private final String nonce;

    @SerializedName("shortOrderId")
    @Nullable
    private final String shortOrderId;

    @SerializedName("token")
    @Nullable
    private final String token;

    public PickupTokenMaterialResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ PickupTokenMaterialResponse copy$default(PickupTokenMaterialResponse pickupTokenMaterialResponse, String str, String str2, String str3, String str4, Long l, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pickupTokenMaterialResponse.token;
        }
        if ((i & 2) != 0) {
            str2 = pickupTokenMaterialResponse.shortOrderId;
        }
        if ((i & 4) != 0) {
            str3 = pickupTokenMaterialResponse.kid;
        }
        if ((i & 8) != 0) {
            str4 = pickupTokenMaterialResponse.alg;
        }
        if ((i & 16) != 0) {
            l = pickupTokenMaterialResponse.exp;
        }
        if ((i & 32) != 0) {
            str5 = pickupTokenMaterialResponse.nonce;
        }
        Long l2 = l;
        String str6 = str5;
        return pickupTokenMaterialResponse.copy(str, str2, str3, str4, l2, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShortOrderId() {
        return this.shortOrderId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKid() {
        return this.kid;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlg() {
        return this.alg;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getExp() {
        return this.exp;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final PickupTokenMaterialResponse copy(@Nullable String token, @Nullable String shortOrderId, @Nullable String kid, @Nullable String alg, @Nullable Long exp, @Nullable String nonce) {
        return new PickupTokenMaterialResponse(token, shortOrderId, kid, alg, exp, nonce);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupTokenMaterialResponse)) {
            return false;
        }
        PickupTokenMaterialResponse pickupTokenMaterialResponse = (PickupTokenMaterialResponse) other;
        return Intrinsics.areEqual(this.token, pickupTokenMaterialResponse.token) && Intrinsics.areEqual(this.shortOrderId, pickupTokenMaterialResponse.shortOrderId) && Intrinsics.areEqual(this.kid, pickupTokenMaterialResponse.kid) && Intrinsics.areEqual(this.alg, pickupTokenMaterialResponse.alg) && Intrinsics.areEqual(this.exp, pickupTokenMaterialResponse.exp) && Intrinsics.areEqual(this.nonce, pickupTokenMaterialResponse.nonce);
    }

    @Nullable
    public final String getAlg() {
        return this.alg;
    }

    @Nullable
    public final Long getExp() {
        return this.exp;
    }

    @Nullable
    public final String getKid() {
        return this.kid;
    }

    @Nullable
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    public final String getShortOrderId() {
        return this.shortOrderId;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shortOrderId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.kid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.alg;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.exp;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.nonce;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PickupTokenMaterialResponse(token=" + this.token + ", shortOrderId=" + this.shortOrderId + ", kid=" + this.kid + ", alg=" + this.alg + ", exp=" + this.exp + ", nonce=" + this.nonce + ")";
    }

    public PickupTokenMaterialResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Long l, @Nullable String str5) {
        this.token = str;
        this.shortOrderId = str2;
        this.kid = str3;
        this.alg = str4;
        this.exp = l;
        this.nonce = str5;
    }

    public /* synthetic */ PickupTokenMaterialResponse(String str, String str2, String str3, String str4, Long l, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : l, (i & 32) != 0 ? null : str5);
    }
}
