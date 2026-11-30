package q2;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.g1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.DpTouchBoundsExpansion;
import w2.h2;
import w2.j2;
import w2.k2;
import w2.l2;
import w2.x1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u000fJ'\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u000fJ\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u000fJ\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H&¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b&\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00058\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010'R*\u0010\b\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00105R\u0016\u0010?\u001a\u0004\u0018\u00010<8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lq2/g;", "Landroidx/compose/ui/Modifier$c;", "Lw2/k2;", "Lw2/x1;", "Lw2/h;", "Lq2/v;", "icon", "", "overrideDescendants", "Lw2/s;", "dpTouchBoundsExpansion", "<init>", "(Lq2/v;ZLw2/s;)V", "", "X2", "()V", "Y2", "N2", "R2", "S2", "()Lq2/g;", "Q2", "T2", "P2", "Lq2/o;", "pointerEvent", "Lq2/q;", "pass", "Lu3/r;", "bounds", "U1", "(Lq2/o;Lq2/q;J)V", "w0", "w2", "Lq2/o0;", "pointerType", "W2", "(I)Z", "O2", "(Lq2/v;)V", "a", "Lw2/s;", "getDpTouchBoundsExpansion", "()Lw2/s;", "Z2", "(Lw2/s;)V", "value", "b", "Lq2/v;", "getIcon", "()Lq2/v;", "a3", "c", "Z", "U2", "()Z", "b3", "(Z)V", "d", "cursorInBoundsOfNode", "Lq2/x;", "V2", "()Lq2/x;", "pointerIconService", "Lw2/h2;", "n0", "()J", "touchBoundsExpansion", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPointerIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerIcon.kt\nandroidx/compose/ui/input/pointer/HoverIconModifierNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,422:1\n103#2:423\n35#2,5:424\n104#2:429\n1#3:430\n*S KotlinDebug\n*F\n+ 1 PointerIcon.kt\nandroidx/compose/ui/input/pointer/HoverIconModifierNode\n*L\n253#1:423\n253#1:424,5\n253#1:429\n*E\n"})
public abstract class g extends Modifier.c implements k2, x1, w2.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private DpTouchBoundsExpansion dpTouchBoundsExpansion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private v icon;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean overrideDescendants;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean cursorInBoundsOfNode;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lq2/g;", "it", "", "a", "(Lq2/g;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<g, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f20986a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f20986a = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(g gVar) {
            if (this.f20986a.element == null && gVar.cursorInBoundsOfNode) {
                this.f20986a.element = gVar;
            } else if (this.f20986a.element != null && gVar.getOverrideDescendants() && gVar.cursorInBoundsOfNode) {
                this.f20986a.element = gVar;
            }
            return Boolean.TRUE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lq2/g;", "it", "Lw2/j2;", "a", "(Lq2/g;)Lw2/j2;"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<g, j2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f20987a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.BooleanRef booleanRef) {
            super(1);
            this.f20987a = booleanRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(g gVar) {
            if (!gVar.cursorInBoundsOfNode) {
                return j2.ContinueTraversal;
            }
            this.f20987a.element = false;
            return j2.CancelTraversal;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lq2/g;", "it", "Lw2/j2;", "a", "(Lq2/g;)Lw2/j2;"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<g, j2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f20988a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f20988a = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j2 invoke(g gVar) {
            j2 j2Var = j2.ContinueTraversal;
            if (gVar.cursorInBoundsOfNode) {
                this.f20988a.element = gVar;
                if (gVar.getOverrideDescendants()) {
                    return j2.SkipSubtreeAndContinueTraversal;
                }
            }
            return j2Var;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lq2/g;", "it", "", "a", "(Lq2/g;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<g, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<g> f20989a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef<g> objectRef) {
            super(1);
            this.f20989a = objectRef;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(g gVar) {
            if (gVar.getOverrideDescendants() && gVar.cursorInBoundsOfNode) {
                this.f20989a.element = gVar;
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ g(v vVar, boolean z6, DpTouchBoundsExpansion dpTouchBoundsExpansion, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVar, (i6 & 2) != 0 ? false : z6, (i6 & 4) != 0 ? null : dpTouchBoundsExpansion);
    }

    private final void N2() {
        v vVar;
        g gVarT2 = T2();
        if (gVarT2 == null || (vVar = gVarT2.icon) == null) {
            vVar = this.icon;
        }
        O2(vVar);
    }

    private final void P2() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l2.d(this, new a(objectRef));
        g gVar = (g) objectRef.element;
        if (gVar != null) {
            gVar.N2();
        } else {
            O2(null);
        }
    }

    private final void Q2() {
        g gVarS2;
        if (this.cursorInBoundsOfNode) {
            if (!this.overrideDescendants && (gVarS2 = S2()) != null) {
                this = gVarS2;
            }
            this.N2();
        }
    }

    private final void R2() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        if (!this.overrideDescendants) {
            l2.f(this, new b(booleanRef));
        }
        if (booleanRef.element) {
            N2();
        }
    }

    private final g S2() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l2.f(this, new c(objectRef));
        return (g) objectRef.element;
    }

    private final g T2() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        l2.d(this, new d(objectRef));
        return (g) objectRef.element;
    }

    private final void X2() {
        this.cursorInBoundsOfNode = true;
        R2();
    }

    private final void Y2() {
        if (this.cursorInBoundsOfNode) {
            this.cursorInBoundsOfNode = false;
            if (getIsAttached()) {
                P2();
            }
        }
    }

    public abstract void O2(v icon);

    @Override // w2.x1
    public void U1(o pointerEvent, q pass, long bounds) {
        if (pass == q.Main) {
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (W2(listC.get(i6).getType())) {
                    int type = pointerEvent.getType();
                    s.Companion companion = s.INSTANCE;
                    if (s.i(type, companion.a())) {
                        X2();
                        return;
                    } else {
                        if (s.i(pointerEvent.getType(), companion.b())) {
                            Y2();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: U2, reason: from getter */
    public final boolean getOverrideDescendants() {
        return this.overrideDescendants;
    }

    protected final x V2() {
        return (x) w2.i.a(this, g1.m());
    }

    public abstract boolean W2(int pointerType);

    public final void Z2(DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        this.dpTouchBoundsExpansion = dpTouchBoundsExpansion;
    }

    public final void a3(v vVar) {
        if (Intrinsics.areEqual(this.icon, vVar)) {
            return;
        }
        this.icon = vVar;
        if (this.cursorInBoundsOfNode) {
            R2();
        }
    }

    public final void b3(boolean z6) {
        if (this.overrideDescendants != z6) {
            this.overrideDescendants = z6;
            if (z6) {
                if (this.cursorInBoundsOfNode) {
                    N2();
                }
            } else if (this.cursorInBoundsOfNode) {
                Q2();
            }
        }
    }

    @Override // w2.x1
    public long n0() {
        DpTouchBoundsExpansion dpTouchBoundsExpansion = this.dpTouchBoundsExpansion;
        return dpTouchBoundsExpansion != null ? dpTouchBoundsExpansion.a(w2.k.l(this)) : h2.INSTANCE.b();
    }

    @Override // w2.x1
    public void w0() {
        Y2();
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        Y2();
        super.w2();
    }

    public g(v vVar, boolean z6, DpTouchBoundsExpansion dpTouchBoundsExpansion) {
        this.dpTouchBoundsExpansion = dpTouchBoundsExpansion;
        this.icon = vVar;
        this.overrideDescendants = z6;
    }
}
