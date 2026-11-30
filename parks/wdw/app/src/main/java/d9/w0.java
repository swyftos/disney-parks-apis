package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\u00020\u0001B]\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012L\u0010\f\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f\"\b\b\u0002\u0010\u0003*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017*\b\u0012\u0004\u0012\u00028\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u001a\"\b\b\u0002\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u001a\"\b\b\u0002\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010 ¢\u0006\u0004\b!\u0010\"J$\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010#H\u0086@¢\u0006\u0004\b$\u0010%J$\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010&H\u0086@¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b*\u0010+R]\u0010\f\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010,\u001a\u0004\b-\u0010.R#\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f0/8\u0006¢\u0006\f\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102R\"\u00109\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010<\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108R\u0017\u0010A\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b'\u0010>\u001a\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010O\u001a\u00020I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010R\u001a\u00020I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR\"\u0010V\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00104\u001a\u0004\bT\u00106\"\u0004\bU\u00108R\"\u0010Z\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00104\u001a\u0004\bX\u00106\"\u0004\bY\u00108¨\u0006["}, d2 = {"Ld9/w0;", ResidentOffersDataFactory.EMPTY_STRING, "R", "T", "Ld9/d1;", "terminalSeparatorType", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "before", "after", "Lkotlin/coroutines/Continuation;", "generator", "<init>", "(Ld9/d1;Lkotlin/jvm/functions/Function3;)V", "Ld9/e1;", "originalPage", "i", "(Ld9/e1;)Ld9/e1;", "Ld9/a0;", "event", "c", "(Ld9/a0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/a0$b;", "a", "(Ld9/a0$b;)Ld9/a0$b;", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ld9/a0$b;Ld9/d1;)Z", "g", "d", "(Ld9/a0$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/a0$a;", "b", "(Ld9/a0$a;)Ld9/a0$a;", "Ld9/a0$c;", "e", "(Ld9/a0$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/a0$d;", "f", "(Ld9/a0$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld9/d1;", "getTerminalSeparatorType", "()Ld9/d1;", "Lkotlin/jvm/functions/Function3;", "getGenerator", "()Lkotlin/jvm/functions/Function3;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/List;", "getPageStash", "()Ljava/util/List;", "pageStash", "Z", "getEndTerminalSeparatorDeferred", "()Z", "setEndTerminalSeparatorDeferred", "(Z)V", "endTerminalSeparatorDeferred", "getStartTerminalSeparatorDeferred", "setStartTerminalSeparatorDeferred", "startTerminalSeparatorDeferred", "Ld9/z;", "Ld9/z;", "getSourceStates", "()Ld9/z;", "sourceStates", "Ld9/v;", "Ld9/v;", "getMediatorStates", "()Ld9/v;", "setMediatorStates", "(Ld9/v;)V", "mediatorStates", ResidentOffersDataFactory.EMPTY_STRING, "I", "getPlaceholdersBefore", "()I", "setPlaceholdersBefore", "(I)V", "placeholdersBefore", "getPlaceholdersAfter", "setPlaceholdersAfter", "placeholdersAfter", "j", "getFooterAdded", "setFooterAdded", "footerAdded", "k", "getHeaderAdded", "setHeaderAdded", "headerAdded", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeparators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 PageEvent.kt\nandroidx/paging/PageEvent$Insert\n*L\n1#1,608:1\n1#2:609\n1726#3,3:610\n2661#3,7:621\n116#4,8:613\n116#4,8:628\n*S KotlinDebug\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState\n*L\n264#1:610,3\n406#1:621,7\n315#1:613,8\n481#1:628,8\n*E\n"})
final class w0<R, T extends R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d1 terminalSeparatorType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function3<T, T, Continuation<? super R>, Object> generator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<TransformablePage<T>> pageStash;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean endTerminalSeparatorDeferred;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean startTerminalSeparatorDeferred;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final z sourceStates;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private LoadStates mediatorStates;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int placeholdersBefore;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int placeholdersAfter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean footerAdded;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean headerAdded;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d1.values().length];
            try {
                iArr[d1.FULLY_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d1.SOURCE_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00028\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "R", "T", "Ld9/e1;", "stash", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ld9/e1;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nSeparators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState$onDrop$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,608:1\n12774#2,2:609\n*S KotlinDebug\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState$onDrop$1\n*L\n508#1:609,2\n*E\n"})
    static final class b extends Lambda implements Function1<TransformablePage<T>, Boolean> {
        final /* synthetic */ IntRange l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(IntRange intRange) {
            super(1);
            this.l = intRange;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull TransformablePage<T> transformablePage) {
            Intrinsics.checkNotNullParameter(transformablePage, "stash");
            int[] originalPageOffsets = transformablePage.getOriginalPageOffsets();
            IntRange intRange = this.l;
            boolean z = false;
            for (int i : originalPageOffsets) {
                if (intRange.contains(i)) {
                    z = true;
                    break;
                }
            }
            return Boolean.valueOf(z);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {0, 1, 2}, l = {214, 216, 217}, m = "onEvent", n = {"this", "this", "this"}, s = {"L$0", "L$0", "L$0"})
    static final class c extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        final /* synthetic */ w0<R, T> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w0<R, T> w0Var, Continuation<? super c> continuation) {
            super(continuation);
            this.q = w0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.c(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9}, l = {307, 370, 382, 388, 400, 409, 431, 440, 453, 464}, m = "onInsert", n = {"this", "event", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "pageIndex", "this", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "lastStash", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", "page", "pageBefore", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", "page", "pageBefore", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "this", "event", "outList", "stashOutList", "lastNonEmptyPage", "eventTerminatesEnd", "eventEmpty", "pageIndex", "this", "event", "outList", "stashOutList", "pageBefore"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class d extends ContinuationImpl {
        int A;
        int B;
        /* synthetic */ Object C;
        final /* synthetic */ w0<R, T> D;
        int E;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        Object w;
        Object x;
        boolean y;
        int z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w0<R, T> w0Var, Continuation<? super d> continuation) {
            super(continuation);
            this.D = w0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.C = obj;
            this.E |= Integer.MIN_VALUE;
            return this.D.d(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {0, 0, 0, 0, 0}, l = {564}, m = "onStaticList", n = {"this", "event", "data", "item", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class e extends ContinuationImpl {
        Object o;
        Object p;
        Object q;
        Object r;
        int s;
        int t;
        /* synthetic */ Object u;
        final /* synthetic */ w0<R, T> v;
        int w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(w0<R, T> w0Var, Continuation<? super e> continuation) {
            super(continuation);
            this.v = w0Var;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.u = obj;
            this.w |= Integer.MIN_VALUE;
            return this.v.f(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w0(@NotNull d1 d1Var, @NotNull Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(d1Var, "terminalSeparatorType");
        Intrinsics.checkNotNullParameter(function3, "generator");
        this.terminalSeparatorType = d1Var;
        this.generator = function3;
        this.pageStash = new ArrayList();
        this.sourceStates = new z();
    }

    private final <T> TransformablePage<T> i(TransformablePage<T> originalPage) {
        int[] originalPageOffsets = originalPage.getOriginalPageOffsets();
        List listListOf = CollectionsKt.listOf(new Object[]{CollectionsKt.first(originalPage.b()), CollectionsKt.last(originalPage.b())});
        int hintOriginalPageOffset = originalPage.getHintOriginalPageOffset();
        List<Integer> listC = originalPage.c();
        Integer numValueOf = Integer.valueOf(listC != null ? ((Number) CollectionsKt.first(listC)).intValue() : 0);
        List<Integer> listC2 = originalPage.c();
        return new TransformablePage<>(originalPageOffsets, listListOf, hintOriginalPageOffset, CollectionsKt.listOf(new Integer[]{numValueOf, Integer.valueOf(listC2 != null ? ((Number) CollectionsKt.last(listC2)).intValue() : CollectionsKt.getLastIndex(originalPage.b()))}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final a0.b<R> a(@NotNull a0.b<T> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return bVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final a0.a<R> b(@NotNull a0.a<T> event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        this.sourceStates.c(event.getLoadType(), u.NotLoading.INSTANCE.b());
        w loadType = event.getLoadType();
        w wVar = w.PREPEND;
        if (loadType == wVar) {
            this.placeholdersBefore = event.getPlaceholdersRemaining();
            this.headerAdded = false;
        } else if (event.getLoadType() == w.APPEND) {
            this.placeholdersAfter = event.getPlaceholdersRemaining();
            this.footerAdded = false;
        }
        if (this.pageStash.isEmpty()) {
            if (event.getLoadType() == wVar) {
                this.startTerminalSeparatorDeferred = false;
            } else {
                this.endTerminalSeparatorDeferred = false;
            }
        }
        CollectionsKt.removeAll(this.pageStash, new b(new IntRange(event.getMinPageOffset(), event.getMaxPageOffset())));
        return event;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007b, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r8 == r1) goto L37;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(@org.jetbrains.annotations.NotNull d9.a0<T> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super d9.a0<R>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof d9.w0.c
            if (r0 == 0) goto L13
            r0 = r8
            d9.w0$c r0 = (d9.w0.c) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            d9.w0$c r0 = new d9.w0$c
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.r
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.o
            d9.w0 r6 = (d9.w0) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L92
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            java.lang.Object r6 = r0.o
            d9.w0 r6 = (d9.w0) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L7e
        L43:
            java.lang.Object r6 = r0.o
            d9.w0 r6 = (d9.w0) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L4b:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7 instanceof d9.a0.b
            if (r8 == 0) goto L62
            d9.a0$b r7 = (d9.a0.b) r7
            r0.o = r6
            r0.r = r5
            java.lang.Object r8 = r6.d(r7, r0)
            if (r8 != r1) goto L5f
            goto L91
        L5f:
            d9.a0 r8 = (d9.a0) r8
            goto L94
        L62:
            boolean r8 = r7 instanceof d9.a0.a
            if (r8 == 0) goto L6d
            d9.a0$a r7 = (d9.a0.a) r7
            d9.a0$a r8 = r6.b(r7)
            goto L94
        L6d:
            boolean r8 = r7 instanceof d9.a0.c
            if (r8 == 0) goto L81
            d9.a0$c r7 = (d9.a0.c) r7
            r0.o = r6
            r0.r = r4
            java.lang.Object r8 = r6.e(r7, r0)
            if (r8 != r1) goto L7e
            goto L91
        L7e:
            d9.a0 r8 = (d9.a0) r8
            goto L94
        L81:
            boolean r8 = r7 instanceof d9.a0.d
            if (r8 == 0) goto Lbf
            d9.a0$d r7 = (d9.a0.d) r7
            r0.o = r6
            r0.r = r3
            java.lang.Object r8 = r6.f(r7, r0)
            if (r8 != r1) goto L92
        L91:
            return r1
        L92:
            d9.a0 r8 = (d9.a0) r8
        L94:
            boolean r7 = r6.endTerminalSeparatorDeferred
            if (r7 == 0) goto La9
            java.util.List<d9.e1<T extends R>> r7 = r6.pageStash
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto La1
            goto La9
        La1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "deferred endTerm, page stash should be empty"
            r6.<init>(r7)
            throw r6
        La9:
            boolean r7 = r6.startTerminalSeparatorDeferred
            if (r7 == 0) goto Lbe
            java.util.List<d9.e1<T extends R>> r6 = r6.pageStash
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto Lb6
            goto Lbe
        Lb6:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "deferred startTerm, page stash should be empty"
            r6.<init>(r7)
            throw r6
        Lbe:
            return r8
        Lbf:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.w0.c(d9.a0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:133:0x042d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0463  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x0463 -> B:137:0x0466). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:192:0x0657 -> B:193:0x065c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x0740 -> B:217:0x0741). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object d(@org.jetbrains.annotations.NotNull d9.a0.b<T> r28, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super d9.a0.b<R>> r29) {
        /*
            Method dump skipped, instruction units count: 2086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.w0.d(d9.a0$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object e(@NotNull a0.c<T> cVar, @NotNull Continuation<? super a0<R>> continuation) {
        LoadStates loadStates = this.mediatorStates;
        if (Intrinsics.areEqual(this.sourceStates.d(), cVar.getSource()) && Intrinsics.areEqual(loadStates, cVar.getMediator())) {
            Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.SeparatorState>");
            return cVar;
        }
        this.sourceStates.b(cVar.getSource());
        this.mediatorStates = cVar.getMediator();
        if (cVar.getMediator() != null && cVar.getMediator().getPrepend().getEndOfPaginationReached()) {
            if (!Intrinsics.areEqual(loadStates != null ? loadStates.getPrepend() : null, cVar.getMediator().getPrepend())) {
                return d(a0.b.INSTANCE.b(CollectionsKt.emptyList(), this.placeholdersBefore, cVar.getSource(), cVar.getMediator()), continuation);
            }
        }
        if (cVar.getMediator() != null && cVar.getMediator().getAppend().getEndOfPaginationReached()) {
            if (!Intrinsics.areEqual(loadStates != null ? loadStates.getAppend() : null, cVar.getMediator().getAppend())) {
                return d(a0.b.INSTANCE.a(CollectionsKt.emptyList(), this.placeholdersAfter, cVar.getSource(), cVar.getMediator()), continuation);
            }
        }
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type androidx.paging.PageEvent<R of androidx.paging.SeparatorState>");
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0082  */
    /* JADX WARN: Code duplicated, block: B:22:0x008c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0091  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0082 -> B:21:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object f(@org.jetbrains.annotations.NotNull d9.a0.d<T> r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super d9.a0<R>> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof d9.w0.e
            if (r0 == 0) goto L13
            r0 = r11
            d9.w0$e r0 = (d9.w0.e) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            d9.w0$e r0 = new d9.w0$e
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.u
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.w
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            int r9 = r0.t
            int r10 = r0.s
            java.lang.Object r2 = r0.r
            java.lang.Object r4 = r0.q
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r5 = r0.p
            d9.a0$d r5 = (d9.a0.d) r5
            java.lang.Object r6 = r0.o
            d9.w0 r6 = (d9.w0) r6
            kotlin.ResultKt.throwOnFailure(r11)
            r8 = r6
            r6 = r9
            r9 = r8
            goto L8a
        L3e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L46:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.List r2 = r10.c()
            int r2 = r2.size()
            if (r2 < 0) goto L9f
            r4 = 0
        L59:
            java.util.List r5 = r10.c()
            int r6 = r4 + (-1)
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r5, r6)
            java.util.List r6 = r10.c()
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r6, r4)
            kotlin.jvm.functions.Function3<T extends R, T extends R, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r7 = r9.generator
            r0.o = r9
            r0.p = r10
            r0.q = r11
            r0.r = r6
            r0.s = r4
            r0.t = r2
            r0.w = r3
            java.lang.Object r5 = r7.invoke(r5, r6, r0)
            if (r5 != r1) goto L82
            return r1
        L82:
            r8 = r5
            r5 = r10
            r10 = r4
            r4 = r11
            r11 = r8
            r8 = r6
            r6 = r2
            r2 = r8
        L8a:
            if (r11 == 0) goto L8f
            r4.add(r11)
        L8f:
            if (r2 == 0) goto L94
            r4.add(r2)
        L94:
            if (r10 == r6) goto L9d
            int r10 = r10 + 1
            r11 = r4
            r2 = r6
            r4 = r10
            r10 = r5
            goto L59
        L9d:
            r11 = r4
            r10 = r5
        L9f:
            d9.a0$d r9 = new d9.a0$d
            d9.v r0 = r10.getSourceLoadStates()
            d9.v r10 = r10.getMediatorLoadStates()
            r9.<init>(r11, r0, r10)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.w0.f(d9.a0$d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> boolean g(@NotNull a0.b<T> bVar, @NotNull d1 d1Var) throws NoWhenBranchMatchedException {
        u append;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(d1Var, "terminalSeparatorType");
        if (bVar.getLoadType() == w.PREPEND) {
            return this.endTerminalSeparatorDeferred;
        }
        int i = a.a[d1Var.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return bVar.getSourceLoadStates().getAppend().getEndOfPaginationReached();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!bVar.getSourceLoadStates().getAppend().getEndOfPaginationReached()) {
            return false;
        }
        LoadStates mediatorLoadStates = bVar.getMediatorLoadStates();
        return mediatorLoadStates == null || (append = mediatorLoadStates.getAppend()) == null || append.getEndOfPaginationReached();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> boolean h(@NotNull a0.b<T> bVar, @NotNull d1 d1Var) throws NoWhenBranchMatchedException {
        u prepend;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(d1Var, "terminalSeparatorType");
        if (bVar.getLoadType() == w.APPEND) {
            return this.startTerminalSeparatorDeferred;
        }
        int i = a.a[d1Var.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return bVar.getSourceLoadStates().getPrepend().getEndOfPaginationReached();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!bVar.getSourceLoadStates().getPrepend().getEndOfPaginationReached()) {
            return false;
        }
        LoadStates mediatorLoadStates = bVar.getMediatorLoadStates();
        return mediatorLoadStates == null || (prepend = mediatorLoadStates.getPrepend()) == null || prepend.getEndOfPaginationReached();
    }
}
