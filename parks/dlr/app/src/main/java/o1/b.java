package o1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.SlotReader;
import p008n1.a3;
import p008n1.a4;
import p008n1.g1;
import p008n1.p0;
import p008n1.r3;
import p008n1.s;
import p008n1.u4;
import p008n1.w;
import p008n1.w1;
import p008n1.x;
import p008n1.x1;
import p008n1.y;
import v1.IntRef;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u00017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ\u0015\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b0\u0010/J\u0015\u00101\u001a\u00020\b2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b1\u0010/J\u001f\u00103\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u00102\u001a\u00020\u0018¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010)\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b9\u0010%J\r\u0010:\u001a\u00020\b¢\u0006\u0004\b:\u0010\nJ\u0017\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\b¢\u0006\u0004\b>\u0010\nJ\r\u0010?\u001a\u00020\b¢\u0006\u0004\b?\u0010\nJ\r\u0010@\u001a\u00020\b¢\u0006\u0004\b@\u0010\nJ\r\u0010A\u001a\u00020\b¢\u0006\u0004\bA\u0010\nJ\u001d\u0010C\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020B¢\u0006\u0004\bC\u0010DJ%\u0010G\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020B2\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020\u0018¢\u0006\u0004\bJ\u0010%J)\u0010O\u001a\u00020\b2\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\b0K2\u0006\u0010N\u001a\u00020L¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bR\u0010=J@\u0010W\u001a\u00020\b\"\u0004\b\u0000\u0010:\"\u0004\b\u0001\u0010S2\u0006\u0010)\u001a\u00028\u00012\u001d\u0010V\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0T¢\u0006\u0002\bU¢\u0006\u0004\bW\u0010XJ\u001d\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010\u001cJ%\u0010[\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b[\u0010!J\r\u0010\\\u001a\u00020\b¢\u0006\u0004\b\\\u0010\nJ\r\u0010]\u001a\u00020\b¢\u0006\u0004\b]\u0010\nJ\u001d\u0010_\u001a\u00020\b2\u0006\u0010Y\u001a\u00020\u00182\u0006\u0010^\u001a\u00020\u0018¢\u0006\u0004\b_\u0010\u001cJ\r\u0010`\u001a\u00020\b¢\u0006\u0004\b`\u0010\nJ\u0017\u0010a\u001a\u00020\b2\b\u0010Q\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\ba\u0010=J\u001b\u0010d\u001a\u00020\b2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\b0b¢\u0006\u0004\bd\u0010eJ\u001d\u0010h\u001a\u00020\b2\u0006\u0010g\u001a\u00020f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bh\u0010iJ%\u0010m\u001a\u00020\b2\u000e\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010j2\u0006\u0010l\u001a\u00020f¢\u0006\u0004\bm\u0010nJ/\u0010t\u001a\u00020\b2\b\u0010p\u001a\u0004\u0018\u00010o2\u0006\u0010r\u001a\u00020q2\u0006\u0010\u001e\u001a\u00020s2\u0006\u0010\u001d\u001a\u00020s¢\u0006\u0004\bt\u0010uJ%\u0010x\u001a\u00020\b2\u0006\u0010N\u001a\u00020v2\u0006\u0010r\u001a\u00020q2\u0006\u0010w\u001a\u00020s¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020\b¢\u0006\u0004\bz\u0010\nJ!\u0010|\u001a\u00020\b2\u0006\u0010{\u001a\u00020\u00042\n\b\u0002\u0010l\u001a\u0004\u0018\u00010f¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\b¢\u0006\u0004\b~\u0010\nJ\r\u0010\u007f\u001a\u00020\b¢\u0006\u0004\b\u007f\u0010\nJ\u000f\u0010\u0080\u0001\u001a\u00020\b¢\u0006\u0005\b\u0080\u0001\u0010\nR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b7\u0010\u0081\u0001R&\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bm\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\bS\u0010\u0085\u0001R\u0017\u0010\u0086\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u00100R\u0018\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0088\u0001R&\u0010\u008d\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bh\u00100\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u0010\u000fR\u0017\u0010\u008e\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010\u0017R\u0017\u0010\u008f\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u0017R\u001f\u0010\u0092\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0090\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0091\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\u0017R\u0017\u0010\u0093\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\u0017R\u0017\u0010\u0094\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010\u0017R\u0018\u0010\u0098\u0001\u001a\u00030\u0095\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0014\u0010\u009a\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u008b\u0001¨\u0006\u009b\u0001"}, d2 = {"Lo1/b;", "", "Ln1/s;", "composer", "Lo1/a;", "changeList", "<init>", "(Ln1/s;Lo1/a;)V", "", "C", "()V", "E", "", "useParentSlot", "F", "(Z)V", "n", "Ln1/b;", "anchor", "m", "(Ln1/b;)V", "forParent", "J", "I", "", "removeFrom", "moveCount", "L", "(II)V", "to", "from", "count", "H", "(III)V", "D", "location", "z", "(I)V", "A", "M", "Ln1/r3;", "value", "P", "(Ln1/r3;)V", "Ln1/a3;", "scope", "Q", "(Ln1/a3;)V", "Z", "k", "groupSlotIndex", "e0", "(Ljava/lang/Object;I)V", "b0", "(Ljava/lang/Object;Ln1/b;I)V", "a", "(Ln1/b;Ljava/lang/Object;)V", "a0", "T", "data", "c0", "(Ljava/lang/Object;)V", "l", "g", "Y", "R", "Ln1/a4;", "u", "(Ln1/b;Ln1/a4;)V", "Lo1/c;", "fixups", "v", "(Ln1/b;Ln1/a4;Lo1/c;)V", "offset", "w", "Lkotlin/Function1;", "Ln1/x;", "action", "composition", "f", "(Lkotlin/jvm/functions/Function1;Ln1/x;)V", "node", "f0", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "d0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "nodeIndex", "S", "y", "N", "i", "group", "j", "B", "x", "Lkotlin/Function0;", "effect", "X", "(Lkotlin/jvm/functions/Function0;)V", "Lv1/x;", "effectiveNodeIndexOut", "e", "(Lv1/x;Ln1/b;)V", "", "nodes", "effectiveNodeIndex", "b", "(Ljava/util/List;Lv1/x;)V", "Ln1/w1;", "resolvedState", "Ln1/y;", "parentContext", "Ln1/x1;", "c", "(Ln1/w1;Ln1/y;Ln1/x1;Ln1/x1;)V", "Ln1/p0;", "reference", "O", "(Ln1/p0;Ln1/y;Ln1/x1;)V", "h", "other", "t", "(Lo1/a;Lv1/x;)V", "o", "U", "d", "Ln1/s;", "Lo1/a;", "p", "()Lo1/a;", "(Lo1/a;)V", "startedGroup", "Ln1/g1;", "Ln1/g1;", "startedGroups", "q", "()Z", "W", "implicitRootStart", "writersReaderDelta", "pendingUps", "Ln1/u4;", "Ljava/util/ArrayList;", "pendingDownNodes", "moveFrom", "moveTo", "Ln1/z3;", "s", "()Ln1/z3;", "reader", "r", "pastParent", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,476:1\n4788#2,4:477\n4788#2,4:481\n4788#2,4:485\n4788#2,4:490\n82#3:489\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/changelist/ComposerChangeListWriter\n*L\n162#1:477,4\n251#1:481,4\n309#1:485,4\n448#1:490,4\n448#1:489\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f20147n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s composer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private a changeList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean startedGroup;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int writersReaderDelta;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int pendingUps;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int moveCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g1 startedGroups = new g1();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean implicitRootStart = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ArrayList pendingDownNodes = u4.c(null, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int removeFrom = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int moveFrom = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int moveTo = -1;

    public b(@NotNull s sVar, @NotNull a aVar) {
        this.composer = sVar;
        this.changeList = aVar;
    }

    private final void C() {
        D();
    }

    private final void D() {
        int i6 = this.pendingUps;
        if (i6 > 0) {
            this.changeList.K(i6);
            this.pendingUps = 0;
        }
        if (u4.f(this.pendingDownNodes)) {
            this.changeList.k(u4.k(this.pendingDownNodes));
            u4.a(this.pendingDownNodes);
        }
    }

    private final void E() {
        K(this, false, 1, null);
        M();
    }

    private final void F(boolean useParentSlot) {
        J(useParentSlot);
    }

    static /* synthetic */ void G(b bVar, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        bVar.F(z5);
    }

    private final void H(int to, int from, int count) {
        C();
        this.changeList.v(to, from, count);
    }

    private final void I() {
        int i6 = this.moveCount;
        if (i6 > 0) {
            int i7 = this.removeFrom;
            if (i7 >= 0) {
                L(i7, i6);
                this.removeFrom = -1;
            } else {
                H(this.moveTo, this.moveFrom, i6);
                this.moveFrom = -1;
                this.moveTo = -1;
            }
            this.moveCount = 0;
        }
    }

    private final void J(boolean forParent) {
        int parent = forParent ? s().getParent() : s().getCurrent();
        int i6 = parent - this.writersReaderDelta;
        if (!(i6 >= 0)) {
            w.v("Tried to seek backward");
        }
        if (i6 > 0) {
            this.changeList.e(i6);
            this.writersReaderDelta = parent;
        }
    }

    static /* synthetic */ void K(b bVar, boolean z5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = false;
        }
        bVar.J(z5);
    }

    private final void L(int removeFrom, int moveCount) {
        C();
        this.changeList.A(removeFrom, moveCount);
    }

    private final void m(p008n1.b anchor) {
        G(this, false, 1, null);
        this.changeList.p(anchor);
        this.startedGroup = true;
    }

    private final void n() {
        if (this.startedGroup || !this.implicitRootStart) {
            return;
        }
        G(this, false, 1, null);
        this.changeList.q();
        this.startedGroup = true;
    }

    private final SlotReader s() {
        return this.composer.getReader();
    }

    public final void A(int location) {
        this.writersReaderDelta = location;
    }

    public final void B() {
        I();
        if (u4.f(this.pendingDownNodes)) {
            u4.i(this.pendingDownNodes);
        } else {
            this.pendingUps++;
        }
    }

    public final void M() {
        SlotReader slotReaderS;
        int parent;
        if (s().getGroupsSize() <= 0 || this.startedGroups.f(-2) == (parent = (slotReaderS = s()).getParent())) {
            return;
        }
        n();
        if (parent > 0) {
            p008n1.b bVarA = slotReaderS.a(parent);
            this.startedGroups.h(parent);
            m(bVarA);
        }
    }

    public final void N() {
        D();
        if (this.startedGroup) {
            Y();
            l();
        }
    }

    public final void O(@NotNull p0 composition, @NotNull y parentContext, @NotNull x1 reference) {
        this.changeList.w(composition, parentContext, reference);
    }

    public final void P(@NotNull r3 value) {
        this.changeList.x(value);
    }

    public final void Q(@NotNull a3 scope) {
        this.changeList.y(scope);
    }

    public final void R() {
        E();
        this.changeList.z();
        this.writersReaderDelta += s().p();
    }

    public final void S(int nodeIndex, int count) {
        if (count > 0) {
            if (!(nodeIndex >= 0)) {
                w.v("Invalid remove index " + nodeIndex);
            }
            if (this.removeFrom == nodeIndex) {
                this.moveCount += count;
                return;
            }
            I();
            this.removeFrom = nodeIndex;
            this.moveCount = count;
        }
    }

    public final void T() {
        this.changeList.B();
    }

    public final void U() {
        this.startedGroup = false;
        this.startedGroups.a();
        this.writersReaderDelta = 0;
        this.implicitRootStart = true;
        this.pendingUps = 0;
        u4.a(this.pendingDownNodes);
        this.removeFrom = -1;
        this.moveFrom = -1;
        this.moveTo = -1;
        this.moveCount = 0;
    }

    public final void V(@NotNull a aVar) {
        this.changeList = aVar;
    }

    public final void W(boolean z5) {
        this.implicitRootStart = z5;
    }

    public final void X(@NotNull Function0<Unit> effect) {
        this.changeList.C(effect);
    }

    public final void Y() {
        this.changeList.D();
    }

    public final void Z(@NotNull a3 scope) {
        this.changeList.E(scope);
    }

    public final void a(@NotNull p008n1.b anchor, @Nullable Object value) {
        this.changeList.f(anchor, value);
    }

    public final void a0(int count) {
        if (count > 0) {
            E();
            this.changeList.F(count);
        }
    }

    public final void b(@NotNull List<? extends Object> nodes, @NotNull IntRef effectiveNodeIndex) {
        this.changeList.g(nodes, effectiveNodeIndex);
    }

    public final void b0(@Nullable Object value, @NotNull p008n1.b anchor, int groupSlotIndex) {
        this.changeList.G(value, anchor, groupSlotIndex);
    }

    public final void c(@Nullable w1 resolvedState, @NotNull y parentContext, @NotNull x1 from, @NotNull x1 to) {
        this.changeList.h(resolvedState, parentContext, from, to);
    }

    public final void c0(@Nullable Object data) {
        G(this, false, 1, null);
        this.changeList.H(data);
    }

    public final void d() {
        G(this, false, 1, null);
        this.changeList.i();
    }

    public final <T, V> void d0(V value, @NotNull Function2<? super T, ? super V, Unit> block) {
        C();
        this.changeList.I(value, block);
    }

    public final void e(@NotNull IntRef effectiveNodeIndexOut, @NotNull p008n1.b anchor) {
        D();
        this.changeList.j(effectiveNodeIndexOut, anchor);
    }

    public final void e0(@Nullable Object value, int groupSlotIndex) {
        F(true);
        this.changeList.J(value, groupSlotIndex);
    }

    public final void f(@NotNull Function1<? super x, Unit> action, @NotNull x composition) {
        this.changeList.l(action, composition);
    }

    public final void f0(@Nullable Object node) {
        C();
        this.changeList.L(node);
    }

    public final void g() {
        int parent = s().getParent();
        if (!(this.startedGroups.f(-1) <= parent)) {
            w.v("Missed recording an endGroup");
        }
        if (this.startedGroups.f(-1) == parent) {
            G(this, false, 1, null);
            this.startedGroups.g();
            this.changeList.m();
        }
    }

    public final void h() {
        this.changeList.n();
        this.writersReaderDelta = 0;
    }

    public final void i() {
        I();
    }

    public final void j(int nodeIndex, int group) {
        i();
        D();
        int iO = s().K(group) ? 1 : s().O(group);
        if (iO > 0) {
            S(nodeIndex, iO);
        }
    }

    public final void k(@NotNull a3 scope) {
        this.changeList.o(scope);
    }

    public final void l() {
        if (this.startedGroup) {
            G(this, false, 1, null);
            G(this, false, 1, null);
            this.changeList.m();
            this.startedGroup = false;
        }
    }

    public final void o() {
        D();
        if (this.startedGroups.tos == 0) {
            return;
        }
        w.v("Missed recording an endGroup()");
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final a getChangeList() {
        return this.changeList;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getImplicitRootStart() {
        return this.implicitRootStart;
    }

    public final boolean r() {
        return s().getParent() - this.writersReaderDelta < 0;
    }

    public final void t(@NotNull a other, @Nullable IntRef effectiveNodeIndex) {
        this.changeList.r(other, effectiveNodeIndex);
    }

    public final void u(@NotNull p008n1.b anchor, @NotNull a4 from) {
        D();
        E();
        I();
        this.changeList.s(anchor, from);
    }

    public final void v(@NotNull p008n1.b anchor, @NotNull a4 from, @NotNull c fixups) {
        D();
        E();
        I();
        this.changeList.t(anchor, from, fixups);
    }

    public final void w(int offset) {
        E();
        this.changeList.u(offset);
    }

    public final void x(@Nullable Object node) {
        I();
        u4.j(this.pendingDownNodes, node);
    }

    public final void y(int from, int to, int count) {
        if (count > 0) {
            int i6 = this.moveCount;
            if (i6 > 0 && this.moveFrom == from - i6 && this.moveTo == to - i6) {
                this.moveCount = i6 + count;
                return;
            }
            I();
            this.moveFrom = from;
            this.moveTo = to;
            this.moveCount = count;
        }
    }

    public final void z(int location) {
        this.writersReaderDelta += location - s().getCurrent();
    }
}
