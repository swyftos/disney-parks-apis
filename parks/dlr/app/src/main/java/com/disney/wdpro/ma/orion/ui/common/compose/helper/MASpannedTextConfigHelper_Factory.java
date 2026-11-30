package com.disney.wdpro.ma.orion.ui.common.compose.helper;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MASpannedTextConfigHelper_Factory implements e<MASpannedTextConfigHelper> {
    private final j<MATextStyleConfig> defaultConfigProvider;

    private MASpannedTextConfigHelper_Factory(j<MATextStyleConfig> jVar) {
        this.defaultConfigProvider = jVar;
    }

    public static MASpannedTextConfigHelper_Factory create(j<MATextStyleConfig> jVar) {
        return new MASpannedTextConfigHelper_Factory(jVar);
    }

    public static MASpannedTextConfigHelper newInstance(MATextStyleConfig mATextStyleConfig) {
        return new MASpannedTextConfigHelper(mATextStyleConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MASpannedTextConfigHelper m47get() {
        return newInstance((MATextStyleConfig) this.defaultConfigProvider.get());
    }
}
