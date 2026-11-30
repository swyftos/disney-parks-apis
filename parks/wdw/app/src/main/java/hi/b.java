package hi;

import android.util.SparseIntArray;
import androidx.compose.foundation.lazy.LazyListState;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import i0.s;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import x1.c0;
import x1.d0;
import x1.z;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8G¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\nR$\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b8V@RX\u0096\u000e¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001f"}, d2 = {"Lhi/b;", "Lsi/a;", "Landroidx/compose/foundation/lazy/LazyListState;", f.KEY_TRACK_STATE, "Lgj/f;", "debouncer", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Lgj/f;)V", ResidentOffersDataFactory.EMPTY_STRING, "m", "()I", "i", "Landroidx/compose/foundation/lazy/LazyListState;", "Landroid/util/SparseIntArray;", "j", "Landroid/util/SparseIntArray;", "n", "()Landroid/util/SparseIntArray;", "itemSizeMap", "Lkotlin/Triple;", "k", "Lkotlin/Triple;", "lastScrollState", "l", "I", "e", "viewScrollX", "<set-?>", "f", "viewScrollY", "a", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyColumnScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1855#2,2:93\n*S KotlinDebug\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher\n*L\n78#1:93,2\n*E\n"})
public final class b extends si.a {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final cj.c o = new cj.c("LazyColumnScrollWatcher");

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final LazyListState state;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final SparseIntArray itemSizeMap;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private Triple<Integer, Integer, Integer> lastScrollState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final int viewScrollX;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int viewScrollY;

    /* JADX INFO: renamed from: hi.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhi/b$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/compose/foundation/lazy/LazyListState;", f.KEY_TRACK_STATE, "Lgj/f;", "debouncer", "Lx1/z;", "Lhi/b;", "Ljava/util/ArrayList;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/collections/ArrayList;", "a", "(Landroidx/compose/foundation/lazy/LazyListState;Lgj/f;)Lx1/z;", "Lcj/c;", "logger", "Lcj/c;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hi.b$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nLazyColumnScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher$Companion$Saver$1\n+ 2 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n1#1,92:1\n24#2:93\n*S KotlinDebug\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher$Companion$Saver$1\n*L\n30#1:93\n*E\n"})
        public static final class C0226a extends Lambda implements Function2<d0, b, ArrayList<Integer>> {
            public static final C0226a l = new C0226a();

            public C0226a() {
                super(2);
            }

            public final Object invoke(Object obj, Object obj2) {
                d0 d0Var = (d0) obj;
                b bVar = (b) obj2;
                Intrinsics.checkNotNullParameter(d0Var, "$this$Saver");
                Intrinsics.checkNotNullParameter(bVar, "watcher");
                int size = bVar.getItemSizeMap().size();
                b.o.f("Saving " + size + " items from " + bVar);
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(Integer.valueOf(bVar.getItemSizeMap().valueAt(i)));
                }
                return d0Var.a(arrayList) ? arrayList : new ArrayList();
            }
        }

        /* JADX INFO: renamed from: hi.b$a$b, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nLazyColumnScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher$Companion$Saver$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n1#1,92:1\n1864#2,3:93\n24#3:96\n*S KotlinDebug\n*F\n+ 1 LazyColumnScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyColumnScrollWatcher$Companion$Saver$2\n*L\n46#1:93,3\n49#1:96\n*E\n"})
        public static final class C0227b extends Lambda implements Function1<ArrayList<Integer>, b> {
            public final /* synthetic */ LazyListState l;
            public final /* synthetic */ gj.f p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0227b(LazyListState lazyListState, gj.f fVar) {
                super(1);
                this.l = lazyListState;
                this.p = fVar;
            }

            public final Object invoke(Object obj) {
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(arrayList, "intArray");
                b bVar = new b(this.l, this.p);
                bVar.getItemSizeMap().clear();
                int i = 0;
                for (Object obj2 : arrayList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    bVar.getItemSizeMap().put(i, ((Number) obj2).intValue());
                    i = i2;
                }
                b.o.f("Restored " + bVar.getItemSizeMap().size() + " items into " + bVar);
                return bVar;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<b, ArrayList<Integer>> a(LazyListState state, gj.f debouncer) {
            Intrinsics.checkNotNullParameter(state, f.KEY_TRACK_STATE);
            Intrinsics.checkNotNullParameter(debouncer, "debouncer");
            return c0.e(C0226a.l, new C0227b(state, debouncer));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(LazyListState lazyListState, gj.f fVar) {
        super(fVar);
        Intrinsics.checkNotNullParameter(lazyListState, f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.state = lazyListState;
        this.itemSizeMap = new SparseIntArray();
        this.lastScrollState = new Triple<>(-1, -1, -1);
    }

    private final int m() {
        for (s sVar : this.state.getLayoutInfo().h()) {
            this.itemSizeMap.put(sVar.getIndex(), sVar.getSize());
        }
        int firstVisibleItemIndex = this.state.getFirstVisibleItemIndex();
        int firstVisibleItemScrollOffset = this.state.getFirstVisibleItemScrollOffset();
        for (int i = 0; i < firstVisibleItemIndex; i++) {
            firstVisibleItemScrollOffset += this.itemSizeMap.get(i);
        }
        return firstVisibleItemScrollOffset;
    }

    @Override // si.a
    /* JADX INFO: renamed from: e, reason: from getter */
    public int getViewScrollX() {
        return this.viewScrollX;
    }

    @Override // si.a
    public int f() {
        Triple<Integer, Integer, Integer> triple = new Triple<>(Integer.valueOf(this.state.getFirstVisibleItemIndex()), Integer.valueOf(this.state.getFirstVisibleItemScrollOffset()), Integer.valueOf(this.state.getLayoutInfo().h().size()));
        if (!Intrinsics.areEqual(triple, this.lastScrollState)) {
            this.viewScrollY = m();
            this.lastScrollState = triple;
        }
        return this.viewScrollY;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final SparseIntArray getItemSizeMap() {
        return this.itemSizeMap;
    }
}
