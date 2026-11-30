package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0010\b\u0000\u0018\u0000 2*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00015B+\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB\u0017\b\u0016\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u0007*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010%J!\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*¢\u0006\u0004\b,\u0010-J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b2\u00103R \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R$\u0010;\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b5\u0010:R$\u0010\b\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b8\u0010:R$\u0010\t\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00078\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b<\u0010:R\u0014\u0010?\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010:R\u0014\u0010A\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010:R\u0014\u0010C\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010:¨\u0006D"}, d2 = {"Ld9/f0;", ResidentOffersDataFactory.EMPTY_STRING, "T", "Ld9/q0;", ResidentOffersDataFactory.EMPTY_STRING, "Ld9/e1;", "pages", ResidentOffersDataFactory.EMPTY_STRING, "placeholdersBefore", "placeholdersAfter", "<init>", "(Ljava/util/List;II)V", "Ld9/a0$b;", "insertEvent", "(Ld9/a0$b;)V", "index", ResidentOffersDataFactory.EMPTY_STRING, "f", "(I)V", "i", "(Ljava/util/List;)I", "insert", "Ld9/j0;", "o", "(Ld9/a0$b;)Ld9/j0;", "Lkotlin/ranges/IntRange;", "pageOffsetsToDrop", "h", "(Lkotlin/ranges/IntRange;)I", "Ld9/a0$a;", "drop", "g", "(Ld9/a0$a;)Ld9/j0;", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "j", "(I)Ljava/lang/Object;", "Ld9/t;", "q", "()Ld9/t;", "k", "Ld9/a0;", "pageEvent", "p", "(Ld9/a0;)Ld9/j0;", "Ld9/h1$b;", "n", "()Ld9/h1$b;", "Ld9/h1$a;", "e", "(I)Ld9/h1$a;", ResidentOffersDataFactory.EMPTY_STRING, "a", "Ljava/util/List;", "<set-?>", "b", "I", "()I", "dataCount", "c", "d", "l", "originalPageOffsetFirst", "m", "originalPageOffsetLast", "getSize", "size", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,255:1\n1#2:256\n1360#3:257\n1446#3,5:258\n1360#3:263\n1446#3,5:264\n1360#3:269\n1446#3,5:270\n12774#4,2:275\n*S KotlinDebug\n*F\n+ 1 PageStore.kt\nandroidx/paging/PageStore\n*L\n79#1:257\n79#1:258,5\n168#1:263\n168#1:264,5\n183#1:269\n183#1:270,5\n200#1:275,2\n*E\n"})
public final class f0<T> implements q0<T> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final f0<Object> f = new f0<>(a0.b.INSTANCE.e());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<TransformablePage<T>> pages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int dataCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int placeholdersBefore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int placeholdersAfter;

    /* JADX INFO: renamed from: d9.f0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0004*\u00020\u00012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Ld9/f0$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "T", "Ld9/a0$b;", "event", "Ld9/f0;", "a", "(Ld9/a0$b;)Ld9/f0;", "INITIAL", "Ld9/f0;", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T> f0<T> a(@Nullable a0.b<T> event) {
            if (event != null) {
                return new f0<>(event);
            }
            f0<T> f0Var = f0.f;
            Intrinsics.checkNotNull(f0Var, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>");
            return f0Var;
        }

        private Companion() {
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

    public f0(@NotNull List<TransformablePage<T>> list, int i, int i2) {
        Intrinsics.checkNotNullParameter(list, "pages");
        this.pages = CollectionsKt.toMutableList(list);
        this.dataCount = i(list);
        this.placeholdersBefore = i;
        this.placeholdersAfter = i2;
    }

    private final void f(int index) {
        if (index < 0 || index >= getSize()) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + getSize());
        }
    }

    private final j0<T> g(a0.a<T> drop) {
        int iH = h(new IntRange(drop.getMinPageOffset(), drop.getMaxPageOffset()));
        this.dataCount = getDataCount() - iH;
        if (drop.getLoadType() == w.PREPEND) {
            int placeholdersBefore = getPlaceholdersBefore();
            this.placeholdersBefore = drop.getPlaceholdersRemaining();
            return new j0.c(iH, getPlaceholdersBefore(), placeholdersBefore);
        }
        int placeholdersAfter = getPlaceholdersAfter();
        this.placeholdersAfter = drop.getPlaceholdersRemaining();
        return new j0.b(getPlaceholdersBefore() + getDataCount(), iH, drop.getPlaceholdersRemaining(), placeholdersAfter);
    }

    private final int h(IntRange pageOffsetsToDrop) {
        Iterator<TransformablePage<T>> it = this.pages.iterator();
        int size = 0;
        while (it.hasNext()) {
            TransformablePage<T> next = it.next();
            for (int i : next.getOriginalPageOffsets()) {
                if (pageOffsetsToDrop.contains(i)) {
                    size += next.b().size();
                    it.remove();
                    break;
                }
            }
        }
        return size;
    }

    private final int i(List<TransformablePage<T>> list) {
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((TransformablePage) it.next()).b().size();
        }
        return size;
    }

    private final int l() {
        Integer numMinOrNull = ArraysKt.minOrNull(((TransformablePage) CollectionsKt.first(this.pages)).getOriginalPageOffsets());
        Intrinsics.checkNotNull(numMinOrNull);
        return numMinOrNull.intValue();
    }

    private final int m() {
        Integer numMaxOrNull = ArraysKt.maxOrNull(((TransformablePage) CollectionsKt.last(this.pages)).getOriginalPageOffsets());
        Intrinsics.checkNotNull(numMaxOrNull);
        return numMaxOrNull.intValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final j0<T> o(a0.b<T> insert) throws NoWhenBranchMatchedException {
        int i = i(insert.h());
        int i2 = b.a[insert.getLoadType().ordinal()];
        if (i2 == 1) {
            throw new IllegalStateException("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
        }
        if (i2 == 2) {
            int placeholdersBefore = getPlaceholdersBefore();
            this.pages.addAll(0, insert.h());
            this.dataCount = getDataCount() + i;
            this.placeholdersBefore = insert.getPlaceholdersBefore();
            List<TransformablePage<T>> listH = insert.h();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listH.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((TransformablePage) it.next()).b());
            }
            return new j0.d(arrayList, getPlaceholdersBefore(), placeholdersBefore);
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int placeholdersAfter = getPlaceholdersAfter();
        int dataCount = getDataCount();
        List<TransformablePage<T>> list = this.pages;
        list.addAll(list.size(), insert.h());
        this.dataCount = getDataCount() + i;
        this.placeholdersAfter = insert.getPlaceholdersAfter();
        int placeholdersBefore2 = getPlaceholdersBefore() + dataCount;
        List<TransformablePage<T>> listH2 = insert.h();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = listH2.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((TransformablePage) it2.next()).b());
        }
        return new j0.a(placeholdersBefore2, arrayList2, getPlaceholdersAfter(), placeholdersAfter);
    }

    @Override // d9.q0
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getDataCount() {
        return this.dataCount;
    }

    @Override // d9.q0
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getPlaceholdersBefore() {
        return this.placeholdersBefore;
    }

    @Override // d9.q0
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getPlaceholdersAfter() {
        return this.placeholdersAfter;
    }

    @NotNull
    public final h1.a e(int index) {
        int i = 0;
        int placeholdersBefore = index - getPlaceholdersBefore();
        while (placeholdersBefore >= this.pages.get(i).b().size() && i < CollectionsKt.getLastIndex(this.pages)) {
            placeholdersBefore -= this.pages.get(i).b().size();
            i++;
        }
        return this.pages.get(i).f(placeholdersBefore, index - getPlaceholdersBefore(), ((getSize() - index) - getPlaceholdersAfter()) - 1, l(), m());
    }

    @Override // d9.q0
    public int getSize() {
        return getPlaceholdersBefore() + getDataCount() + getPlaceholdersAfter();
    }

    @Nullable
    public final T j(int index) {
        f(index);
        int placeholdersBefore = index - getPlaceholdersBefore();
        if (placeholdersBefore < 0 || placeholdersBefore >= getDataCount()) {
            return null;
        }
        return k(placeholdersBefore);
    }

    @NotNull
    public T k(int index) {
        int size = this.pages.size();
        int i = 0;
        while (i < size) {
            int size2 = this.pages.get(i).b().size();
            if (size2 > index) {
                break;
            }
            index -= size2;
            i++;
        }
        return this.pages.get(i).b().get(index);
    }

    @NotNull
    public final h1.b n() {
        int dataCount = getDataCount() / 2;
        return new h1.b(dataCount, dataCount, l(), m());
    }

    @NotNull
    public final j0<T> p(@NotNull a0<T> pageEvent) {
        Intrinsics.checkNotNullParameter(pageEvent, "pageEvent");
        if (pageEvent instanceof a0.b) {
            return o((a0.b) pageEvent);
        }
        if (pageEvent instanceof a0.a) {
            return g((a0.a) pageEvent);
        }
        throw new IllegalStateException("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
    }

    @NotNull
    public final t<T> q() {
        int placeholdersBefore = getPlaceholdersBefore();
        int placeholdersAfter = getPlaceholdersAfter();
        List<TransformablePage<T>> list = this.pages;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((TransformablePage) it.next()).b());
        }
        return new t<>(placeholdersBefore, placeholdersAfter, arrayList);
    }

    @NotNull
    public String toString() {
        int dataCount = getDataCount();
        ArrayList arrayList = new ArrayList(dataCount);
        for (int i = 0; i < dataCount; i++) {
            arrayList.add(k(i));
        }
        return "[(" + getPlaceholdersBefore() + " placeholders), " + CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + ", (" + getPlaceholdersAfter() + " placeholders)]";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull a0.b<T> bVar) {
        this(bVar.h(), bVar.getPlaceholdersBefore(), bVar.getPlaceholdersAfter());
        Intrinsics.checkNotNullParameter(bVar, "insertEvent");
    }
}
