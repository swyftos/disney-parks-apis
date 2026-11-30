package a3;

import androidx.compose.ui.Modifier;
import e2.g;
import e2.l;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.c;
import u2.r;
import u3.s;
import w2.d1;
import w2.h1;
import w2.j;
import w2.j0;
import w2.k;
import w2.m;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a(\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\b\u0002\u0010\u0003\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lw2/j;", "Lkotlin/Function0;", "Le2/g;", "bounds", "", "a", "(Lw2/j;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBringIntoViewModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,75:1\n150#2:76\n278#3:77\n248#3,5:78\n91#3:83\n92#3,8:88\n450#3,5:96\n279#3:101\n455#3:102\n460#3,2:104\n462#3,8:109\n470#3,9:120\n479#3,8:132\n101#3,7:140\n281#3:147\n57#4,4:84\n247#5:103\n240#6,3:106\n243#6,3:129\n1107#7:117\n1085#7,2:118\n*S KotlinDebug\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt\n*L\n64#1:76\n64#1:77\n64#1:78,5\n64#1:83\n64#1:88,8\n64#1:96,5\n64#1:101\n64#1:102\n64#1:104,2\n64#1:109,8\n64#1:120,9\n64#1:132,8\n64#1:140,7\n64#1:147\n64#1:84,4\n64#1:103\n64#1:106,3\n64#1:129,3\n64#1:117\n64#1:118,2\n*E\n"})
public final class b {

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Le2/g;", "a", "()Le2/g;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nBringIntoViewModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewModifierNode.kt\nandroidx/compose/ui/relocation/BringIntoViewModifierNodeKt$bringIntoView$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    static final class a extends Lambda implements Function0<g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<g> f385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f386b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0<g> function0, r rVar) {
            super(0);
            this.f385a = function0;
            this.f386b = rVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            g gVar;
            Function0<g> function0 = this.f385a;
            if (function0 != null && (gVar = (g) function0.invoke()) != null) {
                return gVar;
            }
            r rVar = this.f386b;
            if (!rVar.t()) {
                rVar = null;
            }
            if (rVar != null) {
                return l.c(s.d(rVar.a()));
            }
            return null;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Object a(j jVar, Function0<g> function0, Continuation<? super Unit> continuation) throws KotlinNothingValueException {
        Object obj;
        r rVarN;
        Object objS1;
        d1 nodes;
        if (!jVar.getNode().getIsAttached()) {
            return Unit.INSTANCE;
        }
        int iA = h1.a(524288);
        if (!jVar.getNode().getIsAttached()) {
            t2.a.b("visitAncestors called on an unattached node");
        }
        Modifier.c parent = jVar.getNode().getParent();
        j0 j0VarP = k.p(jVar);
        loop0: while (true) {
            obj = null;
            if (j0VarP == null) {
                break;
            }
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        Modifier.c cVarI = parent;
                        c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof a3.a) {
                                obj = cVarI;
                                break loop0;
                            }
                            if ((cVarI.getKindSet() & iA) != 0 && (cVarI instanceof m)) {
                                int i6 = 0;
                                for (Modifier.c delegate = ((m) cVarI).getDelegate(); delegate != null; delegate = delegate.getChild()) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVarI = delegate;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new c(new Modifier.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                Boxing.boxBoolean(cVar.c(cVarI));
                                                cVarI = null;
                                            }
                                            Boxing.boxBoolean(cVar.c(delegate));
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            cVarI = k.i(cVar);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        a3.a aVar = (a3.a) obj;
        return (aVar != null && (objS1 = aVar.s1((rVarN = k.n(jVar)), new a(function0, rVarN), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objS1 : Unit.INSTANCE;
    }

    public static /* synthetic */ Object b(j jVar, Function0 function0, Continuation continuation, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            function0 = null;
        }
        return a(jVar, function0, continuation);
    }
}
