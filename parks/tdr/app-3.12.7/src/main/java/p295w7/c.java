package p295w7;

import jp.tokyodisneyresort.portalapp.domain.apis.ClientAnalyticsService;
import p022b7.d;
import p139k7.b;

/* JADX INFO: compiled from: ClientAnalyticsLogic_Factory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class c implements d<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<ClientAnalyticsService> f58010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<X7.b> f58011b;

    public c(b<ClientAnalyticsService> bVar, b<X7.b> bVar2) {
        this.f58010a = bVar;
        this.f58011b = bVar2;
    }

    public static c a(b<ClientAnalyticsService> bVar, b<X7.b> bVar2) {
        return new c(bVar, bVar2);
    }

    public static a c(ClientAnalyticsService clientAnalyticsService, X7.b bVar) {
        return new a(clientAnalyticsService, bVar);
    }

    @Override // p139k7.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c(this.f58010a.get(), this.f58011b.get());
    }
}
