package e2;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.r;
import z2.d0;
import z2.j;
import z2.j2;
import z2.k;
import z2.k2;
import z2.l2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 92\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00032\u00020\u0004:\u0001!BD\u0012!\b\u0002\u0010\t\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\u001bR/\u0010\t\u001a\u001b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u0010\u0012\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u0010\u0014R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:"}, d2 = {"Le2/d;", "Landroidx/compose/ui/e$c;", "Lz2/k2;", "", "Le2/f;", "Lkotlin/Function2;", "Lh2/e;", "", "Lkotlin/ExtensionFunctionType;", "onStartTransfer", "Lkotlin/Function1;", "Le2/b;", "onDropTargetValidate", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "w2", "()V", "Lx3/r;", "size", "t", "(J)V", "startEvent", "", "M2", "(Le2/b;)Z", NotificationCompat.CATEGORY_EVENT, "V1", "(Le2/b;)V", "t1", "A0", "N", "x0", "N0", "a", "Lkotlin/jvm/functions/Function2;", "b", "Lkotlin/jvm/functions/Function1;", "c", "Ljava/lang/Object;", "V0", "()Ljava/lang/Object;", "traverseKey", "d", "Le2/d;", "lastChildDragAndDropModifierNode", "e", "Le2/f;", "thisDragAndDropTarget", "f", "J", "T2", "()J", "setSize-ozmzZPI$ui_release", "Le2/c;", "S2", "()Le2/c;", "dragAndDropManager", "g", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n1#1,493:1\n66#2,4:494\n66#2,4:498\n482#3,10:502\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n257#1:494,4\n313#1:498,4\n381#1:502,10\n*E\n"})
public final class d extends androidx.compose.ui.e.c implements k2, j, f, d0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final a f10911g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10912h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function2<Object, ? super h2.e, Unit> onStartTransfer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Function1<e2.b, f> onDropTargetValidate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Object traverseKey;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private d lastChildDragAndDropModifierNode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private f thisDragAndDropTarget;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long size;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Le2/d$a;", "", "<init>", "()V", "a", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: e2.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Le2/d$a$a;", "", "<init>", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        private static final class C0145a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0145a f10919a = new C0145a();

            private C0145a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le2/d;", "currentNode", "Lz2/j2;", "a", "(Le2/d;)Lz2/j2;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,493:1\n57#2,4:494\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n337#1:494,4\n*E\n"})
    static final class b extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e2.b f10920l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ d f10921p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f10922q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e2.b bVar, d dVar, Ref.BooleanRef booleanRef) {
            super(1);
            this.f10920l = bVar;
            this.f10921p = dVar;
            this.f10922q = booleanRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            if (!dVar.getIsAttached()) {
                return j2.SkipSubtreeAndContinueTraversal;
            }
            if (!(dVar.thisDragAndDropTarget == null)) {
                w2.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            Function1 function1 = dVar.onDropTargetValidate;
            dVar.thisDragAndDropTarget = function1 != null ? (f) function1.invoke(this.f10920l) : null;
            boolean z5 = dVar.thisDragAndDropTarget != null;
            if (z5) {
                this.f10921p.S2().b(dVar);
            }
            Ref.BooleanRef booleanRef = this.f10922q;
            booleanRef.element = booleanRef.element || z5;
            return j2.ContinueTraversal;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Le2/d;", "currentNode", "Lz2/j2;", "a", "(Le2/d;)Lz2/j2;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ e2.b f10923l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e2.b bVar) {
            super(1);
            this.f10923l = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            if (!dVar.getNode().getIsAttached()) {
                return j2.SkipSubtreeAndContinueTraversal;
            }
            f fVar = dVar.thisDragAndDropTarget;
            if (fVar != null) {
                fVar.N0(this.f10923l);
            }
            dVar.thisDragAndDropTarget = null;
            dVar.lastChildDragAndDropModifierNode = null;
            return j2.ContinueTraversal;
        }
    }

    /* JADX INFO: renamed from: e2.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/k2;", "T", "child", "Lz2/j2;", "a", "(Lz2/k2;)Lz2/j2;"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n+ 2 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n1#1,489:1\n383#2,2:490\n*E\n"})
    public static final class C0146d extends Lambda implements Function1<d, j2> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f10924l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ d f10925p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e2.b f10926q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0146d(Ref.ObjectRef objectRef, d dVar, e2.b bVar) {
            super(1);
            this.f10924l = objectRef;
            this.f10925p = dVar;
            this.f10926q = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(d dVar) {
            d dVar2 = dVar;
            if (!this.f10925p.S2().a(dVar2) || !e.d(dVar2, h.a(this.f10926q))) {
                return j2.ContinueTraversal;
            }
            this.f10924l.element = dVar;
            return j2.CancelTraversal;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        Function2 function2 = null;
        this(function2, function2, 3, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e2.c S2() {
        return k.q(this).getDragAndDropManager();
    }

    @Override // e2.f
    public void A0(@NotNull e2.b event) {
        k2 k2Var;
        d dVar;
        d dVar2 = this.lastChildDragAndDropModifierNode;
        if (dVar2 == null || !e.d(dVar2, h.a(event))) {
            if (getNode().getIsAttached()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                l2.f(this, new C0146d(objectRef, this, event));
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
                fVar.N(event);
            }
        } else if (dVar == null && dVar2 != null) {
            f fVar2 = this.thisDragAndDropTarget;
            if (fVar2 != null) {
                e.e(fVar2, event);
            }
            dVar2.N(event);
        } else if (!Intrinsics.areEqual(dVar, dVar2)) {
            if (dVar != null) {
                e.e(dVar, event);
            }
            if (dVar2 != null) {
                dVar2.N(event);
            }
        } else if (dVar != null) {
            dVar.A0(event);
        } else {
            f fVar3 = this.thisDragAndDropTarget;
            if (fVar3 != null) {
                fVar3.A0(event);
            }
        }
        this.lastChildDragAndDropModifierNode = dVar;
    }

    public boolean M2(@NotNull e2.b startEvent) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        e.f(this, new b(startEvent, this, booleanRef));
        return booleanRef.element;
    }

    @Override // e2.f
    public void N(@NotNull e2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.N(event);
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.N(event);
        }
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // e2.f
    public void N0(@NotNull e2.b event) {
        e.f(this, new c(event));
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // z2.k2
    @NotNull
    /* JADX INFO: renamed from: V0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // e2.f
    public void V1(@NotNull e2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.V1(event);
            return;
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.V1(event);
        }
    }

    @Override // z2.d0
    public void t(long size) {
        this.size = size;
    }

    @Override // e2.f
    public void t1(@NotNull e2.b event) {
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            fVar.t1(event);
            return;
        }
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            dVar.t1(event);
        }
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.thisDragAndDropTarget = null;
        this.lastChildDragAndDropModifierNode = null;
    }

    @Override // e2.f
    public boolean x0(@NotNull e2.b event) {
        d dVar = this.lastChildDragAndDropModifierNode;
        if (dVar != null) {
            return dVar.x0(event);
        }
        f fVar = this.thisDragAndDropTarget;
        if (fVar != null) {
            return fVar.x0(event);
        }
        return false;
    }

    public /* synthetic */ d(Function2 function2, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : function2, (i6 & 2) != 0 ? null : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@Nullable Function2<Object, ? super h2.e, Unit> function2, @Nullable Function1<? super e2.b, ? extends f> function1) {
        this.onStartTransfer = function2;
        this.onDropTargetValidate = function1;
        this.traverseKey = a.C0145a.f10919a;
        this.size = r.INSTANCE.a();
    }
}
