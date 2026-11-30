package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000 +*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u0018B#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0011\u001a\u00020\u0010*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J+\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001b\u001a\u00020\u00102\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R \u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Ld9/s0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/t0;", "Lkotlinx/coroutines/p0;", "scope", "Ld9/r0;", "remoteMediator", "<init>", "(Lkotlinx/coroutines/p0;Ld9/r0;)V", "Ld9/b;", "Ld9/w;", "loadType", "Ld9/p0;", "pagingState", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Ld9/b;Ld9/w;Ld9/p0;)V", "k", "()V", "j", "c", "(Ld9/p0;)V", "a", "b", "(Ld9/w;Ld9/p0;)V", "d", "Ld9/r0$a;", "initialize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p0;", "Ld9/r0;", "Ld9/b;", "accessorState", "Ld9/b1;", "Ld9/b1;", "isolationRunner", "Lkotlinx/coroutines/flow/StateFlow;", "Ld9/v;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "e", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteMediatorAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,460:1\n1855#2,2:461\n*S KotlinDebug\n*F\n+ 1 RemoteMediatorAccessor.kt\nandroidx/paging/RemoteMediatorAccessImpl\n*L\n439#1:461,2\n*E\n"})
final class s0<Key, Value> implements t0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final kotlinx.coroutines.p0 scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final r0<Key, Value> remoteMediator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final d9.b<Key, Value> accessorState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<a<Key, Value>, Unit> {
        public static final c l = new c();

        c() {
            super(1);
        }

