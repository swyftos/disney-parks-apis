package com.disney.wdpro.eservices_ui.folio.utils;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioAccessibilityUtils_Factory implements e<FolioAccessibilityUtils> {
    private final j<Context> contextProvider;

    private FolioAccessibilityUtils_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static FolioAccessibilityUtils_Factory create(j<Context> jVar) {
        return new FolioAccessibilityUtils_Factory(jVar);
    }

    public static FolioAccessibilityUtils newInstance(Context context) {
        return new FolioAccessibilityUtils(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAccessibilityUtils m50get() {
        return newInstance((Context) this.contextProvider.get());
    }
}
