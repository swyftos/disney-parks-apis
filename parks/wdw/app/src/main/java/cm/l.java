package cm;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.deeplink.c0;
import com.disney.wdpro.midichlorian.ProxyFactory;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0019H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020#H\u0007¢\u0006\u0004\b(\u0010)J'\u0010/\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00106\u001a\u0002052\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0017¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020:2\u0006\u00109\u001a\u0002082\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=H\u0017¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcm/l;", "", "<init>", "()V", "Lcom/disney/wdpro/async_messaging/salesforce/repository/n;", "salesForceRepository", "Lgm/a;", "a", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/n;)Lgm/a;", "Lcom/disney/wdpro/async_messaging/salesforce/n;", "salesForcePushRegistration", "Lcom/disney/wdpro/support/badging/x;", "k", "(Lcom/disney/wdpro/async_messaging/salesforce/n;)Lcom/disney/wdpro/support/badging/x;", "Lcom/disney/wdpro/async_messaging/salesforce/k;", "salesForceFirebaseDelegate", "Lfm/c;", "d", "(Lcom/disney/wdpro/async_messaging/salesforce/k;)Lfm/c;", "Lbm/a;", "g", "(Lcom/disney/wdpro/async_messaging/salesforce/repository/n;)Lbm/a;", "Ldm/a;", "b", "()Ldm/a;", "Lem/c;", "e", "()Lem/c;", "Landroid/content/Context;", "context", "Lem/d;", "j", "(Landroid/content/Context;)Lem/d;", "dynamicChatActivity", "intentFactory", "Ldm/f;", "l", "(Ldm/a;Lcom/disney/wdpro/async_messaging/salesforce/repository/n;Lem/c;)Ldm/f;", "dynamicPushNav", "Ldm/g;", "c", "(Ldm/f;)Ldm/g;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/deeplink/c0;", "i", "(Landroid/content/Context;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/commons/deeplink/c0;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/async_messaging/auth/b;", "jsonWebTokenManagerImpl", "Lcom/disney/wdpro/async_messaging/auth/a;", "f", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/async_messaging/auth/b;)Lcom/disney/wdpro/async_messaging/auth/a;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/async_messaging/analytics/d;", "h", "(Lcom/disney/wdpro/analytics/k;Landroid/content/Context;)Lcom/disney/wdpro/async_messaging/analytics/d;", "Lcom/disney/wdpro/async_messaging/salesforce/s;", "salesForceViewModel", "Landroidx/lifecycle/r1;", "m", "(Lcom/disney/wdpro/async_messaging/salesforce/s;)Landroidx/lifecycle/r1;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class l {
    public static final int $stable = 0;

    @Singleton
    @NotNull
    public gm.a a(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.n salesForceRepository) {
        Intrinsics.checkNotNullParameter(salesForceRepository, "salesForceRepository");
        return new dm.h(salesForceRepository);
    }

    @Singleton
    @NotNull
    public final dm.a b() {
        return new dm.a();
    }

    @Singleton
    @NotNull
    public final dm.g c(@NotNull dm.f dynamicPushNav) {
        Intrinsics.checkNotNullParameter(dynamicPushNav, "dynamicPushNav");
        return dynamicPushNav;
    }

    @Singleton
    @NotNull
    public fm.c d(@NotNull com.disney.wdpro.async_messaging.salesforce.k salesForceFirebaseDelegate) {
        Intrinsics.checkNotNullParameter(salesForceFirebaseDelegate, "salesForceFirebaseDelegate");
        return new dm.d(salesForceFirebaseDelegate);
    }

    @Singleton
    @NotNull
    public final em.c e() {
        return new em.a();
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.async_messaging.auth.a f(@NotNull ProxyFactory proxyFactory, @NotNull com.disney.wdpro.async_messaging.auth.b jsonWebTokenManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(jsonWebTokenManagerImpl, "jsonWebTokenManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(jsonWebTokenManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (com.disney.wdpro.async_messaging.auth.a) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final bm.a g(@NotNull com.disney.wdpro.async_messaging.salesforce.repository.n salesForceRepository) {
        Intrinsics.checkNotNullParameter(salesForceRepository, "salesForceRepository");
        return new dm.e(salesForceRepository);
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.async_messaging.analytics.d h(@NotNull com.disney.wdpro.analytics.k analyticsHelper, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        return new com.disney.wdpro.async_messaging.analytics.d(analyticsHelper, context);
    }

    @Singleton
    @NotNull
    public final c0 i(@NotNull Context context, @NotNull LiveConfigurations liveConfigurations, @NotNull com.disney.wdpro.commons.utils.a appVersionUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        return new dm.c(context, liveConfigurations, appVersionUtils);
    }

    @Singleton
    @NotNull
    public final em.d j(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new em.b(context);
    }

    @Singleton
    @NotNull
    public com.disney.wdpro.support.badging.x k(@NotNull com.disney.wdpro.async_messaging.salesforce.n salesForcePushRegistration) {
        Intrinsics.checkNotNullParameter(salesForcePushRegistration, "salesForcePushRegistration");
        return new dm.i(salesForcePushRegistration);
    }

    @Singleton
    @NotNull
    public final dm.f l(@NotNull dm.a dynamicChatActivity, @NotNull com.disney.wdpro.async_messaging.salesforce.repository.n salesForceRepository, @NotNull em.c intentFactory) {
        Intrinsics.checkNotNullParameter(dynamicChatActivity, "dynamicChatActivity");
        Intrinsics.checkNotNullParameter(salesForceRepository, "salesForceRepository");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        return new dm.f(dynamicChatActivity, salesForceRepository, intentFactory);
    }

    @Named("view_models")
    @NotNull
    public r1 m(@NotNull com.disney.wdpro.async_messaging.salesforce.s salesForceViewModel) {
        Intrinsics.checkNotNullParameter(salesForceViewModel, "salesForceViewModel");
        return salesForceViewModel;
    }
}
