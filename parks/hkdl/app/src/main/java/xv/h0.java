package xv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010$\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b$\u0010%JI\u0010(\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020&0\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020'0\u001c2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b(\u0010%¨\u0006)"}, d2 = {"Lxv/h0;", "", "<init>", "()V", "Lo80/b;", "mapFeatureToggle", "Lwt/j;", "mapStatus", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lst/b;", "f", "(Lo80/b;Lwt/j;Landroid/content/Context;)Lst/b;", "c", "(Lo80/b;)Lwt/j;", "La30/d;", "genericMapPrivacyPermissionHandler", "Ly10/a;", "a", "(Lo80/b;La30/d;)Ly10/a;", "Ljw/f;", "hkdlEnvironment", "Lpv/e0;", "hkdlStartUpEntities", "b", "(Ljw/f;Lpv/e0;)La30/d;", "Ly20/u;", "secretConfig", "Ljavax/inject/Provider;", "Lxt/g;", "fakeMapProvider", "Lxt/b;", "mapProvider", "Lwt/e;", "genericMapUnavailableMapProvider", "Lwt/i;", "e", "(Ly20/u;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Lwt/j;)Lwt/i;", "Lxt/j;", "Lxt/l;", "d", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h0 {
    @Singleton
    public final y10.a a(o80.b mapFeatureToggle, a30.d genericMapPrivacyPermissionHandler) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(genericMapPrivacyPermissionHandler, "genericMapPrivacyPermissionHandler");
        return new yv.a(mapFeatureToggle, genericMapPrivacyPermissionHandler);
    }

    @Singleton
    public final a30.d b(jw.f hkdlEnvironment, pv.e0 hkdlStartUpEntities) {
        Intrinsics.checkNotNullParameter(hkdlEnvironment, "hkdlEnvironment");
        Intrinsics.checkNotNullParameter(hkdlStartUpEntities, "hkdlStartUpEntities");
        return new yv.b(hkdlEnvironment, hkdlStartUpEntities);
    }

    @Singleton
    public final wt.j c(o80.b mapFeatureToggle) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        return new xt.e(mapFeatureToggle);
    }

    @Named("genericDisneyMapProviderDelegate")
    public final wt.i d(y20.u secretConfig, Provider<xt.j> mapProvider, Provider<xt.l> fakeMapProvider, Provider<wt.e> genericMapUnavailableMapProvider, wt.j mapStatus) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
        Intrinsics.checkNotNullParameter(fakeMapProvider, "fakeMapProvider");
        Intrinsics.checkNotNullParameter(genericMapUnavailableMapProvider, "genericMapUnavailableMapProvider");
        Intrinsics.checkNotNullParameter(mapStatus, "mapStatus");
        if (secretConfig.k() != null) {
            mapProvider = fakeMapProvider;
        }
        return new xt.c(mapProvider, genericMapUnavailableMapProvider, mapStatus);
    }

    @Named("legacyDisneyMapProviderDelegate")
    public final wt.i e(y20.u secretConfig, Provider<xt.g> fakeMapProvider, Provider<xt.b> mapProvider, Provider<wt.e> genericMapUnavailableMapProvider, wt.j mapStatus) {
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(fakeMapProvider, "fakeMapProvider");
        Intrinsics.checkNotNullParameter(mapProvider, "mapProvider");
        Intrinsics.checkNotNullParameter(genericMapUnavailableMapProvider, "genericMapUnavailableMapProvider");
        Intrinsics.checkNotNullParameter(mapStatus, "mapStatus");
        Provider<xt.b> provider = fakeMapProvider;
        if (secretConfig.k() == null) {
            provider = mapProvider;
        }
        return new xt.c(provider, genericMapUnavailableMapProvider, mapStatus);
    }

    @Singleton
    public final st.b f(o80.b mapFeatureToggle, wt.j mapStatus, Context context) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(mapStatus, "mapStatus");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new tt.d(mapFeatureToggle, context);
    }
}
