package com.disney.id.android.network.interceptors;

import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.guest.GuestHolder;
import com.disney.id.android.core.logging.Stumper;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class AuthorizationInterceptor_MembersInjector implements MembersInjector<AuthorizationInterceptor> {
    private final Provider<RegisteredDeviceHolder> deviceHolderProvider;
    private final Provider<GuestHolder> guestHolderProvider;
    private final Provider<Stumper> stumperProvider;

    private AuthorizationInterceptor_MembersInjector(Provider<GuestHolder> guestHolderProvider, Provider<Stumper> stumperProvider, Provider<RegisteredDeviceHolder> deviceHolderProvider) {
        this.guestHolderProvider = guestHolderProvider;
        this.stumperProvider = stumperProvider;
        this.deviceHolderProvider = deviceHolderProvider;
    }

    public static MembersInjector<AuthorizationInterceptor> create(Provider<GuestHolder> guestHolderProvider, Provider<Stumper> stumperProvider, Provider<RegisteredDeviceHolder> deviceHolderProvider) {
        return new AuthorizationInterceptor_MembersInjector(guestHolderProvider, stumperProvider, deviceHolderProvider);
    }

    public void injectMembers(AuthorizationInterceptor instance) {
        injectGuestHolder(instance, (GuestHolder) this.guestHolderProvider.get());
        injectStumper(instance, (Stumper) this.stumperProvider.get());
        injectDeviceHolder(instance, (RegisteredDeviceHolder) this.deviceHolderProvider.get());
    }

    public static void injectGuestHolder(AuthorizationInterceptor instance, GuestHolder guestHolder) {
        instance.guestHolder = guestHolder;
    }

    public static void injectStumper(AuthorizationInterceptor instance, Stumper stumper) {
        instance.stumper = stumper;
    }

    public static void injectDeviceHolder(AuthorizationInterceptor instance, RegisteredDeviceHolder deviceHolder) {
        instance.deviceHolder = deviceHolder;
    }
}
