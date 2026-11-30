package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.PinsAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyResortItem;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.ResortCheckInRepositoryImpl$fetchResortItemList$2", f = "ResortCheckInRepositoryImpl.kt", i = {}, l = {PinsAdapter.ITEM_GUEST_PIN_HEADER}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ResortCheckInRepositoryImpl$fetchResortItemList$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<? extends DisneyResortItem>>>, Object> {
    int label;
    final /* synthetic */ ResortCheckInRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ResortCheckInRepositoryImpl$fetchResortItemList$2(ResortCheckInRepositoryImpl resortCheckInRepositoryImpl, Continuation<? super ResortCheckInRepositoryImpl$fetchResortItemList$2> continuation) {
        super(1, continuation);
        this.this$0 = resortCheckInRepositoryImpl;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ResortCheckInRepositoryImpl$fetchResortItemList$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo36getReservationListAsyncIoAF18A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ResortManager resortManager = this.this$0.resortManager;
            this.label = 1;
            objMo36getReservationListAsyncIoAF18A = resortManager.mo36getReservationListAsyncIoAF18A(this);
            if (objMo36getReservationListAsyncIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo36getReservationListAsyncIoAF18A = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo36getReservationListAsyncIoAF18A);
    }

    public final Object invoke(Continuation<? super Result<? extends List<? extends DisneyResortItem>>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
