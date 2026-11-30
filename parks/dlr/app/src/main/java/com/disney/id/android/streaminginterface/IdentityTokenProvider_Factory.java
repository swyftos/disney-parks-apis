package com.disney.id.android.streaminginterface;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.TokenHolder;
import com.disney.id.android.core.utilities.ServerTimeHolder;
import com.disney.id.android.session.Session;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.Telemetry;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class IdentityTokenProvider_Factory implements tk0.e<IdentityTokenProvider> {
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<IdentityConfig> identityConfigProvider;
    private final j<LocalStorage> secureStorageProvider;
    private final j<ServerTimeHolder> serverTimeHolderProvider;
    private final j<Session> sessionProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<SWID> swidProvider;
    private final j<Telemetry> telemetryProvider;
    private final j<TokenHolder> tokenHolderProvider;

    private IdentityTokenProvider_Factory(j<IdentityConfig> jVar, j<Session> jVar2, j<Telemetry> jVar3, j<Stumper> jVar4, j<TokenHolder> jVar5, j<LocalStorage> jVar6, j<RegisteredDeviceHolder> jVar7, j<SiteConfigHolder> jVar8, j<SWID> jVar9, j<ServerTimeHolder> jVar10) {
        this.identityConfigProvider = jVar;
        this.sessionProvider = jVar2;
        this.telemetryProvider = jVar3;
        this.stumperProvider = jVar4;
        this.tokenHolderProvider = jVar5;
        this.secureStorageProvider = jVar6;
        this.deviceHolderProvider = jVar7;
        this.siteConfigHolderProvider = jVar8;
        this.swidProvider = jVar9;
        this.serverTimeHolderProvider = jVar10;
    }

    public static IdentityTokenProvider_Factory create(j<IdentityConfig> jVar, j<Session> jVar2, j<Telemetry> jVar3, j<Stumper> jVar4, j<TokenHolder> jVar5, j<LocalStorage> jVar6, j<RegisteredDeviceHolder> jVar7, j<SiteConfigHolder> jVar8, j<SWID> jVar9, j<ServerTimeHolder> jVar10) {
        return new IdentityTokenProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static IdentityTokenProvider newInstance(IdentityConfig identityConfig, Session session, Telemetry telemetry, Stumper stumper, TokenHolder tokenHolder, LocalStorage localStorage, RegisteredDeviceHolder registeredDeviceHolder, SiteConfigHolder siteConfigHolder, SWID swid, ServerTimeHolder serverTimeHolder) {
        return new IdentityTokenProvider(identityConfig, session, telemetry, stumper, tokenHolder, localStorage, registeredDeviceHolder, siteConfigHolder, swid, serverTimeHolder);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityTokenProvider m114get() {
        return newInstance((IdentityConfig) this.identityConfigProvider.get(), (Session) this.sessionProvider.get(), (Telemetry) this.telemetryProvider.get(), (Stumper) this.stumperProvider.get(), (TokenHolder) this.tokenHolderProvider.get(), (LocalStorage) this.secureStorageProvider.get(), (RegisteredDeviceHolder) this.deviceHolderProvider.get(), (SiteConfigHolder) this.siteConfigHolderProvider.get(), (SWID) this.swidProvider.get(), (ServerTimeHolder) this.serverTimeHolderProvider.get());
    }
}
