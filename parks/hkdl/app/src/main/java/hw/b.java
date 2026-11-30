package hw;

import android.content.Context;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.model.HKDLAvatar;
import com.disney.hkdlprofile.model.HKDLUserProfile;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationDataProvider;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager;
import com.disney.wdpro.service.authentication.UserMinimumProfileProvider;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.Media;
import com.disney.wdpro.service.model.UserMinimumProfile;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00028\u0000\"\n\b\u0000\u0010\u0017*\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lhw/b;", "Lcom/disney/wdpro/httpclient/authentication/OAuthAuthenticationManager;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;", "disneyAccountManager", "Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;", "environment", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;", "authApiClient", "Lg20/a;", "authListener", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "authenticationDataProvider", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hKDLProfileConfiguration", "Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;", "userMinimumProfileProvider", "Lcom/disney/wdpro/httpclient/a;", "authAnalyticsHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/httpclient/authentication/DisneyAccountManager;Lcom/disney/wdpro/httpclient/authentication/AuthEnvironment;Lcom/disney/wdpro/httpclient/authentication/AuthenticationApiClient;Lg20/a;Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;Lcom/disney/hkdlprofile/HKDLProfileConfiguration;Lcom/disney/wdpro/service/authentication/UserMinimumProfileProvider;Lcom/disney/wdpro/httpclient/a;)V", "", "T", "getUserData", "()Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationDataProvider;", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "", "isUserAuthenticated", "()Z", "", "getUserSwid", "()Ljava/lang/String;", "userSwid", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends OAuthAuthenticationManager {
    private final AuthenticationDataProvider authenticationDataProvider;
    private final Context context;
    private final HKDLProfileConfiguration hKDLProfileConfiguration;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, DisneyAccountManager disneyAccountManager, AuthEnvironment authEnvironment, AuthenticationApiClient authenticationApiClient, g20.a aVar, AuthenticationDataProvider authenticationDataProvider, HKDLProfileConfiguration hKDLProfileConfiguration, UserMinimumProfileProvider userMinimumProfileProvider, com.disney.wdpro.httpclient.a aVar2) {
        super(context, disneyAccountManager, authEnvironment, authenticationApiClient, aVar, authenticationDataProvider, userMinimumProfileProvider, aVar2);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(disneyAccountManager, "disneyAccountManager");
        Intrinsics.checkNotNullParameter(authEnvironment, "environment");
        Intrinsics.checkNotNullParameter(authenticationApiClient, "authApiClient");
        Intrinsics.checkNotNullParameter(aVar, "authListener");
        Intrinsics.checkNotNullParameter(authenticationDataProvider, "authenticationDataProvider");
        Intrinsics.checkNotNullParameter(hKDLProfileConfiguration, "hKDLProfileConfiguration");
        Intrinsics.checkNotNullParameter(userMinimumProfileProvider, "userMinimumProfileProvider");
        Intrinsics.checkNotNullParameter(aVar2, "authAnalyticsHelper");
        this.context = context;
        this.authenticationDataProvider = authenticationDataProvider;
        this.hKDLProfileConfiguration = hKDLProfileConfiguration;
    }

    @Override // com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager, com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public <T> T getUserData() {
        HKDLAvatar hKDLAvatar = this.hKDLProfileConfiguration.getHkdllProfileServiceProvider().getHKDLAvatar(this.context);
        HKDLUserProfile hKDLUserProfile = this.hKDLProfileConfiguration.getHkdllProfileServiceProvider().getHKDLUserProfile(this.context);
        HashMap map = new HashMap();
        map.put(Avatar.AvatarMedia.CHARACTER_EXTRA_SMALL.getKey(), new Media(hKDLAvatar.getCharacterSmall()));
        map.put(Avatar.AvatarMedia.CHARACTER_BANNER_MOBILE.getKey(), new Media(hKDLAvatar.getCharacterBannerMobile()));
        return (T) new UserMinimumProfile.Builder().avatar(new Avatar(hKDLUserProfile.getAvatar(), hKDLUserProfile.getAvatar(), map)).swid(hKDLUserProfile.getSwid()).firstName(hKDLUserProfile.getFirstname()).lastName(hKDLUserProfile.getLastname()).build();
    }

    @Override // com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager, com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public String getUserSwid() {
        return this.authenticationDataProvider.provideUserSwid();
    }

    @Override // com.disney.wdpro.httpclient.authentication.OAuthAuthenticationManager, com.disney.wdpro.httpclient.authentication.AuthenticationManager
    public boolean isUserAuthenticated() {
        return this.authenticationDataProvider.isUserLoggedIn();
    }
}
