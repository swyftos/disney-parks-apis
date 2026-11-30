package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facilityui.maps.provider.google.a0;
import com.disney.wdpro.facilityui.maps.provider.google.d0;
import com.disney.wdpro.facilityui.maps.provider.google.m0;
import com.disney.wdpro.facilityui.maps.provider.google.t0;
import com.disney.wdpro.facilityui.maps.provider.google.u0;
import com.disney.wdpro.facilityui.maps.provider.google.w0;
import com.disney.wdpro.facilityui.maps.provider.i;
import com.disney.wdpro.facilityui.maps.provider.j;
import com.disney.wdpro.park.domain.interactors.a;
import com.disney.wdpro.park.domain.interactors.b;
import com.disney.wdpro.park.domain.interactors.c;
import com.disney.wdpro.park.domain.interactors.f;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.park.tutorial.e;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q0;
import oo.d;
import org.jetbrains.annotations.NotNull;
import un.m;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 JI\u0010,\u001a\u00020+2\u0006\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0#2\u0006\u0010*\u001a\u00020\u001bH\u0007¢\u0006\u0004\b,\u0010-JI\u00100\u001a\u00020+2\u0006\u0010\"\u001a\u00020!2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020.0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020/0#2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0#2\u0006\u0010*\u001a\u00020\u001bH\u0007¢\u0006\u0004\b0\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/di/w;", "", "<init>", "()V", "Lcom/disney/wdpro/park/domain/interactors/c;", "updateGuestGoogleMapPreferenceInteractor", "Lz70/b;", "mapFeatureToggle", "Lcom/disney/wdpro/park/domain/interactors/b;", "a", "(Lcom/disney/wdpro/park/domain/interactors/c;Lz70/b;)Lcom/disney/wdpro/park/domain/interactors/b;", "Lun/m;", "preferencesApiClient", "Lu30/d;", "preferencesEnvironment", "Lcom/disney/wdpro/profile_ui/identity/IdentityClient;", "identityClient", "g", "(Lun/m;Lu30/d;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)Lcom/disney/wdpro/park/domain/interactors/c;", "Lcom/disney/wdpro/park/domain/interactors/e;", "h", "(Lun/m;Lz70/b;Lu30/d;Lcom/disney/wdpro/profile_ui/identity/IdentityClient;)Lcom/disney/wdpro/park/domain/interactors/e;", "Lno/b;", "f", "(Lz70/b;)Lno/b;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/facilityui/maps/provider/j;", "c", "(Lz70/b;Lcom/disney/wdpro/commons/config/LiveConfigurations;)Lcom/disney/wdpro/facilityui/maps/provider/j;", "Lcom/disney/wdpro/park/tutorial/e;", "b", "()Lcom/disney/wdpro/park/tutorial/e;", "Lcom/disney/wdpro/park/settings/u;", "secretConfig", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/facilityui/maps/provider/google/t0;", "googleMapProvider", "Lcom/disney/wdpro/facilityui/maps/provider/google/a0;", "fakeMapProvider", "Lcom/disney/wdpro/facilityui/maps/provider/e;", "genericMapUnavailableMapProvider", "mapStatus", "Lcom/disney/wdpro/facilityui/maps/provider/i;", "e", "(Lcom/disney/wdpro/park/settings/u;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lcom/disney/wdpro/facilityui/maps/provider/j;)Lcom/disney/wdpro/facilityui/maps/provider/i;", "Lcom/disney/wdpro/facilityui/maps/provider/google/m0;", "Lcom/disney/wdpro/facilityui/maps/provider/google/d0;", "d", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public final b a(@NotNull c updateGuestGoogleMapPreferenceInteractor, @NotNull z70.b mapFeatureToggle) {
        Intrinsics.checkNotNullParameter(updateGuestGoogleMapPreferenceInteractor, "updateGuestGoogleMapPreferenceInteractor");
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        return new a(updateGuestGoogleMapPreferenceInteractor, mapFeatureToggle);
    }

    @Singleton
    @NotNull
    public final e b() {
        return new t30.c();
    }

    @Singleton
    @NotNull
    public final j c(@NotNull z70.b mapFeatureToggle, @NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        return new w0(mapFeatureToggle, liveConfigurations);
    }

    @Named("genericDisneyMapProviderDelegate")
    @NotNull
    public final i d(@NotNull u secretConfig, @NotNull Provider<m0> googleMapProvider, @NotNull Provider<d0> fakeMapProvider, @NotNull Provider<com.disney.wdpro.facilityui.maps.provider.e> genericMapUnavailableMapProvider, @NotNull j mapStatus) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(googleMapProvider, "googleMapProvider");
        Intrinsics.checkNotNullParameter(fakeMapProvider, "fakeMapProvider");
        Intrinsics.checkNotNullParameter(genericMapUnavailableMapProvider, "genericMapUnavailableMapProvider");
        Intrinsics.checkNotNullParameter(mapStatus, "mapStatus");
        Provider provider = googleMapProvider;
        if (secretConfig.getLocationMock() != null) {
            provider = fakeMapProvider;
        }
        return new u0(provider, genericMapUnavailableMapProvider, mapStatus);
    }

    @Named("legacyDisneyMapProviderDelegate")
    @NotNull
    public final i e(@NotNull u secretConfig, @NotNull Provider<t0> googleMapProvider, @NotNull Provider<a0> fakeMapProvider, @NotNull Provider<com.disney.wdpro.facilityui.maps.provider.e> genericMapUnavailableMapProvider, @NotNull j mapStatus) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(googleMapProvider, "googleMapProvider");
        Intrinsics.checkNotNullParameter(fakeMapProvider, "fakeMapProvider");
        Intrinsics.checkNotNullParameter(genericMapUnavailableMapProvider, "genericMapUnavailableMapProvider");
        Intrinsics.checkNotNullParameter(mapStatus, "mapStatus");
        Provider provider = googleMapProvider;
        if (secretConfig.getLocationMock() != null) {
            provider = fakeMapProvider;
        }
        return new u0(provider, genericMapUnavailableMapProvider, mapStatus);
    }

    @Singleton
    @NotNull
    public final no.b f(@NotNull z70.b mapFeatureToggle) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        return new d(mapFeatureToggle);
    }

    @Singleton
    @NotNull
    public final c g(@NotNull m preferencesApiClient, @NotNull u30.d preferencesEnvironment, @NotNull IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(preferencesApiClient, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(preferencesEnvironment, "preferencesEnvironment");
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        return new com.disney.wdpro.park.domain.interactors.d(preferencesApiClient, preferencesEnvironment, identityClient, q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.b())));
    }

    @Singleton
    @NotNull
    public final com.disney.wdpro.park.domain.interactors.e h(@NotNull m preferencesApiClient, @NotNull z70.b mapFeatureToggle, @NotNull u30.d preferencesEnvironment, @NotNull IdentityClient identityClient) {
        Intrinsics.checkNotNullParameter(preferencesApiClient, "preferencesApiClient");
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(preferencesEnvironment, "preferencesEnvironment");
        Intrinsics.checkNotNullParameter(identityClient, "identityClient");
        return new f(preferencesApiClient, mapFeatureToggle, preferencesEnvironment, identityClient, q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.b())));
    }
}
