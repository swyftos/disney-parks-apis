package com.disney.wdpro.opp.dine.mvvm.warning.presentation;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import c00.b;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.mvvm.warning.presentation.MobileOrderAlcoholWarningActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.k;
import pu.i;
import rx.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "finish", "Lc00/b;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lc00/b;", "viewModel", "Lpu/i;", "viewModelFactory", "Lpu/i;", "S1", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "", "state", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderAlcoholWarningActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderAlcoholWarningActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,92:1\n40#2,3:93\n43#2:97\n40#3:96\n1282#4,6:98\n85#5:104\n*S KotlinDebug\n*F\n+ 1 MobileOrderAlcoholWarningActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/warning/presentation/MobileOrderAlcoholWarningActivity\n*L\n38#1:93,3\n38#1:97\n38#1:96\n60#1:98,6\n52#1:104\n*E\n"})
public final class MobileOrderAlcoholWarningActivity extends d {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: c00.a
        public final Object invoke() {
            return MobileOrderAlcoholWarningActivity.T1(this.a);
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final b T1(MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity) {
        mobileOrderAlcoholWarningActivity.S1();
        return (b) v1.d(mobileOrderAlcoholWarningActivity, (u1.c) null).a(b.class);
    }

    public final i<b> S1() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        overridePendingTransition(a.do_nothing, a.pull_down_to_bottom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        ((jy.b) application).a();
        throw null;
    }
}
