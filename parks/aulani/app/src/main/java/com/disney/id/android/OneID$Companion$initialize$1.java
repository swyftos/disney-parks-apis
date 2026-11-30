package com.disney.id.android;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$1", f = "OneID.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class OneID$Companion$initialize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Config $config;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $country;
    final /* synthetic */ OneIDListener $delegate;
    final /* synthetic */ String $externalRefreshToken;
    final /* synthetic */ OneIDStateCallback $stateCallback;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneID$Companion$initialize$1(Config config, String str, OneIDListener oneIDListener, Context context, String str2, OneIDStateCallback oneIDStateCallback, Continuation<? super OneID$Companion$initialize$1> continuation) {
        super(2, continuation);
        this.$config = config;
        this.$country = str;
        this.$delegate = oneIDListener;
        this.$context = context;
        this.$externalRefreshToken = str2;
        this.$stateCallback = oneIDStateCallback;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneID$Companion$initialize$1(this.$config, this.$country, this.$delegate, this.$context, this.$externalRefreshToken, this.$stateCallback, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OneID.INSTANCE.initialize(this.$config, this.$country, this.$delegate, this.$context, this.$externalRefreshToken, this.$stateCallback);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
