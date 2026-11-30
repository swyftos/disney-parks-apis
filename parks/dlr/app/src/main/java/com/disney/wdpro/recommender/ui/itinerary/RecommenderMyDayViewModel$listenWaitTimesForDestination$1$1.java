package com.disney.wdpro.recommender.ui.itinerary;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.ui.itinerary.RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1", f = "RecommenderMyDayViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {406}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "waitTimeInfo", "$this$forEach$iv", "element$iv", "itineraryItem", "$i$f$forEach", "$i$a$-forEach-RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1", "$i$f$forEach", "$i$a$-forEach-RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
@SourceDebugExtension({"SMAP\nRecommenderMyDayViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1869#2:426\n1869#2,2:427\n1870#2:429\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayViewModel.kt\ncom/disney/wdpro/recommender/ui/itinerary/RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1\n*L\n403#1:426\n404#1:427,2\n403#1:429\n*E\n"})
final class RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ com.disney.wdpro.dash.g<WaitTimeInfo> $waitTimes;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ RecommenderMyDayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1(com.disney.wdpro.dash.g<WaitTimeInfo> gVar, RecommenderMyDayViewModel recommenderMyDayViewModel, Continuation<? super RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1> continuation) {
        super(2, continuation);
        this.$waitTimes = gVar;
        this.this$0 = recommenderMyDayViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1(this.$waitTimes, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List items;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.dash.g<WaitTimeInfo> gVar = this.$waitTimes;
            if (gVar != null) {
                RecommenderMyDayViewModel recommenderMyDayViewModel = this.this$0;
                for (Object obj2 : gVar) {
                    WaitTimeInfo waitTimeInfo = (WaitTimeInfo) obj2;
                    RecommenderGenieDay recommenderGenieDay = recommenderMyDayViewModel.genieDay;
                    if (recommenderGenieDay == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("genieDay");
                        recommenderGenieDay = null;
                    }
                    RecommenderItinerary itinerary = recommenderGenieDay.getItinerary();
                    if (itinerary != null && (items = itinerary.getItems()) != null) {
                        List list = items;
                        for (Object obj3 : list) {
                            ItineraryItem itineraryItem = (ItineraryItem) obj3;
                            if (StringsKt.equals$default(itineraryItem.getExperienceId(), waitTimeInfo.getFacilityId(), false, 2, (Object) null) && itineraryItem.getItemType() == ItineraryItem.ItemType.STANDBY) {
                                p2 p2VarC = g1.c();
                                RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1 recommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1 = new RecommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1(recommenderMyDayViewModel, null);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(waitTimeInfo);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(list);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(obj3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(itineraryItem);
                                this.I$0 = 0;
                                this.I$1 = 0;
                                this.I$2 = 0;
                                this.I$3 = 0;
                                this.label = 1;
                                if (kotlinx.coroutines.i.g(p2VarC, recommenderMyDayViewModel$listenWaitTimesForDestination$1$1$1$1$1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
