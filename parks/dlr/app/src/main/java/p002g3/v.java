package p002g3;

import androidx.compose.ui.e;
import h2.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.r;
import x2.s;
import z2.c2;
import z2.d1;
import z2.d2;
import z2.f1;
import z2.h1;
import z2.j0;
import z2.k;
import z2.m;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u0014*\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b!\u0010\"J2\u0010)\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010#2\u0017\u0010(\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00140%¢\u0006\u0002\b'H\u0002¢\u0006\u0004\b)\u0010*J9\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b,\u0010-J3\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\b\b\u0002\u0010.\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b/\u00100J\u0011\u00102\u001a\u0004\u0018\u000101H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0000H\u0000¢\u0006\u0004\b4\u00105R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010?\u001a\u0004\b@\u0010AR\"\u0010E\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u00109\u001a\u0004\bB\u0010;\"\u0004\bC\u0010DR\u0018\u0010G\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010FR\u0017\u0010L\u001a\u00020H8\u0006¢\u0006\f\n\u0004\b\u001c\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010N\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010;R\u0014\u0010P\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010;R\u0011\u0010T\u001a\u00020Q8F¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0011\u0010W\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bU\u0010VR\u0011\u0010[\u001a\u00020X8F¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u0011\u0010]\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\\\u0010VR\u0011\u0010`\u001a\u00020^8F¢\u0006\u0006\u001a\u0004\b_\u0010ZR\u0011\u0010b\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\ba\u0010VR\u0014\u0010d\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bc\u0010VR\u0014\u0010f\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\be\u0010;R\u0011\u0010h\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bg\u0010AR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8F¢\u0006\u0006\u001a\u0004\bi\u0010jR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010jR\u0013\u0010o\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\bn\u00105¨\u0006p"}, d2 = {"Lg3/v;", "", "Landroidx/compose/ui/e$c;", "outerSemanticsNode", "", "mergingEnabled", "Lz2/j0;", "layoutNode", "Lg3/o;", "unmergedConfig", "<init>", "(Landroidx/compose/ui/e$c;ZLz2/j0;Lg3/o;)V", "Lx2/r;", "nodeCoordinates", "Lh2/g;", "a", "(Lx2/r;)Lh2/g;", "", "unmergedChildren", "mergedConfig", "", "D", "(Ljava/util/List;Lg3/o;)V", "list", "includeDeactivatedNodes", "e", "(Lz2/j0;Ljava/util/List;Z)V", "", "g", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lz2/c2;", "i", "()Lz2/c2;", "c", "(Ljava/util/List;)V", "Lg3/j;", "role", "Lkotlin/Function1;", "Lg3/g0;", "Lkotlin/ExtensionFunctionType;", "properties", "d", "(Lg3/j;Lkotlin/jvm/functions/Function1;)Lg3/v;", "includeFakeNodes", "E", "(Ljava/util/List;ZZ)Ljava/util/List;", "includeReplacedSemantics", "n", "(ZZZ)Ljava/util/List;", "Lz2/f1;", "f", "()Lz2/f1;", "b", "()Lg3/v;", "Landroidx/compose/ui/e$c;", "getOuterSemanticsNode$ui_release", "()Landroidx/compose/ui/e$c;", "Z", "getMergingEnabled", "()Z", "Lz2/j0;", "s", "()Lz2/j0;", "Lg3/o;", "y", "()Lg3/o;", "z", "setFake$ui_release", "(Z)V", "isFake", "Lg3/v;", "fakeNodeParent", "", "I", "q", "()I", "id", "A", "isMergingSemanticsOfDescendants", "C", "isUnmergedLeafNode", "Lx2/v;", "r", "()Lx2/v;", "layoutInfo", "x", "()Lh2/g;", "touchBoundsInRoot", "Lx3/r;", "w", "()J", "size", "k", "boundsInRoot", "Lh2/e;", "u", "positionInRoot", "l", "boundsInWindow", "j", "boundsInParent", "B", "isTransparent", "p", "config", "m", "()Ljava/util/List;", "children", "v", "replacedChildren", "t", "parent", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,539:1\n407#1,7:618\n407#1,7:655\n521#2,10:540\n521#2,10:634\n521#2,3:644\n524#2,7:648\n1#3:550\n90#4:551\n90#4:617\n90#4:630\n90#4:647\n90#4:662\n90#4:663\n90#4:725\n628#5,11:552\n654#5,3:563\n639#5,2:566\n642#5,2:611\n657#5,3:613\n644#5:616\n633#5,6:664\n654#5,3:670\n639#5,2:673\n642#5,2:718\n657#5,3:720\n644#5:723\n634#5:724\n628#5,11:726\n654#5,3:737\n639#5,2:740\n642#5,2:785\n657#5,3:787\n644#5:790\n634#5:791\n629#5:792\n450#6,6:568\n460#6,2:575\n462#6,8:580\n470#6,9:591\n479#6,8:603\n450#6,6:675\n460#6,2:682\n462#6,8:687\n470#6,9:698\n479#6,8:710\n450#6,6:742\n460#6,2:749\n462#6,8:754\n470#6,9:765\n479#6,8:777\n247#7:574\n247#7:681\n247#7:748\n240#8,3:577\n243#8,3:600\n240#8,3:684\n243#8,3:707\n240#8,3:751\n243#8,3:774\n1107#9:588\n1085#9,2:589\n1107#9:695\n1085#9,2:696\n1107#9:762\n1085#9,2:763\n424#10,5:625\n429#10,3:631\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n*L\n253#1:618,7\n387#1:655,7\n102#1:540,10\n369#1:634,10\n375#1:644,3\n375#1:648,7\n200#1:551\n201#1:617\n295#1:630\n375#1:647\n424#1:662\n436#1:663\n444#1:725\n200#1:552,11\n200#1:563,3\n200#1:566,2\n200#1:611,2\n200#1:613,3\n200#1:616\n436#1:664,6\n436#1:670,3\n436#1:673,2\n436#1:718,2\n436#1:720,3\n436#1:723\n436#1:724\n444#1:726,11\n444#1:737,3\n444#1:740,2\n444#1:785,2\n444#1:787,3\n444#1:790\n444#1:791\n444#1:792\n200#1:568,6\n200#1:575,2\n200#1:580,8\n200#1:591,9\n200#1:603,8\n436#1:675,6\n436#1:682,2\n436#1:687,8\n436#1:698,9\n436#1:710,8\n444#1:742,6\n444#1:749,2\n444#1:754,8\n444#1:765,9\n444#1:777,8\n200#1:574\n436#1:681\n444#1:748\n200#1:577,3\n200#1:600,3\n436#1:684,3\n436#1:707,3\n444#1:751,3\n444#1:774,3\n200#1:588\n200#1:589,2\n436#1:695\n436#1:696,2\n444#1:762\n444#1:763,2\n290#1:625,5\n290#1:631,3\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final e.c outerSemanticsNode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final boolean mergingEnabled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final j0 layoutNode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final o unmergedConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isFake;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private v fakeNodeParent;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int id;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg3/g0;", "", "invoke", "(Lg3/g0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<g0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ j f11712l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j jVar) {
            super(1);
            this.f11712l = jVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g0) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(g0 g0Var) {
            d0.q0(g0Var, this.f11712l.getValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lg3/g0;", "", "invoke", "(Lg3/g0;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<g0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f11713l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f11713l = str;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((g0) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(g0 g0Var) {
            d0.f0(g0Var, this.f11713l);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"g3/v$c", "Lz2/c2;", "Landroidx/compose/ui/e$c;", "Lg3/g0;", "", "C0", "(Lg3/g0;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends e.c implements c2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<g0, Unit> f11714a;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super g0, Unit> function1) {
            this.f11714a = function1;
        }

        @Override // z2.c2
        public void C0(g0 g0Var) {
            this.f11714a.invoke(g0Var);
        }
    }

    public v(@NotNull e.c cVar, boolean z5, @NotNull j0 j0Var, @NotNull o oVar) {
        this.outerSemanticsNode = cVar;
        this.mergingEnabled = z5;
        this.layoutNode = j0Var;
        this.unmergedConfig = oVar;
        this.id = j0Var.getSemanticsId();
    }

    private final boolean A() {
        return this.mergingEnabled && this.unmergedConfig.getIsMergingSemanticsOfDescendants();
    }

    private final void D(List<v> unmergedChildren, o mergedConfig) {
        if (this.unmergedConfig.getIsClearingSemantics()) {
            return;
        }
        F(this, unmergedChildren, false, false, 6, null);
        int size = unmergedChildren.size();
        for (int size2 = unmergedChildren.size(); size2 < size; size2++) {
            v vVar = unmergedChildren.get(size2);
            if (!vVar.A()) {
                mergedConfig.r(vVar.unmergedConfig);
                vVar.D(unmergedChildren, mergedConfig);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List F(v vVar, List list, boolean z5, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i6 & 2) != 0) {
            z5 = false;
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return vVar.E(list, z5, z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    private final g a(r nodeCoordinates) {
        ?? I;
        v vVarT = t();
        if (vVarT == null) {
            return g.INSTANCE.a();
        }
        d1 nodes = vVarT.layoutNode.getNodes();
        int iA = h1.a(8);
        if ((nodes.i() & iA) == 0) {
            I = 0;
            break;
        }
        e.c head = nodes.getHead();
        loop0: while (true) {
            if (head != null) {
                if ((head.getKindSet() & iA) != 0) {
                    I = head;
                    p1.c cVar = null;
                    while (I != 0) {
                        if (I instanceof c2) {
                            if (((c2) I).S0()) {
                                break loop0;
                            }
                        } else if ((I.getKindSet() & iA) != 0 && (I instanceof m)) {
                            e.c delegate = ((m) I).getDelegate();
                            int i6 = 0;
                            I = I;
                            while (delegate != null) {
                                if ((delegate.getKindSet() & iA) != 0) {
                                    i6++;
                                    if (i6 == 1) {
                                        I = delegate;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new p1.c(new e.c[16], 0);
                                        }
                                        if (I != 0) {
                                            cVar.d(I);
                                            I = 0;
                                        }
                                        cVar.d(delegate);
                                    }
                                }
                                delegate = delegate.getChild();
                                I = I;
                            }
                            if (i6 == 1) {
                            }
                        }
                        I = k.i(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) != 0) {
                    head = head.getChild();
                }
            }
            I = 0;
            break;
        }
        c2 c2Var = (c2) I;
        f1 f1VarK = c2Var != null ? k.k(c2Var, h1.a(8)) : null;
        return f1VarK == null ? vVarT.a(nodeCoordinates) : r.L(f1VarK, nodeCoordinates, false, 2, null);
    }

    private final void c(List<v> unmergedChildren) {
        j jVarF = w.f(this);
        if (jVarF != null && this.unmergedConfig.getIsMergingSemanticsOfDescendants() && !unmergedChildren.isEmpty()) {
            unmergedChildren.add(d(jVarF, new a(jVarF)));
        }
        o oVar = this.unmergedConfig;
        a0 a0Var = a0.f11569a;
        if (oVar.g(a0Var.d()) && !unmergedChildren.isEmpty() && this.unmergedConfig.getIsMergingSemanticsOfDescendants()) {
            List list = (List) p.a(this.unmergedConfig, a0Var.d());
            String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
            if (str != null) {
                unmergedChildren.add(0, d(null, new b(str)));
            }
        }
    }

    private final v d(j role, Function1<? super g0, Unit> properties) {
        o oVar = new o();
        oVar.t(false);
        oVar.s(false);
        properties.invoke(oVar);
        v vVar = new v(new c(properties), false, new j0(true, role != null ? w.g(this) : w.e(this)), oVar);
        vVar.isFake = true;
        vVar.fakeNodeParent = this;
        return vVar;
    }

    private final void e(j0 j0Var, List<v> list, boolean z5) {
        p1.c<j0> cVarH0 = j0Var.H0();
        j0[] j0VarArr = cVarH0.content;
        int size = cVarH0.getSize();
        for (int i6 = 0; i6 < size; i6++) {
            j0 j0Var2 = j0VarArr[i6];
            if (j0Var2.t() && (z5 || !j0Var2.getIsDeactivated())) {
                if (j0Var2.getNodes().q(h1.a(8))) {
                    list.add(w.a(j0Var2, this.mergingEnabled));
                } else {
                    e(j0Var2, list, z5);
                }
            }
        }
    }

    private final List<v> g(List<v> unmergedChildren, List<v> list) {
        F(this, unmergedChildren, false, false, 6, null);
        int size = unmergedChildren.size();
        for (int size2 = unmergedChildren.size(); size2 < size; size2++) {
            v vVar = unmergedChildren.get(size2);
            if (vVar.A()) {
                list.add(vVar);
            } else if (!vVar.unmergedConfig.getIsClearingSemantics()) {
                vVar.g(unmergedChildren, list);
            }
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List h(v vVar, List list, List list2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            list2 = new ArrayList();
        }
        return vVar.g(list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /*  JADX ERROR: NullPointerException in pass: PrepareForCodeGen
        java.lang.NullPointerException
        */
    private final z2.c2 i() {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p002g3.v.i():z2.c2");
    }

    public static /* synthetic */ List o(v vVar, boolean z5, boolean z6, boolean z7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = !vVar.mergingEnabled;
        }
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        return vVar.n(z5, z6, z7);
    }

    public final boolean B() {
        f1 f1VarF = f();
        if (f1VarF != null) {
            return f1VarF.i3();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:17:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    public final boolean C() throws KotlinNothingValueException {
        if (this.isFake || !v().isEmpty()) {
            return false;
        }
        j0 j0VarA0 = this.layoutNode.A0();
        while (j0VarA0 != null) {
            o oVarD = j0VarA0.d();
            if (oVarD != null && oVarD.getIsMergingSemanticsOfDescendants()) {
                if (j0VarA0 == null) {
                    return true;
                }
                return false;
            }
            j0VarA0 = j0VarA0.A0();
        }
        j0VarA0 = null;
        if (j0VarA0 == null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<v> E(@NotNull List<v> unmergedChildren, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (this.isFake) {
            return CollectionsKt.emptyList();
        }
        e(this.layoutNode, unmergedChildren, includeDeactivatedNodes);
        if (includeFakeNodes) {
            c(unmergedChildren);
        }
        return unmergedChildren;
    }

    @NotNull
    public final v b() {
        return new v(this.outerSemanticsNode, true, this.layoutNode, this.unmergedConfig);
    }

    @Nullable
    public final f1 f() {
        f1 f1VarK;
        if (!this.isFake) {
            c2 c2VarI = i();
            return (c2VarI == null || (f1VarK = k.k(c2VarI, h1.a(8))) == null) ? this.layoutNode.X() : f1VarK;
        }
        v vVarT = t();
        if (vVarT != null) {
            return vVarT.f();
        }
        return null;
    }

    @NotNull
    public final g j() {
        r rVarP;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.t()) {
                f1VarF = null;
            }
            if (f1VarF != null && (rVarP = f1VarF.p()) != null) {
                return a(rVarP);
            }
        }
        return g.INSTANCE.a();
    }

    @NotNull
    public final g k() {
        g gVarB;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.t()) {
                f1VarF = null;
            }
            if (f1VarF != null && (gVarB = s.b(f1VarF)) != null) {
                return gVarB;
            }
        }
        return g.INSTANCE.a();
    }

    @NotNull
    public final g l() {
        g gVarC;
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.t()) {
                f1VarF = null;
            }
            if (f1VarF != null && (gVarC = s.c(f1VarF)) != null) {
                return gVarC;
            }
        }
        return g.INSTANCE.a();
    }

    @NotNull
    public final List<v> m() {
        return o(this, false, false, false, 7, null);
    }

    @NotNull
    public final List<v> n(boolean includeReplacedSemantics, boolean includeFakeNodes, boolean includeDeactivatedNodes) {
        if (!includeReplacedSemantics && this.unmergedConfig.getIsClearingSemantics()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        return A() ? h(this, arrayList, null, 2, null) : E(arrayList, includeFakeNodes, includeDeactivatedNodes);
    }

    @NotNull
    public final o p() {
        if (!A()) {
            return this.unmergedConfig;
        }
        o oVarI = this.unmergedConfig.i();
        D(new ArrayList(), oVarI);
        return oVarI;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    public final x2.v r() {
        return this.layoutNode;
    }

    @NotNull
    /* JADX INFO: renamed from: s, reason: from getter */
    public final j0 getLayoutNode() {
        return this.layoutNode;
    }

    @Nullable
    public final v t() {
        j0 j0VarA0;
        v vVar = this.fakeNodeParent;
        if (vVar != null) {
            return vVar;
        }
        if (!this.mergingEnabled) {
            j0VarA0 = null;
            break;
        }
        j0VarA0 = this.layoutNode.A0();
        while (true) {
            if (j0VarA0 != null) {
                o oVarD = j0VarA0.d();
                if (oVarD != null && oVarD.getIsMergingSemanticsOfDescendants()) {
                    break;
                }
                j0VarA0 = j0VarA0.A0();
            } else {
                j0VarA0 = null;
                break;
            }
        }
        if (j0VarA0 == null) {
            j0VarA0 = this.layoutNode.A0();
            while (j0VarA0 != null) {
                if (!j0VarA0.getNodes().q(h1.a(8))) {
                    j0VarA0 = j0VarA0.A0();
                }
            }
            j0VarA0 = null;
        }
        if (j0VarA0 == null) {
            return null;
        }
        return w.a(j0VarA0, this.mergingEnabled);
    }

    public final long u() {
        f1 f1VarF = f();
        if (f1VarF != null) {
            if (!f1VarF.t()) {
                f1VarF = null;
            }
            if (f1VarF != null) {
                return s.e(f1VarF);
            }
        }
        return h2.e.INSTANCE.c();
    }

    @NotNull
    public final List<v> v() {
        return o(this, false, true, false, 4, null);
    }

    public final long w() {
        f1 f1VarF = f();
        return f1VarF != null ? f1VarF.a() : x3.r.INSTANCE.a();
    }

    @NotNull
    public final g x() {
        c2 c2VarI = i();
        return c2VarI == null ? this.layoutNode.X().K3() : d2.c(c2VarI.getNode(), d2.a(this.unmergedConfig));
    }

    @NotNull
    /* JADX INFO: renamed from: y, reason: from getter */
    public final o getUnmergedConfig() {
        return this.unmergedConfig;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsFake() {
        return this.isFake;
    }
}
