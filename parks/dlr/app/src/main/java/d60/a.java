package d60;

import android.util.Pair;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ConfigurableURL;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import e60.NotificationPreferenceResponseBody;
import e60.NotificationSelectionsDTO;
import e60.NotificationSelectionsRequestBody;
import e60.NotificationSelectionsResponseBody;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 ¨\u0006!"}, d2 = {"Ld60/a;", "", "Lcom/disney/wdpro/httpclient/y;", "httpApiClient", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Ld60/c;", "mobileNotificationEnvironment", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/authentication/f;Ld60/c;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/settings/f;Lcom/disney/wdpro/commons/i18n/a;)V", "Lcom/disney/wdpro/httpclient/f0;", "Le60/d;", "a", "()Lcom/disney/wdpro/httpclient/f0;", "", "id", "", "enabled", "Le60/g;", "b", "(Ljava/lang/String;Z)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Ld60/c;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/commons/settings/f;", "Lcom/disney/wdpro/commons/i18n/a;", "ref-unify-messaging-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class a {

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final com.disney.wdpro.commons.i18n.a disneyLocale;

    @NotNull
    private final y httpApiClient;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final c mobileNotificationEnvironment;

    @NotNull
    private final com.disney.wdpro.commons.settings.f secretConfig;

    @Inject
    public a(@NotNull y yVar, @NotNull f fVar, @NotNull c cVar, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.settings.f fVar2, @NotNull com.disney.wdpro.commons.i18n.a aVar) {
        Intrinsics.checkNotNullParameter(yVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(cVar, "mobileNotificationEnvironment");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(fVar2, "secretConfig");
        Intrinsics.checkNotNullParameter(aVar, "disneyLocale");
        this.httpApiClient = yVar;
        this.authenticationManager = fVar;
        this.mobileNotificationEnvironment = cVar;
        this.liveConfigurations = liveConfigurations;
        this.secretConfig = fVar2;
        this.disneyLocale = aVar;
    }

    @NotNull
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
        f0<NotificationPreferenceResponseBody> f0VarI = y.a.d(this.httpApiClient.c(listServiceUrlGet.getURL(Intrinsics.areEqual("production", this.secretConfig.getSelectedEnvironment()), new Pair[]{new Pair(com.disney.wdpro.ref_unify_messaging.manager.a.SWID, this.authenticationManager.getUserSwid()), new Pair(com.disney.wdpro.ref_unify_messaging.manager.a.LIST_ID, listServiceId), new Pair(com.disney.wdpro.ref_unify_messaging.manager.a.LIST_SERVICE_HOST, this.mobileNotificationEnvironment.getMobileNotificationServiceBaseUrl())}), NotificationPreferenceResponseBody.class), (List) null, 1, (Object) null).m().u(com.disney.wdpro.ref_unify_messaging.manager.a.LOCALE, this.disneyLocale.d()).d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @NotNull
    public final f0<NotificationSelectionsResponseBody> b(@NotNull String id, boolean enabled) throws IOException {
        ConfigurableURL listServiceUrlPost;
        Intrinsics.checkNotNullParameter(id, "id");
        ExperienceInfo.PushNotificationsServiceConfig mobileNotificationServiceConfig = this.liveConfigurations.getMobileNotificationServiceConfig();
        if (mobileNotificationServiceConfig == null || (listServiceUrlPost = mobileNotificationServiceConfig.getListServiceUrlPost()) == null) {
            throw new IOException("listServiceUrlPost not defined");
        }
        f0<NotificationSelectionsResponseBody> f0VarI = y.a.d(this.httpApiClient.e(listServiceUrlPost.getURL(Intrinsics.areEqual("production", this.secretConfig.getSelectedEnvironment()), new Pair[]{new Pair(com.disney.wdpro.ref_unify_messaging.manager.a.LIST_SERVICE_HOST, this.mobileNotificationEnvironment.getMobileNotificationServiceBaseUrl()), new Pair(com.disney.wdpro.ref_unify_messaging.manager.a.SWID, this.authenticationManager.getUserSwid())}), NotificationSelectionsResponseBody.class), (List) null, 1, (Object) null).m().p(new NotificationSelectionsRequestBody(CollectionsKt.listOf(new NotificationSelectionsDTO(id, enabled)))).d().i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }
}
