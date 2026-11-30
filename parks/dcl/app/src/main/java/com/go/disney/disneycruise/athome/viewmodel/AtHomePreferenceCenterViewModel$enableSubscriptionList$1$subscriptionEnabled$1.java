package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.messaging.model.SubscriptionList;
import com.go.disney.disneycruise.athome.utils.UMUtils;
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

/* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Continuation<? super AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1> continuation) {
        super(2, continuation);
        this.this$0 = atHomePreferenceCenterViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((AtHomePreferenceCenterViewModel$enableSubscriptionList$1$subscriptionEnabled$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Collection<SubscriptionList> collection = this.this$0.umSubscriptionsList;
            if (collection != null) {
                AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel = this.this$0;
                SubscriptionList recommendationsAndOffersList = UMUtils.INSTANCE.getRecommendationsAndOffersList(collection);
                if (recommendationsAndOffersList != null) {
                    return atHomePreferenceCenterViewModel.umManager.enableSubscriptionList(recommendationsAndOffersList).get();
                }
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
