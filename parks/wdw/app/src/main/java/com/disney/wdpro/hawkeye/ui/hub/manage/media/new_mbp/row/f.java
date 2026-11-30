package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bx.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import bx.HawkeyeMbpInfoWithDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.navigation.HawkeyeMbpNavigationDestination;
import com.disney.wdpro.hawkeye.ui.hub.manage.views.HawkeyeManageDetailsSectionView;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import dx.HawkeyeAnalyticsRowData;
import dx.HawkeyeMbpRowSecondaryCta;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import po0.c0;
import po0.h0;
import po0.j0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001/B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020#0*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/row/f;", "Landroidx/lifecycle/r1;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "mapper", "Lcx/b;", "mbpNavigator", "Law/f;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;Lcx/b;Law/f;)V", "Ldx/c$b;", "row", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "D", "(Ldx/c$b;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/views/HawkeyeManageDetailsSectionView$d;", "Ldx/a;", "analyticsData", "Lbx/e;", "mbpData", "", "C", "(Ldx/a;Lbx/e;)V", "B", "Ldx/c;", "rowData", "A", "(Ldx/c;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/l;", "Lcx/b;", "Law/f;", "Landroidx/lifecycle/r0;", "_rowStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Ldx/d;", "_actionRowEvent", "Lpo0/c0;", "Landroidx/lifecycle/m0;", "z", "()Landroidx/lifecycle/m0;", "rowStateLiveData", "Lpo0/h0;", "y", "()Lpo0/h0;", "actionRowEvent", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends r1 {

    @NotNull
    private static final String VARIANT_NOT_PAIRED = "notPaired";

    @NotNull
    private final c0<dx.d> _actionRowEvent;

    @NotNull
    private final r0<HawkeyeManageDetailsSectionView.d> _rowStateLiveData;

    @NotNull
    private final aw.f analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l mapper;

    @NotNull
    private final cx.b mbpNavigator;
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.HawkeyeMBPBluetoothActionRowViewModel$transformRowDataToUiModel$rowModel$2$1", f = "HawkeyeMBPBluetoothActionRowViewModel.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ dx.c.VisibleRow $row;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(dx.c.VisibleRow visibleRow, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$row = visibleRow;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new c(this.$row, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f.this.C(this.$row.getAnalyticsData(), this.$row.getSelectedMbp().getInfo());
                c0 c0Var = f.this._actionRowEvent;
                dx.d.Reconnect reconnect = new dx.d.Reconnect(null, 1, null);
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
    public f(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.l lVar, @NotNull cx.b bVar, @NotNull aw.f fVar) {
        Intrinsics.checkNotNullParameter(lVar, "mapper");
        Intrinsics.checkNotNullParameter(bVar, "mbpNavigator");
        Intrinsics.checkNotNullParameter(fVar, "analyticsHelper");
        this.mapper = lVar;
        this.mbpNavigator = bVar;
        this.analyticsHelper = fVar;
        this._rowStateLiveData = new r0<>();
        this._actionRowEvent = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    private final void B(HawkeyeAnalyticsRowData analyticsData, HawkeyeMbpInfoWithDetails mbpData) {
        String id = analyticsData.getGuest().getId();
        boolean isPrimary = analyticsData.getGuest().getIsPrimary();
        this.analyticsHelper.d(aw.c.MAGIC_BAND_PLUS, isPrimary, analyticsData.b());
        this.mbpNavigator.a(new HawkeyeMbpNavigationDestination.PairScreen(new HawkeyePairingFlowActivity.HawkeyePairingData(id, mbpData.getBaseInfo().g(), mbpData.getBaseInfo().e(), mbpData.getBaseInfo().d(), mbpData.getBaseInfo().g(), "MAGIC_BAND_PLUS", true, isPrimary)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(HawkeyeAnalyticsRowData analyticsData, HawkeyeMbpInfoWithDetails mbpData) {
        this.analyticsHelper.e(aw.c.MAGIC_BAND_PLUS, analyticsData.getGuest().getIsPrimary(), analyticsData.b());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final HawkeyeManageDetailsSectionView.d D(final dx.c.VisibleRow row) throws NoWhenBranchMatchedException {
        dx.b rowWithButton;
        zr.b.e eVarG = row.getCmsContent().g();
        final dx.c.VisibleRow.HawkeyeSelectedMagicBandPlus selectedMbp = row.getSelectedMbp();
        if (selectedMbp.getInfo().getPhysicalDevice() != null) {
            int i = b.$EnumSwitchMapping$0[selectedMbp.getConnectionStatus().ordinal()];
            if (i == 1) {
                rowWithButton = new dx.b.RowWithEndTextAndIcon(eVarG.c(), null, eVarG.b().a().c(), eVarG.b().a().d().getText(), eVarG.b().a().d().getAccessibilityText(), null, 34, null);
            } else if (i == 2 || i == 3) {
                rowWithButton = new dx.b.RowWithButton(eVarG.c(), eVarG.b().c(), false, eVarG.b().b(), null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.a
                    public final Object invoke() {
                        return f.E();
                    }
                }, null, null, 208, null);
            } else if (i == 4) {
                rowWithButton = new dx.b.RowWithButton(eVarG.c(), eVarG.b().c(), true, eVarG.b().b(), null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.b
                    public final Object invoke() {
                        return f.F(this.a, row);
                    }
                }, null, null, 208, null);
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                zr.b.f.a aVarV = row.getCmsContent().v();
                rowWithButton = new dx.b.RowWithButton(aVarV.c(), aVarV.b(), true, aVarV.a().a(), null, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.c
                    public final Object invoke() {
                        return f.G(this.a, row, selectedMbp);
                    }
                }, null, null, 208, null);
            }
        } else {
            TextWithAccessibility textWithAccessibilityC = eVarG.c();
            TextWithAccessibility textWithAccessibilityC2 = eVarG.a().c();
            TextWithAccessibility textWithAccessibilityA = eVarG.a().a();
            Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.d
                public final Object invoke() {
                    return f.H(this.a, row, selectedMbp);
                }
            };
            final wr.e eVarB = eVarG.a().b();
            rowWithButton = new dx.b.RowWithButton(textWithAccessibilityC, textWithAccessibilityC2, true, textWithAccessibilityA, null, function0, eVarB != null ? new HawkeyeMbpRowSecondaryCta(eVarB.b(), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.row.e
                public final Object invoke() {
                    return f.I(this.a, eVarB);
                }
            }) : null, eVarG.a().d(), 16, null);
        }
        return this.mapper.a(rowWithButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(f fVar, dx.c.VisibleRow visibleRow) {
        kotlinx.coroutines.i.d(s1.a(fVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, fVar.new c(visibleRow, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(f fVar, dx.c.VisibleRow visibleRow, dx.c.VisibleRow.HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus) {
        fVar.B(visibleRow.getAnalyticsData(), hawkeyeSelectedMagicBandPlus.getInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(f fVar, dx.c.VisibleRow visibleRow, dx.c.VisibleRow.HawkeyeSelectedMagicBandPlus hawkeyeSelectedMagicBandPlus) {
        fVar.B(visibleRow.getAnalyticsData(), hawkeyeSelectedMagicBandPlus.getInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(f fVar, wr.e eVar) {
        fVar.mbpNavigator.a(new HawkeyeMbpNavigationDestination.ActiveFeaturesScreen(eVar.a(), VARIANT_NOT_PAIRED));
        return Unit.INSTANCE;
    }

    public void A(@NotNull dx.c rowData) {
        Intrinsics.checkNotNullParameter(rowData, "rowData");
        if (Intrinsics.areEqual(rowData, dx.c.a.INSTANCE)) {
            this._rowStateLiveData.setValue((Object) null);
        } else {
            if (!(rowData instanceof dx.c.VisibleRow)) {
                throw new NoWhenBranchMatchedException();
            }
            this._rowStateLiveData.setValue(D((dx.c.VisibleRow) rowData));
        }
    }

    @NotNull
    public h0<dx.d> y() {
        return this._actionRowEvent;
    }

    @NotNull
    public m0<HawkeyeManageDetailsSectionView.d> z() {
        return this._rowStateLiveData;
    }
}
