package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import gw.HawkeyeMbpInfoWithDetails;
import iw.HawkeyeAnalyticsRowData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.h0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u001c\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/p;", "Landroidx/lifecycle/r1;", "", "Lhw/b;", "mbpNavigator", "Lnv/a;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lhw/b;Lnv/a;Lcom/disney/wdpro/analytics/o;)V", "Liw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "w", "(Liw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Liw/a;", "analyticsPassThrough", "", "v", "(Liw/a;)V", "Liw/b;", "u", "(Liw/b;)V", "Lhw/b;", "Lnv/a;", "Lcom/disney/wdpro/analytics/o;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lzm0/c0;", "Liw/c;", "_actionRowEvent", "Lzm0/c0;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lzm0/h0;", "s", "()Lzm0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class p extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final zm0.c0<iw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final nv.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final hw.b mbpNavigator;

    @Inject
    public p(@NotNull hw.b bVar, @NotNull nv.a aVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.mbpNavigator = bVar;
        this.analyticsHelper = aVar;
        this.crashHelper = oVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, null, 6, null);
    }

    private final void v(HawkeyeAnalyticsRowData analyticsPassThrough) {
        this.analyticsHelper.h(analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
    }

    private final y0 w(final iw.b.VisibleRow rowData) {
        String strD;
        ir.d dVarI = rowData.getCmsContent().i();
        boolean z = rowData.getSelectedMbp().getConnectionStatus() == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
        TextWithAccessibility textWithAccessibilityB = z ? dVarI.b() : dVarI.a();
        final HawkeyeMbpInfoWithDetails info = rowData.getSelectedMbp().getInfo();
        TextWithAccessibility textWithAccessibilityD = dVarI.d();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = info.getDetailsInfo();
        if (detailsInfo == null || (strD = detailsInfo.d()) == null) {
            strD = "Unknown";
        }
        return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(textWithAccessibilityB, z, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.o
            public final Object invoke() {
                return p.x(this.a, rowData, info);
            }
        }), textWithAccessibilityD, new HawkeyeMediaDetailsRowSubtitle(new TextWithAccessibility(strD, (String) null, 2, (DefaultConstructorMarker) null), null, 2, null), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(p pVar, iw.b.VisibleRow visibleRow, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
        pVar.v(visibleRow.getAnalyticsData());
        if (hawkeyeMbpInfoWithDetails.getDetailsInfo() == null) {
            pVar.crashHelper.recordHandledException(new mu.a("The details information was null but the status said connected"));
            return Unit.INSTANCE;
        }
        boolean isPrimary = visibleRow.getAnalyticsData().getGuest().getIsPrimary();
        hw.b bVar = pVar.mbpNavigator;
        String strG = hawkeyeMbpInfoWithDetails.getBaseInfo().g();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = hawkeyeMbpInfoWithDetails.getDetailsInfo();
        hu.c.a aVar = hu.c.Companion;
        bVar.a(new HawkeyeMbpNavigationDestination.DLRChangeThemeScreen(strG, detailsInfo, new HawkeyeChangeThemeAnalyticsHelper.AnalyticsData(isPrimary, hu.c.a.o(aVar, isPrimary, CollectionsKt.listOf(aVar.j(hawkeyeMbpInfoWithDetails.getBaseInfo().g(), hawkeyeMbpInfoWithDetails.getDetailsInfo())), (hu.f.b.a) null, 4, (Object) null), 1)));
        return Unit.INSTANCE;
    }

    @NotNull
    public h0<iw.c> s() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> t() {
        return this._rowStateLiveData;
    }

    public void u(@NotNull iw.b rowData) {
        y0 y0VarW;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<y0> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, iw.b.a.INSTANCE)) {
            y0VarW = null;
        } else {
            if (!(rowData instanceof iw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            y0VarW = w((iw.b.VisibleRow) rowData);
        }
        r0Var.setValue(y0VarW);
    }
}
