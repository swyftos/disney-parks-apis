package tt;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import g.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001dB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Ltt/c;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Lst/a;", "Lg/e;", "registry", "Lo80/b;", "mapFeatureToggle", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Lg/e;Lo80/b;Landroid/content/Context;)V", "Landroidx/lifecycle/e0;", "owner", "", "onCreate", "(Landroidx/lifecycle/e0;)V", "Y1", "()V", "Lg/e;", "Lo80/b;", "Landroid/content/Context;", "Lg/b;", "", "baiduMapsDisabledPermissionFlowLauncher", "Lg/b;", "Lcom/disney/wdpro/facilityui/maps/a$a;", "mapDisplayMode", "Lcom/disney/wdpro/facilityui/maps/a$a;", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements DefaultLifecycleObserver, st.a {
    private g.b<String> baiduMapsDisabledPermissionFlowLauncher;
    private final Context context;
    private com.disney.wdpro.facilityui.maps.a.EnumC0048a mapDisplayMode;
    private final o80.b mapFeatureToggle;
    private final e registry;

    public c(e eVar, o80.b bVar, Context context) {
        Intrinsics.checkNotNullParameter(eVar, "registry");
        Intrinsics.checkNotNullParameter(bVar, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.registry = eVar;
        this.mapFeatureToggle = bVar;
        this.context = context;
    }

    @Override // st.a
    public void Y1() {
        com.disney.wdpro.facilityui.maps.a.EnumC0048a enumC0048a = this.mapDisplayMode;
        g.b<String> bVar = null;
        if (enumC0048a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapDisplayMode");
            enumC0048a = null;
        }
        if (enumC0048a == com.disney.wdpro.facilityui.maps.a.EnumC0048a.FULL_MAP) {
            g.b<String> bVar2 = this.baiduMapsDisabledPermissionFlowLauncher;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baiduMapsDisabledPermissionFlowLauncher");
            } else {
                bVar = bVar2;
            }
            bVar.a("baiduMap");
        }
    }

    public void onCreate(e0 owner) {
        com.disney.wdpro.facilityui.maps.a.EnumC0048a enumC0048aMapDisplayMode;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.baiduMapsDisabledPermissionFlowLauncher = this.registry.n("baiduMapsDisabledPermissionFlow", owner, new b(), new a(this.mapFeatureToggle, this.context));
        com.disney.wdpro.facilityui.maps.a aVar = owner instanceof com.disney.wdpro.facilityui.maps.a ? (com.disney.wdpro.facilityui.maps.a) owner : null;
        if (aVar == null || (enumC0048aMapDisplayMode = aVar.mapDisplayMode()) == null) {
            enumC0048aMapDisplayMode = com.disney.wdpro.facilityui.maps.a.EnumC0048a.FULL_MAP;
        }
        this.mapDisplayMode = enumC0048aMapDisplayMode;
    }

    public /* bridge */ void onDestroy(e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ void onPause(e0 e0Var) {
        super.onPause(e0Var);
    }

    public /* bridge */ void onResume(e0 e0Var) {
        super.onResume(e0Var);
    }

    public /* bridge */ void onStart(e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ void onStop(e0 e0Var) {
        super.onStop(e0Var);
    }
}
