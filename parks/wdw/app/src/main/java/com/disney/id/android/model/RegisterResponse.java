package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/RegisterResponse;", C4Constants.LogDomain.DEFAULT, "register", "Lcom/disney/id/android/model/RegisterResult;", "<init>", "(Lcom/disney/id/android/model/RegisterResult;)V", "getRegister", "()Lcom/disney/id/android/model/RegisterResult;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterResponse {
    public static final int $stable = 8;

    @SerializedName("register")
    @NotNull
    private final RegisterResult register;

    public RegisterResponse(@NotNull RegisterResult registerResult) {
        Intrinsics.checkNotNullParameter(registerResult, "register");
        this.register = registerResult;
    }

    public static /* synthetic */ RegisterResponse copy$default(RegisterResponse registerResponse, RegisterResult registerResult, int i, Object obj) {
        if ((i & 1) != 0) {
            registerResult = registerResponse.register;
        }
        return registerResponse.copy(registerResult);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RegisterResult getRegister() {
        return this.register;
    }

    @NotNull
    public final RegisterResponse copy(@NotNull RegisterResult register) {
        Intrinsics.checkNotNullParameter(register, "register");
        return new RegisterResponse(register);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegisterResponse) && Intrinsics.areEqual(this.register, ((RegisterResponse) other).register);
    }

    @NotNull
    public final RegisterResult getRegister() {
        return this.register;
    }

    public int hashCode() {
        return this.register.hashCode();
    }

    @NotNull
    public String toString() {
        return "RegisterResponse(register=" + this.register + ")";
    }
}
