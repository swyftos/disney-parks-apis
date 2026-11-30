package lx;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import hu.c;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001e¨\u0006\u001f"}, d2 = {"Llx/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", "partySize", "", "a", "(I)Ljava/util/Map;", "fnfSize", "", "f", "(II)V", "numberOfGuest", "linkName", "", "isPrimary", "c", "(ILjava/lang/String;Z)V", "e", "(IIZ)V", "b", "()V", "d", "(IILjava/lang/String;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final Map<String, String> a(int partySize) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("total.partysize", String.valueOf(partySize)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")});
    }

    public final void b() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMore")));
    }

    public final void c(int numberOfGuest, @NotNull String linkName, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        String strD = c.a.d(c.Companion, linkName, false, 2, (Object) null);
        String str = isPrimary ? "Primary" : "FnF";
        Map<String, String> mapA = a(numberOfGuest);
        mapA.put("link.type", strD);
        mapA.put("participant", str);
        this.analyticsHelper.b(strD, mapA);
    }

    public final void d(int partySize, int fnfSize, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Map<String, String> mapA = a(partySize);
        mapA.put("friendsfamily.size", String.valueOf(fnfSize));
        this.analyticsHelper.b("Learn:" + c.Companion.c(linkName, true), mapA);
    }

    public final void e(int partySize, int fnfSize, boolean isPrimary) {
        String str = isPrimary ? "Primary" : "FnF";
        Map<String, String> mapA = a(partySize);
        mapA.put("friendsfamily.size", String.valueOf(fnfSize));
        mapA.put("participant", str);
        this.analyticsHelper.b("More", mapA);
    }

    public final void f(int partySize, int fnfSize) {
        this.analyticsHelper.d("tools/magicbandsandmore/landing", this.callingClass, MapsKt.mapOf(new Pair[]{TuplesKt.to("total.partysize", String.valueOf(partySize)), TuplesKt.to("friendsfamily.size", String.valueOf(fnfSize))}));
    }
}
