package com.disney.wdpro.ma.orion.domain.repositories.payment;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionPaymentsSession;", "Landroid/os/Parcelable;", "clientID", "", "sessionToken", "hmacToken", "hmacVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientID", "()Ljava/lang/String;", "getSessionToken", "getHmacToken", "getHmacVersion", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPaymentsSession implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionPaymentsSession> CREATOR = new Creator();

    @NotNull
    private final String clientID;

    @NotNull
    private final String hmacToken;

    @NotNull
    private final String hmacVersion;

    @NotNull
    private final String sessionToken;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionPaymentsSession> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPaymentsSession createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionPaymentsSession(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionPaymentsSession[] newArray(int i) {
            return new OrionPaymentsSession[i];
        }
    }

    public OrionPaymentsSession(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "clientID");
        Intrinsics.checkNotNullParameter(str2, "sessionToken");
        Intrinsics.checkNotNullParameter(str3, "hmacToken");
        Intrinsics.checkNotNullParameter(str4, "hmacVersion");
        this.clientID = str;
        this.sessionToken = str2;
        this.hmacToken = str3;
        this.hmacVersion = str4;
    }

    public static /* synthetic */ OrionPaymentsSession copy$default(OrionPaymentsSession orionPaymentsSession, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionPaymentsSession.clientID;
        }
        if ((i & 2) != 0) {
            str2 = orionPaymentsSession.sessionToken;
        }
        if ((i & 4) != 0) {
            str3 = orionPaymentsSession.hmacToken;
        }
        if ((i & 8) != 0) {
            str4 = orionPaymentsSession.hmacVersion;
        }
        return orionPaymentsSession.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientID() {
        return this.clientID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHmacToken() {
        return this.hmacToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    public final OrionPaymentsSession copy(@NotNull String clientID, @NotNull String sessionToken, @NotNull String hmacToken, @NotNull String hmacVersion) {
        Intrinsics.checkNotNullParameter(clientID, "clientID");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(hmacToken, "hmacToken");
        Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
        return new OrionPaymentsSession(clientID, sessionToken, hmacToken, hmacVersion);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPaymentsSession)) {
            return false;
        }
        OrionPaymentsSession orionPaymentsSession = (OrionPaymentsSession) other;
        return Intrinsics.areEqual(this.clientID, orionPaymentsSession.clientID) && Intrinsics.areEqual(this.sessionToken, orionPaymentsSession.sessionToken) && Intrinsics.areEqual(this.hmacToken, orionPaymentsSession.hmacToken) && Intrinsics.areEqual(this.hmacVersion, orionPaymentsSession.hmacVersion);
    }

    @NotNull
    public final String getClientID() {
        return this.clientID;
    }

    @NotNull
    public final String getHmacToken() {
        return this.hmacToken;
    }

    @NotNull
    public final String getHmacVersion() {
        return this.hmacVersion;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (((((this.clientID.hashCode() * 31) + this.sessionToken.hashCode()) * 31) + this.hmacToken.hashCode()) * 31) + this.hmacVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPaymentsSession(clientID=" + this.clientID + ", sessionToken=" + this.sessionToken + ", hmacToken=" + this.hmacToken + ", hmacVersion=" + this.hmacVersion + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.clientID);
        dest.writeString(this.sessionToken);
        dest.writeString(this.hmacToken);
        dest.writeString(this.hmacVersion);
    }
}
