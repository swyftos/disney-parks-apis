package t60;

import android.util.Pair;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.facility.model.ConfigurableURL;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import u60.NotificationPreferenceResponseBody;
import u60.NotificationSelectionsDTO;
import u60.NotificationSelectionsRequestBody;
import u60.NotificationSelectionsResponseBody;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006!"}, d2 = {"Lt60/a;", "", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lt60/c;", "mobileNotificationEnvironment", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "secretConfig", "Lso/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lt60/c;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/settings/SecretConfig;Lso/a;)V", "Lcom/disney/wdpro/httpclient/f0;", "Lu60/c;", "a", "()Lcom/disney/wdpro/httpclient/f0;", "", "id", "", "enabled", "Lu60/f;", "b", "(Ljava/lang/String;Z)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lt60/c;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "Lso/a;", "ref-unify-messaging-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final AuthenticationManager authenticationManager;
    private final so.a disneyLocale;
    private final y httpApiClient;
    private final LiveConfigurations liveConfigurations;
    private final c mobileNotificationEnvironment;
    private final SecretConfig secretConfig;

    @Inject
    public a(y yVar, AuthenticationManager authenticationManager, c cVar, LiveConfigurations liveConfigurations, SecretConfig secretConfig, so.a aVar) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(cVar, "mobileNotificationEnvironment");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.httpApiClient = yVar;
        this.authenticationManager = authenticationManager;
        this.mobileNotificationEnvironment = cVar;
        this.liveConfigurations = liveConfigurations;
        this.secretConfig = secretConfig;
        this.disneyLocale = aVar;
    }

    public final f0<NotificationPreferenceResponseBody> a() throws IOException {
        String listServiceId;
        ConfigurableURL listServiceUrlGet;
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (mobileNotificationServiceConfig == null || (listServiceId = mobileNotificationServiceConfig.getListServiceId()) == null) {
            throw new IOException("listServiceId not defined");
        }
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig2 = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (mobileNotificationServiceConfig2 == null || (listServiceUrlGet = mobileNotificationServiceConfig2.getListServiceUrlGet()) == null) {
            throw new IOException("listServiceUrlGet not defined");
        }
        f0<NotificationPreferenceResponseBody> f0VarI = y.a.d(this.httpApiClient.c(listServiceUrlGet.getURL(Intrinsics.areEqual("production", this.secretConfig.m()), new Pair[]{new Pair("{swid}", this.authenticationManager.getUserSwid()), new Pair("{listServiceId}", listServiceId), new Pair("{listServiceHost}", this.mobileNotificationEnvironment.g())}), NotificationPreferenceResponseBody.class), (List) null, 1, (Object) null).m().u("locale", this.disneyLocale.d()).d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    public final f0<NotificationSelectionsResponseBody> b(String id, boolean enabled) throws IOException {
        ConfigurableURL listServiceUrlPost;
        Intrinsics.checkNotNullParameter(id, "id");
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (mobileNotificationServiceConfig == null || (listServiceUrlPost = mobileNotificationServiceConfig.getListServiceUrlPost()) == null) {
            throw new IOException("listServiceUrlPost not defined");
        }
        f0<NotificationSelectionsResponseBody> f0VarI = y.a.d(this.httpApiClient.e(listServiceUrlPost.getURL(Intrinsics.areEqual("production", this.secretConfig.m()), new Pair[]{new Pair("{listServiceHost}", this.mobileNotificationEnvironment.g()), new Pair("{swid}", this.authenticationManager.getUserSwid())}), NotificationSelectionsResponseBody.class), (List) null, 1, (Object) null).m().p(new NotificationSelectionsRequestBody(CollectionsKt.listOf(new NotificationSelectionsDTO(id, enabled)))).d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
