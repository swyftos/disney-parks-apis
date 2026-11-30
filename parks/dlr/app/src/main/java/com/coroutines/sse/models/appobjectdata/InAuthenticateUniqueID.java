package com.coroutines.sse.models.appobjectdata;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;", "", "uniqueID", "", "(Ljava/lang/String;)V", "getUniqueID", "()Ljava/lang/String;", "setUniqueID", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class InAuthenticateUniqueID {

    /* JADX INFO: renamed from: Ѱ04700470ѰѰ0470Ѱ, reason: contains not printable characters */
    public static int f873047004700470 = 40;

    /* JADX INFO: renamed from: ѰѰ04700470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int f874047004700470 = 2;

    /* JADX INFO: renamed from: ѰѰѰ0470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int f87504700470 = 0;

    /* JADX INFO: renamed from: ѰѰѰѰ04700470Ѱ, reason: contains not printable characters */
    public static int f87604700470 = 1;

    @SerializedName("unique_id")
    @NotNull
    private String uniqueID;

    public InAuthenticateUniqueID(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "uniqueID");
        this.uniqueID = str;
    }

    public static /* synthetic */ InAuthenticateUniqueID copy$default(InAuthenticateUniqueID inAuthenticateUniqueID, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inAuthenticateUniqueID.uniqueID;
        }
        int i2 = f873047004700470;
        int i3 = f87604700470;
        int i4 = i2 * (i2 + i3);
        int i5 = f874047004700470;
        if (i4 % i5 != 0) {
            f873047004700470 = 25;
            f87504700470 = 68;
            if (((i3 + 25) * 25) % i5 != 68) {
                f873047004700470 = m12750470047004700470();
                f87504700470 = 51;
            }
        }
        return inAuthenticateUniqueID.copy(str);
    }

    /* JADX INFO: renamed from: Ѱ047004700470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int m12750470047004700470() {
        return 31;
    }

    /* JADX INFO: renamed from: Ѱ0470Ѱ0470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int m1276047004700470() {
        return 1;
    }

    @NotNull
    public final String component1() {
        String str = this.uniqueID;
        int i = f873047004700470;
        if ((i * (f87604700470 + i)) % f874047004700470 != 0) {
            f873047004700470 = m12750470047004700470();
            f87504700470 = m12750470047004700470();
            int i2 = f873047004700470;
            if ((i2 * (f87604700470 + i2)) % f874047004700470 != 0) {
                f873047004700470 = 57;
                f87504700470 = m12750470047004700470();
            }
        }
        return str;
    }

    @NotNull
    public final InAuthenticateUniqueID copy(@NotNull String uniqueID) {
        int iM12750470047004700470 = m12750470047004700470();
        if ((iM12750470047004700470 * (f87604700470 + iM12750470047004700470)) % f874047004700470 != 0) {
            f873047004700470 = m12750470047004700470();
            f87504700470 = m12750470047004700470();
        }
        Intrinsics.checkNotNullParameter(uniqueID, "uniqueID");
        if (((m12750470047004700470() + m1276047004700470()) * m12750470047004700470()) % f874047004700470 != f87504700470) {
            f873047004700470 = m12750470047004700470();
            f87504700470 = m12750470047004700470();
        }
        return new InAuthenticateUniqueID(uniqueID);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof InAuthenticateUniqueID) && Intrinsics.areEqual(this.uniqueID, ((InAuthenticateUniqueID) other).uniqueID);
        }
        int i = f873047004700470;
        if (((f87604700470 + i) * i) % f874047004700470 != f87504700470) {
            f873047004700470 = 51;
            f87504700470 = 31;
            int iM12750470047004700470 = m12750470047004700470();
            if ((iM12750470047004700470 * (f87604700470 + iM12750470047004700470)) % f874047004700470 != 0) {
                f873047004700470 = m12750470047004700470();
                f87504700470 = m12750470047004700470();
            }
        }
        return true;
    }

    @NotNull
    public final String getUniqueID() {
        String str = this.uniqueID;
        if (((f873047004700470 + m1276047004700470()) * f873047004700470) % f874047004700470 != f87504700470) {
            f873047004700470 = m12750470047004700470();
            f87504700470 = 93;
        }
        return str;
    }

    public int hashCode() {
        int i = f873047004700470;
        if (((f87604700470 + i) * i) % f874047004700470 != f87504700470) {
            if (((m12750470047004700470() + f87604700470) * m12750470047004700470()) % f874047004700470 != f87504700470) {
                f873047004700470 = 67;
                f87504700470 = m12750470047004700470();
            }
            f873047004700470 = 84;
            f87504700470 = 99;
        }
        return this.uniqueID.hashCode();
    }

    public final void setUniqueID(@NotNull String str) {
        int i = f873047004700470;
        int i2 = f87604700470;
        int i3 = i + i2;
        if ((i * (i2 + i)) % f874047004700470 != 0) {
            f873047004700470 = 10;
            f87504700470 = m12750470047004700470();
        }
        if ((i3 * f873047004700470) % f874047004700470 != f87504700470) {
            f873047004700470 = 13;
            f87504700470 = 95;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueID = str;
    }

    @NotNull
    public String toString() {
        int i = f873047004700470;
        if (((f87604700470 + i) * i) % f874047004700470 != f87504700470) {
            f873047004700470 = m12750470047004700470();
            f87504700470 = 1;
        }
        int i2 = f873047004700470;
        if (((f87604700470 + i2) * i2) % f874047004700470 != f87504700470) {
            f873047004700470 = 77;
            f87504700470 = 83;
        }
        return "InAuthenticateUniqueID(uniqueID=" + this.uniqueID + ")";
    }
}
