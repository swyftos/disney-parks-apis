package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DisneyUnchartedLearnMoreViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel$getScreenState$1", f = "DisneyUnchartedLearnMoreViewModel.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
final class DisneyUnchartedLearnMoreViewModel$getScreenState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DisneyUnchartedLearnMoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DisneyUnchartedLearnMoreViewModel$getScreenState$1(DisneyUnchartedLearnMoreViewModel disneyUnchartedLearnMoreViewModel, Continuation<? super DisneyUnchartedLearnMoreViewModel$getScreenState$1> continuation) {
        super(2, continuation);
        this.this$0 = disneyUnchartedLearnMoreViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DisneyUnchartedLearnMoreViewModel$getScreenState$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel$getScreenState$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyUnchartedLearnMoreViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template38;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.feature.disneyunchartedadventure.viewmodel.DisneyUnchartedLearnMoreViewModel$getScreenState$1$1", f = "DisneyUnchartedLearnMoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDisneyUnchartedLearnMoreViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyUnchartedLearnMoreViewModel.kt\ncom/disney/cruise/disneycruise/feature/disneyunchartedadventure/viewmodel/DisneyUnchartedLearnMoreViewModel$getScreenState$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Resource<? extends Template38>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisneyUnchartedLearnMoreViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DisneyUnchartedLearnMoreViewModel disneyUnchartedLearnMoreViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = disneyUnchartedLearnMoreViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(Resource<Template38> resource, Continuation<? super Unit> continuation) {
            return create(resource, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            GenericServiceDrivenScreenState.Loading error;
            Template415 stateAnalytics;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Resource.Success success = (Resource) this.L$0;
                MutableLiveData mutableLiveData = this.this$0._screenStateLiveData;
                if (success instanceof Resource.Loading) {
                    error = new GenericServiceDrivenScreenState.Loading((List) null, 1, (DefaultConstructorMarker) null);
                } else if (success instanceof Resource.Success) {
                    Resource.Success success2 = success;
                    Template38 template38 = (Template38) success2.getData();
                    if (template38 != null && (stateAnalytics = template38.getStateAnalytics()) != null) {
                        this.this$0.trackDisneyUnchartedAdventureState(stateAnalytics);
                    }
                    DisneyUnchartedLearnMoreViewModel disneyUnchartedLearnMoreViewModel = this.this$0;
                    Template38 template39 = (Template38) success2.getData();
                    disneyUnchartedLearnMoreViewModel.dismissAnalytics = template39 != null ? template39.getDismissAnalytics() : null;
                    error = this.this$0.buildDisneyUnchartedAdventureLearnMoreState((Template38) success2.getData());
                } else {
                    error = new GenericServiceDrivenScreenState.Error(this.this$0.buildDisneyUnchartedAdventureLearnMoreErrorRM());
                }
                mutableLiveData.postValue(error);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<Resource<Template38>> disneyUnchartedAdventureLearnMoreFlow = this.this$0.disneyUnchartedAdventureLearnMoreRepository.getDisneyUnchartedAdventureLearnMoreFlow();
            if (disneyUnchartedAdventureLearnMoreFlow != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (FlowKt.collectLatest(disneyUnchartedAdventureLearnMoreFlow, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
