package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/Metadata;", C4Constants.LogDomain.DEFAULT, "isTest", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class Metadata {
    public static final int $stable = 0;

    @SerializedName("isTest")
    private final boolean isTest;

    public Metadata() {
        this(false, 1, null);
    }

    public static /* synthetic */ Metadata copy$default(Metadata metadata, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = metadata.isTest;
        }
        return metadata.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTest() {
        return this.isTest;
    }

    @NotNull
    public final Metadata copy(boolean isTest) {
        return new Metadata(isTest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Metadata) && this.isTest == ((Metadata) other).isTest;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isTest);
    }

    public final boolean isTest() {
        return this.isTest;
    }

    @NotNull
    public String toString() {
        return "Metadata(isTest=" + this.isTest + ")";
    }

    public Metadata(boolean z) {
        this.isTest = z;
    }

    public /* synthetic */ Metadata(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
