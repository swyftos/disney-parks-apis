package com.disney.wdpro.dine.mvvm.dfm;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.dine.service.manager.cms.DineCMSManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.k;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/dfm/DineDownScreenViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "dineCmsManager", "<init>", "(Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;)V", "", "fetchCmsData", "()V", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/mvvm/dfm/DFMLoadingState;", "dfmLoadingStateLiveData", "Landroidx/lifecycle/r0;", "getDfmLoadingStateLiveData", "()Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/dine/service/manager/cms/DineCMSManager$CMSDataEvent;", "cmsRequestLiveData", "getCmsRequestLiveData", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineDownScreenViewModel extends r1 {

    @NotNull
    private final r0<DineCMSManager.CMSDataEvent> cmsRequestLiveData;

    @NotNull
    private final r0<DFMLoadingState> dfmLoadingStateLiveData;

    @NotNull
    private final DineCMSManager dineCmsManager;

    /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.dfm.DineDownScreenViewModel$fetchCmsData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dine.mvvm.dfm.DineDownScreenViewModel$fetchCmsData$1", f = "DineDownScreenViewModel.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.dfm.DineDownScreenViewModel$fetchCmsData$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dine.mvvm.dfm.DineDownScreenViewModel$fetchCmsData$1$1", f = "DineDownScreenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ DineDownScreenViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00371(DineDownScreenViewModel dineDownScreenViewModel, Continuation<? super C00371> continuation) {
                super(2, continuation);
                this.this$0 = dineDownScreenViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00371(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getDfmLoadingStateLiveData().setValue(DFMLoadingState.LOADING);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DineDownScreenViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                p2 p2VarC = g1.c();
                C00371 c00371 = new C00371(DineDownScreenViewModel.this, null);
                this.label = 1;
                if (i.g(p2VarC, c00371, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DineCMSManager.CMSDataEvent cMSDataEventFetchCMSContentSynchronously = DineDownScreenViewModel.this.dineCmsManager.fetchCMSContentSynchronously();
            DineDownScreenViewModel.this.getCmsRequestLiveData().postValue(cMSDataEventFetchCMSContentSynchronously);
            if (cMSDataEventFetchCMSContentSynchronously.isSuccess()) {
                DineDownScreenViewModel.this.getDfmLoadingStateLiveData().postValue(DFMLoadingState.LOADED);
            } else {
                DineDownScreenViewModel.this.getDfmLoadingStateLiveData().postValue(DFMLoadingState.ERROR);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public DineDownScreenViewModel(@NotNull DineCMSManager dineCMSManager) {
        Intrinsics.checkNotNullParameter(dineCMSManager, "dineCmsManager");
        this.dineCmsManager = dineCMSManager;
        this.dfmLoadingStateLiveData = new r0<>();
        this.cmsRequestLiveData = new r0<>();
    }

    public final void fetchCmsData() {
        k.d(s1.a(this), g1.b(), null, new AnonymousClass1(null), 2, null);
    }

    @NotNull
    public final r0<DineCMSManager.CMSDataEvent> getCmsRequestLiveData() {
        return this.cmsRequestLiveData;
    }

    @NotNull
    public final r0<DFMLoadingState> getDfmLoadingStateLiveData() {
        return this.dfmLoadingStateLiveData;
    }
}
