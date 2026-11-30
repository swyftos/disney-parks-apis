package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardsWriter;
import dp.g;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.dashsecure.DashSecureSource$onRefreshRequested$1$1", f = "DashSecureSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
@SourceDebugExtension({"SMAP\nDashSecureSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashSecureSource.kt\ncom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureSource$onRefreshRequested$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,514:1\n1#2:515\n*E\n"})
final class DashSecureSource$onRefreshRequested$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<List<String>> $copyOfModules;
    final /* synthetic */ ConcurrentHashMap.KeySetView<String, Boolean> $modulesToKeep;
    final /* synthetic */ g<DashSecureConfigDto> $result;
    final /* synthetic */ CardsWriter $writer;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DashSecureSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DashSecureSource$onRefreshRequested$1$1(DashSecureSource dashSecureSource, ConcurrentHashMap.KeySetView<String, Boolean> keySetView, CardsWriter cardsWriter, Ref.ObjectRef<List<String>> objectRef, g<DashSecureConfigDto> gVar, Continuation<? super DashSecureSource$onRefreshRequested$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dashSecureSource;
        this.$modulesToKeep = keySetView;
        this.$writer = cardsWriter;
        this.$copyOfModules = objectRef;
        this.$result = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(DashSecureSource dashSecureSource, ConcurrentHashMap.KeySetView keySetView, CardsWriter cardsWriter, Ref.ObjectRef objectRef, DashSecureCardDto dashSecureCardDto, String str) {
        List list;
        DashSecureCardModuleDto module;
        if (((dashSecureCardDto == null || (module = dashSecureCardDto.getModule()) == null) ? null : module.getOrderingId()) != null) {
            DashSecureCardModuleDto module2 = dashSecureCardDto.getModule();
            Intrinsics.checkNotNull(module2);
            String orderingId = module2.getOrderingId();
            Intrinsics.checkNotNull(orderingId);
            CardItem cardItemBuildCardItem = dashSecureSource.buildCardItem(module2);
            if (cardItemBuildCardItem != null) {
                keySetView.add(orderingId);
                cardsWriter.upsert(cardItemBuildCardItem);
            } else {
                keySetView.remove(orderingId);
                cardsWriter.delete(orderingId);
            }
        }
        Intrinsics.checkNotNull(keySetView);
        synchronized (keySetView) {
            list = CollectionsKt.toList(keySetView);
        }
        objectRef.element = list;
        super/*com.disney.wdpro.park.dashboard.sources.r*/.deleteCardItemsByGroupId(cardsWriter, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ConcurrentHashMap.KeySetView keySetView, CardsWriter cardsWriter, DashSecureCardDto dashSecureCardDto) {
        DashSecureCardModuleDto module;
        String orderingId = (dashSecureCardDto == null || (module = dashSecureCardDto.getModule()) == null) ? null : module.getOrderingId();
        if (m.b(orderingId)) {
            keySetView.remove(orderingId);
            cardsWriter.delete(orderingId);
        }
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DashSecureSource$onRefreshRequested$1$1 dashSecureSource$onRefreshRequested$1$1 = new DashSecureSource$onRefreshRequested$1$1(this.this$0, this.$modulesToKeep, this.$writer, this.$copyOfModules, this.$result, continuation);
        dashSecureSource$onRefreshRequested$1$1.L$0 = obj;
        return dashSecureSource$onRefreshRequested$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final DashSecureSource dashSecureSource = this.this$0;
        final ConcurrentHashMap.KeySetView<String, Boolean> keySetView = this.$modulesToKeep;
        final CardsWriter cardsWriter = this.$writer;
        final Ref.ObjectRef<List<String>> objectRef = this.$copyOfModules;
        Function2 function2 = new Function2() { // from class: com.disney.wdpro.park.dashboard.module.dashsecure.b
            public final Object invoke(Object obj4, Object obj5) {
                return DashSecureSource$onRefreshRequested$1$1.invokeSuspend$lambda$0(dashSecureSource, keySetView, cardsWriter, objectRef, (DashSecureCardDto) obj4, (String) obj5);
            }
        };
        final ConcurrentHashMap.KeySetView<String, Boolean> keySetView2 = this.$modulesToKeep;
        final CardsWriter cardsWriter2 = this.$writer;
        Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.module.dashsecure.c
            public final Object invoke(Object obj4) {
                return DashSecureSource$onRefreshRequested$1$1.invokeSuspend$lambda$1(keySetView2, cardsWriter2, (DashSecureCardDto) obj4);
            }
        };
        List list = this.this$0.orchestrators;
        DashSecureSource dashSecureSource2 = this.this$0;
        g<DashSecureConfigDto> gVar = this.$result;
        synchronized (list) {
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNull(gVar);
                dashSecureSource2.initListenerOrchestrator(gVar, function2, function1);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                dashSecureSource2.orchestrators.clear();
                g gVarB = dashSecureSource2.dashSecureConfigPublicDao.b();
                if (gVarB == null) {
                    dashSecureSource2.crashHelper.recordHandledException(new Exception(DashSecureSource.ERROR_INIT_MESSAGE, th2));
                } else {
                    try {
                        dashSecureSource2.initListenerOrchestrator(gVarB, function2, function1);
                        obj3 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion3 = Result.Companion;
                        obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    Throwable th4 = Result.exceptionOrNull-impl(obj3);
                    if (th4 != null) {
                        dashSecureSource2.crashHelper.recordHandledException(new Exception(DashSecureSource.ERROR_INIT_MESSAGE, th4));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
