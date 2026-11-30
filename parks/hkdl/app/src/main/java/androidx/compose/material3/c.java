package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.v2;
import androidx.compose.material3.c;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import p005g1.a8;
import p005g1.f8;
import p005g1.u6;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import s1.v;
import u3.p;
import z.a1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0090\u0001\u0010\"\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0002\b H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058 X \u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00078 X \u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0001*¨\u0006+"}, d2 = {"Landroidx/compose/material3/c;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/material3/b;", "type", "", "enabled", "k", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Z)Landroidx/compose/ui/Modifier;", "matchAnchorWidth", "h", "(Landroidx/compose/ui/Modifier;Z)Landroidx/compose/ui/Modifier;", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/v2;", "scrollState", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lu3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/v2;ZLandroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "j", "()Ljava/lang/String;", "anchorType", "i", "()Z", "alwaysFocusable", "Landroidx/compose/material3/d;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,1537:1\n1282#2,6:1538\n1282#2,6:1545\n1282#2,6:1551\n1282#2,6:1557\n1282#2,6:1563\n75#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n*L\n325#1:1538,6\n330#1:1545,6\n334#1:1551,6\n338#1:1557,6\n340#1:1563,6\n326#1:1544\n*E\n"})
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4404a = 0;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Modifier f4406b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4407c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f4408d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o1<f2> f4409e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ v2 f4410f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x1 f4411g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f4412h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f4413i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f4414j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ BorderStroke f4415k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f4416l;

        /* JADX WARN: Multi-variable type inference failed */
        a(Modifier modifier, boolean z6, a1<Boolean> a1Var, o1<f2> o1Var, v2 v2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f4406b = modifier;
            this.f4407c = z6;
            this.f4408d = a1Var;
            this.f4409e = o1Var;
            this.f4410f = v2Var;
            this.f4411g = x1Var;
            this.f4412h = j6;
            this.f4413i = f6;
            this.f4414j = f7;
            this.f4415k = borderStroke;
            this.f4416l = function3;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2063119149, i6, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.kt:355)");
            }
            f8.d(c.this.h(this.f4406b, this.f4407c), this.f4408d, this.f4409e, this.f4410f, this.f4411g, this.f4412h, this.f4413i, this.f4414j, this.f4415k, this.f4416l, composer, (a1.f24045d << 3) | 384);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(o1 o1Var) {
        Unit unit = Unit.INSTANCE;
        o1Var.setValue(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(o1 o1Var, p pVar, p pVar2) {
        o1Var.setValue(f2.b(f8.l(pVar, pVar2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(c cVar, boolean z6, Function0 function0, Modifier modifier, v2 v2Var, boolean z7, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, int i7, int i8, Composer composer, int i9) {
        cVar.d(z6, function0, modifier, v2Var, z7, x1Var, j6, f6, f7, borderStroke, function3, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0111  */
    /* JADX WARN: Code duplicated, block: B:102:0x0118  */
    /* JADX WARN: Code duplicated, block: B:104:0x011c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0126  */
    /* JADX WARN: Code duplicated, block: B:107:0x0129  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x0138  */
    /* JADX WARN: Code duplicated, block: B:114:0x013c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0144  */
    /* JADX WARN: Code duplicated, block: B:117:0x0147  */
    /* JADX WARN: Code duplicated, block: B:119:0x014c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0154  */
    /* JADX WARN: Code duplicated, block: B:125:0x015b  */
    /* JADX WARN: Code duplicated, block: B:127:0x015f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0167  */
    /* JADX WARN: Code duplicated, block: B:130:0x016a  */
    /* JADX WARN: Code duplicated, block: B:134:0x017a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0183  */
    /* JADX WARN: Code duplicated, block: B:141:0x018c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0194  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:159:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:163:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:165:0x01db  */
    /* JADX WARN: Code duplicated, block: B:168:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:169:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:172:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:174:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x0204  */
    /* JADX WARN: Code duplicated, block: B:177:0x0208  */
    /* JADX WARN: Code duplicated, block: B:178:0x020f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0213  */
    /* JADX WARN: Code duplicated, block: B:181:0x0224  */
    /* JADX WARN: Code duplicated, block: B:184:0x023c  */
    /* JADX WARN: Code duplicated, block: B:187:0x0250  */
    /* JADX WARN: Code duplicated, block: B:190:0x0275  */
    /* JADX WARN: Code duplicated, block: B:192:0x0285  */
    /* JADX WARN: Code duplicated, block: B:194:0x0296  */
    /* JADX WARN: Code duplicated, block: B:197:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:204:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:206:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:209:0x0315  */
    /* JADX WARN: Code duplicated, block: B:211:0x031b  */
    /* JADX WARN: Code duplicated, block: B:215:0x0386  */
    /* JADX WARN: Code duplicated, block: B:217:0x039a  */
    /* JADX WARN: Code duplicated, block: B:220:0x03af  */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x0107  */
    public final void d(final boolean z6, final Function0<Unit> function0, Modifier modifier, v2 v2Var, boolean z7, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        Function0<Unit> function1;
        int i10;
        Modifier modifier2;
        int i11;
        v2 v2Var2;
        int i12;
        boolean z8;
        int i13;
        final long jA;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z9;
        Composer composer2;
        final x1 x1Var2;
        final float f8;
        final Modifier modifier3;
        final v2 v2Var3;
        final boolean z10;
        final float f9;
        final BorderStroke borderStroke2;
        d3 d3VarF;
        Modifier modifier4;
        v2 v2VarD;
        x1 x1VarE;
        float f10;
        float fD;
        Modifier modifier5;
        float f11;
        long j7;
        x1 x1Var3;
        v2 v2Var4;
        float f12;
        boolean z11;
        Object objO;
        Composer.Companion companion;
        final o1 o1Var;
        u3.d dVar;
        int iB;
        Object objO2;
        a1 a1Var;
        Object objO3;
        final o1 o1Var2;
        boolean zChanged;
        Object objO4;
        Object objO5;
        int i24;
        int i25;
        Composer composerD = composer.D(-126848451);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i9 |= composerD.R(function1) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i6 & 384) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                if ((i6 & 3072) == 0) {
                    if ((i8 & 8) == 0) {
                        v2Var2 = v2Var;
                        int i26 = composerD.changed(v2Var2) ? 2048 : 1024;
                        i9 |= i26;
                    } else {
                        v2Var2 = v2Var;
                    }
                    i9 |= i26;
                } else {
                    v2Var2 = v2Var;
                }
                i12 = i8 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z8 = z7;
                        if (composerD.w(z8)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i9 |= i13;
                    }
                    if ((i6 & 196608) != 0) {
                        if ((i8 & 32) == 0 || !composerD.changed(x1Var)) {
                            i25 = 65536;
                        } else {
                            i25 = 131072;
                        }
                        i9 |= i25;
                    }
                    if ((i6 & 1572864) == 0) {
                        jA = j6;
                        if ((i8 & 64) == 0 || !composerD.A(jA)) {
                            i24 = 524288;
                        } else {
                            i24 = 1048576;
                        }
                        i9 |= i24;
                    } else {
                        jA = j6;
                    }
                    i14 = i8 & 128;
                    if (i14 != 0) {
                        i9 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.x(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 256;
                    if (i16 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.x(f7)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i9 |= i17;
                        }
                        i18 = i8 & 512;
                        if (i18 != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (composerD.changed(borderStroke)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = 268435456;
                                }
                                i9 |= i19;
                            }
                            if ((i8 & 1024) != 0) {
                                i20 = i7 | 6;
                            } else if ((i7 & 6) == 0) {
                                if (composerD.R(function3)) {
                                    i21 = 4;
                                } else {
                                    i21 = 2;
                                }
                                i20 = i7 | i21;
                            } else {
                                i20 = i7;
                            }
                            if ((i8 & 2048) != 0) {
                                if ((i7 & 48) == 0) {
                                    if (composerD.changed(this)) {
                                        i22 = 32;
                                    } else {
                                        i22 = 16;
                                    }
                                    i20 |= i22;
                                }
                                i23 = i20;
                                if ((i9 & 306783379) == 306783378 || (i23 & 19) != 18) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                if (composerD.g(z9, i9 & 1)) {
                                    composerD.S();
                                    if ((i6 & 1) != 0 || composerD.s()) {
                                        if (i10 != 0) {
                                            modifier4 = Modifier.INSTANCE;
                                        } else {
                                            modifier4 = modifier2;
                                        }
                                        if ((i8 & 8) != 0) {
                                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                            i9 &= -7169;
                                        } else {
                                            v2VarD = v2Var2;
                                        }
                                        if (i12 != 0) {
                                            z8 = true;
                                        }
                                        if ((i8 & 32) != 0) {
                                            x1VarE = a8.f12634a.e(composerD, 6);
                                            i9 &= -458753;
                                        } else {
                                            x1VarE = x1Var;
                                        }
                                        if ((i8 & 64) != 0) {
                                            jA = a8.f12634a.a(composerD, 6);
                                            i9 &= -3670017;
                                        }
                                        if (i14 != 0) {
                                            f10 = a8.f12634a.f();
                                        } else {
                                            f10 = f6;
                                        }
                                        if (i16 != 0) {
                                            fD = a8.f12634a.d();
                                        } else {
                                            fD = f7;
                                        }
                                        if (i18 != 0) {
                                            modifier5 = modifier4;
                                            f11 = f10;
                                            j7 = jA;
                                            x1Var3 = x1VarE;
                                            v2Var4 = v2VarD;
                                            f12 = fD;
                                            z11 = z8;
                                            borderStroke = null;
                                        } else {
                                            modifier5 = modifier4;
                                            f11 = f10;
                                            j7 = jA;
                                            x1Var3 = x1VarE;
                                            v2Var4 = v2VarD;
                                            f12 = fD;
                                        }
                                        composerD.J();
                                        if (androidx.compose.runtime.d.P()) {
                                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                        }
                                        objO = composerD.O();
                                        companion = Composer.INSTANCE;
                                        if (objO == companion.a()) {
                                            objO = d0.h(Unit.INSTANCE, d0.j());
                                            composerD.I(objO);
                                        }
                                        o1Var = (o1) objO;
                                        dVar = (u3.d) composerD.p(g1.f());
                                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                        if (z6) {
                                            composerD.v(629991660);
                                            objO5 = composerD.O();
                                            if (objO5 == companion.a()) {
                                                objO5 = new Function0() { // from class: g1.d6
                                                    public final Object invoke() {
                                                        return c.e(o1Var);
                                                    }
                                                };
                                                composerD.I(objO5);
                                            }
                                            f.d((Function0) objO5, composerD, 6);
                                            composerD.t();
                                        } else {
                                            composerD.v(630077189);
                                            composerD.t();
                                        }
                                        objO2 = composerD.O();
                                        if (objO2 == companion.a()) {
                                            objO2 = new a1(Boolean.FALSE);
                                            composerD.I(objO2);
                                        }
                                        a1Var = (a1) objO2;
                                        a1Var.h(Boolean.valueOf(z6));
                                        if (!((Boolean) a1Var.a()).booleanValue() || ((Boolean) a1Var.b()).booleanValue()) {
                                            composerD.v(630396489);
                                            objO3 = composerD.O();
                                            if (objO3 == companion.a()) {
                                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                                composerD.I(objO3);
                                            }
                                            o1Var2 = (o1) objO3;
                                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                                            objO4 = composerD.O();
                                            if (zChanged || objO4 == companion.a()) {
                                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                                    }
                                                }, 8, null);
                                                composerD.I(objO4);
                                            }
                                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                            composer2 = composerD;
                                            composer2.t();
                                        } else {
                                            composerD.v(631807237);
                                            composerD.t();
                                            composer2 = composerD;
                                        }
                                        if (androidx.compose.runtime.d.P()) {
                                            androidx.compose.runtime.d.X();
                                        }
                                        modifier3 = modifier5;
                                        z10 = z11;
                                        v2Var3 = v2Var4;
                                        x1Var2 = x1Var3;
                                        jA = j7;
                                        f8 = f11;
                                        f9 = f12;
                                        borderStroke2 = borderStroke;
                                    } else {
                                        composerD.r();
                                        if ((i8 & 8) != 0) {
                                            i9 &= -7169;
                                        }
                                        if ((i8 & 32) != 0) {
                                            i9 &= -458753;
                                        }
                                        if ((i8 & 64) != 0) {
                                            i9 &= -3670017;
                                        }
                                        x1Var3 = x1Var;
                                        f11 = f6;
                                        f12 = f7;
                                        j7 = jA;
                                        modifier5 = modifier2;
                                        v2Var4 = v2Var2;
                                    }
                                    z11 = z8;
                                    composerD.J();
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                    }
                                    objO = composerD.O();
                                    companion = Composer.INSTANCE;
                                    if (objO == companion.a()) {
                                        objO = d0.h(Unit.INSTANCE, d0.j());
                                        composerD.I(objO);
                                    }
                                    o1Var = (o1) objO;
                                    dVar = (u3.d) composerD.p(g1.f());
                                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                    if (z6) {
                                        composerD.v(629991660);
                                        objO5 = composerD.O();
                                        if (objO5 == companion.a()) {
                                            objO5 = new Function0() { // from class: g1.d6
                                                public final Object invoke() {
                                                    return c.e(o1Var);
                                                }
                                            };
                                            composerD.I(objO5);
                                        }
                                        f.d((Function0) objO5, composerD, 6);
                                        composerD.t();
                                    } else {
                                        composerD.v(630077189);
                                        composerD.t();
                                    }
                                    objO2 = composerD.O();
                                    if (objO2 == companion.a()) {
                                        objO2 = new a1(Boolean.FALSE);
                                        composerD.I(objO2);
                                    }
                                    a1Var = (a1) objO2;
                                    a1Var.h(Boolean.valueOf(z6));
                                    if (((Boolean) a1Var.a()).booleanValue()) {
                                        composerD.v(630396489);
                                        objO3 = composerD.O();
                                        if (objO3 == companion.a()) {
                                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                            composerD.I(objO3);
                                        }
                                        o1Var2 = (o1) objO3;
                                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                                        objO4 = composerD.O();
                                        if (zChanged) {
                                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            composerD.I(objO4);
                                        } else {
                                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            composerD.I(objO4);
                                        }
                                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                        composer2 = composerD;
                                        composer2.t();
                                    } else {
                                        composerD.v(630396489);
                                        objO3 = composerD.O();
                                        if (objO3 == companion.a()) {
                                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                            composerD.I(objO3);
                                        }
                                        o1Var2 = (o1) objO3;
                                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                                        objO4 = composerD.O();
                                        if (zChanged) {
                                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            composerD.I(objO4);
                                        } else {
                                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            composerD.I(objO4);
                                        }
                                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                        composer2 = composerD;
                                        composer2.t();
                                    }
                                    if (androidx.compose.runtime.d.P()) {
                                        androidx.compose.runtime.d.X();
                                    }
                                    modifier3 = modifier5;
                                    z10 = z11;
                                    v2Var3 = v2Var4;
                                    x1Var2 = x1Var3;
                                    jA = j7;
                                    f8 = f11;
                                    f9 = f12;
                                    borderStroke2 = borderStroke;
                                } else {
                                    composer2 = composerD;
                                    composer2.r();
                                    x1Var2 = x1Var;
                                    f8 = f6;
                                    modifier3 = modifier2;
                                    v2Var3 = v2Var2;
                                    z10 = z8;
                                    f9 = f7;
                                    borderStroke2 = borderStroke;
                                }
                                d3VarF = composer2.F();
                                if (d3VarF != null) {
                                    d3VarF.a(new Function2() { // from class: g1.f6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i20 |= 48;
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 805306368;
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (composerD.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 100663296;
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (composerD.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                z8 = z7;
                if ((i6 & 196608) != 0) {
                    if ((i8 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i9 |= i25;
                }
                if ((i6 & 1572864) == 0) {
                    jA = j6;
                    if ((i8 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                } else {
                    jA = j6;
                }
                i14 = i8 & 128;
                if (i14 != 0) {
                    i9 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (composerD.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            modifier2 = modifier;
            if ((i6 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    v2Var2 = v2Var;
                    if (composerD.changed(v2Var2)) {
                    }
                    i9 |= i26;
                } else {
                    v2Var2 = v2Var;
                }
                i9 |= i26;
            } else {
                v2Var2 = v2Var;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z7;
                    if (composerD.w(z8)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i6 & 196608) != 0) {
                    if ((i8 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i9 |= i25;
                }
                if ((i6 & 1572864) == 0) {
                    jA = j6;
                    if ((i8 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                } else {
                    jA = j6;
                }
                i14 = i8 & 128;
                if (i14 != 0) {
                    i9 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (composerD.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z8 = z7;
            if ((i6 & 196608) != 0) {
                if ((i8 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i9 |= i25;
            }
            if ((i6 & 1572864) == 0) {
                jA = j6;
                if ((i8 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            } else {
                jA = j6;
            }
            i14 = i8 & 128;
            if (i14 != 0) {
                i9 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (composerD.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function1 = function0;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i6 & 384) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            if ((i6 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    v2Var2 = v2Var;
                    if (composerD.changed(v2Var2)) {
                    }
                    i9 |= i26;
                } else {
                    v2Var2 = v2Var;
                }
                i9 |= i26;
            } else {
                v2Var2 = v2Var;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z8 = z7;
                    if (composerD.w(z8)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i9 |= i13;
                }
                if ((i6 & 196608) != 0) {
                    if ((i8 & 32) == 0) {
                        i25 = 65536;
                    } else {
                        i25 = 65536;
                    }
                    i9 |= i25;
                }
                if ((i6 & 1572864) == 0) {
                    jA = j6;
                    if ((i8 & 64) == 0) {
                        i24 = 524288;
                    } else {
                        i24 = 524288;
                    }
                    i9 |= i24;
                } else {
                    jA = j6;
                }
                i14 = i8 & 128;
                if (i14 != 0) {
                    i9 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.x(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 4;
                            } else {
                                i21 = 2;
                            }
                            i20 = i7 | i21;
                        } else {
                            i20 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            if ((i7 & 48) == 0) {
                                if (composerD.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z9 = true;
                            } else {
                                z9 = true;
                            }
                            if (composerD.g(z9, i9 & 1)) {
                                composerD.S();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        modifier4 = Modifier.INSTANCE;
                                    } else {
                                        modifier4 = modifier2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        v2VarD = v2Var2;
                                    }
                                    if (i12 != 0) {
                                        z8 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = a8.f12634a.e(composerD, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = a8.f12634a.a(composerD, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = a8.f12634a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = a8.f12634a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                        borderStroke = null;
                                    } else {
                                        modifier5 = modifier4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        v2Var4 = v2VarD;
                                        f12 = fD;
                                        z11 = z8;
                                    }
                                }
                                composerD.J();
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objO = composerD.O();
                                companion = Composer.INSTANCE;
                                if (objO == companion.a()) {
                                    objO = d0.h(Unit.INSTANCE, d0.j());
                                    composerD.I(objO);
                                }
                                o1Var = (o1) objO;
                                dVar = (u3.d) composerD.p(g1.f());
                                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                                if (z6) {
                                    composerD.v(629991660);
                                    objO5 = composerD.O();
                                    if (objO5 == companion.a()) {
                                        objO5 = new Function0() { // from class: g1.d6
                                            public final Object invoke() {
                                                return c.e(o1Var);
                                            }
                                        };
                                        composerD.I(objO5);
                                    }
                                    f.d((Function0) objO5, composerD, 6);
                                    composerD.t();
                                } else {
                                    composerD.v(630077189);
                                    composerD.t();
                                }
                                objO2 = composerD.O();
                                if (objO2 == companion.a()) {
                                    objO2 = new a1(Boolean.FALSE);
                                    composerD.I(objO2);
                                }
                                a1Var = (a1) objO2;
                                a1Var.h(Boolean.valueOf(z6));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                } else {
                                    composerD.v(630396489);
                                    objO3 = composerD.O();
                                    if (objO3 == companion.a()) {
                                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        composerD.I(objO3);
                                    }
                                    o1Var2 = (o1) objO3;
                                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                                    objO4 = composerD.O();
                                    if (zChanged) {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    } else {
                                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(o1Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        composerD.I(objO4);
                                    }
                                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                    composer2 = composerD;
                                    composer2.t();
                                }
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                modifier3 = modifier5;
                                z10 = z11;
                                v2Var3 = v2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                composer2 = composerD;
                                composer2.r();
                                x1Var2 = x1Var;
                                f8 = f6;
                                modifier3 = modifier2;
                                v2Var3 = v2Var2;
                                z10 = z8;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            d3VarF = composer2.F();
                            if (d3VarF != null) {
                                d3VarF.a(new Function2() { // from class: g1.f6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z8 = z7;
            if ((i6 & 196608) != 0) {
                if ((i8 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i9 |= i25;
            }
            if ((i6 & 1572864) == 0) {
                jA = j6;
                if ((i8 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            } else {
                jA = j6;
            }
            i14 = i8 & 128;
            if (i14 != 0) {
                i9 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (composerD.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        modifier2 = modifier;
        if ((i6 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                v2Var2 = v2Var;
                if (composerD.changed(v2Var2)) {
                }
                i9 |= i26;
            } else {
                v2Var2 = v2Var;
            }
            i9 |= i26;
        } else {
            v2Var2 = v2Var;
        }
        i12 = i8 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z8 = z7;
                if (composerD.w(z8)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i9 |= i13;
            }
            if ((i6 & 196608) != 0) {
                if ((i8 & 32) == 0) {
                    i25 = 65536;
                } else {
                    i25 = 65536;
                }
                i9 |= i25;
            }
            if ((i6 & 1572864) == 0) {
                jA = j6;
                if ((i8 & 64) == 0) {
                    i24 = 524288;
                } else {
                    i24 = 524288;
                }
                i9 |= i24;
            } else {
                jA = j6;
            }
            i14 = i8 & 128;
            if (i14 != 0) {
                i9 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 4;
                        } else {
                            i21 = 2;
                        }
                        i20 = i7 | i21;
                    } else {
                        i20 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        if ((i7 & 48) == 0) {
                            if (composerD.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z9 = true;
                        } else {
                            z9 = true;
                        }
                        if (composerD.g(z9, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            } else {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 8) != 0) {
                                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    v2VarD = v2Var2;
                                }
                                if (i12 != 0) {
                                    z8 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = a8.f12634a.e(composerD, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = a8.f12634a.a(composerD, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = a8.f12634a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = a8.f12634a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                    borderStroke = null;
                                } else {
                                    modifier5 = modifier4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    v2Var4 = v2VarD;
                                    f12 = fD;
                                    z11 = z8;
                                }
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = d0.h(Unit.INSTANCE, d0.j());
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            dVar = (u3.d) composerD.p(g1.f());
                            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                            if (z6) {
                                composerD.v(629991660);
                                objO5 = composerD.O();
                                if (objO5 == companion.a()) {
                                    objO5 = new Function0() { // from class: g1.d6
                                        public final Object invoke() {
                                            return c.e(o1Var);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                f.d((Function0) objO5, composerD, 6);
                                composerD.t();
                            } else {
                                composerD.v(630077189);
                                composerD.t();
                            }
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = new a1(Boolean.FALSE);
                                composerD.I(objO2);
                            }
                            a1Var = (a1) objO2;
                            a1Var.h(Boolean.valueOf(z6));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            } else {
                                composerD.v(630396489);
                                objO3 = composerD.O();
                                if (objO3 == companion.a()) {
                                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    composerD.I(objO3);
                                }
                                o1Var2 = (o1) objO3;
                                zChanged = composerD.changed(dVar) | composerD.z(iB);
                                objO4 = composerD.O();
                                if (zChanged) {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(o1Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    composerD.I(objO4);
                                }
                                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                                composer2 = composerD;
                                composer2.t();
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            modifier3 = modifier5;
                            z10 = z11;
                            v2Var3 = v2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            modifier3 = modifier2;
                            v2Var3 = v2Var2;
                            z10 = z8;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.f6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (composerD.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z8 = z7;
        if ((i6 & 196608) != 0) {
            if ((i8 & 32) == 0) {
                i25 = 65536;
            } else {
                i25 = 65536;
            }
            i9 |= i25;
        }
        if ((i6 & 1572864) == 0) {
            jA = j6;
            if ((i8 & 64) == 0) {
                i24 = 524288;
            } else {
                i24 = 524288;
            }
            i9 |= i24;
        } else {
            jA = j6;
        }
        i14 = i8 & 128;
        if (i14 != 0) {
            i9 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.x(f6)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i9 |= i15;
        }
        i16 = i8 & 256;
        if (i16 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.x(f7)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i9 |= i17;
            }
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i7 | i21;
                } else {
                    i20 = i7;
                }
                if ((i8 & 2048) != 0) {
                    if ((i7 & 48) == 0) {
                        if (composerD.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    if (composerD.g(z9, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 8) != 0) {
                                v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                                i9 &= -7169;
                            } else {
                                v2VarD = v2Var2;
                            }
                            if (i12 != 0) {
                                z8 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = a8.f12634a.e(composerD, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = a8.f12634a.a(composerD, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = a8.f12634a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = a8.f12634a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                                borderStroke = null;
                            } else {
                                modifier5 = modifier4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                v2Var4 = v2VarD;
                                f12 = fD;
                                z11 = z8;
                            }
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = d0.h(Unit.INSTANCE, d0.j());
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        dVar = (u3.d) composerD.p(g1.f());
                        iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                        if (z6) {
                            composerD.v(629991660);
                            objO5 = composerD.O();
                            if (objO5 == companion.a()) {
                                objO5 = new Function0() { // from class: g1.d6
                                    public final Object invoke() {
                                        return c.e(o1Var);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            f.d((Function0) objO5, composerD, 6);
                            composerD.t();
                        } else {
                            composerD.v(630077189);
                            composerD.t();
                        }
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = new a1(Boolean.FALSE);
                            composerD.I(objO2);
                        }
                        a1Var = (a1) objO2;
                        a1Var.h(Boolean.valueOf(z6));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        } else {
                            composerD.v(630396489);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                composerD.I(objO3);
                            }
                            o1Var2 = (o1) objO3;
                            zChanged = composerD.changed(dVar) | composerD.z(iB);
                            objO4 = composerD.O();
                            if (zChanged) {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            } else {
                                objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(o1Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                composerD.I(objO4);
                            }
                            androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                            composer2 = composerD;
                            composer2.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier5;
                        z10 = z11;
                        v2Var3 = v2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        modifier3 = modifier2;
                        v2Var3 = v2Var2;
                        z10 = z8;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.f6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (composerD.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i18 = i8 & 512;
        if (i18 != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.changed(borderStroke)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i9 |= i19;
            }
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (composerD.R(function3)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i7 | i21;
            } else {
                i20 = i7;
            }
            if ((i8 & 2048) != 0) {
                if ((i7 & 48) == 0) {
                    if (composerD.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                if (composerD.g(z9, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 8) != 0) {
                            v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                            i9 &= -7169;
                        } else {
                            v2VarD = v2Var2;
                        }
                        if (i12 != 0) {
                            z8 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = a8.f12634a.e(composerD, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = a8.f12634a.a(composerD, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = a8.f12634a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = a8.f12634a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                            borderStroke = null;
                        } else {
                            modifier5 = modifier4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            v2Var4 = v2VarD;
                            f12 = fD;
                            z11 = z8;
                        }
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = d0.h(Unit.INSTANCE, d0.j());
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    dVar = (u3.d) composerD.p(g1.f());
                    iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                    if (z6) {
                        composerD.v(629991660);
                        objO5 = composerD.O();
                        if (objO5 == companion.a()) {
                            objO5 = new Function0() { // from class: g1.d6
                                public final Object invoke() {
                                    return c.e(o1Var);
                                }
                            };
                            composerD.I(objO5);
                        }
                        f.d((Function0) objO5, composerD, 6);
                        composerD.t();
                    } else {
                        composerD.v(630077189);
                        composerD.t();
                    }
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = new a1(Boolean.FALSE);
                        composerD.I(objO2);
                    }
                    a1Var = (a1) objO2;
                    a1Var.h(Boolean.valueOf(z6));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        composerD.v(630396489);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            composerD.I(objO3);
                        }
                        o1Var2 = (o1) objO3;
                        zChanged = composerD.changed(dVar) | composerD.z(iB);
                        objO4 = composerD.O();
                        if (zChanged) {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        } else {
                            objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(o1Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            composerD.I(objO4);
                        }
                        androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z10 = z11;
                    v2Var3 = v2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    modifier3 = modifier2;
                    v2Var3 = v2Var2;
                    z10 = z8;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.f6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i8 & 1024) != 0) {
            i20 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (composerD.R(function3)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i7 | i21;
        } else {
            i20 = i7;
        }
        if ((i8 & 2048) != 0) {
            if ((i7 & 48) == 0) {
                if (composerD.changed(this)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z9 = true;
            } else {
                z9 = true;
            }
            if (composerD.g(z9, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 8) != 0) {
                        v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                        i9 &= -7169;
                    } else {
                        v2VarD = v2Var2;
                    }
                    if (i12 != 0) {
                        z8 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = a8.f12634a.e(composerD, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = a8.f12634a.a(composerD, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = a8.f12634a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = a8.f12634a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                        borderStroke = null;
                    } else {
                        modifier5 = modifier4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        v2Var4 = v2VarD;
                        f12 = fD;
                        z11 = z8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = d0.h(Unit.INSTANCE, d0.j());
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                dVar = (u3.d) composerD.p(g1.f());
                iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
                if (z6) {
                    composerD.v(629991660);
                    objO5 = composerD.O();
                    if (objO5 == companion.a()) {
                        objO5 = new Function0() { // from class: g1.d6
                            public final Object invoke() {
                                return c.e(o1Var);
                            }
                        };
                        composerD.I(objO5);
                    }
                    f.d((Function0) objO5, composerD, 6);
                    composerD.t();
                } else {
                    composerD.v(630077189);
                    composerD.t();
                }
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = new a1(Boolean.FALSE);
                    composerD.I(objO2);
                }
                a1Var = (a1) objO2;
                a1Var.h(Boolean.valueOf(z6));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    composerD.v(630396489);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        composerD.I(objO3);
                    }
                    o1Var2 = (o1) objO3;
                    zChanged = composerD.changed(dVar) | composerD.z(iB);
                    objO4 = composerD.O();
                    if (zChanged) {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    } else {
                        objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(o1Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        composerD.I(objO4);
                    }
                    androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                z10 = z11;
                v2Var3 = v2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                composer2 = composerD;
                composer2.r();
                x1Var2 = x1Var;
                f8 = f6;
                modifier3 = modifier2;
                v2Var3 = v2Var2;
                z10 = z8;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.f6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 |= 48;
        i23 = i20;
        if ((i9 & 306783379) == 306783378) {
            z9 = true;
        } else {
            z9 = true;
        }
        if (composerD.g(z9, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 8) != 0) {
                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                    i9 &= -7169;
                } else {
                    v2VarD = v2Var2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i8 & 32) != 0) {
                    x1VarE = a8.f12634a.e(composerD, 6);
                    i9 &= -458753;
                } else {
                    x1VarE = x1Var;
                }
                if ((i8 & 64) != 0) {
                    jA = a8.f12634a.a(composerD, 6);
                    i9 &= -3670017;
                }
                if (i14 != 0) {
                    f10 = a8.f12634a.f();
                } else {
                    f10 = f6;
                }
                if (i16 != 0) {
                    fD = a8.f12634a.d();
                } else {
                    fD = f7;
                }
                if (i18 != 0) {
                    modifier5 = modifier4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    v2Var4 = v2VarD;
                    f12 = fD;
                    z11 = z8;
                    borderStroke = null;
                } else {
                    modifier5 = modifier4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    v2Var4 = v2VarD;
                    f12 = fD;
                    z11 = z8;
                }
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 8) != 0) {
                    v2VarD = androidx.compose.foundation.k2.d(0, composerD, 0, 1);
                    i9 &= -7169;
                } else {
                    v2VarD = v2Var2;
                }
                if (i12 != 0) {
                    z8 = true;
                }
                if ((i8 & 32) != 0) {
                    x1VarE = a8.f12634a.e(composerD, 6);
                    i9 &= -458753;
                } else {
                    x1VarE = x1Var;
                }
                if ((i8 & 64) != 0) {
                    jA = a8.f12634a.a(composerD, 6);
                    i9 &= -3670017;
                }
                if (i14 != 0) {
                    f10 = a8.f12634a.f();
                } else {
                    f10 = f6;
                }
                if (i16 != 0) {
                    fD = a8.f12634a.d();
                } else {
                    fD = f7;
                }
                if (i18 != 0) {
                    modifier5 = modifier4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    v2Var4 = v2VarD;
                    f12 = fD;
                    z11 = z8;
                    borderStroke = null;
                } else {
                    modifier5 = modifier4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    v2Var4 = v2VarD;
                    f12 = fD;
                    z11 = z8;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
            }
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = d0.h(Unit.INSTANCE, d0.j());
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            dVar = (u3.d) composerD.p(g1.f());
            iB = a4.e(s3.INSTANCE, composerD, 6).b(dVar);
            if (z6) {
                composerD.v(629991660);
                objO5 = composerD.O();
                if (objO5 == companion.a()) {
                    objO5 = new Function0() { // from class: g1.d6
                        public final Object invoke() {
                            return c.e(o1Var);
                        }
                    };
                    composerD.I(objO5);
                }
                f.d((Function0) objO5, composerD, 6);
                composerD.t();
            } else {
                composerD.v(630077189);
                composerD.t();
            }
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = new a1(Boolean.FALSE);
                composerD.I(objO2);
            }
            a1Var = (a1) objO2;
            a1Var.h(Boolean.valueOf(z6));
            if (((Boolean) a1Var.a()).booleanValue()) {
                composerD.v(630396489);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    composerD.I(objO3);
                }
                o1Var2 = (o1) objO3;
                zChanged = composerD.changed(dVar) | composerD.z(iB);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(o1Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    composerD.I(objO4);
                } else {
                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(o1Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    composerD.I(objO4);
                }
                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                composer2 = composerD;
                composer2.t();
            } else {
                composerD.v(630396489);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = k0.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    composerD.I(objO3);
                }
                o1Var2 = (o1) objO3;
                zChanged = composerD.changed(dVar) | composerD.z(iB);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(o1Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    composerD.I(objO4);
                } else {
                    objO4 = new u6(dVar, iB, o1Var, 0, new Function2() { // from class: g1.e6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(o1Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    composerD.I(objO4);
                }
                androidx.compose.ui.window.b.a((u6) objO4, function1, f.l(j(), i(), composerD, 0), v.e(2063119149, true, new a(modifier5, z11, a1Var, o1Var2, v2Var4, x1Var3, j7, f11, f12, borderStroke, function3), composerD, 54), composerD, (i9 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 3072, 0);
                composer2 = composerD;
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
            z10 = z11;
            v2Var3 = v2Var4;
            x1Var2 = x1Var3;
            jA = j7;
            f8 = f11;
            f9 = f12;
            borderStroke2 = borderStroke;
        } else {
            composer2 = composerD;
            composer2.r();
            x1Var2 = x1Var;
            f8 = f6;
            modifier3 = modifier2;
            v2Var3 = v2Var2;
            z10 = z8;
            f9 = f7;
            borderStroke2 = borderStroke;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.f6
                public final Object invoke(Object obj, Object obj2) {
                    return c.g(this.f13221a, z6, function0, modifier3, v2Var3, z10, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public abstract Modifier h(Modifier modifier, boolean z6);

    public abstract boolean i();

    public abstract String j();

    public abstract Modifier k(Modifier modifier, String str, boolean z6);

    private c() {
    }
}
