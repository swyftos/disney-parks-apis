package com.disney.id.android.core.consenttoken;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/consenttoken/ConsentToken;", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "idType", "oneTrustToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getIdType", "getOneTrustToken", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ConsentToken {
    public static final int $stable = 0;

    @SerializedName(MethodChannelParams.ID)
    @NotNull
    private final String id;

    @SerializedName("idType")
    @NotNull
    private final String idType;

    @SerializedName("oneTrustToken")
    @NotNull
    private final String oneTrustToken;

    public ConsentToken(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(str2, "idType");
        Intrinsics.checkNotNullParameter(str3, "oneTrustToken");
        this.id = str;
        this.idType = str2;
        this.oneTrustToken = str3;
    }

    public static /* synthetic */ ConsentToken copy$default(ConsentToken consentToken, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = consentToken.id;
        }
        if ((i & 2) != 0) {
            str2 = consentToken.idType;
        }
        if ((i & 4) != 0) {
            str3 = consentToken.oneTrustToken;
        }
        return consentToken.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdType() {
        return this.idType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }

    @NotNull
    public final ConsentToken copy(@NotNull String id, @NotNull String idType, @NotNull String oneTrustToken) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        Intrinsics.checkNotNullParameter(idType, "idType");
        Intrinsics.checkNotNullParameter(oneTrustToken, "oneTrustToken");
        return new ConsentToken(id, idType, oneTrustToken);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentToken)) {
            return false;
        }
        ConsentToken consentToken = (ConsentToken) other;
        return Intrinsics.areEqual(this.id, consentToken.id) && Intrinsics.areEqual(this.idType, consentToken.idType) && Intrinsics.areEqual(this.oneTrustToken, consentToken.oneTrustToken);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getIdType() {
        return this.idType;
    }

    @NotNull
    public final String getOneTrustToken() {
        return this.oneTrustToken;
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.idType.hashCode()) * 31) + this.oneTrustToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConsentToken(id=" + this.id + ", idType=" + this.idType + ", oneTrustToken=" + this.oneTrustToken + ")";
    }
}
