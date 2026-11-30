package com.disney.wdpro.eservices_ui.folio.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class FolioNewRelicUtils_Factory implements e<FolioNewRelicUtils> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AuthenticationManager> authManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;

    private FolioNewRelicUtils_Factory(j<AuthenticationManager> jVar, j<AccessManager> jVar2, j<o> jVar3, j<DateTimeUtils> jVar4) {
        this.authManagerProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
        this.dateTimeUtilsProvider = jVar4;
    }

    public static FolioNewRelicUtils_Factory create(j<AuthenticationManager> jVar, j<AccessManager> jVar2, j<o> jVar3, j<DateTimeUtils> jVar4) {
        return new FolioNewRelicUtils_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static FolioNewRelicUtils newInstance(AuthenticationManager authenticationManager, AccessManager accessManager, o oVar, DateTimeUtils dateTimeUtils) {
        return new FolioNewRelicUtils(authenticationManager, accessManager, oVar, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioNewRelicUtils m52get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (AccessManager) this.accessManagerProvider.get(), (o) this.crashHelperProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
