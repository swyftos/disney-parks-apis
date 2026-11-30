package com.disney.wdpro.facilityui.datasources.mappers;

import android.content.Context;
import com.disney.wdpro.facilityui.business.u;
import gp.a0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> facilityDetailNavigationProvider;
    private final jm0.j<u> facilityLocationRuleProvider;
    private final jm0.j<List<a0>> themeParksProvider;

    private d(jm0.j<u> jVar, jm0.j<List<a0>> jVar2, jm0.j<Context> jVar3, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4) {
        this.facilityLocationRuleProvider = jVar;
        this.themeParksProvider = jVar2;
        this.contextProvider = jVar3;
        this.facilityDetailNavigationProvider = jVar4;
    }

    public static d a(jm0.j<u> jVar, jm0.j<List<a0>> jVar2, jm0.j<Context> jVar3, jm0.j<com.disney.wdpro.facilityui.fragments.finder.d> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(u uVar, List<a0> list, Context context, com.disney.wdpro.facilityui.fragments.finder.d dVar) {
        return new c(uVar, list, context, dVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((u) this.facilityLocationRuleProvider.get(), (List) this.themeParksProvider.get(), (Context) this.contextProvider.get(), (com.disney.wdpro.facilityui.fragments.finder.d) this.facilityDetailNavigationProvider.get());
    }
}
