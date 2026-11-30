package ai0;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lai0/c7;", "T", "Lai0/j;", "<init>", "()V", "obj", "", "returnValue", "i", "(Ljava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpsertBaseDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpsertBaseDao.kt\ncom/salesforce/android/smi/database/room/dao/UpsertBaseDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1878#2,3:35\n*S KotlinDebug\n*F\n+ 1 UpsertBaseDao.kt\ncom/salesforce/android/smi/database/room/dao/UpsertBaseDao\n*L\n16#1:35,3\n*E\n"})
public abstract class c7<T> implements j<T> {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {}, l = {10, 10}, m = "save$suspendImpl", n = {}, s = {}, v = 1)
    static final class a<T> extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        final /* synthetic */ c7<T> m;
        int n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c7<T> c7Var, Continuation<? super a> continuation) {
            super(continuation);
            this.m = c7Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return c7.g(this.m, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {0, 0, 1, 1, 1, 1}, l = {14, 17}, m = "save$suspendImpl", n = {"$this", "obj", "$this", "obj", "output", "index$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class b<T> extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        int o;
        int p;
        /* synthetic */ Object q;
        final /* synthetic */ c7<T> r;
        int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c7<T> c7Var, Continuation<? super b> continuation) {
            super(continuation);
            this.r = c7Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return c7.h(this.r, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {}, l = {28}, m = "shouldUpdate", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object j;
        final /* synthetic */ c7<T> k;
        int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(c7<T> c7Var, Continuation<? super c> continuation) {
            super(continuation);
            this.k = c7Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return this.k.i(null, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ <T> Object g(c7<T> c7Var, T t, Continuation<? super Long> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.n = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(c7Var, continuation);
            }
        } else {
            aVar = new a(c7Var, continuation);
        }
        Object objB = aVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            aVar.j = c7Var;
            aVar.k = t;
            aVar.n = 1;
            objB = c7Var.b(t, aVar);
            if (objB != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
            return objB;
        }
        t = (T) aVar.k;
        c7Var = (c7) aVar.j;
        ResultKt.throwOnFailure(objB);
        long jLongValue = ((Number) objB).longValue();
        aVar.j = null;
        aVar.k = null;
        aVar.n = 2;
        Object objI = c7Var.i(t, jLongValue, aVar);
        return objI == coroutine_suspended ? coroutine_suspended : objI;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b0 -> B:29:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    static /* synthetic */ <T> java.lang.Object h(ai0.c7<T> r10, java.util.List<? extends T> r11, kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r12) {
        /*
            boolean r0 = r12 instanceof ai0.c7.b
            if (r0 == 0) goto L13
            r0 = r12
            ai0.c7$b r0 = (ai0.c7.b) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            ai0.c7$b r0 = new ai0.c7$b
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.q
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            int r10 = r0.p
            int r11 = r0.o
            java.lang.Object r2 = r0.n
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.m
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r0.l
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.k
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.j
            ai0.c7 r7 = (ai0.c7) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb4
        L45:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L4d:
            java.lang.Object r10 = r0.k
            r11 = r10
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r0.j
            ai0.c7 r10 = (ai0.c7) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6a
        L5a:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.j = r10
            r0.k = r11
            r0.s = r4
            java.lang.Object r12 = r10.a(r11, r0)
            if (r12 != r1) goto L6a
            goto Laf
        L6a:
            java.util.List r12 = (java.util.List) r12
            r2 = r12
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r2)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
            r4 = 0
            r7 = r10
            r6 = r11
            r10 = r4
            r4 = r12
        L7e:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto Lba
            java.lang.Object r11 = r4.next()
            int r12 = r10 + 1
            if (r10 >= 0) goto L8f
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L8f:
            java.lang.Number r11 = (java.lang.Number) r11
            long r8 = r11.longValue()
            java.lang.Object r11 = r6.get(r10)
            r0.j = r7
            r0.k = r6
            r0.l = r2
            r0.m = r4
            r0.n = r2
            r0.o = r12
            r0.p = r10
            r0.s = r3
            java.lang.Object r11 = r7.i(r11, r8, r0)
            if (r11 != r1) goto Lb0
        Laf:
            return r1
        Lb0:
            r5 = r12
            r12 = r11
            r11 = r5
            r5 = r2
        Lb4:
            r2.set(r10, r12)
            r10 = r11
            r2 = r5
            goto L7e
        Lba:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ai0.c7.h(ai0.c7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(T t, long j, Continuation<? super Long> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.l = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object obj = cVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j != -1) {
                return Boxing.boxLong(j);
            }
            cVar.l = 1;
            if (c(t, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxLong(0L);
    }

    public Object e(T t, Continuation<? super Long> continuation) {
        return g(this, t, continuation);
    }

    public Object f(List<? extends T> list, Continuation<? super List<Long>> continuation) {
        return h(this, list, continuation);
    }
}
