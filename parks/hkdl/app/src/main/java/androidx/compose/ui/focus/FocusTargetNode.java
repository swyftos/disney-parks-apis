package androidx.compose.ui.focus;

import android.os.Trace;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.y1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.d1;
import w2.h1;
import w2.j0;
import w2.k1;
import w2.l1;
import w2.z0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001DBe\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012:\b\u0002\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0000¢\u0006\u0004\b \u0010\u001aJ\u001f\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\tH\u0000¢\u0006\u0004\b#\u0010$RF\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00105\u001a\u00020\u00168\u0016X\u0096D¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b3\u00104R*\u0010\u0007\u001a\u00020\u00062\u0006\u00106\u001a\u00020\u00068\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0013\u0010C\u001a\u0004\u0018\u00010@8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006E"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "Lw2/h;", "Landroidx/compose/ui/focus/o;", "Lw2/k1;", "Lv2/h;", "Landroidx/compose/ui/Modifier$c;", "Landroidx/compose/ui/focus/s;", "focusability", "Lkotlin/Function2;", "Ld2/q;", "Lkotlin/ParameterName;", "name", "previous", "current", "", "onFocusChange", "Lkotlin/Function1;", "onDispatchEventsCompleted", "<init>", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/focus/d;", "focusDirection", "", "R0", "(I)Z", "m1", "()V", "x2", "w2", "Landroidx/compose/ui/focus/i;", "R2", "()Landroidx/compose/ui/focus/i;", "V2", "previousState", "newState", "Q2", "(Ld2/q;Ld2/q;)V", "a", "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Z", "isProcessingCustomExit", "d", "isProcessingCustomEnter", "Ld2/r;", "e", "Ld2/r;", "committedFocusState", "f", "q2", "()Z", "shouldAutoInvalidate", "value", "g", "I", "U2", "()I", "setFocusability-josRg5g", "(I)V", "T2", "()Ld2/r;", "focusState", "Lu2/e;", "S2", "()Lu2/e;", "beyondBoundsLayoutParent", "FocusTargetElement", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusTargetNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,305:1\n194#1,12:456\n194#1,12:468\n118#2:306\n122#2:380\n118#2:381\n126#2:480\n118#2:481\n248#3,5:307\n91#3:312\n92#3,8:317\n450#3,6:325\n460#3,2:332\n462#3,8:337\n470#3,9:348\n479#3,8:360\n101#3,7:368\n259#3,2:382\n91#3:384\n92#3,8:389\n261#3:397\n262#3,2:399\n450#3,12:401\n462#3,8:416\n470#3,9:427\n479#3,8:439\n265#3:447\n101#3,7:448\n266#3:455\n259#3,2:482\n91#3:484\n92#3,8:489\n261#3:497\n262#3,2:499\n450#3,12:501\n462#3,8:516\n470#3,9:527\n479#3,8:539\n265#3:547\n101#3,7:548\n266#3:555\n57#4,4:313\n57#4,4:385\n57#4,4:485\n247#5:331\n247#5:398\n247#5:498\n240#6,3:334\n243#6,3:357\n240#6,3:413\n243#6,3:436\n240#6,3:513\n243#6,3:536\n1107#7:345\n1085#7,2:346\n1107#7:424\n1085#7,2:425\n1107#7:524\n1085#7,2:525\n27#8,5:375\n*S KotlinDebug\n*F\n+ 1 FocusTargetNode.kt\nandroidx/compose/ui/focus/FocusTargetNode\n*L\n224#1:456,12\n248#1:468,12\n77#1:306\n183#1:380\n183#1:381\n277#1:480\n277#1:481\n77#1:307,5\n77#1:312\n77#1:317,8\n77#1:325,6\n77#1:332,2\n77#1:337,8\n77#1:348,9\n77#1:360,8\n77#1:368,7\n183#1:382,2\n183#1:384\n183#1:389,8\n183#1:397\n183#1:399,2\n183#1:401,12\n183#1:416,8\n183#1:427,9\n183#1:439,8\n183#1:447\n183#1:448,7\n183#1:455\n277#1:482,2\n277#1:484\n277#1:489,8\n277#1:497\n277#1:499,2\n277#1:501,12\n277#1:516,8\n277#1:527,9\n277#1:539,8\n277#1:547\n277#1:548,7\n277#1:555\n77#1:313,4\n183#1:385,4\n277#1:485,4\n77#1:331\n183#1:398\n277#1:498\n77#1:334,3\n77#1:357,3\n183#1:413,3\n183#1:436,3\n277#1:513,3\n277#1:536,3\n77#1:345\n77#1:346,2\n183#1:424\n183#1:425,2\n277#1:524\n277#1:525,2\n95#1:375,5\n*E\n"})
public final class FocusTargetNode extends Modifier.c implements w2.h, o, k1, v2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Function2<d2.q, d2.q, Unit> onFocusChange;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function1<FocusTargetNode, Unit> onDispatchEventsCompleted;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessingCustomExit;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isProcessingCustomEnter;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private d2.r committedFocusState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean shouldAutoInvalidate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int focusability;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\b*\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode$FocusTargetElement;", "Lw2/z0;", "Landroidx/compose/ui/focus/FocusTargetNode;", "<init>", "()V", "p", "()Landroidx/compose/ui/focus/FocusTargetNode;", "node", "", "s", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "Landroidx/compose/ui/platform/y1;", "m", "(Landroidx/compose/ui/platform/y1;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FocusTargetElement extends z0<FocusTargetNode> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final FocusTargetElement f4929e = new FocusTargetElement();

        private FocusTargetElement() {
        }

        public boolean equals(Object other) {
            return other == this;
        }

        public int hashCode() {
            return 1739042953;
        }

        @Override // w2.z0
        public void m(y1 y1Var) {
            y1Var.d("focusTarget");
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public FocusTargetNode i() {
            return new FocusTargetNode(0, null, null, 7, null);
        }

        @Override // w2.z0
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void o(FocusTargetNode node) {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f4931b;

        static {
            int[] iArr = new int[d2.b.values().length];
            try {
                iArr[d2.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d2.b.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d2.b.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d2.b.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f4930a = iArr;
            int[] iArr2 = new int[d2.r.values().length];
            try {
                iArr2[d2.r.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[d2.r.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[d2.r.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[d2.r.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f4931b = iArr2;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<i> f4932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FocusTargetNode f4933b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef<i> objectRef, FocusTargetNode focusTargetNode) {
            super(0);
            this.f4932a = objectRef;
            this.f4933b = focusTargetNode;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m13invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m13invoke() {
            this.f4932a.element = this.f4933b.R2();
        }
    }

    public /* synthetic */ FocusTargetNode(int i6, Function2 function2, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, function2, function1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v14 */
    public final void Q2(d2.q previousState, d2.q newState) throws KotlinNothingValueException {
        d1 nodes;
        Function2<d2.q, d2.q, Unit> function2;
        d2.l focusOwner = w2.k.q(this).getFocusOwner();
        FocusTargetNode focusTargetNodeE = focusOwner.e();
        if (!Intrinsics.areEqual(previousState, newState) && (function2 = this.onFocusChange) != null) {
            function2.invoke(previousState, newState);
        }
        int iA = h1.a(4096);
        int iA2 = h1.a(1024);
        Modifier.c node = getNode();
        int i6 = iA | iA2;
        if (!getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c node2 = getNode();
        j0 j0VarP = w2.k.p(this);
        loop0: while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & i6) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i6) != 0) {
                        if (node2 != node && (node2.getKindSet() & iA2) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet() & iA) != 0) {
                            Modifier.c cVarI = node2;
                            m1.c cVar = null;
                            while (cVarI != 0) {
                                if (cVarI instanceof d2.e) {
                                    d2.e eVar = (d2.e) cVarI;
                                    if (focusTargetNodeE == focusOwner.e()) {
                                        eVar.q(newState);
                                    }
                                } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                    Modifier.c delegate = ((w2.m) cVarI).getDelegate();
                                    int i7 = 0;
                                    cVarI = cVarI;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                cVarI = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new m1.c(new Modifier.c[16], 0);
                                                }
                                                if (cVarI != 0) {
                                                    cVar.c(cVarI);
                                                    cVarI = 0;
                                                }
                                                cVar.c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarI = cVarI;
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                cVarI = w2.k.i(cVar);
                            }
                        }
                    }
                    node2 = node2.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            node2 = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        Function1<FocusTargetNode, Unit> function1 = this.onDispatchEventsCompleted;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    @Override // androidx.compose.ui.focus.o
    public boolean R0(int focusDirection) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zI = false;
            if (!R2().getCanFocus()) {
                Trace.endSection();
                return false;
            }
            int i6 = a.f4930a[q.h(this, focusDirection).ordinal()];
            if (i6 == 1) {
                zI = q.i(this);
            } else if (i6 == 2) {
                zI = true;
            } else if (i6 != 3 && i6 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            Trace.endSection();
            return zI;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14 */
    public final i R2() throws KotlinNothingValueException {
        d1 nodes;
        j jVar = new j();
        jVar.e(s.d(getFocusability(), this));
        int iA = h1.a(2048);
        int iA2 = h1.a(1024);
        Modifier.c node = getNode();
        int i6 = iA | iA2;
        if (!getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c node2 = getNode();
        j0 j0VarP = w2.k.p(this);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & i6) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i6) != 0) {
                        if (node2 != node && (node2.getKindSet() & iA2) != 0) {
                            return jVar;
                        }
                        if ((node2.getKindSet() & iA) != 0) {
                            Modifier.c cVarI = node2;
                            m1.c cVar = null;
                            while (cVarI != 0) {
                                if (cVarI instanceof d2.m) {
                                    ((d2.m) cVarI).I1(jVar);
                                } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                    Modifier.c delegate = ((w2.m) cVarI).getDelegate();
                                    int i7 = 0;
                                    cVarI = cVarI;
                                    while (delegate != null) {
                                        if ((delegate.getKindSet() & iA) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                cVarI = delegate;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new m1.c(new Modifier.c[16], 0);
                                                }
                                                if (cVarI != 0) {
                                                    cVar.c(cVarI);
                                                    cVarI = 0;
                                                }
                                                cVar.c(delegate);
                                            }
                                        }
                                        delegate = delegate.getChild();
                                        cVarI = cVarI;
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                cVarI = w2.k.i(cVar);
                            }
                        }
                    }
                    node2 = node2.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            node2 = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        return jVar;
    }

    public final u2.e S2() {
        return (u2.e) t(u2.f.a());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.ui.focus.o
    /* JADX INFO: renamed from: T2, reason: merged with bridge method [inline-methods] */
    public d2.r W0() throws KotlinNothingValueException {
        d2.l focusOwner;
        FocusTargetNode focusTargetNodeE;
        d1 nodes;
        if (getIsAttached() && (focusTargetNodeE = (focusOwner = w2.k.q(this).getFocusOwner()).e()) != null) {
            if (this == focusTargetNodeE) {
                return focusOwner.h() ? d2.r.Captured : d2.r.Active;
            }
            if (focusTargetNodeE.getIsAttached()) {
                int iA = h1.a(1024);
                if (!focusTargetNodeE.getNode().getIsAttached()) {
                    t2.a.b("visitAncestors called on an unattached node");
                }
                Modifier.c parent = focusTargetNodeE.getNode().getParent();
                j0 j0VarP = w2.k.p(focusTargetNodeE);
                while (j0VarP != null) {
                    if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                        while (parent != null) {
                            if ((parent.getKindSet() & iA) != 0) {
                                Modifier.c cVarI = parent;
                                m1.c cVar = null;
                                while (cVarI != null) {
                                    if (cVarI instanceof FocusTargetNode) {
                                        if (this == ((FocusTargetNode) cVarI)) {
                                            return d2.r.ActiveParent;
                                        }
                                    } else if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof w2.m)) {
                                        int i6 = 0;
                                        for (Modifier.c delegate = ((w2.m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                            if ((delegate.getKindSet() & iA) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    cVarI = delegate;
                                                } else {
                                                    if (cVar == null) {
                                                        cVar = new m1.c(new Modifier.c[16], 0);
                                                    }
                                                    if (cVarI != null) {
                                                        cVar.c(cVarI);
                                                        cVarI = null;
                                                    }
                                                    cVar.c(delegate);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    cVarI = w2.k.i(cVar);
                                }
                            }
                            parent = parent.getParent();
                        }
                    }
                    j0VarP = j0VarP.A0();
                    parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
                }
            }
            return d2.r.Inactive;
        }
        return d2.r.Inactive;
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public int getFocusability() {
        return this.focusability;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void V2() throws NoWhenBranchMatchedException, KotlinNothingValueException {
        i iVar;
        int i6 = a.f4931b[W0().ordinal()];
        if (i6 != 1 && i6 != 2) {
            if (i6 != 3 && i6 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l1.a(this, new b(objectRef, this));
        Object obj = objectRef.element;
        if (obj == null) {
            Intrinsics.throwUninitializedPropertyAccessException("focusProperties");
            iVar = null;
        } else {
            iVar = (i) obj;
        }
        if (iVar.getCanFocus()) {
            return;
        }
        w2.k.q(this).getFocusOwner().w(true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // w2.k1
    public void m1() throws NoWhenBranchMatchedException, KotlinNothingValueException {
        V2();
    }

    @Override // androidx.compose.ui.Modifier.c
    /* JADX INFO: renamed from: q2, reason: from getter */
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.compose.ui.Modifier.c
    public void w2() throws NoWhenBranchMatchedException, KotlinNothingValueException {
        int i6 = a.f4931b[W0().ordinal()];
        if (i6 == 1 || i6 == 2) {
            d2.l focusOwner = w2.k.q(this).getFocusOwner();
            focusOwner.i(true, true, false, d.INSTANCE.c());
            focusOwner.f();
        } else if (i6 != 3 && i6 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        this.committedFocusState = null;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void x2() {
        if (y1.h.isClearFocusOnResetEnabled && W0().isFocused()) {
            w2.k.q(this).getFocusOwner().i(true, true, true, d.INSTANCE.c());
        }
    }

    public /* synthetic */ FocusTargetNode(int i6, Function2 function2, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? s.INSTANCE.a() : i6, (i7 & 2) != 0 ? null : function2, (i7 & 4) != 0 ? null : function1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FocusTargetNode(int i6, Function2<? super d2.q, ? super d2.q, Unit> function2, Function1<? super FocusTargetNode, Unit> function1) {
        this.onFocusChange = function2;
        this.onDispatchEventsCompleted = function1;
        this.focusability = i6;
    }
}