        public final void a(@NotNull a<Key, Value> aVar) {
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
        Object o;
        /* synthetic */ Object p;
        final /* synthetic */ s0<Key, Value> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(s0<Key, Value> s0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.q = s0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.initialize(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<a<Key, Value>, Unit> {
        public static final e l = new e();

        e() {
            super(1);
        }

        public final void a(@NotNull a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            w wVar = w.APPEND;
            a.EnumC0142a enumC0142a = a.EnumC0142a.REQUIRES_REFRESH;
            aVar.j(wVar, enumC0142a);
            aVar.j(w.PREPEND, enumC0142a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {386}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ s0<Key, Value> p;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "Key", ResidentOffersDataFactory.EMPTY_STRING, "Value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchBoundary$1$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {393}, m = "invokeSuspend", n = {"loadType"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            Object o;
            int p;
            final /* synthetic */ s0<Key, Value> q;

            /* JADX INFO: renamed from: d9.s0$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", "Lkotlin/Pair;", "Ld9/w;", "Ld9/p0;", "a", "(Ld9/a;)Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
            static final class C0172a extends Lambda implements Function1<d9.a<Key, Value>, Pair<? extends w, ? extends PagingState<Key, Value>>> {
                public static final C0172a l = new C0172a();

                C0172a() {
                    super(1);
                }

                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Pair<w, PagingState<Key, Value>> invoke(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    return aVar.g();
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
            static final class b extends Lambda implements Function1<d9.a<Key, Value>, Unit> {
                final /* synthetic */ w l;
                final /* synthetic */ r0.b p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(w wVar, r0.b bVar) {
                    super(1);
                    this.l = wVar;
                    this.p = bVar;
                }

                public final void a(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    aVar.c(this.l);
                    if (((r0.b.C0171b) this.p).getEndOfPaginationReached()) {
                        aVar.j(this.l, d9.a.EnumC0142a.COMPLETED);
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((d9.a) obj);
                    return Unit.INSTANCE;
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
            static final class c extends Lambda implements Function1<d9.a<Key, Value>, Unit> {
                final /* synthetic */ w l;
                final /* synthetic */ r0.b p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(w wVar, r0.b bVar) {
                    super(1);
                    this.l = wVar;
                    this.p = bVar;
                }

                public final void a(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    aVar.c(this.l);
                    aVar.k(this.l, new u.Error(((r0.b.a) this.p).getThrowable()));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((d9.a) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s0<Key, Value> s0Var, Continuation<? super a> continuation) {
                super(1, continuation);
                this.q = s0Var;
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.q, continuation);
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
            @org.jetbrains.annotations.Nullable
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.p
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r5.o
                    d9.w r1 = (d9.w) r1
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
                    d9.s0<Key, Value> r6 = r5.q
                    d9.b r6 = d9.s0.e(r6)
                    d9.s0$f$a$a r1 = d9.s0.f.a.C0172a.l
                    java.lang.Object r6 = r6.b(r1)
                    kotlin.Pair r6 = (kotlin.Pair) r6
                    if (r6 != 0) goto L31
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                L31:
                    java.lang.Object r1 = r6.component1()
                    d9.w r1 = (d9.w) r1
                    java.lang.Object r6 = r6.component2()
                    d9.p0 r6 = (d9.PagingState) r6
                    d9.s0<Key, Value> r3 = r5.q
                    d9.r0 r3 = d9.s0.g(r3)
                    r5.o = r1
                    r5.p = r2
                    java.lang.Object r6 = r3.b(r1, r6, r5)
                    if (r6 != r0) goto L4e
                    return r0
                L4e:
                    d9.r0$b r6 = (d9.r0.b) r6
                    boolean r3 = r6 instanceof d9.r0.b.C0171b
                    if (r3 == 0) goto L63
                    d9.s0<Key, Value> r3 = r5.q
                    d9.b r3 = d9.s0.e(r3)
                    d9.s0$f$a$b r4 = new d9.s0$f$a$b
                    r4.<init>(r1, r6)
                    r3.b(r4)
                    goto L1e
                L63:
                    boolean r3 = r6 instanceof d9.r0.b.a
                    if (r3 == 0) goto L1e
                    d9.s0<Key, Value> r3 = r5.q
                    d9.b r3 = d9.s0.e(r3)
                    d9.s0$f$a$c r4 = new d9.s0$f$a$c
                    r4.<init>(r1, r6)
                    r3.b(r4)
                    goto L1e
                */
                throw new UnsupportedOperationException("Method not decompiled: d9.s0.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Nullable
            public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(s0<Key, Value> s0Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.p = s0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new f(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                b1 b1Var = ((s0) this.p).isolationRunner;
                a aVar = new a(this.p, null);
                this.o = 1;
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

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1", f = "RemoteMediatorAccessor.kt", i = {0}, l = {314}, m = "invokeSuspend", n = {"launchAppendPrepend"}, s = {"L$0"})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        final /* synthetic */ s0<Key, Value> q;

        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "Key", ResidentOffersDataFactory.EMPTY_STRING, "Value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.RemoteMediatorAccessImpl$launchRefresh$1$1", f = "RemoteMediatorAccessor.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            Object o;
            Object p;
            int q;
            final /* synthetic */ s0<Key, Value> r;
            final /* synthetic */ Ref.BooleanRef s;

            /* JADX INFO: renamed from: d9.s0$g$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
            static final class C0173a extends Lambda implements Function1<d9.a<Key, Value>, Boolean> {
                final /* synthetic */ r0.b l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0173a(r0.b bVar) {
                    super(1);
                    this.l = bVar;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    w wVar = w.REFRESH;
                    aVar.c(wVar);
                    if (((r0.b.C0171b) this.l).getEndOfPaginationReached()) {
                        d9.a.EnumC0142a enumC0142a = d9.a.EnumC0142a.COMPLETED;
                        aVar.j(wVar, enumC0142a);
                        aVar.j(w.PREPEND, enumC0142a);
                        aVar.j(w.APPEND, enumC0142a);
                        aVar.d();
                    } else {
                        w wVar2 = w.PREPEND;
                        d9.a.EnumC0142a enumC0142a2 = d9.a.EnumC0142a.UNBLOCKED;
                        aVar.j(wVar2, enumC0142a2);
                        aVar.j(w.APPEND, enumC0142a2);
                    }
                    aVar.k(w.PREPEND, null);
                    aVar.k(w.APPEND, null);
                    return Boolean.valueOf(aVar.g() != null);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
            static final class b extends Lambda implements Function1<d9.a<Key, Value>, Boolean> {
                final /* synthetic */ r0.b l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(r0.b bVar) {
                    super(1);
                    this.l = bVar;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    w wVar = w.REFRESH;
                    aVar.c(wVar);
                    aVar.k(wVar, new u.Error(((r0.b.a) this.l).getThrowable()));
                    return Boolean.valueOf(aVar.g() != null);
                }
            }

            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", "Ld9/p0;", "a", "(Ld9/a;)Ld9/p0;"}, k = 3, mv = {1, 8, 0})
            static final class c extends Lambda implements Function1<d9.a<Key, Value>, PagingState<Key, Value>> {
                public static final c l = new c();

                c() {
                    super(1);
                }

                @Nullable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PagingState<Key, Value> invoke(@NotNull d9.a<Key, Value> aVar) {
                    Intrinsics.checkNotNullParameter(aVar, "it");
                    return aVar.h();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(s0<Key, Value> s0Var, Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
                super(1, continuation);
                this.r = s0Var;
                this.s = booleanRef;
            }

            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.r, this.s, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws NoWhenBranchMatchedException {
                s0<Key, Value> s0Var;
                Ref.BooleanRef booleanRef;
                boolean zBooleanValue;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.q;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PagingState<Key, Value> pagingState = (PagingState) ((s0) this.r).accessorState.b(c.l);
                    if (pagingState != null) {
                        s0<Key, Value> s0Var2 = this.r;
                        Ref.BooleanRef booleanRef2 = this.s;
                        r0 r0Var = ((s0) s0Var2).remoteMediator;
                        w wVar = w.REFRESH;
                        this.o = s0Var2;
                        this.p = booleanRef2;
                        this.q = 1;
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
                booleanRef = (Ref.BooleanRef) this.p;
                s0Var = (s0) this.o;
                ResultKt.throwOnFailure(obj);
                r0.b bVar = (r0.b) obj;
                if (bVar instanceof r0.b.C0171b) {
                    zBooleanValue = ((Boolean) ((s0) s0Var).accessorState.b(new C0173a(bVar))).booleanValue();
                } else {
                    if (!(bVar instanceof r0.b.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zBooleanValue = ((Boolean) ((s0) s0Var).accessorState.b(new b(bVar))).booleanValue();
                }
                booleanRef.element = zBooleanValue;
                return Unit.INSTANCE;
            }

            @Nullable
            public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(s0<Key, Value> s0Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.q = s0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                b1 b1Var = ((s0) this.q).isolationRunner;
                a aVar = new a(this.q, booleanRef2, null);
                this.o = booleanRef2;
                this.p = 1;
                if (b1Var.b(2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                booleanRef = booleanRef2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef = (Ref.BooleanRef) this.o;
                ResultKt.throwOnFailure(obj);
            }
            if (booleanRef.element) {
                this.q.j();
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class h extends Lambda implements Function1<a<Key, Value>, Boolean> {
        final /* synthetic */ w l;
        final /* synthetic */ PagingState<Key, Value> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(w wVar, PagingState<Key, Value> pagingState) {
            super(1);
            this.l = wVar;
            this.p = pagingState;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            return Boolean.valueOf(aVar.a(this.l, this.p));
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class i extends Lambda implements Function1<a<Key, Value>, Unit> {
        final /* synthetic */ s0<Key, Value> l;
        final /* synthetic */ PagingState<Key, Value> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(s0<Key, Value> s0Var, PagingState<Key, Value> pagingState) {
            super(1);
            this.l = s0Var;
            this.p = pagingState;
        }

        public final void a(@NotNull a<Key, Value> aVar) {
            Intrinsics.checkNotNullParameter(aVar, "it");
            if (aVar.getRefreshAllowed()) {
                aVar.l(false);
                s0<Key, Value> s0Var = this.l;
                s0Var.l(((s0) s0Var).accessorState, w.REFRESH, this.p);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/a;", "accessorState", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/a;)V"}, k = 3, mv = {1, 8, 0})
    static final class j extends Lambda implements Function1<a<Key, Value>, Unit> {
        final /* synthetic */ List<w> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(List<w> list) {
            super(1);
            this.l = list;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(@NotNull a<Key, Value> aVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "accessorState");
            LoadStates loadStatesE = aVar.e();
            boolean z = loadStatesE.getRefresh() instanceof u.Error;
            aVar.b();
            if (z) {
                List<w> list = this.l;
                w wVar = w.REFRESH;
                list.add(wVar);
                aVar.j(wVar, a.EnumC0142a.UNBLOCKED);
            }
            if (loadStatesE.getAppend() instanceof u.Error) {
                if (!z) {
                    this.l.add(w.APPEND);
                }
                aVar.c(w.APPEND);
            }
            if (loadStatesE.getPrepend() instanceof u.Error) {
                if (!z) {
                    this.l.add(w.PREPEND);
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

    public s0(@NotNull kotlinx.coroutines.p0 p0Var, @NotNull r0<Key, Value> r0Var) {
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(r0Var, "remoteMediator");
        this.scope = p0Var;
        this.remoteMediator = r0Var;
        this.accessorState = new d9.b<>();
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
    public final void l(d9.b<Key, Value> bVar, w wVar, PagingState<Key, Value> pagingState) {
        if (((Boolean) bVar.b(new h(wVar, pagingState))).booleanValue()) {
            if (b.a[wVar.ordinal()] == 1) {
                k();
            } else {
                j();
            }
        }
    }

    @Override // d9.v0
    public void a() {
        this.accessorState.b(c.l);
    }

    @Override // d9.v0
    public void b(@NotNull w loadType, @NotNull PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        l(this.accessorState, loadType, pagingState);
    }

    @Override // d9.v0
    public void c(@NotNull PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        this.accessorState.b(new i(this, pagingState));
    }

    @Override // d9.v0
    public void d(@NotNull PagingState<Key, Value> pagingState) {
        Intrinsics.checkNotNullParameter(pagingState, "pagingState");
        ArrayList arrayList = new ArrayList();
        this.accessorState.b(new j(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b((w) it.next(), pagingState);
        }
    }

    @Override // d9.t0
    @NotNull
    public StateFlow<LoadStates> getState() {
        return this.accessorState.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // d9.t0
    @Nullable
    public Object initialize(@NotNull Continuation<? super r0.a> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.r = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, continuation);
            }
        } else {
            dVar = new d(this, continuation);
        }
        Object objA = dVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            r0<Key, Value> r0Var = this.remoteMediator;
            dVar.o = this;
            dVar.r = 1;
            objA = r0Var.a(dVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (s0) dVar.o;
            ResultKt.throwOnFailure(objA);
        }
        if (((r0.a) objA) == r0.a.LAUNCH_INITIAL_REFRESH) {
            this.accessorState.b(e.l);
        }
        return objA;
    }
}
