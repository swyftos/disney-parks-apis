package q30;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u001a\u0017\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "Lq30/c;", "", "a", "(Ljava/util/List;)I", "Lkotlin/Function1;", "Lq30/d;", "", "predicate", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)I", "", "id", "d", "(Ljava/util/List;Ljava/lang/String;)Lq30/d;", "c", "(Ljava/util/List;Ljava/lang/String;)Lq30/c;", "e", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/Integer;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistModel.kt\ncom/disney/wdpro/park/checklist/model/ChecklistModelKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1#2:84\n1869#3,2:85\n1869#3:87\n1869#3,2:88\n1870#3:90\n*S KotlinDebug\n*F\n+ 1 ChecklistModel.kt\ncom/disney/wdpro/park/checklist/model/ChecklistModelKt\n*L\n47#1:85,2\n73#1:87\n74#1:88,2\n73#1:90\n*E\n"})
public final class b {
    public static final int a(@NotNull List<Group> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((Group) it.next()).c().size();
        }
        return size;
    }

    public static final int b(@NotNull List<Group> list, @NotNull Function1<? super Item, Boolean> function1) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "predicate");
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator<T> it2 = ((Group) it.next()).c().iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                i2 += ((Boolean) function1.invoke((Item) it2.next())).booleanValue() ? 1 : 0;
            }
            i += i2;
        }
        return i;
    }

    @Nullable
    public static final Group c(@NotNull List<Group> list, @NotNull String str) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                for (Object obj2 : ((Group) next).c()) {
                    if (Intrinsics.areEqual(((Item) obj2).getId(), str)) {
                        obj = obj2;
                        break;
                    }
                }
            }
            return (Group) obj;
        } while (obj == null);
        obj = next;
        return (Group) obj;
    }

    @Nullable
    public static final Item d(@NotNull List<Group> list, @NotNull String str) {
        Item item;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Iterator<T> it = list.iterator();
        do {
            item = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            for (Object obj2 : ((Group) it.next()).c()) {
                if (Intrinsics.areEqual(((Item) obj2).getId(), str)) {
                    obj = obj2;
                    break;
                }
            }
            item = (Item) obj;
        } while (item == null);
        return item;
    }

    @Nullable
    public static final Integer e(@NotNull List<Group> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator<T> it2 = ((Group) it.next()).c().iterator();
            while (it2.hasNext()) {
                i++;
                if (Intrinsics.areEqual(((Item) it2.next()).getId(), str)) {
                    return Integer.valueOf(i);
                }
            }
        }
        return 0;
    }
}
