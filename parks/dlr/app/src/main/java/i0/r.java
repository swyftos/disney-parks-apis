package i0;

import androidx.compose.foundation.lazy.LazyListScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005k0.j1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u008f\u0001\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00042#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00042,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\n¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u0017\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u0019\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0012¢\u0006\u0002\b\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Li0/r;", "Lk0/q;", "Li0/o;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "count", "Lkotlin/ParameterName;", "name", "index", "", "key", "contentType", "Lkotlin/Function2;", "Li0/h;", "itemContent", "items", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "item", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "stickyHeader", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function4;)V", "Lk0/j1;", "a", "Lk0/j1;", "i", "()Lk0/j1;", "intervals", "Landroidx/collection/i0;", "b", "Landroidx/collection/i0;", "_headerIndexes", "Landroidx/collection/p;", "h", "()Landroidx/collection/p;", "headerIndexes", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListIntervalContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n905#2:81\n1#3:82\n*S KotlinDebug\n*F\n+ 1 LazyListIntervalContent.kt\nandroidx/compose/foundation/lazy/LazyListIntervalContent\n*L\n67#1:81\n*E\n"})
public final class r extends p005k0.q<o> implements LazyListScope {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j1<o> intervals = new j1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private androidx.collection.i0 _headerIndexes;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function4<h, Integer, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<h, p008n1.m, Integer, Unit> f12590a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super h, ? super p008n1.m, ? super Integer, Unit> function3) {
            this.f12590a = function3;
        }

        public final void a(h hVar, int i6, p008n1.m mVar, int i7) {
            if ((i7 & 6) == 0) {
                i7 |= mVar.changed(hVar) ? 4 : 2;
            }
            if (!mVar.e((i7 & 131) != 130, i7 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-857469575, i7, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.item.<anonymous> (LazyListIntervalContent.kt:56)");
            }
            this.f12590a.invoke(hVar, mVar, Integer.valueOf(i7 & 14));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((h) obj, ((Number) obj2).intValue(), (p008n1.m) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function3<h, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function4<h, Integer, p008n1.m, Integer, Unit> f12591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12592b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function4<? super h, ? super Integer, ? super p008n1.m, ? super Integer, Unit> function4, int i6) {
            this.f12591a = function4;
            this.f12592b = i6;
        }

        public final void a(h hVar, p008n1.m mVar, int i6) {
            if ((i6 & 6) == 0) {
                i6 |= mVar.changed(hVar) ? 4 : 2;
            }
            if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1588696110, i6, -1, "androidx.compose.foundation.lazy.LazyListIntervalContent.stickyHeader.<anonymous> (LazyListIntervalContent.kt:70)");
            }
            this.f12591a.invoke(hVar, Integer.valueOf(this.f12592b), mVar, Integer.valueOf(i6 & 14));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((h) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public r(@NotNull Function1<? super LazyListScope, Unit> function1) {
        function1.invoke(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object j(Object obj, int i6) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(Object obj, int i6) {
        return obj;
    }

    @NotNull
    public final androidx.collection.p h() {
        androidx.collection.i0 i0Var = this._headerIndexes;
        return i0Var != null ? i0Var : androidx.collection.q.a();
    }

    @Override // p005k0.q
    @NotNull
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public j1<o> c() {
        return this.intervals;
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void item(@Nullable final Object key, @Nullable final Object contentType, @NotNull Function3<? super h, ? super p008n1.m, ? super Integer, Unit> content) {
        c().b(1, new o(key != null ? new Function1() { // from class: i0.p
            public final Object invoke(Object obj) {
                return r.j(key, ((Integer) obj).intValue());
            }
        } : null, new Function1() { // from class: i0.q
            public final Object invoke(Object obj) {
                return r.k(contentType, ((Integer) obj).intValue());
            }
        }, v1.v.c(-857469575, true, new a(content))));
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void items(int count, @Nullable Function1<? super Integer, ? extends Object> key, @NotNull Function1<? super Integer, ? extends Object> contentType, @NotNull Function4<? super h, ? super Integer, ? super p008n1.m, ? super Integer, Unit> itemContent) {
        c().b(count, new o(key, contentType, itemContent));
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void stickyHeader(@Nullable Object key, @Nullable Object contentType, @NotNull Function4<? super h, ? super Integer, ? super p008n1.m, ? super Integer, Unit> content) {
        androidx.collection.i0 i0Var = this._headerIndexes;
        if (i0Var == null) {
            i0Var = new androidx.collection.i0(0, 1, null);
            this._headerIndexes = i0Var;
        }
        i0Var.k(c().getSize());
        item(key, contentType, v1.v.c(-1588696110, true, new b(content, c().getSize())));
    }
}
