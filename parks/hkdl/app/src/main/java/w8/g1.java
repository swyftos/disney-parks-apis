package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003Bd\u0012[\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014Ri\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00160\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lw8/g1;", "T1", "T2", "", "Lkotlin/Function4;", "Lkotlin/ParameterName;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "t1", "t2", "Lw8/h;", "updateFrom", "Lkotlin/coroutines/Continuation;", "", "send", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "value", "a", "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function4;", "Lkotlinx/coroutines/x;", "b", "Lkotlinx/coroutines/x;", "initialDispatched", "Lrn0/a;", "c", "Lrn0/a;", "lock", "", com.baidu.mapsdkplatform.comapi.d.a, "[Lkotlinx/coroutines/x;", "valueReceived", "e", "[Ljava/lang/Object;", "values", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,224:1\n120#2,8:225\n129#2:237\n12744#3,2:233\n18987#3,2:235\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n*L\n195#1:225,8\n195#1:237\n196#1:233,2\n199#1:235,2\n*E\n"})
public final class g1<T1, T2> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function4<T1, T2, h, Continuation<? super Unit>, Object> send;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final kotlinx.coroutines.x<Unit> initialDispatched;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final rn0.a lock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final kotlinx.coroutines.x<Unit>[] valueReceived;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Object[] values;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.UnbatchedFlowCombiner", f = "FlowExt.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {190, 230, 207}, m = "onNext", n = {"this", "value", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "this", "value", "$this$withLock_u24default$iv", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1"})
    static final class a extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        int m;
        /* synthetic */ Object n;
        final /* synthetic */ g1<T1, T2> o;
        int p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g1<T1, T2> g1Var, Continuation<? super a> continuation) {
            super(continuation);
            this.o = g1Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.p |= LinearLayoutManager.INVALID_OFFSET;
            return this.o.a(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g1(Function4<? super T1, ? super T2, ? super h, ? super Continuation<? super Unit>, ? extends Object> function4) {
        Intrinsics.checkNotNullParameter(function4, "send");
        this.send = function4;
        this.initialDispatched = kotlinx.coroutines.z.b((f2) null, 1, (Object) null);
        this.lock = rn0.g.b(false, 1, (Object) null);
        kotlinx.coroutines.x<Unit>[] xVarArr = new kotlinx.coroutines.x[2];
        for (int i = 0; i < 2; i++) {
            xVarArr[i] = kotlinx.coroutines.z.b((f2) null, 1, (Object) null);
        }
        this.valueReceived = xVarArr;
        Object[] objArr = new Object[2];
        for (int i2 = 0; i2 < 2; i2++) {
            objArr[i2] = n.a;
        }
        this.values = objArr;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x00b3, LOOP:0: B:33:0x00a4->B:37:0x00b0, LOOP_END, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[Catch: all -> 0x00b3, LOOP:1: B:42:0x00bf->B:46:0x00cb, LOOP_END, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d0 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:32:0x009f, B:34:0x00a6, B:41:0x00b9, B:43:0x00c1, B:46:0x00cb, B:48:0x00d0, B:52:0x00da, B:50:0x00d5, B:51:0x00d8, B:37:0x00b0), top: B:62:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, Object obj, Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        g1<T1, T2> g1Var;
        int i2;
        rn0.a aVar2;
        Throwable th2;
        rn0.a aVar3;
        Object[] objArr;
        int length;
        int i3;
        boolean z;
        Object[] objArr2;
        int length2;
        int i4;
        h hVar;
        Function4<T1, T2, h, Continuation<? super Unit>, Object> function4;
        Object obj2;
        Object obj3;
        g1<T1, T2> g1Var2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i5 = aVar.p;
            if ((i5 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar.p = i5 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj4 = aVar.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = aVar.p;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj4);
            if (this.valueReceived[i].isCompleted()) {
                kotlinx.coroutines.x<Unit> xVar = this.initialDispatched;
                aVar.j = this;
                aVar.k = obj;
                aVar.m = i;
                aVar.p = 1;
                if (xVar.await(aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            this.valueReceived[i].s(Unit.INSTANCE);
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar3 = (rn0.a) aVar.k;
                    g1Var2 = (g1) aVar.j;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        g1Var2.initialDispatched.s(Unit.INSTANCE);
                        Unit unit = Unit.INSTANCE;
                        aVar3.k((Object) null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        aVar3.k((Object) null);
                        throw th2;
                    }
                }
                i2 = aVar.m;
                aVar2 = (rn0.a) aVar.l;
                obj = aVar.k;
                g1Var = (g1) aVar.j;
                ResultKt.throwOnFailure(obj4);
                try {
                    objArr = g1Var.values;
                    length = objArr.length;
                    i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            z = false;
                            break;
                        }
                        if (objArr[i3] == n.a) {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    objArr2 = g1Var.values;
                    objArr2[i2] = obj;
                    length2 = objArr2.length;
                    i4 = 0;
                    while (true) {
                        if (i4 < length2) {
                            if (z) {
                                hVar = h.INITIAL;
                            } else if (i2 == 0) {
                                hVar = h.RECEIVER;
                            } else {
                                hVar = h.OTHER;
                            }
                            function4 = g1Var.send;
                            Object[] objArr3 = g1Var.values;
                            obj2 = objArr3[0];
                            obj3 = objArr3[1];
                            aVar.j = g1Var;
                            aVar.k = aVar2;
                            aVar.l = null;
                            aVar.p = 3;
                            if (function4.invoke(obj2, obj3, hVar, aVar) != coroutine_suspended) {
                                aVar3 = aVar2;
                                g1Var2 = g1Var;
                                g1Var2.initialDispatched.s(Unit.INSTANCE);
                                break;
                            }
                            return coroutine_suspended;
                        }
                        if (objArr2[i4] == n.a) {
                            aVar3 = aVar2;
                            break;
                        }
                        i4++;
                    }
                    Unit unit2 = Unit.INSTANCE;
                    aVar3.k((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    rn0.a aVar4 = aVar2;
                    th2 = th4;
                    aVar3 = aVar4;
                    aVar3.k((Object) null);
                    throw th2;
                }
            }
            i = aVar.m;
            obj = aVar.k;
            this = (g1) aVar.j;
            ResultKt.throwOnFailure(obj4);
        }
        rn0.a aVar5 = this.lock;
        aVar.j = this;
        aVar.k = obj;
        aVar.l = aVar5;
        aVar.m = i;
        aVar.p = 2;
        if (aVar5.i((Object) null, aVar) != coroutine_suspended) {
            g1Var = this;
            i2 = i;
            aVar2 = aVar5;
            objArr = g1Var.values;
            length = objArr.length;
            i3 = 0;
            while (true) {
                if (i3 < length) {
                    z = false;
                    break;
                }
                if (objArr[i3] == n.a) {
                    z = true;
                    break;
                }
                i3++;
            }
            objArr2 = g1Var.values;
            objArr2[i2] = obj;
            length2 = objArr2.length;
            i4 = 0;
            while (true) {
                if (i4 < length2) {
                    if (z) {
                        hVar = h.INITIAL;
                    } else if (i2 == 0) {
                        hVar = h.RECEIVER;
                    } else {
                        hVar = h.OTHER;
                    }
                    function4 = g1Var.send;
                    Object[] objArr4 = g1Var.values;
                    obj2 = objArr4[0];
                    obj3 = objArr4[1];
                    aVar.j = g1Var;
                    aVar.k = aVar2;
                    aVar.l = null;
                    aVar.p = 3;
                    if (function4.invoke(obj2, obj3, hVar, aVar) != coroutine_suspended) {
                        aVar3 = aVar2;
                        g1Var2 = g1Var;
                        g1Var2.initialDispatched.s(Unit.INSTANCE);
                        break;
                    }
                } else {
                    if (objArr2[i4] == n.a) {
                        aVar3 = aVar2;
                        break;
                    }
                    i4++;
                }
            }
            Unit unit3 = Unit.INSTANCE;
            aVar3.k((Object) null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
