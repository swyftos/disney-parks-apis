package p008k1;

import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.t;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u0001J\u000f\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u001d\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010'\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b%\u0010\u001a\u001a\u0004\b&\u0010\u001cR6\u00100\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010(j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00105\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00101\u001a\u0004\b%\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001a\u001a\u0004\b*\u0010\u001c\"\u0004\b6\u00107¨\u00069"}, d2 = {"Lk1/t0;", "", "j", "()Lk1/t0;", "group", "", "a", "(Ljava/lang/Object;)V", "Lk1/b;", "anchor", "", "i", "(Lk1/b;)Z", "Landroidx/compose/runtime/v;", "writer", "", "m", "(Landroidx/compose/runtime/v;I)V", "Landroidx/compose/runtime/t;", "table", "l", "(Landroidx/compose/runtime/t;I)V", "predecessor", "b", "(Landroidx/compose/runtime/v;II)V", "k", "I", "g", "()I", "key", "", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "setSourceInformation", "(Ljava/lang/String;)V", "sourceInformation", "c", "e", "dataStartOffset", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "f", "()Ljava/util/ArrayList;", "setGroups", "(Ljava/util/ArrayList;)V", "groups", "Z", "()Z", "setClosed", "(Z)V", "closed", "setDataEndOffset", "(I)V", "dataEndOffset", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/GroupSourceInformation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4061:1\n1#2:4062\n806#3,8:4063\n796#3,7:4071\n91#4:4078\n34#4,5:4079\n92#4:4084\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/GroupSourceInformation\n*L\n740#1:4063,8\n756#1:4071,7\n767#1:4078\n767#1:4079,5\n767#1:4084\n*E\n"})
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String sourceInformation;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int dataStartOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ArrayList<Object> groups;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int dataEndOffset;

    private final void a(Object group) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.groups = arrayList;
        arrayList.add(group);
    }

    private final boolean i(b anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = arrayList.get(i6);
                if (Intrinsics.areEqual(obj, anchor)) {
                    return true;
                }
                if ((obj instanceof t0) && ((t0) obj).i(anchor)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final t0 j() {
        Object obj;
        t0 t0VarJ;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            obj = null;
            break;
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                obj = null;
                break;
            }
            obj = arrayList.get(size);
            if ((obj instanceof t0) && !((t0) obj).closed) {
                break;
            }
            size--;
        }
        t0 t0Var = obj instanceof t0 ? (t0) obj : null;
        return (t0Var == null || (t0VarJ = t0Var.j()) == null) ? this : t0VarJ;
    }

    public final void b(SlotWriter writer, int predecessor, int group) {
        b bVarN1;
        ArrayList<Object> arrayList = this.groups;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.groups = arrayList;
        }
        int i6 = 0;
        if (predecessor >= 0 && (bVarN1 = writer.n1(predecessor)) != null) {
            int size = arrayList.size();
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                if (!Intrinsics.areEqual(obj, bVarN1) && (!(obj instanceof t0) || !((t0) obj).i(bVarN1))) {
                    i6++;
                }
            }
            i6 = -1;
        }
        arrayList.add(i6, writer.B(group));
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getDataEndOffset() {
        return this.dataEndOffset;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getDataStartOffset() {
        return this.dataStartOffset;
    }

    public final ArrayList<Object> f() {
        return this.groups;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSourceInformation() {
        return this.sourceInformation;
    }

    public final boolean k(b anchor) {
        ArrayList<Object> arrayList = this.groups;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof b) {
                    if (Intrinsics.areEqual(obj, anchor)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof t0) && !((t0) obj).k(anchor)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.groups = null;
                return false;
            }
        }
        return true;
    }

    public final void l(t table, int group) {
        j().a(table.c(group));
    }

    public final void m(SlotWriter writer, int group) {
        j().a(writer.B(group));
    }
}
