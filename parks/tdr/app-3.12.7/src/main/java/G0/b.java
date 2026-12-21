package G0;

import androidx.p013lifecycle.I;
import androidx.p013lifecycle.K;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: InitializerViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LG0/b;", "Landroidx/lifecycle/K$b;", "", "LG0/e;", "initializers", "<init>", "([LG0/e;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "LG0/a;", "extras", "a", "(Ljava/lang/Class;LG0/a;)Landroidx/lifecycle/I;", "b", "[LG0/e;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class b implements K.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e<?>[] initializers;

    public b(e<?>... initializers) {
        C4448t.f(initializers, "initializers");
        this.initializers = initializers;
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T a(Class<T> modelClass, a extras) {
        C4448t.f(modelClass, "modelClass");
        C4448t.f(extras, "extras");
        T t10 = null;
        for (e<?> eVar : this.initializers) {
            if (C4448t.a(eVar.a(), modelClass)) {
                T tInvoke = eVar.b().invoke(extras);
                t10 = tInvoke instanceof I ? tInvoke : null;
            }
        }
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("No initializer set for given class " + modelClass.getName());
    }
}
