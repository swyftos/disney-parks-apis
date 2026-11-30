package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import p008k1.b2;
import p008k1.g3;
import p008k1.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\nJ\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u000b2&\u0010\"\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u0001`!H\u0000¢\u0006\u0004\b$\u0010%J\u008f\u0001\u00104\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00062\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u0006\u0010-\u001a\u00020\u00062\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\b0.j\b\u0012\u0004\u0012\u00020\b`/2&\u0010\"\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u0001`!2\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0000¢\u0006\u0004\b4\u00105J\u0087\u0001\u00106\u001a\u00020#2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00062\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u0006\u0010-\u001a\u00020\u00062\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\b0.j\b\u0012\u0004\u0012\u00020\b`/2&\u0010\"\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u0001`!2\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0000¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0015¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u0004\u0018\u00010 2\u0006\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020#¢\u0006\u0004\b=\u0010\u0005J\r\u0010>\u001a\u00020#¢\u0006\u0004\b>\u0010\u0005J!\u0010@\u001a\u0004\u0018\u00010+2\u0006\u0010:\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0000¢\u0006\u0004\b@\u0010AJ\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030BH\u0096\u0002¢\u0006\u0004\bC\u0010DR$\u0010(\u001a\u00020'2\u0006\u0010E\u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010)\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR4\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*2\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010N\u001a\u0004\bO\u0010PR$\u0010-\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010K\u001a\u0004\bQ\u0010MR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010KR\u0018\u0010V\u001a\u00060+j\u0002`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010UR$\u0010&\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b4\u0010W\u001a\u0004\bX\u00109R\"\u0010\\\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010K\u001a\u0004\bY\u0010M\"\u0004\bZ\u0010[R2\u00100\u001a\u0012\u0012\u0004\u0012\u00020\b0.j\b\u0012\u0004\u0012\u00020\b`/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aRB\u0010\"\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u00010\u001fj\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020 \u0018\u0001`!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b8\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR*\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u00109¨\u0006n"}, d2 = {"Landroidx/compose/runtime/t;", "Lx1/e;", "", "Lx1/k;", "<init>", "()V", "", "index", "Lk1/b;", "F", "(I)Lk1/b;", "Landroidx/compose/runtime/s;", "z", "()Landroidx/compose/runtime/s;", "Landroidx/compose/runtime/v;", "A", "()Landroidx/compose/runtime/v;", "c", "anchor", "d", "(Lk1/b;)I", "", "B", "(Lk1/b;)Z", "groupAnchor", "x", "(Lk1/b;Lk1/b;)Z", "groupIndex", "w", "(ILk1/b;)Z", "reader", "Ljava/util/HashMap;", "Lk1/t0;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "", "f", "(Landroidx/compose/runtime/s;Ljava/util/HashMap;)V", "writer", "", "groups", "groupsSize", "", "", "slots", "slotsSize", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "anchors", "Landroidx/collection/j0;", "Landroidx/collection/k0;", "calledByMap", "g", "(Landroidx/compose/runtime/v;[II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/j0;)V", "C", "([II[Ljava/lang/Object;ILjava/util/ArrayList;Ljava/util/HashMap;Landroidx/collection/j0;)V", "j", "()Z", "group", "E", "(I)Lk1/t0;", "h", "i", "slotIndex", "D", "(II)Ljava/lang/Object;", "", "iterator", "()Ljava/util/Iterator;", "value", "a", "[I", "o", "()[I", "b", "I", "p", "()I", "[Ljava/lang/Object;", "q", "()[Ljava/lang/Object;", "r", "e", "readers", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "Z", "v", "u", "setVersion$runtime", "(I)V", "version", "Ljava/util/ArrayList;", "m", "()Ljava/util/ArrayList;", "setAnchors$runtime", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "t", "()Ljava/util/HashMap;", "setSourceInformationMap$runtime", "(Ljava/util/HashMap;)V", "k", "Landroidx/collection/j0;", "n", "()Landroidx/collection/j0;", "setCalledByMap$runtime", "(Landroidx/collection/j0;)V", "isEmpty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 6 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 7 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4061:1\n159#1,7:4119\n175#1,4:4126\n180#1,3:4136\n25#2,5:4062\n33#2:4114\n1#3:4067\n1#3:4135\n4788#4,4:4068\n4788#4,4:4072\n4788#4,4:4076\n4788#4,4:4090\n4788#4,4:4094\n4788#4,4:4102\n4788#4,4:4106\n4788#4,4:4110\n34#5,4:4080\n34#5,4:4098\n34#5,4:4115\n49#5,4:4141\n49#5,4:4145\n34#5,4:4152\n34#5,4:4156\n34#5,4:4161\n34#5,4:4165\n49#5,4:4181\n49#5,4:4185\n49#5,4:4189\n49#5,4:4195\n49#5,4:4199\n49#5,4:4203\n49#5,4:4210\n49#5,4:4216\n49#5,4:4221\n49#5,4:4225\n49#5,4:4231\n34#5,4:4238\n34#5,4:4242\n3923#6,6:4084\n3799#6:4139\n3847#6:4140\n3827#6:4169\n3833#6:4170\n3790#6:4171\n3799#6:4172\n3773#6:4173\n3767#6:4174\n3770#6:4175\n3782#6:4176\n3878#6:4177\n3878#6:4178\n3878#6:4179\n3847#6:4180\n3878#6:4193\n3878#6:4194\n3767#6:4207\n3773#6:4208\n3782#6:4209\n3767#6:4214\n3770#6:4215\n3833#6:4220\n3809#6:4229\n3799#6:4230\n3878#6:4247\n34#7,5:4130\n34#7,3:4149\n38#7:4160\n34#7,3:4235\n38#7:4246\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTable\n*L\n353#1:4119,7\n389#1:4126,4\n389#1:4136,3\n124#1:4062,5\n275#1:4114\n389#1:4135\n203#1:4068,4\n204#1:4072,4\n220#1:4076,4\n227#1:4090,4\n238#1:4094,4\n261#1:4102,4\n262#1:4106,4\n272#1:4110,4\n221#1:4080,4\n239#1:4098,4\n301#1:4115,4\n500#1:4141,4\n507#1:4145,4\n516#1:4152,4\n519#1:4156,4\n540#1:4161,4\n541#1:4165,4\n441#1:4181,4\n446#1:4185,4\n449#1:4189,4\n455#1:4195,4\n458#1:4199,4\n460#1:4203,4\n465#1:4210,4\n469#1:4216,4\n478#1:4221,4\n483#1:4225,4\n488#1:4231,4\n528#1:4238,4\n529#1:4242,4\n222#1:4084,6\n406#1:4139\n425#1:4140\n595#1:4169\n600#1:4170\n603#1:4171\n606#1:4172\n612#1:4173\n619#1:4174\n620#1:4175\n622#1:4176\n667#1:4177\n668#1:4178\n674#1:4179\n440#1:4180\n453#1:4193\n454#1:4194\n462#1:4207\n463#1:4208\n464#1:4209\n468#1:4214\n469#1:4215\n476#1:4220\n487#1:4229\n488#1:4230\n596#1:4247\n391#1:4130,5\n514#1:4149,3\n514#1:4160\n525#1:4235,3\n525#1:4246\n*E\n"})
public final class t implements x1.e, Iterable<x1.k>, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int groupsSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int slotsSize;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int readers;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean writer;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int version;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private HashMap<p008k1.b, t0> sourceInformationMap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private androidx.collection.j0<androidx.collection.k0> calledByMap;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int[] groups = new int[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] slots = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ArrayList<p008k1.b> anchors = new ArrayList<>();

    private final p008k1.b F(int index) {
        int i6;
        if (this.writer) {
            d.v("use active SlotWriter to crate an anchor for location instead");
        }
        if (index < 0 || index >= (i6 = this.groupsSize)) {
            return null;
        }
        return g3.n(this.anchors, index, i6);
    }

    public final SlotWriter A() {
        if (this.writer) {
            d.v("Cannot start a writer when another writer is pending");
        }
        if (!(this.readers <= 0)) {
            d.v("Cannot start a writer when a reader is pending");
        }
        this.writer = true;
        this.version++;
        return new SlotWriter(this);
    }

    public final boolean B(p008k1.b anchor) {
        int iS;
        return anchor.b() && (iS = g3.s(this.anchors, anchor.getLocation(), this.groupsSize)) >= 0 && Intrinsics.areEqual(this.anchors.get(iS), anchor);
    }

    public final void C(int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList<p008k1.b> anchors, HashMap<p008k1.b, t0> sourceInformationMap, androidx.collection.j0<androidx.collection.k0> calledByMap) {
        this.groups = groups;
        this.groupsSize = groupsSize;
        this.slots = slots;
        this.slotsSize = slotsSize;
        this.anchors = anchors;
        this.sourceInformationMap = sourceInformationMap;
        this.calledByMap = calledByMap;
    }

    public final Object D(int group, int slotIndex) {
        int iT = g3.t(this.groups, group);
        int i6 = group + 1;
        return (slotIndex < 0 || slotIndex >= (i6 < this.groupsSize ? this.groups[(i6 * 5) + 4] : this.slots.length) - iT) ? Composer.INSTANCE.a() : this.slots[iT + slotIndex];
    }

    public final t0 E(int group) {
        p008k1.b bVarF;
        HashMap<p008k1.b, t0> map = this.sourceInformationMap;
        if (map == null || (bVarF = F(group)) == null) {
            return null;
        }
        return map.get(bVarF);
    }

    public final p008k1.b c(int index) {
        if (this.writer) {
            d.v("use active SlotWriter to create an anchor location instead");
        }
        boolean z6 = false;
        if (index >= 0 && index < this.groupsSize) {
            z6 = true;
        }
        if (!z6) {
            b2.a("Parameter index is out of range");
        }
        ArrayList<p008k1.b> arrayList = this.anchors;
        int iS = g3.s(arrayList, index, this.groupsSize);
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        p008k1.b bVar = new p008k1.b(index);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int d(p008k1.b anchor) {
        if (this.writer) {
            d.v("Use active SlotWriter to determine anchor location instead");
        }
        if (!anchor.b()) {
            b2.a("Anchor refers to a group that was removed");
        }
        return anchor.getLocation();
    }

    public final void f(SlotReader reader, HashMap<p008k1.b, t0> sourceInformationMap) {
        if (!(reader.getTable() == this && this.readers > 0)) {
            d.v("Unexpected reader close()");
        }
        this.readers--;
        if (sourceInformationMap != null) {
            synchronized (this.lock) {
                try {
                    HashMap<p008k1.b, t0> map = this.sourceInformationMap;
                    if (map != null) {
                        map.putAll(sourceInformationMap);
                    } else {
                        this.sourceInformationMap = sourceInformationMap;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void g(SlotWriter writer, int[] groups, int groupsSize, Object[] slots, int slotsSize, ArrayList<p008k1.b> anchors, HashMap<p008k1.b, t0> sourceInformationMap, androidx.collection.j0<androidx.collection.k0> calledByMap) {
        if (!(writer.getTable() == this && this.writer)) {
            b2.a("Unexpected writer close()");
        }
        this.writer = false;
        C(groups, groupsSize, slots, slotsSize, anchors, sourceInformationMap, calledByMap);
    }

    public final void h() {
        this.calledByMap = new androidx.collection.j0<>(0, 1, null);
    }

    public final void i() {
        this.sourceInformationMap = new HashMap<>();
    }

    public boolean isEmpty() {
        return this.groupsSize == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<x1.k> iterator() {
        return new j(this, 0, this.groupsSize);
    }

    public final boolean j() {
        return this.groupsSize > 0 && (this.groups[1] & 67108864) != 0;
    }

    public final ArrayList<p008k1.b> m() {
        return this.anchors;
    }

    public final androidx.collection.j0<androidx.collection.k0> n() {
        return this.calledByMap;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int[] getGroups() {
        return this.groups;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Object[] getSlots() {
        return this.slots;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getSlotsSize() {
        return this.slotsSize;
    }

    public final HashMap<p008k1.b, t0> t() {
        return this.sourceInformationMap;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getWriter() {
        return this.writer;
    }

    public final boolean w(int groupIndex, p008k1.b anchor) {
        if (this.writer) {
            d.v("Writer is active");
        }
        if (!(groupIndex >= 0 && groupIndex < this.groupsSize)) {
            d.v("Invalid group index");
        }
        if (B(anchor)) {
            int iO = g3.o(this.groups, groupIndex) + groupIndex;
            int iA = anchor.getLocation();
            if (groupIndex <= iA && iA < iO) {
                return true;
            }
        }
        return false;
    }

    public final boolean x(p008k1.b groupAnchor, p008k1.b anchor) {
        int iA = groupAnchor.getLocation();
        int iO = g3.o(this.groups, iA) + iA;
        int iA2 = anchor.getLocation();
        return iA <= iA2 && iA2 < iO;
    }

    public final SlotReader z() {
        if (this.writer) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.readers++;
        return new SlotReader(this);
    }
}
