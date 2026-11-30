package cj0;

import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcj0/e7;", "T", "Lcj0/k;", "<init>", "()V", "obj", "", "returnValue", "i", "(Ljava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "f", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpsertBaseDao.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpsertBaseDao.kt\ncom/salesforce/android/smi/database/room/dao/UpsertBaseDao\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,34:1\n1878#2,3:35\n*S KotlinDebug\n*F\n+ 1 UpsertBaseDao.kt\ncom/salesforce/android/smi/database/room/dao/UpsertBaseDao\n*L\n16#1:35,3\n*E\n"})
public abstract class e7<T> implements k<T> {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {}, l = {OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE, OTResponseCode.MULTI_PROFILE_PROFILE_ALREADY_ACTIVE}, m = "save$suspendImpl", n = {}, s = {}, v = 1)
    static final class a<T> extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        final /* synthetic */ e7<T> r;
        int s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e7<T> e7Var, Continuation<? super a> continuation) {
            super(continuation);
            this.r = e7Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.s |= Integer.MIN_VALUE;
            return e7.g(this.r, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {0, 0, 1, 1, 1, 1}, l = {OTResponseCode.MULTI_PROFILE_PROFILE_DELETED_SUCCESSFULLY, OTResponseCode.FETCH_API_FAILED}, m = "save$suspendImpl", n = {"$this", "obj", "$this", "obj", "output", "index$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class b<T> extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        int t;
        int u;
        /* synthetic */ Object v;
        final /* synthetic */ e7<T> w;
        int x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e7<T> e7Var, Continuation<? super b> continuation) {
            super(continuation);
            this.w = e7Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.v = obj;
            this.x |= Integer.MIN_VALUE;
            return e7.h(this.w, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.database.room.dao.UpsertBaseDao", f = "UpsertBaseDao.kt", i = {}, l = {28}, m = "shouldUpdate", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {
        /* synthetic */ Object o;
        final /* synthetic */ e7<T> p;
        int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e7<T> e7Var, Continuation<? super c> continuation) {
            super(continuation);
            this.p = e7Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return this.p.i(null, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ <T> Object g(e7<T> e7Var, T t, Continuation<? super Long> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.s = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(e7Var, continuation);
            }
        } else {
            aVar = new a(e7Var, continuation);
        }
        Object objB = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            aVar.o = e7Var;
            aVar.p = t;
            aVar.s = 1;
            objB = e7Var.b(t, aVar);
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
        t = (T) aVar.p;
        e7Var = (e7) aVar.o;
        ResultKt.throwOnFailure(objB);
        long jLongValue = ((Number) objB).longValue();
        aVar.o = null;
        aVar.p = null;
        aVar.s = 2;
        Object objI = e7Var.i(t, jLongValue, aVar);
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
    static /* synthetic */ <T> java.lang.Object h(cj0.e7<T> r10, java.util.List<? extends T> r11, kotlin.coroutines.Continuation<? super java.util.List<java.lang.Long>> r12) {
        /*
            boolean r0 = r12 instanceof cj0.e7.b
            if (r0 == 0) goto L13
            r0 = r12
            cj0.e7$b r0 = (cj0.e7.b) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            cj0.e7$b r0 = new cj0.e7$b
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.v
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.x
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            int r10 = r0.u
            int r11 = r0.t
            java.lang.Object r2 = r0.s
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.r
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r0.q
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.p
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.o
            cj0.e7 r7 = (cj0.e7) r7
            kotlin.ResultKt.throwOnFailure(r12)
            goto Lb4
        L45:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L4d:
            java.lang.Object r10 = r0.p
            r11 = r10
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r10 = r0.o
            cj0.e7 r10 = (cj0.e7) r10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6a
        L5a:
            kotlin.ResultKt.throwOnFailure(r12)
            r0.o = r10
            r0.p = r11
            r0.x = r4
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
            r0.o = r7
            r0.p = r6
            r0.q = r2
            r0.r = r4
            r0.s = r2
            r0.t = r12
            r0.u = r10
            r0.x = r3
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
        throw new UnsupportedOperationException("Method not decompiled: cj0.e7.h(cj0.e7, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(T t, long j, Continuation<? super Long> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.q = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object obj = cVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j != -1) {
                return Boxing.boxLong(j);
            }
            cVar.q = 1;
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

    @Nullable
    public Object e(T t, @NotNull Continuation<? super Long> continuation) {
        return g(this, t, continuation);
    }

    @Nullable
    public Object f(@NotNull List<? extends T> list, @NotNull Continuation<? super List<Long>> continuation) {
        return h(this, list, continuation);
    }
}
