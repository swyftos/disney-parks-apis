package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 +*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0018B#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0011\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J+\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lw8/s0;", "", "Key", "Value", "Lw8/t0;", "Lkotlinx/coroutines/p0;", "scope", "Lw8/r0;", "remoteMediator", "<init>", "(Lkotlinx/coroutines/p0;Lw8/r0;)V", "Lw8/b;", "Lw8/w;", "loadType", "Lw8/p0;", "pagingState", "", "l", "(Lw8/b;Lw8/w;Lw8/p0;)V", "k", "()V", "j", com.baidu.mapsdkplatform.comapi.d.a, "(Lw8/p0;)V", "a", "b", "(Lw8/w;Lw8/p0;)V", "c", "Lw8/r0$a;", "initialize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "Lw8/r0;", "Lw8/b;", "accessorState", "Lw8/b1;", "Lw8/b1;", "isolationRunner", "Lkotlinx/coroutines/flow/StateFlow;", "Lw8/v;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "e", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,460:1\n1855#2,2:461\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n*L\n439#1:461,2\n*E\n"})
final class s0<Key, Value> implements t0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final kotlinx.coroutines.p0 scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final r0<Key, Value> remoteMediator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final w8.b<Key, Value> accessorState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final b1 isolationRunner;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<a<Key, Value>, Unit> {
        public static final c a = new c();

        c() {
            super(1);
        }

