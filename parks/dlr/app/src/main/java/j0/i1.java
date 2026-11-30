package j0;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001:\u0003\n\u0019\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010#\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0016\u0010$\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R*\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b(\u0010.\"\u0004\b/\u00100R\u0014\u00102\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010.R\u0011\u00103\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010.¨\u00064"}, d2 = {"Lj0/i1;", "", "Lj0/u;", "gridContent", "<init>", "(Lj0/u;)V", "", "currentSlotsPerLine", "", "Lj0/c;", "c", "(I)Ljava/util/List;", "", "i", "()V", "lineIndex", "Lj0/i1$c;", "d", "(I)Lj0/i1$c;", "itemIndex", "e", "(I)I", "maxSpan", "k", "(II)I", "a", "Lj0/u;", "Ljava/util/ArrayList;", "Lj0/i1$a;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "buckets", "I", "lastLineIndex", "lastLineStartItemIndex", "lastLineStartKnownSpan", "f", "cachedBucketIndex", "", "g", "Ljava/util/List;", "cachedBucket", "h", "previousDefaultSpans", "value", "()I", "j", "(I)V", "slotsPerLine", "bucketSize", "totalSize", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridSpanLayoutProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,258:1\n1#2:259\n51#3,4:260\n51#3,4:264\n97#3,4:268\n97#3,4:272\n*S KotlinDebug\n*F\n+ 1 LazyGridSpanLayoutProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider\n*L\n122#1:260,4\n151#1:264,4\n185#1:268,4\n197#1:272,4\n*E\n"})
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u gridContent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList<a> buckets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int lastLineIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int lastLineStartItemIndex;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int lastLineStartKnownSpan;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int cachedBucketIndex;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<Integer> cachedBucket;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private List<j0.c> previousDefaultSpans;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int slotsPerLine;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\u0005\u0010\tR\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lj0/i1$b;", "Lj0/f0;", "<init>", "()V", "", "b", "I", "getMaxCurrentLineSpan", "()I", "(I)V", "maxCurrentLineSpan", "c", "a", "maxLineSpan", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f16285a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static int maxCurrentLineSpan;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private static int maxLineSpan;

        private b() {
        }

        @Override // j0.f0
        public int a() {
            return maxLineSpan;
        }

        public void b(int i6) {
            maxCurrentLineSpan = i6;
        }

        public void c(int i6) {
            maxLineSpan = i6;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lj0/i1$c;", "", "", "firstItemIndex", "", "Lj0/c;", "spans", "<init>", "(ILjava/util/List;)V", "a", "I", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final List<j0.c> spans;

        public c(int i6, @NotNull List<j0.c> list) {
            this.firstItemIndex = i6;
            this.spans = list;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        @NotNull
        public final List<j0.c> b() {
            return this.spans;
        }
    }

    public i1(@NotNull u uVar) {
        this.gridContent = uVar;
        ArrayList<a> arrayList = new ArrayList<>();
        int i6 = 0;
        arrayList.add(new a(i6, i6, 2, null));
        this.buckets = arrayList;
        this.cachedBucketIndex = -1;
        this.cachedBucket = new ArrayList();
        this.previousDefaultSpans = CollectionsKt.emptyList();
    }

    private final int b() {
        return ((int) Math.sqrt((((double) h()) * 1.0d) / ((double) this.slotsPerLine))) + 1;
    }

    private final List<j0.c> c(int currentSlotsPerLine) {
        if (currentSlotsPerLine == this.previousDefaultSpans.size()) {
            return this.previousDefaultSpans;
        }
        ArrayList arrayList = new ArrayList(currentSlotsPerLine);
        for (int i6 = 0; i6 < currentSlotsPerLine; i6++) {
            arrayList.add(j0.c.a(g1.a(1)));
        }
        this.previousDefaultSpans = arrayList;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(int i6, a aVar) {
        return aVar.getFirstItemIndex() - i6;
    }

    private final void i() {
        this.buckets.clear();
        int i6 = 0;
        this.buckets.add(new a(i6, i6, 2, null));
        this.lastLineIndex = 0;
        this.lastLineStartItemIndex = 0;
        this.lastLineStartKnownSpan = 0;
        this.cachedBucketIndex = -1;
        this.cachedBucket.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    @NotNull
    public final c d(int lineIndex) {
        int i6;
        boolean z5;
        int i7;
        int i8;
        if (!this.gridContent.getHasCustomSpans()) {
            int i9 = lineIndex * this.slotsPerLine;
            return new c(i9, c(RangesKt.coerceAtLeast(RangesKt.coerceAtMost(this.slotsPerLine, h() - i9), 0)));
        }
        int iMin = Math.min(lineIndex / b(), this.buckets.size() - 1);
        int iB = b() * iMin;
        int firstItemIndex = this.buckets.get(iMin).getFirstItemIndex();
        int firstItemKnownSpan = this.buckets.get(iMin).getFirstItemKnownSpan();
        int i10 = this.lastLineIndex;
        if (iB <= i10 && i10 <= lineIndex) {
            firstItemIndex = this.lastLineStartItemIndex;
            firstItemKnownSpan = this.lastLineStartKnownSpan;
            iB = i10;
        } else if (iMin == this.cachedBucketIndex && (i6 = lineIndex - iB) < this.cachedBucket.size()) {
            firstItemIndex = this.cachedBucket.get(i6).intValue();
            iB = lineIndex;
            firstItemKnownSpan = 0;
        }
        if (iB % b() == 0) {
            int iB2 = b();
            int i11 = lineIndex - iB;
            if (2 > i11 || i11 >= iB2) {
                z5 = false;
            } else {
                z5 = true;
            }
        } else {
            z5 = false;
        }
        if (z5) {
            this.cachedBucketIndex = iMin;
            this.cachedBucket.clear();
        }
        if (!(iB <= lineIndex)) {
            g0.e.c("currentLine (" + iB + ") > lineIndex (" + lineIndex + ')');
        }
        while (iB < lineIndex && firstItemIndex < h()) {
            if (z5) {
                this.cachedBucket.add(Integer.valueOf(firstItemIndex));
            }
            int i12 = 0;
            while (i12 < this.slotsPerLine && firstItemIndex < h()) {
                if (firstItemKnownSpan == 0) {
                    i8 = firstItemKnownSpan;
                    firstItemKnownSpan = k(firstItemIndex, this.slotsPerLine - i12);
                } else {
                    i8 = 0;
                }
                i12 += firstItemKnownSpan;
                if (i12 > this.slotsPerLine) {
                    break;
                }
                firstItemIndex++;
                firstItemKnownSpan = i8;
            }
            iB++;
            if (iB % b() == 0 && firstItemIndex < h()) {
                if (!(this.buckets.size() == iB / b())) {
                    g0.e.c("invalid starting point");
                }
                this.buckets.add(new a(firstItemIndex, firstItemKnownSpan));
            }
        }
        this.lastLineIndex = lineIndex;
        this.lastLineStartItemIndex = firstItemIndex;
        this.lastLineStartKnownSpan = firstItemKnownSpan;
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        int i14 = firstItemIndex;
        while (i13 < this.slotsPerLine && i14 < h()) {
            if (firstItemKnownSpan == 0) {
                int i15 = firstItemKnownSpan;
                firstItemKnownSpan = k(i14, this.slotsPerLine - i13);
                i7 = i15;
            } else {
                i7 = 0;
            }
            i13 += firstItemKnownSpan;
            if (i13 > this.slotsPerLine) {
                break;
            }
            i14++;
            arrayList.add(j0.c.a(g1.a(firstItemKnownSpan)));
            firstItemKnownSpan = i7;
        }
        return new c(firstItemIndex, arrayList);
    }

    public final int e(final int itemIndex) {
        int i6 = 0;
        if (h() <= 0) {
            return 0;
        }
        if (!(itemIndex < h())) {
            g0.e.a("ItemIndex > total count");
        }
        if (!this.gridContent.getHasCustomSpans()) {
            return itemIndex / this.slotsPerLine;
        }
        int iBinarySearch$default = CollectionsKt.binarySearch$default(this.buckets, 0, 0, new Function1() { // from class: j0.h1
            public final Object invoke(Object obj) {
                return Integer.valueOf(i1.f(itemIndex, (i1.a) obj));
            }
        }, 3, (Object) null);
        int i7 = 2;
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = (-iBinarySearch$default) - 2;
        }
        int iB = b() * iBinarySearch$default;
        int firstItemIndex = this.buckets.get(iBinarySearch$default).getFirstItemIndex();
        if (!(firstItemIndex <= itemIndex)) {
            g0.e.a("currentItemIndex > itemIndex");
        }
        int i8 = 0;
        while (firstItemIndex < itemIndex) {
            int i9 = firstItemIndex + 1;
            int iK = k(firstItemIndex, this.slotsPerLine - i8);
            i8 += iK;
            int i10 = this.slotsPerLine;
            if (i8 >= i10) {
                if (i8 == i10) {
                    iB++;
                    i8 = 0;
                } else {
                    iB++;
                    i8 = iK;
                }
            }
            if (iB % b() == 0 && iB / b() >= this.buckets.size()) {
                this.buckets.add(new a(i9 - (i8 > 0 ? 1 : 0), i6, i7, null));
            }
            firstItemIndex = i9;
        }
        return i8 + k(itemIndex, this.slotsPerLine - i8) > this.slotsPerLine ? iB + 1 : iB;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSlotsPerLine() {
        return this.slotsPerLine;
    }

    public final int h() {
        return this.gridContent.c().getSize();
    }

    public final void j(int i6) {
        if (i6 != this.slotsPerLine) {
            this.slotsPerLine = i6;
            i();
        }
    }

    public final int k(int itemIndex, int maxSpan) {
        b bVar = b.f16285a;
        bVar.b(maxSpan);
        bVar.c(this.slotsPerLine);
        k0.g.a<o> aVar = this.gridContent.c().get(itemIndex);
        return j0.c.d(((j0.c) aVar.c().b().invoke(bVar, Integer.valueOf(itemIndex - aVar.getStartIndex()))).getPackedValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lj0/i1$a;", "", "", "firstItemIndex", "firstItemKnownSpan", "<init>", "(II)V", "a", "I", "()I", "b", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int firstItemIndex;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int firstItemKnownSpan;

        public a(int i6, int i7) {
            this.firstItemIndex = i6;
            this.firstItemKnownSpan = i7;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getFirstItemIndex() {
            return this.firstItemIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFirstItemKnownSpan() {
            return this.firstItemKnownSpan;
        }

        public /* synthetic */ a(int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(i6, (i8 & 2) != 0 ? 0 : i7);
        }
    }
}
