package D8;

import androidx.p013lifecycle.A;
import androidx.p013lifecycle.AbstractC2328a;
import androidx.p013lifecycle.I;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.d;

/* JADX INFO: compiled from: SavedStateStoreFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LD8/a;", "Landroidx/lifecycle/a;", "LR1/c;", "owner", "Lv8/d;", "dispatcher", "<init>", "(LR1/c;Lv8/d;)V", "Landroidx/lifecycle/I;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/A;", "handle", "e", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/A;)Landroidx/lifecycle/I;", "f", "Lv8/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a extends AbstractC2328a {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final d dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(R1.c owner, d dispatcher) {
        super(owner, null);
        C4448t.f(owner, "owner");
        C4448t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    @Override // androidx.p013lifecycle.AbstractC2328a
    protected <T extends I> T e(String key, Class<T> modelClass, A handle) {
        C4448t.f(key, "key");
        C4448t.f(modelClass, "modelClass");
        C4448t.f(handle, "handle");
        try {
            T tNewInstance = modelClass.getConstructor(d.class, A.class).newInstance(this.dispatcher, handle);
            C4448t.c(tNewInstance);
            return tNewInstance;
        } catch (Exception e10) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e10);
        }
    }
}
