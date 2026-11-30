package p001xi0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0001¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\u0011\u0010\rJ\u001b\u0010\u0013\u001a\u00020\u0012*\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00070\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016¨\u0006\u0018"}, d2 = {"Lxi0/a;", "I", "T", "", "<init>", "()V", "id", "", "a", "(Ljava/lang/Object;)Ljava/util/List;", "valueList", "", "e", "(Ljava/lang/Object;Ljava/util/List;)V", "value", "c", "(Ljava/lang/Object;Ljava/lang/Object;)V", "d", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "", "Ljava/util/Map;", "inMemoryStore", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractInMemoryRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractInMemoryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/AbstractInMemoryRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1#2:43\n827#3:44\n855#3:45\n295#3,2:46\n856#3:48\n*S KotlinDebug\n*F\n+ 1 AbstractInMemoryRepository.kt\ncom/salesforce/android/smi/core/internal/data/repository/AbstractInMemoryRepository\n*L\n31#1:44\n31#1:45\n32#1:46,2\n31#1:48\n*E\n"})
public abstract class a<I, T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Map<I, List<T>> inMemoryStore = new LinkedHashMap();

    @Nullable
    public final List<T> a(I id) {
        List<T> list = this.inMemoryStore.get(id);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list;
    }

    public abstract boolean b(T t, T t2);

    public final void c(I id, T value) {
        d(id, CollectionsKt.listOf(value));
    }

    public final void d(I id, @NotNull List<? extends T> valueList) {
        List<? extends T> listEmptyList;
        T next;
        Intrinsics.checkNotNullParameter(valueList, "valueList");
        List<T> listA = a(id);
        if (listA != null) {
            listEmptyList = new ArrayList<>();
            for (T t : listA) {
                Iterator<T> it = valueList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!b(next, t));
                if (next == null) {
                    listEmptyList.add(t);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        e(id, listEmptyList);
    }

    public final void e(I id, @NotNull List<? extends T> valueList) {
        Intrinsics.checkNotNullParameter(valueList, "valueList");
        this.inMemoryStore.put(id, valueList);
    }
}
