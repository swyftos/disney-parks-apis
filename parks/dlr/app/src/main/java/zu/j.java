package zu;

import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicDataChangeNotifier;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessLocalizedDynamicDataDAO;
import com.google.gson.Gson;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class j implements tk0.e<MagicAccessLocalizedDynamicDataDAO<xq.d>> {
    private final tk0.j<com.disney.wdpro.dash.couchbase.i> channelProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.w> databaseProvider;
    private final tk0.j<MagicAccessDynamicDataChangeNotifier<xq.d>> documentChangeNotifierProvider;
    private final tk0.j<String> documentSlugProvider;
    private final tk0.j<Gson> gsonProvider;
    private final i module;

    private j(i iVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.dash.couchbase.i> jVar2, tk0.j<Gson> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<String> jVar5, tk0.j<MagicAccessDynamicDataChangeNotifier<xq.d>> jVar6) {
        this.module = iVar;
        this.databaseProvider = jVar;
        this.channelProvider = jVar2;
        this.gsonProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.documentSlugProvider = jVar5;
        this.documentChangeNotifierProvider = jVar6;
    }

    public static j a(i iVar, tk0.j<com.disney.wdpro.dash.couchbase.w> jVar, tk0.j<com.disney.wdpro.dash.couchbase.i> jVar2, tk0.j<Gson> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<String> jVar5, tk0.j<MagicAccessDynamicDataChangeNotifier<xq.d>> jVar6) {
        return new j(iVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static MagicAccessLocalizedDynamicDataDAO<xq.d> c(i iVar, com.disney.wdpro.dash.couchbase.w wVar, com.disney.wdpro.dash.couchbase.i iVar2, Gson gson, com.disney.wdpro.analytics.o oVar, String str, MagicAccessDynamicDataChangeNotifier<xq.d> magicAccessDynamicDataChangeNotifier) {
        return (MagicAccessLocalizedDynamicDataDAO) tk0.i.e(iVar.a(wVar, iVar2, gson, oVar, str, magicAccessDynamicDataChangeNotifier));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MagicAccessLocalizedDynamicDataDAO<xq.d> get() {
        return c(this.module, (com.disney.wdpro.dash.couchbase.w) this.databaseProvider.get(), (com.disney.wdpro.dash.couchbase.i) this.channelProvider.get(), (Gson) this.gsonProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (String) this.documentSlugProvider.get(), (MagicAccessDynamicDataChangeNotifier) this.documentChangeNotifierProvider.get());
    }
}
