package kotlin;

import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.p;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import com.baidu.location.LocationConst;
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
import z.g0;
import z.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001f²\u0006\f\u0010\u001d\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lb1/j5;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "modifier", "Lu3/h;", "thickness", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "height", "e", "Lb1/g5;", "currentTabPosition", "h", "(Landroidx/compose/ui/Modifier;Lb1/g5;)Landroidx/compose/ui/Modifier;", "b", "F", "getDividerThickness-D9Ej5fM", "()F", "DividerThickness", "g", "IndicatorHeight", "d", "getScrollableTabRowPadding-D9Ej5fM", "ScrollableTabRowPadding", "currentTabWidth", "indicatorOffset", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,489:1\n75#2:490\n75#2:491\n110#3:492\n113#4:493\n113#4:494\n113#4:495\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n355#1:490\n372#1:491\n387#1:492\n412#1:493\n415#1:494\n418#1:495\n*E\n"})
public final class j5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j5 f9288a = new j5();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float DividerThickness = h.h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float IndicatorHeight = h.h(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowPadding = h.h(52);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n1#1,110:1\n388#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f9292a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabPosition tabPosition) {
            super(1);
            this.f9292a = tabPosition;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("tabIndicatorOffset");
            y1Var.e(this.f9292a);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults$tabIndicatorOffset$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,489:1\n1282#2,6:490\n85#3:496\n85#3:497\n32#4:498\n80#5:499\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults$tabIndicatorOffset$2\n*L\n404#1:490,6\n393#1:496\n398#1:497\n404#1:498\n404#1:499\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f9293a;

        b(TabPosition tabPosition) {
            this.f9293a = tabPosition;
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
            composer.v(-398757863);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-398757863, i6, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:391)");
            }
            n3<h> n3VarD = e.d(this.f9293a.getWidth(), l.l(250, 0, g0.d(), 2, null), null, null, composer, 0, 12);
            final n3<h> n3VarD2 = e.d(this.f9293a.getLeft(), l.l(250, 0, g0.d(), 2, null), null, null, composer, 0, 12);
            Modifier modifierC = g3.C(g3.h(modifier, 0.0f, 1, null), y1.e.INSTANCE.d(), false, 2, null);
            boolean zChanged = composer.changed(n3VarD2);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: b1.k5
                    public final Object invoke(Object obj) {
                        return j5.b.e(n3VarD2, (d) obj);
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

    private j5() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(j5 j5Var, Modifier modifier, float f6, long j6, int i6, int i7, Composer composer, int i8) {
        j5Var.c(modifier, f6, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(j5 j5Var, Modifier modifier, float f6, long j6, int i6, int i7, Composer composer, int i8) {
        j5Var.e(modifier, f6, j6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00be  */
    /* JADX WARN: Code duplicated, block: B:76:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x010a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public final void c(Modifier modifier, float f6, long j6, Composer composer, final int i6, final int i7) {
        final Modifier modifier2;
        int i8;
        float f7;
        long jP;
        boolean z6;
        final float f8;
        final long j7;
        d3 d3VarF;
        Modifier modifier3;
        float f9;
        float f10;
        long j8;
        Modifier modifier4;
        Composer composerD = composer.D(910934799);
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
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                f7 = f6;
                int i10 = composerD.x(f7) ? 32 : 16;
                i8 |= i10;
            } else {
                f7 = f6;
            }
            i8 |= i10;
        } else {
            f7 = f6;
        }
        if ((i6 & 384) == 0) {
            jP = j6;
            i8 |= ((i7 & 4) == 0 && composerD.A(jP)) ? 256 : 128;
        } else {
            jP = j6;
        }
        if ((i7 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                i8 |= composerD.changed(this) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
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
                    if ((i7 & 2) != 0) {
                        f9 = DividerThickness;
                        i8 &= -113;
                    } else {
                        f9 = f7;
                    }
                    if ((i7 & 4) != 0) {
                        jP = i0.p(((i0) composerD.p(m0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -897;
                    }
                    f10 = f9;
                    j8 = jP;
                    modifier4 = modifier3;
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    f10 = f7;
                    j8 = jP;
                    modifier4 = modifier2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(910934799, i8, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:355)");
                }
                w0.b(modifier4, j8, f10, 0.0f, composerD, (i8 & 14) | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 << 3) & 896), 8);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier4;
                j7 = j8;
                f8 = f10;
            } else {
                composerD.r();
                f8 = f7;
                j7 = jP;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: b1.h5
                    public final Object invoke(Object obj, Object obj2) {
                        return j5.d(this.f9227a, modifier2, f8, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        if ((i8 & 1171) != 1170) {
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
                if ((i7 & 2) != 0) {
                    f9 = DividerThickness;
                    i8 &= -113;
                } else {
                    f9 = f7;
                }
                if ((i7 & 4) != 0) {
                    jP = i0.p(((i0) composerD.p(m0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -897;
                }
                f10 = f9;
                j8 = jP;
                modifier4 = modifier3;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    f9 = DividerThickness;
                    i8 &= -113;
                } else {
                    f9 = f7;
                }
                if ((i7 & 4) != 0) {
                    jP = i0.p(((i0) composerD.p(m0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -897;
                }
                f10 = f9;
                j8 = jP;
                modifier4 = modifier3;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(910934799, i8, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:355)");
            }
            w0.b(modifier4, j8, f10, 0.0f, composerD, (i8 & 14) | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 << 3) & 896), 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier4;
            j7 = j8;
            f8 = f10;
        } else {
            composerD.r();
            f8 = f7;
            j7 = jP;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: b1.h5
                public final Object invoke(Object obj, Object obj2) {
                    return j5.d(this.f9227a, modifier2, f8, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:85:0x0110  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final void e(Modifier modifier, float f6, long j6, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        float f7;
        long value;
        j5 j5Var;
        boolean z6;
        final Modifier modifier3;
        final float f8;
        final long j7;
        d3 d3VarF;
        Composer composerD = composer.D(1499002201);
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
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                f7 = f6;
                int i10 = composerD.x(f7) ? 32 : 16;
                i8 |= i10;
            } else {
                f7 = f6;
            }
            i8 |= i10;
        } else {
            f7 = f6;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                value = j6;
                int i11 = composerD.A(value) ? 256 : 128;
                i8 |= i11;
            } else {
                value = j6;
            }
            i8 |= i11;
        } else {
            value = j6;
        }
        if ((i7 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                j5Var = this;
                i8 |= composerD.changed(j5Var) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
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
                    if ((i7 & 2) != 0) {
                        f8 = IndicatorHeight;
                        i8 &= -113;
                    } else {
                        f8 = f7;
                    }
                    if ((i7 & 4) != 0) {
                        value = ((i0) composerD.p(m0.a())).getValue();
                        i8 &= -897;
                    }
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    modifier3 = modifier2;
                    f8 = f7;
                }
                long j8 = value;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1499002201, i8, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:372)");
                }
                p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3, 0.0f, 1, null), f8), j8, null, 2, null), composerD, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                j7 = j8;
            } else {
                composerD.r();
                modifier3 = modifier2;
                f8 = f7;
                j7 = value;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final j5 j5Var2 = j5Var;
                d3VarF.a(new Function2() { // from class: b1.i5
                    public final Object invoke(Object obj, Object obj2) {
                        return j5.f(this.f9257a, modifier3, f8, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        j5Var = this;
        if ((i8 & 1171) != 1170) {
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
                if ((i7 & 2) != 0) {
                    f8 = IndicatorHeight;
                    i8 &= -113;
                } else {
                    f8 = f7;
                }
                if ((i7 & 4) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i8 &= -897;
                }
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    f8 = IndicatorHeight;
                    i8 &= -113;
                } else {
                    f8 = f7;
                }
                if ((i7 & 4) != 0) {
                    value = ((i0) composerD.p(m0.a())).getValue();
                    i8 &= -897;
                }
            }
            long j9 = value;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1499002201, i8, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:372)");
            }
            p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier3, 0.0f, 1, null), f8), j9, null, 2, null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j7 = j9;
        } else {
            composerD.r();
            modifier3 = modifier2;
            f8 = f7;
            j7 = value;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final j5 j5Var3 = j5Var;
            d3VarF.a(new Function2() { // from class: b1.i5
                public final Object invoke(Object obj, Object obj2) {
                    return j5.f(this.f9257a, modifier3, f8, j7, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final float g() {
        return IndicatorHeight;
    }

    public final Modifier h(Modifier modifier, TabPosition tabPosition) {
        return c.b(modifier, w1.b() ? new a(tabPosition) : w1.a(), new b(tabPosition));
    }
}
