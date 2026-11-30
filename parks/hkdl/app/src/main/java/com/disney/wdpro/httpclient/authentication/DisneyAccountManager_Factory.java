package com.disney.wdpro.httpclient.authentication;

import android.content.Context;
import com.disney.wdpro.httpclient.a;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class DisneyAccountManager_Factory implements e<DisneyAccountManager> {
    private final j<AuthConfig> authConfigProvider;
    private final j<a> authenticationAnalyticsHelperProvider;
    private final j<AuthenticatorListener> authenticatorListenerProvider;
    private final j<Context> contextProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private DisneyAccountManager_Factory(j<Context> jVar, j<AuthConfig> jVar2, j<AuthenticatorListener> jVar3, j<a> jVar4, j<UserDataStorage> jVar5) {
        this.contextProvider = jVar;
        this.authConfigProvider = jVar2;
        this.authenticatorListenerProvider = jVar3;
        this.authenticationAnalyticsHelperProvider = jVar4;
        this.userDataStorageProvider = jVar5;
    }

    public static DisneyAccountManager_Factory create(j<Context> jVar, j<AuthConfig> jVar2, j<AuthenticatorListener> jVar3, j<a> jVar4, j<UserDataStorage> jVar5) {
        return new DisneyAccountManager_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DisneyAccountManager newInstance(Context context, AuthConfig authConfig, AuthenticatorListener authenticatorListener, a aVar, UserDataStorage userDataStorage) {
        return new DisneyAccountManager(context, authConfig, authenticatorListener, aVar, userDataStorage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyAccountManager m273get() {
        return newInstance((Context) this.contextProvider.get(), (AuthConfig) this.authConfigProvider.get(), (AuthenticatorListener) this.authenticatorListenerProvider.get(), (a) this.authenticationAnalyticsHelperProvider.get(), (UserDataStorage) this.userDataStorageProvider.get());
    }
}
