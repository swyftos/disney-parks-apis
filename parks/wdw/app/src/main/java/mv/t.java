package mv;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;
import com.google.gson.Gson;

/* JADX INFO: loaded from: classes37.dex */
public final class t implements jm0.e<MagicAccessLocalizedDynamicDataDAO<os.a>> {
    private final jm0.j<com.disney.wdpro.dash.couchbase.i> channelProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final jm0.j<MagicAccessDynamicDataChangeNotifier<os.a>> documentChangeNotifierProvider;
    private final jm0.j<String> documentSlugProvider;
    private final jm0.j<Gson> gsonProvider;
    private final n module;

    private t(n nVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.dash.couchbase.i> jVar2, jm0.j<Gson> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<String> jVar5, jm0.j<MagicAccessDynamicDataChangeNotifier<os.a>> jVar6) {
        this.module = nVar;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.gsonProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.documentSlugProvider = jVar5;
        this.documentChangeNotifierProvider = jVar6;
    }

    public static t a(n nVar, jm0.j<com.disney.wdpro.dash.couchbase.w> jVar, jm0.j<com.disney.wdpro.dash.couchbase.i> jVar2, jm0.j<Gson> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<String> jVar5, jm0.j<MagicAccessDynamicDataChangeNotifier<os.a>> jVar6) {
        return new t(nVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MagicAccessLocalizedDynamicDataDAO<os.a> c(n nVar, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.dash.couchbase.i iVar, Gson gson, com.disney.wdpro.analytics.o oVar, String str, MagicAccessDynamicDataChangeNotifier<os.a> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessLocalizedDynamicDataDAO) jm0.i.e(nVar.f(wVar, iVar, gson, oVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessLocalizedDynamicDataDAO<os.a> get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get(), (com.disney.wdpro.dash.couchbase.i) this.channelProvider.get(), (Gson) this.gsonProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (String) this.documentSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.documentChangeNotifierProvider.get());
    }
}
