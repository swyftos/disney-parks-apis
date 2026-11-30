package h90;

import b1.d0;
import b1.z5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h90.e, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lh90/e;", "", "Lb1/d0;", "colors", "Lb1/z5;", "typography", "<init>", "(Lb1/d0;Lb1/z5;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lb1/d0;", "()Lb1/d0;", "b", "Lb1/z5;", "()Lb1/z5;", "appcompat-theme_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ThemeParameters {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final d0 colors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final z5 typography;

    public ThemeParameters(d0 d0Var, z5 z5Var) {
        this.colors = d0Var;
        this.typography = z5Var;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d0 getColors() {
        return this.colors;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final z5 getTypography() {
        return this.typography;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeParameters)) {
            return false;
        }
        ThemeParameters themeParameters = (ThemeParameters) other;
        return Intrinsics.areEqual(this.colors, themeParameters.colors) && Intrinsics.areEqual(this.typography, themeParameters.typography);
    }

    public int hashCode() {
        d0 d0Var = this.colors;
        int iHashCode = (d0Var == null ? 0 : d0Var.hashCode()) * 31;
        z5 z5Var = this.typography;
        return iHashCode + (z5Var != null ? z5Var.hashCode() : 0);
    }

    public String toString() {
        return "ThemeParameters(colors=" + this.colors + ", typography=" + this.typography + ')';
    }
}
