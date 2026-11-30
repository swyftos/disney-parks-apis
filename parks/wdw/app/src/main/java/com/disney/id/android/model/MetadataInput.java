package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/model/MetadataInput;", C4Constants.LogDomain.DEFAULT, "isTest", C4Constants.LogDomain.DEFAULT, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class MetadataInput {
    public static final int $stable = 0;

    @SerializedName("isTest")
    private final boolean isTest;

    public MetadataInput(boolean z) {
        this.isTest = z;
    }

    public static /* synthetic */ MetadataInput copy$default(MetadataInput metadataInput, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = metadataInput.isTest;
        }
        return metadataInput.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTest() {
        return this.isTest;
    }

    @NotNull
    public final MetadataInput copy(boolean isTest) {
        return new MetadataInput(isTest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MetadataInput) && this.isTest == ((MetadataInput) other).isTest;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isTest);
    }

    public final boolean isTest() {
        return this.isTest;
    }

    @NotNull
    public String toString() {
        return "MetadataInput(isTest=" + this.isTest + ")";
    }
}
