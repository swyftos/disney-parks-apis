package androidx.p005lifecycle;

import Ka.a;
import Xa.l;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;
import za.r;
import za.s;

/* JADX INFO: compiled from: WithLifecycleState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0862h.b f9740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0862h f9741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ l<Object> f9742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ a<Object> f9743d;

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m source, AbstractC0862h.a event) {
        Object objB;
        t.f(source, "source");
        t.f(event, "event");
        if (event != AbstractC0862h.a.INSTANCE.c(this.f9740a)) {
            if (event == AbstractC0862h.a.ON_DESTROY) {
                this.f9741b.c(this);
                l<Object> lVar = this.f9742c;
                r.a aVar = r.b;
                lVar.resumeWith(r.b(s.a(new LifecycleDestroyedException())));
                return;
            }
            return;
        }
        this.f9741b.c(this);
        l<Object> lVar2 = this.f9742c;
        a<Object> aVar2 = this.f9743d;
        try {
            r.a aVar3 = r.b;
            objB = r.b(aVar2.invoke());
        } catch (Throwable th) {
            r.a aVar4 = r.b;
            objB = r.b(s.a(th));
        }
        lVar2.resumeWith(objB);
    }
}
