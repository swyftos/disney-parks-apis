package com.disney.id.android.core.recovery;

import com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.telemetry.Telemetry;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class RecoveryHandler_Factory implements e<RecoveryHandler> {
    private final j<p0> defaultScopeProvider;
    private final j<RegisteredDeviceHolder> deviceHolderProvider;
    private final j<DeviceRegistrationHandler> deviceRegistrationHandlerProvider;
    private final j<RecaptchaProvider> recaptchaProvider;
    private final j<SessionProviderHolder> sessionProviderHolderProvider;
    private final j<SiteConfigController> siteConfigControllerProvider;
    private final j<SiteConfigHolder> siteConfigHolderProvider;
    private final j<Stumper> stumperProvider;
    private final j<Telemetry> telemetryProvider;

    private RecoveryHandler_Factory(j<Stumper> jVar, j<Telemetry> jVar2, j<SiteConfigController> jVar3, j<SiteConfigHolder> jVar4, j<RegisteredDeviceHolder> jVar5, j<DeviceRegistrationHandler> jVar6, j<RecaptchaProvider> jVar7, j<SessionProviderHolder> jVar8, j<p0> jVar9) {
        this.stumperProvider = jVar;
        this.telemetryProvider = jVar2;
        this.siteConfigControllerProvider = jVar3;
        this.siteConfigHolderProvider = jVar4;
        this.deviceHolderProvider = jVar5;
        this.deviceRegistrationHandlerProvider = jVar6;
        this.recaptchaProvider = jVar7;
        this.sessionProviderHolderProvider = jVar8;
        this.defaultScopeProvider = jVar9;
    }

    public static RecoveryHandler_Factory create(j<Stumper> jVar, j<Telemetry> jVar2, j<SiteConfigController> jVar3, j<SiteConfigHolder> jVar4, j<RegisteredDeviceHolder> jVar5, j<DeviceRegistrationHandler> jVar6, j<RecaptchaProvider> jVar7, j<SessionProviderHolder> jVar8, j<p0> jVar9) {
        return new RecoveryHandler_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static RecoveryHandler newInstance(Stumper stumper, Telemetry telemetry, SiteConfigController siteConfigController, SiteConfigHolder siteConfigHolder, RegisteredDeviceHolder registeredDeviceHolder, DeviceRegistrationHandler deviceRegistrationHandler, RecaptchaProvider recaptchaProvider, SessionProviderHolder sessionProviderHolder, p0 p0Var) {
        return new RecoveryHandler(stumper, telemetry, siteConfigController, siteConfigHolder, registeredDeviceHolder, deviceRegistrationHandler, recaptchaProvider, sessionProviderHolder, p0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecoveryHandler m127get() {
        return newInstance((Stumper) this.stumperProvider.get(), (Telemetry) this.telemetryProvider.get(), (SiteConfigController) this.siteConfigControllerProvider.get(), (SiteConfigHolder) this.siteConfigHolderProvider.get(), (RegisteredDeviceHolder) this.deviceHolderProvider.get(), (DeviceRegistrationHandler) this.deviceRegistrationHandlerProvider.get(), (RecaptchaProvider) this.recaptchaProvider.get(), (SessionProviderHolder) this.sessionProviderHolderProvider.get(), (p0) this.defaultScopeProvider.get());
    }
}
