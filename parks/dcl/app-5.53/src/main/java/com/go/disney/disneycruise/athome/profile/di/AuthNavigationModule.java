package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.profile.AtHomeNavigationListener;
import com.go.disney.disneycruise.athome.profile.DclCrashHelper;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.AuthenticatorHandler;
import com.go.disney.disneycruise.athome.profile.httpclient.authentication.ProfileAuthenticationManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import dagger.Binds;
import dagger.Module;
import dagger.Reusable;
import javax.inject.Singleton;
import kotlin.Metadata;

/* JADX INFO: compiled from: AuthNavigationModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/athome/profile/di/AuthNavigationModule;", "", "provideCrashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "crashHelper", "Lcom/go/disney/disneycruise/athome/profile/DclCrashHelper;", "provideAuthenticatorHandler", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "authenticatorHandler", "Lcom/go/disney/disneycruise/athome/profile/httpclient/authentication/AuthenticatorHandler;", "provideAuthenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/go/disney/disneycruise/athome/profile/httpclient/authentication/ProfileAuthenticationManager;", "providesNavigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/athome/profile/AtHomeNavigationListener;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public interface AuthNavigationModule {
    @Singleton
    @Binds
    AuthenticationManager provideAuthenticationManager(ProfileAuthenticationManager authenticationManager);

    @Binds
    AuthenticatorListener provideAuthenticatorHandler(AuthenticatorHandler authenticatorHandler);

    @Binds
    CrashHelper provideCrashHelper(DclCrashHelper crashHelper);

    @Reusable
    @Binds
    Navigator.NavigationListener providesNavigationListener(AtHomeNavigationListener listener);
}
