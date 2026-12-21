package J7;

import A7.RecordClientGeneralLogRequest;
import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import jp.tokyodisneyresort.portalapp.utils.Q;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: ClientGeneralLogLogic.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\r\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LJ7/b;", "", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "clientAnalyticsService", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;)V", "LJ7/b$a;", "category", "", "textLog", "Lza/G;", "b", "(LJ7/b$a;Ljava/lang/String;)V", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/ClientAnalyticsService;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ClientAnalyticsService clientAnalyticsService;

    /* JADX INFO: compiled from: ClientGeneralLogLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"LJ7/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a {
        AndroidInAppPurchase;


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f4286c = Ea.b.a(a());
    }

    @p139k7.a
    public b(ClientAnalyticsService clientAnalyticsService) {
        C4448t.f(clientAnalyticsService, "clientAnalyticsService");
        this.clientAnalyticsService = clientAnalyticsService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c(b bVar, a aVar, String str) {
        bVar.clientAnalyticsService.requestClientGeneralLogs(new RecordClientGeneralLogRequest(aVar.name(), str)).execute().body();
        return G.f62060a;
    }

    public final void b(final a category, final String textLog) {
        C4448t.f(category, "category");
        C4448t.f(textLog, "textLog");
        Q.e("ClientGeneralLogs", new Ka.a() { // from class: J7.a
            @Override // Ka.a
            public final Object invoke() {
                return b.c(this.f4279a, category, textLog);
            }
        });
    }
}
