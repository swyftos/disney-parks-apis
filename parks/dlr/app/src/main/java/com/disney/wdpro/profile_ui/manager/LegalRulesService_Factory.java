package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LegalRulesService_Factory implements tk0.e<LegalRulesService> {
    private final j<Context> contextProvider;

    private LegalRulesService_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static LegalRulesService_Factory create(j<Context> jVar) {
        return new LegalRulesService_Factory(jVar);
    }

    public static LegalRulesService newInstance(Context context) {
        return new LegalRulesService(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LegalRulesService m533get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
