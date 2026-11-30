package kotlin;

import a0.g0;
import a0.l;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.m;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import x3.d;
import x3.h;
import x3.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u001c\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016¨\u0006\u001f²\u0006\f\u0010\u001d\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lc1/e9;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "modifier", "Lx3/h;", "thickness", "Landroidx/compose/ui/graphics/i0;", "color", "", "c", "(Landroidx/compose/ui/e;FJLn1/m;II)V", "height", "e", "Lc1/b9;", "currentTabPosition", "h", "(Landroidx/compose/ui/e;Lc1/b9;)Landroidx/compose/ui/e;", "b", "F", "getDividerThickness-D9Ej5fM", "()F", "DividerThickness", "g", "IndicatorHeight", "d", "getScrollableTabRowPadding-D9Ej5fM", "ScrollableTabRowPadding", "currentTabWidth", "indicatorOffset", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,489:1\n75#2:490\n75#2:491\n110#3:492\n113#4:493\n113#4:494\n113#4:495\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n355#1:490\n372#1:491\n387#1:492\n412#1:493\n415#1:494\n418#1:495\n*E\n"})
public final class e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e9 f8930a = new e9();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float DividerThickness = h.h(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float IndicatorHeight = h.h(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float ScrollableTabRowPadding = h.h(52);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 TabRow.kt\nandroidx/compose/material/TabRowDefaults\n*L\n1#1,110:1\n388#2,3:111\n*E\n"})
    public static final class a extends Lambda implements Function1<y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ TabPosition f8934l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TabPosition tabPosition) {
            super(1);
            this.f8934l = tabPosition;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(y1 y1Var) {
            y1Var.d("tabIndicatorOffset");
            y1Var.e(this.f8934l);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults$tabIndicatorOffset$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,489:1\n1282#2,6:490\n85#3:496\n85#3:497\n32#4:498\n80#5:499\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowDefaults$tabIndicatorOffset$2\n*L\n404#1:490,6\n393#1:496\n398#1:497\n404#1:498\n404#1:499\n*E\n"})
    static final class b implements Function3<e, m, Integer, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TabPosition f8935a;

        b(TabPosition tabPosition) {
            this.f8935a = tabPosition;
        }

        private static final float c(v4<h> v4Var) {
            return v4Var.getValue().getValue();
        }

        private static final float d(v4<h> v4Var) {
            return v4Var.getValue().getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n e(v4 v4Var, d dVar) {
            return n.c(n.d((((long) dVar.r1(d(v4Var))) << 32) | (((long) 0) & 4294967295L)));
        }

        public final e b(e eVar, m mVar, int i6) {
            mVar.s(-398757863);
            if (w.P()) {
                w.Y(-398757863, i6, -1, "androidx.compose.material.TabRowDefaults.tabIndicatorOffset.<anonymous> (TabRow.kt:391)");
            }
            v4<h> v4VarD = a0.e.d(this.f8935a.getWidth(), l.l(250, 0, g0.d(), 2, null), null, null, mVar, 0, 12);
            final v4<h> v4VarD2 = a0.e.d(this.f8935a.getLeft(), l.l(250, 0, g0.d(), 2, null), null, null, mVar, 0, 12);
            e eVarC = i3.C(i3.h(eVar, 0.0f, 1, null), b2.e.INSTANCE.d(), false, 2, null);
            boolean zChanged = mVar.changed(v4VarD2);
            Object objN = mVar.N();
            if (zChanged || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: c1.f9
                    public final Object invoke(Object obj) {
                        return e9.b.e(v4VarD2, (d) obj);
                    }
                };
                mVar.G(objN);
            }
            e eVarW = i3.w(f2.c(eVarC, (Function1) objN), c(v4VarD));
            if (w.P()) {
                w.X();
            }
            mVar.q();
            return eVarW;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((e) obj, (m) obj2, ((Number) obj3).intValue());
        }
    }

    private e9() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(e9 e9Var, e eVar, float f6, long j6, int i6, int i7, m mVar, int i8) {
        e9Var.c(eVar, f6, j6, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(e9 e9Var, e eVar, float f6, long j6, int i6, int i7, m mVar, int i8) {
        e9Var.e(eVar, f6, j6, mVar, b3.a(i6 | 1), i7);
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
    public final void c(@Nullable e eVar, float f6, long j6, @Nullable m mVar, final int i6, final int i7) {
        final e eVar2;
        int i8;
        float f7;
        long jQ;
        boolean z5;
        final float f8;
        final long j7;
        w3 w3VarC;
        e eVar3;
        float f9;
        float f10;
        long j8;
        e eVar4;
        m mVarA = mVar.A(910934799);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                f7 = f6;
                int i10 = mVarA.u(f7) ? 32 : 16;
                i8 |= i10;
            } else {
                f7 = f6;
            }
            i8 |= i10;
        } else {
            f7 = f6;
        }
        if ((i6 & 384) == 0) {
            jQ = j6;
            i8 |= ((i7 & 4) == 0 && mVarA.x(jQ)) ? 256 : 128;
        } else {
            jQ = j6;
        }
        if ((i7 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                i8 |= mVarA.changed(this) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i9 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i7 & 2) != 0) {
                        f9 = DividerThickness;
                        i8 &= -113;
                    } else {
                        f9 = f7;
                    }
                    if ((i7 & 4) != 0) {
                        jQ = i0.q(((i0) mVarA.l(v0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i8 &= -897;
                    }
                    f10 = f9;
                    j8 = jQ;
                    eVar4 = eVar3;
                } else {
                    mVarA.n();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    f10 = f7;
                    j8 = jQ;
                    eVar4 = eVar2;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(910934799, i8, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:355)");
                }
                h1.b(eVar4, j8, f10, 0.0f, mVarA, (i8 & 14) | ((i8 >> 3) & 112) | ((i8 << 3) & 896), 8);
                if (w.P()) {
                    w.X();
                }
                eVar2 = eVar4;
                j7 = j8;
                f8 = f10;
            } else {
                mVarA.n();
                f8 = f7;
                j7 = jQ;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.c9
                    public final Object invoke(Object obj, Object obj2) {
                        return e9.d(this.f8852a, eVar2, f8, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        if ((i8 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    f9 = DividerThickness;
                    i8 &= -113;
                } else {
                    f9 = f7;
                }
                if ((i7 & 4) != 0) {
                    jQ = i0.q(((i0) mVarA.l(v0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -897;
                }
                f10 = f9;
                j8 = jQ;
                eVar4 = eVar3;
            } else {
                if (i9 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    f9 = DividerThickness;
                    i8 &= -113;
                } else {
                    f9 = f7;
                }
                if ((i7 & 4) != 0) {
                    jQ = i0.q(((i0) mVarA.l(v0.a())).getValue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i8 &= -897;
                }
                f10 = f9;
                j8 = jQ;
                eVar4 = eVar3;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(910934799, i8, -1, "androidx.compose.material.TabRowDefaults.Divider (TabRow.kt:355)");
            }
            h1.b(eVar4, j8, f10, 0.0f, mVarA, (i8 & 14) | ((i8 >> 3) & 112) | ((i8 << 3) & 896), 8);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar4;
            j7 = j8;
            f8 = f10;
        } else {
            mVarA.n();
            f8 = f7;
            j7 = jQ;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.c9
                public final Object invoke(Object obj, Object obj2) {
                    return e9.d(this.f8852a, eVar2, f8, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
    public final void e(@Nullable e eVar, float f6, long j6, @Nullable m mVar, final int i6, final int i7) {
        e eVar2;
        int i8;
        float f7;
        long value;
        e9 e9Var;
        boolean z5;
        final e eVar3;
        final float f8;
        final long j7;
        w3 w3VarC;
        m mVarA = mVar.A(1499002201);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
            eVar2 = eVar;
        } else if ((i6 & 6) == 0) {
            eVar2 = eVar;
            i8 = (mVarA.changed(eVar2) ? 4 : 2) | i6;
        } else {
            eVar2 = eVar;
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            if ((i7 & 2) == 0) {
                f7 = f6;
                int i10 = mVarA.u(f7) ? 32 : 16;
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
                int i11 = mVarA.x(value) ? 256 : 128;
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
                e9Var = this;
                i8 |= mVarA.changed(e9Var) ? 2048 : 1024;
            }
            if ((i8 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0 || mVarA.p()) {
                    if (i9 != 0) {
                        eVar3 = e.INSTANCE;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i7 & 2) != 0) {
                        f8 = IndicatorHeight;
                        i8 &= -113;
                    } else {
                        f8 = f7;
                    }
                    if ((i7 & 4) != 0) {
                        value = ((i0) mVarA.l(v0.a())).getValue();
                        i8 &= -897;
                    }
                } else {
                    mVarA.n();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    eVar3 = eVar2;
                    f8 = f7;
                }
                long j8 = value;
                mVarA.H();
                if (w.P()) {
                    w.Y(1499002201, i8, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:372)");
                }
                q.b(androidx.compose.foundation.h.d(i3.i(i3.h(eVar3, 0.0f, 1, null), f8), j8, null, 2, null), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                j7 = j8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                f8 = f7;
                j7 = value;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final e9 e9Var2 = e9Var;
                w3VarC.a(new Function2() { // from class: c1.d9
                    public final Object invoke(Object obj, Object obj2) {
                        return e9.f(this.f8892a, eVar3, f8, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        e9Var = this;
        if ((i8 & 1171) != 1170) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    f8 = IndicatorHeight;
                    i8 &= -113;
                } else {
                    f8 = f7;
                }
                if ((i7 & 4) != 0) {
                    value = ((i0) mVarA.l(v0.a())).getValue();
                    i8 &= -897;
                }
            } else {
                if (i9 != 0) {
                    eVar3 = e.INSTANCE;
                } else {
                    eVar3 = eVar2;
                }
                if ((i7 & 2) != 0) {
                    f8 = IndicatorHeight;
                    i8 &= -113;
                } else {
                    f8 = f7;
                }
                if ((i7 & 4) != 0) {
                    value = ((i0) mVarA.l(v0.a())).getValue();
                    i8 &= -897;
                }
            }
            long j9 = value;
            mVarA.H();
            if (w.P()) {
                w.Y(1499002201, i8, -1, "androidx.compose.material.TabRowDefaults.Indicator (TabRow.kt:372)");
            }
            q.b(androidx.compose.foundation.h.d(i3.i(i3.h(eVar3, 0.0f, 1, null), f8), j9, null, 2, null), mVarA, 0);
            if (w.P()) {
                w.X();
            }
            j7 = j9;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            f8 = f7;
            j7 = value;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final e9 e9Var3 = e9Var;
            w3VarC.a(new Function2() { // from class: c1.d9
                public final Object invoke(Object obj, Object obj2) {
                    return e9.f(this.f8892a, eVar3, f8, j7, i6, i7, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final float g() {
        return IndicatorHeight;
    }

    @NotNull
    public final e h(@NotNull e eVar, @NotNull TabPosition tabPosition) {
        return c.b(eVar, w1.b() ? new a(tabPosition) : w1.a(), new b(tabPosition));
    }
}
