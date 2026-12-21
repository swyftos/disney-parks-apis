package androidx.p013lifecycle;

import Ka.l;
import android.os.Bundle;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.O;
import p314y0.e;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001e\u001a\u00020\u001b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LR1/c;", "Landroidx/lifecycle/N;", "T", "Lza/G;", "c", "(LR1/c;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/A;", "b", "(LR1/c;Landroidx/lifecycle/N;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/A;", "LG0/a;", "a", "(LG0/a;)Landroidx/lifecycle/A;", "LG0/a$b;", "LG0/a$b;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/D;", "e", "(Landroidx/lifecycle/N;)Landroidx/lifecycle/D;", "savedStateHandlesVM", "Landroidx/lifecycle/C;", "d", "(LR1/c;)Landroidx/lifecycle/C;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G0.a.b<R1.c> f18987a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G0.a.b<N> f18988b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G0.a.b<Bundle> f18989c = new a();

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$a", "LG0/a$b;", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a implements G0.a.b<Bundle> {
        a() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$b", "LG0/a$b;", "LR1/c;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class b implements G0.a.b<R1.c> {
        b() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$c", "LG0/a$b;", "Landroidx/lifecycle/N;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class c implements G0.a.b<N> {
        c() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LG0/a;", "Landroidx/lifecycle/D;", "a", "(LG0/a;)Landroidx/lifecycle/D;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class d extends AbstractC4450v implements l<G0.a, D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f18990a = new d();

        d() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final D invoke(G0.a initializer) {
            C4448t.f(initializer, "$this$initializer");
            return new D();
        }
    }

    public static final A a(G0.a aVar) {
        C4448t.f(aVar, "<this>");
        R1.c cVar = (R1.c) aVar.a(f18987a);
        if (cVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        N n10 = (N) aVar.a(f18988b);
        if (n10 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f18989c);
        String str = (String) aVar.a(K.c.f19043d);
        if (str != null) {
            return b(cVar, n10, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final A b(R1.c cVar, N n10, String str, Bundle bundle) {
        C cD = d(cVar);
        D dE = e(n10);
        A a10 = dE.w().get(str);
        if (a10 != null) {
            return a10;
        }
        A a11 = A.INSTANCE.a(cD.b(str), bundle);
        dE.w().put(str, a11);
        return a11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends R1.c & N> void c(T t10) {
        C4448t.f(t10, "<this>");
        AbstractC2335h.b state = t10.getLifecycle().getState();
        if (state != AbstractC2335h.b.INITIALIZED && state != AbstractC2335h.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t10.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            C c10 = new C(t10.getSavedStateRegistry(), t10);
            t10.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", c10);
            t10.getLifecycle().a(new SavedStateHandleAttacher(c10));
        }
    }

    public static final C d(R1.c cVar) {
        C4448t.f(cVar, "<this>");
        androidx.savedstate.a.c cVarC = cVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C c10 = cVarC instanceof C ? (C) cVarC : null;
        if (c10 != null) {
            return c10;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final D e(N n10) {
        C4448t.f(n10, "<this>");
        G0.c cVar = new G0.c();
        cVar.a(O.b(D.class), d.f18990a);
        return (D) new K(n10, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", D.class);
    }
}
