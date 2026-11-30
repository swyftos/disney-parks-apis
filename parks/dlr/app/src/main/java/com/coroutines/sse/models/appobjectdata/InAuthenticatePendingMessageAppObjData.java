package com.coroutines.sse.models.appobjectdata;

import com.coroutines.sse.models.IApplicationObject;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/InAuthenticatePendingMessageAppObjData;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", "data", "Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;", "(Ljava/lang/String;Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;)V", "getData", "()Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;", "setData", "(Lcom/inmobile/sse/models/appobjectdata/InAuthenticateUniqueID;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class InAuthenticatePendingMessageAppObjData implements IApplicationObject {

    /* JADX INFO: renamed from: Ѱ04700470Ѱ0470ѰѰ, reason: contains not printable characters */
    public static int f869047004700470 = 25;

    /* JADX INFO: renamed from: Ѱ0470Ѱ04700470ѰѰ, reason: contains not printable characters */
    public static int f870047004700470 = 2;

    /* JADX INFO: renamed from: ѰѰ0470ѰѰ0470Ѱ, reason: contains not printable characters */
    public static int f87104700470 = 0;

    /* JADX INFO: renamed from: ѰѰѰ04700470ѰѰ, reason: contains not printable characters */
    public static int f87204700470 = 1;

    @Nullable
    private InAuthenticateUniqueID data;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    @NotNull
    private String type;

    /* JADX WARN: Multi-variable type inference failed */
    public InAuthenticatePendingMessageAppObjData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ InAuthenticatePendingMessageAppObjData copy$default(InAuthenticatePendingMessageAppObjData inAuthenticatePendingMessageAppObjData, String str, InAuthenticateUniqueID inAuthenticateUniqueID, int i, Object obj) {
        if ((i & 1) != 0) {
            int i2 = f869047004700470;
            if ((i2 * (f87204700470 + i2)) % m12740470() != 0) {
                f869047004700470 = 48;
                int iM127204700470 = m127204700470();
                f87104700470 = iM127204700470;
                int i3 = f869047004700470;
                if (((f87204700470 + i3) * i3) % f870047004700470 != iM127204700470) {
                    f869047004700470 = 62;
                    f87104700470 = 65;
                }
            }
            str = inAuthenticatePendingMessageAppObjData.getType();
        }
        if ((i & 2) != 0) {
            inAuthenticateUniqueID = inAuthenticatePendingMessageAppObjData.data;
        }
        return inAuthenticatePendingMessageAppObjData.copy(str, inAuthenticateUniqueID);
    }

    /* JADX INFO: renamed from: Ѱ0470047004700470ѰѰ, reason: contains not printable characters */
    public static int m12710470047004700470() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѱ0470ѰѰѰ0470Ѱ, reason: contains not printable characters */
    public static int m127204700470() {
        return 24;
    }

    /* JADX INFO: renamed from: ѰѰ047004700470ѰѰ, reason: contains not printable characters */
    public static int m1273047004700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰѰѰѰ0470Ѱ, reason: contains not printable characters */
    public static int m12740470() {
        return 2;
    }

    @NotNull
    public final String component1() {
        int i = f869047004700470;
        if ((i * (f87204700470 + i)) % f870047004700470 != 0) {
            f869047004700470 = 68;
            int iM127204700470 = m127204700470();
            f87104700470 = iM127204700470;
            int i2 = f869047004700470;
            if (((f87204700470 + i2) * i2) % f870047004700470 != iM127204700470) {
                f869047004700470 = m127204700470();
                f87104700470 = m127204700470();
            }
        }
        return getType();
    }

    @Nullable
    public final InAuthenticateUniqueID component2() {
        int iM127204700470 = m127204700470();
        if ((iM127204700470 * (f87204700470 + iM127204700470)) % f870047004700470 != 0) {
            f869047004700470 = 78;
            f87104700470 = 80;
        }
        return this.data;
    }

    @NotNull
    public final InAuthenticatePendingMessageAppObjData copy(@NotNull String type, @Nullable InAuthenticateUniqueID data) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        InAuthenticatePendingMessageAppObjData inAuthenticatePendingMessageAppObjData = new InAuthenticatePendingMessageAppObjData(type, data);
        int i = f869047004700470;
        int i2 = f87204700470;
        if (((i + i2) * i) % f870047004700470 != f87104700470) {
            if ((i * (i2 + i)) % m12740470() != 0) {
                f869047004700470 = m127204700470();
                f87104700470 = 53;
            }
            f869047004700470 = 63;
            f87104700470 = 3;
        }
        return inAuthenticatePendingMessageAppObjData;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InAuthenticatePendingMessageAppObjData)) {
            return false;
        }
        InAuthenticatePendingMessageAppObjData inAuthenticatePendingMessageAppObjData = (InAuthenticatePendingMessageAppObjData) other;
        if (!Intrinsics.areEqual(getType(), inAuthenticatePendingMessageAppObjData.getType())) {
            return false;
        }
        if (Intrinsics.areEqual(this.data, inAuthenticatePendingMessageAppObjData.data)) {
            return true;
        }
        int i = f869047004700470;
        if (((f87204700470 + i) * i) % f870047004700470 != m1273047004700470()) {
            f869047004700470 = 32;
            f87104700470 = 84;
            if ((32 * (f87204700470 + 32)) % f870047004700470 != 0) {
                f869047004700470 = 7;
                f87104700470 = 86;
            }
        }
        return false;
    }

    @Nullable
    public final InAuthenticateUniqueID getData() {
        int iM127204700470 = m127204700470();
        if ((iM127204700470 * (f87204700470 + iM127204700470)) % m12740470() != 0) {
            f869047004700470 = m127204700470();
            f87204700470 = 63;
        }
        return this.data;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    @NotNull
    public String getType() {
        int i = f869047004700470;
        int i2 = i * (f87204700470 + i);
        int i3 = f870047004700470;
        if (i2 % i3 != 0) {
            f869047004700470 = 72;
            f87204700470 = 50;
        }
        int i4 = f869047004700470;
        if ((i4 * (f87204700470 + i4)) % i3 != 0) {
            f869047004700470 = 18;
            f87204700470 = 76;
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode = getType().hashCode() * 31;
        int i = f869047004700470;
        if (((f87204700470 + i) * i) % f870047004700470 != f87104700470) {
            f869047004700470 = m127204700470();
            f87104700470 = m127204700470();
        }
        InAuthenticateUniqueID inAuthenticateUniqueID = this.data;
        return iHashCode + (inAuthenticateUniqueID == null ? 0 : inAuthenticateUniqueID.hashCode());
    }

    public final void setData(@Nullable InAuthenticateUniqueID inAuthenticateUniqueID) {
        int i = f869047004700470;
        if (((f87204700470 + i) * i) % f870047004700470 != f87104700470) {
            f869047004700470 = 31;
            f87104700470 = 81;
        }
        this.data = inAuthenticateUniqueID;
    }

    @Override // com.coroutines.sse.models.IApplicationObject
    public void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    @NotNull
    public String toString() {
        if (((m127204700470() + f87204700470) * m127204700470()) % f870047004700470 != f87104700470) {
            f869047004700470 = m127204700470();
            f87104700470 = m127204700470();
        }
        return "InAuthenticatePendingMessageAppObjData(type=" + getType() + ", data=" + this.data + ")";
    }

    public InAuthenticatePendingMessageAppObjData(@NotNull String str, @Nullable InAuthenticateUniqueID inAuthenticateUniqueID) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
        this.data = inAuthenticateUniqueID;
    }

    public /* synthetic */ InAuthenticatePendingMessageAppObjData(String str, InAuthenticateUniqueID inAuthenticateUniqueID, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "customer_messages_get" : str, (i & 2) != 0 ? null : inAuthenticateUniqueID);
    }
}
