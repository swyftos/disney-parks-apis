package com.coroutines.sse.models.appobjectdata;

import com.coroutines.sse.models.IAppObjectData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/inmobile/sse/models/appobjectdata/SigFileAppObjData;", "Lcom/inmobile/sse/models/IAppObjectData;", "type", "", "version", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVersion", "setVersion", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class SigFileAppObjData implements IAppObjectData {

    /* JADX INFO: renamed from: Ѱ047004700470ѰѰ0470, reason: contains not printable characters */
    public static int f9120470047004700470 = 0;

    /* JADX INFO: renamed from: Ѱ04700470ѰѰѰ0470, reason: contains not printable characters */
    public static int f913047004700470 = 2;

    /* JADX INFO: renamed from: Ѱ0470ѰѰѰѰ0470, reason: contains not printable characters */
    public static int f91404700470 = 15;

    /* JADX INFO: renamed from: ѰѰ0470ѰѰѰ0470, reason: contains not printable characters */
    public static int f91504700470 = 1;

    @Nullable
    private String type;

    @Nullable
    private String version;

    public SigFileAppObjData(@Nullable String str, @Nullable String str2) {
        this.type = str;
        this.version = str2;
    }

    public static /* synthetic */ SigFileAppObjData copy$default(SigFileAppObjData sigFileAppObjData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sigFileAppObjData.getType();
        }
        if ((i & 2) != 0) {
            str2 = sigFileAppObjData.version;
        }
        int i2 = f91404700470;
        if (((f91504700470 + i2) * i2) % f913047004700470 != f9120470047004700470) {
            f91404700470 = m138504700470();
            f9120470047004700470 = m138504700470();
        }
        return sigFileAppObjData.copy(str, str2);
    }

    /* JADX INFO: renamed from: Ѱ0470Ѱ0470ѰѰ0470, reason: contains not printable characters */
    public static int m1383047004700470() {
        return 0;
    }

    /* JADX INFO: renamed from: ѰѰ04700470ѰѰ0470, reason: contains not printable characters */
    public static int m1384047004700470() {
        return 2;
    }

    /* JADX INFO: renamed from: ѰѰѰ0470ѰѰ0470, reason: contains not printable characters */
    public static int m138504700470() {
        return 80;
    }

    /* JADX INFO: renamed from: ѰѰѰѰ0470Ѱ0470, reason: contains not printable characters */
    public static int m138604700470() {
        return 1;
    }

    @Nullable
    public final String component1() {
        return getType();
    }

    @Nullable
    public final String component2() {
        String str = this.version;
        int iM138604700470 = f91404700470 + m138604700470();
        int i = f91404700470;
        int i2 = f913047004700470;
        if ((iM138604700470 * i) % i2 != f9120470047004700470) {
            if ((i * (f91504700470 + i)) % i2 != 0) {
                f91404700470 = 63;
                f9120470047004700470 = 10;
            }
            f91404700470 = m138504700470();
            f9120470047004700470 = 99;
        }
        return str;
    }

    @NotNull
    public final SigFileAppObjData copy(@Nullable String type, @Nullable String version) {
        int i = f91404700470;
        if (((f91504700470 + i) * i) % f913047004700470 != f9120470047004700470) {
            f91404700470 = m138504700470();
            f9120470047004700470 = m138504700470();
        }
        return new SigFileAppObjData(type, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SigFileAppObjData)) {
            return false;
        }
        SigFileAppObjData sigFileAppObjData = (SigFileAppObjData) other;
        int i = f91404700470;
        if (((f91504700470 + i) * i) % f913047004700470 != f9120470047004700470) {
            f91404700470 = 20;
            f9120470047004700470 = 93;
        }
        if (!Intrinsics.areEqual(getType(), sigFileAppObjData.getType())) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.version, sigFileAppObjData.version);
        int i2 = f91404700470;
        if (((f91504700470 + i2) * i2) % f913047004700470 != m1383047004700470()) {
            f91404700470 = m138504700470();
            f9120470047004700470 = 28;
        }
        return zAreEqual;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    @Nullable
    public String getType() {
        int i = f91404700470;
        int i2 = f91504700470;
        int i3 = f913047004700470;
        if (((i + i2) * i) % i3 != 0) {
            if ((i * (i2 + i)) % i3 != 0) {
                f91404700470 = m138504700470();
                f91504700470 = 61;
            }
            f91404700470 = m138504700470();
            f91504700470 = 67;
        }
        return this.type;
    }

    @Nullable
    public final String getVersion() {
        int i = f91404700470;
        int i2 = f91504700470;
        int i3 = f913047004700470;
        if (((i + i2) * i) % i3 != f9120470047004700470) {
            if ((i * (i2 + i)) % i3 != 0) {
                f91404700470 = 95;
                f9120470047004700470 = m138504700470();
            }
            f91404700470 = m138504700470();
            f9120470047004700470 = 0;
        }
        return this.version;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = 0;
        if (getType() == null) {
            iHashCode = 0;
        } else {
            String type = getType();
            int i = f91404700470;
            if (((f91504700470 + i) * i) % f913047004700470 != f9120470047004700470) {
                f91404700470 = 74;
                f9120470047004700470 = m138504700470();
            }
            iHashCode = type.hashCode();
        }
        int i2 = iHashCode * 31;
        String str = this.version;
        if (str == null) {
            int i3 = f91404700470;
            if (((f91504700470 + i3) * i3) % f913047004700470 != f9120470047004700470) {
                f91404700470 = m138504700470();
                f9120470047004700470 = 44;
            }
        } else {
            iHashCode2 = str.hashCode();
        }
        return i2 + iHashCode2;
    }

    @Override // com.coroutines.sse.models.IAppObjectData
    public void setType(@Nullable String str) {
        int i = f91404700470;
        if (((f91504700470 + i) * i) % m1384047004700470() != m1383047004700470()) {
            if (((m138504700470() + f91504700470) * m138504700470()) % f913047004700470 != f9120470047004700470) {
                f91404700470 = 2;
                f9120470047004700470 = m138504700470();
            }
            f91404700470 = 23;
            f91504700470 = 31;
        }
        this.type = str;
    }

    public final void setVersion(@Nullable String str) {
        int i = f91404700470;
        int i2 = f91504700470;
        int i3 = (i + i2) * i;
        int i4 = f913047004700470;
        if (i3 % i4 != f9120470047004700470) {
            f91404700470 = 57;
            f9120470047004700470 = 68;
        }
        int i5 = f91404700470;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f91404700470 = m138504700470();
            f9120470047004700470 = m138504700470();
        }
        this.version = str;
    }

    @NotNull
    public String toString() {
        String type = getType();
        String str = this.version;
        int i = f91404700470;
        if (((f91504700470 + i) * i) % f913047004700470 != f9120470047004700470) {
            f91404700470 = 53;
            int iM138504700470 = m138504700470();
            f9120470047004700470 = iM138504700470;
            int i2 = f91404700470;
            if (((f91504700470 + i2) * i2) % f913047004700470 != iM138504700470) {
                f91404700470 = 61;
                f9120470047004700470 = m138504700470();
            }
        }
        return "SigFileAppObjData(type=" + type + ", version=" + str + ")";
    }
}
