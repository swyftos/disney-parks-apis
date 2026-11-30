package z2;

import java.util.HashSet;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00142\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\"\u0010\u0016J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0016J#\u0010,\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J#\u00101\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J#\u00104\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b4\u00102J#\u00105\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b5\u00102J#\u00106\u001a\u00020/*\u00020-2\u0006\u0010&\u001a\u00020.2\u0006\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00102J\u0013\u00108\u001a\u00020\u0014*\u000207H\u0016¢\u0006\u0004\b8\u00109J\u0013\u0010;\u001a\u00020\u0014*\u00020:H\u0016¢\u0006\u0004\b;\u0010<J'\u0010C\u001a\u00020\u00142\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010\u0016J\u000f\u0010F\u001a\u00020\u0014H\u0016¢\u0006\u0004\bF\u0010\u0016J\u000f\u0010G\u001a\u00020\u0017H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0017H\u0016¢\u0006\u0004\bI\u0010HJ\u001f\u0010M\u001a\u0004\u0018\u00010K*\u00020J2\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020\u00142\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\u00142\u0006\u0010S\u001a\u00020AH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u00142\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bV\u0010RJ\u0017\u0010Y\u001a\u00020\u00142\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\b`\u0010aR*\u0010\u0011\u001a\u00020\u00102\u0006\u0010b\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010\u0013R\u0016\u0010j\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR:\u0010x\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030p0oj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030p`q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0018\u0010{\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010~\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0016\u0010S\u001a\u00030\u0083\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bh\u0010\u0084\u0001R\u0017\u0010\u0087\u0001\u001a\u00030\u0085\u00018VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bi\u0010\u0086\u0001R(\u0010\u008b\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0088\u0001*\b\u0012\u0004\u0012\u00028\u00000p8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008d\u0001\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010H¨\u0006\u008e\u0001"}, d2 = {"Lz2/c;", "Lz2/e0;", "Lz2/t;", "Lz2/c2;", "Lz2/x1;", "Ly2/h;", "Ly2/k;", "Lz2/u1;", "Lz2/d0;", "Lz2/v;", "Lg2/e;", "Lg2/m;", "Lg2/p;", "Lz2/s1;", "Lf2/b;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/e$b;", "element", "<init>", "(Landroidx/compose/ui/e$b;)V", "", "S2", "()V", "", "duringAttach", "P2", "(Z)V", "T2", "Ly2/j;", "V2", "(Ly2/j;)V", "v2", "w2", "u0", "Q2", "U2", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Lj2/c;", "q", "(Lj2/c;)V", "Lg3/g0;", "C0", "(Lg3/g0;)V", "Lt2/o;", "pointerEvent", "Lt2/q;", "pass", "Lx3/r;", "bounds", "d1", "(Lt2/o;Lt2/q;J)V", "E", "t0", "b2", "()Z", "W", "Lx3/d;", "", "parentData", "v", "(Lx3/d;Ljava/lang/Object;)Ljava/lang/Object;", "Lx2/r;", "coordinates", "x", "(Lx2/r;)V", "size", "t", "(J)V", "g", "Lg2/q;", "focusState", "H", "(Lg2/q;)V", "Landroidx/compose/ui/focus/i;", "focusProperties", "I1", "(Landroidx/compose/ui/focus/i;)V", "", "toString", "()Ljava/lang/String;", "value", "a", "Landroidx/compose/ui/e$b;", "N2", "()Landroidx/compose/ui/e$b;", "R2", "b", "Z", "invalidateCache", "Ly2/a;", "c", "Ly2/a;", "_providedValues", "Ljava/util/HashSet;", "Ly2/c;", "Lkotlin/collections/HashSet;", "d", "Ljava/util/HashSet;", "O2", "()Ljava/util/HashSet;", "setReadValues", "(Ljava/util/HashSet;)V", "readValues", "e", "Lx2/r;", "lastOnPlacedCoordinates", "getDensity", "()Lx3/d;", "density", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "Lh2/k;", "()J", "Ly2/g;", "()Ly2/g;", "providedValues", "T", "j", "(Ly2/c;)Ljava/lang/Object;", "current", "p0", "isValidOwnerScope", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 8 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,436:1\n57#2,4:437\n57#2,4:447\n57#2,4:475\n57#2,4:538\n57#2,4:542\n98#3:441\n90#3:443\n98#3:451\n86#3:453\n82#3:455\n106#3:457\n110#3:459\n94#3:463\n90#3:465\n106#3:467\n98#3:468\n247#4:442\n247#4:444\n247#4:452\n247#4:454\n247#4:456\n247#4:458\n247#4:460\n247#4:464\n247#4:466\n247#4:493\n648#5,2:445\n643#5,2:461\n248#6,5:469\n91#6:474\n92#6,8:479\n450#6,6:487\n460#6,2:494\n462#6,8:499\n470#6,9:510\n479#6,8:522\n101#6,7:530\n240#7,3:496\n243#7,3:519\n1107#8:507\n1085#8,2:508\n1#9:537\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n*L\n113#1:437,4\n132#1:447,4\n259#1:475,4\n402#1:538,4\n410#1:542,4\n115#1:441\n123#1:443\n134#1:451\n142#1:453\n150#1:455\n166#1:457\n192#1:459\n205#1:463\n210#1:465\n224#1:467\n259#1:468\n115#1:442\n123#1:444\n134#1:452\n142#1:454\n150#1:456\n166#1:458\n192#1:460\n205#1:464\n210#1:466\n259#1:493\n127#1:445,2\n203#1:461,2\n259#1:469,5\n259#1:474\n259#1:479,8\n259#1:487,6\n259#1:494,2\n259#1:499,8\n259#1:510,9\n259#1:522,8\n259#1:530,7\n259#1:496,3\n259#1:519,3\n259#1:507\n259#1:508,2\n*E\n"})
public final class c extends androidx.compose.ui.e.c implements e0, t, c2, x1, y2.h, y2.k, u1, d0, v, g2.e, g2.m, g2.p, s1, f2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private androidx.compose.ui.e.b element;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean invalidateCache;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private y2.a _providedValues;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private HashSet<y2.c<?>> readValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x2.r lastOnPlacedCoordinates;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m75invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m75invoke() {
            c.this.U2();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z2/c$b", "Lz2/r1$b;", "", "q", "()V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,436:1\n106#2:437\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n*L\n184#1:437\n*E\n"})
    public static final class b implements r1.b {
        b() {
        }

