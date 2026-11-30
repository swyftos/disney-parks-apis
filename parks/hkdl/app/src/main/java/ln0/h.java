package ln0;

import androidx.camera.core.impl.ImageFormatConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lc5/h;", "T", "", "a", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c5.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\u00020\n\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJX\u0010\u0011\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00060\u0005¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lc5/h$a;", "", "<init>", "()V", "T", "", "Lc5/g;", "migrations", "Lc5/s;", "api", "", "c", "(Ljava/util/List;Lc5/s;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/coroutines/Continuation;", "b", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataMigrationInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataMigrationInitializer.kt\nandroidx/datastore/core/DataMigrationInitializer$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1855#2,2:73\n1#3:75\n*S KotlinDebug\n*F\n+ 1 DataMigrationInitializer.kt\nandroidx/datastore/core/DataMigrationInitializer$Companion\n*L\n55#1:73,2\n*E\n"})
    public static final class Companion {

        /* JADX INFO: renamed from: c5.h$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lc5/s;", "api", "", "<anonymous>", "(Lc5/s;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", i = {}, l = {ImageFormatConstants.INTERNAL_DEFINED_IMAGE_FORMAT_JPEG}, m = "invokeSuspend", n = {}, s = {})
        static final class C0156a extends SuspendLambda implements Function2<s<T>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f10618j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            /* synthetic */ Object f10619k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ List<g<T>> f10620l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0156a(List<? extends g<T>> list, Continuation<? super C0156a> continuation) {
                super(2, continuation);
                this.f10620l = list;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s<T> sVar, Continuation<? super Unit> continuation) {
                return create(sVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0156a c0156a = new C0156a(this.f10620l, continuation);
                c0156a.f10619k = obj;
                return c0156a;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f10618j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    s sVar = (s) this.f10619k;
                    Companion companion = h.INSTANCE;
                    List<g<T>> list = this.f10620l;
                    this.f10618j = 1;
                    if (companion.c(list, sVar, this) == coroutine_suspended) {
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
        }

        /* JADX INFO: renamed from: c5.h$a$b */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", i = {0, 1}, l = {42, 57}, m = "runMigrations", n = {"cleanUps", "cleanUpFailure"}, s = {"L$0", "L$0"})
        static final class b<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f10621j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f10622k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            /* synthetic */ Object f10623l;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            int f10625n;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.f10623l = obj;
                this.f10625n |= Integer.MIN_VALUE;
                return Companion.this.c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: c5.h$a$c */
        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u0002H\u0001H\u008a@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", i = {0, 0}, l = {44, 46}, m = "invokeSuspend", n = {"migration", "data"}, s = {"L$2", "L$3"})
        @SourceDebugExtension({"SMAP\nDataMigrationInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataMigrationInitializer.kt\nandroidx/datastore/core/DataMigrationInitializer$Companion$runMigrations$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1789#2,3:73\n*S KotlinDebug\n*F\n+ 1 DataMigrationInitializer.kt\nandroidx/datastore/core/DataMigrationInitializer$Companion$runMigrations$2\n*L\n43#1:73,3\n*E\n"})
        static final class c extends SuspendLambda implements Function2<T, Continuation<? super T>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            Object f10626j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            Object f10627k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            Object f10628l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            int f10629m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f10630n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ List<g<T>> f10631o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ List<Function1<Continuation<? super Unit>, Object>> f10632p;

            /* JADX INFO: renamed from: c5.h$a$c$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
            static final class C0157a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f10633j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ g<T> f10634k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0157a(g<T> gVar, Continuation<? super C0157a> continuation) {
                    super(1, continuation);
                    this.f10634k = gVar;
                }

                public final Continuation<Unit> create(Continuation<?> continuation) {
                    return new C0157a(this.f10634k, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f10633j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        g<T> gVar = this.f10634k;
                        this.f10633j = 1;
                        if (gVar.b(this) == coroutine_suspended) {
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

                public final Object invoke(Continuation<? super Unit> continuation) {
                    return create(continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            c(List<? extends g<T>> list, List<Function1<Continuation<? super Unit>, Object>> list2, Continuation<? super c> continuation) {
                super(2, continuation);
                this.f10631o = list;
                this.f10632p = list2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t6, Continuation<? super T> continuation) {
                return create(t6, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(this.f10631o, this.f10632p, continuation);
                cVar.f10630n = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004c  */
            /* JADX WARN: Code duplicated, block: B:16:0x0063  */
            /* JADX WARN: Code duplicated, block: B:19:0x0070  */
            /* JADX WARN: Code duplicated, block: B:22:0x008a  */
            /* JADX WARN: Code duplicated, block: B:23:0x008c  */
            /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
                java.lang.StackOverflowError
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
                	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r9.f10629m
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f10626j
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f10630n
                    java.util.List r4 = (java.util.List) r4
                    kotlin.ResultKt.throwOnFailure(r10)
                    goto L46
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L22:
                    java.lang.Object r1 = r9.f10628l
                    java.lang.Object r4 = r9.f10627k
                    c5.g r4 = (ln0.g) r4
                    java.lang.Object r5 = r9.f10626j
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f10630n
                    java.util.List r6 = (java.util.List) r6
                    kotlin.ResultKt.throwOnFailure(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L68
                L37:
                    kotlin.ResultKt.throwOnFailure(r10)
                    java.lang.Object r10 = r9.f10630n
                    java.util.List<c5.g<T>> r1 = r9.f10631o
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    java.util.List<kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>> r4 = r9.f10632p
                    java.util.Iterator r1 = r1.iterator()
                L46:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8e
                    java.lang.Object r5 = r1.next()
                    c5.g r5 = (ln0.g) r5
                    r9.f10630n = r4
                    r9.f10626j = r1
                    r9.f10627k = r5
                    r9.f10628l = r10
                    r9.f10629m = r3
                    java.lang.Object r6 = r5.a(r10, r9)
                    if (r6 != r0) goto L63
                    goto L89
                L63:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L68:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8c
                    c5.h$a$c$a r10 = new c5.h$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f10630n = r4
                    r9.f10626j = r5
                    r9.f10627k = r7
                    r9.f10628l = r7
                    r9.f10629m = r2
                    java.lang.Object r10 = r6.c(r1, r9)
                    if (r10 != r0) goto L8a
                L89:
                    return r0
                L8a:
                    r1 = r5
                    goto L46
                L8c:
                    r10 = r1
                    goto L8a
                L8e:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: ln0.h.Companion.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0072  */
        /* JADX WARN: Code duplicated, block: B:37:0x009b  */
        /* JADX WARN: Code duplicated, block: B:39:0x009e  */
        /* JADX WARN: Code duplicated, block: B:43:0x0084 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006c->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:25:0x006c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008c -> B:25:0x006c). Please report as a decompilation issue!!! */
        public final <T> Object c(List<? extends g<T>> list, s<T> sVar, Continuation<? super Unit> continuation) throws Throwable {
            b bVar;
            List list2;
            Iterator<T> it;
            Ref.ObjectRef objectRef;
            Throwable th;
            Function1 function1;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i6 = bVar.f10625n;
                if ((i6 & Integer.MIN_VALUE) != 0) {
                    bVar.f10625n = i6 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            } else {
                bVar = new b(continuation);
            }
            Object obj = bVar.f10623l;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i7 = bVar.f10625n;
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList();
                c cVar = new c(list, arrayList, null);
                bVar.f10621j = arrayList;
                bVar.f10625n = 1;
                if (sVar.a(cVar, bVar) != coroutine_suspended) {
                    list2 = arrayList;
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                list2 = (List) bVar.f10621j;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f10622k;
                objectRef = (Ref.ObjectRef) bVar.f10621j;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    Object obj2 = objectRef.element;
                    if (obj2 == null) {
                        objectRef.element = th2;
                    } else {
                        Intrinsics.checkNotNull(obj2);
                        ExceptionsKt.addSuppressed((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f10621j = objectRef;
                bVar.f10622k = it;
                bVar.f10625n = 2;
                if (function1.invoke(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th = (Throwable) objectRef.element;
            if (th == null) {
                return Unit.INSTANCE;
            }
            throw th;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            it = list2.iterator();
            objectRef = objectRef2;
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f10621j = objectRef;
                bVar.f10622k = it;
                bVar.f10625n = 2;
                if (function1.invoke(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            th = (Throwable) objectRef.element;
            if (th == null) {
                return Unit.INSTANCE;
            }
            throw th;
        }

        public final <T> Function2<s<T>, Continuation<? super Unit>, Object> b(List<? extends g<T>> migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new C0156a(migrations, null);
        }

        private Companion() {
        }
    }
}
