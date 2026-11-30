package hi;

import android.util.SparseIntArray;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import j0.v;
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
import x3.r;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001 B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0017\u0010\u0012\u001a\u00020\r8G¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0015\u001a\u00020\r8G¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R(\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\nR$\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b8V@RX\u0096\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001e\u0010\n¨\u0006!"}, d2 = {"Lhi/c;", "Lsi/a;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", f.KEY_TRACK_STATE, "Lgj/f;", "debouncer", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lgj/f;)V", ResidentOffersDataFactory.EMPTY_STRING, "m", "()I", "i", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroid/util/SparseIntArray;", "j", "Landroid/util/SparseIntArray;", "n", "()Landroid/util/SparseIntArray;", "itemRowMap", "k", "o", "rowHeightMap", "Lkotlin/Triple;", "l", "Lkotlin/Triple;", "lastScrollState", "I", "e", "viewScrollX", "<set-?>", "f", "viewScrollY", "a", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyVerticalGridScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1855#2,2:126\n*S KotlinDebug\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher\n*L\n100#1:126,2\n*E\n"})
public final class c extends si.a {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final cj.c p = new cj.c("LazyVerticalGridScrollWatcher");

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final LazyGridState state;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final SparseIntArray itemRowMap;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final SparseIntArray rowHeightMap;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private Triple<Integer, Integer, Integer> lastScrollState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int viewScrollX;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int viewScrollY;

    /* JADX INFO: renamed from: hi.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lhi/c$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", f.KEY_TRACK_STATE, "Lgj/f;", "debouncer", "Lx1/z;", "Lhi/c;", "Ljava/util/ArrayList;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/collections/ArrayList;", "a", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Lgj/f;)Lx1/z;", "Lcj/c;", "logger", "Lcj/c;", "compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: hi.c$a$a, reason: collision with other inner class name */
        @SourceDebugExtension({"SMAP\nLazyVerticalGridScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher$Companion$Saver$1\n+ 2 SparseIntArray.kt\nandroidx/core/util/SparseIntArrayKt\n*L\n1#1,125:1\n24#2:126\n24#2:127\n*S KotlinDebug\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher$Companion$Saver$1\n*L\n30#1:126\n31#1:127\n*E\n"})
        public static final class C0228a extends Lambda implements Function2<d0, c, ArrayList<Integer>> {
            public static final C0228a l = new C0228a();

            public C0228a() {
                super(2);
            }

            public final Object invoke(Object obj, Object obj2) {
                d0 d0Var = (d0) obj;
                c cVar = (c) obj2;
                Intrinsics.checkNotNullParameter(d0Var, "$this$Saver");
                Intrinsics.checkNotNullParameter(cVar, "watcher");
                int size = cVar.getItemRowMap().size();
                int size2 = cVar.getRowHeightMap().size();
                c.p.f("Saving " + size + '/' + size2 + " items/rows from " + cVar);
                ArrayList arrayList = new ArrayList(size + 2 + size2);
                arrayList.add(Integer.valueOf(size));
                arrayList.add(Integer.valueOf(size2));
                for (int i = 0; i < size; i++) {
                    arrayList.add(Integer.valueOf(cVar.getItemRowMap().valueAt(i)));
                }
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList.add(Integer.valueOf(cVar.getRowHeightMap().valueAt(i2)));
                }
                return d0Var.a(arrayList) ? arrayList : new ArrayList();
            }
        }

        /* JADX INFO: renamed from: hi.c$a$b */
        @SourceDebugExtension({"SMAP\nLazyVerticalGridScrollWatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher$Companion$Saver$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n1864#3,3:127\n*S KotlinDebug\n*F\n+ 1 LazyVerticalGridScrollWatcher.kt\ncom/contentsquare/android/compose/analytics/exposuremetrics/scroll/LazyVerticalGridScrollWatcher$Companion$Saver$2\n*L\n60#1:127,3\n*E\n"})
        public static final class b extends Lambda implements Function1<ArrayList<Integer>, c> {
            public final /* synthetic */ LazyGridState l;
            public final /* synthetic */ gj.f p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(LazyGridState lazyGridState, gj.f fVar) {
                super(1);
                this.l = lazyGridState;
                this.p = fVar;
            }

            public final Object invoke(Object obj) {
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(arrayList, "intArray");
                c cVar = new c(this.l, this.p);
                int i = 0;
                Object obj2 = 0;
                int iIntValue = ((Number) (CollectionsKt.getLastIndex(arrayList) >= 0 ? arrayList.get(0) : obj2)).intValue();
                int iIntValue2 = ((Number) (1 <= CollectionsKt.getLastIndex(arrayList) ? arrayList.get(1) : 0)).intValue();
                if (iIntValue + iIntValue2 > 0) {
                    cVar.getItemRowMap().clear();
                    cVar.getRowHeightMap().clear();
                    for (Object obj3 : arrayList) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        int iIntValue3 = ((Number) obj3).intValue();
                        if (i < 2 || i >= iIntValue + 2) {
                            int i3 = iIntValue + 2;
                            if (i >= i3) {
                                cVar.getRowHeightMap().put(i - i3, iIntValue3);
                            }
                        } else {
                            cVar.getItemRowMap().put(i - 2, iIntValue3);
                        }
                        i = i2;
                    }
                }
                c.p.f("Restored " + iIntValue + '/' + iIntValue2 + " items/rows into " + cVar);
                return cVar;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z<c, ArrayList<Integer>> a(LazyGridState state, gj.f debouncer) {
            Intrinsics.checkNotNullParameter(state, f.KEY_TRACK_STATE);
            Intrinsics.checkNotNullParameter(debouncer, "debouncer");
            return c0.e(C0228a.l, new b(state, debouncer));
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LazyGridState lazyGridState, gj.f fVar) {
        super(fVar);
        Intrinsics.checkNotNullParameter(lazyGridState, f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(fVar, "debouncer");
        this.state = lazyGridState;
        this.itemRowMap = new SparseIntArray();
        this.rowHeightMap = new SparseIntArray();
        this.lastScrollState = new Triple<>(-1, -1, -1);
    }

    private final int m() {
        for (v vVar : this.state.getLayoutInfo().h()) {
            int index = vVar.getIndex();
            int iK = vVar.k();
            if (iK != -1) {
                this.itemRowMap.put(index, iK);
            }
            int iF = r.f(vVar.a());
            if (iF > this.rowHeightMap.get(iK)) {
                this.rowHeightMap.put(iK, iF);
            }
        }
        int i = this.itemRowMap.get(this.state.getFirstVisibleItemIndex());
        int firstVisibleItemScrollOffset = this.state.getFirstVisibleItemScrollOffset();
        for (int i2 = 0; i2 < i; i2++) {
            firstVisibleItemScrollOffset += this.rowHeightMap.get(i2);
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
    public final SparseIntArray getItemRowMap() {
        return this.itemRowMap;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final SparseIntArray getRowHeightMap() {
        return this.rowHeightMap;
    }
}