        @Override // z2.r1.b
        public void q() {
            if (c.this.lastOnPlacedCoordinates == null) {
                c cVar = c.this;
                cVar.g(k.k(cVar, h1.a(128)));
            }
        }
    }

    /* JADX INFO: renamed from: z2.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C0292c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e.b f23260l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ c f23261p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0292c(androidx.compose.ui.e.b bVar, c cVar) {
            super(0);
            this.f23260l = bVar;
            this.f23261p = cVar;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m76invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m76invoke() {
            ((f2.g) this.f23260l).i(this.f23261p);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m77invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m77invoke() {
            androidx.compose.ui.e.b element = c.this.getElement();
            Intrinsics.checkNotNull(element, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((y2.d) element).o(c.this);
        }
    }

    public c(@NotNull androidx.compose.ui.e.b bVar) {
        G2(i1.f(bVar));
        this.element = bVar;
        this.invalidateCache = true;
        this.readValues = new HashSet<>();
    }

    private final void P2(boolean duringAttach) {
        if (!getIsAttached()) {
            w2.a.b("initializeModifier called on unattached node");
        }
        androidx.compose.ui.e.b bVar = this.element;
        if ((h1.a(32) & getKindSet()) != 0) {
            if (bVar instanceof y2.d) {
                K2(new a());
            }
            if (bVar instanceof y2.j) {
                V2((y2.j) bVar);
            }
        }
        if ((h1.a(4) & getKindSet()) != 0) {
            if (bVar instanceof f2.g) {
                this.invalidateCache = true;
            }
            if (!duringAttach) {
                h0.a(this);
            }
        }
        if ((h1.a(2) & getKindSet()) != 0) {
            if (z2.d.e(this)) {
                f1 coordinator = getCoordinator();
                Intrinsics.checkNotNull(coordinator);
                ((f0) coordinator).X3(this);
                coordinator.l3();
            }
            if (!duringAttach) {
                h0.a(this);
                k.p(this).Q0();
            }
        }
        if (bVar instanceof x2.s0) {
            ((x2.s0) bVar).h(k.p(this));
        }
        if ((h1.a(128) & getKindSet()) != 0) {
            if ((bVar instanceof x2.n0) && z2.d.e(this)) {
                k.p(this).Q0();
            }
            if (bVar instanceof x2.m0) {
                this.lastOnPlacedCoordinates = null;
                if (z2.d.e(this)) {
                    k.q(this).F(new b());
                }
            }
        }
        if ((h1.a(256) & getKindSet()) != 0 && (bVar instanceof x2.l0) && z2.d.e(this)) {
            k.p(this).Q0();
        }
        if (bVar instanceof g2.o) {
            ((g2.o) bVar).b().e().d(this);
        }
        if ((h1.a(16) & getKindSet()) != 0 && (bVar instanceof t2.h0)) {
            ((t2.h0) bVar).getPointerInputFilter().f(getCoordinator());
        }
        if ((h1.a(8) & getKindSet()) != 0) {
            k.q(this).J();
        }
    }

    private final void S2() {
        if (!getIsAttached()) {
            w2.a.b("unInitializeModifier called on unattached node");
        }
        androidx.compose.ui.e.b bVar = this.element;
        if ((h1.a(32) & getKindSet()) != 0) {
            if (bVar instanceof y2.j) {
                k.q(this).getModifierLocalManager().d(this, ((y2.j) bVar).getKey());
            }
            if (bVar instanceof y2.d) {
                ((y2.d) bVar).o(z2.d.f23272a);
            }
        }
        if ((h1.a(8) & getKindSet()) != 0) {
            k.q(this).J();
        }
        if (bVar instanceof g2.o) {
            ((g2.o) bVar).b().e().s(this);
        }
    }

    private final void T2() {
        androidx.compose.ui.e.b bVar = this.element;
        if (bVar instanceof f2.g) {
            k.q(this).getSnapshotObserver().i(this, z2.d.f23273b, new C0292c(bVar, this));
        }
        this.invalidateCache = false;
    }

    private final void V2(y2.j<?> element) {
        y2.a aVar = this._providedValues;
        if (aVar != null && aVar.a(element.getKey())) {
            aVar.c(element);
            k.q(this).getModifierLocalManager().f(this, element.getKey());
        } else {
            this._providedValues = new y2.a(element);
            if (z2.d.e(this)) {
                k.q(this).getModifierLocalManager().a(this, element.getKey());
            }
        }
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        p002g3.o oVarD = ((p002g3.t) bVar).d();
        Intrinsics.checkNotNull(g0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((p002g3.o) g0Var).e(oVarD);
    }

    @Override // z2.j, z2.x1
    public void E() {
        if (this.element instanceof t2.h0) {
            t0();
        }
    }

    @Override // g2.e
    public void H(@NotNull g2.q focusState) {
        androidx.compose.ui.e.b bVar = this.element;
        if (!(bVar instanceof g2.d)) {
            w2.a.b("onFocusEvent called on wrong node");
        }
        ((g2.d) bVar).H(focusState);
    }

    @Override // g2.m
    public void I1(@NotNull androidx.compose.ui.focus.i focusProperties) {
        androidx.compose.ui.e.b bVar = this.element;
        if (!(bVar instanceof g2.k)) {
            w2.a.b("applyFocusProperties called on wrong node");
        }
        ((g2.k) bVar).p(new g2.j(focusProperties));
    }

    @NotNull
    /* JADX INFO: renamed from: N2, reason: from getter */
    public final androidx.compose.ui.e.b getElement() {
        return this.element;
    }

