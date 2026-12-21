package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰννΰννν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/models/AccelerometerModel;", "", "totalAcceleration", "", "isMoving", "(Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/String;", "getTotalAcceleration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class C0099 {

    /* JADX INFO: renamed from: Э042D042DЭЭЭЭ, reason: contains not printable characters */
    public static int f304042D042D = 0;

    /* JADX INFO: renamed from: Э042DЭ042DЭЭЭ, reason: contains not printable characters */
    public static int f305042D042D = 2;

    /* JADX INFO: renamed from: ЭЭ042DЭЭЭЭ, reason: contains not printable characters */
    public static int f306042D = 56;

    /* JADX INFO: renamed from: ЭЭЭ042DЭЭЭ, reason: contains not printable characters */
    public static int f307042D = 1;

    /* JADX INFO: renamed from: о043E043E043Eо043Eо, reason: contains not printable characters */
    private final String f308043E043E043E043E;

    /* JADX INFO: renamed from: оо043E043Eо043Eо, reason: contains not printable characters */
    private final String f309043E043E043E;

    public C0099(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "totalAcceleration");
        Intrinsics.checkNotNullParameter(str2, "isMoving");
        this.f309043E043E043E = str;
        this.f308043E043E043E043E = str2;
    }

    /* JADX INFO: renamed from: Э042D042D042DЭЭЭ, reason: contains not printable characters */
    public static int m2123042D042D042D() {
        return 79;
    }

    /* JADX INFO: renamed from: Э042DЭЭ042DЭЭ, reason: contains not printable characters */
    public static int m2124042D042D() {
        return 0;
    }

    /* JADX INFO: renamed from: ЭЭ042D042DЭЭЭ, reason: contains not printable characters */
    public static int m2125042D042D() {
        return 2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C0099)) {
            return false;
        }
        int i = f306042D;
        if ((i * (f307042D + i)) % f305042D042D != 0) {
            f306042D = m2123042D042D042D();
            f304042D042D = m2123042D042D042D();
        }
        C0099 c0099 = (C0099) other;
        if (!Intrinsics.areEqual(this.f309043E043E043E, c0099.f309043E043E043E)) {
            return false;
        }
        String str = this.f308043E043E043E043E;
        String str2 = c0099.f308043E043E043E043E;
        int i2 = f306042D;
        if ((i2 * (f307042D + i2)) % f305042D042D != 0) {
            f306042D = m2123042D042D042D();
            f304042D042D = 57;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public int hashCode() {
        int i = f306042D;
        if (((f307042D + i) * i) % m2125042D042D() != m2124042D042D()) {
            f306042D = 57;
            f304042D042D = m2123042D042D042D();
        }
        int iHashCode = this.f309043E043E043E.hashCode() * 31;
        int i2 = f306042D;
        if (((f307042D + i2) * i2) % m2125042D042D() != f304042D042D) {
            f306042D = m2123042D042D042D();
            f304042D042D = m2123042D042D042D();
        }
        return iHashCode + this.f308043E043E043E043E.hashCode();
    }

    public String toString() {
        int i = f306042D;
        if (((f307042D + i) * i) % f305042D042D != f304042D042D) {
            f306042D = 72;
            int iM2123042D042D042D = m2123042D042D042D();
            f304042D042D = iM2123042D042D042D;
            int i2 = f306042D;
            if (((f307042D + i2) * i2) % f305042D042D != iM2123042D042D042D) {
                f306042D = 91;
                f304042D042D = 84;
            }
        }
        return "AccelerometerModel(totalAcceleration=" + this.f309043E043E043E + ", isMoving=" + this.f308043E043E043E043E + ")";
    }

    /* JADX INFO: renamed from: л043B043B043Bлл043B, reason: contains not printable characters */
    public final String m2126043B043B043B043B() {
        int i = f306042D;
        if (((f307042D + i) * i) % f305042D042D != f304042D042D) {
            f306042D = 10;
            f304042D042D = 60;
        }
        return this.f309043E043E043E;
    }

    /* JADX INFO: renamed from: лллл043Bл043B, reason: contains not printable characters */
    public final String m2127043B043B() {
        int i = f306042D;
        if (((f307042D + i) * i) % f305042D042D != f304042D042D) {
            f306042D = m2123042D042D042D();
            f304042D042D = m2123042D042D042D();
        }
        if (((i + f307042D) * f306042D) % m2125042D042D() != f304042D042D) {
            f306042D = 83;
            f304042D042D = 30;
        }
        return this.f308043E043E043E043E;
    }
}
