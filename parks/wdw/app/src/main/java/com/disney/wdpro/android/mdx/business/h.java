package com.disney.wdpro.android.mdx.business;

import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.eservices_ui.commons.manager.ReservationRetriever;
import com.disney.wdpro.park.c7;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.List;
import javax.inject.Inject;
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
import kotlinx.coroutines.l0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/android/mdx/business/h;", "Lcom/disney/wdpro/park/c7;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "reservationRetriever", "Lkotlinx/coroutines/l0;", "coroutineDispatcher", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;Lkotlinx/coroutines/l0;)V", "Landroidx/lifecycle/m0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/service/model/resort/ResortItem;", "a", "()Landroidx/lifecycle/m0;", "b", "()Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ReservationRetriever;", "Lkotlinx/coroutines/l0;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class h implements c7 {

    @NotNull
    private final l0 coroutineDispatcher;

    @NotNull
    private final ReservationRetriever reservationRetriever;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/lifecycle/n0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/service/model/resort/ResortItem;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.android.mdx.business.MDXResortItemsProvider$getResortItems$1", f = "MDXResortItemsProvider.kt", i = {0}, l = {21}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<n0<List<? extends ResortItem>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<List<ResortItem>> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = h.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List reservationList = h.this.reservationRetriever.getReservationList();
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.emit(reservationList, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    @Inject
    public h(@NotNull ReservationRetriever reservationRetriever, @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(reservationRetriever, "reservationRetriever");
        Intrinsics.checkNotNullParameter(l0Var, "coroutineDispatcher");
        this.reservationRetriever = reservationRetriever;
        this.coroutineDispatcher = l0Var;
    }

    @NotNull
    public m0<List<ResortItem>> a() {
        return androidx.lifecycle.i.c(this.coroutineDispatcher, 0L, new a(null), 2, (Object) null);
    }

    @NotNull
    public List<ResortItem> b() {
        return this.reservationRetriever.getReservationList();
    }
}
