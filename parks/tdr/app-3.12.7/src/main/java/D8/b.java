package D8;

import androidx.p013lifecycle.I;
import androidx.p013lifecycle.K;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.d;

/* JADX INFO: compiled from: StoreFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"LD8/b;", "Landroidx/lifecycle/K$b;", "Lv8/d;", "dispatcher", "<init>", "(Lv8/d;)V", "Landroidx/lifecycle/I;", "T", "Ljava/lang/Class;", "modelClass", "b", "(Ljava/lang/Class;)Landroidx/lifecycle/I;", "Lv8/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements K.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final d dispatcher;

    @p139k7.a
    public b(d dispatcher) {
        C4448t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    @Override // androidx.lifecycle.K.b
    public <T extends I> T b(Class<T> modelClass) {
        C4448t.f(modelClass, "modelClass");
        try {
            T tNewInstance = modelClass.getConstructor(d.class).newInstance(this.dispatcher);
            C4448t.c(tNewInstance);
            return tNewInstance;
        } catch (Exception e10) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
        }
    }
}
