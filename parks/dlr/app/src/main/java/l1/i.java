package l1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.v;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.x1;
import j1.k1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.b0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.C0310va;
import p004i1.s9;
import p004i1.z7;
import p008n1.b3;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x2.c0;
import x2.d0;
import x2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b!\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n2\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR \u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010'\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010*\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010&R\u0017\u0010-\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010&R\u0017\u0010/\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b.\u0010&R\u0011\u00102\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b0\u00101R\u0011\u00104\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b3\u00101¨\u00065"}, d2 = {"Ll1/i;", "", "<init>", "()V", "Ll1/r;", "state", "", "isRefreshing", "Landroidx/compose/ui/e;", "modifier", "Lx3/h;", "maxDistance", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "elevation", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "", "Lkotlin/ExtensionFunctionType;", "content", "h", "(Ll1/r;ZLandroidx/compose/ui/e;FLandroidx/compose/ui/graphics/x1;JFLkotlin/jvm/functions/Function3;Ln1/m;II)V", "color", "g", "(Ll1/r;ZLandroidx/compose/ui/e;JJFLn1/m;II)V", "b", "Landroidx/compose/ui/graphics/x1;", "getShape", "()Landroidx/compose/ui/graphics/x1;", "getShape$annotations", "c", "getIndicatorShape", "indicatorShape", "d", "F", "q", "()F", "PositionalThreshold", "e", "getIndicatorMaxDistance-D9Ej5fM", "IndicatorMaxDistance", "f", "getElevation-D9Ej5fM", "Elevation", "getLoadingIndicatorElevation-D9Ej5fM", "LoadingIndicatorElevation", "p", "(Ln1/m;I)J", "indicatorContainerColor", "o", "indicatorColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n1282#2,6:756\n1282#2,6:762\n70#3:768\n68#3,8:769\n77#3:807\n79#4,6:777\n86#4,3:792\n89#4,2:801\n93#4:806\n347#5,9:783\n356#5,3:803\n4206#6,6:795\n202#7,8:808\n249#7,14:816\n61#8:830\n70#9:831\n22#10:832\n113#11:833\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n*L\n462#1:756,6\n472#1:762,6\n458#1:768\n458#1:769,8\n458#1:807\n458#1:777,6\n458#1:792,3\n458#1:801,2\n458#1:806\n458#1:783,9\n458#1:803,3\n458#1:795,6\n463#1:808,8\n463#1:816,14\n482#1:830\n482#1:831\n482#1:832\n417#1:833\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f17982a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final x1 shape = o0.h.g();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final x1 indicatorShape = o0.h.g();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float PositionalThreshold;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float IndicatorMaxDistance;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float Elevation;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LoadingIndicatorElevation;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function3<v, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f17989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f17990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r f17991c;

        /* JADX INFO: renamed from: l1.i$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,755:1\n1282#2,6:756\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults$Indicator$1$1\n*L\n537#1:756,6\n*E\n"})
        static final class C0223a implements Function3<Boolean, p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ long f17992a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ r f17993b;

            C0223a(long j6, r rVar) {
                this.f17992a = j6;
                this.f17993b = rVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final float c(r rVar) {
                return rVar.a();
            }

            public final void b(boolean z5, p008n1.m mVar, int i6) {
                if ((i6 & 6) == 0) {
                    i6 |= mVar.t(z5) ? 4 : 2;
                }
                if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-2064098104, i6, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous>.<anonymous> (PullToRefresh.kt:528)");
                }
                if (z5) {
                    mVar.s(-499784343);
                    C0310va.k(i3.r(androidx.compose.ui.e.INSTANCE, p.u()), this.f17992a, p.f18012a, 0L, 0, 0.0f, mVar, 390, 56);
                    mVar.q();
                } else {
                    mVar.s(-499540745);
                    boolean zChanged = mVar.changed(this.f17993b);
                    final r rVar = this.f17993b;
                    Object objN = mVar.N();
                    if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                        objN = new k1() { // from class: l1.h
                            @Override // j1.k1
                            public final float invoke() {
                                return i.a.C0223a.c(rVar);
                            }
                        };
                        mVar.G(objN);
                    }
                    p.h((k1) objN, this.f17992a, mVar, 0);
                    mVar.q();
                }
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                b(((Boolean) obj).booleanValue(), (p008n1.m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        a(boolean z5, long j6, r rVar) {
            this.f17989a = z5;
            this.f17990b = j6;
            this.f17991c = rVar;
        }

        public final void a(v vVar, p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 17) != 16, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(298232649, i6, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous> (PullToRefresh.kt:524)");
            }
            p010z.j.b(Boolean.valueOf(this.f17989a), null, s9.b(b0.DefaultEffects, mVar, 6), null, v1.v.e(-2064098104, true, new C0223a(this.f17990b, this.f17991c), mVar, 54), mVar, 24576, 10);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((v) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        float fH = x3.h.h(80);
        PositionalThreshold = fH;
        IndicatorMaxDistance = fH;
        m1.t tVar = m1.t.f18750a;
        Elevation = tVar.c();
        LoadingIndicatorElevation = tVar.a();
    }

    private i() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(j2.c cVar) {
        int iB = h0.INSTANCE.b();
        j2.d drawContext = cVar.getDrawContext();
        long jB = drawContext.b();
        drawContext.d().u();
        try {
            drawContext.getTransform().c(-3.4028235E38f, 0.0f, Float.MAX_VALUE, Float.MAX_VALUE, iB);
            cVar.O0();
            return Unit.INSTANCE;
        } finally {
            drawContext.d().o();
            drawContext.e(jB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 j(final r rVar, final boolean z5, final float f6, final float f7, final x1 x1Var, androidx.compose.ui.layout.m mVar, c0 c0Var, x3.b bVar) {
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(bVar.getValue());
        return androidx.compose.ui.layout.m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: l1.f
            public final Object invoke(Object obj) {
                return i.k(vVarU0, rVar, z5, f6, f7, x1Var, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.v vVar, final r rVar, final boolean z5, final float f6, final float f7, final x1 x1Var, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.l0(aVar, vVar, 0, 0, 0.0f, new Function1() { // from class: l1.g
            public final Object invoke(Object obj) {
                return i.l(rVar, z5, f6, f7, x1Var, (x0) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(r rVar, boolean z5, float f6, float f7, x1 x1Var, x0 x0Var) {
        boolean z6 = rVar.a() > 0.0f || z5;
        x0Var.f((rVar.a() * x0Var.r1(f6)) - Float.intBitsToFloat((int) (x0Var.getSize() & 4294967295L)));
        x0Var.n(z6 ? x0Var.T1(f7) : 0.0f);
        x0Var.z0(x1Var);
        x0Var.i(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(i iVar, r rVar, boolean z5, androidx.compose.ui.e eVar, float f6, x1 x1Var, long j6, float f7, Function3 function3, int i6, int i7, p008n1.m mVar, int i8) {
        iVar.h(rVar, z5, eVar, f6, x1Var, j6, f7, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(i iVar, r rVar, boolean z5, androidx.compose.ui.e eVar, long j6, long j7, float f6, int i6, int i7, p008n1.m mVar, int i8) {
        iVar.g(rVar, z5, eVar, j6, j7, f6, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x010f  */
    /* JADX WARN: Code duplicated, block: B:103:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x011f  */
    /* JADX WARN: Code duplicated, block: B:109:0x012d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x0141  */
    /* JADX WARN: Code duplicated, block: B:117:0x0181  */
    /* JADX WARN: Code duplicated, block: B:119:0x0189  */
    /* JADX WARN: Code duplicated, block: B:122:0x0195  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:97:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0107  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public final void g(@NotNull final r rVar, final boolean z5, @Nullable androidx.compose.ui.e eVar, long j6, long j7, float f6, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        long j8;
        long jO;
        final float f7;
        int i9;
        boolean z6;
        final androidx.compose.ui.e eVar3;
        final long j9;
        final long j10;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        long jP;
        int i10;
        float f8;
        long j11;
        int i11;
        p008n1.m mVarA = mVar.A(-1076870256);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.t(z5) ? 32 : 16;
        }
        int i12 = i7 & 4;
        if (i12 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    j8 = j6;
                    int i13 = mVarA.x(j8) ? 2048 : 1024;
                    i8 |= i13;
                } else {
                    j8 = j6;
                }
                i8 |= i13;
            } else {
                j8 = j6;
            }
            if ((i6 & 24576) == 0) {
                jO = j7;
                if ((i7 & 16) == 0 || !mVarA.x(jO)) {
                    i11 = 8192;
                } else {
                    i11 = 16384;
                }
                i8 |= i11;
            } else {
                jO = j7;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    f7 = f6;
                    int i14 = mVarA.u(f7) ? 131072 : 65536;
                    i8 |= i14;
                } else {
                    f7 = f6;
                }
                i8 |= i14;
            } else {
                f7 = f6;
            }
            if ((i7 & 64) != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (mVarA.changed(this)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i8 |= i9;
            }
            if ((599187 & i8) != 599186) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i12 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 8) != 0) {
                        jP = p(mVarA, (i8 >> 18) & 14);
                        i8 &= -7169;
                    } else {
                        jP = j8;
                    }
                    if ((i7 & 16) != 0) {
                        jO = o(mVarA, (i8 >> 18) & 14);
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        i10 = i8 & (-458753);
                        f8 = IndicatorMaxDistance;
                    } else {
                        i10 = i8;
                        f8 = f7;
                    }
                    j11 = jO;
                } else {
                    mVarA.n();
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                    }
                    if ((i7 & 32) != 0) {
                        i8 &= -458753;
                    }
                    eVar4 = eVar2;
                    jP = j8;
                    j11 = jO;
                    i10 = i8;
                    f8 = f7;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-1076870256, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:515)");
                }
                int i15 = (i10 & 14) | 12582912 | (i10 & 112) | (i10 & 896) | ((i10 >> 6) & 7168);
                int i16 = i10 << 6;
                int i17 = i15 | (458752 & i16) | (i16 & 234881024);
                androidx.compose.ui.e eVar5 = eVar4;
                h(rVar, z5, eVar5, f8, null, jP, 0.0f, v1.v.e(298232649, true, new a(z5, j11, rVar), mVarA, 54), mVarA, i17, 80);
                if (w.P()) {
                    w.X();
                }
                f7 = f8;
                j9 = jP;
                j10 = j11;
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                j9 = j8;
                j10 = jO;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.b
                    public final Object invoke(Object obj, Object obj2) {
                        return i.n(this.f17945a, rVar, z5, eVar3, j9, j10, f7, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                j8 = j6;
                if (mVarA.x(j8)) {
                }
                i8 |= i13;
            } else {
                j8 = j6;
            }
            i8 |= i13;
        } else {
            j8 = j6;
        }
        if ((i6 & 24576) == 0) {
            jO = j7;
            if ((i7 & 16) == 0) {
                i11 = 8192;
            } else {
                i11 = 8192;
            }
            i8 |= i11;
        } else {
            jO = j7;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                f7 = f6;
                if (mVarA.u(f7)) {
                }
                i8 |= i14;
            } else {
                f7 = f6;
            }
            i8 |= i14;
        } else {
            f7 = f6;
        }
        if ((i7 & 64) != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (mVarA.changed(this)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i8 |= i9;
        }
        if ((599187 & i8) != 599186) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 8) != 0) {
                    jP = p(mVarA, (i8 >> 18) & 14);
                    i8 &= -7169;
                } else {
                    jP = j8;
                }
                if ((i7 & 16) != 0) {
                    jO = o(mVarA, (i8 >> 18) & 14);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    i10 = i8 & (-458753);
                    f8 = IndicatorMaxDistance;
                } else {
                    i10 = i8;
                    f8 = f7;
                }
                j11 = jO;
            } else {
                if (i12 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 8) != 0) {
                    jP = p(mVarA, (i8 >> 18) & 14);
                    i8 &= -7169;
                } else {
                    jP = j8;
                }
                if ((i7 & 16) != 0) {
                    jO = o(mVarA, (i8 >> 18) & 14);
                    i8 &= -57345;
                }
                if ((i7 & 32) != 0) {
                    i10 = i8 & (-458753);
                    f8 = IndicatorMaxDistance;
                } else {
                    i10 = i8;
                    f8 = f7;
                }
                j11 = jO;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-1076870256, i10, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:515)");
            }
            int i18 = (i10 & 14) | 12582912 | (i10 & 112) | (i10 & 896) | ((i10 >> 6) & 7168);
            int i19 = i10 << 6;
            int i110 = i18 | (458752 & i19) | (i19 & 234881024);
            androidx.compose.ui.e eVar6 = eVar4;
            h(rVar, z5, eVar6, f8, null, jP, 0.0f, v1.v.e(298232649, true, new a(z5, j11, rVar), mVarA, 54), mVarA, i110, 80);
            if (w.P()) {
                w.X();
            }
            f7 = f8;
            j9 = jP;
            j10 = j11;
            eVar3 = eVar6;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            j9 = j8;
            j10 = jO;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: l1.b
                public final Object invoke(Object obj, Object obj2) {
                    return i.n(this.f17945a, rVar, z5, eVar3, j9, j10, f7, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x011a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0123  */
    /* JADX WARN: Code duplicated, block: B:106:0x012a  */
    /* JADX WARN: Code duplicated, block: B:119:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0156  */
    /* JADX WARN: Code duplicated, block: B:126:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0167  */
    /* JADX WARN: Code duplicated, block: B:129:0x016b  */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:135:0x0185  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:149:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:159:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:165:0x0208  */
    /* JADX WARN: Code duplicated, block: B:167:0x020e  */
    /* JADX WARN: Code duplicated, block: B:173:0x021d  */
    /* JADX WARN: Code duplicated, block: B:175:0x0223  */
    /* JADX WARN: Code duplicated, block: B:178:0x026e  */
    /* JADX WARN: Code duplicated, block: B:181:0x027a  */
    /* JADX WARN: Code duplicated, block: B:182:0x027e  */
    /* JADX WARN: Code duplicated, block: B:185:0x029f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:190:0x02da  */
    /* JADX WARN: Code duplicated, block: B:193:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    public final void h(@NotNull final r rVar, final boolean z5, @Nullable androidx.compose.ui.e eVar, float f6, @Nullable x1 x1Var, long j6, float f7, @NotNull final Function3<? super v, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        int i9;
        androidx.compose.ui.e eVar2;
        int i10;
        float f8;
        int i11;
        long j7;
        int i12;
        float f9;
        int i13;
        int i14;
        boolean z6;
        boolean z7;
        final x1 x1Var2;
        final androidx.compose.ui.e eVar3;
        final float f10;
        final long j8;
        final float f11;
        w3 w3VarC;
        x1 x1Var3;
        Object objN;
        p008n1.m.Companion companion;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objN2;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        int i15;
        p008n1.m mVarA2 = mVar.A(-1341144489);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(rVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                i8 |= mVarA2.t(z5) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        f8 = f6;
                        int i16 = mVarA2.u(f8) ? 2048 : 1024;
                        i8 |= i16;
                    } else {
                        f8 = f6;
                    }
                    i8 |= i16;
                } else {
                    f8 = f6;
                }
                if ((i6 & 24576) != 0) {
                    i8 |= ((i7 & 16) == 0 || !mVarA2.changed(x1Var)) ? 8192 : 16384;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    i8 |= 196608;
                    j7 = j6;
                } else {
                    j7 = j6;
                    if ((i6 & 196608) == 0) {
                        if (mVarA2.x(j7)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i8 |= i12;
                    }
                }
                if ((i6 & 1572864) == 0) {
                    f9 = f7;
                    if ((i7 & 64) == 0 || !mVarA2.u(f9)) {
                        i15 = 524288;
                    } else {
                        i15 = 1048576;
                    }
                    i8 |= i15;
                } else {
                    f9 = f7;
                }
                if ((i7 & 128) != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA2.P(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i8 |= i13;
                }
                if ((i7 & 256) != 0) {
                    if ((100663296 & i6) == 0) {
                        if (mVarA2.changed(this)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i8 |= i14;
                    }
                    z6 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA2.e(z7, i8 & 1)) {
                        mVarA2.Q();
                        if ((i6 & 1) != 0 || mVarA2.p()) {
                            if (i9 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                f8 = IndicatorMaxDistance;
                            }
                            if ((i7 & 16) != 0) {
                                x1Var3 = indicatorShape;
                                i8 = (-57345) & i8;
                            } else {
                                x1Var3 = x1Var;
                            }
                            if (i11 != 0) {
                                j7 = i0.INSTANCE.j();
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                                f9 = Elevation;
                            }
                        } else {
                            mVarA2.n();
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                            }
                            if ((i7 & 64) != 0) {
                                i8 &= -3670017;
                            }
                            x1Var3 = x1Var;
                        }
                        mVarA2.H();
                        if (w.P()) {
                            w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                        }
                        androidx.compose.ui.e eVarR = i3.r(eVar2, p.t());
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = new Function1() { // from class: l1.c
                                public final Object invoke(Object obj) {
                                    return i.i((j2.c) obj);
                                }
                            };
                            mVarA2.G(objN);
                        }
                        androidx.compose.ui.e eVarD = androidx.compose.ui.draw.b.d(eVarR, (Function1) objN);
                        if ((i8 & 14) == 4) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z11 = z8;
                        if ((i8 & 112) == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z12 = z11 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                        if ((((57344 & i8) ^ 24576) > 16384 || !mVarA2.changed(x1Var3)) && (i8 & 24576) != 16384) {
                        }
                        z10 = z12 | z6;
                        objN2 = mVarA2.N();
                        if (z10 || objN2 == companion.a()) {
                            final x1 x1Var4 = x1Var3;
                            final float f12 = f8;
                            final float f13 = f9;
                            objN2 = new Function3() { // from class: l1.d
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return i.j(rVar, z5, f12, f13, x1Var4, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        androidx.compose.ui.e eVarC = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD, (Function3) objN2), j7, x1Var3);
                        int i17 = ((i8 >> 12) & 7168) | 48;
                        d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        p008n1.i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarC);
                        z2.g.Companion companion2 = z2.g.INSTANCE;
                        x1 x1Var5 = x1Var3;
                        function0A = companion2.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarI, companion2.e());
                        z4.b(mVarA, i0VarF, companion2.g());
                        function2B = companion2.b();
                        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE, companion2.f());
                        function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i17 >> 6) & 112) | 6));
                        mVarA2.i();
                        if (w.P()) {
                            w.X();
                        }
                        x1Var2 = x1Var5;
                    } else {
                        mVarA2.n();
                        x1Var2 = x1Var;
                    }
                    eVar3 = eVar2;
                    f10 = f8;
                    j8 = j7;
                    f11 = f9;
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: l1.e
                            public final Object invoke(Object obj, Object obj2) {
                                return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z6 = true;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                    }
                    androidx.compose.ui.e eVarR2 = i3.r(eVar2, p.t());
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new Function1() { // from class: l1.c
                            public final Object invoke(Object obj) {
                                return i.i((j2.c) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarD2 = androidx.compose.ui.draw.b.d(eVarR2, (Function1) objN);
                    if ((i8 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z13 = z8;
                    if ((i8 & 112) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z14 = z13 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                    z6 = ((57344 & i8) ^ 24576) > 16384 ? false : false;
                    z10 = z14 | z6;
                    objN2 = mVarA2.N();
                    if (z10) {
                        final x1 x1Var6 = x1Var3;
                        final float f14 = f8;
                        final float f15 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f14, f15, x1Var6, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        final x1 x1Var7 = x1Var3;
                        final float f16 = f8;
                        final float f17 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f16, f17, x1Var7, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarC2 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD2, (Function3) objN2), j7, x1Var3);
                    int i18 = ((i8 >> 12) & 7168) | 48;
                    d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarC2);
                    z2.g.Companion companion3 = z2.g.INSTANCE;
                    x1 x1Var8 = x1Var3;
                    function0A = companion3.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI2, companion3.e());
                    z4.b(mVarA, i0VarF2, companion3.g());
                    function2B = companion3.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE2, companion3.f());
                    function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i18 >> 6) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var8;
                } else {
                    mVarA2.n();
                    x1Var2 = x1Var;
                }
                eVar3 = eVar2;
                f10 = f8;
                j8 = j7;
                f11 = f9;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.e
                        public final Object invoke(Object obj, Object obj2) {
                            return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            eVar2 = eVar;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    f8 = f6;
                    if (mVarA2.u(f8)) {
                    }
                    i8 |= i16;
                } else {
                    f8 = f6;
                }
                i8 |= i16;
            } else {
                f8 = f6;
            }
            if ((i6 & 24576) != 0) {
                i8 |= ((i7 & 16) == 0 || !mVarA2.changed(x1Var)) ? 8192 : 16384;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
                j7 = j6;
            } else {
                j7 = j6;
                if ((i6 & 196608) == 0) {
                    if (mVarA2.x(j7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
            }
            if ((i6 & 1572864) == 0) {
                f9 = f7;
                if ((i7 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            } else {
                f9 = f7;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA2.P(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i8 |= i13;
            }
            if ((i7 & 256) != 0) {
                if ((100663296 & i6) == 0) {
                    if (mVarA2.changed(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i8 |= i14;
                }
                z6 = true;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                    }
                    androidx.compose.ui.e eVarR3 = i3.r(eVar2, p.t());
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new Function1() { // from class: l1.c
                            public final Object invoke(Object obj) {
                                return i.i((j2.c) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarD3 = androidx.compose.ui.draw.b.d(eVarR3, (Function1) objN);
                    if ((i8 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z15 = z8;
                    if ((i8 & 112) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z16 = z15 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                    if (((57344 & i8) ^ 24576) > 16384) {
                    }
                    z10 = z16 | z6;
                    objN2 = mVarA2.N();
                    if (z10) {
                        final x1 x1Var9 = x1Var3;
                        final float f18 = f8;
                        final float f19 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f18, f19, x1Var9, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        final x1 x1Var10 = x1Var3;
                        final float f110 = f8;
                        final float f111 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f110, f111, x1Var10, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarC3 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD3, (Function3) objN2), j7, x1Var3);
                    int i19 = ((i8 >> 12) & 7168) | 48;
                    d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarC3);
                    z2.g.Companion companion4 = z2.g.INSTANCE;
                    x1 x1Var11 = x1Var3;
                    function0A = companion4.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI3, companion4.e());
                    z4.b(mVarA, i0VarF3, companion4.g());
                    function2B = companion4.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, companion4.f());
                    function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i19 >> 6) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var11;
                } else {
                    mVarA2.n();
                    x1Var2 = x1Var;
                }
                eVar3 = eVar2;
                f10 = f8;
                j8 = j7;
                f11 = f9;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.e
                        public final Object invoke(Object obj, Object obj2) {
                            return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z6 = true;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                }
                androidx.compose.ui.e eVarR4 = i3.r(eVar2, p.t());
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new Function1() { // from class: l1.c
                        public final Object invoke(Object obj) {
                            return i.i((j2.c) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarD4 = androidx.compose.ui.draw.b.d(eVarR4, (Function1) objN);
                if ((i8 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z17 = z8;
                if ((i8 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z18 = z17 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                if (((57344 & i8) ^ 24576) > 16384) {
                }
                z10 = z18 | z6;
                objN2 = mVarA2.N();
                if (z10) {
                    final x1 x1Var12 = x1Var3;
                    final float f112 = f8;
                    final float f113 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f112, f113, x1Var12, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    final x1 x1Var13 = x1Var3;
                    final float f114 = f8;
                    final float f115 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f114, f115, x1Var13, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarC4 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD4, (Function3) objN2), j7, x1Var3);
                int i110 = ((i8 >> 12) & 7168) | 48;
                d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarC4);
                z2.g.Companion companion5 = z2.g.INSTANCE;
                x1 x1Var14 = x1Var3;
                function0A = companion5.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI4, companion5.e());
                z4.b(mVarA, i0VarF4, companion5.g());
                function2B = companion5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE4, companion5.f());
                function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i110 >> 6) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var14;
            } else {
                mVarA2.n();
                x1Var2 = x1Var;
            }
            eVar3 = eVar2;
            f10 = f8;
            j8 = j7;
            f11 = f9;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                if (mVarA2.changed(eVar2)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    f8 = f6;
                    if (mVarA2.u(f8)) {
                    }
                    i8 |= i16;
                } else {
                    f8 = f6;
                }
                i8 |= i16;
            } else {
                f8 = f6;
            }
            if ((i6 & 24576) != 0) {
                i8 |= ((i7 & 16) == 0 || !mVarA2.changed(x1Var)) ? 8192 : 16384;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
                j7 = j6;
            } else {
                j7 = j6;
                if ((i6 & 196608) == 0) {
                    if (mVarA2.x(j7)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
            }
            if ((i6 & 1572864) == 0) {
                f9 = f7;
                if ((i7 & 64) == 0) {
                    i15 = 524288;
                } else {
                    i15 = 524288;
                }
                i8 |= i15;
            } else {
                f9 = f7;
            }
            if ((i7 & 128) != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA2.P(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i8 |= i13;
            }
            if ((i7 & 256) != 0) {
                if ((100663296 & i6) == 0) {
                    if (mVarA2.changed(this)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i8 |= i14;
                }
                z6 = true;
                if ((i8 & 38347923) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0) {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    } else {
                        if (i9 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            f8 = IndicatorMaxDistance;
                        }
                        if ((i7 & 16) != 0) {
                            x1Var3 = indicatorShape;
                            i8 = (-57345) & i8;
                        } else {
                            x1Var3 = x1Var;
                        }
                        if (i11 != 0) {
                            j7 = i0.INSTANCE.j();
                        }
                        if ((i7 & 64) != 0) {
                            i8 &= -3670017;
                            f9 = Elevation;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                    }
                    androidx.compose.ui.e eVarR5 = i3.r(eVar2, p.t());
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new Function1() { // from class: l1.c
                            public final Object invoke(Object obj) {
                                return i.i((j2.c) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarD5 = androidx.compose.ui.draw.b.d(eVarR5, (Function1) objN);
                    if ((i8 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    boolean z19 = z8;
                    if ((i8 & 112) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z110 = z19 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                    if (((57344 & i8) ^ 24576) > 16384) {
                    }
                    z10 = z110 | z6;
                    objN2 = mVarA2.N();
                    if (z10) {
                        final x1 x1Var15 = x1Var3;
                        final float f116 = f8;
                        final float f117 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f116, f117, x1Var15, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        final x1 x1Var16 = x1Var3;
                        final float f118 = f8;
                        final float f119 = f9;
                        objN2 = new Function3() { // from class: l1.d
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return i.j(rVar, z5, f118, f119, x1Var16, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    androidx.compose.ui.e eVarC5 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD5, (Function3) objN2), j7, x1Var3);
                    int i111 = ((i8 >> 12) & 7168) | 48;
                    d0 d0VarI5 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarC5);
                    z2.g.Companion companion6 = z2.g.INSTANCE;
                    x1 x1Var17 = x1Var3;
                    function0A = companion6.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarI5, companion6.e());
                    z4.b(mVarA, i0VarF5, companion6.g());
                    function2B = companion6.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE5, companion6.f());
                    function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i111 >> 6) & 112) | 6));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    x1Var2 = x1Var17;
                } else {
                    mVarA2.n();
                    x1Var2 = x1Var;
                }
                eVar3 = eVar2;
                f10 = f8;
                j8 = j7;
                f11 = f9;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: l1.e
                        public final Object invoke(Object obj, Object obj2) {
                            return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z6 = true;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                }
                androidx.compose.ui.e eVarR6 = i3.r(eVar2, p.t());
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new Function1() { // from class: l1.c
                        public final Object invoke(Object obj) {
                            return i.i((j2.c) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarD6 = androidx.compose.ui.draw.b.d(eVarR6, (Function1) objN);
                if ((i8 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z111 = z8;
                if ((i8 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z112 = z111 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                if (((57344 & i8) ^ 24576) > 16384) {
                }
                z10 = z112 | z6;
                objN2 = mVarA2.N();
                if (z10) {
                    final x1 x1Var18 = x1Var3;
                    final float f1110 = f8;
                    final float f1111 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f1110, f1111, x1Var18, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    final x1 x1Var19 = x1Var3;
                    final float f1112 = f8;
                    final float f1113 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f1112, f1113, x1Var19, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarC6 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD6, (Function3) objN2), j7, x1Var3);
                int i112 = ((i8 >> 12) & 7168) | 48;
                d0 d0VarI6 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarC6);
                z2.g.Companion companion7 = z2.g.INSTANCE;
                x1 x1Var110 = x1Var3;
                function0A = companion7.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI6, companion7.e());
                z4.b(mVarA, i0VarF6, companion7.g());
                function2B = companion7.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE6, companion7.f());
                function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i112 >> 6) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var110;
            } else {
                mVarA2.n();
                x1Var2 = x1Var;
            }
            eVar3 = eVar2;
            f10 = f8;
            j8 = j7;
            f11 = f9;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                f8 = f6;
                if (mVarA2.u(f8)) {
                }
                i8 |= i16;
            } else {
                f8 = f6;
            }
            i8 |= i16;
        } else {
            f8 = f6;
        }
        if ((i6 & 24576) != 0) {
            i8 |= ((i7 & 16) == 0 || !mVarA2.changed(x1Var)) ? 8192 : 16384;
        }
        i11 = i7 & 32;
        if (i11 != 0) {
            i8 |= 196608;
            j7 = j6;
        } else {
            j7 = j6;
            if ((i6 & 196608) == 0) {
                if (mVarA2.x(j7)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
        }
        if ((i6 & 1572864) == 0) {
            f9 = f7;
            if ((i7 & 64) == 0) {
                i15 = 524288;
            } else {
                i15 = 524288;
            }
            i8 |= i15;
        } else {
            f9 = f7;
        }
        if ((i7 & 128) != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA2.P(function3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i8 |= i13;
        }
        if ((i7 & 256) != 0) {
            if ((100663296 & i6) == 0) {
                if (mVarA2.changed(this)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i8 |= i14;
            }
            z6 = true;
            if ((i8 & 38347923) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                } else {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        f8 = IndicatorMaxDistance;
                    }
                    if ((i7 & 16) != 0) {
                        x1Var3 = indicatorShape;
                        i8 = (-57345) & i8;
                    } else {
                        x1Var3 = x1Var;
                    }
                    if (i11 != 0) {
                        j7 = i0.INSTANCE.j();
                    }
                    if ((i7 & 64) != 0) {
                        i8 &= -3670017;
                        f9 = Elevation;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
                }
                androidx.compose.ui.e eVarR7 = i3.r(eVar2, p.t());
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new Function1() { // from class: l1.c
                        public final Object invoke(Object obj) {
                            return i.i((j2.c) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarD7 = androidx.compose.ui.draw.b.d(eVarR7, (Function1) objN);
                if ((i8 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z113 = z8;
                if ((i8 & 112) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z114 = z113 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
                if (((57344 & i8) ^ 24576) > 16384) {
                }
                z10 = z114 | z6;
                objN2 = mVarA2.N();
                if (z10) {
                    final x1 x1Var111 = x1Var3;
                    final float f1114 = f8;
                    final float f1115 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f1114, f1115, x1Var111, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    final x1 x1Var112 = x1Var3;
                    final float f1116 = f8;
                    final float f1117 = f9;
                    objN2 = new Function3() { // from class: l1.d
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return i.j(rVar, z5, f1116, f1117, x1Var112, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarC7 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD7, (Function3) objN2), j7, x1Var3);
                int i113 = ((i8 >> 12) & 7168) | 48;
                d0 d0VarI7 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarC7);
                z2.g.Companion companion8 = z2.g.INSTANCE;
                x1 x1Var113 = x1Var3;
                function0A = companion8.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI7, companion8.e());
                z4.b(mVarA, i0VarF7, companion8.g());
                function2B = companion8.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE7, companion8.f());
                function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i113 >> 6) & 112) | 6));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                x1Var2 = x1Var113;
            } else {
                mVarA2.n();
                x1Var2 = x1Var;
            }
            eVar3 = eVar2;
            f10 = f8;
            j8 = j7;
            f11 = f9;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: l1.e
                    public final Object invoke(Object obj, Object obj2) {
                        return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        z6 = true;
        if ((i8 & 38347923) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA2.e(z7, i8 & 1)) {
            mVarA2.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    f8 = IndicatorMaxDistance;
                }
                if ((i7 & 16) != 0) {
                    x1Var3 = indicatorShape;
                    i8 = (-57345) & i8;
                } else {
                    x1Var3 = x1Var;
                }
                if (i11 != 0) {
                    j7 = i0.INSTANCE.j();
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    f9 = Elevation;
                }
            } else {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    f8 = IndicatorMaxDistance;
                }
                if ((i7 & 16) != 0) {
                    x1Var3 = indicatorShape;
                    i8 = (-57345) & i8;
                } else {
                    x1Var3 = x1Var;
                }
                if (i11 != 0) {
                    j7 = i0.INSTANCE.j();
                }
                if ((i7 & 64) != 0) {
                    i8 &= -3670017;
                    f9 = Elevation;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(-1341144489, i8, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)");
            }
            androidx.compose.ui.e eVarR8 = i3.r(eVar2, p.t());
            objN = mVarA2.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = new Function1() { // from class: l1.c
                    public final Object invoke(Object obj) {
                        return i.i((j2.c) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarD8 = androidx.compose.ui.draw.b.d(eVarR8, (Function1) objN);
            if ((i8 & 14) == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z115 = z8;
            if ((i8 & 112) == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z116 = z115 | z9 | ((((i8 & 7168) ^ 3072) <= 2048 && mVarA2.u(f8)) || (i8 & 3072) == 2048) | ((((3670016 & i8) ^ 1572864) <= 1048576 && mVarA2.u(f9)) || (i8 & 1572864) == 1048576);
            if (((57344 & i8) ^ 24576) > 16384) {
            }
            z10 = z116 | z6;
            objN2 = mVarA2.N();
            if (z10) {
                final x1 x1Var114 = x1Var3;
                final float f1118 = f8;
                final float f1119 = f9;
                objN2 = new Function3() { // from class: l1.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return i.j(rVar, z5, f1118, f1119, x1Var114, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                    }
                };
                mVarA2.G(objN2);
            } else {
                final x1 x1Var115 = x1Var3;
                final float f11110 = f8;
                final float f11111 = f9;
                objN2 = new Function3() { // from class: l1.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return i.j(rVar, z5, f11110, f11111, x1Var115, (androidx.compose.ui.layout.m) obj, (c0) obj2, (x3.b) obj3);
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.ui.e eVarC8 = androidx.compose.foundation.h.c(androidx.compose.ui.layout.j.a(eVarD8, (Function3) objN2), j7, x1Var3);
            int i114 = ((i8 >> 12) & 7168) | 48;
            d0 d0VarI8 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.e(), false);
            iA = p008n1.h.a(mVarA2, 0);
            p008n1.i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarC8);
            z2.g.Companion companion9 = z2.g.INSTANCE;
            x1 x1Var116 = x1Var3;
            function0A = companion9.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI8, companion9.e());
            z4.b(mVarA, i0VarF8, companion9.g());
            function2B = companion9.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE8, companion9.f());
            function3.invoke(androidx.compose.foundation.layout.w.f3820a, mVarA2, Integer.valueOf(((i114 >> 6) & 112) | 6));
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            x1Var2 = x1Var116;
        } else {
            mVarA2.n();
            x1Var2 = x1Var;
        }
        eVar3 = eVar2;
        f10 = f8;
        j8 = j7;
        f11 = f9;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: l1.e
                public final Object invoke(Object obj, Object obj2) {
                    return i.m(this.f17959a, rVar, z5, eVar3, f10, x1Var2, j8, f11, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @JvmName(name = "getIndicatorColor")
    public final long o(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(-1441334156, i6, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:413)");
        }
        long onSurfaceVariant = z7.f15925a.a(mVar, 6).getOnSurfaceVariant();
        if (w.P()) {
            w.X();
        }
        return onSurfaceVariant;
    }

    @JvmName(name = "getIndicatorContainerColor")
    public final long p(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(-80510850, i6, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorContainerColor> (PullToRefresh.kt:409)");
        }
        long surfaceContainerHigh = z7.f15925a.a(mVar, 6).getSurfaceContainerHigh();
        if (w.P()) {
            w.X();
        }
        return surfaceContainerHigh;
    }

    public final float q() {
        return PositionalThreshold;
    }
}
