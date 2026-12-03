package H0;

import androidx.p005lifecycle.I;
import androidx.p005lifecycle.K;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: InitializerViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"LH0/b;", "Landroidx/lifecycle/K$b;", "", "LH0/e;", "initializers", "<init>", "([LH0/e;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "LH0/a;", "extras", "b", "(Ljava/lang/Class;LH0/a;)Landroidx/lifecycle/I;", "[LH0/e;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b implements K.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e<?>[] initializers;

    public b(e<?>... eVarArr) {
        t.f(eVarArr, "initializers");
        this.initializers = eVarArr;
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T b(Class<T> modelClass, a extras) {
        t.f(modelClass, "modelClass");
        t.f(extras, "extras");
        T t5 = null;
        for (e<?> eVar : this.initializers) {
            if (t.a(eVar.a(), modelClass)) {
                Object objInvoke = eVar.b().invoke(extras);
                t5 = objInvoke instanceof I ? (T) objInvoke : null;
            }
        }
        if (t5 != null) {
            return t5;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
