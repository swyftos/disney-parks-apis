package p008n1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: n1.z3, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b#\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u0001*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u000eJ\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0011J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0014J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u0014J\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001c\u0010\u0011J\u0015\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010%J\r\u0010)\u001a\u00020#¢\u0006\u0004\b)\u0010%J\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020#¢\u0006\u0004\b,\u0010%J\u0015\u0010-\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u00020#2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020#¢\u0006\u0004\b0\u0010%J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020201¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u0002082\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010@R\u001e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010CR\u0014\u0010E\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010@R6\u0010J\u001a\"\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020G\u0018\u00010Fj\u0010\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020G\u0018\u0001`H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010IR$\u0010O\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u0010L\u001a\u0004\bM\u0010NR\"\u0010R\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010@\u001a\u0004\bP\u0010+\"\u0004\bQ\u0010.R$\u0010T\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bS\u0010+R$\u0010V\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bU\u0010+R\u0014\u0010Y\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010XR\u0016\u0010[\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010@R\u0016\u0010]\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010@R\u0016\u0010_\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010@R$\u0010b\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b`\u0010L\u001a\u0004\ba\u0010NR\u0011\u0010d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bc\u0010+R\u0011\u0010f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\be\u0010+R\u0011\u0010h\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bg\u0010NR\u0011\u0010i\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b@\u0010NR\u0011\u0010k\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\bj\u0010NR\u0011\u0010m\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bl\u0010+R\u0011\u0010n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\\\u0010+R\u0011\u0010o\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b^\u0010+R\u0011\u0010q\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bp\u0010+R\u0011\u0010s\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\br\u0010NR\u0013\u0010t\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b`\u0010\"R\u0013\u0010u\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\bZ\u0010\"R\u0011\u0010w\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bv\u0010+R\u0011\u0010y\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bx\u0010+¨\u0006z"}, d2 = {"Ln1/z3;", "", "Ln1/a4;", "table", "<init>", "(Ln1/a4;)V", "", "", "index", "N", "([II)Ljava/lang/Object;", "b", "P", "Q", "(I)I", "", "K", "(I)Z", "O", "M", "(I)Ljava/lang/Object;", "F", "group", "V", "D", "H", "E", "A", "G", "e", "B", "C", "(II)Ljava/lang/Object;", "L", "()Ljava/lang/Object;", "", "c", "()V", "f", "d", "W", "X", "T", "()I", "U", "R", "(I)V", "S", "g", "", "Ln1/l1;", "h", "()Ljava/util/List;", "", "toString", "()Ljava/lang/String;", "Ln1/b;", "a", "(I)Ln1/b;", "Ln1/a4;", "z", "()Ln1/a4;", "[I", "groups", "I", "groupsSize", "", "[Ljava/lang/Object;", "slots", "slotsSize", "Ljava/util/HashMap;", "Ln1/f1;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "sourceInformationMap", "value", "Z", "i", "()Z", "closed", "k", "setCurrentGroup", "currentGroup", "j", "currentEnd", "u", "parent", "Ln1/g1;", "Ln1/g1;", "currentSlotStack", "l", "emptyCount", "m", "currentSlot", "n", "currentSlotEnd", "o", "r", "hadNext", "x", "size", "y", "slot", "J", "isNode", "isGroupEnd", "t", "inEmpty", "p", "groupSize", "groupEnd", "groupKey", "q", "groupSlotIndex", "s", "hasObjectKey", "groupObjectKey", "groupAux", "v", "parentNodes", "w", "remainingSlots", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotReader\n+ 2 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,4061:1\n3847#2:4062\n3767#2:4063\n3767#2:4064\n3833#2:4065\n3833#2:4066\n3767#2:4067\n3878#2:4068\n3827#2:4069\n3827#2:4070\n3773#2:4071\n3773#2:4072\n3827#2:4073\n3790#2:4074\n3799#2:4075\n3833#2:4076\n3847#2:4081\n3878#2:4082\n3878#2:4083\n3847#2:4088\n3878#2:4093\n3767#2:4094\n3767#2:4103\n3833#2:4104\n3847#2:4113\n3847#2:4122\n3878#2:4123\n3827#2:4124\n3767#2:4125\n3833#2:4126\n3923#2,6:4127\n3767#2:4133\n3770#2:4134\n3782#2:4135\n3773#2:4136\n34#3,4:4077\n34#3,4:4084\n34#3,4:4089\n34#3,4:4095\n4788#4,4:4099\n4788#4,4:4105\n4788#4,4:4109\n4788#4,4:4114\n4788#4,4:4118\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotReader\n*L\n879#1:4062\n883#1:4063\n886#1:4064\n893#1:4065\n896#1:4066\n899#1:4067\n923#1:4068\n938#1:4069\n942#1:4070\n952#1:4071\n955#1:4072\n976#1:4073\n979#1:4074\n985#1:4075\n989#1:4076\n999#1:4081\n1008#1:4082\n1025#1:4083\n1077#1:4088\n1095#1:4093\n1102#1:4094\n1110#1:4103\n1110#1:4104\n1127#1:4113\n1157#1:4122\n1168#1:4123\n1185#1:4124\n1188#1:4125\n1188#1:4126\n1202#1:4127,6\n1205#1:4133\n1206#1:4134\n1210#1:4135\n1215#1:4136\n998#1:4077,4\n1058#1:4084,4\n1077#1:4089,4\n1102#1:4095,4\n1109#1:4099,4\n1117#1:4105,4\n1125#1:4109,4\n1142#1:4114,4\n1154#1:4118,4\n*E\n"})
public final class SlotReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final int[] groups;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int groupsSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Object[] slots;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int slotsSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private HashMap<b, f1> sourceInformationMap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private int current;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private int end;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private int parent;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 currentSlotStack;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int emptyCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean hadNext;

    public SlotReader(@NotNull a4 a4Var) {
        this.table = a4Var;
        this.groups = a4Var.getGroups();
        int groupsSize = a4Var.getGroupsSize();
        this.groupsSize = groupsSize;
        this.slots = a4Var.getSlots();
        this.slotsSize = a4Var.getSlotsSize();
        this.end = groupsSize;
        this.parent = -1;
        this.currentSlotStack = new g1();
    }

    private final Object N(int[] iArr, int i6) {
        int i7 = i6 * 5;
        return (iArr[i7 + 1] & 1073741824) != 0 ? this.slots[iArr[i7 + 4]] : m.INSTANCE.a();
    }

    private final Object P(int[] iArr, int i6) {
        if ((iArr[(i6 * 5) + 1] & 536870912) != 0) {
            return this.slots[c4.r(iArr, i6)];
        }
        return null;
    }

    private final Object b(int[] iArr, int i6) {
        return (iArr[(i6 * 5) + 1] & 268435456) != 0 ? this.slots[c4.m(iArr, i6)] : m.INSTANCE.a();
    }

    @Nullable
    public final Object A(int index) {
        return b(this.groups, index);
    }

    @Nullable
    public final Object B(int index) {
        return C(this.current, index);
    }

    @Nullable
    public final Object C(int group, int index) {
        int iT = c4.t(this.groups, group);
        int i6 = group + 1;
        int i7 = iT + index;
        return i7 < (i6 < this.groupsSize ? this.groups[(i6 * 5) + 4] : this.slotsSize) ? this.slots[i7] : m.INSTANCE.a();
    }

    public final int D(int index) {
        return this.groups[index * 5];
    }

    @Nullable
    public final Object E(int index) {
        return P(this.groups, index);
    }

    public final int F(int index) {
        return c4.o(this.groups, index);
    }

    public final boolean G(int index) {
        return (this.groups[(index * 5) + 1] & 134217728) != 0;
    }

    public final boolean H(int index) {
        return (this.groups[(index * 5) + 1] & 536870912) != 0;
    }

    public final boolean I() {
        return t() || this.current == this.end;
    }

    public final boolean J() {
        return (this.groups[(this.current * 5) + 1] & 1073741824) != 0;
    }

    public final boolean K(int index) {
        return (this.groups[(index * 5) + 1] & 1073741824) != 0;
    }

    @Nullable
    public final Object L() {
        int i6;
        if (this.emptyCount > 0 || (i6 = this.currentSlot) >= this.currentSlotEnd) {
            this.hadNext = false;
            return m.INSTANCE.a();
        }
        this.hadNext = true;
        Object[] objArr = this.slots;
        this.currentSlot = i6 + 1;
        return objArr[i6];
    }

    @Nullable
    public final Object M(int index) {
        int[] iArr = this.groups;
        if ((iArr[(index * 5) + 1] & 1073741824) != 0) {
            return N(iArr, index);
        }
        return null;
    }

    public final int O(int index) {
        return this.groups[(index * 5) + 1] & 67108863;
    }

    public final int Q(int index) {
        return this.groups[(index * 5) + 2];
    }

    public final void R(int index) {
        if (!(this.emptyCount == 0)) {
            w.v("Cannot reposition while in an empty region");
        }
        this.current = index;
        int i6 = this.groupsSize;
        int i7 = index < i6 ? this.groups[(index * 5) + 2] : -1;
        if (i7 != this.parent) {
            this.parent = i7;
            if (i7 < 0) {
                this.end = i6;
            } else {
                this.end = i7 + c4.o(this.groups, i7);
            }
            this.currentSlot = 0;
            this.currentSlotEnd = 0;
        }
    }

    public final void S(int index) {
        int iO = c4.o(this.groups, index) + index;
        int i6 = this.current;
        if (!(i6 >= index && i6 <= iO)) {
            w.v("Index " + index + " is not a parent of " + i6);
        }
        this.parent = index;
        this.end = iO;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    public final int T() {
        if (!(this.emptyCount == 0)) {
            w.v("Cannot skip while in an empty region");
        }
        int[] iArr = this.groups;
        int i6 = this.current;
        int i7 = (iArr[(i6 * 5) + 1] & 1073741824) == 0 ? iArr[(i6 * 5) + 1] & 67108863 : 1;
        this.current = i6 + c4.o(iArr, i6);
        return i7;
    }

    public final void U() {
        if (!(this.emptyCount == 0)) {
            w.v("Cannot skip the enclosing group while in an empty region");
        }
        this.current = this.end;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
    }

    public final int V(int group) {
        int iT = c4.t(this.groups, group);
        int i6 = group + 1;
        return (i6 < this.groupsSize ? this.groups[(i6 * 5) + 4] : this.slotsSize) - iT;
    }

    public final void W() {
        f1 f1Var;
        if (this.emptyCount <= 0) {
            int i6 = this.parent;
            int i7 = this.current;
            if (!(this.groups[(i7 * 5) + 2] == i6)) {
                q2.a("Invalid slot table detected");
            }
            HashMap<b, f1> map = this.sourceInformationMap;
            if (map != null && (f1Var = map.get(a(i6))) != null) {
                f1Var.l(this.table, i7);
            }
            g1 g1Var = this.currentSlotStack;
            int i8 = this.currentSlot;
            int i9 = this.currentSlotEnd;
            if (i8 == 0 && i9 == 0) {
                g1Var.h(-1);
            } else {
                g1Var.h(i8);
            }
            this.parent = i7;
            this.end = c4.o(this.groups, i7) + i7;
            int i10 = i7 + 1;
            this.current = i10;
            this.currentSlot = c4.t(this.groups, i7);
            this.currentSlotEnd = i7 >= this.groupsSize - 1 ? this.slotsSize : this.groups[(i10 * 5) + 4];
        }
    }

    public final void X() {
        if (this.emptyCount <= 0) {
            if (!((this.groups[(this.current * 5) + 1] & 1073741824) != 0)) {
                q2.a("Expected a node group");
            }
            W();
        }
    }

    @NotNull
    public final b a(int index) {
        ArrayList<b> arrayListL = this.table.l();
        int iS = c4.s(arrayListL, index, this.groupsSize);
        if (iS >= 0) {
            return arrayListL.get(iS);
        }
        b bVar = new b(index);
        arrayListL.add(-(iS + 1), bVar);
        return bVar;
    }

    public final void c() {
        this.emptyCount++;
    }

    public final void d() {
        this.closed = true;
        this.table.g(this, this.sourceInformationMap);
        this.slots = new Object[0];
    }

    public final boolean e(int index) {
        return (this.groups[(index * 5) + 1] & 67108864) != 0;
    }

    public final void f() {
        if (!(this.emptyCount > 0)) {
            q2.a("Unbalanced begin/end empty");
        }
        this.emptyCount--;
    }

    public final void g() {
        if (this.emptyCount == 0) {
            if (!(this.current == this.end)) {
                w.v("endGroup() not called at the end of a group");
            }
            int[] iArr = this.groups;
            int i6 = iArr[(this.parent * 5) + 2];
            this.parent = i6;
            this.end = i6 < 0 ? this.groupsSize : c4.o(iArr, i6) + i6;
            int iG = this.currentSlotStack.g();
            if (iG < 0) {
                this.currentSlot = 0;
                this.currentSlotEnd = 0;
            } else {
                this.currentSlot = iG;
                this.currentSlotEnd = i6 >= this.groupsSize - 1 ? this.slotsSize : this.groups[((i6 + 1) * 5) + 4];
            }
        }
    }

    @NotNull
    public final List<l1> h() {
        ArrayList arrayList = new ArrayList();
        if (this.emptyCount <= 0) {
            int i6 = 0;
            int iO = this.current;
            while (true) {
                int i7 = i6;
                if (iO >= this.end) {
                    break;
                }
                int[] iArr = this.groups;
                int i8 = iO * 5;
                int i9 = iArr[i8];
                Object objP = P(iArr, iO);
                int i10 = 1;
                int i11 = this.groups[i8 + 1];
                if ((1073741824 & i11) == 0) {
                    i10 = i11 & 67108863;
                }
                i6 = i7 + 1;
                arrayList.add(new l1(i9, objP, iO, i10, i7));
                iO += c4.o(this.groups, iO);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getCurrent() {
        return this.current;
    }

    @Nullable
    public final Object l() {
        int i6 = this.current;
        if (i6 < this.end) {
            return b(this.groups, i6);
        }
        return 0;
    }

    public final int m() {
        return this.end;
    }

    public final int n() {
        int i6 = this.current;
        if (i6 < this.end) {
            return this.groups[i6 * 5];
        }
        return 0;
    }

    @Nullable
    public final Object o() {
        int i6 = this.current;
        if (i6 < this.end) {
            return P(this.groups, i6);
        }
        return null;
    }

    public final int p() {
        return c4.o(this.groups, this.current);
    }

    public final int q() {
        return this.currentSlot - c4.t(this.groups, this.parent);
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getHadNext() {
        return this.hadNext;
    }

    public final boolean s() {
        int i6 = this.current;
        return i6 < this.end && (this.groups[(i6 * 5) + 1] & 536870912) != 0;
    }

    public final boolean t() {
        return this.emptyCount > 0;
    }

    @NotNull
    public String toString() {
        return "SlotReader(current=" + this.current + ", key=" + n() + ", parent=" + this.parent + ", end=" + this.end + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    public final int v() {
        int i6 = this.parent;
        if (i6 >= 0) {
            return this.groups[(i6 * 5) + 1] & 67108863;
        }
        return 0;
    }

    public final int w() {
        return this.currentSlotEnd - this.currentSlot;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final int getGroupsSize() {
        return this.groupsSize;
    }

    public final int y() {
        return this.currentSlot - c4.t(this.groups, this.parent);
    }

    @NotNull
    /* JADX INFO: renamed from: z, reason: from getter */
    public final a4 getTable() {
        return this.table;
    }
}
