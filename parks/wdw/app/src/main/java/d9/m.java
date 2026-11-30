package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, d2 = {"Ld9/m;", ResidentOffersDataFactory.EMPTY_STRING, "T", "<init>", "()V", "Ld9/a0$a;", "event", ResidentOffersDataFactory.EMPTY_STRING, "e", "(Ld9/a0$a;)V", "Ld9/a0$b;", "c", "(Ld9/a0$b;)V", "Ld9/a0$c;", "d", "(Ld9/a0$c;)V", "Ld9/a0$d;", "f", "(Ld9/a0$d;)V", "Ld9/a0;", "a", "(Ld9/a0;)V", ResidentOffersDataFactory.EMPTY_STRING, "b", "()Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "I", "placeholdersBefore", "placeholdersAfter", "Lkotlin/collections/ArrayDeque;", "Ld9/e1;", "Lkotlin/collections/ArrayDeque;", "pages", "Ld9/z;", "Ld9/z;", "sourceStates", "Ld9/v;", "Ld9/v;", "mediatorStates", ResidentOffersDataFactory.EMPTY_STRING, "Z", "receivedFirstEvent", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageEventStorage\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1#2:282\n1855#3,2:283\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/FlattenedPageEventStorage\n*L\n222#1:283,2\n*E\n"})
public final class m<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int placeholdersBefore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int placeholdersAfter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final ArrayDeque<TransformablePage<T>> pages = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final z sourceStates = new z();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private LoadStates mediatorStates;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean receivedFirstEvent;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[w.values().length];
            try {
                iArr[w.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[w.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final void c(a0.b<T> event) {
        this.sourceStates.b(event.getSourceLoadStates());
        this.mediatorStates = event.getMediatorLoadStates();
        int i = a.a[event.getLoadType().ordinal()];
        if (i == 1) {
            this.placeholdersBefore = event.getPlaceholdersBefore();
            IntIterator it = RangesKt.downTo(event.h().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.pages.addFirst(event.h().get(it.nextInt()));
            }
            return;
        }
        if (i == 2) {
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.pages.addAll(event.h());
        } else {
            if (i != 3) {
                return;
            }
            this.pages.clear();
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.placeholdersBefore = event.getPlaceholdersBefore();
            this.pages.addAll(event.h());
        }
    }

    private final void d(a0.c<T> event) {
        this.sourceStates.b(event.getSource());
        this.mediatorStates = event.getMediator();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void e(a0.a<T> event) throws NoWhenBranchMatchedException {
        this.sourceStates.c(event.getLoadType(), u.NotLoading.INSTANCE.b());
        int i = a.a[event.getLoadType().ordinal()];
        int i2 = 0;
        if (i == 1) {
            this.placeholdersBefore = event.getPlaceholdersRemaining();
            int iF = event.f();
            while (i2 < iF) {
                this.pages.removeFirst();
                i2++;
            }
            return;
        }
        if (i != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.placeholdersAfter = event.getPlaceholdersRemaining();
        int iF2 = event.f();
        while (i2 < iF2) {
            this.pages.removeLast();
            i2++;
        }
    }

    private final void f(a0.d<T> event) {
        if (event.getSourceLoadStates() != null) {
            this.sourceStates.b(event.getSourceLoadStates());
        }
        if (event.getMediatorLoadStates() != null) {
            this.mediatorStates = event.getMediatorLoadStates();
        }
        this.pages.clear();
        this.placeholdersAfter = 0;
        this.placeholdersBefore = 0;
        this.pages.add(new TransformablePage(0, event.c()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(@NotNull a0<T> event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        this.receivedFirstEvent = true;
        if (event instanceof a0.b) {
            c((a0.b) event);
            return;
        }
        if (event instanceof a0.a) {
            e((a0.a) event);
        } else if (event instanceof a0.c) {
            d((a0.c) event);
        } else if (event instanceof a0.d) {
            f((a0.d) event);
        }
    }

    @NotNull
    public final List<a0<T>> b() {
        if (!this.receivedFirstEvent) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        LoadStates loadStatesD = this.sourceStates.d();
        if (this.pages.isEmpty()) {
            arrayList.add(new a0.c(loadStatesD, this.mediatorStates));
            return arrayList;
        }
        arrayList.add(a0.b.INSTANCE.c(CollectionsKt.toList(this.pages), this.placeholdersBefore, this.placeholdersAfter, loadStatesD, this.mediatorStates));
        return arrayList;
    }
}