    @NotNull
    public final HashSet<y2.c<?>> O2() {
        return this.readValues;
    }

    public final void Q2() {
        this.invalidateCache = true;
        u.a(this);
    }

    public final void R2(@NotNull androidx.compose.ui.e.b bVar) {
        if (getIsAttached()) {
            S2();
        }
        this.element = bVar;
        G2(i1.f(bVar));
        if (getIsAttached()) {
            P2(false);
        }
    }

    public final void U2() {
        if (getIsAttached()) {
            this.readValues.clear();
            k.q(this).getSnapshotObserver().i(this, z2.d.f23274c, new d());
        }
    }

    @Override // z2.x1
    public boolean W() {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((t2.h0) bVar).getPointerInputFilter().a();
    }

    @Override // y2.h
    @NotNull
    public y2.g Z() {
        y2.a aVar = this._providedValues;
        return aVar != null ? aVar : y2.i.a();
    }

    @Override // f2.b
    public long b() {
        return x3.s.d(k.k(this, h1.a(128)).a());
    }

    @Override // z2.x1
    public boolean b2() {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((t2.h0) bVar).getPointerInputFilter().c();
    }

    @Override // z2.x1
    public void d1(@NotNull t2.o pointerEvent, @NotNull t2.q pass, long bounds) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((t2.h0) bVar).getPointerInputFilter().e(pointerEvent, pass, bounds);
    }

    @Override // z2.d0
    public void g(@NotNull x2.r coordinates) {
        this.lastOnPlacedCoordinates = coordinates;
        androidx.compose.ui.e.b bVar = this.element;
        if (bVar instanceof x2.m0) {
            ((x2.m0) bVar).g(coordinates);
        }
    }

    @Override // f2.b
    @NotNull
    public x3.d getDensity() {
        return k.p(this).getDensity();
    }

    @Override // f2.b
    @NotNull
    public x3.t getLayoutDirection() {
        return k.p(this).getLayoutDirection();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.e$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [p1.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [p1.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // y2.h, y2.k
    public <T> T j(@NotNull y2.c<T> cVar) throws KotlinNothingValueException {
        d1 nodes;
        this.readValues.add(cVar);
        int iA = h1.a(32);
        if (!getNode().getIsAttached()) {
            w2.a.b("visitAncestors called on an unattached node");
        }
        androidx.compose.ui.e.c parent = getNode().getParent();
        j0 j0VarP = k.p(this);
        while (j0VarP != null) {
            if ((j0VarP.getNodes().getHead().getAggregateChildKindSet() & iA) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iA) != 0) {
                        ?? I = parent;
                        ?? cVar2 = 0;
                        while (I != 0) {
                            if (I instanceof y2.h) {
                                y2.h hVar = (y2.h) I;
                                if (hVar.Z().a(cVar)) {
                                    return (T) hVar.Z().b(cVar);
                                }
                            } else if ((I.getKindSet() & iA) != 0 && (I instanceof m)) {
                                androidx.compose.ui.e.c delegate = ((m) I).getDelegate();
                                int i6 = 0;
                                I = I;
                                cVar2 = cVar2;
                                while (delegate != null) {
                                    if ((delegate.getKindSet() & iA) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            cVar2 = cVar2;
                                            I = delegate;
                                        } else {
                                            if (cVar2 == 0) {
                                                cVar2 = new p1.c(new androidx.compose.ui.e.c[16], 0);
                                            }
                                            if (I != 0) {
                                                cVar2.d(I);
                                                I = 0;
                                            }
                                            cVar2.d(delegate);
                                        }
                                    }
                                    delegate = delegate.getChild();
                                    I = I;
                                    cVar2 = cVar2;
                                }
                                if (i6 == 1) {
                                }
                            }
                            I = k.i(cVar2);
                        }
                    }
                    parent = parent.getParent();
                }
            }
            j0VarP = j0VarP.A0();
            parent = (j0VarP == null || (nodes = j0VarP.getNodes()) == null) ? null : nodes.getTail();
        }
        return (T) cVar.a().invoke();
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((x2.x) bVar).maxIntrinsicHeight(oVar, nVar, i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((x2.x) bVar).maxIntrinsicWidth(oVar, nVar, i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((x2.x) bVar).mo11measure3p2s80s(mVar, c0Var, j6);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((x2.x) bVar).minIntrinsicHeight(oVar, nVar, i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((x2.x) bVar).minIntrinsicWidth(oVar, nVar, i6);
    }

    @Override // z2.s1
    public boolean p0() {
        return getIsAttached();
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        f2.h hVar = (f2.h) bVar;
        if (this.invalidateCache && (bVar instanceof f2.g)) {
            T2();
        }
        hVar.q(cVar);
    }

    @Override // z2.d0
    public void t(long size) {
        androidx.compose.ui.e.b bVar = this.element;
        if (bVar instanceof x2.n0) {
            ((x2.n0) bVar).t(size);
        }
    }

    @Override // z2.x1
    public void t0() {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((t2.h0) bVar).getPointerInputFilter().d();
    }

    @NotNull
    public String toString() {
        return this.element.toString();
    }

    @Override // z2.t
    public void u0() {
        this.invalidateCache = true;
        u.a(this);
    }

    @Override // z2.u1
    @Nullable
    public Object v(@NotNull x3.d dVar, @Nullable Object obj) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((x2.o0) bVar).v(dVar, obj);
    }

    @Override // androidx.compose.ui.e.c
    public void v2() {
        P2(true);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        S2();
    }

    @Override // z2.v
    public void x(@NotNull x2.r coordinates) {
        androidx.compose.ui.e.b bVar = this.element;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((x2.l0) bVar).x(coordinates);
    }
}
