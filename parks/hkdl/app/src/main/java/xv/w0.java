package xv;

import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_core.di.DpepCoreSubComponentProvider;
import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.locationservices.location_regions.di.DisneyLocationRegionsComponentProvider;
import com.disney.wdpro.ma.detail.ui.detail.di.MADetailUiSubcomponentProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lxv/w0;", "", "Lcom/disney/dpep_core/di/DpepCoreSubComponentProvider;", "Lcom/disney/wdpro/locationservices/location_regions/di/DisneyLocationRegionsComponentProvider;", "Ldp/e;", "Lpo/o;", "Lfs/a;", "Lcom/disney/wdpro/commons/b;", "Lcom/disney/wdpro/httpclient/b0;", "Lqm/g;", "Lyk/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/di/MADetailUiSubcomponentProvider;", "Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "getDpepCoreSubComponent", "()Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "dpepCoreSubComponent", "Lyk/d;", "b", "()Lyk/d;", "secretSettingsSubComponent", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface w0 extends DpepCoreSubComponentProvider, DisneyLocationRegionsComponentProvider, dp.e, po.o, fs.a, com.disney.wdpro.commons.b, com.disney.wdpro.httpclient.b0, qm.g, yk.c, MADetailUiSubcomponentProvider {

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"xv/w0$a", "Lcom/disney/dpep_core/di/DpepCoreSubComponent;", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "kotlin.jvm.PlatformType", "locationRepository", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "getLocationRepository", "()Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements DpepCoreSubComponent {
        private final DpepCoreLocationRepository locationRepository;
        private final RemoteConfiguration remoteConfiguration;

        a(w0 w0Var) {
            Intrinsics.checkNotNull(w0Var, "null cannot be cast to non-null type com.disney.wdpro.hkdl.di.HKDLComponent");
            v0 v0Var = (v0) w0Var;
            this.locationRepository = v0Var.i();
            this.remoteConfiguration = v0Var.getRemoteConfiguration();
        }

        public DpepCoreLocationRepository getLocationRepository() {
            return this.locationRepository;
        }

        public RemoteConfiguration getRemoteConfiguration() {
            return this.remoteConfiguration;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"xv/w0$b", "Lyk/d;", "Lyk/b;", "kotlin.jvm.PlatformType", "secretSettingsBridge", "Lyk/b;", "d", "()Lyk/b;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements yk.d {
        private final yk.b secretSettingsBridge;

        b(w0 w0Var) {
            Intrinsics.checkNotNull(w0Var, "null cannot be cast to non-null type com.disney.wdpro.hkdl.di.HKDLComponent");
            this.secretSettingsBridge = ((v0) w0Var).d();
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public yk.b getSecretSettingsBridge() {
            return this.secretSettingsBridge;
        }
    }

    default yk.d b() {
        return new b(this);
    }

    default DpepCoreSubComponent getDpepCoreSubComponent() {
        return new a(this);
    }
}
