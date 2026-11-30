package s1;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.x2;
import p008k1.y2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Ls1/y;", "Lk1/x2;", "", "abandoning", "<init>", "(Ljava/util/Set;)V", "", "c", "()V", "e", "d", "a", "Ljava/util/Set;", "Lm1/c;", "Lk1/y2;", "b", "Lm1/c;", "()Lm1/c;", "pausedRemembers", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/PausedCompositionRemembers\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,293:1\n1107#2:294\n1085#2,2:295\n424#3,8:297\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/PausedCompositionRemembers\n*L\n44#1:294\n44#1:295,2\n47#1:297,8\n*E\n"})
public final class y implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Set<x2> abandoning;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m1.c<y2> pausedRemembers = new m1.c<>(new y2[16], 0);

    public y(Set<x2> set) {
        this.abandoning = set;
    }

    public final m1.c<y2> a() {
        return this.pausedRemembers;
    }

    @Override // p008k1.x2
    public void c() {
        m1.c<y2> cVar = this.pausedRemembers;
        y2[] y2VarArr = cVar.content;
        int size = cVar.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            x2 wrapped = y2VarArr[i6].getWrapped();
            this.abandoning.remove(wrapped);
            wrapped.c();
        }
    }

    @Override // p008k1.x2
    public void d() {
    }

    @Override // p008k1.x2
    public void e() {
    }
}
