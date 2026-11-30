package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import com.disney.wdpro.facilityui.business.u;
import java.util.List;
import ro.z;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class d implements tk0.e<c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final tk0.j<u> facilityLocationRuleProvider;
    private final tk0.j<List<z>> themeParksProvider;

    private d(tk0.j<u> jVar, tk0.j<List<z>> jVar2, tk0.j<Context> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4) {
        this.facilityLocationRuleProvider = jVar;
        this.themeParksProvider = jVar2;
        this.contextProvider = jVar3;
        this.facilityDetailNavigationProvider = jVar4;
    }

    public static d a(tk0.j<u> jVar, tk0.j<List<z>> jVar2, tk0.j<Context> jVar3, tk0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(u uVar, List<z> list, Context context, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        return new c(uVar, list, context, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((u) this.facilityLocationRuleProvider.get(), (List) this.themeParksProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailNavigationProvider.get());
    }
}
