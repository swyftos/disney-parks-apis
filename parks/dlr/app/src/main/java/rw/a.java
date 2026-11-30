package rw;

import bs.d;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.util.PhotoPassUtilsKt;
import com.disney.wdpro.hawkeye.ui.hub.manage.settings.analytics.HawkeyeSettingsModalAnalyticsData;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import nv.c;
import org.jetbrains.annotations.NotNull;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\b2\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\nJ\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!¨\u0006\""}, d2 = {"Lrw/a;", "", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", "f", "()V", "h", "j", "i", "", "isPrimary", "a", "(Z)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lbs/d;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "savePinResult", "g", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "c", "(Z)V", "d", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;", "analyticsData", "e", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/settings/analytics/HawkeyeSettingsModalAnalyticsData;Z)V", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final String callingClass;

    /* JADX INFO: renamed from: rw.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0148a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.PIN_MISMATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.VALIDATION_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public a(@MACallingClass @NotNull String str, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.analyticsHelper = kVar;
    }

    private final String a(boolean isPrimary) {
        return isPrimary ? "Primary" : "FnF";
    }

    private final void f() {
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/pinfail", this.callingClass, MapsKt.mapOf(TuplesKt.to("view.type", "PIN")));
    }

    private final void h() {
        f();
    }

    private final void i() {
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/pinsuccess", this.callingClass, MapsKt.mapOf(TuplesKt.to("view.type", "PIN")));
    }

    private final void j() {
        f();
    }

    public final void b() {
        this.analyticsHelper.b(TrackActions.BACK_ACTION, MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", c.PIN.getValue()), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void c(boolean isPrimary) {
        this.analyticsHelper.b("UpdatePIN", MapsKt.mapOf(new Pair[]{TuplesKt.to("&&events", hu.c.a.f(hu.c.Companion, isPrimary, (Integer) null, 2, (Object) null)), TuplesKt.to("view.type", c.PIN.getValue()), TuplesKt.to("participant", a(isPrimary)), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void d(boolean isPrimary) {
        this.analyticsHelper.b("OK", MapsKt.mapOf(new Pair[]{TuplesKt.to("view.type", "PIN"), TuplesKt.to("participant", isPrimary ? "Primary" : "FnF"), TuplesKt.to(AnalyticsContextData.LINK_CATEGORY, "MBandMoreDetails")}));
    }

    public final void e(@NotNull HawkeyeSettingsModalAnalyticsData analyticsData, boolean isPrimary) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("view.type", "MagicBands"), TuplesKt.to("imageorder", (analyticsData.getPositionOfUser() + 1) + ":" + analyticsData.getNumberOfUsers()), TuplesKt.to("participant", isPrimary ? "Primary" : "FnF"), TuplesKt.to("total.partysize", String.valueOf(analyticsData.getNumberOfUsers())), TuplesKt.to("friendsfamily.size", (!isPrimary || analyticsData.getNumberOfUsers() <= 0) ? PhotoPassUtilsKt.PARTICIPANT_ID : String.valueOf(analyticsData.getNumberOfUsers() - 1))});
        String strF = hu.c.a.f(hu.c.Companion, isPrimary, (Integer) null, 2, (Object) null);
        if (!StringsKt.isBlank(strF)) {
            mapMutableMapOf.put("&&events", strF);
        }
        this.analyticsHelper.d("tools/magicbandsandmore/managedetails/pin", this.callingClass, mapMutableMapOf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g(@NotNull Result<? extends d> savePinResult) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(savePinResult, "savePinResult");
        if (!(savePinResult instanceof Result.Success)) {
            if (!(savePinResult instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            f();
            return;
        }
        int i = C0148a.$EnumSwitchMapping$0[((d) ((Result.Success) savePinResult).getData()).ordinal()];
        if (i == 1) {
            i();
            return;
        }
        if (i == 2) {
            h();
        } else if (i == 3) {
            j();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            f();
        }
    }
}
