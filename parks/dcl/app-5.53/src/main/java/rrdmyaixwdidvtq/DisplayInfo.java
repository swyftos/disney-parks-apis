package rrdmyaixwdidvtq;

import android.util.DisplayMetrics;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰΰνννν, reason: contains not printable characters and from toString */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/inmobile/sse/datacollection/snapshots/models/DisplayInfo;", "", "metrics", "Landroid/util/DisplayMetrics;", "rotation", "", "(Landroid/util/DisplayMetrics;I)V", "getMetrics", "()Landroid/util/DisplayMetrics;", "getRotation", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class DisplayInfo {

    /* JADX INFO: renamed from: Э042D042DЭ042DЭЭ, reason: contains not printable characters */
    public static int f130042D042D042D = 0;

    /* JADX INFO: renamed from: Э042DЭ042D042DЭЭ, reason: contains not printable characters */
    public static int f131042D042D042D = 2;

    /* JADX INFO: renamed from: ЭЭ042D042D042DЭЭ, reason: contains not printable characters */
    public static int f132042D042D042D = 32;

    /* JADX INFO: renamed from: ЭЭЭ042D042DЭЭ, reason: contains not printable characters */
    public static int f133042D042D = 1;

    /* JADX INFO: renamed from: о043Eоо043E043Eо, reason: contains not printable characters and from toString */
    private final int rotation;

    /* JADX INFO: renamed from: оооо043E043Eо, reason: contains not printable characters and from toString */
    private final DisplayMetrics metrics;

    public DisplayInfo(DisplayMetrics displayMetrics, int i) {
        Intrinsics.checkNotNullParameter(displayMetrics, "metrics");
        this.metrics = displayMetrics;
        this.rotation = i;
    }

    /* JADX INFO: renamed from: Э042D042D042D042DЭЭ, reason: contains not printable characters */
    public static int m2014042D042D042D042D() {
        return 1;
    }

    /* JADX INFO: renamed from: ЭЭ042DЭ042DЭЭ, reason: contains not printable characters */
    public static int m2015042D042D() {
        return 20;
    }

    /* JADX INFO: renamed from: ЭЭЭЭЭ042DЭ, reason: contains not printable characters */
    public static int m2016042D() {
        return 2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            int i = f132042D042D042D;
            if ((i * (f133042D042D + i)) % f131042D042D042D != 0) {
                f132042D042D042D = m2015042D042D();
                f130042D042D042D = 38;
            }
            return true;
        }
        if (!(other instanceof DisplayInfo)) {
            return false;
        }
        DisplayInfo displayInfo = (DisplayInfo) other;
        if (!Intrinsics.areEqual(this.metrics, displayInfo.metrics)) {
            return false;
        }
        if (this.rotation == displayInfo.rotation) {
            return true;
        }
        int i2 = f132042D042D042D;
        if ((i2 * (f133042D042D + i2)) % f131042D042D042D != 0) {
            f132042D042D042D = 11;
            f130042D042D042D = m2015042D042D();
        }
        return false;
    }

    public int hashCode() {
        int i = f132042D042D042D;
        if ((i * (f133042D042D + i)) % f131042D042D042D != 0) {
            f132042D042D042D = 23;
            f130042D042D042D = 16;
        }
        int iHashCode = (this.metrics.hashCode() * 31) + Integer.hashCode(this.rotation);
        int i2 = f132042D042D042D;
        if ((i2 * (f133042D042D + i2)) % f131042D042D042D != 0) {
            f132042D042D042D = 37;
            f130042D042D042D = 58;
        }
        return iHashCode;
    }

    public String toString() {
        String str = "DisplayInfo(metrics=" + this.metrics + ", rotation=" + this.rotation + ")";
        int i = f132042D042D042D;
        if (((f133042D042D + i) * i) % m2016042D() != f130042D042D042D) {
            f132042D042D042D = m2015042D042D();
            f130042D042D042D = m2015042D042D();
        }
        return str;
    }

    /* JADX INFO: renamed from: л043Bл043B043Bл043B, reason: contains not printable characters */
    public final DisplayMetrics m2017043B043B043B043B() {
        DisplayMetrics displayMetrics = this.metrics;
        int iM2015042D042D = (m2015042D042D() + f133042D042D) * m2015042D042D();
        int i = f131042D042D042D;
        if (iM2015042D042D % i != f130042D042D042D) {
            int i2 = f132042D042D042D;
            if ((i2 * (f133042D042D + i2)) % i != 0) {
                f132042D042D042D = 87;
                f130042D042D042D = m2015042D042D();
            }
            f130042D042D042D = 99;
        }
        return displayMetrics;
    }

    /* JADX INFO: renamed from: лл043B043B043Bл043B, reason: contains not printable characters */
    public final int m2018043B043B043B043B() {
        int i = f132042D042D042D;
        if (((f133042D042D + i) * i) % f131042D042D042D != f130042D042D042D) {
            if ((i * (m2014042D042D042D042D() + i)) % f131042D042D042D != 0) {
                f132042D042D042D = m2015042D042D();
                f130042D042D042D = 89;
            }
            f132042D042D042D = 44;
            f130042D042D042D = m2015042D042D();
        }
        return this.rotation;
    }
}
