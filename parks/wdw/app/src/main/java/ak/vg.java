package ak;

import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class vg implements n8 {

    @NotNull
    public final fj.e a;

    @NotNull
    public final um b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final zi.b d;

    @NotNull
    public final cj.c e;

    public vg(@NotNull fj.e eVar, @NotNull um umVar, @NotNull dj.d dVar, @NotNull zi.b bVar) {
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        Intrinsics.checkNotNullParameter(umVar, "screenCaptureProcessor");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = eVar;
        this.b = umVar;
        this.c = dVar;
        this.d = bVar;
        this.e = new cj.c("DefaultCsScreenGraphCallback");
    }

    @Override // ak.n8
    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "screenName");
        um umVar = this.b;
        t1.b.e eVar = t1.b.e.a;
        Intrinsics.checkNotNullParameter(eVar, "reason");
        Intrinsics.checkNotNullParameter(str, "screenName");
        umVar.b.h(new t1.a(eVar, str));
    }

    @Override // ak.n8
    public final void a(@NotNull g gVar, @NotNull String str, boolean z) {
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
            ylVar.l = this.c.f(dj.c.INAPP_USER_ID, null);
            ylVar.f = this.a.g();
            ylVar.g = this.a.f();
            ylVar.m = gVar.a;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            ylVar.o = str;
            if (zi.c.a(pi.a.INSTANCE.a(), "heatmap")) {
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
                snapshotEndpoint = ResidentOffersDataFactory.EMPTY_STRING;
            }
            String strF = gj.v.a.f(snapshotEndpoint);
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
