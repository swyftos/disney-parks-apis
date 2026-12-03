package androidx.p005lifecycle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements InterfaceC0865k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0857c.a f9719b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f9718a = obj;
        this.f9719b = C0857c.f9748c.c(obj.getClass());
    }

    @Override // androidx.p005lifecycle.InterfaceC0865k
    public void h(InterfaceC0867m interfaceC0867m, AbstractC0862h.a aVar) {
        this.f9719b.a(interfaceC0867m, aVar, this.f9718a);
    }
}
