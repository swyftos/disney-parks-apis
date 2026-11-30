package androidx.compose.runtime;

import androidx.collection.h1;
import androidx.collection.u0;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import p008k1.f2;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a/\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aA\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00028\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"T", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lk1/n3;", "b", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "R", "Lln0/i;", "initial", "c", "(Lln0/i;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "Lkotlin/Function0;", "block", "e", "(Lkotlin/jvm/functions/Function0;)Lln0/i;", "Landroidx/collection/u0;", "", "", "set", "", "d", "(Landroidx/collection/u0;Ljava/util/Set;)Z", "runtime"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
@SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,180:1\n1282#2,6:181\n256#3,2:187\n231#3,3:189\n200#3,7:192\n211#3,3:200\n214#3,9:204\n234#3:213\n258#3:214\n1399#4:199\n1270#4:203\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt\n*L\n66#1:181,6\n179#1:187,2\n179#1:189,3\n179#1:192,7\n179#1:200,3\n179#1:204,9\n179#1:213\n179#1:214\n179#1:199\n179#1:203\n*E\n"})
final /* synthetic */ class g0 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"R", "Lk1/f2;", "", "<anonymous>", "(Lk1/f2;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1", f = "SnapshotFlow.kt", i = {}, l = {BDLocation.TypeOffLineLocationNetworkFail, BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL}, m = "invokeSuspend", n = {}, s = {})
    static final class a<R> extends SuspendLambda implements Function2<f2<R>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f4632j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f4633k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ CoroutineContext f4634l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ ln0.i<T> f4635m;

        /* JADX INFO: renamed from: androidx.compose.runtime.g0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0055a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f2<R> f4636a;

            C0055a(f2<R> f2Var) {
                this.f4636a = f2Var;
            }

            public final Object emit(T t6, Continuation<? super Unit> continuation) {
                this.f4636a.setValue(t6);
                return Unit.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1$2", f = "SnapshotFlow.kt", i = {}, l = {BDLocation.TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f4637j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ ln0.i<T> f4638k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ f2<R> f4639l;

            /* JADX INFO: renamed from: androidx.compose.runtime.g0$a$b$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0056a<T> implements ln0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ f2<R> f4640a;

                C0056a(f2<R> f2Var) {
                    this.f4640a = f2Var;
                }

                public final Object emit(T t6, Continuation<? super Unit> continuation) {
                    this.f4640a.setValue(t6);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(ln0.i<? extends T> iVar, f2<R> f2Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f4638k = iVar;
                this.f4639l = f2Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f4638k, this.f4639l, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f4637j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<T> iVar = this.f4638k;
                    C0056a c0056a = new C0056a(this.f4639l);
                    this.f4637j = 1;
                    if (iVar.collect(c0056a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(CoroutineContext coroutineContext, ln0.i<? extends T> iVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f4634l = coroutineContext;
            this.f4635m = iVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f2<R> f2Var, Continuation<? super Unit> continuation) {
            return create(f2Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f4634l, this.f4635m, continuation);
            aVar.f4633k = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        
            if (r1.collect(r2, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (kotlinx.coroutines.i.g(r1, r3, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f4632j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2Var = (f2) this.f4633k;
                if (Intrinsics.areEqual(this.f4634l, EmptyCoroutineContext.INSTANCE)) {
                    ln0.i<T> iVar = this.f4635m;
                    C0055a c0055a = new C0055a(f2Var);
                    this.f4632j = 1;
                } else {
                    CoroutineContext coroutineContext = this.f4634l;
                    b bVar = new b(this.f4635m, f2Var, null);
                    this.f4632j = 2;
                }
            } else {
                if (i6 != 1 && i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {143, 147, 170}, m = "invokeSuspend", n = {"$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "found", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    @SourceDebugExtension({"SMAP\nSnapshotFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 3 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 4 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,180:1\n149#2,5:181\n149#2,5:186\n60#3:191\n60#3:213\n51#4,2:192\n54#4:222\n55#4:226\n256#5,2:194\n231#5,3:196\n200#5,7:199\n211#5,3:207\n214#5,2:211\n217#5,6:214\n234#5:220\n258#5:221\n1399#6:206\n1270#6:210\n1755#7,3:223\n*S KotlinDebug\n*F\n+ 1 SnapshotFlow.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1\n*L\n138#1:181,5\n162#1:186,5\n114#1:191\n127#1:213\n127#1:192,2\n127#1:222\n127#1:226\n127#1:194,2\n127#1:196,3\n127#1:199,7\n127#1:207,3\n127#1:211,2\n127#1:214,6\n127#1:220\n127#1:221\n127#1:206\n127#1:210\n127#1:223,3\n*E\n"})
    static final class b<T> extends SuspendLambda implements Function2<ln0.j<? super T>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f4641j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f4642k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f4643l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        Object f4644m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        Object f4645n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f4646o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f4647p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private /* synthetic */ Object f4648q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function0<T> f4649r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends T> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f4649r = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(u0 u0Var, Object obj) {
            if (obj instanceof v1.a0) {
                ((v1.a0) obj).D(androidx.compose.runtime.snapshots.e.a(4));
            }
            u0Var.h(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:20:0x005a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x005c A[LOOP:0: B:7:0x0019->B:21:0x005c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x0091 A[SYNTHETIC] */
        public static final Unit e(kn0.g gVar, Set set, androidx.compose.runtime.snapshots.g gVar2) {
            if (set instanceof m1.e) {
                h1<T> h1VarC = ((m1.e) set).c();
                Object[] objArr = h1VarC.elements;
                long[] jArr = h1VarC.metadata;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    loop0: while (true) {
                        long j6 = jArr[i6];
                        if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((255 & j6) < 128) {
                                    Object obj = objArr[(i6 << 3) + i8];
                                    if (!(obj instanceof v1.a0) || ((v1.a0) obj).C(androidx.compose.runtime.snapshots.e.a(4))) {
                                        break loop0;
                                    }
                                }
                                j6 >>= 8;
                            }
                            if (i7 == 8) {
                                if (i6 != length) {
                                    i6++;
                                }
                            }
                        } else if (i6 != length) {
                            i6++;
                        }
                    }
                    gVar.d(set);
                }
            } else {
                Set set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (T t6 : set2) {
                        if (!(t6 instanceof v1.a0) || ((v1.a0) t6).C(androidx.compose.runtime.snapshots.e.a(4))) {
                            gVar.d(set);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f4649r, continuation);
            bVar.f4648q = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cb A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e3 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0102 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0123  */
        /* JADX WARN: Path cross not found for [B:41:0x00e3, B:57:0x0122], limit reached: 74 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.g0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(ln0.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final <T> n3<T> b(StateFlow<? extends T> stateFlow, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (d.P()) {
            d.Y(-1439883919, i6, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)");
        }
        n3<T> n3VarB = d0.b(stateFlow, stateFlow.getValue(), coroutineContext2, composer, (i6 & 14) | ((i6 << 3) & 896), 0);
        if (d.P()) {
            d.X();
        }
        return n3VarB;
    }

    public static final <T extends R, R> n3<R> c(ln0.i<? extends T> iVar, R r6, CoroutineContext coroutineContext, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (d.P()) {
            d.Y(-606625098, i6, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zR = composer.R(coroutineContext2) | composer.R(iVar);
        Object objO = composer.O();
        if (zR || objO == Composer.INSTANCE.a()) {
            objO = new a(coroutineContext2, iVar, null);
            composer.I(objO);
        }
        n3<R> n3VarK = d0.k(r6, iVar, coroutineContext2, (Function2) objO, composer, ((i6 >> 3) & 14) | ((i6 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i6 & 896));
        if (d.P()) {
            d.X();
        }
        return n3VarK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public static final boolean d(u0<Object> u0Var, Set<? extends Object> set) {
        Object[] objArr = u0Var.elements;
        long[] jArr = u0Var.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j6 = jArr[i6];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((255 & j6) < 128 && set.contains(objArr[(i6 << 3) + i8])) {
                            return true;
                        }
                        j6 >>= 8;
                    }
                    if (i7 == 8) {
                        if (i6 != length) {
                            i6++;
                        }
                    }
                } else if (i6 != length) {
                    i6++;
                }
            }
        }
        return false;
    }

    public static final <T> ln0.i<T> e(Function0<? extends T> function0) {
        return ln0.k.J(new b(function0, null));
    }
}
