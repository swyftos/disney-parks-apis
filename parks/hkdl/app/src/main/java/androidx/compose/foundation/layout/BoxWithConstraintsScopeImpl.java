package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.a0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001c\u0010\u0017\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u0014*\u00020\u0014H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/a0;", "Landroidx/compose/foundation/layout/z;", "Landroidx/compose/foundation/layout/u;", "Lu3/d;", "density", "Lu3/b;", "constraints", "<init>", "(Lu3/d;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/Modifier;", "Ly1/e;", "alignment", "k", "(Landroidx/compose/ui/Modifier;Ly1/e;)Landroidx/compose/ui/Modifier;", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "b", "Lu3/d;", "c", "J", "()J", "Lu3/h;", "d", "()F", "maxWidth", "g", "maxHeight", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBoxWithConstraints.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoxWithConstraints.kt\nandroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
final /* data */ class BoxWithConstraintsScopeImpl implements z, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ v f3294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final u3.d density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final long constraints;

    public /* synthetic */ BoxWithConstraintsScopeImpl(u3.d dVar, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, j6);
    }

    @Override // androidx.compose.foundation.layout.z
    /* JADX INFO: renamed from: c, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    @Override // androidx.compose.foundation.layout.z
    public float d() {
        return u3.b.h(getConstraints()) ? this.density.z0(u3.b.l(getConstraints())) : u3.h.INSTANCE.b();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) other;
        return Intrinsics.areEqual(this.density, boxWithConstraintsScopeImpl.density) && u3.b.f(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    @Override // androidx.compose.foundation.layout.z
    public float g() {
        return u3.b.g(getConstraints()) ? this.density.z0(u3.b.k(getConstraints())) : u3.h.INSTANCE.b();
    }

    public int hashCode() {
        return (this.density.hashCode() * 31) + u3.b.o(this.constraints);
    }

    @Override // androidx.compose.foundation.layout.u
    public Modifier j(Modifier modifier) {
        return this.f3294a.j(modifier);
    }

    @Override // androidx.compose.foundation.layout.u
    public Modifier k(Modifier modifier, y1.e eVar) {
        return this.f3294a.k(modifier, eVar);
    }

    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) u3.b.q(this.constraints)) + ')';
    }

    private BoxWithConstraintsScopeImpl(u3.d dVar, long j6) {
        this.f3294a = v.f3649a;
        this.density = dVar;
        this.constraints = j6;
    }
}
