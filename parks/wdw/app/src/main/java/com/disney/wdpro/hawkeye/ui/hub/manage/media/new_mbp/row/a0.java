package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import bx.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import bx.HawkeyeMbpInfoWithDetails;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import dx.HawkeyeAnalyticsRowData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020$0+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/a0;", "Landroidx/lifecycle/r1;", "", "Lax/a;", "softwareUpdateScreenConfigFactory", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "mapToUiSection", "Lcx/b;", "mbpNavigator", "Law/f;", "analyticsHelper", "<init>", "(Lax/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;Lcx/b;Law/f;)V", "Ldx/c$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "w", "(Ldx/c$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Ldx/a;", "analyticsPassThrough", "Lbx/e;", "mbpInfo", "", "u", "(Ldx/a;Lbx/e;)V", "Ldx/c;", "v", "(Ldx/c;)V", "Lax/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "Lcx/b;", "Law/f;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Ldx/d;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "s", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a0 extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<dx.d> _actionRowEvent;

    @NotNull
    private final r0<HawkeyeManageDetailsSectionView.d> _rowStateLiveData;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l mapToUiSection;

    @NotNull
    private final cx.b mbpNavigator;

    @NotNull
    private final ax.a softwareUpdateScreenConfigFactory;

    @Inject
    public a0(@NotNull ax.a aVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, @NotNull cx.b bVar, @NotNull aw.f fVar) {
        Intrinsics.checkNotNullParameter(aVar, "softwareUpdateScreenConfigFactory");
        Intrinsics.checkNotNullParameter(lVar, "mapToUiSection");
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        this.softwareUpdateScreenConfigFactory = aVar;
        this.mapToUiSection = lVar;
        this.mbpNavigator = bVar;
        this.analyticsHelper = fVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final void u(HawkeyeAnalyticsRowData analyticsPassThrough, HawkeyeMbpInfoWithDetails mbpInfo) {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfigB;
        this.analyticsHelper.i(aw.c.MAGIC_BAND_PLUS, analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
        qt.g physicalDeviceStatus = mbpInfo.getPhysicalDeviceStatus();
        if (physicalDeviceStatus == null || (detailsInfo = mbpInfo.getDetailsInfo()) == null || (hawkeyeOtaUpdateScreenConfigB = ax.a.b(this.softwareUpdateScreenConfigFactory, new HawkeyeVid(mbpInfo.getBaseInfo().g(), mbpInfo.getBaseInfo().e()), analyticsPassThrough.getGuest().getId(), detailsInfo.e().a(), physicalDeviceStatus, null, 16, null)) == null) {
            return;
        }
        this.mbpNavigator.a(new HawkeyeMbpNavigationDestination.UpdateScreen(hawkeyeOtaUpdateScreenConfigB));
    }

    private final HawkeyeManageDetailsSectionView.d w(final dx.c.VisibleRow rowData) {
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
        return this.mapToUiSection.a((Intrinsics.areEqual(hawkeyeMbpSoftwareInfoA.b().b(), bVarF.c()) && Intrinsics.areEqual(hawkeyeMbpSoftwareInfoA.a().f(), bVarF.b())) ? new dx.b.RowWithEndTextAndIcon(gVarC.a(), null, gVarC.b().c(), gVarC.b().d().getText(), gVarC.b().d().getAccessibilityText(), null, 34, null) : new dx.b.RowWithButton(gVarC.a(), gVarC.d().d(), z, gVarC.c(), gVarC.d().c(), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.z
            public final Object invoke() {
                return a0.x(this.a, rowData, info);
            }
        }, null, null, 192, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(a0 a0Var, dx.c.VisibleRow visibleRow, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
        a0Var.u(visibleRow.getAnalyticsData(), hawkeyeMbpInfoWithDetails);
        return Unit.INSTANCE;
    }

    @NotNull
    public h0<dx.d> s() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<HawkeyeManageDetailsSectionView.d> t() {
        return this._rowStateLiveData;
    }

    public void v(@NotNull dx.c rowData) {
        HawkeyeManageDetailsSectionView.d dVarW;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<HawkeyeManageDetailsSectionView.d> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, dx.c.a.INSTANCE)) {
            dVarW = null;
        } else {
            if (!(rowData instanceof dx.c.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            dVarW = w((dx.c.VisibleRow) rowData);
        }
        r0Var.setValue(dVarW);
    }
}
