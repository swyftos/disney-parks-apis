package androidx.p013lifecycle;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements InterfaceC2338k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f19070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2330c.a f19071b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f19070a = obj;
        this.f19071b = C2330c.f19100c.c(obj.getClass());
    }

    @Override // androidx.p013lifecycle.InterfaceC2338k
    public void h(InterfaceC2340m interfaceC2340m, AbstractC2335h.a aVar) {
        this.f19071b.a(interfaceC2340m, aVar, this.f19070a);
    }
}
