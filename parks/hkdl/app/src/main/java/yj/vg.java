package yj;

import com.baidu.platform.comapi.map.MapController;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class vg implements n8 {
    public final dj.e a;
    public final um b;
    public final bj.d c;
    public final xi.b d;
    public final aj.c e;

    public vg(dj.e eVar, um umVar, bj.d dVar, xi.b bVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(umVar, "screenCaptureProcessor");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = eVar;
        this.b = umVar;
        this.c = dVar;
        this.d = bVar;
        this.e = new aj.c("DefaultCsScreenGraphCallback");
    }

    @Override // yj.n8
    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "screenName");
        um umVar = this.b;
        t1.b.e eVar = t1.b.e.a;
        Intrinsics.checkNotNullParameter(eVar, "reason");
        Intrinsics.checkNotNullParameter(str, "screenName");
        umVar.b.h(new t1.a(eVar, str));
    }

    @Override // yj.n8
    public final void a(g gVar, String str, boolean z) {
        yl.a aVar;
        JsonConfig.ClientMode clientMode;
        Intrinsics.checkNotNullParameter(gVar, "screenGraph");
        Intrinsics.checkNotNullParameter(str, "encodedScreenshot");
        JsonConfig.ProjectConfiguration projectConfigurationB = this.d.b();
        if (projectConfigurationB != null) {
            yl ylVar = new yl();
            ylVar.n = gVar;
            ylVar.d = projectConfigurationB.getCsProjectId();
            ylVar.c = this.a.k().getValue();
            if (z) {
                aVar = yl.a.c;
            } else {
                aVar = yl.a.b;
            }
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            ylVar.p = aVar;
            ylVar.b = this.a.getDeviceHeight();
            ylVar.a = this.a.getDeviceWidth();
            ylVar.e = this.a.getDeviceScale();
            ylVar.h = this.a.getBuildInformation().i();
            ylVar.i = "2";
            ylVar.j = this.a.getBuildInformation().d();
            ylVar.k = this.a.h();
            String snapshotEndpoint = null;
            ylVar.l = this.c.f(bj.c.INAPP_USER_ID, null);
            ylVar.f = this.a.g();
            ylVar.g = this.a.f();
            ylVar.m = gVar.a;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            ylVar.o = str;
            if (xi.c.a(ni.a.INSTANCE.a(), MapController.HEATMAP_LAYER_TAG)) {
                ylVar.q = Integer.valueOf(this.a.getStatusBarHeight());
                q8 q8Var = (q8) CollectionsKt.firstOrNull(gVar.d);
                if (q8Var != null) {
                    q8Var.b = "[root]";
                }
            }
            JsonConfig.ProjectConfiguration projectConfigurationB2 = this.d.b();
            if (projectConfigurationB2 != null && (clientMode = projectConfigurationB2.getClientMode()) != null) {
                snapshotEndpoint = clientMode.getSnapshotEndpoint();
            }
            if (snapshotEndpoint == null) {
                snapshotEndpoint = "";
            }
            String strF = ej.v.a.f(snapshotEndpoint);
            um umVar = this.b;
            umVar.getClass();
            Intrinsics.checkNotNullParameter(ylVar, "screenCapture");
            Intrinsics.checkNotNullParameter(strF, "servicePath");
            if (umVar.a.a(new um.b(umVar, new um.a(ylVar, strF), umVar.e, umVar.c)) != null) {
                return;
            }
        }
        this.e.l("The raw configuration living in configuration shouldn't be null");
    }
}
