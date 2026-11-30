package xv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.AvatarEntries;
import com.disney.wdpro.ma.das.api.DasApi;
import com.disney.wdpro.ma.das.api.DasApiImpl;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasCmsChannel;
import com.disney.wdpro.ma.das.cms.dynamicdata.di.DasDatabase;
import com.disney.wdpro.ma.das.services.di.DasDestinationGuestAuth;
import com.disney.wdpro.ma.das.services.di.DasGuestAuth;
import com.disney.wdpro.ma.das.services.environments.FdsEnvironment;
import com.disney.wdpro.ma.services.di.AuthInterceptorProvider;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;
import com.disney.wdpro.support.dashboard.CardSource;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u001b2\b\b\u0001\u0010\u001a\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lxv/x0;", "", "<init>", "()V", "Lep/w;", "finderDB", "g", "(Lep/w;)Lep/w;", "Lep/i;", "a", "()Lep/i;", "Ljw/f;", "environment", "Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "h", "(Ljw/f;)Lcom/disney/wdpro/ma/das/services/environments/FdsEnvironment;", "Lcom/disney/wdpro/ma/das/api/DasApiImpl;", "dasApiImpl", "Lcom/disney/wdpro/ma/das/api/DasApi;", "f", "(Lcom/disney/wdpro/ma/das/api/DasApiImpl;)Lcom/disney/wdpro/ma/das/api/DasApi;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lnx/b;", "i", "(Landroid/content/Context;)Lnx/b;", "guestSwidProvider", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "d", "(Lnx/b;)Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "Lov/a;", "e", "()Lov/a;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "impl", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "j", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;)Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lvv/e;", "Ll10/a$a;", "c", "(Lvv/e;)Ll10/a$a;", "Ll10/b;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE, "Lcom/disney/wdpro/support/dashboard/CardSource;", "b", "(Ll10/b;)Lcom/disney/wdpro/support/dashboard/CardSource;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class x0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"xv/x0$a", "Lcom/disney/wdpro/ma/services/di/AuthInterceptorProvider;", "Lcom/disney/wdpro/httpclient/w;", "getInterceptor", "()Lcom/disney/wdpro/httpclient/w;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements AuthInterceptorProvider {
        final /* synthetic */ com.disney.wdpro.httpclient.w $interceptor;

        a(com.disney.wdpro.httpclient.w wVar) {
            this.$interceptor = wVar;
        }

        /* JADX INFO: renamed from: getInterceptor, reason: from getter */
        public com.disney.wdpro.httpclient.w get$interceptor() {
            return this.$interceptor;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"xv/x0$b", "Lov/a;", "Lcom/disney/wdpro/facility/model/Avatar$AvatarMedia;", "media", "Lcom/disney/wdpro/facility/model/AvatarEntries;", "a", "(Lcom/disney/wdpro/facility/model/Avatar$AvatarMedia;)Lcom/disney/wdpro/facility/model/AvatarEntries;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ov.a {
        b() {
        }

        @Override // ov.a
        public AvatarEntries a(Avatar.AvatarMedia media) {
            Intrinsics.checkNotNullParameter(media, "media");
            return new AvatarEntries(CollectionsKt.emptyList());
        }
    }

    @DasCmsChannel
    @Singleton
    public final ln0.i a() {
        return jw.e.MAGIC_ACCESS;
    }

    @Named("DashboardSources")
    public final CardSource b(l10.b source) {
        Intrinsics.checkNotNullParameter(source, OneIDTrackerEvent.EVENT_PARAM_REPORTING_SOURCE);
        return source;
    }

    @Singleton
    public final l10.a.a c(vv.e impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    public final AuthInterceptorProvider d(@DasGuestAuth nx.b guestSwidProvider) {
        Intrinsics.checkNotNullParameter(guestSwidProvider, "guestSwidProvider");
        return new a(new tv.b(guestSwidProvider));
    }

    @Singleton
    public final ov.a e() {
        return new b();
    }

    @Singleton
    public final DasApi f(DasApiImpl dasApiImpl) {
        Intrinsics.checkNotNullParameter(dasApiImpl, "dasApiImpl");
        return dasApiImpl;
    }

    @Singleton
    @DasDatabase
    public final ln0.w g(@Named("finderDB") ln0.w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        return finderDB;
    }

    @Singleton
    public final FdsEnvironment h(jw.f environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment;
    }

    @Singleton
    @DasDestinationGuestAuth
    public final nx.b i(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new tv.a(context);
    }

    @Singleton
    public final MAFacilityRepository j(MAFacilityRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
