package s70;

import androidx.lifecycle.r1;
import c30.e;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.fragments.j2;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o80.b;
import y10.a;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw10/a0;", "", "<init>", "()V", "Lo80/b;", "mapFeatureToggle", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Ly10/a;", "enableMapPrivacyPermissionInteractor", "Landroidx/lifecycle/r1;", "a", "(Lo80/b;Lcom/disney/wdpro/commons/config/LiveConfigurations;Ly10/a;)Landroidx/lifecycle/r1;", "Lt10/a;", "aboutRepository", "b", "(Lt10/a;)Landroidx/lifecycle/r1;", "Ly20/u;", "parkLibSecretConfig", "c", "(Ly20/u;)Landroidx/lifecycle/r1;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class a0 {
    @Named("view_models")
    public final r1 a(b mapFeatureToggle, LiveConfigurations liveConfigurations, a enableMapPrivacyPermissionInteractor) {
        Intrinsics.checkNotNullParameter(mapFeatureToggle, "mapFeatureToggle");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(enableMapPrivacyPermissionInteractor, "enableMapPrivacyPermissionInteractor");
        return new e(mapFeatureToggle, liveConfigurations, enableMapPrivacyPermissionInteractor);
    }

    @Named("view_models")
    public final r1 b(p001t10.a aboutRepository) {
        Intrinsics.checkNotNullParameter(aboutRepository, "aboutRepository");
        return new j2(aboutRepository);
    }

    @Named("view_models")
    public final r1 c(u parkLibSecretConfig) {
        Intrinsics.checkNotNullParameter(parkLibSecretConfig, "parkLibSecretConfig");
        return new c30.a(parkLibSecretConfig);
    }
}
