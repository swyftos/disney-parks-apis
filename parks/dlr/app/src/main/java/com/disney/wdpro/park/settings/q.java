package com.disney.wdpro.park.settings;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.support.bottombar.i0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\t*\u0001\u0013\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u000eB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\r8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/settings/q;", "Lcom/disney/wdpro/park/settings/a0;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/park/settings/u;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/support/bottombar/i0;", "b", "()Lcom/disney/wdpro/support/bottombar/i0;", "", "a", "()Z", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/commons/utils/a;", "com/disney/wdpro/park/settings/q$b", "navigationBarStrategy", "Lcom/disney/wdpro/park/settings/q$b;", "isVistaGlobalNavFlagEligible$delegate", "Lkotlin/Lazy;", "d", "isVistaGlobalNavFlagEligible", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class q implements a0 {

    @Deprecated
    @NotNull
    public static final String FLAG_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR = "minAppVersionOmnibusTripExploreNavBar";

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    /* JADX INFO: renamed from: isVistaGlobalNavFlagEligible$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isVistaGlobalNavFlagEligible;

    @NotNull
    private final b navigationBarStrategy;

    @NotNull
    private final u parkLibSecretConfig;

    @NotNull
    private final RemoteConfiguration remoteConfiguration;

    @NotNull
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/park/settings/q$a;", "", "<init>", "()V", "", "FLAG_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR", "Ljava/lang/String;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/park/settings/q$b", "Lcom/disney/wdpro/support/bottombar/i0;", "Lcom/disney/wdpro/support/bottombar/i0$a;", "getType", "()Lcom/disney/wdpro/support/bottombar/i0$a;", "Landroidx/fragment/app/Fragment;", "createFragment", "()Landroidx/fragment/app/Fragment;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements i0 {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[i0.a.values().length];
                try {
                    iArr[i0.a.LEGACY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i0.a.TRIP_EXPLORE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public Fragment createFragment() throws NoWhenBranchMatchedException {
            int i = a.$EnumSwitchMapping$0[getType().ordinal()];
            if (i == 1) {
                return com.disney.wdpro.support.bottombar.i.a.c(com.disney.wdpro.support.bottombar.i.Companion, 0, false, false, 7, (Object) null);
            }
            if (i == 2) {
                return com.disney.wdpro.park.fragments.c0.Companion.c(com.disney.wdpro.park.fragments.c0.INSTANCE, 0, 1, null);
            }
            throw new NoWhenBranchMatchedException();
        }

        public i0.a getType() {
            return q.this.d() ? i0.a.TRIP_EXPLORE : i0.a.LEGACY;
        }
    }

    @Inject
    public q(@NotNull RemoteConfiguration remoteConfiguration, @NotNull u uVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.remoteConfiguration = remoteConfiguration;
        this.parkLibSecretConfig = uVar;
        this.appVersionUtils = aVar;
        this.navigationBarStrategy = new b();
        this.isVistaGlobalNavFlagEligible = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.park.settings.p
            public final Object invoke() {
                return Boolean.valueOf(q.e(this.a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(q qVar) {
        return qVar.parkLibSecretConfig.getTripExploreOmnibusEnabled() || qVar.appVersionUtils.b((String) qVar.remoteConfiguration.getAsType(FLAG_MIN_APP_VERSION_OMNIBUS_TRIP_EXPLORE_NAV_BAR, String.class), qVar.parkLibSecretConfig.getTripExploreDefaultEnabled());
    }

    @Override // com.disney.wdpro.park.settings.a0
    public boolean a() {
        return d();
    }

    @Override // com.disney.wdpro.park.settings.a0
    @NotNull
    public i0 b() {
        return this.navigationBarStrategy;
    }

    public final boolean d() {
        return ((Boolean) this.isVistaGlobalNavFlagEligible.getValue()).booleanValue();
    }
}
