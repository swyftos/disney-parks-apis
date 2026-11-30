package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/model/RegisterMetadataInput;", C4Constants.LogDomain.DEFAULT, "isTest", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/Boolean;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "copy", "(Ljava/lang/Boolean;)Lcom/disney/id/android/model/RegisterMetadataInput;", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class RegisterMetadataInput {
    public static final int $stable = 0;

    @SerializedName("isTest")
    @Nullable
    private final Boolean isTest;

    public RegisterMetadataInput(@Nullable Boolean bool) {
        this.isTest = bool;
    }

    public static /* synthetic */ RegisterMetadataInput copy$default(RegisterMetadataInput registerMetadataInput, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = registerMetadataInput.isTest;
        }
        return registerMetadataInput.copy(bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsTest() {
        return this.isTest;
    }

    @NotNull
    public final RegisterMetadataInput copy(@Nullable Boolean isTest) {
        return new RegisterMetadataInput(isTest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RegisterMetadataInput) && Intrinsics.areEqual(this.isTest, ((RegisterMetadataInput) other).isTest);
    }

    public int hashCode() {
        Boolean bool = this.isTest;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Nullable
    public final Boolean isTest() {
        return this.isTest;
    }

    @NotNull
    public String toString() {
        return "RegisterMetadataInput(isTest=" + this.isTest + ")";
    }
}
