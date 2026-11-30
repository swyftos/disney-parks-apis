package com.disney.cruise.disneycruise.views;

import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppLifecycleHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002 \u0003*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00010\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.disney.cruise.disneycruise.views.AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1", f = "AppLifecycleHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Collection<? extends SubscriptionList>>, Object> {
    int label;
    final /* synthetic */ AppLifecycleHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1(AppLifecycleHandler appLifecycleHandler, Continuation<? super AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1> continuation) {
        super(2, continuation);
        this.this$0 = appLifecycleHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Collection<? extends SubscriptionList>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Collection<SubscriptionList>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Collection<SubscriptionList>> continuation) {
        return ((AppLifecycleHandler$checkSubscriptionAndLaunchCount$1$umSubscriptionsList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.this$0.umManager.fetchNotificationPreferencesByTag(ResourceProvider.getString$default(this.this$0.resourceProvider, R.string.umSwidTag, null, 2, null)).get();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
