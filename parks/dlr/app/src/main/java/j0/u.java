package j0;

import androidx.compose.foundation.lazy.grid.LazyGridScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 :2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001fB \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJW\u0010\u0011\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004¢\u0006\u0002\b\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J°\u0001\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018¢\u0006\u0002\b\u00062#\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00042,\u0010\u0019\u001a(\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJB\u0010\u001c\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0018¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0011\u00109\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006;"}, d2 = {"Lj0/u;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Lk0/q;", "Lj0/o;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "key", "Lj0/f0;", "Lj0/c;", "span", "contentType", "Lj0/d0;", "item", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "Lkotlin/Function2;", "itemContent", "items", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "stickyHeader", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "Lj0/i1;", "a", "Lj0/i1;", "o", "()Lj0/i1;", "spanLayoutProvider", "Lk0/j1;", "b", "Lk0/j1;", "n", "()Lk0/j1;", "intervals", "", "c", "Z", "l", "()Z", "setHasCustomSpans$foundation_release", "(Z)V", "hasCustomSpans", "Landroidx/collection/i0;", "d", "Landroidx/collection/i0;", "_headerIndexes", "Landroidx/collection/p;", "m", "()Landroidx/collection/p;", "headerIndexes", "e", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridIntervalContent.kt\nandroidx/compose/foundation/lazy/grid/LazyGridIntervalContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/IntListKt\n*L\n1#1,103:1\n1#2:104\n905#3:105\n*S KotlinDebug\n*F\n+ 1 LazyGridIntervalContent.kt\nandroidx/compose/foundation/lazy/grid/LazyGridIntervalContent\n*L\n86#1:105\n*E\n"})
public final class u extends p005k0.q<o> implements LazyGridScope {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final a f16441e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f16442f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final Function2<f0, Integer, j0.c> f16443g = new Function2() { // from class: j0.t
        public final Object invoke(Object obj, Object obj2) {
            return u.k((f0) obj, ((Integer) obj2).intValue());
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i1 spanLayoutProvider = new i1(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p005k0.j1<o> intervals = new p005k0.j1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasCustomSpans;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.i0 _headerIndexes;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lj0/u$a;", "", "<init>", "()V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function4<d0, Integer, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<d0, p008n1.m, Integer, Unit> f16448a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super d0, ? super p008n1.m, ? super Integer, Unit> function3) {
            this.f16448a = function3;
        }

        public final void a(d0 d0Var, int i6, p008n1.m mVar, int i7) {
            if ((i7 & 6) == 0) {
                i7 |= mVar.changed(d0Var) ? 4 : 2;
            }
            if (!mVar.e((i7 & 131) != 130, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-291643851, i7, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.item.<anonymous> (LazyGridIntervalContent.kt:55)");
            }
            this.f16448a.invoke(d0Var, mVar, Integer.valueOf(i7 & 14));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((d0) obj, ((Number) obj2).intValue(), (p008n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function3<d0, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<d0, Integer, p008n1.m, Integer, Unit> f16449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f16450b;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function4<? super d0, ? super Integer, ? super p008n1.m, ? super Integer, Unit> function4, int i6) {
            this.f16449a = function4;
            this.f16450b = i6;
        }

        public final void a(d0 d0Var, p008n1.m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(d0Var) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(46791243, i6, -1, "androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.stickyHeader.<anonymous> (LazyGridIntervalContent.kt:88)");
            }
            this.f16449a.invoke(d0Var, Integer.valueOf(this.f16450b), mVar, Integer.valueOf(i6 & 14));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((d0) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public u(@NotNull Function1<? super LazyGridScope, Unit> function1) {
        function1.invoke(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0.c k(f0 f0Var, int i6) {
        return j0.c.a(g1.a(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p(Object obj, int i6) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0.c q(Function1 function1, f0 f0Var, int i6) {
        return (j0.c) function1.invoke(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object r(Object obj, int i6) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0.c s(f0 f0Var) {
        return j0.c.a(g1.a(f0Var.a()));
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void item(@Nullable final Object key, @Nullable final Function1<? super f0, j0.c> span, @Nullable final Object contentType, @NotNull Function3<? super d0, ? super p008n1.m, ? super Integer, Unit> content) {
        c().b(1, new o(key != null ? new Function1() { // from class: j0.q
            public final Object invoke(Object obj) {
                return u.p(key, ((Integer) obj).intValue());
            }
        } : null, span != null ? new Function2() { // from class: j0.r
            public final Object invoke(Object obj, Object obj2) {
                return u.q(span, (f0) obj, ((Integer) obj2).intValue());
            }
        } : f16443g, new Function1() { // from class: j0.s
            public final Object invoke(Object obj) {
                return u.r(contentType, ((Integer) obj).intValue());
            }
        }, v1.v.c(-291643851, true, new b(content))));
        if (span != null) {
            this.hasCustomSpans = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void items(int count, @Nullable Function1<? super Integer, ? extends Object> key, @Nullable Function2<? super f0, ? super Integer, j0.c> span, @NotNull Function1<? super Integer, ? extends Object> contentType, @NotNull Function4<? super d0, ? super Integer, ? super p008n1.m, ? super Integer, Unit> itemContent) {
        c().b(count, new o(key, span == null ? f16443g : span, contentType, itemContent));
        if (span != null) {
            this.hasCustomSpans = true;
        }
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getHasCustomSpans() {
        return this.hasCustomSpans;
    }

    @NotNull
    public final androidx.collection.p m() {
        androidx.collection.i0 i0Var = this._headerIndexes;
        return i0Var != null ? i0Var : androidx.collection.q.a();
    }

    @Override // p005k0.q
    @NotNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public p005k0.j1<o> c() {
        return this.intervals;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final i1 getSpanLayoutProvider() {
        return this.spanLayoutProvider;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void stickyHeader(@Nullable Object key, @Nullable Object contentType, @NotNull Function4<? super d0, ? super Integer, ? super p008n1.m, ? super Integer, Unit> content) {
        androidx.collection.i0 i0Var = this._headerIndexes;
        if (i0Var == null) {
            i0Var = new androidx.collection.i0(0, 1, null);
            this._headerIndexes = i0Var;
        }
        int size = c().getSize();
        i0Var.k(size);
        item(key, new Function1() { // from class: j0.p
            public final Object invoke(Object obj) {
                return u.s((f0) obj);
            }
        }, contentType, v1.v.c(46791243, true, new c(content, size)));
    }
}
