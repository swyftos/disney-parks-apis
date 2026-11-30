package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsRowSubtitle;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsSectionRowCtaConfiguration;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.HawkeyeMediaDetailsStatusModel;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.composables.y0;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import gw.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import gw.HawkeyeMbpInfoWithDetails;
import iw.HawkeyeAnalyticsRowData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.h0;
import zm0.j0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/m;", "Landroidx/lifecycle/r1;", "", "Lhw/b;", "mbpNavigator", "Lnv/a;", "analyticsHelper", "<init>", "(Lhw/b;Lnv/a;)V", "Liw/b$b;", "row", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "D", "(Liw/b$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/composables/y0;", "Liw/a;", "analyticsData", "Lgw/h;", "mbpData", "", "C", "(Liw/a;Lgw/h;)V", "B", "J", "()V", "Liw/b;", "rowData", "A", "(Liw/b;)V", "Lhw/b;", "Lnv/a;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lzm0/c0;", "Liw/c;", "_actionRowEvent", "Lzm0/c0;", "lastVisibleRow", "Liw/b$b;", "Landroidx/lifecycle/m0;", "z", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lzm0/h0;", "y", "()Lzm0/h0;", "actionRowEvent", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMBPBluetoothActionRowViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMBPBluetoothActionRowViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/row/HawkeyeMBPBluetoothActionRowViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1#2:207\n*E\n"})
public final class m extends r1 {

    @NotNull
    private static final String VARIANT_NOT_PAIRED = "notPaired";

    @NotNull
    private final zm0.c0<iw.c> _actionRowEvent;

    @NotNull
    private final r0<y0> _rowStateLiveData;

    @NotNull
    private final nv.a analyticsHelper;

    @Nullable
    private iw.b.VisibleRow lastVisibleRow;

    @NotNull
    private final hw.b mbpNavigator;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.values().length];
            try {
                iArr[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.AUTO_RECONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.REPAIR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.HawkeyeMBPBluetoothActionRowViewModel$transformRowDataToUiModel$2$1", f = "HawkeyeMBPBluetoothActionRowViewModel.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ iw.b.VisibleRow $row;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(iw.b.VisibleRow visibleRow, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$row = visibleRow;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new c(this.$row, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m.this.C(this.$row.getAnalyticsData(), this.$row.getSelectedMbp().getInfo());
                zm0.c0 c0Var = m.this._actionRowEvent;
                iw.c.Reconnect reconnect = new iw.c.Reconnect(null, 1, null);
                this.label = 1;
                if (c0Var.emit(reconnect, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public m(@NotNull hw.b bVar, @NotNull nv.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(aVar, "analyticsHelper");
        this.mbpNavigator = bVar;
        this.analyticsHelper = aVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, null, 6, null);
    }

    private final void B(HawkeyeAnalyticsRowData analyticsData, HawkeyeMbpInfoWithDetails mbpData) {
        String id = analyticsData.getGuest().getId();
        boolean isPrimary = analyticsData.getGuest().getIsPrimary();
        this.analyticsHelper.d(nv.c.MAGIC_BAND_PLUS, isPrimary, analyticsData.b());
        this.mbpNavigator.a(new HawkeyeMbpNavigationDestination.PairScreen(new HawkeyePairingFlowActivity.HawkeyePairingData(id, mbpData.getBaseInfo().g(), mbpData.getBaseInfo().e(), mbpData.getBaseInfo().d(), mbpData.getBaseInfo().g(), "MAGIC_BAND_PLUS", true, isPrimary)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(HawkeyeAnalyticsRowData analyticsData, HawkeyeMbpInfoWithDetails mbpData) {
        this.analyticsHelper.f(nv.c.MAGIC_BAND_PLUS, analyticsData.getGuest().getIsPrimary(), analyticsData.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final y0 D(final iw.b.VisibleRow row) throws NoWhenBranchMatchedException {
        lr.b.e eVarG = row.getCmsContent().g();
        final iw.b.VisibleRow.HawkeyeSelectedMagicBandPlus selectedMbp = row.getSelectedMbp();
        if (selectedMbp.getInfo().getPhysicalDevice() == null) {
            TextWithAccessibility textWithAccessibilityC = eVarG.c();
            HawkeyeMediaDetailsRowSubtitle hawkeyeMediaDetailsRowSubtitle = new HawkeyeMediaDetailsRowSubtitle(eVarG.a().c(), null, 2, null);
            HawkeyeMediaDetailsSectionRowCtaConfiguration hawkeyeMediaDetailsSectionRowCtaConfiguration = new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarG.a().a(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.k
                public final Object invoke() {
                    return m.H(this.a, row, selectedMbp);
                }
            });
            final ir.e eVarB = eVarG.a().b();
            return new y0.SectionWithCta(hawkeyeMediaDetailsSectionRowCtaConfiguration, textWithAccessibilityC, hawkeyeMediaDetailsRowSubtitle, eVarB != null ? new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarB.b(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.l
                public final Object invoke() {
                    return m.I(this.a, eVarB);
                }
            }) : null, eVarG.a().d());
        }
        int i = b.$EnumSwitchMapping$0[selectedMbp.getConnectionStatus().ordinal()];
        if (i == 1) {
            return new y0.SectionWithStatus(new HawkeyeMediaDetailsStatusModel(eVarG.b().a().d(), eVarG.b().a().c()), eVarG.c(), null, null, null, 28, null);
        }
        if (i == 2 || i == 3) {
            return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarG.b().b(), false, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.h
                public final Object invoke() {
                    return m.E();
                }
            }), eVarG.c(), new HawkeyeMediaDetailsRowSubtitle(eVarG.b().c(), null, 2, null), null, null, 24, null);
        }
        if (i == 4) {
            return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(eVarG.b().b(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.i
                public final Object invoke() {
                    return m.F(this.a, row);
                }
            }), eVarG.c(), new HawkeyeMediaDetailsRowSubtitle(eVarG.b().c(), null, 2, null), null, null, 24, null);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        lr.b.f.a aVarV = row.getCmsContent().v();
        return new y0.SectionWithCta(new HawkeyeMediaDetailsSectionRowCtaConfiguration(aVarV.a().a(), true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.j
            public final Object invoke() {
                return m.G(this.a, row, selectedMbp);
            }
        }), aVarV.c(), new HawkeyeMediaDetailsRowSubtitle(aVarV.b(), null, 2, null), null, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(m mVar, iw.b.VisibleRow visibleRow) {
        kotlinx.coroutines.k.d(s1.a(mVar), null, null, mVar.new c(visibleRow, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(m mVar, iw.b.VisibleRow visibleRow, iw.b.VisibleRow.HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus) {
        mVar.B(visibleRow.getAnalyticsData(), hawkeyeSelectedMagicBandPlus.getInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(m mVar, iw.b.VisibleRow visibleRow, iw.b.VisibleRow.HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus) {
        mVar.B(visibleRow.getAnalyticsData(), hawkeyeSelectedMagicBandPlus.getInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(m mVar, ir.e eVar) {
        mVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.ActiveFeaturesScreen(eVar.a(), VARIANT_NOT_PAIRED));
        return Unit.INSTANCE;
    }

    public void A(@NotNull iw.b rowData) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        if (Intrinsics.areEqual(rowData, iw.b.a.INSTANCE)) {
            this._rowStateLiveData.setValue((Object) null);
        } else {
            if (!(rowData instanceof iw.b.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            iw.b.VisibleRow visibleRow = (iw.b.VisibleRow) rowData;
            this.lastVisibleRow = visibleRow;
            this._rowStateLiveData.setValue(D(visibleRow));
        }
    }

    public final void J() {
        iw.b.VisibleRow visibleRow = this.lastVisibleRow;
        if (visibleRow != null) {
            B(visibleRow.getAnalyticsData(), visibleRow.getSelectedMbp().getInfo());
        }
    }

    @NotNull
    public h0<iw.c> y() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<y0> z() {
        return this._rowStateLiveData;
    }
}
