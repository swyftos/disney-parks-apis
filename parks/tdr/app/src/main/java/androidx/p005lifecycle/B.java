package androidx.p005lifecycle;

import Ka.l;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.O;
import kotlin.jvm.internal.t;
import kotlin.jvm.internal.v;
import p123z0.e;

/* JADX INFO: compiled from: SavedStateHandleSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0018\u0010\u001e\u001a\u00020\u001b*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LS1/c;", "Landroidx/lifecycle/N;", "T", "Lza/G;", "c", "(LS1/c;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/A;", "b", "(LS1/c;Landroidx/lifecycle/N;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/A;", "LH0/a;", "a", "(LH0/a;)Landroidx/lifecycle/A;", "LH0/a$b;", "LH0/a$b;", "SAVED_STATE_REGISTRY_OWNER_KEY", "VIEW_MODEL_STORE_OWNER_KEY", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/D;", "e", "(Landroidx/lifecycle/N;)Landroidx/lifecycle/D;", "savedStateHandlesVM", "Landroidx/lifecycle/C;", "d", "(LS1/c;)Landroidx/lifecycle/C;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.a.b<S1.c> f9635a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final H0.a.b<N> f9636b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final H0.a.b<Bundle> f9637c = new a();

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$a", "LH0/a$b;", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class a implements H0.a.b<Bundle> {
        a() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$b", "LH0/a$b;", "LS1/c;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class b implements H0.a.b<S1.c> {
        b() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/B$c", "LH0/a$b;", "Landroidx/lifecycle/N;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class c implements H0.a.b<N> {
        c() {
        }
    }

    /* JADX INFO: compiled from: SavedStateHandleSupport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LH0/a;", "Landroidx/lifecycle/D;", "a", "(LH0/a;)Landroidx/lifecycle/D;"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class d extends v implements l<H0.a, D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f9638a = new d();

        d() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final D invoke(H0.a aVar) {
            t.f(aVar, "$this$initializer");
            return new D();
        }
    }

    public static final A a(H0.a aVar) {
        t.f(aVar, "<this>");
        S1.c cVar = (S1.c) aVar.a(f9635a);
        if (cVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        N n5 = (N) aVar.a(f9636b);
        if (n5 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f9637c);
        String str = (String) aVar.a(K.c.f9691d);
        if (str != null) {
            return b(cVar, n5, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final A b(S1.c cVar, N n5, String str, Bundle bundle) {
        C cD = d(cVar);
        D dE = e(n5);
        A a5 = dE.w().get(str);
        if (a5 != null) {
            return a5;
        }
        A a6 = A.INSTANCE.a(cD.b(str), bundle);
        dE.w().put(str, a6);
        return a6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends S1.c & N> void c(T t5) {
        t.f(t5, "<this>");
        AbstractC0862h.b state = t5.getLifecycle().getState();
        if (state != AbstractC0862h.b.INITIALIZED && state != AbstractC0862h.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t5.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            C c5 = new C(t5.getSavedStateRegistry(), t5);
            t5.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", c5);
            t5.getLifecycle().a(new SavedStateHandleAttacher(c5));
        }
    }

    public static final C d(S1.c cVar) {
        t.f(cVar, "<this>");
        androidx.savedstate.a.c cVarC = cVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        C c5 = cVarC instanceof C ? (C) cVarC : null;
        if (c5 != null) {
            return c5;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final D e(N n5) {
        t.f(n5, "<this>");
        H0.c cVar = new H0.c();
        cVar.a(O.b(D.class), d.f9638a);
        return (D) new K(n5, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", D.class);
    }
}
