package com.coroutines.sse.models.appobjectdata;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;", MMEConstants.EMPTY, "uniqueID", MMEConstants.EMPTY, "(Ljava/lang/String;)V", "getUniqueID", "()Ljava/lang/String;", "setUniqueID", "component1", "copy", "equals", MMEConstants.EMPTY, "other", "hashCode", MMEConstants.EMPTY, "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final /* data */ class InAuthenticateUniqueID {

    /* JADX INFO: renamed from: Ѱ04700470ѰѰ0470Ѱ, reason: contains not printable characters */
    public static int f863047004700470 = 40;

    /* JADX INFO: renamed from: ѰѰ04700470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int f864047004700470 = 2;

    /* JADX INFO: renamed from: ѰѰѰ0470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int f86504700470 = 0;

    /* JADX INFO: renamed from: ѰѰѰѰ04700470Ѱ, reason: contains not printable characters */
    public static int f86604700470 = 1;

    @SerializedName("unique_id")
    private String uniqueID;

    public InAuthenticateUniqueID(String str) {
        Intrinsics.checkNotNullParameter(str, "uniqueID");
        this.uniqueID = str;
    }

    public static /* synthetic */ InAuthenticateUniqueID copy$default(InAuthenticateUniqueID inAuthenticateUniqueID, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inAuthenticateUniqueID.uniqueID;
        }
        int i2 = f863047004700470;
        int i3 = f86604700470;
        int i4 = i2 * (i2 + i3);
        int i5 = f864047004700470;
        if (i4 % i5 != 0) {
            f863047004700470 = 25;
            f86504700470 = 68;
            if (((i3 + 25) * 25) % i5 != 68) {
                f863047004700470 = m9390470047004700470();
                f86504700470 = 51;
            }
        }
        return inAuthenticateUniqueID.copy(str);
    }

    /* JADX INFO: renamed from: Ѱ047004700470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int m9390470047004700470() {
        return 31;
    }

    /* JADX INFO: renamed from: Ѱ0470Ѱ0470Ѱ0470Ѱ, reason: contains not printable characters */
    public static int m940047004700470() {
        return 1;
    }

    public final String component1() {
        String str = this.uniqueID;
        int i = f863047004700470;
        if ((i * (f86604700470 + i)) % f864047004700470 != 0) {
            f863047004700470 = m9390470047004700470();
            f86504700470 = m9390470047004700470();
            int i2 = f863047004700470;
            if ((i2 * (f86604700470 + i2)) % f864047004700470 != 0) {
                f863047004700470 = 57;
                f86504700470 = m9390470047004700470();
            }
        }
        return str;
    }

    public final InAuthenticateUniqueID copy(String uniqueID) {
        int iM9390470047004700470 = m9390470047004700470();
        if ((iM9390470047004700470 * (f86604700470 + iM9390470047004700470)) % f864047004700470 != 0) {
            f863047004700470 = m9390470047004700470();
            f86504700470 = m9390470047004700470();
        }
        Intrinsics.checkNotNullParameter(uniqueID, "uniqueID");
        if (((m9390470047004700470() + m940047004700470()) * m9390470047004700470()) % f864047004700470 != f86504700470) {
            f863047004700470 = m9390470047004700470();
            f86504700470 = m9390470047004700470();
        }
        return new InAuthenticateUniqueID(uniqueID);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof InAuthenticateUniqueID) && Intrinsics.areEqual(this.uniqueID, ((InAuthenticateUniqueID) other).uniqueID);
        }
        int i = f863047004700470;
        if (((f86604700470 + i) * i) % f864047004700470 != f86504700470) {
            f863047004700470 = 51;
            f86504700470 = 31;
            int iM9390470047004700470 = m9390470047004700470();
            if ((iM9390470047004700470 * (f86604700470 + iM9390470047004700470)) % f864047004700470 != 0) {
                f863047004700470 = m9390470047004700470();
                f86504700470 = m9390470047004700470();
            }
        }
        return true;
    }

    public final String getUniqueID() {
        String str = this.uniqueID;
        if (((f863047004700470 + m940047004700470()) * f863047004700470) % f864047004700470 != f86504700470) {
            f863047004700470 = m9390470047004700470();
            f86504700470 = 93;
        }
        return str;
    }

    public int hashCode() {
        int i = f863047004700470;
        if (((f86604700470 + i) * i) % f864047004700470 != f86504700470) {
            if (((m9390470047004700470() + f86604700470) * m9390470047004700470()) % f864047004700470 != f86504700470) {
                f863047004700470 = 67;
                f86504700470 = m9390470047004700470();
            }
            f863047004700470 = 84;
            f86504700470 = 99;
        }
        return this.uniqueID.hashCode();
    }

    public final void setUniqueID(String str) {
        int i = f863047004700470;
        int i2 = f86604700470;
        int i3 = i + i2;
        if ((i * (i2 + i)) % f864047004700470 != 0) {
            f863047004700470 = 10;
            f86504700470 = m9390470047004700470();
        }
        if ((i3 * f863047004700470) % f864047004700470 != f86504700470) {
            f863047004700470 = 13;
            f86504700470 = 95;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueID = str;
    }

    public String toString() {
        int i = f863047004700470;
        if (((f86604700470 + i) * i) % f864047004700470 != f86504700470) {
            f863047004700470 = m9390470047004700470();
            f86504700470 = 1;
        }
        int i2 = f863047004700470;
        if (((f86604700470 + i2) * i2) % f864047004700470 != f86504700470) {
            f863047004700470 = 77;
            f86504700470 = 83;
        }
        return "InAuthenticateUniqueID(uniqueID=" + this.uniqueID + ")";
    }
}