        public final void a(a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            aVar.l(true);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl", f = "RemoteMediatorAccessor.kt", i = {0}, l = {445}, m = "initialize", n = {"this"}, s = {"L$0"})
    static final class d extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        final /* synthetic */ s0<Key, Value> l;
        int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(s0<Key, Value> s0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.l = s0Var;
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= LinearLayoutManager.INVALID_OFFSET;
            return this.l.initialize(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<a<Key, Value>, Unit> {
        public static final e a = new e();

        e() {
            super(1);
        }

        public final void a(a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            w wVar = w.APPEND;
            a.EnumC0259a enumC0259a = a.EnumC0259a.REQUIRES_REFRESH;
            aVar.j(wVar, enumC0259a);
            aVar.j(w.PREPEND, enumC0259a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ s0<Key, Value> k;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Key", "", "Value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {393}, m = "invokeSuspend", n = {"loadType"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            Object j;
            int k;
            final /* synthetic */ s0<Key, Value> l;

            /* JADX INFO: renamed from: w8.s0$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "Lkotlin/Pair;", "Lw8/w;", "Lw8/p0;", "a", "(Lw8/a;)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
            static final class C0289a extends Lambda implements Function1<w8.a<Key, Value>, Pair<? extends w, ? extends PagingState<Key, Value>>> {
                public static final C0289a a = new C0289a();

                C0289a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Pair<w, PagingState<Key, Value>> invoke(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    return aVar.g();
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
            static final class b extends Lambda implements Function1<w8.a<Key, Value>, Unit> {
                final /* synthetic */ w a;
                final /* synthetic */ r0.b b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(w wVar, r0.b bVar) {
                    super(1);
                    this.a = wVar;
                    this.b = bVar;
                }

                public final void a(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    aVar.c(this.a);
                    if (((r0.b.C0288b) this.b).getEndOfPaginationReached()) {
                        aVar.j(this.a, w8.a.EnumC0259a.COMPLETED);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((w8.a) obj);
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
            static final class c extends Lambda implements Function1<w8.a<Key, Value>, Unit> {
                final /* synthetic */ w a;
                final /* synthetic */ r0.b b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(w wVar, r0.b bVar) {
                    super(1);
                    this.a = wVar;
                    this.b = bVar;
                }

                public final void a(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    aVar.c(this.a);
                    aVar.k(this.a, new u.Error(((r0.b.a) this.b).getThrowable()));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((w8.a) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s0<Key, Value> s0Var, Continuation<? super a> continuation) {
                super(1, continuation);
                this.l = s0Var;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.l, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002e  */
            /* JADX WARN: Code duplicated, block: B:13:0x0031  */
            /* JADX WARN: Code duplicated, block: B:15:0x004d A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:18:0x0054  */
            /* JADX WARN: Code duplicated, block: B:19:0x0063  */
            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004b -> B:16:0x004e). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:18:0x0054
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.k
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r5.j
                    w8.w r1 = (w8.w) r1
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L4e
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L1b:
                    kotlin.ResultKt.throwOnFailure(r6)
                L1e:
                    w8.s0<Key, Value> r6 = r5.l
                    w8.b r6 = w8.s0.e(r6)
                    w8.s0$f$a$a r1 = w8.s0.f.a.C0289a.a
                    java.lang.Object r6 = r6.b(r1)
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    if (r6 != 0) goto L31
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                L31:
                    java.lang.Object r1 = r6.component1()
                    w8.w r1 = (w8.w) r1
                    java.lang.Object r6 = r6.component2()
                    w8.p0 r6 = (w8.PagingState) r6
                    w8.s0<Key, Value> r3 = r5.l
                    w8.r0 r3 = w8.s0.g(r3)
                    r5.j = r1
                    r5.k = r2
                    java.lang.Object r6 = r3.b(r1, r6, r5)
                    if (r6 != r0) goto L4e
                    return r0
                L4e:
                    w8.r0$b r6 = (w8.r0.b) r6
                    boolean r3 = r6 instanceof w8.r0.b.C0288b
                    if (r3 == 0) goto L63
                    w8.s0<Key, Value> r3 = r5.l
                    w8.b r3 = w8.s0.e(r3)
                    w8.s0$f$a$b r4 = new w8.s0$f$a$b
                    r4.<init>(r1, r6)
                    r3.b(r4)
                    goto L1e
                L63:
                    boolean r3 = r6 instanceof w8.r0.b.a
                    if (r3 == 0) goto L1e
                    w8.s0<Key, Value> r3 = r5.l
                    w8.b r3 = w8.s0.e(r3)
                    w8.s0$f$a$c r4 = new w8.s0$f$a$c
                    r4.<init>(r1, r6)
                    r3.b(r4)
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: w8.s0.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(s0<Key, Value> s0Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.k = s0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b1 b1Var = ((s0) this.k).isolationRunner;
                a aVar = new a(this.k, null);
                this.j = 1;
                if (b1Var.b(1, aVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Key", "Value", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {314}, m = "invokeSuspend", n = {"launchAppendPrepend"}, s = {"L$0"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        final /* synthetic */ s0<Key, Value> l;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Key", "", "Value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            Object j;
            Object k;
            int l;
            final /* synthetic */ s0<Key, Value> m;
            final /* synthetic */ Ref.BooleanRef n;

            /* JADX INFO: renamed from: w8.s0$g$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
            static final class C0290a extends Lambda implements Function1<w8.a<Key, Value>, Boolean> {
                final /* synthetic */ r0.b a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0290a(r0.b bVar) {
                    super(1);
                    this.a = bVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    w wVar = w.REFRESH;
                    aVar.c(wVar);
                    if (((r0.b.C0288b) this.a).getEndOfPaginationReached()) {
                        w8.a.EnumC0259a enumC0259a = w8.a.EnumC0259a.COMPLETED;
                        aVar.j(wVar, enumC0259a);
                        aVar.j(w.PREPEND, enumC0259a);
                        aVar.j(w.APPEND, enumC0259a);
                        aVar.d();
                    } else {
                        w wVar2 = w.PREPEND;
                        w8.a.EnumC0259a enumC0259a2 = w8.a.EnumC0259a.UNBLOCKED;
                        aVar.j(wVar2, enumC0259a2);
                        aVar.j(w.APPEND, enumC0259a2);
                    }
                    aVar.k(w.PREPEND, null);
                    aVar.k(w.APPEND, null);
                    return Boolean.valueOf(aVar.g() != null);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
            static final class b extends Lambda implements Function1<w8.a<Key, Value>, Boolean> {
                final /* synthetic */ r0.b a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(r0.b bVar) {
                    super(1);
                    this.a = bVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    w wVar = w.REFRESH;
                    aVar.c(wVar);
                    aVar.k(wVar, new u.Error(((r0.b.a) this.a).getThrowable()));
                    return Boolean.valueOf(aVar.g() != null);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "Lw8/p0;", "a", "(Lw8/a;)Lw8/p0;"}, k = 3, mv = {1, 8, 0})
            static final class c extends Lambda implements Function1<w8.a<Key, Value>, PagingState<Key, Value>> {
                public static final c a = new c();

                c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PagingState<Key, Value> invoke(w8.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    return aVar.h();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s0<Key, Value> s0Var, Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
                super(1, continuation);
                this.m = s0Var;
                this.n = booleanRef;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.m, this.n, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                s0<Key, Value> s0Var;
                Ref.BooleanRef booleanRef;
                boolean zBooleanValue;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.l;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PagingState<Key, Value> pagingState = (PagingState) ((s0) this.m).accessorState.b(c.a);
                    if (pagingState != null) {
                        s0<Key, Value> s0Var2 = this.m;
                        Ref.BooleanRef booleanRef2 = this.n;
                        r0 r0Var = ((s0) s0Var2).remoteMediator;
                        w wVar = w.REFRESH;
                        this.j = s0Var2;
                        this.k = booleanRef2;
                        this.l = 1;
                        obj = r0Var.b(wVar, pagingState, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        s0Var = s0Var2;
                        booleanRef = booleanRef2;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.k;
                s0Var = (s0) this.j;
                ResultKt.throwOnFailure(obj);
                r0.b bVar = (r0.b) obj;
                if (bVar instanceof r0.b.C0288b) {
                    zBooleanValue = ((Boolean) ((s0) s0Var).accessorState.b(new C0290a(bVar))).booleanValue();
                } else {
                    if (!(bVar instanceof r0.b.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zBooleanValue = ((Boolean) ((s0) s0Var).accessorState.b(new b(bVar))).booleanValue();
                }
                booleanRef.element = zBooleanValue;
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(s0<Key, Value> s0Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.l = s0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                b1 b1Var = ((s0) this.l).isolationRunner;
                a aVar = new a(this.l, booleanRef2, null);
                this.j = booleanRef2;
                this.k = 1;
                if (b1Var.b(2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.j;
                ResultKt.throwOnFailure(obj);
            }
            if (booleanRef.element) {
                this.l.j();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class h extends Lambda implements Function1<a<Key, Value>, Boolean> {
        final /* synthetic */ w a;
        final /* synthetic */ PagingState<Key, Value> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(w wVar, PagingState<Key, Value> pagingState) {
            super(1);
            this.a = wVar;
            this.b = pagingState;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            return Boolean.valueOf(aVar.a(this.a, this.b));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "it", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class i extends Lambda implements Function1<a<Key, Value>, Unit> {
        final /* synthetic */ s0<Key, Value> a;
        final /* synthetic */ PagingState<Key, Value> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(s0<Key, Value> s0Var, PagingState<Key, Value> pagingState) {
            super(1);
            this.a = s0Var;
            this.b = pagingState;
        }

        public final void a(a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.getRefreshAllowed()) {
                aVar.l(false);
                s0<Key, Value> s0Var = this.a;
                s0Var.l(((s0) s0Var).accessorState, w.REFRESH, this.b);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "Key", "Value", "Lw8/a;", "accessorState", "", "a", "(Lw8/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class j extends Lambda implements Function1<a<Key, Value>, Unit> {
        final /* synthetic */ List<w> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(List<w> list) {
            super(1);
            this.a = list;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(a<Key, Value> aVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "accessorState");
            LoadStates loadStatesE = aVar.e();
            boolean z = loadStatesE.getRefresh() instanceof u.Error;
            aVar.b();
            if (z) {
                List<w> list = this.a;
                w wVar = w.REFRESH;
                list.add(wVar);
                aVar.j(wVar, a.EnumC0259a.UNBLOCKED);
            }
            if (loadStatesE.getAppend() instanceof u.Error) {
                if (!z) {
                    this.a.add(w.APPEND);
                }
                aVar.c(w.APPEND);
            }
            if (loadStatesE.getPrepend() instanceof u.Error) {
                if (!z) {
                    this.a.add(w.PREPEND);
                }
                aVar.c(w.PREPEND);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    public s0(kotlinx.coroutines.p0 p0Var, r0<Key, Value> r0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(r0Var, "remoteMediator");
        this.scope = p0Var;
        this.remoteMediator = r0Var;
        this.accessorState = new w8.b<>();
        this.isolationRunner = new b1(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(this, null), 3, (Object) null);
    }

    private final void k() {
        kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(w8.b<Key, Value> bVar, w wVar, PagingState<Key, Value> pagingState) {
        if (((Boolean) bVar.b(new h(wVar, pagingState))).booleanValue()) {
            if (b.a[wVar.ordinal()] == 1) {
                k();
            } else {
                j();
            }
        }
    }

    @Override // w8.v0
    public void a() {
        this.accessorState.b(c.a);
    }

    @Override // w8.v0
    public void b(w loadType, PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        l(this.accessorState, loadType, pagingState);
    }

    @Override // w8.v0
    public void c(PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        ArrayList arrayList = new ArrayList();
        this.accessorState.b(new j(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b((w) it.next(), pagingState);
        }
    }

    @Override // w8.v0
    public void d(PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        this.accessorState.b(new i(this, pagingState));
    }

    @Override // w8.t0
    public StateFlow<LoadStates> getState() {
        return this.accessorState.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w8.t0
    public Object initialize(Continuation<? super r0.a> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.m;
            if ((i2 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                dVar.m = i2 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object objA = dVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            r0<Key, Value> r0Var = this.remoteMediator;
            dVar.j = this;
            dVar.m = 1;
            objA = r0Var.a(dVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (s0) dVar.j;
            ResultKt.throwOnFailure(objA);
        }
        if (((r0.a) objA) == r0.a.LAUNCH_INITIAL_REFRESH) {
            this.accessorState.b(e.a);
        }
        return objA;
    }
}
