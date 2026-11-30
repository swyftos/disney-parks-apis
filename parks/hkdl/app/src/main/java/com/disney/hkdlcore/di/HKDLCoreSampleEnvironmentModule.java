package com.disney.hkdlcore.di;

import android.content.Context;
import ap.f;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.httpclient.EmptyAuthenticationListener;
import com.disney.hkdlcore.di.httpclient.SampleUserDataProvider;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.commons.settings.b;
import com.disney.wdpro.facility.model.FacilityEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticatorListener;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.u;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001KB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJS\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0007¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0007¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020-2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020(H\u0007¢\u0006\u0004\b.\u0010/J-\u00105\u001a\b\u0012\u0004\u0012\u000204032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\b2\u0006\u00102\u001a\u000201H\u0007¢\u0006\u0004\b5\u00106J\u001d\u00108\u001a\u0002042\f\u00107\u001a\b\u0012\u0004\u0012\u00020403H\u0007¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u000204H\u0007¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u0003\u001a\u000204H\u0007¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u0003\u001a\u000204H\u0007¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u0003\u001a\u000204H\u0007¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u0003\u001a\u000204H\u0007¢\u0006\u0004\bF\u0010GR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule$SelectedEnvironment;", "environment", "<init>", "(Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule$SelectedEnvironment;)V", "Lap/a;", "aesDecryptionHandler", "Lap/f;", "provideDecryptionHandler", "(Lap/a;)Lap/f;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "accountManager", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "authEnvironment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "apiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "authenticatorListener", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "userDataProvider", "Lcom/disney/wdpro/httpclient/a;", "authenticationAnalyticsHelper", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "provideAuthenticationManager", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;Lcom/disney/wdpro/httpclient/a;)Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "provideAuthenticationConfig", "()Lcom/disney/wdpro/httpclient/authentication/AuthConfig;", "provideAuthenticatorListener", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticatorListener;", "Lcom/disney/wdpro/httpclient/h;", "provideDecoder", "()Lcom/disney/wdpro/httpclient/h;", "provideUserDataProvider", "()Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", "Lkw/a;", "provideAkamaiManager", "()Lkw/a;", "decoder", "akamaiManager", "Lcom/disney/wdpro/httpclient/l;", "provideHttpApiClient", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/h;Lkw/a;)Lcom/disney/wdpro/httpclient/l;", "decryptionHandler", "Lcom/disney/hkdlcore/di/CoreEnvironmentInstanceCreator;", "coreEnvironmentInstanceCreator", "Lcom/disney/wdpro/commons/settings/b;", "Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;", "provideSettings", "(Landroid/content/Context;Lap/f;Lcom/disney/hkdlcore/di/CoreEnvironmentInstanceCreator;)Lcom/disney/wdpro/commons/settings/b;", "appSettings", "provideEnvironment", "(Lcom/disney/wdpro/commons/settings/b;)Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;", "provideAuthEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "Lcom/disney/wdpro/commons/j;", "provideCommonsEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lcom/disney/wdpro/commons/j;", "Lep/j;", "provideCouchBaseEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lep/j;", "Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "provideSampleFacilityEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lcom/disney/wdpro/facility/model/FacilityEnvironment;", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "provideHKDLCoreEnvironment", "(Lcom/disney/hkdlcore/di/HKDLCoreEnvironmentModel;)Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule$SelectedEnvironment;", "getEnvironment", "()Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule$SelectedEnvironment;", "SelectedEnvironment", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class HKDLCoreSampleEnvironmentModule {
    public static final int $stable = 0;
    private final SelectedEnvironment environment;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/hkdlcore/di/HKDLCoreSampleEnvironmentModule$SelectedEnvironment;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "latest", "stage", "production", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum SelectedEnvironment {
        latest,
        stage,
        production;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<SelectedEnvironment> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HKDLCoreSampleEnvironmentModule() {
        SelectedEnvironment selectedEnvironment = null;
        this(selectedEnvironment, 1, selectedEnvironment);
    }

    public final SelectedEnvironment getEnvironment() {
        return this.environment;
    }

    @Singleton
    public final kw.a provideAkamaiManager() {
        return new kw.a() { // from class: com.disney.hkdlcore.di.HKDLCoreSampleEnvironmentModule.provideAkamaiManager.1
            public String getTrafficProtectionHeaderData() {
                return C4Constants.LogDomain.DEFAULT;
            }

            public String getUserAgentHeaderData() {
                return C4Constants.LogDomain.DEFAULT;
            }

            public void initialize() {
            }
        };
    }

    @Singleton
    public final AuthEnvironment provideAuthEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final AuthConfig provideAuthenticationConfig() {
        return new AuthConfig.Builder().withGuestControllerVersion(AuthConfig.ProfileSecurityGuestController.VERSION_5).build();
    }

    @Singleton
    public final AuthenticationManager provideAuthenticationManager(Context context, DisneyAccountManager accountManager, AuthEnvironment authEnvironment, AuthenticationApiClient apiClient, AuthenticatorListener authenticatorListener, AuthenticationDataProvider authenticationDataProvider, UserDataProvider<?> userDataProvider, com.disney.wdpro.httpclient.a authenticationAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accountManager, "accountManager");
        Intrinsics.checkNotNullParameter(authEnvironment, "authEnvironment");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(authenticatorListener, "authenticatorListener");
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(userDataProvider, "userDataProvider");
        Intrinsics.checkNotNullParameter(authenticationAnalyticsHelper, "authenticationAnalyticsHelper");
        return new OAuthAuthenticationManager(context, accountManager, authEnvironment, apiClient, authenticatorListener, authenticationDataProvider, userDataProvider, authenticationAnalyticsHelper);
    }

    @Singleton
    public final AuthenticatorListener provideAuthenticatorListener() {
        return new EmptyAuthenticationListener();
    }

    @Singleton
    public final j provideCommonsEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final ep.j provideCouchBaseEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final h provideDecoder() {
        return new h.a(new i());
    }

    @Singleton
    public final f provideDecryptionHandler(ap.a aesDecryptionHandler) {
        Intrinsics.checkNotNullParameter(aesDecryptionHandler, "aesDecryptionHandler");
        return aesDecryptionHandler;
    }

    @Singleton
    public final HKDLCoreEnvironmentModel provideEnvironment(b<HKDLCoreEnvironmentModel> appSettings) {
        Intrinsics.checkNotNullParameter(appSettings, "appSettings");
        return (HKDLCoreEnvironmentModel) appSettings.e();
    }

    @Singleton
    public final HKDLCoreEnvironmentProvider provideHKDLCoreEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final l provideHttpApiClient(Context context, h decoder, kw.a akamaiManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(akamaiManager, "akamaiManager");
        return new l(new u(new e.a(context).h(true).f(true).e(true).a()), new l.b() { // from class: com.disney.hkdlcore.di.a
            public final List a() {
                return CollectionsKt.emptyList();
            }
        }, decoder, akamaiManager);
    }

    @Singleton
    public final FacilityEnvironment provideSampleFacilityEnvironment(HKDLCoreEnvironmentModel environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    public final b<HKDLCoreEnvironmentModel> provideSettings(Context context, f decryptionHandler, CoreEnvironmentInstanceCreator coreEnvironmentInstanceCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(decryptionHandler, "decryptionHandler");
        Intrinsics.checkNotNullParameter(coreEnvironmentInstanceCreator, "coreEnvironmentInstanceCreator");
        SecretConfig secretConfigF = new SecretConfig(context, (String) null, 2, (DefaultConstructorMarker) null).f();
        String strB = decryptionHandler.b("core_environments.bin");
        secretConfigF.w(this.environment.name());
        Intrinsics.checkNotNull(strB);
        return new b<>(context, secretConfigF, HKDLCoreEnvironmentModel.class, coreEnvironmentInstanceCreator, strB);
    }

    @Singleton
    public final UserDataProvider<?> provideUserDataProvider() {
        return new SampleUserDataProvider();
    }

    public HKDLCoreSampleEnvironmentModule(SelectedEnvironment selectedEnvironment) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "environment");
        this.environment = selectedEnvironment;
    }

    public /* synthetic */ HKDLCoreSampleEnvironmentModule(SelectedEnvironment selectedEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SelectedEnvironment.latest : selectedEnvironment);
    }
}
