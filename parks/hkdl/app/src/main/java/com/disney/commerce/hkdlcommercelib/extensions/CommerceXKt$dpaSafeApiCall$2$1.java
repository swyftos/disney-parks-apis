package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.models.enums.IntentRequest;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.login.views.SignInActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt$dpaSafeApiCall$2$1", f = "CommerceX.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CommerceXKt$dpaSafeApiCall$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ HKDLBaseFragment<?> $fragment;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CommerceXKt$dpaSafeApiCall$2$1(HKDLBaseFragment<?> hKDLBaseFragment, Continuation<? super CommerceXKt$dpaSafeApiCall$2$1> continuation) {
        super(2, continuation);
        this.$fragment = hKDLBaseFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommerceXKt$dpaSafeApiCall$2$1(this.$fragment, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Intent intent = (Intent) SignInActivity.Companion.createNavigationEntry(this.$fragment.requireContext(), (LightBoxNavigationEntry) null).getTarget();
        intent.putExtra("KEY_LOGIN_CHANNEL", CommerceConstants.CHANNEL_CODE_HYBRID_DPA);
        intent.putExtra(MaintenanceActivity.KEY_MAINTENANCE_DOMAIN, MaintenanceDomain.COMMERCE);
        HKDLBaseFragment<?> hKDLBaseFragment = this.$fragment;
        Intrinsics.checkNotNull(intent);
        hKDLBaseFragment.launchForResult(intent, IntentRequest.login.ordinal());
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
