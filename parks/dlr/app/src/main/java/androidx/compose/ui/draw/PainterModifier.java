package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import h2.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.c0;
import x2.h;
import x2.n;
import x2.o;
import x2.v0;
import x3.r;
import z2.e0;
import z2.t;

/* JADX INFO: renamed from: androidx.compose.ui.draw.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b)\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u0013\u0010\u0019\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ#\u0010\"\u001a\u00020\u001f*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J#\u0010'\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J#\u0010+\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010(J#\u0010,\u001a\u00020%*\u00020#2\u0006\u0010\u001e\u001a\u00020$2\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b,\u0010(J\u0013\u0010/\u001a\u00020.*\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\b@\u0010PR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bL\u0010UR\u0014\u0010W\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010=R\u0014\u0010Y\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010=¨\u0006Z"}, d2 = {"Landroidx/compose/ui/draw/e;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Lz2/t;", "Ll2/d;", "painter", "", "sizeToIntrinsics", "Lb2/e;", "alignment", "Lx2/h;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Ll2/d;ZLb2/e;Lx2/h;FLandroidx/compose/ui/graphics/j0;)V", "Lh2/k;", "dstSize", "M2", "(J)J", "Lx3/b;", "constraints", "S2", "R2", "(J)Z", "Q2", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "maxIntrinsicWidth", "width", "minIntrinsicHeight", "maxIntrinsicHeight", "Lj2/c;", "", "q", "(Lj2/c;)V", "", "toString", "()Ljava/lang/String;", "a", "Ll2/d;", "N2", "()Ll2/d;", "V2", "(Ll2/d;)V", "b", "Z", "O2", "()Z", "W2", "(Z)V", "c", "Lb2/e;", "getAlignment", "()Lb2/e;", "T2", "(Lb2/e;)V", "d", "Lx2/h;", "getContentScale", "()Lx2/h;", "U2", "(Lx2/h;)V", "e", "F", "getAlpha", "()F", "(F)V", "f", "Landroidx/compose/ui/graphics/j0;", "getColorFilter", "()Landroidx/compose/ui/graphics/j0;", "(Landroidx/compose/ui/graphics/j0;)V", "P2", "useIntrinsicSize", "q2", "shouldAutoInvalidate", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,364:1\n136#2:365\n33#2:378\n33#2:401\n33#2:431\n57#3:366\n57#3:369\n61#3:372\n61#3:375\n57#3:382\n61#3:385\n57#3:387\n61#3:394\n57#3:405\n61#3:412\n57#3:419\n57#3:422\n61#3:425\n61#3:428\n57#3:435\n61#3:438\n57#3:440\n61#3:447\n57#3:451\n61#3:458\n57#3:469\n61#3:473\n60#4:367\n60#4:370\n70#4:373\n70#4:376\n53#4,3:379\n60#4:383\n70#4:386\n60#4:388\n70#4:395\n53#4,3:402\n60#4:406\n70#4:413\n60#4:420\n60#4:423\n70#4:426\n70#4:429\n53#4,3:432\n60#4:436\n70#4:439\n60#4:441\n70#4:448\n80#4:450\n60#4:452\n70#4:459\n80#4:461\n60#4:470\n70#4:474\n22#5:368\n22#5:371\n22#5:374\n22#5:377\n22#5:384\n22#5,5:389\n22#5,5:396\n22#5,5:407\n22#5,5:414\n22#5:421\n22#5:424\n22#5:427\n22#5:430\n22#5:437\n22#5,5:442\n22#5,5:453\n22#5:471\n22#5:475\n30#6:449\n30#6:460\n120#7,3:462\n124#7,3:466\n1#8:465\n139#9:472\n139#9:476\n*S KotlinDebug\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n*L\n162#1:365\n245#1:378\n289#1:401\n318#1:431\n233#1:366\n235#1:369\n240#1:372\n242#1:375\n246#1:382\n246#1:385\n272#1:387\n279#1:394\n297#1:405\n298#1:412\n306#1:419\n308#1:422\n313#1:425\n315#1:428\n323#1:435\n323#1:438\n331#1:440\n331#1:447\n332#1:451\n332#1:458\n351#1:469\n354#1:473\n233#1:367\n235#1:370\n240#1:373\n242#1:376\n245#1:379,3\n246#1:383\n246#1:386\n272#1:388\n279#1:395\n289#1:402,3\n297#1:406\n298#1:413\n306#1:420\n308#1:423\n313#1:426\n315#1:429\n318#1:432,3\n323#1:436\n323#1:439\n331#1:441\n331#1:448\n331#1:450\n332#1:452\n332#1:459\n332#1:461\n351#1:470\n354#1:474\n233#1:368\n235#1:371\n240#1:374\n242#1:377\n246#1:384\n272#1:389,5\n279#1:396,5\n297#1:407,5\n298#1:414,5\n306#1:421\n308#1:424\n313#1:427\n315#1:430\n323#1:437\n331#1:442,5\n332#1:453,5\n351#1:471\n354#1:475\n331#1:449\n332#1:460\n343#1:462,3\n343#1:466,3\n351#1:472\n354#1:476\n*E\n"})
final class PainterModifier extends androidx.compose.ui.e.c implements e0, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private l2.d painter;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean sizeToIntrinsics;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private b2.e alignment;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private h contentScale;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private float alpha;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @Nullable
    private j0 colorFilter;

    /* JADX INFO: renamed from: androidx.compose.ui.draw.e$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f4950l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v vVar) {
            super(1);
            this.f4950l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.Q(aVar, this.f4950l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    public PainterModifier(@NotNull l2.d dVar, boolean z5, @NotNull b2.e eVar, @NotNull h hVar, float f6, @Nullable j0 j0Var) {
        this.painter = dVar;
        this.sizeToIntrinsics = z5;
        this.alignment = eVar;
        this.contentScale = hVar;
        this.alpha = f6;
        this.colorFilter = j0Var;
    }

    private final long M2(long dstSize) {
        if (!P2()) {
            return dstSize;
        }
        long jD = k.d((((long) Float.floatToRawIntBits(!R2(this.painter.getIntrinsicSize()) ? Float.intBitsToFloat((int) (dstSize >> 32)) : Float.intBitsToFloat((int) (this.painter.getIntrinsicSize() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!Q2(this.painter.getIntrinsicSize()) ? Float.intBitsToFloat((int) (dstSize & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.getIntrinsicSize() & 4294967295L)))) & 4294967295L));
        return (Float.intBitsToFloat((int) (dstSize >> 32)) == 0.0f || Float.intBitsToFloat((int) (dstSize & 4294967295L)) == 0.0f) ? k.INSTANCE.b() : v0.a(jD, this.contentScale.a(jD, dstSize));
    }

    private final boolean P2() {
        return this.sizeToIntrinsics && this.painter.getIntrinsicSize() != 9205357640488583168L;
    }

    private final boolean Q2(long j6) {
        return !k.h(j6, k.INSTANCE.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j6 & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final boolean R2(long j6) {
        return !k.h(j6, k.INSTANCE.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j6 >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    private final long S2(long constraints) {
        boolean z5 = false;
        boolean z6 = x3.b.h(constraints) && x3.b.g(constraints);
        if (x3.b.j(constraints) && x3.b.i(constraints)) {
            z5 = true;
        }
        if ((!P2() && z6) || z5) {
            return x3.b.d(constraints, x3.b.l(constraints), 0, x3.b.k(constraints), 0, 10, null);
        }
        long jK = this.painter.getIntrinsicSize();
        int iRound = R2(jK) ? Math.round(Float.intBitsToFloat((int) (jK >> 32))) : x3.b.n(constraints);
        int iRound2 = Q2(jK) ? Math.round(Float.intBitsToFloat((int) (jK & 4294967295L))) : x3.b.m(constraints);
        long jM2 = M2(k.d((((long) Float.floatToRawIntBits(x3.c.f(constraints, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(x3.c.g(constraints, iRound))) << 32)));
        return x3.b.d(constraints, x3.c.g(constraints, Math.round(Float.intBitsToFloat((int) (jM2 >> 32)))), 0, x3.c.f(constraints, Math.round(Float.intBitsToFloat((int) (jM2 & 4294967295L)))), 0, 10, null);
    }

    @NotNull
    /* JADX INFO: renamed from: N2, reason: from getter */
    public final l2.d getPainter() {
        return this.painter;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    public final void T2(@NotNull b2.e eVar) {
        this.alignment = eVar;
    }

    public final void U2(@NotNull h hVar) {
        this.contentScale = hVar;
    }

    public final void V2(@NotNull l2.d dVar) {
        this.painter = dVar;
    }

    public final void W2(boolean z5) {
        this.sizeToIntrinsics = z5;
    }

    public final void c(float f6) {
        this.alpha = f6;
    }

    public final void e(@Nullable j0 j0Var) {
        this.colorFilter = j0Var;
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        if (!P2()) {
            return nVar.X(i6);
        }
        long jS2 = S2(x3.c.b(0, i6, 0, 0, 13, null));
        return Math.max(x3.b.m(jS2), nVar.X(i6));
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        if (!P2()) {
            return nVar.t0(i6);
        }
        long jS2 = S2(x3.c.b(0, 0, 0, i6, 7, null));
        return Math.max(x3.b.n(jS2), nVar.t0(i6));
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull c0 c0Var, long j6) {
        v vVarU0 = c0Var.u0(S2(j6));
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new a(vVarU0), 4, null);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull o oVar, @NotNull n nVar, int i6) {
        if (!P2()) {
            return nVar.m0(i6);
        }
        long jS2 = S2(x3.c.b(0, i6, 0, 0, 13, null));
        return Math.max(x3.b.m(jS2), nVar.m0(i6));
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull o oVar, @NotNull n nVar, int i6) {
        if (!P2()) {
            return nVar.s0(i6);
        }
        long jS2 = S2(x3.c.b(0, 0, 0, i6, 7, null));
        return Math.max(x3.b.n(jS2), nVar.s0(i6));
    }

    @Override // z2.t
    public void q(@NotNull j2.c cVar) {
        long jK = this.painter.getIntrinsicSize();
        long jD = k.d((((long) Float.floatToRawIntBits(R2(jK) ? Float.intBitsToFloat((int) (jK >> 32)) : Float.intBitsToFloat((int) (cVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Q2(jK) ? Float.intBitsToFloat((int) (jK & 4294967295L)) : Float.intBitsToFloat((int) (cVar.b() & 4294967295L)))) & 4294967295L));
        long jB = (Float.intBitsToFloat((int) (cVar.b() >> 32)) == 0.0f || Float.intBitsToFloat((int) (cVar.b() & 4294967295L)) == 0.0f) ? k.INSTANCE.b() : v0.a(jD, this.contentScale.a(jD, cVar.b()));
        long jA = this.alignment.a(r.c((((long) Math.round(Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (jB >> 32)))) << 32)), r.c((((long) Math.round(Float.intBitsToFloat((int) (cVar.b() & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (cVar.b() >> 32)))) << 32)), cVar.getLayoutDirection());
        float fI = x3.n.i(jA);
        float fJ = x3.n.j(jA);
        cVar.getDrawContext().getTransform().d(fI, fJ);
        try {
            this.painter.j(cVar, jB, this.alpha, this.colorFilter);
            cVar.getDrawContext().getTransform().d(-fI, -fJ);
            cVar.O0();
        } catch (Throwable th) {
            cVar.getDrawContext().getTransform().d(-fI, -fJ);
            throw th;
        }
    }

    @Override // androidx.compose.ui.e.c
    /* JADX INFO: renamed from: q2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @NotNull
    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
