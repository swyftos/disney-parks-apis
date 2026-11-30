package b2;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.r;
import w2.d0;
import w2.j;
import w2.j2;
import w2.k;
import w2.k2;
import w2.l2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00032\u00020\u0004:\u0001!BD\u0012!\b\u0002\u0010\t\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001bR/\u0010\t\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0014R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Lb2/d;", "Landroidx/compose/ui/Modifier$c;", "Lw2/k2;", "", "Lb2/f;", "Lkotlin/Function2;", "Le2/e;", "", "Lkotlin/ExtensionFunctionType;", "onStartTransfer", "Lkotlin/Function1;", "Lb2/b;", "onDropTargetValidate", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "w2", "()V", "Lu3/r;", "size", "u", "(J)V", "startEvent", "", "M2", "(Lb2/b;)Z", "event", "N1", "(Lb2/b;)V", "m0", "P0", "Y0", "V", "o0", "a", "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Ljava/lang/Object;", "T0", "()Ljava/lang/Object;", "traverseKey", "d", "Lb2/d;", "lastChildDragAndDropModifierNode", "e", "Lb2/f;", "thisDragAndDropTarget", "f", "J", "T2", "()J", "setSize-ozmzZPI$ui_release", "Lb2/c;", "S2", "()Lb2/c;", "dragAndDropManager", "g", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n1#1,493:1\n66#2,4:494\n66#2,4:498\n482#3,10:502\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n257#1:494,4\n313#1:498,4\n381#1:502,10\n*E\n"})
public final class d extends Modifier.c implements k2, j, f, d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final a f9924g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9925h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function2<Object, ? super e2.e, Unit> onStartTransfer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Function1<b2.b, f> onDropTargetValidate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object traverseKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private d lastChildDragAndDropModifierNode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private f thisDragAndDropTarget;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lb2/d$a;", "", "<init>", "()V", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: b2.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb2/d$a$a;", "", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        private static final class C0141a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0141a f9932a = new C0141a();

            private C0141a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lb2/d;", "currentNode", "Lw2/j2;", "a", "(Lb2/d;)Lw2/j2;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,493:1\n57#2,4:494\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n337#1:494,4\n*E\n"})
    static final class b extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2.b f9933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f9934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f9935c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(b2.b bVar, d dVar, Ref.BooleanRef booleanRef) {
            super(1);
            this.f9933a = bVar;
            this.f9934b = dVar;
            this.f9935c = booleanRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            if (!dVar.getIsAttached()) {
                return j2.SkipSubtreeAndContinueTraversal;
            }
            if (!(dVar.thisDragAndDropTarget == null)) {
                t2.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            Function1 function1 = dVar.onDropTargetValidate;
            dVar.thisDragAndDropTarget = function1 != null ? (f) function1.invoke(this.f9933a) : null;
            boolean z6 = dVar.thisDragAndDropTarget != null;
            if (z6) {
                this.f9934b.S2().a(dVar);
            }
            Ref.BooleanRef booleanRef = this.f9935c;
            booleanRef.element = booleanRef.element || z6;
            return j2.ContinueTraversal;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lb2/d;", "currentNode", "Lw2/j2;", "a", "(Lb2/d;)Lw2/j2;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2.b f9936a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b2.b bVar) {
            super(1);
            this.f9936a = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            if (!dVar.getNode().getIsAttached()) {
                return j2.SkipSubtreeAndContinueTraversal;
            }
            f fVar = dVar.thisDragAndDropTarget;
            if (fVar != null) {
                fVar.o0(this.f9936a);
            }
            dVar.thisDragAndDropTarget = null;
            dVar.lastChildDragAndDropModifierNode = null;
            return j2.ContinueTraversal;
        }
    }

    /* JADX INFO: renamed from: b2.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lw2/k2;", "T", "child", "Lw2/j2;", "a", "(Lw2/k2;)Lw2/j2;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n+ 2 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n1#1,489:1\n383#2,2:490\n*E\n"})
    public static final class C0142d extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f9937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f9938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2.b f9939c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0142d(Ref.ObjectRef objectRef, d dVar, b2.b bVar) {
            super(1);
            this.f9937a = objectRef;
            this.f9938b = dVar;
            this.f9939c = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            d dVar2 = dVar;
            if (!this.f9938b.S2().b(dVar2) || !e.d(dVar2, h.a(this.f9939c))) {
                return j2.ContinueTraversal;
            }
            this.f9937a.element = dVar;
            return j2.CancelTraversal;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        Function2 function2 = null;
        this(function2, function2, 3, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b2.c S2() {
        return k.q(this).getDragAndDropManager();
    }

    public boolean M2(b2.b startEvent) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        e.f(this, new b(startEvent, this, booleanRef));
        return booleanRef.element;
    }

    @Override // b2.f
    public void N1(b2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.N1(event);
            return;
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.N1(event);
        }
    }

    @Override // b2.f
    public void P0(b2.b event) {
        k2 k2Var;
        d dVar;
        d dVar2 = this.lastChildDragAndDropModifierNode;
        if (dVar2 == null || !e.d(dVar2, h.a(event))) {
            if (getNode().getIsAttached()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                l2.f(this, new C0142d(objectRef, this, event));
                k2Var = (k2) objectRef.element;
            } else {
                k2Var = null;
            }
            dVar = (d) k2Var;
        } else {
            dVar = dVar2;
        }
        if (dVar != null && dVar2 == null) {
            e.e(dVar, event);
            f fVar = this.thisDragAndDropTarget;
            if (fVar != null) {
                fVar.Y0(event);
            }
        } else if (dVar == null && dVar2 != null) {
            f fVar2 = this.thisDragAndDropTarget;
            if (fVar2 != null) {
                e.e(fVar2, event);
            }
            dVar2.Y0(event);
        } else if (!Intrinsics.areEqual(dVar, dVar2)) {
            if (dVar != null) {
                e.e(dVar, event);
            }
            if (dVar2 != null) {
                dVar2.Y0(event);
            }
        } else if (dVar != null) {
            dVar.P0(event);
        } else {
            f fVar3 = this.thisDragAndDropTarget;
            if (fVar3 != null) {
                fVar3.P0(event);
            }
        }
        this.lastChildDragAndDropModifierNode = dVar;
    }

    @Override // w2.k2
    /* JADX INFO: renamed from: T0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // b2.f
    public boolean V(b2.b event) {
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            return dVar.V(event);
        }
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            return fVar.V(event);
        }
        return false;
    }

    @Override // b2.f
    public void Y0(b2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.Y0(event);
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.Y0(event);
        }
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // b2.f
    public void m0(b2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.m0(event);
            return;
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.m0(event);
        }
    }

    @Override // b2.f
    public void o0(b2.b event) {
        e.f(this, new c(event));
    }

    @Override // w2.d0
    public void u(long size) {
        this.size = size;
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        this.thisDragAndDropTarget = null;
        this.lastChildDragAndDropModifierNode = null;
    }

    public /* synthetic */ d(Function2 function2, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : function2, (i6 & 2) != 0 ? null : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(Function2<Object, ? super e2.e, Unit> function2, Function1<? super b2.b, ? extends f> function1) {
        this.onStartTransfer = function2;
        this.onDropTargetValidate = function1;
        this.traverseKey = a.C0141a.f9932a;
        this.size = r.INSTANCE.a();
    }
}
