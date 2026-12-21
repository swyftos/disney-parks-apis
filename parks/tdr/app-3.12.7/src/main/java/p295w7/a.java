package p295w7;

import A7.ClientAnalyticsForm;
import Ca.e;
import Ka.p;
import L7.ClientAnalyticsEvent;
import L7.ClientAnalyticsScreen;
import Ua.s;
import Xa.C2042c0;
import Xa.C2057k;
import Xa.L;
import Xa.M;
import android.content.Context;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;
import jp.tokyodisneyresort.portalapp.utils.Q;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p311xa.E0;
import p337za.G;

/* JADX INFO: compiled from: ClientAnalyticsLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0014B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lw7/a;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "clientAnalyticsService", "LX7/b;", "locationLogic", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;LX7/b;)V", "Landroid/content/Context;", "context", "", "d", "(Landroid/content/Context;)Ljava/lang/String;", "LL7/h;", "screen", "LL7/g;", "event", "Lza/G;", "e", "(Landroid/content/Context;LL7/h;LL7/g;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "b", "LX7/b;", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ClientAnalyticsService clientAnalyticsService;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final X7.b locationLogic;

    /* JADX INFO: compiled from: ClientAnalyticsLogic.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.domain.analytics.ClientAnalyticsLogic$requestClientAnalytics$1", f = "ClientAnalyticsLogic.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/L;", "Lza/G;", "<anonymous>", "(LXa/L;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements p<L, e<? super G>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58001j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Context f58003l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ ClientAnalyticsScreen f58004m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ ClientAnalyticsEvent f58005n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, ClientAnalyticsScreen c1443h, ClientAnalyticsEvent c1441g, e<? super b> eVar) {
            super(2, eVar);
            this.f58003l = context;
            this.f58004m = c1443h;
            this.f58005n = c1441g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final G d(a aVar, Context context, ClientAnalyticsScreen c1443h, ClientAnalyticsEvent c1441g) throws IOException {
            LatestLatLng latestLatLngB = aVar.locationLogic.b();
            if (E0.k(latestLatLngB.Gn()) == null) {
                return G.f62060a;
            }
            String str = new SimpleDateFormat(context.getString(R$string.label_data_client_analytics_device_date_time), Locale.getDefault()).format(new Date());
            C4448t.e(str, "format(...)");
            String strH = s.H(str, "+00:00", "Z", false, 4, null);
            String strD = aVar.d(context);
            p308x7.a aVar2 = p308x7.a.f60394a;
            aVar.clientAnalyticsService.requestClientAnalytics(new ClientAnalyticsForm(strD, s.i0(aVar2.h()) ? null : aVar2.h(), s.i0(aVar2.d()) ? null : aVar2.d(), latestLatLngB.Hn() == 0.0d ? null : String.valueOf(latestLatLngB.Hn()), latestLatLngB.In() != 0.0d ? String.valueOf(latestLatLngB.In()) : null, c1443h, c1441g, strH)).execute();
            return G.f62060a;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(Object obj, e<?> eVar) {
            return a.this.new b(this.f58003l, this.f58004m, this.f58005n, eVar);
        }

        @Override // Ka.p
        public final Object invoke(L l10, e<? super G> eVar) {
            return ((b) create(l10, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58001j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p337za.s.b(obj);
            final a aVar = a.this;
            final Context context = this.f58003l;
            final ClientAnalyticsScreen c1443h = this.f58004m;
            final ClientAnalyticsEvent c1441g = this.f58005n;
            Q.e("ClientAnalyticsLogic", new Ka.a() { // from class: w7.b
                @Override // Ka.a
                public final Object invoke() {
                    return a.b.d(aVar, context, c1443h, c1441g);
                }
            });
            return G.f62060a;
        }
    }

    @p139k7.a
    public a(ClientAnalyticsService clientAnalyticsService, X7.b locationLogic) {
        C4448t.f(clientAnalyticsService, "clientAnalyticsService");
        C4448t.f(locationLogic, "locationLogic");
        this.clientAnalyticsService = clientAnalyticsService;
        this.locationLogic = locationLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String d(Context context) {
        try {
            p253t4.a.C0495a c0495aA = p253t4.a.a(context);
            C4448t.e(c0495aA, "getAdvertisingIdInfo(...)");
            if (c0495aA.b()) {
                return null;
            }
            return c0495aA.a();
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void f(a aVar, Context context, ClientAnalyticsScreen c1443h, ClientAnalyticsEvent c1441g, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c1443h = null;
        }
        if ((i10 & 4) != 0) {
            c1441g = null;
        }
        aVar.e(context, c1443h, c1441g);
    }

    public final void e(Context context, ClientAnalyticsScreen screen, ClientAnalyticsEvent event) {
        C4448t.f(context, "context");
        C2057k.d(M.a(C2042c0.b()), null, null, new b(context, screen, event, null), 3, null);
    }
}
