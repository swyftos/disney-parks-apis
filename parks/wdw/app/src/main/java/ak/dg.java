package ak;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class dg implements ri.c {

    @NotNull
    public final kotlinx.coroutines.l0 a;

    @NotNull
    public final cj.c b;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.model.SessionEventProviderImpl", f = "SessionEventProviderImpl.kt", i = {0}, l = {40}, m = "synchronizeHeapBridge", n = {"actionEvent"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public ti.a o;
        public /* synthetic */ Object p;
        public int r;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return dg.this.b(null, null, this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.model.SessionEventProviderImpl$synchronizeHeapBridge$2", f = "SessionEventProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSessionEventProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionEventProviderImpl.kt\ncom/contentsquare/android/analytics/internal/model/SessionEventProviderImpl$synchronizeHeapBridge$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,55:1\n8676#2,2:56\n9358#2,4:58\n*S KotlinDebug\n*F\n+ 1 SessionEventProviderImpl.kt\ncom/contentsquare/android/analytics/internal/model/SessionEventProviderImpl$synchronizeHeapBridge$2\n*L\n45#1:56,2\n45#1:58,4\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ti.a p;
        public final /* synthetic */ xi.a q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ti.a aVar, xi.a aVar2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = aVar;
            this.q = aVar2;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return dg.this.new b(this.p, this.q, continuation);
        }

        public final Object invoke(Object obj, Object obj2) {
            return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Map mapEmptyMap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            dg.this.b.f("Pushing screen view event: [ " + this.p + " ] through Heap");
            xi.a aVar = this.q;
            ti.a aVar2 = this.p;
            String str = ((b3) aVar2).o;
            if (str == null) {
                str = ResidentOffersDataFactory.EMPTY_STRING;
            }
            String str2 = str;
            long timestamp = aVar2.getTimestamp();
            ei.a[] aVarArr = ((b3) this.p).p;
            if (aVarArr != null) {
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(aVarArr.length), 16));
                for (ei.a aVar3 : aVarArr) {
                    Pair pair = TuplesKt.to(aVar3.getName(), aVar3.getValue());
                    mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            aVar.a(str2, timestamp, mapEmptyMap, ((b3) this.p).q);
            return Unit.INSTANCE;
        }
    }

    public dg() {
        kotlinx.coroutines.l0 l0VarA = kotlinx.coroutines.g1.a();
        Intrinsics.checkNotNullParameter(l0VarA, "backgroundDispatcher");
        this.a = l0VarA;
        this.b = new cj.c("SessionEventProviderImpl");
    }

    @Override // ri.c
    public final boolean a(@NotNull ti.a.AbstractC0313a<?> abstractC0313a) {
        Intrinsics.checkNotNullParameter(abstractC0313a, "builder");
        return (abstractC0313a instanceof b3.a) && ((b3.a) abstractC0313a).n;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ri.c
    @Nullable
    public final Object b(@NotNull xi.a aVar, @NotNull ti.a aVar2, @NotNull Continuation<? super ti.a> continuation) {
        a aVar3;
        if (continuation instanceof a) {
            aVar3 = (a) continuation;
            int i = aVar3.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar3.r = i - Integer.MIN_VALUE;
            } else {
                aVar3 = new a(continuation);
            }
        } else {
            aVar3 = new a(continuation);
        }
        Object obj = aVar3.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar3.r;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ti.a aVar4 = aVar3.o;
            ResultKt.throwOnFailure(obj);
            return aVar4;
        }
        ResultKt.throwOnFailure(obj);
        if (aVar2 instanceof b3) {
            kotlinx.coroutines.l0 l0Var = this.a;
            b bVar = new b(aVar2, aVar, null);
            aVar3.o = aVar2;
            aVar3.r = 1;
            if (kotlinx.coroutines.i.g(l0Var, bVar, aVar3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return aVar2;
    }

    @Override // ri.c
    public final boolean c(@NotNull ti.a.AbstractC0313a<?> abstractC0313a) {
        Intrinsics.checkNotNullParameter(abstractC0313a, "builder");
        y2.a aVar = abstractC0313a instanceof y2.a ? (y2.a) abstractC0313a : null;
        if (aVar == null) {
            return false;
        }
        return aVar.k;
    }

    @Override // ri.c
    @Nullable
    public final ti.a.AbstractC0313a<?> d(boolean z) {
        q7 q7VarD;
        y2.a aVar;
        wj.b bVarI = wj.b.i();
        if (bVarI == null || (q7VarD = bVarI.d()) == null || (aVar = (y2.a) q7.b(q7VarD, -2)) == null) {
            return null;
        }
        aVar.k = z;
        return aVar;
    }
}
