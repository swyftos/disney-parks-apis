package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import bx.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import bx.HawkeyeMbpInfoWithDetails;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.HawkeyeChangeThemeModalFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.analytics.HawkeyeChangeThemeAnalyticsHelper;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import dx.HawkeyeAnalyticsRowData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020%0,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/i;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "mapToUiSection", "Lcx/b;", "mbpNavigator", "Law/f;", "analyticsHelper", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;Lcx/b;Law/f;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/n;)V", "Ldx/c$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "w", "(Ldx/c$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Ldx/a;", "analyticsPassThrough", "", "v", "(Ldx/a;)V", "Ldx/c;", "u", "(Ldx/c;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "Lcx/b;", "Law/f;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/n;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Ldx/d;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "t", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "s", "()Lpo0/h0;", "actionRowEvent", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPLightUpThemeRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPLightUpThemeRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/HawkeyeMBPLightUpThemeRowViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
public final class i extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final c0<dx.d> _actionRowEvent;

    @NotNull
    private final r0<HawkeyeManageDetailsSectionView.d> _rowStateLiveData;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l mapToUiSection;

    @NotNull
    private final cx.b mbpNavigator;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public i(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, @NotNull cx.b bVar, @NotNull aw.f fVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(lVar, "mapToUiSection");
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        this.mapToUiSection = lVar;
        this.mbpNavigator = bVar;
        this.analyticsHelper = fVar;
        this.crashHelper = oVar;
        this.parkAppConfiguration = nVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final void v(HawkeyeAnalyticsRowData analyticsPassThrough) {
        this.analyticsHelper.h(analyticsPassThrough.getGuest().getIsPrimary(), analyticsPassThrough.b());
    }

    private final HawkeyeManageDetailsSectionView.d w(final dx.c.VisibleRow rowData) {
        String strD;
        wr.d dVarI = rowData.getCmsContent().i();
        boolean z = rowData.getSelectedMbp().getConnectionStatus() == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
        TextWithAccessibility textWithAccessibilityB = z ? dVarI.b() : dVarI.a();
        final HawkeyeMbpInfoWithDetails info = rowData.getSelectedMbp().getInfo();
        TextWithAccessibility textWithAccessibilityD = dVarI.d();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = info.getDetailsInfo();
        return this.mapToUiSection.a(new dx.b.RowWithButton(textWithAccessibilityD, (detailsInfo == null || (strD = detailsInfo.d()) == null) ? null : new TextWithAccessibility(strD, (String) null, 2, (DefaultConstructorMarker) null), z, textWithAccessibilityB, null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.h
            public final Object invoke() {
                return i.x(this.a, rowData, info);
            }
        }, null, null, 208, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(i iVar, dx.c.VisibleRow visibleRow, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
        iVar.v(visibleRow.getAnalyticsData());
        if (hawkeyeMbpInfoWithDetails.getDetailsInfo() == null) {
            iVar.crashHelper.recordHandledException(new zu.a("The details information was null but the status said connected"));
            return Unit.INSTANCE;
        }
        boolean zE = com.disney.wdpro.hawkeye.ui.common.g.a(iVar.parkAppConfiguration) ? true : visibleRow.getGuest().e();
        cx.b bVar = iVar.mbpNavigator;
        HawkeyeHubGuest guest = visibleRow.getGuest();
        String strC = hawkeyeMbpInfoWithDetails.getDetailsInfo().c();
        String strC2 = hawkeyeMbpInfoWithDetails.getDetailsInfo().e().a().a().c();
        String strG = hawkeyeMbpInfoWithDetails.getBaseInfo().g();
        uu.c.a aVar = uu.c.Companion;
        bVar.a(new HawkeyeMbpNavigationDestination.ChangeThemeScreen(new HawkeyeChangeThemeModalFragment.ChangeThemeModalFragmentParams(guest, strC, strC2, strG, new HawkeyeChangeThemeAnalyticsHelper.AnalyticsData(zE, uu.c.a.o(aVar, zE, CollectionsKt.listOf(aVar.j(hawkeyeMbpInfoWithDetails.getBaseInfo().g(), hawkeyeMbpInfoWithDetails.getDetailsInfo())), (uu.f.b.a) null, 4, (Object) null), visibleRow.getAnalyticsData().b().size()))));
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

    public void u(@NotNull dx.c rowData) {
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
