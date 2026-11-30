package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsStatusModel;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.j0;
import tw.HawkeyeMagicBandPlusBatteryInformation;
import tw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/w;", "Landroidx/lifecycle/r1;", "", "Luw/b;", "mbpNavigator", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "batteryMapper", "<init>", "(Luw/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;)V", "Lvw/b$b;", "row", "", "s", "(Lvw/b$b;)Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "v", "(Lvw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Lvw/b;", "rowData", "", "u", "(Lvw/b;)V", "Luw/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/e;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lvw/c;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class w extends r1 {

    @NotNull
    private static final String CMS_ACTIVATED_KEY = "ACTIVATED";

    @NotNull
    private static final String VARIANT_NOT_PAIRED = "notPaired";

    @NotNull
    private static final String VARIANT_PAIRED_NO_TICKET = "pairedNoTicket";

    @NotNull
    private static final String VARIANT_PAIRED_WITH_TICKET = "pairedWithTicket";

    @NotNull
    private final po0.c0<vw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e batteryMapper;

    @NotNull
    private final uw.b mbpNavigator;
    public static final int $stable = 8;

    @Inject
    public w(@NotNull uw.b bVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.e eVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(eVar, "batteryMapper");
        this.mbpNavigator = bVar;
        this.batteryMapper = eVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final String s(vw.b.VisibleRow row) {
        boolean z = row.getSelectedMbp().getInfo().getPhysicalDevice() != null;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = row.getSelectedMbp().getInfo().getDetailsInfo();
        boolean z2 = (detailsInfo != null ? detailsInfo.a() : null) != null;
        if (z) {
            return !z2 ? VARIANT_PAIRED_NO_TICKET : VARIANT_PAIRED_WITH_TICKET;
        }
        return VARIANT_NOT_PAIRED;
    }

    private final y0 v(final vw.b.VisibleRow row) {
        HawkeyeMediaDetailsStatusModel hawkeyeMediaDetailsStatusModel;
        qt.g physicalDeviceStatus;
        qt.e eVarC;
        final wr.e eVarB;
        zr.b.d dVarK = row.getCmsContent().k();
        if (dVarK == null) {
            return null;
        }
        wr.c cVar = (wr.c) row.getCmsContent().a().get(CMS_ACTIVATED_KEY);
        HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration = (cVar == null || (eVarB = cVar.b()) == null) ? null : new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarB.b(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.v
            public final Object invoke() {
                return w.w(this.a, eVarB, row);
            }
        });
        if (row.getSelectedMbp().getConnectionStatus() != HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED || (physicalDeviceStatus = row.getSelectedMbp().getInfo().getPhysicalDeviceStatus()) == null || (eVarC = physicalDeviceStatus.c()) == null) {
            hawkeyeMediaDetailsStatusModel = null;
        } else {
            HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = (HawkeyeMagicBandPlusBatteryInformation) ResultKt.getData(this.batteryMapper.a(eVarC));
            hawkeyeMediaDetailsStatusModel = hawkeyeMagicBandPlusBatteryInformation != null ? new HawkeyeMediaDetailsStatusModel(hawkeyeMagicBandPlusBatteryInformation.getStatus(), hawkeyeMagicBandPlusBatteryInformation.getBatteryIcon()) : null;
        }
        return new y0.SectionWithStatus(new HawkeyeMediaDetailsStatusModel(dVarK.a().d(), dVarK.a().c()), dVarK.c(), new HawkeyeMediaDetailsRowSubtitle(dVarK.b(), null, 2, null), hawkeyeMediaDetailsSectionRowCtaConfiguration, hawkeyeMediaDetailsStatusModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(w wVar, wr.e eVar, vw.b.VisibleRow visibleRow) {
        wVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.ActiveFeaturesScreen(eVar.a(), wVar.s(visibleRow)));
        return Unit.INSTANCE;
    }

    @NotNull
    public m0<y0> t() {
        return this._rowStateLiveData;
    }

    public void u(@NotNull vw.b rowData) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        if (Intrinsics.areEqual(rowData, vw.b.a.INSTANCE)) {
            this._rowStateLiveData.setValue((Object) null);
        } else {
            if (!(rowData instanceof vw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            this._rowStateLiveData.setValue(v((vw.b.VisibleRow) rowData));
        }
    }
}
