package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import b00.b;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.opp.dine.common.d;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mv.k;
import pu.i;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity;", "Lcom/disney/wdpro/opp/dine/common/d;", "", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lb00/b;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lb00/b;", "viewModel", "Lpu/i;", "viewModelFactory", "Lpu/i;", "i2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRouterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,133:1\n65#2,2:134\n50#2:136\n67#2:137\n40#2,3:138\n43#2:142\n40#3:141\n*S KotlinDebug\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity\n*L\n52#1:134,2\n52#1:136\n52#1:137\n38#1:138,3\n38#1:142\n38#1:141\n*E\n"})
public final class MobileOrderRouterActivity extends d {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = k.a(new Function0() { // from class: b00.a
        public final Object invoke() {
            return MobileOrderRouterActivity.j2(this.a);
        }
    });
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    public static final b j2(MobileOrderRouterActivity mobileOrderRouterActivity) {
        mobileOrderRouterActivity.i2();
        return (b) v1.d(mobileOrderRouterActivity, (u1.c) null).a(b.class);
    }

    public final i<b> i2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.common.d
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        ((jy.b) application).a();
        throw null;
    }
}
