package h1;

import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rR+\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, d2 = {"Lh1/s1;", "Landroidx/compose/foundation/layout/s3;", "initialInsets", "<init>", "(Landroidx/compose/foundation/layout/s3;)V", "Lu3/d;", "density", "Lu3/t;", "layoutDirection", "", "a", "(Lu3/d;Lu3/t;)I", "b", "(Lu3/d;)I", "c", "d", "<set-?>", "Lk1/o1;", "e", "()Landroidx/compose/foundation/layout/s3;", "f", "insets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMutableWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableWindowInsets.kt\nandroidx/compose/material3/internal/MutableWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,51:1\n85#2:52\n117#2,2:53\n*S KotlinDebug\n*F\n+ 1 MutableWindowInsets.kt\nandroidx/compose/material3/internal/MutableWindowInsets\n*L\n39#1:52\n39#1:53,2\n*E\n"})
public final class s1 implements s3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 insets;

    /* JADX WARN: Illegal instructions before constructor call */
    public s1() {
        s3 s3Var = null;
        this(s3Var, 1, s3Var);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int a(u3.d density, u3.t layoutDirection) {
        return e().a(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int b(u3.d density) {
        return e().b(density);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int c(u3.d density, u3.t layoutDirection) {
        return e().c(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.s3
    public int d(u3.d density) {
        return e().d(density);
    }

    public final s3 e() {
        return (s3) this.insets.getValue();
    }

    public final void f(s3 s3Var) {
        this.insets.setValue(s3Var);
    }

    public s1(s3 s3Var) {
        this.insets = androidx.compose.runtime.k0.d(s3Var, null, 2, null);
    }

    public /* synthetic */ s1(s3 s3Var, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? v3.a(0, 0, 0, 0) : s3Var);
    }
}
