package com.disney.wdpro.eservices_ui.key.oauth;

import com.assaabloy.mobilekeys.api.MobileKeys;
import com.disney.wdpro.eservices_ui.key.utils.KeyNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes37.dex */
public final class OAuthKeyListener_Factory implements e<OAuthKeyListener> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileKeys> mobileKeysProvider;
    private final j<KeyNewRelicUtils> newRelicUtilsProvider;
    private final j<PreferencesUtils> preferencesUtilsProvider;

    private OAuthKeyListener_Factory(j<MobileKeys> jVar, j<PreferencesUtils> jVar2, j<AuthenticationManager> jVar3, j<KeyNewRelicUtils> jVar4) {
        this.mobileKeysProvider = jVar;
        this.preferencesUtilsProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.newRelicUtilsProvider = jVar4;
    }

    public static OAuthKeyListener_Factory create(j<MobileKeys> jVar, j<PreferencesUtils> jVar2, j<AuthenticationManager> jVar3, j<KeyNewRelicUtils> jVar4) {
        return new OAuthKeyListener_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OAuthKeyListener newInstance(MobileKeys mobileKeys, PreferencesUtils preferencesUtils, AuthenticationManager authenticationManager, KeyNewRelicUtils keyNewRelicUtils) {
        return new OAuthKeyListener(mobileKeys, preferencesUtils, authenticationManager, keyNewRelicUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OAuthKeyListener m88get() {
        return newInstance((MobileKeys) this.mobileKeysProvider.get(), (PreferencesUtils) this.preferencesUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (KeyNewRelicUtils) this.newRelicUtilsProvider.get());
    }
}
