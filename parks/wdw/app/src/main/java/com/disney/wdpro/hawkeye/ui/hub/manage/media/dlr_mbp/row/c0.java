package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsStatusModel;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.h0;
import po0.j0;
import tw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import tw.HawkeyeMbpInfoWithDetails;
import vw.HawkeyeAnalyticsRowData;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020!0(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/c0;", "Landroidx/lifecycle/r1;", "", "Lsw/a;", "softwareUpdateScreenConfigFactory", "Luw/b;", "mbpNavigator", "Law/a;", "analyticsHelper", "<init>", "(Lsw/a;Luw/b;Law/a;)V", "Lvw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "w", "(Lvw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Lvw/a;", "analyticsPassThrough", "Ltw/h;", "mbpInfo", "", "u", "(Lvw/a;Ltw/h;)V", "Lvw/b;", "v", "(Lvw/b;)V", "Lsw/a;", "Luw/b;", "Law/a;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lvw/c;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "s", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c0 extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final po0.c0<vw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final aw.a analyticsHelper;

    @NotNull
    private final uw.b mbpNavigator;

    @NotNull
    private final sw.a softwareUpdateScreenConfigFactory;

    @Inject
    public c0(@NotNull sw.a aVar, @NotNull uw.b bVar, @NotNull aw.a aVar2) {
        Intrinsics.checkNotNullParameter(aVar, "softwareUpdateScreenConfigFactory");
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(aVar2, "analyticsHelper");
        this.softwareUpdateScreenConfigFactory = aVar;
        this.mbpNavigator = bVar;
        this.analyticsHelper = aVar2;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final void u(HawkeyeAnalyticsRowData analyticsPassThrough, HawkeyeMbpInfoWithDetails mbpInfo) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfigB;
        this.analyticsHelper.j(aw.c.MAGIC_BAND_PLUS, analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
        qt.g physicalDeviceStatus = mbpInfo.getPhysicalDeviceStatus();
        if (physicalDeviceStatus == null || (detailsInfo = mbpInfo.getDetailsInfo()) == null || (hawkeyeOtaUpdateScreenConfigB = sw.a.b(this.softwareUpdateScreenConfigFactory, new HawkeyeVid(mbpInfo.getBaseInfo().g(), mbpInfo.getBaseInfo().e()), analyticsPassThrough.getGuest().getId(), detailsInfo.e().a(), physicalDeviceStatus, null, 16, null)) == null) {
            return;
        }
        this.mbpNavigator.a(new HawkeyeMbpNavigationDestination.UpdateScreen(hawkeyeOtaUpdateScreenConfigB));
    }

    private final y0 w(final vw.b.VisibleRow rowData) {
        qt.g.b bVarF;
        boolean z = rowData.getSelectedMbp().getConnectionStatus() == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
        zr.b.g gVarC = rowData.getCmsContent().C();
        final HawkeyeMbpInfoWithDetails info = rowData.getSelectedMbp().getInfo();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = info.getDetailsInfo();
        if (detailsInfo == null) {
            return null;
        }
        HawkeyeMagicBandPlusDetails.HawkeyeMbpSoftwareInfo hawkeyeMbpSoftwareInfoA = detailsInfo.e().a();
        qt.g physicalDeviceStatus = info.getPhysicalDeviceStatus();
        if (physicalDeviceStatus == null || (bVarF = physicalDeviceStatus.f()) == null) {
            return null;
        }
        return (Intrinsics.areEqual(hawkeyeMbpSoftwareInfoA.b().b(), bVarF.c()) && Intrinsics.areEqual(hawkeyeMbpSoftwareInfoA.a().f(), bVarF.b())) ? new y0.SectionWithStatus(new HawkeyeMediaDetailsStatusModel(gVarC.b().d(), gVarC.b().c()), gVarC.a(), null, null, null, 28, null) : new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(gVarC.c(), z, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b0
            public final Object invoke() {
                return c0.x(this.a, rowData, info);
            }
        }), gVarC.a(), new HawkeyeMediaDetailsRowSubtitle(gVarC.d().d(), gVarC.d().c()), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(c0 c0Var, vw.b.VisibleRow visibleRow, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
        c0Var.u(visibleRow.getAnalyticsData(), hawkeyeMbpInfoWithDetails);
        return Unit.INSTANCE;
    }

    @NotNull
    public h0<vw.c> s() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> t() {
        return this._rowStateLiveData;
    }

    public void v(@NotNull vw.b rowData) {
        y0 y0VarW;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<y0> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, vw.b.a.INSTANCE)) {
            y0VarW = null;
        } else {
            if (!(rowData instanceof vw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            y0VarW = w((vw.b.VisibleRow) rowData);
        }
        r0Var.setValue(y0VarW);
    }
}
