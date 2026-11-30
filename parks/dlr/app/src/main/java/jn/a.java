package jn;

import com.disney.wdpro.park.feature_flags.f;
import com.disney.wdpro.park.settings.t;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Ljn/a;", "Lcom/disney/wdpro/park/feature_flags/f;", "Lcom/disney/wdpro/park/settings/t;", "environment", "<init>", "(Lcom/disney/wdpro/park/settings/t;)V", "Lcom/disney/wdpro/park/settings/t;", "", "b", "()Ljava/lang/String;", "mobileKey", "", "c", "()Z", "isDebugBuild", "a", "anonymousContextKey", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements f {

    @NotNull
    private final t environment;

    @Inject
    public a(@NotNull t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "environment");
        this.environment = tVar;
    }

    @NotNull
    public String a() {
        return "dlr-ld-pilot-anonymous";
    }

    @NotNull
    public String b() {
        String launchDarklyMobileKey = this.environment.getLaunchDarklyMobileKey();
        Intrinsics.checkNotNullExpressionValue(launchDarklyMobileKey, "getLaunchDarklyMobileKey(...)");
        return launchDarklyMobileKey;
    }

    public boolean c() {
        return false;
    }
}
