package p005g1;

import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import j1.a0;
import j1.h0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import u3.d;
import u3.h;
import u3.n;
import z.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001f²\u0006\f\u0010\u001d\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lg1/yd;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lu3/h;", "height", "Landroidx/compose/ui/graphics/i0;", "color", "", "b", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "Lg1/wd;", "currentTabPosition", "f", "(Landroidx/compose/ui/Modifier;Lg1/wd;)Landroidx/compose/ui/Modifier;", "F", "getScrollableTabRowMinTabWidth-D9Ej5fM", "()F", "ScrollableTabRowMinTabWidth", "c", "getScrollableTabRowEdgeStartPadding-D9Ej5fM", "ScrollableTabRowEdgeStartPadding", "d", "(Landroidx/compose/runtime/Composer;I)J", "primaryContainerColor", "e", "primaryContentColor", "currentTabWidth", "indicatorOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1427:1\n113#2:1428\n113#2:1430\n113#2:1431\n110#3:1429\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n*L\n1056#1:1428\n981#1:1430\n987#1:1431\n1103#1:1429\n*E\n"})
public final class yd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final yd f15487a = new yd();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowMinTabWidth = h.h(90);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowEdgeStartPadding = h.h(52);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TabRow.kt\nandroidx/compose/material3/TabRowDefaults\n*L\n1#1,110:1\n1104#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f15490a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabPosition tabPosition) {
            super(1);
            this.f15490a = tabPosition;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("tabIndicatorOffset");
            y1Var.e(this.f15490a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults$tabIndicatorOffset$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1427:1\n1282#2,6:1428\n85#3:1434\n85#3:1435\n32#4:1436\n80#5:1437\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material3/TabRowDefaults$tabIndicatorOffset$2\n*L\n1121#1:1428,6\n1110#1:1434\n1115#1:1435\n1121#1:1436\n1121#1:1437\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f15491a;

        b(TabPosition tabPosition) {
            this.f15491a = tabPosition;
        }

        private static final float c(n3<h> n3Var) {
            return n3Var.getValue().getValue();
        }

        private static final float d(n3<h> n3Var) {
            return n3Var.getValue().getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n e(n3 n3Var, d dVar) {
            return n.c(n.d((((long) dVar.o1(d(n3Var))) << 32) | (((long) 0) & 4294967295L)));
        }

        public final Modifier b(Modifier modifier, Composer composer, int i6) {
            composer.v(-1541271084);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1541271084, i6, -1, "androidx.compose.material3.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:1108)");
            }
            float width = this.f15491a.getWidth();
            a0 a0Var = a0.DefaultSpatial;
            n3<h> n3VarD = e.d(width, n9.b(a0Var, composer, 6), null, null, composer, 0, 12);
            final n3<h> n3VarD2 = e.d(this.f15491a.getLeft(), n9.b(a0Var, composer, 6), null, null, composer, 0, 12);
            Modifier modifierC = g3.C(g3.h(modifier, 0.0f, 1, null), y1.e.INSTANCE.d(), false, 2, null);
            boolean zChanged = composer.changed(n3VarD2);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.zd
                    public final Object invoke(Object obj) {
                        return yd.b.e(n3VarD2, (d) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierW = g3.w(e2.c(modifierC, (Function1) objO), c(n3VarD));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierW;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    private yd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(yd ydVar, Modifier modifier, float f6, long j6, int i6, int i7, Composer composer, int i8) {
        ydVar.b(modifier, f6, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b A[PHI: r2 r3 r4
  0x008b: PHI (r2v7 androidx.compose.ui.Modifier) = (r2v4 androidx.compose.ui.Modifier), (r2v9 androidx.compose.ui.Modifier) binds: [B:58:0x009f, B:49:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x008b: PHI (r3v11 float) = (r3v7 float), (r3v12 float) binds: [B:58:0x009f, B:49:0x0089] A[DONT_GENERATE, DONT_INLINE]
  0x008b: PHI (r4v16 int) = (r4v9 int), (r4v17 int) binds: [B:58:0x009f, B:49:0x0089] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public final void b(Modifier modifier, float f6, long j6, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        float f7;
        long j7;
        boolean z6;
        final Modifier modifier3;
        final float fB;
        final long j8;
        d3 d3VarF;
        long jN;
        Composer composerD = composer.D(-1498258020);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            modifier2 = modifier;
        } else if ((i6 & 6) == 0) {
            modifier2 = modifier;
            i8 = (composerD.changed(modifier2) ? 4 : 2) | i6;
        } else {
            modifier2 = modifier;
            i8 = i6;
        }
        int i10 = i7 & 2;
        if (i10 == 0) {
            if ((i6 & 48) == 0) {
                f7 = f6;
                i8 |= composerD.x(f7) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    j7 = j6;
                    int i11 = composerD.A(j7) ? 256 : 128;
                    i8 |= i11;
                } else {
                    j7 = j6;
                }
                i8 |= i11;
            } else {
                j7 = j6;
            }
            if ((i8 & 147) != 146) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i10 != 0) {
                        fB = h0.f17788a.b();
                    } else {
                        fB = f7;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                        jN = d2.n(h0.f17788a.a(), composerD, 6);
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1498258020, i8, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1081)");
                    }
                    p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3, 0.0f, 1, null), fB), jN, null, 2, null), composerD, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    j8 = jN;
                } else {
                    composerD.r();
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    modifier3 = modifier2;
                    fB = f7;
                }
                jN = j7;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1498258020, i8, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1081)");
                }
                p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3, 0.0f, 1, null), fB), jN, null, 2, null), composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j8 = jN;
            } else {
                composerD.r();
                modifier3 = modifier2;
                fB = f7;
                j8 = j7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.xd
                    public final Object invoke(Object obj, Object obj2) {
                        return yd.c(this.f15389a, modifier3, fB, j8, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        f7 = f6;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                j7 = j6;
                if (composerD.A(j7)) {
                }
                i8 |= i11;
            } else {
                j7 = j6;
            }
            i8 |= i11;
        } else {
            j7 = j6;
        }
        if ((i8 & 147) != 146) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    fB = h0.f17788a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                    jN = d2.n(h0.f17788a.a(), composerD, 6);
                } else {
                    jN = j7;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i10 != 0) {
                    fB = h0.f17788a.b();
                } else {
                    fB = f7;
                }
                if ((i7 & 4) != 0) {
                    i8 &= -897;
                    jN = d2.n(h0.f17788a.a(), composerD, 6);
                } else {
                    jN = j7;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1498258020, i8, -1, "androidx.compose.material3.TabRowDefaults.SecondaryIndicator (TabRow.kt:1081)");
            }
            p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3, 0.0f, 1, null), fB), jN, null, 2, null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j8 = jN;
        } else {
            composerD.r();
            modifier3 = modifier2;
            fB = f7;
            j8 = j7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.xd
                public final Object invoke(Object obj, Object obj2) {
                    return yd.c(this.f15389a, modifier3, fB, j8, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @JvmName(name = "getPrimaryContainerColor")
    public final long d(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-2069154037, i6, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContainerColor> (TabRow.kt:998)");
        }
        long jN = d2.n(h0.f17788a.d(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jN;
    }

    @JvmName(name = "getPrimaryContentColor")
    public final long e(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1410362619, i6, -1, "androidx.compose.material3.TabRowDefaults.<get-primaryContentColor> (TabRow.kt:1014)");
        }
        long jN = d2.n(h0.f17788a.c(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jN;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Solely for use alongside deprecated TabRowDefaults.Indicator method. For recommended PrimaryIndicator and SecondaryIndicator methods, please use TabIndicatorScope.tabIndicatorOffset method.")
    public final Modifier f(Modifier modifier, TabPosition tabPosition) {
        return c.b(modifier, w1.b() ? new a(tabPosition) : w1.a(), new b(tabPosition));
    }
}
