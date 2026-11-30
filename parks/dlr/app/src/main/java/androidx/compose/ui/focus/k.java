package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.h1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0010B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\f\u0010\rR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/focus/k;", "", "<init>", "()V", "Landroidx/compose/ui/focus/d;", "focusDirection", "", "f", "(I)Z", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusTargetNode;", "onFound", "d", "(Lkotlin/jvm/functions/Function1;)Z", "Lp1/c;", "Lg2/p;", "a", "Lp1/c;", "e", "()Lp1/c;", "focusRequesterNodes", "b", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFocusRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 8 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,284:1\n266#1:288\n267#1,2:290\n269#1,5:293\n274#1:303\n275#1,5:339\n280#1:385\n281#1:389\n1107#2:285\n1085#2,2:286\n1107#2:316\n1085#2,2:317\n1107#2:445\n1085#2,2:446\n1#3:289\n1#3:426\n516#4:292\n424#4,5:298\n519#4:322\n44#4:324\n429#4,3:386\n516#4:390\n424#4,8:391\n516#4:399\n424#4,8:400\n516#4:408\n424#4,8:409\n516#4:417\n424#4,8:418\n516#4:427\n424#4,5:428\n519#4:451\n44#4:453\n429#4,3:509\n118#5:304\n118#5:433\n284#6,5:305\n149#6:310\n150#6:315\n151#6,3:319\n154#6:323\n155#6,9:325\n450#6,5:334\n455#6:344\n460#6,2:346\n462#6,17:351\n479#6,8:371\n164#6,6:379\n284#6,5:434\n149#6:439\n150#6:444\n151#6,3:448\n154#6:452\n155#6,9:454\n450#6,6:463\n460#6,2:470\n462#6,17:475\n479#6,8:495\n164#6,6:503\n57#7,4:311\n57#7,4:440\n247#8:345\n247#8:469\n240#9,3:348\n243#9,3:368\n240#9,3:472\n243#9,3:492\n*S KotlinDebug\n*F\n+ 1 FocusRequester.kt\nandroidx/compose/ui/focus/FocusRequester\n*L\n88#1:288\n88#1:290,2\n88#1:293,5\n88#1:303\n88#1:339,5\n88#1:385\n88#1:389\n54#1:285\n54#1:286,2\n88#1:316\n88#1:317,2\n274#1:445\n274#1:446,2\n88#1:289\n88#1:292\n88#1:298,5\n88#1:322\n88#1:324\n88#1:386,3\n112#1:390\n116#1:391,8\n138#1:399\n142#1:400,8\n160#1:408\n164#1:409,8\n178#1:417\n183#1:418,8\n268#1:427\n273#1:428,5\n274#1:451\n274#1:453\n273#1:509,3\n88#1:304\n274#1:433\n88#1:305,5\n88#1:310\n88#1:315\n88#1:319,3\n88#1:323\n88#1:325,9\n88#1:334,5\n88#1:344\n88#1:346,2\n88#1:351,17\n88#1:371,8\n88#1:379,6\n274#1:434,5\n274#1:439\n274#1:444\n274#1:448,3\n274#1:452\n274#1:454,9\n274#1:463,6\n274#1:470,2\n274#1:475,17\n274#1:495,8\n274#1:503,6\n88#1:311,4\n274#1:440,4\n88#1:345\n274#1:469\n88#1:348,3\n88#1:368,3\n274#1:472,3\n274#1:492,3\n*E\n"})
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final k f5019c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final k f5020d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final k f5021e = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p1.c<g2.p> focusRequesterNodes = new p1.c<>(new g2.p[16], 0);

    /* JADX INFO: renamed from: androidx.compose.ui.focus.k$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/focus/k$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/k;", "Default", "Landroidx/compose/ui/focus/k;", "b", "()Landroidx/compose/ui/focus/k;", "Cancel", "a", "Redirect", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final k a() {
            return k.f5020d;
        }

        @NotNull
        public final k b() {
            return k.f5019c;
        }

        @NotNull
        public final k c() {
            return k.f5021e;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/focus/FocusTargetNode;", "it", "", "a", "(Landroidx/compose/ui/focus/FocusTargetNode;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<FocusTargetNode, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ int f5023l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i6) {
            super(1);
            this.f5023l = i6;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FocusTargetNode focusTargetNode) {
            return Boolean.valueOf(focusTargetNode.R0(this.f5023l));
        }
    }

    public static /* synthetic */ boolean g(k kVar, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = d.INSTANCE.b();
        }
        return kVar.f(i6);
    }

    public final boolean d(@NotNull Function1<? super FocusTargetNode, Boolean> onFound) {
        Companion companion = INSTANCE;
        if (this == companion.b()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this == companion.a()) {
            throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
        }
        if (this.focusRequesterNodes.getSize() == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return false;
        }
        p1.c<g2.p> cVar = this.focusRequesterNodes;
        g2.p[] pVarArr = cVar.content;
        int size = cVar.getSize();
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            g2.p pVar = pVarArr[i6];
            int iA = h1.a(1024);
            if (!pVar.getNode().getIsAttached()) {
                w2.a.b("visitChildren called on an unattached node");
            }
            p1.c cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
            androidx.compose.ui.e.c child = pVar.getNode().getChild();
            if (child == null) {
                z2.k.c(cVar2, pVar.getNode(), false);
            } else {
                cVar2.d(child);
            }
            while (cVar2.getSize() != 0) {
                androidx.compose.ui.e.c cVarI = (androidx.compose.ui.e.c) cVar2.u(cVar2.getSize() - 1);
                if ((cVarI.getAggregateChildKindSet() & iA) == 0) {
                    z2.k.c(cVar2, cVarI, false);
                } else {
                    while (cVarI != null) {
                        if ((cVarI.getKindSet() & iA) != 0) {
                            p1.c cVar3 = null;
                            while (cVarI != null) {
                                if (cVarI instanceof FocusTargetNode) {
                                    FocusTargetNode focusTargetNode = (FocusTargetNode) cVarI;
                                    if (focusTargetNode.R2().i() ? ((Boolean) onFound.invoke(focusTargetNode)).booleanValue() : v.k(focusTargetNode, d.INSTANCE.b(), onFound)) {
                                        z5 = true;
                                        break;
                                    }
                                } else if (((cVarI.getKindSet() & iA) != 0) && (cVarI instanceof z2.m)) {
                                    int i7 = 0;
                                    for (androidx.compose.ui.e.c cVarN2 = ((z2.m) cVarI).getDelegate(); cVarN2 != null; cVarN2 = cVarN2.getChild()) {
                                        if ((cVarN2.getKindSet() & iA) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                cVarI = cVarN2;
                                            } else {
                                                if (cVar3 == null) {
                                                    cVar3 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar3.d(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar3.d(cVarN2);
                                            }
                                        }
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                cVarI = z2.k.i(cVar3);
                            }
                            break;
                        }
                        cVarI = cVarI.getChild();
                    }
                }
            }
        }
        return z5;
    }

    @NotNull
    public final p1.c<g2.p> e() {
        return this.focusRequesterNodes;
    }

    public final boolean f(int focusDirection) {
        return d(new b(focusDirection));
    }
}
