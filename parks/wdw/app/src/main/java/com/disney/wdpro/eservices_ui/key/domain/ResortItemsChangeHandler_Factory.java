package com.disney.wdpro.eservices_ui.key.domain;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class ResortItemsChangeHandler_Factory implements e<ResortItemsChangeHandler> {
    private final j<AccessManager> accessManagerProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<Context> contextProvider;
    private final j<PreferencesUtils> preferencesUtilsProvider;

    private ResortItemsChangeHandler_Factory(j<Context> jVar, j<AccessManager> jVar2, j<PreferencesUtils> jVar3, j<AuthenticationManager> jVar4) {
        this.contextProvider = jVar;
        this.accessManagerProvider = jVar2;
        this.preferencesUtilsProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
    }

    public static ResortItemsChangeHandler_Factory create(j<Context> jVar, j<AccessManager> jVar2, j<PreferencesUtils> jVar3, j<AuthenticationManager> jVar4) {
        return new ResortItemsChangeHandler_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static ResortItemsChangeHandler newInstance(Context context, AccessManager accessManager, PreferencesUtils preferencesUtils, AuthenticationManager authenticationManager) {
        return new ResortItemsChangeHandler(context, accessManager, preferencesUtils, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortItemsChangeHandler m77get() {
        return newInstance((Context) this.contextProvider.get(), (AccessManager) this.accessManagerProvider.get(), (PreferencesUtils) this.preferencesUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
