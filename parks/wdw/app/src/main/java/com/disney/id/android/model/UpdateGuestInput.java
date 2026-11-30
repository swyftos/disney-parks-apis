package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/model/UpdateGuestInput;", C4Constants.LogDomain.DEFAULT, "swid", C4Constants.LogDomain.DEFAULT, "oneIDGuest", "Lcom/disney/id/android/model/UpdateGuestRequest;", "<init>", "(Ljava/lang/String;Lcom/disney/id/android/model/UpdateGuestRequest;)V", "getSwid", "()Ljava/lang/String;", "getOneIDGuest", "()Lcom/disney/id/android/model/UpdateGuestRequest;", "component1", "component2", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class UpdateGuestInput {
    public static final int $stable = 8;

    @SerializedName("oneIDGuest")
    @NotNull
    private final UpdateGuestRequest oneIDGuest;

    @SerializedName("swid")
    @NotNull
    private final String swid;

    public UpdateGuestInput(@NotNull String str, @NotNull UpdateGuestRequest updateGuestRequest) {
        Intrinsics.checkNotNullParameter(str, "swid");
        Intrinsics.checkNotNullParameter(updateGuestRequest, "oneIDGuest");
        this.swid = str;
        this.oneIDGuest = updateGuestRequest;
    }

    public static /* synthetic */ UpdateGuestInput copy$default(UpdateGuestInput updateGuestInput, String str, UpdateGuestRequest updateGuestRequest, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateGuestInput.swid;
        }
        if ((i & 2) != 0) {
            updateGuestRequest = updateGuestInput.oneIDGuest;
        }
        return updateGuestInput.copy(str, updateGuestRequest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UpdateGuestRequest getOneIDGuest() {
        return this.oneIDGuest;
    }

    @NotNull
    public final UpdateGuestInput copy(@NotNull String swid, @NotNull UpdateGuestRequest oneIDGuest) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(oneIDGuest, "oneIDGuest");
        return new UpdateGuestInput(swid, oneIDGuest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateGuestInput)) {
            return false;
        }
        UpdateGuestInput updateGuestInput = (UpdateGuestInput) other;
        return Intrinsics.areEqual(this.swid, updateGuestInput.swid) && Intrinsics.areEqual(this.oneIDGuest, updateGuestInput.oneIDGuest);
    }

    @NotNull
    public final UpdateGuestRequest getOneIDGuest() {
        return this.oneIDGuest;
    }

    @NotNull
    public final String getSwid() {
        return this.swid;
    }

    public int hashCode() {
        return (this.swid.hashCode() * 31) + this.oneIDGuest.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdateGuestInput(swid=" + this.swid + ", oneIDGuest=" + this.oneIDGuest + ")";
    }
}
