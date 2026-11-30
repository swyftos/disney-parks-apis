package p001qg0;

import h2.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import org.jetbrains.annotations.NotNull;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\nR+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\f\u0010\u0013\"\u0004\b\u0016\u0010\n¨\u0006\u0018"}, d2 = {"Lqg0/a0;", "Lqg0/z;", "Lx3/d;", "density", "<init>", "(Lx3/d;)V", "Lh2/k;", "size", "", "d", "(J)V", "c", "a", "Lx3/d;", "getDensity", "()Lx3/d;", "<set-?>", "b", "Ln1/b2;", "()J", "e", "containerSize", "f", "intrinsicImageSize", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownImageState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,58:1\n85#2:59\n113#2,2:60\n85#2:62\n113#2,2:63\n*S KotlinDebug\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateImpl\n*L\n35#1:59\n35#1:60,2\n37#1:62\n37#1:63,2\n*E\n"})
public final class a0 implements z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d density;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final b2 containerSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final b2 intrinsicImageSize;

    public a0(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "density");
        this.density = dVar;
        k.a aVar = k.b;
        this.containerSize = j4.i(k.c(aVar.a()), (i4) null, 2, (Object) null);
        this.intrinsicImageSize = j4.i(k.c(aVar.a()), (i4) null, 2, (Object) null);
    }

    @Override // p001qg0.z
    public long a() {
        return ((k) this.intrinsicImageSize.getValue()).o();
    }

    @Override // p001qg0.z
    public long b() {
        return ((k) this.containerSize.getValue()).o();
    }

    @Override // p001qg0.z
    public void c(long size) {
        f(size);
    }

    @Override // p001qg0.z
    public void d(long size) {
        e(size);
    }

    public void e(long j) {
        this.containerSize.setValue(k.c(j));
    }

    public void f(long j) {
        this.intrinsicImageSize.setValue(k.c(j));
    }

    @Override // p001qg0.z
    @NotNull
    public d getDensity() {
        return this.density;
    }
}
