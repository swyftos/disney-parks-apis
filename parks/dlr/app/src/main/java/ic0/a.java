package ic0;

import gc0.Point;
import ic0.a.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 \"*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002$ B\u001b\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB)\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0017J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010+R$\u0010/\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010.¨\u00060"}, d2 = {"Lic0/a;", "Lic0/a$b;", "T", "", "Lgc0/a;", "mBounds", "", "mDepth", "<init>", "(Lgc0/a;I)V", "", "minX", "maxX", "minY", "maxY", "(DDDD)V", "x", "y", "item", "", "c", "(DDLic0/a$b;)V", "h", "()V", "", "d", "(DDLic0/a$b;)Z", "searchBounds", "", "results", "g", "(Lgc0/a;Ljava/util/Collection;)V", "a", "(Lic0/a$b;)V", "e", "(Lic0/a$b;)Z", "b", "", "f", "(Lgc0/a;)Ljava/util/Collection;", "Lgc0/a;", "I", "", "Ljava/util/Set;", "mItems", "", "Ljava/util/List;", "mChildren", "library_release"}, k = 1, mv = {2, 3, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class a<T extends b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final gc0.a mBounds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int mDepth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Set<T> mItems;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private List<a<T>> mChildren;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lic0/a$b;", "", "Lgc0/b;", "a", "()Lgc0/b;", "point", "library_release"}, k = 1, mv = {2, 3, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public interface b {
        @NotNull
        Point a();
    }

    @JvmOverloads
    public a(@NotNull gc0.a aVar, int i) {
        Intrinsics.checkNotNullParameter(aVar, "mBounds");
        this.mBounds = aVar;
        this.mDepth = i;
    }

    private final void c(double x, double y, T item) {
        List<a<T>> list = this.mChildren;
        if (list == null) {
            if (this.mItems == null) {
                this.mItems = new LinkedHashSet();
            }
            Set<T> set = this.mItems;
            Intrinsics.checkNotNull(set);
            set.add(item);
            Set<T> set2 = this.mItems;
            Intrinsics.checkNotNull(set2);
            if (set2.size() <= 50 || this.mDepth >= 40) {
                return;
            }
            h();
            return;
        }
        gc0.a aVar = this.mBounds;
        if (y < aVar.midY) {
            if (x < aVar.midX) {
                Intrinsics.checkNotNull(list);
                list.get(0).c(x, y, item);
                return;
            } else {
                Intrinsics.checkNotNull(list);
                list.get(1).c(x, y, item);
                return;
            }
        }
        if (x < aVar.midX) {
            Intrinsics.checkNotNull(list);
            list.get(2).c(x, y, item);
        } else {
            Intrinsics.checkNotNull(list);
            list.get(3).c(x, y, item);
        }
    }

    private final boolean d(double x, double y, T item) {
        List<a<T>> list = this.mChildren;
        if (list == null) {
            Set<T> set = this.mItems;
            if (set == null) {
                return false;
            }
            Intrinsics.checkNotNull(set);
            return set.remove(item);
        }
        gc0.a aVar = this.mBounds;
        if (y < aVar.midY) {
            if (x < aVar.midX) {
                Intrinsics.checkNotNull(list);
                return list.get(0).d(x, y, item);
            }
            Intrinsics.checkNotNull(list);
            return list.get(1).d(x, y, item);
        }
        if (x < aVar.midX) {
            Intrinsics.checkNotNull(list);
            return list.get(2).d(x, y, item);
        }
        Intrinsics.checkNotNull(list);
        return list.get(3).d(x, y, item);
    }

    private final void g(gc0.a searchBounds, Collection<T> results) {
        if (this.mBounds.e(searchBounds)) {
            List<a<T>> list = this.mChildren;
            if (list != null) {
                Intrinsics.checkNotNull(list);
                Iterator<a<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().g(searchBounds, results);
                }
                return;
            }
            if (this.mItems != null) {
                if (searchBounds.b(this.mBounds)) {
                    Collection<? extends T> collection = this.mItems;
                    Intrinsics.checkNotNull(collection);
                    results.addAll(collection);
                    return;
                }
                Set<T> set = this.mItems;
                Intrinsics.checkNotNull(set);
                for (T t : set) {
                    if (searchBounds.c(t.a())) {
                        results.add(t);
                    }
                }
            }
        }
    }

    private final void h() {
        ArrayList arrayList = new ArrayList(4);
        this.mChildren = arrayList;
        Intrinsics.checkNotNull(arrayList);
        gc0.a aVar = this.mBounds;
        arrayList.add(new a(new gc0.a(aVar.minX, aVar.midX, aVar.minY, aVar.midY), this.mDepth + 1));
        List<a<T>> list = this.mChildren;
        Intrinsics.checkNotNull(list);
        gc0.a aVar2 = this.mBounds;
        list.add(new a<>(new gc0.a(aVar2.midX, aVar2.maxX, aVar2.minY, aVar2.midY), this.mDepth + 1));
        List<a<T>> list2 = this.mChildren;
        Intrinsics.checkNotNull(list2);
        gc0.a aVar3 = this.mBounds;
        list2.add(new a<>(new gc0.a(aVar3.minX, aVar3.midX, aVar3.midY, aVar3.maxY), this.mDepth + 1));
        List<a<T>> list3 = this.mChildren;
        Intrinsics.checkNotNull(list3);
        gc0.a aVar4 = this.mBounds;
        list3.add(new a<>(new gc0.a(aVar4.midX, aVar4.maxX, aVar4.midY, aVar4.maxY), this.mDepth + 1));
        Set<T> set = this.mItems;
        this.mItems = null;
        if (set != null) {
            for (T t : set) {
                c(t.a().x, t.a().y, t);
            }
        }
    }

    public final void a(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Point pointA = item.a();
        if (this.mBounds.a(pointA.x, pointA.y)) {
            c(pointA.x, pointA.y, item);
        }
    }

    public final void b() {
        this.mChildren = null;
        Set<T> set = this.mItems;
        if (set != null) {
            Intrinsics.checkNotNull(set);
            set.clear();
        }
    }

    public final boolean e(@NotNull T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Point pointA = item.a();
        if (this.mBounds.a(pointA.x, pointA.y)) {
            return d(pointA.x, pointA.y, item);
        }
        return false;
    }

    @NotNull
    public final Collection<T> f(@NotNull gc0.a searchBounds) {
        Intrinsics.checkNotNullParameter(searchBounds, "searchBounds");
        ArrayList arrayList = new ArrayList();
        g(searchBounds, arrayList);
        return arrayList;
    }

    public /* synthetic */ a(gc0.a aVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, (i2 & 2) != 0 ? 0 : i);
    }

    public a(double d, double d2, double d3, double d4) {
        this(new gc0.a(d, d2, d3, d4), 0, 2, (DefaultConstructorMarker) null);
    }
}
