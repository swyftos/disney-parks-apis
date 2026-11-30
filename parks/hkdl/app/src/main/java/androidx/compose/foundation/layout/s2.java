package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/s2;", "Landroidx/compose/foundation/layout/m1;", "Landroidx/compose/foundation/layout/r2;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/r2;)V", "Landroidx/compose/foundation/layout/s3;", "modifierLocalInsets", "a", "(Landroidx/compose/foundation/layout/s3;)Landroidx/compose/foundation/layout/s3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Landroidx/compose/foundation/layout/r2;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class s2 extends m1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final r2 paddingValues;

    public s2(r2 r2Var) {
        super(null);
        this.paddingValues = r2Var;
    }

    @Override // androidx.compose.foundation.layout.m1
    public s3 a(s3 modifierLocalInsets) {
        return v3.e(v3.f(this.paddingValues), modifierLocalInsets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof s2) {
            return Intrinsics.areEqual(((s2) other).paddingValues, this.paddingValues);
        }
        return false;
    }

    public int hashCode() {
        return this.paddingValues.hashCode();
    }
}
