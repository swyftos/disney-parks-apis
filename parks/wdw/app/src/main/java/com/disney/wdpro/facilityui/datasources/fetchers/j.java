package com.disney.wdpro.facilityui.datasources.fetchers;

import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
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

/* JADX INFO: loaded from: classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/j;", "", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;Lkotlinx/coroutines/l0;)V", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "selectedCategoryItem", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "a", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/p;", "b", "()Lcom/disney/wdpro/facilityui/manager/p;", "Lkotlinx/coroutines/l0;", "getBackgroundDispatcher", "()Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final p facilityManager;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.FinderFiltersFetcher$fetchFilters$1", f = "FinderFiltersFetcher.kt", i = {0}, l = {26}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<n0<FilterState>, Continuation<? super Unit>, Object> {
        final /* synthetic */ CategoryListItem $selectedCategoryItem;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CategoryListItem categoryListItem, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$selectedCategoryItem = categoryListItem;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<FilterState> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = j.this.new a(this.$selectedCategoryItem, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FilterState filterState = j.this.getFacilityManager().k(this.$selectedCategoryItem).get();
                Intrinsics.checkNotNullExpressionValue(filterState, "get(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.emit(filterState, this) == coroutine_suspended) {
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
    public j(@NotNull p pVar, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.facilityManager = pVar;
        this.backgroundDispatcher = l0Var;
    }

    @NotNull
    public final m0<FilterState> a(@NotNull CategoryListItem selectedCategoryItem) {
        Intrinsics.checkNotNullParameter(selectedCategoryItem, "selectedCategoryItem");
        return androidx.lifecycle.i.c(this.backgroundDispatcher, 0L, new a(selectedCategoryItem, null), 2, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final p getFacilityManager() {
        return this.facilityManager;
    }
}
