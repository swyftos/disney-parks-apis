package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.support.dashboard.Constraints;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B$\b\u0007\u0012\u0019\b\u0001\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/d;", "", "", "", "Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "sources", "<init>", "(Ljava/util/Map;)V", "key", "b", "(Ljava/lang/String;)Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "", "c", "(Lcom/disney/wdpro/support/dashboard/Constraints;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()Ljava/util/Map;", "Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, c> sources;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.ClientCardSources$refresh$2", f = "ClientCardSources.kt", i = {0, 0, 0, 0, 0}, l = {29}, m = "invokeSuspend", n = {"$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-ClientCardSources$refresh$2$1"}, s = {"L$0", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nClientCardSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientCardSources.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/ClientCardSources$refresh$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1869#2,2:37\n*S KotlinDebug\n*F\n+ 1 ClientCardSources.kt\ncom/disney/wdpro/park/dashboard/module/onboarding/ClientCardSources$refresh$2\n*L\n29#1:37,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Constraints $constraints;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Constraints constraints, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$constraints = constraints;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(this.$constraints, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Iterator it;
            Iterable iterable;
            Constraints constraints;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Collection collectionValues = d.this.sources.values();
                Constraints constraints2 = this.$constraints;
                it = collectionValues.iterator();
                iterable = collectionValues;
                constraints = constraints2;
                i = 0;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = this.I$0;
                it = (Iterator) this.L$2;
                constraints = (Constraints) this.L$1;
                iterable = (Iterable) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                c cVar = (c) next;
                this.L$0 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$1 = constraints;
                this.L$2 = it;
                this.L$3 = SpillingKt.nullOutSpilledVariable(next);
                this.L$4 = SpillingKt.nullOutSpilledVariable(cVar);
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 1;
                if (cVar.d(constraints, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public d(@Named("ClientCardSourceMap") @NotNull Map<String, c> map) {
        Intrinsics.checkNotNullParameter(map, "sources");
        this.sources = map;
    }

    @NotNull
    public final c b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (c) MapsKt.getValue(this.sources, key);
    }

    @Nullable
    public final Object c(@NotNull Constraints constraints, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new a(constraints, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @NotNull
    public final Map<String, c> d() {
        return this.sources;
    }
}
