package kotlin;

import androidx.p013lifecycle.I;
import androidx.p013lifecycle.K;
import androidx.p013lifecycle.M;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: NavControllerViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"LN1/n;", "Landroidx/lifecycle/I;", "LN1/A;", "<init>", "()V", "", "backStackEntryId", "Lza/G;", "x", "(Ljava/lang/String;)V", "u", "Landroidx/lifecycle/M;", "h", "(Ljava/lang/String;)Landroidx/lifecycle/M;", "toString", "()Ljava/lang/String;", "", "d", "Ljava/util/Map;", "viewModelStores", "e", "b", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class n extends I implements A {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final K.b f9109f = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Map<String, M> viewModelStores = new LinkedHashMap();

    /* JADX INFO: compiled from: NavControllerViewModel.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"N1/n$a", "Landroidx/lifecycle/K$b;", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class a implements K.b {
        a() {
        }

        @Override // androidx.lifecycle.K.b
        public <T extends I> T b(Class<T> modelClass) {
            C4448t.f(modelClass, "modelClass");
            return new n();
        }
    }

    /* JADX INFO: renamed from: N1.n$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavControllerViewModel.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LN1/n$b;", "", "<init>", "()V", "Landroidx/lifecycle/M;", "viewModelStore", "LN1/n;", "a", "(Landroidx/lifecycle/M;)LN1/n;", "Landroidx/lifecycle/K$b;", "FACTORY", "Landroidx/lifecycle/K$b;", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final n a(M viewModelStore) {
            C4448t.f(viewModelStore, "viewModelStore");
            return (n) new K(viewModelStore, n.f9109f, null, 4, null).a(n.class);
        }

        private Companion() {
        }
    }

    @Override // kotlin.A
    public M h(String backStackEntryId) {
        C4448t.f(backStackEntryId, "backStackEntryId");
        M m10 = this.viewModelStores.get(backStackEntryId);
        if (m10 != null) {
            return m10;
        }
        M m11 = new M();
        this.viewModelStores.put(backStackEntryId, m11);
        return m11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} ViewModelStores (");
        Iterator<String> it = this.viewModelStores.keySet().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        String string = sb2.toString();
        C4448t.e(string, "sb.toString()");
        return string;
    }

    @Override // androidx.p013lifecycle.I
    protected void u() {
        Iterator<M> it = this.viewModelStores.values().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.viewModelStores.clear();
    }

    public final void x(String backStackEntryId) {
        C4448t.f(backStackEntryId, "backStackEntryId");
        M mRemove = this.viewModelStores.remove(backStackEntryId);
        if (mRemove != null) {
            mRemove.a();
        }
    }
}
