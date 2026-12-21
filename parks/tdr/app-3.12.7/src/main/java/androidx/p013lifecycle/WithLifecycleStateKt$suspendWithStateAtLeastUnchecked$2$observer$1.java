package androidx.p013lifecycle;

import Ka.a;
import Xa.InterfaceC2063n;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.r;
import p337za.s;

/* JADX INFO: compiled from: WithLifecycleState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1", "Landroidx/lifecycle/k;", "Landroidx/lifecycle/m;", "source", "Landroidx/lifecycle/h$a;", "event", "Lza/G;", "h", "(Landroidx/lifecycle/m;Landroidx/lifecycle/h$a;)V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2335h.b f19092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC2335h f19093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ InterfaceC2063n<Object> f19094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ a<Object> f19095d;

    @Override // androidx.p013lifecycle.InterfaceC2338k
    public void h(InterfaceC2340m source, AbstractC2335h.a event) {
        Object objB;
        C4448t.f(source, "source");
        C4448t.f(event, "event");
        if (event != AbstractC2335h.a.INSTANCE.c(this.f19092a)) {
            if (event == AbstractC2335h.a.ON_DESTROY) {
                this.f19093b.c(this);
                InterfaceC2063n<Object> interfaceC2063n = this.f19094c;
                r.Companion companion = r.INSTANCE;
                interfaceC2063n.resumeWith(r.b(s.a(new LifecycleDestroyedException())));
                return;
            }
            return;
        }
        this.f19093b.c(this);
        InterfaceC2063n<Object> interfaceC2063n2 = this.f19094c;
        a<Object> aVar = this.f19095d;
        try {
            r.Companion companion2 = r.INSTANCE;
            objB = r.b(aVar.invoke());
        } catch (Throwable th) {
            r.Companion companion3 = r.INSTANCE;
            objB = r.b(s.a(th));
        }
        interfaceC2063n2.resumeWith(objB);
    }
}
