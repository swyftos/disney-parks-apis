package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/material/ResistanceConfig;", "", "basis", "", "factorAtMin", "factorAtMax", "<init>", "(FFF)V", "getBasis", "()F", "getFactorAtMin", "getFactorAtMax", "computeResistance", "overflow", "equals", "", "other", "hashCode", "", "toString", "", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ResistanceConfig {
    public static final int $stable = 0;
    private final float basis;
    private final float factorAtMax;
    private final float factorAtMin;

    static {
    }

    public ResistanceConfig(float r1, float r2, float r3) {
        this.basis = r1;
        this.factorAtMin = r2;
        this.factorAtMax = r3;
    }

    public /* synthetic */ ResistanceConfig(float r2, float r3, float r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 10.0f;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = 10.0f;
    L8:
        this(r2, r3, r4);
    }

    public final float getBasis() {
        return this.basis;
    }

    public final float getFactorAtMin() {
        return this.factorAtMin;
    }

    public final float getFactorAtMax() {
        return this.factorAtMax;
    }

    public final float computeResistance(float r4) {
        if (r4 >= 0.0f) goto L5;
        float r1 = this.factorAtMin;
    L7:
        if (r1 != 0.0f) goto L9;
        return 0.0f;
    L9:
        float r3 = this.basis;
        float r5 = r4 / r3;
        if (r5 >= (-1.0f)) goto L13;
        r5 = -1.0f;
    L13:
        if (r5 <= 1.0f) goto L16;
        r5 = 1.0f;
    L16:
        return (r3 / r1) * ((float) Math.sin((r5 * 3.1415927f) / 2));
    L5:
        r1 = this.factorAtMax;
        goto L7
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ResistanceConfig) == true) goto L8;
        return false;
    L8:
        ResistanceConfig r6 = (ResistanceConfig) r5;
        if (this.basis == r6.basis) goto L11;
    L15:
        return false;
    L11:
        if (this.factorAtMin != r6.factorAtMin) goto L15;
        if (this.factorAtMax != r6.factorAtMax) goto L15;
        return true;
    }

    public int hashCode() {
        return (((Float.hashCode(this.basis) * 31) + Float.hashCode(this.factorAtMin)) * 31) + Float.hashCode(this.factorAtMax);
    }

    public String toString() {
        return "ResistanceConfig(basis=" + this.basis + ", factorAtMin=" + this.factorAtMin + ", factorAtMax=" + this.factorAtMax + ')';
    }
}
