package p005g1;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.i;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.x1;
import com.baidu.location.LocationConst;
import e0.l;
import e0.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.c0;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.q3;
import s1.v;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\\\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0080\u0001\u0010\u0017\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001aP\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aZ\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Lg1/c1;", "colors", "Lg1/e1;", "elevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "", "Lkotlin/ExtensionFunctionType;", "content", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;Lg1/c1;Lg1/e1;Landroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lkotlin/Function0;", "onClick", "", "enabled", "Le0/m;", "interactionSource", "f", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/x1;Lg1/c1;Lg1/e1;Landroidx/compose/foundation/t;Le0/m;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;Lg1/c1;Lg1/e1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "k", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,847:1\n1282#2,6:848\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt\n*L\n148#1:848,6\n*E\n"})
public final class j1 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,847:1\n87#2:848\n83#2,10:849\n94#2:889\n79#3,6:859\n86#3,3:874\n89#3,2:883\n93#3:888\n347#4,9:865\n356#4,3:885\n4206#5,6:877\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$1\n*L\n96#1:848\n96#1:849,10\n96#1:889\n96#1:859,6\n96#1:874,3\n96#1:883,2\n96#1:888\n96#1:865,9\n96#1:885,3\n96#1:877,6\n*E\n"})
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f13662a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f13662a = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-97109725, i6, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:95)");
            }
            Function3<e0, Composer, Integer, Unit> function3 = this.f13662a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarA = b0.a(i.f3440a.k(), e.INSTANCE.k(), composer, 0);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            function3.invoke(f0.f3379a, composer, 6);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$3\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,847:1\n87#2:848\n83#2,10:849\n94#2:889\n79#3,6:859\n86#3,3:874\n89#3,2:883\n93#3:888\n347#4,9:865\n356#4,3:885\n4206#5,6:877\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material3/CardKt$Card$3\n*L\n160#1:848\n160#1:849,10\n160#1:889\n160#1:859,6\n160#1:874,3\n160#1:883,2\n160#1:888\n160#1:865,9\n160#1:885,3\n160#1:877,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f13663a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f13663a = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1347531112, i6, -1, "androidx.compose.material3.Card.<anonymous> (Card.kt:159)");
            }
            Function3<e0, Composer, Integer, Unit> function3 = this.f13663a;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarA = b0.a(i.f3440a.k(), e.INSTANCE.k(), composer, 0);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            function3.invoke(f0.f3379a, composer, 6);
            composer.l();
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:102:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0140  */
    /* JADX WARN: Code duplicated, block: B:109:0x014c  */
    /* JADX WARN: Code duplicated, block: B:112:0x019f  */
    /* JADX WARN: Code duplicated, block: B:114:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void e(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        x1 x1Var2;
        c1 c1Var2;
        e1 e1VarC;
        BorderStroke borderStroke2;
        int i9;
        boolean z6;
        final Modifier modifier3;
        final x1 x1Var3;
        final c1 c1Var3;
        final e1 e1Var2;
        final BorderStroke borderStroke3;
        d3 d3VarF;
        Modifier modifier4;
        x1 x1VarK;
        c1 c1VarA;
        boolean z7;
        Modifier modifier5;
        e1 e1Var3;
        BorderStroke borderStroke4;
        x1 x1Var4;
        Composer composerD = composer.D(1359693790);
        int i10 = i7 & 1;
        if (i10 != 0) {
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
                x1Var2 = x1Var;
                int i11 = composerD.changed(x1Var2) ? 32 : 16;
                i8 |= i11;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i11;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                c1Var2 = c1Var;
                int i12 = composerD.changed(c1Var2) ? 256 : 128;
                i8 |= i12;
            } else {
                c1Var2 = c1Var;
            }
            i8 |= i12;
        } else {
            c1Var2 = c1Var;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                e1VarC = e1Var;
                int i13 = composerD.changed(e1VarC) ? 2048 : 1024;
                i8 |= i13;
            } else {
                e1VarC = e1Var;
            }
            i8 |= i13;
        } else {
            e1VarC = e1Var;
        }
        int i14 = i7 & 16;
        if (i14 == 0) {
            if ((i6 & 24576) == 0) {
                borderStroke2 = borderStroke;
                i8 |= composerD.changed(borderStroke2) ? 16384 : 8192;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function3)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i8 |= i9;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        x1VarK = d1.f12938a.k(composerD, 6);
                        i8 &= -113;
                    } else {
                        x1VarK = x1Var2;
                    }
                    if ((i7 & 4) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -897;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 8) != 0) {
                        z7 = true;
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        i8 &= -7169;
                    } else {
                        z7 = true;
                    }
                    e1 e1Var4 = e1VarC;
                    modifier5 = modifier4;
                    e1Var3 = e1Var4;
                    if (i14 != 0) {
                        x1Var4 = x1VarK;
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                        x1Var4 = x1VarK;
                    }
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    e1Var3 = e1VarC;
                    borderStroke4 = borderStroke2;
                    modifier5 = modifier2;
                    x1Var4 = x1Var2;
                    c1VarA = c1Var2;
                    z7 = true;
                }
                composerD.J();
                if (d.P()) {
                    d.Y(1359693790, i8, -1, "androidx.compose.material3.Card (Card.kt:86)");
                }
                pd.c(modifier5, x1Var4, c1VarA.a(z7), c1VarA.b(z7), 0.0f, e1Var3.f(z7, null, composerD, ((i8 >> 3) & 896) | 54).getValue().getValue(), borderStroke4, v.e(-97109725, z7, new a(function3), composerD, 54), composerD, (i8 & 14) | 12582912 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (3670016 & (i8 << 6)), 16);
                composerD = composerD;
                if (d.P()) {
                    d.X();
                }
                c1Var3 = c1VarA;
                x1Var3 = x1Var4;
                borderStroke3 = borderStroke4;
                e1Var2 = e1Var3;
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                c1Var3 = c1Var2;
                e1Var2 = e1VarC;
                borderStroke3 = borderStroke;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.i1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.g(modifier3, x1Var3, c1Var3, e1Var2, borderStroke3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        borderStroke2 = borderStroke;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.R(function3)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i8 |= i9;
        }
        if ((74899 & i8) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarK = d1.f12938a.k(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarK = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarA = d1.f12938a.a(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarA = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    z7 = true;
                    e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                    i8 &= -7169;
                } else {
                    z7 = true;
                }
                e1 e1Var5 = e1VarC;
                modifier5 = modifier4;
                e1Var3 = e1Var5;
                if (i14 != 0) {
                    x1Var4 = x1VarK;
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                    x1Var4 = x1VarK;
                }
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarK = d1.f12938a.k(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarK = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarA = d1.f12938a.a(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarA = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    z7 = true;
                    e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                    i8 &= -7169;
                } else {
                    z7 = true;
                }
                e1 e1Var6 = e1VarC;
                modifier5 = modifier4;
                e1Var3 = e1Var6;
                if (i14 != 0) {
                    x1Var4 = x1VarK;
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                    x1Var4 = x1VarK;
                }
            }
            composerD.J();
            if (d.P()) {
                d.Y(1359693790, i8, -1, "androidx.compose.material3.Card (Card.kt:86)");
            }
            pd.c(modifier5, x1Var4, c1VarA.a(z7), c1VarA.b(z7), 0.0f, e1Var3.f(z7, null, composerD, ((i8 >> 3) & 896) | 54).getValue().getValue(), borderStroke4, v.e(-97109725, z7, new a(function3), composerD, 54), composerD, (i8 & 14) | 12582912 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (3670016 & (i8 << 6)), 16);
            composerD = composerD;
            if (d.P()) {
                d.X();
            }
            c1Var3 = c1VarA;
            x1Var3 = x1Var4;
            borderStroke3 = borderStroke4;
            e1Var2 = e1Var3;
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            x1Var3 = x1Var2;
            c1Var3 = c1Var2;
            e1Var2 = e1VarC;
            borderStroke3 = borderStroke;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.i1
                public final Object invoke(Object obj, Object obj2) {
                    return j1.g(modifier3, x1Var3, c1Var3, e1Var2, borderStroke3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0111  */
    /* JADX WARN: Code duplicated, block: B:102:0x0113  */
    /* JADX WARN: Code duplicated, block: B:105:0x011c  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0157  */
    /* JADX WARN: Code duplicated, block: B:124:0x015c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0161  */
    /* JADX WARN: Code duplicated, block: B:130:0x016e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0177  */
    /* JADX WARN: Code duplicated, block: B:134:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0198  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:149:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:154:0x0240  */
    /* JADX WARN: Code duplicated, block: B:156:0x024c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0261  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    public static final void f(final Function0<Unit> function0, Modifier modifier, boolean z6, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, m mVar, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        int i9;
        boolean z7;
        int i10;
        x1 x1VarK;
        c1 c1Var2;
        int i11;
        BorderStroke borderStroke2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z8;
        boolean z9;
        Composer composer2;
        final e1 e1Var2;
        final Modifier modifier3;
        final boolean z10;
        final x1 x1Var2;
        final c1 c1Var3;
        final BorderStroke borderStroke3;
        final m mVar2;
        d3 d3VarF;
        c1 c1VarA;
        Composer composer3;
        e1 e1VarC;
        BorderStroke borderStroke4;
        Modifier modifier4;
        x1 x1Var3;
        BorderStroke borderStroke5;
        int i16;
        boolean z11;
        m mVar3;
        m mVar4;
        Object objO;
        Composer composerD = composer.D(2136075085);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function0) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i17 = i7 & 2;
        if (i17 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        x1VarK = x1Var;
                        int i18 = composerD.changed(x1VarK) ? 2048 : 1024;
                        i8 |= i18;
                    } else {
                        x1VarK = x1Var;
                    }
                    i8 |= i18;
                } else {
                    x1VarK = x1Var;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        c1Var2 = c1Var;
                        int i19 = composerD.changed(c1Var2) ? 16384 : 8192;
                        i8 |= i19;
                    } else {
                        c1Var2 = c1Var;
                    }
                    i8 |= i19;
                } else {
                    c1Var2 = c1Var;
                }
                if ((196608 & i6) != 0) {
                    i8 |= ((i7 & 32) == 0 || !composerD.changed(e1Var)) ? 65536 : 131072;
                }
                i11 = i7 & 64;
                if (i11 != 0) {
                    if ((1572864 & i6) == 0) {
                        borderStroke2 = borderStroke;
                        if (composerD.changed(borderStroke2)) {
                            i12 = 1048576;
                        } else {
                            i12 = 524288;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 128;
                    if (i13 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.changed(mVar)) {
                            i14 = 8388608;
                        } else {
                            i14 = 4194304;
                        }
                        i8 |= i14;
                    }
                    if ((i7 & 256) != 0) {
                        i8 |= 100663296;
                    } else if ((i6 & 100663296) == 0) {
                        if (composerD.R(function3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i8 |= i15;
                    }
                    z8 = true;
                    if ((38347923 & i8) != 38347922) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if (composerD.g(z9, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i9 != 0) {
                                z7 = true;
                            }
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                                x1VarK = d1.f12938a.k(composerD, 6);
                            }
                            if ((i7 & 16) != 0) {
                                c1VarA = d1.f12938a.a(composerD, 6);
                                i8 &= -57345;
                            } else {
                                c1VarA = c1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                                composer3 = composerD;
                                i8 &= -458753;
                            } else {
                                composer3 = composerD;
                                e1VarC = e1Var;
                            }
                            if (i11 != 0) {
                                borderStroke4 = null;
                            } else {
                                borderStroke4 = borderStroke;
                            }
                            if (i13 != 0) {
                                Modifier modifier5 = modifier2;
                                i16 = i8;
                                mVar3 = null;
                                modifier4 = modifier5;
                                x1Var3 = x1VarK;
                                borderStroke5 = borderStroke4;
                                z11 = z7;
                            } else {
                                modifier4 = modifier2;
                                x1Var3 = x1VarK;
                                borderStroke5 = borderStroke4;
                                i16 = i8;
                                z11 = z7;
                            }
                            composer3.J();
                            if (d.P()) {
                                d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                            }
                            if (mVar3 == null) {
                                composer3.v(1577885006);
                                objO = composer3.O();
                                if (objO == Composer.INSTANCE.a()) {
                                    objO = l.a();
                                    composer3.I(objO);
                                }
                                mVar4 = (m) objO;
                                composer3.t();
                            } else {
                                composer3.v(-226195799);
                                composer3.t();
                                mVar4 = mVar3;
                            }
                            composer2 = composer3;
                            pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                            if (d.P()) {
                                d.X();
                            }
                            c1Var3 = c1VarA;
                            e1Var2 = e1VarC;
                            mVar2 = mVar3;
                            modifier3 = modifier4;
                            z10 = z11;
                            x1Var2 = x1Var3;
                            borderStroke3 = borderStroke5;
                        } else {
                            composerD.r();
                            if ((i7 & 8) != 0) {
                                i8 &= -7169;
                            }
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            x1Var3 = x1VarK;
                            c1VarA = c1Var2;
                            z8 = true;
                            borderStroke5 = borderStroke2;
                            composer3 = composerD;
                            modifier4 = modifier2;
                            z11 = z7;
                            e1VarC = e1Var;
                            i16 = i8;
                        }
                        mVar3 = mVar;
                        composer3.J();
                        if (d.P()) {
                            d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                        }
                        if (mVar3 == null) {
                            composer3.v(1577885006);
                            objO = composer3.O();
                            if (objO == Composer.INSTANCE.a()) {
                                objO = l.a();
                                composer3.I(objO);
                            }
                            mVar4 = (m) objO;
                            composer3.t();
                        } else {
                            composer3.v(-226195799);
                            composer3.t();
                            mVar4 = mVar3;
                        }
                        composer2 = composer3;
                        pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                        if (d.P()) {
                            d.X();
                        }
                        c1Var3 = c1VarA;
                        e1Var2 = e1VarC;
                        mVar2 = mVar3;
                        modifier3 = modifier4;
                        z10 = z11;
                        x1Var2 = x1Var3;
                        borderStroke3 = borderStroke5;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        e1Var2 = e1Var;
                        modifier3 = modifier2;
                        z10 = z7;
                        x1Var2 = x1VarK;
                        c1Var3 = c1Var2;
                        borderStroke3 = borderStroke;
                        mVar2 = mVar;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f1
                            public final Object invoke(Object obj, Object obj2) {
                                return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 1572864;
                borderStroke2 = borderStroke;
                i13 = i7 & 128;
                if (i13 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                z8 = true;
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier6 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier6;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier7 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier7;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1577885006);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = l.a();
                            composer3.I(objO);
                        }
                        mVar4 = (m) objO;
                        composer3.t();
                    } else {
                        composer3.v(-226195799);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    composer2 = composer3;
                    pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                    if (d.P()) {
                        d.X();
                    }
                    c1Var3 = c1VarA;
                    e1Var2 = e1VarC;
                    mVar2 = mVar3;
                    modifier3 = modifier4;
                    z10 = z11;
                    x1Var2 = x1Var3;
                    borderStroke3 = borderStroke5;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e1Var2 = e1Var;
                    modifier3 = modifier2;
                    z10 = z7;
                    x1Var2 = x1VarK;
                    c1Var3 = c1Var2;
                    borderStroke3 = borderStroke;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f1
                        public final Object invoke(Object obj, Object obj2) {
                            return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z7 = z6;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarK = x1Var;
                    if (composerD.changed(x1VarK)) {
                    }
                    i8 |= i18;
                } else {
                    x1VarK = x1Var;
                }
                i8 |= i18;
            } else {
                x1VarK = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    c1Var2 = c1Var;
                    if (composerD.changed(c1Var2)) {
                    }
                    i8 |= i19;
                } else {
                    c1Var2 = c1Var;
                }
                i8 |= i19;
            } else {
                c1Var2 = c1Var;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !composerD.changed(e1Var)) ? 65536 : 131072;
            }
            i11 = i7 & 64;
            if (i11 != 0) {
                if ((1572864 & i6) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerD.changed(borderStroke2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 128;
                if (i13 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                z8 = true;
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier8 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier8;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier9 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier9;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1577885006);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = l.a();
                            composer3.I(objO);
                        }
                        mVar4 = (m) objO;
                        composer3.t();
                    } else {
                        composer3.v(-226195799);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    composer2 = composer3;
                    pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                    if (d.P()) {
                        d.X();
                    }
                    c1Var3 = c1VarA;
                    e1Var2 = e1VarC;
                    mVar2 = mVar3;
                    modifier3 = modifier4;
                    z10 = z11;
                    x1Var2 = x1Var3;
                    borderStroke3 = borderStroke5;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e1Var2 = e1Var;
                    modifier3 = modifier2;
                    z10 = z7;
                    x1Var2 = x1VarK;
                    c1Var3 = c1Var2;
                    borderStroke3 = borderStroke;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f1
                        public final Object invoke(Object obj, Object obj2) {
                            return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            borderStroke2 = borderStroke;
            i13 = i7 & 128;
            if (i13 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            z8 = true;
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier10 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier10;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier11 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier11;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                }
                if (mVar3 == null) {
                    composer3.v(1577885006);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = l.a();
                        composer3.I(objO);
                    }
                    mVar4 = (m) objO;
                    composer3.t();
                } else {
                    composer3.v(-226195799);
                    composer3.t();
                    mVar4 = mVar3;
                }
                composer2 = composer3;
                pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                if (d.P()) {
                    d.X();
                }
                c1Var3 = c1VarA;
                e1Var2 = e1VarC;
                mVar2 = mVar3;
                modifier3 = modifier4;
                z10 = z11;
                x1Var2 = x1Var3;
                borderStroke3 = borderStroke5;
            } else {
                composer2 = composerD;
                composer2.r();
                e1Var2 = e1Var;
                modifier3 = modifier2;
                z10 = z7;
                x1Var2 = x1VarK;
                c1Var3 = c1Var2;
                borderStroke3 = borderStroke;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    x1VarK = x1Var;
                    if (composerD.changed(x1VarK)) {
                    }
                    i8 |= i18;
                } else {
                    x1VarK = x1Var;
                }
                i8 |= i18;
            } else {
                x1VarK = x1Var;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    c1Var2 = c1Var;
                    if (composerD.changed(c1Var2)) {
                    }
                    i8 |= i19;
                } else {
                    c1Var2 = c1Var;
                }
                i8 |= i19;
            } else {
                c1Var2 = c1Var;
            }
            if ((196608 & i6) != 0) {
                i8 |= ((i7 & 32) == 0 || !composerD.changed(e1Var)) ? 65536 : 131072;
            }
            i11 = i7 & 64;
            if (i11 != 0) {
                if ((1572864 & i6) == 0) {
                    borderStroke2 = borderStroke;
                    if (composerD.changed(borderStroke2)) {
                        i12 = 1048576;
                    } else {
                        i12 = 524288;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 128;
                if (i13 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.changed(mVar)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i8 |= i14;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i8 |= i15;
                }
                z8 = true;
                if ((38347923 & i8) != 38347922) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier12 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier12;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i9 != 0) {
                            z7 = true;
                        }
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                            x1VarK = d1.f12938a.k(composerD, 6);
                        }
                        if ((i7 & 16) != 0) {
                            c1VarA = d1.f12938a.a(composerD, 6);
                            i8 &= -57345;
                        } else {
                            c1VarA = c1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                            composer3 = composerD;
                            i8 &= -458753;
                        } else {
                            composer3 = composerD;
                            e1VarC = e1Var;
                        }
                        if (i11 != 0) {
                            borderStroke4 = null;
                        } else {
                            borderStroke4 = borderStroke;
                        }
                        if (i13 != 0) {
                            Modifier modifier13 = modifier2;
                            i16 = i8;
                            mVar3 = null;
                            modifier4 = modifier13;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            z11 = z7;
                        } else {
                            modifier4 = modifier2;
                            x1Var3 = x1VarK;
                            borderStroke5 = borderStroke4;
                            i16 = i8;
                            z11 = z7;
                            mVar3 = mVar;
                        }
                    }
                    composer3.J();
                    if (d.P()) {
                        d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                    }
                    if (mVar3 == null) {
                        composer3.v(1577885006);
                        objO = composer3.O();
                        if (objO == Composer.INSTANCE.a()) {
                            objO = l.a();
                            composer3.I(objO);
                        }
                        mVar4 = (m) objO;
                        composer3.t();
                    } else {
                        composer3.v(-226195799);
                        composer3.t();
                        mVar4 = mVar3;
                    }
                    composer2 = composer3;
                    pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                    if (d.P()) {
                        d.X();
                    }
                    c1Var3 = c1VarA;
                    e1Var2 = e1VarC;
                    mVar2 = mVar3;
                    modifier3 = modifier4;
                    z10 = z11;
                    x1Var2 = x1Var3;
                    borderStroke3 = borderStroke5;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    e1Var2 = e1Var;
                    modifier3 = modifier2;
                    z10 = z7;
                    x1Var2 = x1VarK;
                    c1Var3 = c1Var2;
                    borderStroke3 = borderStroke;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f1
                        public final Object invoke(Object obj, Object obj2) {
                            return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            borderStroke2 = borderStroke;
            i13 = i7 & 128;
            if (i13 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            z8 = true;
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier14 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier14;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier15 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier15;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                }
                if (mVar3 == null) {
                    composer3.v(1577885006);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = l.a();
                        composer3.I(objO);
                    }
                    mVar4 = (m) objO;
                    composer3.t();
                } else {
                    composer3.v(-226195799);
                    composer3.t();
                    mVar4 = mVar3;
                }
                composer2 = composer3;
                pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                if (d.P()) {
                    d.X();
                }
                c1Var3 = c1VarA;
                e1Var2 = e1VarC;
                mVar2 = mVar3;
                modifier3 = modifier4;
                z10 = z11;
                x1Var2 = x1Var3;
                borderStroke3 = borderStroke5;
            } else {
                composer2 = composerD;
                composer2.r();
                e1Var2 = e1Var;
                modifier3 = modifier2;
                z10 = z7;
                x1Var2 = x1VarK;
                c1Var3 = c1Var2;
                borderStroke3 = borderStroke;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z7 = z6;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                x1VarK = x1Var;
                if (composerD.changed(x1VarK)) {
                }
                i8 |= i18;
            } else {
                x1VarK = x1Var;
            }
            i8 |= i18;
        } else {
            x1VarK = x1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                c1Var2 = c1Var;
                if (composerD.changed(c1Var2)) {
                }
                i8 |= i19;
            } else {
                c1Var2 = c1Var;
            }
            i8 |= i19;
        } else {
            c1Var2 = c1Var;
        }
        if ((196608 & i6) != 0) {
            i8 |= ((i7 & 32) == 0 || !composerD.changed(e1Var)) ? 65536 : 131072;
        }
        i11 = i7 & 64;
        if (i11 != 0) {
            if ((1572864 & i6) == 0) {
                borderStroke2 = borderStroke;
                if (composerD.changed(borderStroke2)) {
                    i12 = 1048576;
                } else {
                    i12 = 524288;
                }
                i8 |= i12;
            }
            i13 = i7 & 128;
            if (i13 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.changed(mVar)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i8 |= i14;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i8 |= i15;
            }
            z8 = true;
            if ((38347923 & i8) != 38347922) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier16 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier16;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i9 != 0) {
                        z7 = true;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                        x1VarK = d1.f12938a.k(composerD, 6);
                    }
                    if ((i7 & 16) != 0) {
                        c1VarA = d1.f12938a.a(composerD, 6);
                        i8 &= -57345;
                    } else {
                        c1VarA = c1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                        composer3 = composerD;
                        i8 &= -458753;
                    } else {
                        composer3 = composerD;
                        e1VarC = e1Var;
                    }
                    if (i11 != 0) {
                        borderStroke4 = null;
                    } else {
                        borderStroke4 = borderStroke;
                    }
                    if (i13 != 0) {
                        Modifier modifier17 = modifier2;
                        i16 = i8;
                        mVar3 = null;
                        modifier4 = modifier17;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        z11 = z7;
                    } else {
                        modifier4 = modifier2;
                        x1Var3 = x1VarK;
                        borderStroke5 = borderStroke4;
                        i16 = i8;
                        z11 = z7;
                        mVar3 = mVar;
                    }
                }
                composer3.J();
                if (d.P()) {
                    d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
                }
                if (mVar3 == null) {
                    composer3.v(1577885006);
                    objO = composer3.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = l.a();
                        composer3.I(objO);
                    }
                    mVar4 = (m) objO;
                    composer3.t();
                } else {
                    composer3.v(-226195799);
                    composer3.t();
                    mVar4 = mVar3;
                }
                composer2 = composer3;
                pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
                if (d.P()) {
                    d.X();
                }
                c1Var3 = c1VarA;
                e1Var2 = e1VarC;
                mVar2 = mVar3;
                modifier3 = modifier4;
                z10 = z11;
                x1Var2 = x1Var3;
                borderStroke3 = borderStroke5;
            } else {
                composer2 = composerD;
                composer2.r();
                e1Var2 = e1Var;
                modifier3 = modifier2;
                z10 = z7;
                x1Var2 = x1VarK;
                c1Var3 = c1Var2;
                borderStroke3 = borderStroke;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        borderStroke2 = borderStroke;
        i13 = i7 & 128;
        if (i13 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.changed(mVar)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i8 |= i14;
        }
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (composerD.R(function3)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i8 |= i15;
        }
        z8 = true;
        if ((38347923 & i8) != 38347922) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (composerD.g(z9, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    x1VarK = d1.f12938a.k(composerD, 6);
                }
                if ((i7 & 16) != 0) {
                    c1VarA = d1.f12938a.a(composerD, 6);
                    i8 &= -57345;
                } else {
                    c1VarA = c1Var2;
                }
                if ((i7 & 32) != 0) {
                    e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                    composer3 = composerD;
                    i8 &= -458753;
                } else {
                    composer3 = composerD;
                    e1VarC = e1Var;
                }
                if (i11 != 0) {
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                }
                if (i13 != 0) {
                    Modifier modifier18 = modifier2;
                    i16 = i8;
                    mVar3 = null;
                    modifier4 = modifier18;
                    x1Var3 = x1VarK;
                    borderStroke5 = borderStroke4;
                    z11 = z7;
                } else {
                    modifier4 = modifier2;
                    x1Var3 = x1VarK;
                    borderStroke5 = borderStroke4;
                    i16 = i8;
                    z11 = z7;
                    mVar3 = mVar;
                }
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i9 != 0) {
                    z7 = true;
                }
                if ((i7 & 8) != 0) {
                    i8 &= -7169;
                    x1VarK = d1.f12938a.k(composerD, 6);
                }
                if ((i7 & 16) != 0) {
                    c1VarA = d1.f12938a.a(composerD, 6);
                    i8 &= -57345;
                } else {
                    c1VarA = c1Var2;
                }
                if ((i7 & 32) != 0) {
                    e1VarC = d1.f12938a.c(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerD, 1572864, 63);
                    composer3 = composerD;
                    i8 &= -458753;
                } else {
                    composer3 = composerD;
                    e1VarC = e1Var;
                }
                if (i11 != 0) {
                    borderStroke4 = null;
                } else {
                    borderStroke4 = borderStroke;
                }
                if (i13 != 0) {
                    Modifier modifier19 = modifier2;
                    i16 = i8;
                    mVar3 = null;
                    modifier4 = modifier19;
                    x1Var3 = x1VarK;
                    borderStroke5 = borderStroke4;
                    z11 = z7;
                } else {
                    modifier4 = modifier2;
                    x1Var3 = x1VarK;
                    borderStroke5 = borderStroke4;
                    i16 = i8;
                    z11 = z7;
                    mVar3 = mVar;
                }
            }
            composer3.J();
            if (d.P()) {
                d.Y(2136075085, i16, -1, "androidx.compose.material3.Card (Card.kt:145)");
            }
            if (mVar3 == null) {
                composer3.v(1577885006);
                objO = composer3.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = l.a();
                    composer3.I(objO);
                }
                mVar4 = (m) objO;
                composer3.t();
            } else {
                composer3.v(-226195799);
                composer3.t();
                mVar4 = mVar3;
            }
            composer2 = composer3;
            pd.e(function0, modifier4, z11, x1Var3, c1VarA.a(z11), c1VarA.b(z11), 0.0f, e1VarC.f(z11, mVar4, composer3, ((i16 >> 6) & 14) | ((i16 >> 9) & 896)).getValue().getValue(), borderStroke5, mVar4, v.e(-1347531112, z8, new b(function3), composer3, 54), composer2, (i16 & 8190) | (234881024 & (i16 << 6)), 6, 64);
            if (d.P()) {
                d.X();
            }
            c1Var3 = c1VarA;
            e1Var2 = e1VarC;
            mVar2 = mVar3;
            modifier3 = modifier4;
            z10 = z11;
            x1Var2 = x1Var3;
            borderStroke3 = borderStroke5;
        } else {
            composer2 = composerD;
            composer2.r();
            e1Var2 = e1Var;
            modifier3 = modifier2;
            z10 = z7;
            x1Var2 = x1VarK;
            c1Var3 = c1Var2;
            borderStroke3 = borderStroke;
            mVar2 = mVar;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.f1
                public final Object invoke(Object obj, Object obj2) {
                    return j1.h(function0, modifier3, z10, x1Var2, c1Var3, e1Var2, borderStroke3, mVar2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, Function3 function3, int i6, int i7, Composer composer, int i8) {
        e(modifier, x1Var, c1Var, e1Var, borderStroke, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function0 function0, Modifier modifier, boolean z6, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, m mVar, Function3 function3, int i6, int i7, Composer composer, int i8) {
        f(function0, modifier, z6, x1Var, c1Var, e1Var, borderStroke, mVar, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014d  */
    /* JADX WARN: Code duplicated, block: B:103:0x015b  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00da  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    public static final void i(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        x1 x1Var2;
        c1 c1Var2;
        e1 e1Var2;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final x1 x1Var3;
        final c1 c1Var3;
        final e1 e1Var3;
        d3 d3VarF;
        Modifier modifier4;
        x1 x1VarI;
        c1 c1VarD;
        Composer composer3;
        x1 x1Var4;
        c1 c1Var4;
        e1 e1VarE;
        Modifier modifier5;
        Composer composerD = composer.D(-1464672362);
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
                x1Var2 = x1Var;
                int i10 = composerD.changed(x1Var2) ? 32 : 16;
                i8 |= i10;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i10;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                c1Var2 = c1Var;
                int i11 = composerD.changed(c1Var2) ? 256 : 128;
                i8 |= i11;
            } else {
                c1Var2 = c1Var;
            }
            i8 |= i11;
        } else {
            c1Var2 = c1Var;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                e1Var2 = e1Var;
                int i12 = composerD.changed(e1Var2) ? 2048 : 1024;
                i8 |= i12;
            } else {
                e1Var2 = e1Var;
            }
            i8 |= i12;
        } else {
            e1Var2 = e1Var;
        }
        if ((i7 & 16) == 0) {
            if ((i6 & 24576) == 0) {
                i8 |= composerD.R(function3) ? 16384 : 8192;
            }
            if ((i8 & 9363) != 9362) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i9 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        x1VarI = d1.f12938a.i(composerD, 6);
                        i8 &= -113;
                    } else {
                        x1VarI = x1Var2;
                    }
                    if ((i7 & 4) != 0) {
                        c1VarD = d1.f12938a.d(composerD, 6);
                        i8 &= -897;
                    } else {
                        c1VarD = c1Var2;
                    }
                    if ((i7 & 8) != 0) {
                        composer3 = composerD;
                        i8 &= -7169;
                        modifier5 = modifier4;
                        x1Var4 = x1VarI;
                        c1Var4 = c1VarD;
                        e1VarE = d1.f12938a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                    } else {
                        composer3 = composerD;
                        x1Var4 = x1VarI;
                        c1Var4 = c1VarD;
                        e1VarE = e1Var2;
                        modifier5 = modifier4;
                    }
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    x1Var4 = x1Var2;
                    c1Var4 = c1Var2;
                    e1VarE = e1Var2;
                    composer3 = composerD;
                    modifier5 = modifier2;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1464672362, i8, -1, "androidx.compose.material3.ElevatedCard (Card.kt:197)");
                }
                Composer composer4 = composer3;
                e(modifier5, x1Var4, c1Var4, e1VarE, null, function3, composer4, (i8 & 14) | 24576 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168) | ((i8 << 3) & 458752), 0);
                composer2 = composer4;
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier5;
                x1Var3 = x1Var4;
                c1Var3 = c1Var4;
                e1Var3 = e1VarE;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                c1Var3 = c1Var2;
                e1Var3 = e1Var2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.h1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.j(modifier3, x1Var3, c1Var3, e1Var3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        if ((i8 & 9363) != 9362) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarI = d1.f12938a.i(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarI = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarD = d1.f12938a.d(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarD = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    composer3 = composerD;
                    i8 &= -7169;
                    modifier5 = modifier4;
                    x1Var4 = x1VarI;
                    c1Var4 = c1VarD;
                    e1VarE = d1.f12938a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                } else {
                    composer3 = composerD;
                    x1Var4 = x1VarI;
                    c1Var4 = c1VarD;
                    e1VarE = e1Var2;
                    modifier5 = modifier4;
                }
            } else {
                if (i9 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarI = d1.f12938a.i(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarI = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarD = d1.f12938a.d(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarD = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    composer3 = composerD;
                    i8 &= -7169;
                    modifier5 = modifier4;
                    x1Var4 = x1VarI;
                    c1Var4 = c1VarD;
                    e1VarE = d1.f12938a.e(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                } else {
                    composer3 = composerD;
                    x1Var4 = x1VarI;
                    c1Var4 = c1VarD;
                    e1VarE = e1Var2;
                    modifier5 = modifier4;
                }
            }
            composer3.J();
            if (d.P()) {
                d.Y(-1464672362, i8, -1, "androidx.compose.material3.ElevatedCard (Card.kt:197)");
            }
            Composer composer5 = composer3;
            e(modifier5, x1Var4, c1Var4, e1VarE, null, function3, composer5, (i8 & 14) | 24576 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896) | (i8 & 7168) | ((i8 << 3) & 458752), 0);
            composer2 = composer5;
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier5;
            x1Var3 = x1Var4;
            c1Var3 = c1Var4;
            e1Var3 = e1VarE;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            x1Var3 = x1Var2;
            c1Var3 = c1Var2;
            e1Var3 = e1Var2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.h1
                public final Object invoke(Object obj, Object obj2) {
                    return j1.j(modifier3, x1Var3, c1Var3, e1Var3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, Function3 function3, int i6, int i7, Composer composer, int i8) {
        i(modifier, x1Var, c1Var, e1Var, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0114  */
    /* JADX WARN: Code duplicated, block: B:102:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:106:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x0154  */
    /* JADX WARN: Code duplicated, block: B:114:0x0163  */
    /* JADX WARN: Code duplicated, block: B:117:0x017d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0186  */
    /* JADX WARN: Code duplicated, block: B:122:0x0196  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:97:0x0106  */
    /* JADX WARN: Code duplicated, block: B:98:0x010f  */
    public static final void k(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        Modifier modifier2;
        int i8;
        x1 x1Var2;
        c1 c1Var2;
        e1 e1VarN;
        BorderStroke borderStroke2;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final x1 x1Var3;
        final c1 c1Var3;
        final e1 e1Var2;
        final BorderStroke borderStroke3;
        d3 d3VarF;
        Modifier modifier4;
        x1 x1VarJ;
        c1 c1VarM;
        int i9;
        Composer composer3;
        BorderStroke borderStrokeL;
        e1 e1Var3;
        Composer composerD = composer.D(-1945643296);
        int i10 = i7 & 1;
        if (i10 != 0) {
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
                x1Var2 = x1Var;
                int i11 = composerD.changed(x1Var2) ? 32 : 16;
                i8 |= i11;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i11;
        } else {
            x1Var2 = x1Var;
        }
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                c1Var2 = c1Var;
                int i12 = composerD.changed(c1Var2) ? 256 : 128;
                i8 |= i12;
            } else {
                c1Var2 = c1Var;
            }
            i8 |= i12;
        } else {
            c1Var2 = c1Var;
        }
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                e1VarN = e1Var;
                int i13 = composerD.changed(e1VarN) ? 2048 : 1024;
                i8 |= i13;
            } else {
                e1VarN = e1Var;
            }
            i8 |= i13;
        } else {
            e1VarN = e1Var;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                borderStroke2 = borderStroke;
                int i14 = composerD.changed(borderStroke2) ? 16384 : 8192;
                i8 |= i14;
            } else {
                borderStroke2 = borderStroke;
            }
            i8 |= i14;
        } else {
            borderStroke2 = borderStroke;
        }
        if ((i7 & 32) == 0) {
            if ((i6 & 196608) == 0) {
                i8 |= composerD.R(function3) ? 131072 : 65536;
            }
            if ((74899 & i8) != 74898) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0 || composerD.s()) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 2) != 0) {
                        x1VarJ = d1.f12938a.j(composerD, 6);
                        i8 &= -113;
                    } else {
                        x1VarJ = x1Var2;
                    }
                    if ((i7 & 4) != 0) {
                        c1VarM = d1.f12938a.m(composerD, 6);
                        i8 &= -897;
                    } else {
                        c1VarM = c1Var2;
                    }
                    if ((i7 & 8) != 0) {
                        composer3 = composerD;
                        i8 &= -7169;
                        i9 = 1;
                        e1VarN = d1.f12938a.n(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                    } else {
                        i9 = 1;
                        composer3 = composerD;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                        borderStrokeL = d1.f12938a.l(false, composer3, 48, i9);
                    } else {
                        borderStrokeL = borderStroke;
                    }
                    e1Var3 = e1VarN;
                } else {
                    composerD.r();
                    if ((i7 & 2) != 0) {
                        i8 &= -113;
                    }
                    if ((i7 & 4) != 0) {
                        i8 &= -897;
                    }
                    if ((i7 & 8) != 0) {
                        i8 &= -7169;
                    }
                    if ((i7 & 16) != 0) {
                        i8 &= -57345;
                    }
                    x1VarJ = x1Var2;
                    c1VarM = c1Var2;
                    e1Var3 = e1VarN;
                    borderStrokeL = borderStroke2;
                    composer3 = composerD;
                    modifier4 = modifier2;
                }
                composer3.J();
                if (d.P()) {
                    d.Y(-1945643296, i8, -1, "androidx.compose.material3.OutlinedCard (Card.kt:298)");
                }
                Composer composer4 = composer3;
                e(modifier4, x1VarJ, c1VarM, e1Var3, borderStrokeL, function3, composer4, 524286 & i8, 0);
                composer2 = composer4;
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                x1Var3 = x1VarJ;
                c1Var3 = c1VarM;
                e1Var2 = e1Var3;
                borderStroke3 = borderStrokeL;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                c1Var3 = c1Var2;
                e1Var2 = e1VarN;
                borderStroke3 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.g1
                    public final Object invoke(Object obj, Object obj2) {
                        return j1.l(modifier3, x1Var3, c1Var3, e1Var2, borderStroke3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 196608;
        if ((74899 & i8) != 74898) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarJ = d1.f12938a.j(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarJ = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarM = d1.f12938a.m(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarM = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    composer3 = composerD;
                    i8 &= -7169;
                    i9 = 1;
                    e1VarN = d1.f12938a.n(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                } else {
                    i9 = 1;
                    composer3 = composerD;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    borderStrokeL = d1.f12938a.l(false, composer3, 48, i9);
                } else {
                    borderStrokeL = borderStroke;
                }
                e1Var3 = e1VarN;
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 2) != 0) {
                    x1VarJ = d1.f12938a.j(composerD, 6);
                    i8 &= -113;
                } else {
                    x1VarJ = x1Var2;
                }
                if ((i7 & 4) != 0) {
                    c1VarM = d1.f12938a.m(composerD, 6);
                    i8 &= -897;
                } else {
                    c1VarM = c1Var2;
                }
                if ((i7 & 8) != 0) {
                    composer3 = composerD;
                    i8 &= -7169;
                    i9 = 1;
                    e1VarN = d1.f12938a.n(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composer3, 1572864, 63);
                } else {
                    i9 = 1;
                    composer3 = composerD;
                }
                if ((i7 & 16) != 0) {
                    i8 &= -57345;
                    borderStrokeL = d1.f12938a.l(false, composer3, 48, i9);
                } else {
                    borderStrokeL = borderStroke;
                }
                e1Var3 = e1VarN;
            }
            composer3.J();
            if (d.P()) {
                d.Y(-1945643296, i8, -1, "androidx.compose.material3.OutlinedCard (Card.kt:298)");
            }
            Composer composer5 = composer3;
            e(modifier4, x1VarJ, c1VarM, e1Var3, borderStrokeL, function3, composer5, 524286 & i8, 0);
            composer2 = composer5;
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            x1Var3 = x1VarJ;
            c1Var3 = c1VarM;
            e1Var2 = e1Var3;
            borderStroke3 = borderStrokeL;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            x1Var3 = x1Var2;
            c1Var3 = c1Var2;
            e1Var2 = e1VarN;
            borderStroke3 = borderStroke;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.g1
                public final Object invoke(Object obj, Object obj2) {
                    return j1.l(modifier3, x1Var3, c1Var3, e1Var2, borderStroke3, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Modifier modifier, x1 x1Var, c1 c1Var, e1 e1Var, BorderStroke borderStroke, Function3 function3, int i6, int i7, Composer composer, int i8) {
        k(modifier, x1Var, c1Var, e1Var, borderStroke, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
