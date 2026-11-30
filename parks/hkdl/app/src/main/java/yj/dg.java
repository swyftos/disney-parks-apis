package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class dg implements pi.c {
    public final kotlinx.coroutines.l0 a;
    public final aj.c b;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.model.SessionEventProviderImpl", f = "SessionEventProviderImpl.kt", i = {0}, l = {40}, m = "synchronizeHeapBridge", n = {"actionEvent"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public ri.a j;
        public /* synthetic */ Object k;
        public int m;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= LinearLayoutManager.INVALID_OFFSET;
            return dg.this.a(null, null, this);
        }
    }

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.model.SessionEventProviderImpl$synchronizeHeapBridge$2", f = "SessionEventProviderImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSessionEventProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionEventProviderImpl.kt\ncom/contentsquare/android/analytics/internal/model/SessionEventProviderImpl$synchronizeHeapBridge$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,55:1\n8676#2,2:56\n9358#2,4:58\n*S KotlinDebug\n*F\n+ 1 SessionEventProviderImpl.kt\ncom/contentsquare/android/analytics/internal/model/SessionEventProviderImpl$synchronizeHeapBridge$2\n*L\n45#1:56,2\n45#1:58,4\n*E\n"})
    public static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        public final /* synthetic */ ri.a k;
        public final /* synthetic */ vi.a l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ri.a aVar, vi.a aVar2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = aVar;
            this.l = aVar2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return dg.this.new b(this.k, this.l, continuation);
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
        public final Object invokeSuspend(Object obj) {
            Map mapEmptyMap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ResultKt.throwOnFailure(obj);
            dg.this.b.f("Pushing screen view event: [ " + this.k + " ] through Heap");
            vi.a aVar = this.l;
            ri.a aVar2 = this.k;
            String str = ((b3) aVar2).o;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            long timestamp = aVar2.getTimestamp();
            ci.a[] aVarArr = ((b3) this.k).p;
            if (aVarArr != null) {
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(aVarArr.length), 16));
                for (ci.a aVar3 : aVarArr) {
                    Pair pair = TuplesKt.to(aVar3.getCom.baidu.platform.comapi.map.MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME java.lang.String(), aVar3.getValue());
                    mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            aVar.a(str2, timestamp, mapEmptyMap, ((b3) this.k).q);
            return Unit.INSTANCE;
        }
    }

    public dg() {
        kotlinx.coroutines.l0 l0VarA = kotlinx.coroutines.g1.a();
        Intrinsics.checkNotNullParameter(l0VarA, "backgroundDispatcher");
        this.a = l0VarA;
        this.b = new aj.c("SessionEventProviderImpl");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // pi.c
    public final Object a(vi.a aVar, ri.a aVar2, Continuation<? super ri.a> continuation) {
        a aVar3;
        if (continuation instanceof a) {
            aVar3 = (a) continuation;
            int i = aVar3.m;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar3.m = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar3 = new a(continuation);
            }
        } else {
            aVar3 = new a(continuation);
        }
        Object obj = aVar3.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar3.m;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ri.a aVar4 = aVar3.j;
            ResultKt.throwOnFailure(obj);
            return aVar4;
        }
        ResultKt.throwOnFailure(obj);
        if (aVar2 instanceof b3) {
            kotlinx.coroutines.l0 l0Var = this.a;
            b bVar = new b(aVar2, aVar, null);
            aVar3.j = aVar2;
            aVar3.m = 1;
            if (kotlinx.coroutines.i.g(l0Var, bVar, aVar3) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return aVar2;
    }

    @Override // pi.c
    public final boolean b(ri.a.AbstractC0243a<?> abstractC0243a) {
        Intrinsics.checkNotNullParameter(abstractC0243a, "builder");
        return (abstractC0243a instanceof b3.a) && ((b3.a) abstractC0243a).n;
    }

    @Override // pi.c
    public final boolean c(ri.a.AbstractC0243a<?> abstractC0243a) {
        Intrinsics.checkNotNullParameter(abstractC0243a, "builder");
        y2.a aVar = abstractC0243a instanceof y2.a ? (y2.a) abstractC0243a : null;
        if (aVar == null) {
            return false;
        }
        return aVar.k;
    }

    @Override // pi.c
    public final ri.a.AbstractC0243a<?> d(boolean z) {
        q7 q7VarD;
        y2.a aVar;
        uj.b bVarI = uj.b.i();
        if (bVarI == null || (q7VarD = bVarI.d()) == null || (aVar = (y2.a) q7.b(q7VarD, -2)) == null) {
            return null;
        }
        aVar.k = z;
        return aVar;
    }
}
