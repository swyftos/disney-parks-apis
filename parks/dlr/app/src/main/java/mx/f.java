package mx;

import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.hawkeye.ui.hub.party.HawkeyePartyScreenFragment;
import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00142\u0006\u0010\u0018\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006\""}, d2 = {"Lmx/f;", "", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "b", "()Landroidx/fragment/app/FragmentManager;", "Lox/a;", "partyScreenNavigation", "Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "d", "(Lox/a;)Lcom/disney/wdpro/hawkeye/ui/navigation/HawkeyeScreenNavigator;", "Lnx/c;", "impl", "Lnx/e;", "g", "(Lnx/c;)Lnx/e;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a;", "fullGuestCardAdapter", "Lcom/disney/wdpro/commons/adapter/c;", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/common/adapter/b;", "sectionTitleAdapter", "f", "(Lcom/disney/wdpro/hawkeye/ui/common/adapter/b;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f;", "e", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f;)Lcom/disney/wdpro/commons/adapter/c;", "", "a", "()Ljava/lang/String;", "Landroidx/fragment/app/FragmentManager;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final int $stable = 8;

    @NotNull
    private final FragmentManager fragmentManager;

    public f(@NotNull FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.fragmentManager = fragmentManager;
    }

    @MACallingClass
    @NotNull
    public final String a() {
        String simpleName = HawkeyePartyScreenFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.c<?, ?> c(@NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.a fullGuestCardAdapter) {
        Intrinsics.checkNotNullParameter(fullGuestCardAdapter, "fullGuestCardAdapter");
        return fullGuestCardAdapter;
    }

    @NotNull
    public final HawkeyeScreenNavigator d(@NotNull ox.a partyScreenNavigation) {
        Intrinsics.checkNotNullParameter(partyScreenNavigation, "partyScreenNavigation");
        return partyScreenNavigation;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.c<?, ?> e(@NotNull com.disney.wdpro.hawkeye.ui.hub.party.adapter.f sectionTitleAdapter) {
        Intrinsics.checkNotNullParameter(sectionTitleAdapter, "sectionTitleAdapter");
        return sectionTitleAdapter;
    }

    @NotNull
    public final com.disney.wdpro.commons.adapter.c<?, ?> f(@NotNull com.disney.wdpro.hawkeye.ui.common.adapter.b sectionTitleAdapter) {
        Intrinsics.checkNotNullParameter(sectionTitleAdapter, "sectionTitleAdapter");
        return sectionTitleAdapter;
    }

    @NotNull
    public final nx.e g(@NotNull nx.c impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
