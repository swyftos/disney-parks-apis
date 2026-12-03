package E8;

import android.os.Bundle;
import androidx.lifecycle.A;
import androidx.lifecycle.I;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.d;

/* JADX INFO: compiled from: SavedStateStoreFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\t*\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LE8/a;", "Landroidx/lifecycle/a;", "LS1/c;", "owner", "Lw8/d;", "dispatcher", "<init>", "(LS1/c;Lw8/d;)V", "Landroidx/lifecycle/I;", "T", "", "key", "Ljava/lang/Class;", "modelClass", "Landroidx/lifecycle/A;", "handle", "e", "(Ljava/lang/String;Ljava/lang/Class;Landroidx/lifecycle/A;)Landroidx/lifecycle/I;", "f", "Lw8/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class a extends androidx.lifecycle.a {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final d dispatcher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(S1.c owner, d dispatcher) {
        super(owner, (Bundle) null);
        C1346t.f(owner, "owner");
        C1346t.f(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    protected <T extends I> T e(String key, Class<T> modelClass, A handle) {
        C1346t.f(key, "key");
        C1346t.f(modelClass, "modelClass");
        C1346t.f(handle, "handle");
        try {
            T tNewInstance = modelClass.getConstructor(d.class, A.class).newInstance(this.dispatcher, handle);
            C1346t.c(tNewInstance);
            return tNewInstance;
        } catch (Exception e) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e);
        }
    }
}
