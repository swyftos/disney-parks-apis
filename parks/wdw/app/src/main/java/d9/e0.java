package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001(B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u000fJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010!\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%2\b\u0010$\u001a\u0004\u0018\u00010#H\u0000¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R,\u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u00101R$\u00108\u001a\u00020\n2\u0006\u00103\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00109\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00105R\u0016\u0010:\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00105R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00105R\u0016\u0010<\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00105R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010>R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R&\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001f0A8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR$\u0010J\u001a\u00020F2\u0006\u00103\u001a\u00020F8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b6\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u00107R$\u0010Q\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bN\u00107\"\u0004\bO\u0010PR$\u0010T\u001a\u00020\n2\u0006\u0010M\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bR\u00107\"\u0004\bS\u0010P¨\u0006U"}, d2 = {"Ld9/e0;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/h0;", "config", "<init>", "(Ld9/h0;)V", "Ld9/w;", "loadType", ResidentOffersDataFactory.EMPTY_STRING, "j", "(Ld9/w;)I", "Lpo0/i;", "f", "()Lpo0/i;", "e", "Ld9/o0$b$c;", "Ld9/a0;", "u", "(Ld9/o0$b$c;Ld9/w;)Ld9/a0;", "loadId", "page", ResidentOffersDataFactory.EMPTY_STRING, "r", "(ILd9/w;Ld9/o0$b$c;)Z", "Ld9/a0$a;", "event", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ld9/a0$a;)V", "Ld9/h1;", "hint", "i", "(Ld9/w;Ld9/h1;)Ld9/a0$a;", "Ld9/h1$a;", "viewportHint", "Ld9/p0;", "g", "(Ld9/h1$a;)Ld9/p0;", "a", "Ld9/h0;", ResidentOffersDataFactory.EMPTY_STRING, "b", "Ljava/util/List;", "_pages", ResidentOffersDataFactory.EMPTY_STRING, "c", "m", "()Ljava/util/List;", "pages", "<set-?>", "d", "I", "l", "()I", "initialPageIndex", "_placeholdersBefore", "_placeholdersAfter", "prependGenerationId", "appendGenerationId", "Loo0/g;", "Loo0/g;", "prependGenerationIdCh", "appendGenerationIdCh", ResidentOffersDataFactory.EMPTY_STRING, "k", "Ljava/util/Map;", "()Ljava/util/Map;", "failedHintsByLoadType", "Ld9/z;", "Ld9/z;", "p", "()Ld9/z;", "sourceLoadStates", "q", "storageCount", "value", "o", "t", "(I)V", "placeholdersBefore", "n", "s", "placeholdersAfter", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcherSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
public final class e0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final h0 config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final List<o0.b.c<Key, Value>> _pages;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<o0.b.c<Key, Value>> pages;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int initialPageIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int _placeholdersBefore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int _placeholdersAfter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int prependGenerationId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int appendGenerationId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final oo0.g<Integer> prependGenerationIdCh;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final oo0.g<Integer> appendGenerationIdCh;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Map<w, h1> failedHintsByLoadType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private z sourceLoadStates;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Ld9/e0$a;", ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Ld9/h0;", "config", "<init>", "(Ld9/h0;)V", "a", "Ld9/h0;", "Lwo0/a;", "b", "Lwo0/a;", "lock", "Ld9/e0;", "c", "Ld9/e0;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,396:1\n120#2,10:397\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n*L\n390#1:397,10\n*E\n"})
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final h0 config;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final wo0.a lock;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        private final e0<Key, Value> state;

        public a(@NotNull h0 h0Var) {
            Intrinsics.checkNotNullParameter(h0Var, "config");
            this.config = h0Var;
            this.lock = wo0.g.b(false, 1, (Object) null);
            this.state = new e0<>(h0Var, null);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<po0.j<? super Integer>, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ e0<Key, Value> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e0<Key, Value> e0Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = e0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((e0) this.p).appendGenerationIdCh.e(Boxing.boxInt(((e0) this.p).appendGenerationId));
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super Integer> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Key", "Value", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<po0.j<? super Integer>, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ e0<Key, Value> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e0<Key, Value> e0Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = e0Var;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.p, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((e0) this.p).prependGenerationIdCh.e(Boxing.boxInt(((e0) this.p).prependGenerationId));
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super Integer> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ e0(h0 h0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(h0Var);
    }

    @NotNull
    public final po0.i<Integer> e() {
        return po0.k.V(po0.k.r(this.appendGenerationIdCh), new c(this, null));
    }

    @NotNull
    public final po0.i<Integer> f() {
        return po0.k.V(po0.k.r(this.prependGenerationIdCh), new d(this, null));
    }

    @NotNull
    public final PagingState<Key, Value> g(@Nullable h1.a viewportHint) {
        Integer numValueOf;
        List list = CollectionsKt.toList(this.pages);
        if (viewportHint != null) {
            int iO = o();
            int i = -this.initialPageIndex;
            int lastIndex = CollectionsKt.getLastIndex(this.pages) - this.initialPageIndex;
            int pageOffset = viewportHint.getPageOffset();
            int i2 = i;
            while (i2 < pageOffset) {
                iO += i2 > lastIndex ? this.config.pageSize : this.pages.get(this.initialPageIndex + i2).d().size();
                i2++;
            }
            int indexInPage = iO + viewportHint.getIndexInPage();
            if (viewportHint.getPageOffset() < i) {
                indexInPage -= this.config.pageSize;
            }
            numValueOf = Integer.valueOf(indexInPage);
        } else {
            numValueOf = null;
        }
        return new PagingState<>(list, numValueOf, this.config, o());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void h(@NotNull a0.a<Value> event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.f() > this.pages.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.pages.size() + " but wanted to drop " + event.f()).toString());
        }
        this.failedHintsByLoadType.remove(event.getLoadType());
        this.sourceLoadStates.c(event.getLoadType(), u.NotLoading.INSTANCE.b());
        int i = b.a[event.getLoadType().ordinal()];
        if (i == 2) {
            int iF = event.f();
            for (int i2 = 0; i2 < iF; i2++) {
                this._pages.remove(0);
            }
            this.initialPageIndex -= event.f();
            t(event.getPlaceholdersRemaining());
            int i3 = this.prependGenerationId + 1;
            this.prependGenerationId = i3;
            this.prependGenerationIdCh.e(Integer.valueOf(i3));
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("cannot drop " + event.getLoadType());
        }
        int iF2 = event.f();
        for (int i4 = 0; i4 < iF2; i4++) {
            this._pages.remove(this.pages.size() - 1);
        }
        s(event.getPlaceholdersRemaining());
        int i5 = this.appendGenerationId + 1;
        this.appendGenerationId = i5;
        this.appendGenerationIdCh.e(Integer.valueOf(i5));
    }

    @Nullable
    public final a0.a<Value> i(@NotNull w loadType, @NotNull h1 hint) {
        int size;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(hint, "hint");
        if (this.config.maxSize == Integer.MAX_VALUE || this.pages.size() <= 2 || q() <= this.config.maxSize) {
            return null;
        }
        if (loadType == w.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int iO = 0;
        int i = 0;
        int i2 = 0;
        while (i < this.pages.size() && q() - i2 > this.config.maxSize) {
            int[] iArr = b.a;
            if (iArr[loadType.ordinal()] == 2) {
                size = this.pages.get(i).d().size();
            } else {
                List<o0.b.c<Key, Value>> list = this.pages;
                size = list.get(CollectionsKt.getLastIndex(list) - i).d().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? hint.getPresentedItemsBefore() : hint.getPresentedItemsAfter()) - i2) - size < this.config.prefetchDistance) {
                break;
            }
            i2 += size;
            i++;
        }
        if (i == 0) {
            return null;
        }
        int[] iArr2 = b.a;
        int lastIndex = iArr2[loadType.ordinal()] == 2 ? -this.initialPageIndex : (CollectionsKt.getLastIndex(this.pages) - this.initialPageIndex) - (i - 1);
        int lastIndex2 = iArr2[loadType.ordinal()] == 2 ? (i - 1) - this.initialPageIndex : CollectionsKt.getLastIndex(this.pages) - this.initialPageIndex;
        if (this.config.enablePlaceholders) {
            iO = (loadType == w.PREPEND ? o() : n()) + i2;
        }
        return new a0.a<>(loadType, lastIndex, lastIndex2, iO);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final int j(@NotNull w loadType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i = b.a[loadType.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i == 2) {
            return this.prependGenerationId;
        }
        if (i == 3) {
            return this.appendGenerationId;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final Map<w, h1> k() {
        return this.failedHintsByLoadType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getInitialPageIndex() {
        return this.initialPageIndex;
    }

    @NotNull
    public final List<o0.b.c<Key, Value>> m() {
        return this.pages;
    }

    public final int n() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersAfter;
        }
        return 0;
    }

    public final int o() {
        if (this.config.enablePlaceholders) {
            return this._placeholdersBefore;
        }
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final z getSourceLoadStates() {
        return this.sourceLoadStates;
    }

    public final int q() {
        Iterator<T> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((o0.b.c) it.next()).d().size();
        }
        return size;
    }

    public final boolean r(int loadId, @NotNull w loadType, @NotNull o0.b.c<Key, Value> page) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(page, "page");
        int i = b.a[loadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.pages.isEmpty()) {
                        throw new IllegalStateException("should've received an init before append");
                    }
                    if (loadId != this.appendGenerationId) {
                        return false;
                    }
                    this._pages.add(page);
                    s(page.getItemsAfter() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(n() - page.d().size(), 0) : page.getItemsAfter());
                    this.failedHintsByLoadType.remove(w.APPEND);
                }
            } else {
                if (this.pages.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (loadId != this.prependGenerationId) {
                    return false;
                }
                this._pages.add(0, page);
                this.initialPageIndex++;
                t(page.getItemsBefore() == Integer.MIN_VALUE ? RangesKt.coerceAtLeast(o() - page.d().size(), 0) : page.getItemsBefore());
                this.failedHintsByLoadType.remove(w.PREPEND);
            }
        } else {
            if (!this.pages.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (loadId != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this._pages.add(page);
            this.initialPageIndex = 0;
            s(page.getItemsAfter());
            t(page.getItemsBefore());
        }
        return true;
    }

    public final void s(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this._placeholdersAfter = i;
    }

    public final void t(int i) {
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        this._placeholdersBefore = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final a0<Value> u(@NotNull o0.b.c<Key, Value> cVar, @NotNull w wVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(wVar, "loadType");
        int[] iArr = b.a;
        int i = iArr[wVar.ordinal()];
        int size = 0;
        if (i != 1) {
            if (i == 2) {
                size = 0 - this.initialPageIndex;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.pages.size() - this.initialPageIndex) - 1;
            }
        }
        List listListOf = CollectionsKt.listOf(new TransformablePage(size, cVar.d()));
        int i2 = iArr[wVar.ordinal()];
        if (i2 == 1) {
            return a0.b.INSTANCE.c(listListOf, o(), n(), this.sourceLoadStates.d(), null);
        }
        if (i2 == 2) {
            return a0.b.INSTANCE.b(listListOf, o(), this.sourceLoadStates.d(), null);
        }
        if (i2 == 3) {
            return a0.b.INSTANCE.a(listListOf, n(), this.sourceLoadStates.d(), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private e0(h0 h0Var) throws NoWhenBranchMatchedException {
        this.config = h0Var;
        ArrayList arrayList = new ArrayList();
        this._pages = arrayList;
        this.pages = arrayList;
        this.prependGenerationIdCh = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.appendGenerationIdCh = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.failedHintsByLoadType = new LinkedHashMap();
        z zVar = new z();
        zVar.c(w.REFRESH, u.Loading.b);
        this.sourceLoadStates = zVar;
    }
}
