package com.disney.wdpro.facilityui.datasources.fetchers;

import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import java.util.List;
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
import ro.a0;
import ro.q;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/datasources/fetchers/a;", "", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "", "Lro/a0;", "properties", "Lkotlinx/coroutines/l0;", "backgroundDispatcher", "<init>", "(Lcom/disney/wdpro/facilityui/manager/n;Ljava/util/List;Lkotlinx/coroutines/l0;)V", "Lro/q;", "filter", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/event/e;", "c", "(Lro/q;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facilityui/manager/n;", "Ljava/util/List;", "Lkotlinx/coroutines/l0;", "getBackgroundDispatcher", "()Lkotlinx/coroutines/l0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final l0 backgroundDispatcher;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;

    @NotNull
    private final List<a0> properties;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.datasources.fetchers.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/n0;", "Lcom/disney/wdpro/facilityui/event/e;", "", "<anonymous>", "(Landroidx/lifecycle/n0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.facilityui.datasources.fetchers.CharactersFetcher$lookupCharacters$1", f = "CharactersFetcher.kt", i = {0}, l = {29}, m = "invokeSuspend", n = {"$this$liveData"}, s = {"L$0"}, v = 1)
    static final class C0005a extends SuspendLambda implements Function2<n0<com.disney.wdpro.facilityui.event.e>, Continuation<? super Unit>, Object> {
        final /* synthetic */ q $filter;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0005a(q qVar, Continuation<? super C0005a> continuation) {
            super(2, continuation);
            this.$filter = qVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(n0<com.disney.wdpro.facilityui.event.e> n0Var, Continuation<? super Unit> continuation) {
            return create(n0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0005a c0005a = a.this.new C0005a(this.$filter, continuation);
            c0005a.L$0 = obj;
            return c0005a;
        }

        public final Object invokeSuspend(Object obj) {
            n0 n0Var = (n0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.facilityui.util.f fVarL = a.this.facilityManager.l(this.$filter, a.this.properties, this.$filter.v1());
                Intrinsics.checkNotNullExpressionValue(fVarL, "lookupCharacters(...)");
                com.disney.wdpro.commons.livedata.g gVarE = com.disney.wdpro.commons.livedata.k.e(fVarL, false, 1, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(n0Var);
                this.label = 1;
                if (n0Var.a(gVarE, this) == coroutine_suspended) {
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
    public a(@NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull List<a0> list, @Named("ioDispatcher") @NotNull l0 l0Var) {
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(l0Var, "backgroundDispatcher");
        this.facilityManager = nVar;
        this.properties = list;
        this.backgroundDispatcher = l0Var;
    }

    @NotNull
    public final m0<com.disney.wdpro.facilityui.event.e> c(@NotNull q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return androidx.lifecycle.i.c(this.backgroundDispatcher, 0L, new C0005a(filter, null), 2, (Object) null);
    }
}
