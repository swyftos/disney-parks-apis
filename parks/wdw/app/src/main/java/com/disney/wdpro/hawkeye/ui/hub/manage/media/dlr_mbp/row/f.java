package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001.B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020 0)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/f;", "Landroidx/lifecycle/r1;", "", "Luw/b;", "mbpNavigator", "Law/a;", "analyticsHelper", "<init>", "(Luw/b;Law/a;)V", "Lvw/b$b;", "rowData", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "y", "(Lvw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "", "userSwid", uy.c.EXTERNAL_NUMBER, "currentlyAssignedGuestAdmissionId", "", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lvw/b;", "x", "(Lvw/b;)V", "B", "()V", "Luw/b;", "Law/a;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lvw/c;", "_actionRowEvent", "Lpo0/c0;", "lastVisibleRow", "Lvw/b$b;", "Landroidx/lifecycle/m0;", "u", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "t", "()Lpo0/h0;", "actionRowEvent", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPAssignAdmissionRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPAssignAdmissionRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/HawkeyeMBPAssignAdmissionRowViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n295#2,2:135\n*S KotlinDebug\n*F\n+ 1 HawkeyeMBPAssignAdmissionRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/HawkeyeMBPAssignAdmissionRowViewModel\n*L\n98#1:135,2\n*E\n"})
public final class f extends r1 {

    @NotNull
    private static final String VARIANT_NOT_PAIRED = "notPaired";

    @NotNull
    private static final String VARIANT_PAIRED_NO_TICKET = "pairedNoTicket";

    @NotNull
    private final po0.c0<vw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final aw.a analyticsHelper;

    @Nullable
    private vw.b.VisibleRow lastVisibleRow;

    @NotNull
    private final uw.b mbpNavigator;
    public static final int $stable = 8;

    @Inject
    public f(@NotNull uw.b bVar, @NotNull aw.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        this.mbpNavigator = bVar;
        this.analyticsHelper = aVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(vw.b.VisibleRow visibleRow, f fVar) {
        String strB;
        Object next;
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuestA;
        Iterator<T> it = visibleRow.getAnalyticsData().b().iterator();
        do {
            strB = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), visibleRow.getSelectedMbp().getInfo().getBaseInfo().g()));
        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
        if (hawkeyeMbpBaseInfoWithPhysicalDevice != null) {
            fVar.analyticsHelper.e(hawkeyeMbpBaseInfoWithPhysicalDevice);
        }
        String guestSwid = visibleRow.getGuestSwid();
        String strG = visibleRow.getSelectedMbp().getInfo().getBaseInfo().g();
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = visibleRow.getSelectedMbp().getInfo().getDetailsInfo();
        if (detailsInfo != null && (hawkeyeProductAssociatedGuestA = detailsInfo.a()) != null) {
            strB = hawkeyeProductAssociatedGuestA.b();
        }
        fVar.v(guestSwid, strG, strB);
        return Unit.INSTANCE;
    }

    private final void v(String userSwid, String externalNumber, String currentlyAssignedGuestAdmissionId) {
        this.mbpNavigator.a(new HawkeyeMbpNavigationDestination.DLRAssignAdmissionScreen(userSwid, HawkeyeAssignAdmissionActivity.b.MBP_LIST, externalNumber, null, currentlyAssignedGuestAdmissionId, 8, null));
    }

    static /* synthetic */ void w(f fVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        fVar.v(str, str2, str3);
    }

    private final y0 y(final vw.b.VisibleRow rowData) {
        HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration;
        final wr.e eVarB;
        HawkeyeProduct.HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuestA;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = rowData.getSelectedMbp().getInfo().getDetailsInfo();
        String strA = (detailsInfo == null || (hawkeyeProductAssociatedGuestA = detailsInfo.a()) == null) ? null : hawkeyeProductAssociatedGuestA.a();
        zr.b.b bVarB = rowData.getCmsContent().b();
        if (bVarB == null) {
            return null;
        }
        Pair pair = strA != null ? new Pair(new TextWithAccessibility(strA, (String) null, 2, (DefaultConstructorMarker) null), bVarB.a().a()) : new Pair(bVarB.b().c(), bVarB.b().a());
        TextWithAccessibility textWithAccessibility = (TextWithAccessibility) pair.component1();
        TextWithAccessibility textWithAccessibility2 = (TextWithAccessibility) pair.component2();
        if (strA != null || (eVarB = bVarB.b().b()) == null) {
            hawkeyeMediaDetailsSectionRowCtaConfiguration = null;
        } else {
            final String str = rowData.getSelectedMbp().getInfo().getPhysicalDevice() != null ? VARIANT_PAIRED_NO_TICKET : VARIANT_NOT_PAIRED;
            hawkeyeMediaDetailsSectionRowCtaConfiguration = new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarB.b(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.d
                public final Object invoke() {
                    return f.z(this.a, eVarB, str);
                }
            });
        }
        return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(textWithAccessibility2, true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e
            public final Object invoke() {
                return f.A(rowData, this);
            }
        }), bVarB.c(), new HawkeyeMediaDetailsRowSubtitle(textWithAccessibility, null, 2, null), hawkeyeMediaDetailsSectionRowCtaConfiguration, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(f fVar, wr.e eVar, String str) {
        fVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.ActiveFeaturesScreen(eVar.a(), str));
        return Unit.INSTANCE;
    }

    public final void B() {
        vw.b.VisibleRow visibleRow = this.lastVisibleRow;
        if (visibleRow == null) {
            return;
        }
        w(this, visibleRow.getGuestSwid(), visibleRow.getSelectedMbp().getInfo().getBaseInfo().g(), null, 4, null);
    }

    @NotNull
    public h0<vw.c> t() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> u() {
        return this._rowStateLiveData;
    }

    public void x(@NotNull vw.b rowData) {
        y0 y0VarY;
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        r0<y0> r0Var = this._rowStateLiveData;
        if (Intrinsics.areEqual(rowData, vw.b.a.INSTANCE)) {
            y0VarY = null;
        } else {
            if (!(rowData instanceof vw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            vw.b.VisibleRow visibleRow = (vw.b.VisibleRow) rowData;
            this.lastVisibleRow = visibleRow;
            y0VarY = y(visibleRow);
        }
        r0Var.setValue(y0VarY);
    }
}
