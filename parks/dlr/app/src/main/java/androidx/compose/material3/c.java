package androidx.compose.material3;

import a0.a1;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.l2;
import androidx.compose.foundation.layout.c4;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.w2;
import androidx.compose.material3.c;
import androidx.compose.ui.graphics.f2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.f8;
import p004i1.k8;
import p004i1.y6;
import p008n1.b2;
import p008n1.b3;
import p008n1.j4;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import v1.v;
import x3.p;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\rJ\u0090\u0001\u0010\"\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0017\u0010!\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0002\b H\u0007¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058 X \u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020\u00078 X \u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0001\u0001*¨\u0006+"}, d2 = {"Landroidx/compose/material3/c;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "Landroidx/compose/material3/b;", "type", "", "enabled", "k", "(Landroidx/compose/ui/e;Ljava/lang/String;Z)Landroidx/compose/ui/e;", "matchAnchorWidth", "h", "(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/e;", "expanded", "Lkotlin/Function0;", "", "onDismissRequest", "modifier", "Landroidx/compose/foundation/w2;", "scrollState", "Landroidx/compose/ui/graphics/x1;", "shape", "Landroidx/compose/ui/graphics/i0;", "containerColor", "Lx3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/t;", "border", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "d", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Landroidx/compose/foundation/w2;ZLandroidx/compose/ui/graphics/x1;JFFLandroidx/compose/foundation/t;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "j", "()Ljava/lang/String;", "anchorType", "i", "()Z", "alwaysFocusable", "Landroidx/compose/material3/d;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExposedDropdownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,1537:1\n1282#2,6:1538\n1282#2,6:1545\n1282#2,6:1551\n1282#2,6:1557\n1282#2,6:1563\n75#3:1544\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenu.kt\nandroidx/compose/material3/ExposedDropdownMenuBoxScope\n*L\n325#1:1538,6\n330#1:1545,6\n334#1:1551,6\n338#1:1557,6\n340#1:1563,6\n326#1:1544\n*E\n"})
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f4657a = 0;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.e f4659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ a1<Boolean> f4661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b2<f2> f4662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w2 f4663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x1 f4664g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ long f4665h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f4666i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ float f4667j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ BorderStroke f4668k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function3<f0, p008n1.m, Integer, Unit> f4669l;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.e eVar, boolean z5, a1<Boolean> a1Var, b2<f2> b2Var, w2 w2Var, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function3) {
            this.f4659b = eVar;
            this.f4660c = z5;
            this.f4661d = a1Var;
            this.f4662e = b2Var;
            this.f4663f = w2Var;
            this.f4664g = x1Var;
            this.f4665h = j6;
            this.f4666i = f6;
            this.f4667j = f7;
            this.f4668k = borderStroke;
            this.f4669l = function3;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(2063119149, i6, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.kt:355)");
            }
            k8.d(c.this.h(this.f4659b, this.f4660c), this.f4661d, this.f4662e, this.f4663f, this.f4664g, this.f4665h, this.f4666i, this.f4667j, this.f4668k, this.f4669l, mVar, (a1.f10d << 3) | 384);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(b2 b2Var) {
        Unit unit = Unit.INSTANCE;
        b2Var.setValue(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(b2 b2Var, x3.p pVar, x3.p pVar2) {
        b2Var.setValue(f2.b(k8.l(pVar, pVar2)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(c cVar, boolean z5, Function0 function0, androidx.compose.ui.e eVar, w2 w2Var, boolean z6, x1 x1Var, long j6, float f6, float f7, BorderStroke borderStroke, Function3 function3, int i6, int i7, int i8, p008n1.m mVar, int i9) {
        cVar.d(z5, function0, eVar, w2Var, z6, x1Var, j6, f6, f7, borderStroke, function3, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ androidx.compose.ui.e l(c cVar, androidx.compose.ui.e eVar, String str, boolean z5, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: menuAnchor-2Hz36ac");
        }
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        return cVar.k(eVar, str, z5);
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
    public final void d(final boolean z5, @NotNull final Function0<Unit> function0, @Nullable androidx.compose.ui.e eVar, @Nullable w2 w2Var, boolean z6, @Nullable x1 x1Var, long j6, float f6, float f7, @Nullable BorderStroke borderStroke, @NotNull final Function3<? super f0, ? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7, final int i8) {
        int i9;
        Function0<Unit> function1;
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        w2 w2Var2;
        int i12;
        boolean z7;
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
        boolean z8;
        p008n1.m mVar2;
        final x1 x1Var2;
        final float f8;
        final androidx.compose.ui.e eVar3;
        final w2 w2Var3;
        final boolean z9;
        final float f9;
        final BorderStroke borderStroke2;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        w2 w2VarD;
        x1 x1VarE;
        float f10;
        float fD;
        androidx.compose.ui.e eVar5;
        float f11;
        long j7;
        x1 x1Var3;
        w2 w2Var4;
        float f12;
        boolean z10;
        Object objN;
        p008n1.m.Companion companion;
        final b2 b2Var;
        x3.d dVar;
        int iA;
        Object objN2;
        a1 a1Var;
        Object objN3;
        final b2 b2Var2;
        boolean zChanged;
        Object objN4;
        Object objN5;
        int i24;
        int i25;
        p008n1.m mVarA = mVar.A(-126848451);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function1 = function0;
                i9 |= mVarA.P(function1) ? 32 : 16;
            }
            i10 = i8 & 4;
            if (i10 != 0) {
                if ((i6 & 384) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i9 |= i11;
                }
                if ((i6 & 3072) == 0) {
                    if ((i8 & 8) == 0) {
                        w2Var2 = w2Var;
                        int i26 = mVarA.changed(w2Var2) ? 2048 : 1024;
                        i9 |= i26;
                    } else {
                        w2Var2 = w2Var;
                    }
                    i9 |= i26;
                } else {
                    w2Var2 = w2Var;
                }
                i12 = i8 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        z7 = z6;
                        if (mVarA.t(z7)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i9 |= i13;
                    }
                    if ((i6 & 196608) != 0) {
                        if ((i8 & 32) == 0 || !mVarA.changed(x1Var)) {
                            i25 = 65536;
                        } else {
                            i25 = 131072;
                        }
                        i9 |= i25;
                    }
                    if ((i6 & 1572864) == 0) {
                        jA = j6;
                        if ((i8 & 64) == 0 || !mVarA.x(jA)) {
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
                        if (mVarA.u(f6)) {
                            i15 = 8388608;
                        } else {
                            i15 = 4194304;
                        }
                        i9 |= i15;
                    }
                    i16 = i8 & 256;
                    if (i16 != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA.u(f7)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i9 |= i17;
                        }
                        i18 = i8 & 512;
                        if (i18 != 0) {
                            if ((i6 & 805306368) == 0) {
                                if (mVarA.changed(borderStroke)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = 268435456;
                                }
                                i9 |= i19;
                            }
                            if ((i8 & 1024) != 0) {
                                i20 = i7 | 6;
                            } else if ((i7 & 6) == 0) {
                                if (mVarA.P(function3)) {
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
                                    if (mVarA.changed(this)) {
                                        i22 = 32;
                                    } else {
                                        i22 = 16;
                                    }
                                    i20 |= i22;
                                }
                                i23 = i20;
                                if ((i9 & 306783379) == 306783378 || (i23 & 19) != 18) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                if (mVarA.e(z8, i9 & 1)) {
                                    mVarA.Q();
                                    if ((i6 & 1) != 0 || mVarA.p()) {
                                        if (i10 != 0) {
                                            eVar4 = androidx.compose.ui.e.INSTANCE;
                                        } else {
                                            eVar4 = eVar2;
                                        }
                                        if ((i8 & 8) != 0) {
                                            w2VarD = l2.d(0, mVarA, 0, 1);
                                            i9 &= -7169;
                                        } else {
                                            w2VarD = w2Var2;
                                        }
                                        if (i12 != 0) {
                                            z7 = true;
                                        }
                                        if ((i8 & 32) != 0) {
                                            x1VarE = f8.f13232a.e(mVarA, 6);
                                            i9 &= -458753;
                                        } else {
                                            x1VarE = x1Var;
                                        }
                                        if ((i8 & 64) != 0) {
                                            jA = f8.f13232a.a(mVarA, 6);
                                            i9 &= -3670017;
                                        }
                                        if (i14 != 0) {
                                            f10 = f8.f13232a.f();
                                        } else {
                                            f10 = f6;
                                        }
                                        if (i16 != 0) {
                                            fD = f8.f13232a.d();
                                        } else {
                                            fD = f7;
                                        }
                                        if (i18 != 0) {
                                            eVar5 = eVar4;
                                            f11 = f10;
                                            j7 = jA;
                                            x1Var3 = x1VarE;
                                            w2Var4 = w2VarD;
                                            f12 = fD;
                                            z10 = z7;
                                            borderStroke = null;
                                        } else {
                                            eVar5 = eVar4;
                                            f11 = f10;
                                            j7 = jA;
                                            x1Var3 = x1VarE;
                                            w2Var4 = w2VarD;
                                            f12 = fD;
                                        }
                                        mVarA.H();
                                        if (w.P()) {
                                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                        }
                                        objN = mVarA.N();
                                        companion = p008n1.m.INSTANCE;
                                        if (objN == companion.a()) {
                                            objN = j4.h(Unit.INSTANCE, j4.j());
                                            mVarA.G(objN);
                                        }
                                        b2Var = (b2) objN;
                                        dVar = (x3.d) mVarA.l(g1.f());
                                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                        if (z5) {
                                            mVarA.s(629991660);
                                            objN5 = mVarA.N();
                                            if (objN5 == companion.a()) {
                                                objN5 = new Function0() { // from class: i1.h6
                                                    public final Object invoke() {
                                                        return c.e(b2Var);
                                                    }
                                                };
                                                mVarA.G(objN5);
                                            }
                                            f.d((Function0) objN5, mVarA, 6);
                                            mVarA.q();
                                        } else {
                                            mVarA.s(630077189);
                                            mVarA.q();
                                        }
                                        objN2 = mVarA.N();
                                        if (objN2 == companion.a()) {
                                            objN2 = new a1(Boolean.FALSE);
                                            mVarA.G(objN2);
                                        }
                                        a1Var = (a1) objN2;
                                        a1Var.h(Boolean.valueOf(z5));
                                        if (!((Boolean) a1Var.a()).booleanValue() || ((Boolean) a1Var.b()).booleanValue()) {
                                            mVarA.s(630396489);
                                            objN3 = mVarA.N();
                                            if (objN3 == companion.a()) {
                                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                                mVarA.G(objN3);
                                            }
                                            b2Var2 = (b2) objN3;
                                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                            objN4 = mVarA.N();
                                            if (zChanged || objN4 == companion.a()) {
                                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                                    }
                                                }, 8, null);
                                                mVarA.G(objN4);
                                            }
                                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                            mVar2 = mVarA;
                                            mVar2.q();
                                        } else {
                                            mVarA.s(631807237);
                                            mVarA.q();
                                            mVar2 = mVarA;
                                        }
                                        if (w.P()) {
                                            w.X();
                                        }
                                        eVar3 = eVar5;
                                        z9 = z10;
                                        w2Var3 = w2Var4;
                                        x1Var2 = x1Var3;
                                        jA = j7;
                                        f8 = f11;
                                        f9 = f12;
                                        borderStroke2 = borderStroke;
                                    } else {
                                        mVarA.n();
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
                                        eVar5 = eVar2;
                                        w2Var4 = w2Var2;
                                    }
                                    z10 = z7;
                                    mVarA.H();
                                    if (w.P()) {
                                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                    }
                                    objN = mVarA.N();
                                    companion = p008n1.m.INSTANCE;
                                    if (objN == companion.a()) {
                                        objN = j4.h(Unit.INSTANCE, j4.j());
                                        mVarA.G(objN);
                                    }
                                    b2Var = (b2) objN;
                                    dVar = (x3.d) mVarA.l(g1.f());
                                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                    if (z5) {
                                        mVarA.s(629991660);
                                        objN5 = mVarA.N();
                                        if (objN5 == companion.a()) {
                                            objN5 = new Function0() { // from class: i1.h6
                                                public final Object invoke() {
                                                    return c.e(b2Var);
                                                }
                                            };
                                            mVarA.G(objN5);
                                        }
                                        f.d((Function0) objN5, mVarA, 6);
                                        mVarA.q();
                                    } else {
                                        mVarA.s(630077189);
                                        mVarA.q();
                                    }
                                    objN2 = mVarA.N();
                                    if (objN2 == companion.a()) {
                                        objN2 = new a1(Boolean.FALSE);
                                        mVarA.G(objN2);
                                    }
                                    a1Var = (a1) objN2;
                                    a1Var.h(Boolean.valueOf(z5));
                                    if (((Boolean) a1Var.a()).booleanValue()) {
                                        mVarA.s(630396489);
                                        objN3 = mVarA.N();
                                        if (objN3 == companion.a()) {
                                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                            mVarA.G(objN3);
                                        }
                                        b2Var2 = (b2) objN3;
                                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                        objN4 = mVarA.N();
                                        if (zChanged) {
                                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            mVarA.G(objN4);
                                        } else {
                                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            mVarA.G(objN4);
                                        }
                                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                        mVar2 = mVarA;
                                        mVar2.q();
                                    } else {
                                        mVarA.s(630396489);
                                        objN3 = mVarA.N();
                                        if (objN3 == companion.a()) {
                                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                            mVarA.G(objN3);
                                        }
                                        b2Var2 = (b2) objN3;
                                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                        objN4 = mVarA.N();
                                        if (zChanged) {
                                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            mVarA.G(objN4);
                                        } else {
                                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                                }
                                            }, 8, null);
                                            mVarA.G(objN4);
                                        }
                                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                        mVar2 = mVarA;
                                        mVar2.q();
                                    }
                                    if (w.P()) {
                                        w.X();
                                    }
                                    eVar3 = eVar5;
                                    z9 = z10;
                                    w2Var3 = w2Var4;
                                    x1Var2 = x1Var3;
                                    jA = j7;
                                    f8 = f11;
                                    f9 = f12;
                                    borderStroke2 = borderStroke;
                                } else {
                                    mVar2 = mVarA;
                                    mVar2.n();
                                    x1Var2 = x1Var;
                                    f8 = f6;
                                    eVar3 = eVar2;
                                    w2Var3 = w2Var2;
                                    z9 = z7;
                                    f9 = f7;
                                    borderStroke2 = borderStroke;
                                }
                                w3VarC = mVar2.C();
                                if (w3VarC != null) {
                                    w3VarC.a(new Function2() { // from class: i1.j6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i20 |= 48;
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i9 |= 805306368;
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function3)) {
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
                                if (mVarA.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 100663296;
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function3)) {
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
                                if (mVarA.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 24576;
                z7 = z6;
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
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function3)) {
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
                                if (mVarA.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 384;
            eVar2 = eVar;
            if ((i6 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    w2Var2 = w2Var;
                    if (mVarA.changed(w2Var2)) {
                    }
                    i9 |= i26;
                } else {
                    w2Var2 = w2Var;
                }
                i9 |= i26;
            } else {
                w2Var2 = w2Var;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (mVarA.t(z7)) {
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
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function3)) {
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
                                if (mVarA.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z7 = z6;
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
                if (mVarA.u(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function3)) {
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
                    if (mVarA.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        function1 = function0;
        i10 = i8 & 4;
        if (i10 != 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i11 = 256;
                } else {
                    i11 = 128;
                }
                i9 |= i11;
            }
            if ((i6 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    w2Var2 = w2Var;
                    if (mVarA.changed(w2Var2)) {
                    }
                    i9 |= i26;
                } else {
                    w2Var2 = w2Var;
                }
                i9 |= i26;
            } else {
                w2Var2 = w2Var;
            }
            i12 = i8 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    z7 = z6;
                    if (mVarA.t(z7)) {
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
                    if (mVarA.u(f6)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i9 |= i15;
                }
                i16 = i8 & 256;
                if (i16 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f7)) {
                            i17 = 67108864;
                        } else {
                            i17 = 33554432;
                        }
                        i9 |= i17;
                    }
                    i18 = i8 & 512;
                    if (i18 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.changed(borderStroke)) {
                                i19 = 536870912;
                            } else {
                                i19 = 268435456;
                            }
                            i9 |= i19;
                        }
                        if ((i8 & 1024) != 0) {
                            i20 = i7 | 6;
                        } else if ((i7 & 6) == 0) {
                            if (mVarA.P(function3)) {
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
                                if (mVarA.changed(this)) {
                                    i22 = 32;
                                } else {
                                    i22 = 16;
                                }
                                i20 |= i22;
                            }
                            i23 = i20;
                            if ((i9 & 306783379) == 306783378) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            if (mVarA.e(z8, i9 & 1)) {
                                mVarA.Q();
                                if ((i6 & 1) != 0) {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                } else {
                                    if (i10 != 0) {
                                        eVar4 = androidx.compose.ui.e.INSTANCE;
                                    } else {
                                        eVar4 = eVar2;
                                    }
                                    if ((i8 & 8) != 0) {
                                        w2VarD = l2.d(0, mVarA, 0, 1);
                                        i9 &= -7169;
                                    } else {
                                        w2VarD = w2Var2;
                                    }
                                    if (i12 != 0) {
                                        z7 = true;
                                    }
                                    if ((i8 & 32) != 0) {
                                        x1VarE = f8.f13232a.e(mVarA, 6);
                                        i9 &= -458753;
                                    } else {
                                        x1VarE = x1Var;
                                    }
                                    if ((i8 & 64) != 0) {
                                        jA = f8.f13232a.a(mVarA, 6);
                                        i9 &= -3670017;
                                    }
                                    if (i14 != 0) {
                                        f10 = f8.f13232a.f();
                                    } else {
                                        f10 = f6;
                                    }
                                    if (i16 != 0) {
                                        fD = f8.f13232a.d();
                                    } else {
                                        fD = f7;
                                    }
                                    if (i18 != 0) {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                        borderStroke = null;
                                    } else {
                                        eVar5 = eVar4;
                                        f11 = f10;
                                        j7 = jA;
                                        x1Var3 = x1VarE;
                                        w2Var4 = w2VarD;
                                        f12 = fD;
                                        z10 = z7;
                                    }
                                }
                                mVarA.H();
                                if (w.P()) {
                                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                                }
                                objN = mVarA.N();
                                companion = p008n1.m.INSTANCE;
                                if (objN == companion.a()) {
                                    objN = j4.h(Unit.INSTANCE, j4.j());
                                    mVarA.G(objN);
                                }
                                b2Var = (b2) objN;
                                dVar = (x3.d) mVarA.l(g1.f());
                                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                                if (z5) {
                                    mVarA.s(629991660);
                                    objN5 = mVarA.N();
                                    if (objN5 == companion.a()) {
                                        objN5 = new Function0() { // from class: i1.h6
                                            public final Object invoke() {
                                                return c.e(b2Var);
                                            }
                                        };
                                        mVarA.G(objN5);
                                    }
                                    f.d((Function0) objN5, mVarA, 6);
                                    mVarA.q();
                                } else {
                                    mVarA.s(630077189);
                                    mVarA.q();
                                }
                                objN2 = mVarA.N();
                                if (objN2 == companion.a()) {
                                    objN2 = new a1(Boolean.FALSE);
                                    mVarA.G(objN2);
                                }
                                a1Var = (a1) objN2;
                                a1Var.h(Boolean.valueOf(z5));
                                if (((Boolean) a1Var.a()).booleanValue()) {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                } else {
                                    mVarA.s(630396489);
                                    objN3 = mVarA.N();
                                    if (objN3 == companion.a()) {
                                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                        mVarA.G(objN3);
                                    }
                                    b2Var2 = (b2) objN3;
                                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                    objN4 = mVarA.N();
                                    if (zChanged) {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    } else {
                                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                            public final Object invoke(Object obj, Object obj2) {
                                                return c.f(b2Var2, (p) obj, (p) obj2);
                                            }
                                        }, 8, null);
                                        mVarA.G(objN4);
                                    }
                                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                    mVar2 = mVarA;
                                    mVar2.q();
                                }
                                if (w.P()) {
                                    w.X();
                                }
                                eVar3 = eVar5;
                                z9 = z10;
                                w2Var3 = w2Var4;
                                x1Var2 = x1Var3;
                                jA = j7;
                                f8 = f11;
                                f9 = f12;
                                borderStroke2 = borderStroke;
                            } else {
                                mVar2 = mVarA;
                                mVar2.n();
                                x1Var2 = x1Var;
                                f8 = f6;
                                eVar3 = eVar2;
                                w2Var3 = w2Var2;
                                z9 = z7;
                                f9 = f7;
                                borderStroke2 = borderStroke;
                            }
                            w3VarC = mVar2.C();
                            if (w3VarC != null) {
                                w3VarC.a(new Function2() { // from class: i1.j6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i20 |= 48;
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            z7 = z6;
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
                if (mVarA.u(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function3)) {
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
                    if (mVarA.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 384;
        eVar2 = eVar;
        if ((i6 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                w2Var2 = w2Var;
                if (mVarA.changed(w2Var2)) {
                }
                i9 |= i26;
            } else {
                w2Var2 = w2Var;
            }
            i9 |= i26;
        } else {
            w2Var2 = w2Var;
        }
        i12 = i8 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                z7 = z6;
                if (mVarA.t(z7)) {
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
                if (mVarA.u(f6)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i9 |= i15;
            }
            i16 = i8 & 256;
            if (i16 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f7)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i9 |= i17;
                }
                i18 = i8 & 512;
                if (i18 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.changed(borderStroke)) {
                            i19 = 536870912;
                        } else {
                            i19 = 268435456;
                        }
                        i9 |= i19;
                    }
                    if ((i8 & 1024) != 0) {
                        i20 = i7 | 6;
                    } else if ((i7 & 6) == 0) {
                        if (mVarA.P(function3)) {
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
                            if (mVarA.changed(this)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i20 |= i22;
                        }
                        i23 = i20;
                        if ((i9 & 306783379) == 306783378) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        if (mVarA.e(z8, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            } else {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 8) != 0) {
                                    w2VarD = l2.d(0, mVarA, 0, 1);
                                    i9 &= -7169;
                                } else {
                                    w2VarD = w2Var2;
                                }
                                if (i12 != 0) {
                                    z7 = true;
                                }
                                if ((i8 & 32) != 0) {
                                    x1VarE = f8.f13232a.e(mVarA, 6);
                                    i9 &= -458753;
                                } else {
                                    x1VarE = x1Var;
                                }
                                if ((i8 & 64) != 0) {
                                    jA = f8.f13232a.a(mVarA, 6);
                                    i9 &= -3670017;
                                }
                                if (i14 != 0) {
                                    f10 = f8.f13232a.f();
                                } else {
                                    f10 = f6;
                                }
                                if (i16 != 0) {
                                    fD = f8.f13232a.d();
                                } else {
                                    fD = f7;
                                }
                                if (i18 != 0) {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                    borderStroke = null;
                                } else {
                                    eVar5 = eVar4;
                                    f11 = f10;
                                    j7 = jA;
                                    x1Var3 = x1VarE;
                                    w2Var4 = w2VarD;
                                    f12 = fD;
                                    z10 = z7;
                                }
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.h(Unit.INSTANCE, j4.j());
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            dVar = (x3.d) mVarA.l(g1.f());
                            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                            if (z5) {
                                mVarA.s(629991660);
                                objN5 = mVarA.N();
                                if (objN5 == companion.a()) {
                                    objN5 = new Function0() { // from class: i1.h6
                                        public final Object invoke() {
                                            return c.e(b2Var);
                                        }
                                    };
                                    mVarA.G(objN5);
                                }
                                f.d((Function0) objN5, mVarA, 6);
                                mVarA.q();
                            } else {
                                mVarA.s(630077189);
                                mVarA.q();
                            }
                            objN2 = mVarA.N();
                            if (objN2 == companion.a()) {
                                objN2 = new a1(Boolean.FALSE);
                                mVarA.G(objN2);
                            }
                            a1Var = (a1) objN2;
                            a1Var.h(Boolean.valueOf(z5));
                            if (((Boolean) a1Var.a()).booleanValue()) {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            } else {
                                mVarA.s(630396489);
                                objN3 = mVarA.N();
                                if (objN3 == companion.a()) {
                                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                    mVarA.G(objN3);
                                }
                                b2Var2 = (b2) objN3;
                                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                                objN4 = mVarA.N();
                                if (zChanged) {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                } else {
                                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                        public final Object invoke(Object obj, Object obj2) {
                                            return c.f(b2Var2, (p) obj, (p) obj2);
                                        }
                                    }, 8, null);
                                    mVarA.G(objN4);
                                }
                                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                                mVar2 = mVarA;
                                mVar2.q();
                            }
                            if (w.P()) {
                                w.X();
                            }
                            eVar3 = eVar5;
                            z9 = z10;
                            w2Var3 = w2Var4;
                            x1Var2 = x1Var3;
                            jA = j7;
                            f8 = f11;
                            f9 = f12;
                            borderStroke2 = borderStroke;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            eVar3 = eVar2;
                            w2Var3 = w2Var2;
                            z9 = z7;
                            f9 = f7;
                            borderStroke2 = borderStroke;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.j6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i20 |= 48;
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function3)) {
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
                    if (mVarA.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        z7 = z6;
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
            if (mVarA.u(f6)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i9 |= i15;
        }
        i16 = i8 & 256;
        if (i16 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.u(f7)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i9 |= i17;
            }
            i18 = i8 & 512;
            if (i18 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.changed(borderStroke)) {
                        i19 = 536870912;
                    } else {
                        i19 = 268435456;
                    }
                    i9 |= i19;
                }
                if ((i8 & 1024) != 0) {
                    i20 = i7 | 6;
                } else if ((i7 & 6) == 0) {
                    if (mVarA.P(function3)) {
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
                        if (mVarA.changed(this)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i20 |= i22;
                    }
                    i23 = i20;
                    if ((i9 & 306783379) == 306783378) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    if (mVarA.e(z8, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 8) != 0) {
                                w2VarD = l2.d(0, mVarA, 0, 1);
                                i9 &= -7169;
                            } else {
                                w2VarD = w2Var2;
                            }
                            if (i12 != 0) {
                                z7 = true;
                            }
                            if ((i8 & 32) != 0) {
                                x1VarE = f8.f13232a.e(mVarA, 6);
                                i9 &= -458753;
                            } else {
                                x1VarE = x1Var;
                            }
                            if ((i8 & 64) != 0) {
                                jA = f8.f13232a.a(mVarA, 6);
                                i9 &= -3670017;
                            }
                            if (i14 != 0) {
                                f10 = f8.f13232a.f();
                            } else {
                                f10 = f6;
                            }
                            if (i16 != 0) {
                                fD = f8.f13232a.d();
                            } else {
                                fD = f7;
                            }
                            if (i18 != 0) {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                                borderStroke = null;
                            } else {
                                eVar5 = eVar4;
                                f11 = f10;
                                j7 = jA;
                                x1Var3 = x1VarE;
                                w2Var4 = w2VarD;
                                f12 = fD;
                                z10 = z7;
                            }
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.h(Unit.INSTANCE, j4.j());
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        dVar = (x3.d) mVarA.l(g1.f());
                        iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                        if (z5) {
                            mVarA.s(629991660);
                            objN5 = mVarA.N();
                            if (objN5 == companion.a()) {
                                objN5 = new Function0() { // from class: i1.h6
                                    public final Object invoke() {
                                        return c.e(b2Var);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            f.d((Function0) objN5, mVarA, 6);
                            mVarA.q();
                        } else {
                            mVarA.s(630077189);
                            mVarA.q();
                        }
                        objN2 = mVarA.N();
                        if (objN2 == companion.a()) {
                            objN2 = new a1(Boolean.FALSE);
                            mVarA.G(objN2);
                        }
                        a1Var = (a1) objN2;
                        a1Var.h(Boolean.valueOf(z5));
                        if (((Boolean) a1Var.a()).booleanValue()) {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        } else {
                            mVarA.s(630396489);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                                mVarA.G(objN3);
                            }
                            b2Var2 = (b2) objN3;
                            zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                            objN4 = mVarA.N();
                            if (zChanged) {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            } else {
                                objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                    public final Object invoke(Object obj, Object obj2) {
                                        return c.f(b2Var2, (p) obj, (p) obj2);
                                    }
                                }, 8, null);
                                mVarA.G(objN4);
                            }
                            androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                            mVar2 = mVarA;
                            mVar2.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        z9 = z10;
                        w2Var3 = w2Var4;
                        x1Var2 = x1Var3;
                        jA = j7;
                        f8 = f11;
                        f9 = f12;
                        borderStroke2 = borderStroke;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        eVar3 = eVar2;
                        w2Var3 = w2Var2;
                        z9 = z7;
                        f9 = f7;
                        borderStroke2 = borderStroke;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.j6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i20 |= 48;
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function3)) {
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
                    if (mVarA.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i18 = i8 & 512;
        if (i18 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.changed(borderStroke)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i9 |= i19;
            }
            if ((i8 & 1024) != 0) {
                i20 = i7 | 6;
            } else if ((i7 & 6) == 0) {
                if (mVarA.P(function3)) {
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
                    if (mVarA.changed(this)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i20 |= i22;
                }
                i23 = i20;
                if ((i9 & 306783379) == 306783378) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (mVarA.e(z8, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 8) != 0) {
                            w2VarD = l2.d(0, mVarA, 0, 1);
                            i9 &= -7169;
                        } else {
                            w2VarD = w2Var2;
                        }
                        if (i12 != 0) {
                            z7 = true;
                        }
                        if ((i8 & 32) != 0) {
                            x1VarE = f8.f13232a.e(mVarA, 6);
                            i9 &= -458753;
                        } else {
                            x1VarE = x1Var;
                        }
                        if ((i8 & 64) != 0) {
                            jA = f8.f13232a.a(mVarA, 6);
                            i9 &= -3670017;
                        }
                        if (i14 != 0) {
                            f10 = f8.f13232a.f();
                        } else {
                            f10 = f6;
                        }
                        if (i16 != 0) {
                            fD = f8.f13232a.d();
                        } else {
                            fD = f7;
                        }
                        if (i18 != 0) {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                            borderStroke = null;
                        } else {
                            eVar5 = eVar4;
                            f11 = f10;
                            j7 = jA;
                            x1Var3 = x1VarE;
                            w2Var4 = w2VarD;
                            f12 = fD;
                            z10 = z7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.h(Unit.INSTANCE, j4.j());
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    dVar = (x3.d) mVarA.l(g1.f());
                    iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                    if (z5) {
                        mVarA.s(629991660);
                        objN5 = mVarA.N();
                        if (objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: i1.h6
                                public final Object invoke() {
                                    return c.e(b2Var);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        f.d((Function0) objN5, mVarA, 6);
                        mVarA.q();
                    } else {
                        mVarA.s(630077189);
                        mVarA.q();
                    }
                    objN2 = mVarA.N();
                    if (objN2 == companion.a()) {
                        objN2 = new a1(Boolean.FALSE);
                        mVarA.G(objN2);
                    }
                    a1Var = (a1) objN2;
                    a1Var.h(Boolean.valueOf(z5));
                    if (((Boolean) a1Var.a()).booleanValue()) {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        mVarA.s(630396489);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                            mVarA.G(objN3);
                        }
                        b2Var2 = (b2) objN3;
                        zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                        objN4 = mVarA.N();
                        if (zChanged) {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        } else {
                            objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                                public final Object invoke(Object obj, Object obj2) {
                                    return c.f(b2Var2, (p) obj, (p) obj2);
                                }
                            }, 8, null);
                            mVarA.G(objN4);
                        }
                        androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z9 = z10;
                    w2Var3 = w2Var4;
                    x1Var2 = x1Var3;
                    jA = j7;
                    f8 = f11;
                    f9 = f12;
                    borderStroke2 = borderStroke;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    eVar3 = eVar2;
                    w2Var3 = w2Var2;
                    z9 = z7;
                    f9 = f7;
                    borderStroke2 = borderStroke;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.j6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i20 |= 48;
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i8 & 1024) != 0) {
            i20 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            if (mVarA.P(function3)) {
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
                if (mVarA.changed(this)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i20 |= i22;
            }
            i23 = i20;
            if ((i9 & 306783379) == 306783378) {
                z8 = true;
            } else {
                z8 = true;
            }
            if (mVarA.e(z8, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 8) != 0) {
                        w2VarD = l2.d(0, mVarA, 0, 1);
                        i9 &= -7169;
                    } else {
                        w2VarD = w2Var2;
                    }
                    if (i12 != 0) {
                        z7 = true;
                    }
                    if ((i8 & 32) != 0) {
                        x1VarE = f8.f13232a.e(mVarA, 6);
                        i9 &= -458753;
                    } else {
                        x1VarE = x1Var;
                    }
                    if ((i8 & 64) != 0) {
                        jA = f8.f13232a.a(mVarA, 6);
                        i9 &= -3670017;
                    }
                    if (i14 != 0) {
                        f10 = f8.f13232a.f();
                    } else {
                        f10 = f6;
                    }
                    if (i16 != 0) {
                        fD = f8.f13232a.d();
                    } else {
                        fD = f7;
                    }
                    if (i18 != 0) {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                        borderStroke = null;
                    } else {
                        eVar5 = eVar4;
                        f11 = f10;
                        j7 = jA;
                        x1Var3 = x1VarE;
                        w2Var4 = w2VarD;
                        f12 = fD;
                        z10 = z7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.h(Unit.INSTANCE, j4.j());
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                dVar = (x3.d) mVarA.l(g1.f());
                iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
                if (z5) {
                    mVarA.s(629991660);
                    objN5 = mVarA.N();
                    if (objN5 == companion.a()) {
                        objN5 = new Function0() { // from class: i1.h6
                            public final Object invoke() {
                                return c.e(b2Var);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    f.d((Function0) objN5, mVarA, 6);
                    mVarA.q();
                } else {
                    mVarA.s(630077189);
                    mVarA.q();
                }
                objN2 = mVarA.N();
                if (objN2 == companion.a()) {
                    objN2 = new a1(Boolean.FALSE);
                    mVarA.G(objN2);
                }
                a1Var = (a1) objN2;
                a1Var.h(Boolean.valueOf(z5));
                if (((Boolean) a1Var.a()).booleanValue()) {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    mVarA.s(630396489);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                        mVarA.G(objN3);
                    }
                    b2Var2 = (b2) objN3;
                    zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                    objN4 = mVarA.N();
                    if (zChanged) {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    } else {
                        objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                            public final Object invoke(Object obj, Object obj2) {
                                return c.f(b2Var2, (p) obj, (p) obj2);
                            }
                        }, 8, null);
                        mVarA.G(objN4);
                    }
                    androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                z9 = z10;
                w2Var3 = w2Var4;
                x1Var2 = x1Var3;
                jA = j7;
                f8 = f11;
                f9 = f12;
                borderStroke2 = borderStroke;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                x1Var2 = x1Var;
                f8 = f6;
                eVar3 = eVar2;
                w2Var3 = w2Var2;
                z9 = z7;
                f9 = f7;
                borderStroke2 = borderStroke;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.j6
                    public final Object invoke(Object obj, Object obj2) {
                        return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 |= 48;
        i23 = i20;
        if ((i9 & 306783379) == 306783378) {
            z8 = true;
        } else {
            z8 = true;
        }
        if (mVarA.e(z8, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 8) != 0) {
                    w2VarD = l2.d(0, mVarA, 0, 1);
                    i9 &= -7169;
                } else {
                    w2VarD = w2Var2;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    x1VarE = f8.f13232a.e(mVarA, 6);
                    i9 &= -458753;
                } else {
                    x1VarE = x1Var;
                }
                if ((i8 & 64) != 0) {
                    jA = f8.f13232a.a(mVarA, 6);
                    i9 &= -3670017;
                }
                if (i14 != 0) {
                    f10 = f8.f13232a.f();
                } else {
                    f10 = f6;
                }
                if (i16 != 0) {
                    fD = f8.f13232a.d();
                } else {
                    fD = f7;
                }
                if (i18 != 0) {
                    eVar5 = eVar4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    w2Var4 = w2VarD;
                    f12 = fD;
                    z10 = z7;
                    borderStroke = null;
                } else {
                    eVar5 = eVar4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    w2Var4 = w2VarD;
                    f12 = fD;
                    z10 = z7;
                }
            } else {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 8) != 0) {
                    w2VarD = l2.d(0, mVarA, 0, 1);
                    i9 &= -7169;
                } else {
                    w2VarD = w2Var2;
                }
                if (i12 != 0) {
                    z7 = true;
                }
                if ((i8 & 32) != 0) {
                    x1VarE = f8.f13232a.e(mVarA, 6);
                    i9 &= -458753;
                } else {
                    x1VarE = x1Var;
                }
                if ((i8 & 64) != 0) {
                    jA = f8.f13232a.a(mVarA, 6);
                    i9 &= -3670017;
                }
                if (i14 != 0) {
                    f10 = f8.f13232a.f();
                } else {
                    f10 = f6;
                }
                if (i16 != 0) {
                    fD = f8.f13232a.d();
                } else {
                    fD = f7;
                }
                if (i18 != 0) {
                    eVar5 = eVar4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    w2Var4 = w2VarD;
                    f12 = fD;
                    z10 = z7;
                    borderStroke = null;
                } else {
                    eVar5 = eVar4;
                    f11 = f10;
                    j7 = jA;
                    x1Var3 = x1VarE;
                    w2Var4 = w2VarD;
                    f12 = fD;
                    z10 = z7;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-126848451, i9, i23, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.kt:321)");
            }
            objN = mVarA.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = j4.h(Unit.INSTANCE, j4.j());
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            dVar = (x3.d) mVarA.l(g1.f());
            iA = c4.f(u3.INSTANCE, mVarA, 6).a(dVar);
            if (z5) {
                mVarA.s(629991660);
                objN5 = mVarA.N();
                if (objN5 == companion.a()) {
                    objN5 = new Function0() { // from class: i1.h6
                        public final Object invoke() {
                            return c.e(b2Var);
                        }
                    };
                    mVarA.G(objN5);
                }
                f.d((Function0) objN5, mVarA, 6);
                mVarA.q();
            } else {
                mVarA.s(630077189);
                mVarA.q();
            }
            objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = new a1(Boolean.FALSE);
                mVarA.G(objN2);
            }
            a1Var = (a1) objN2;
            a1Var.h(Boolean.valueOf(z5));
            if (((Boolean) a1Var.a()).booleanValue()) {
                mVarA.s(630396489);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    mVarA.G(objN3);
                }
                b2Var2 = (b2) objN3;
                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                objN4 = mVarA.N();
                if (zChanged) {
                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(b2Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    mVarA.G(objN4);
                } else {
                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(b2Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    mVarA.G(objN4);
                }
                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                mVar2 = mVarA;
                mVar2.q();
            } else {
                mVarA.s(630396489);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = q4.d(f2.b(f2.INSTANCE.a()), null, 2, null);
                    mVarA.G(objN3);
                }
                b2Var2 = (b2) objN3;
                zChanged = mVarA.changed(dVar) | mVarA.w(iA);
                objN4 = mVarA.N();
                if (zChanged) {
                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(b2Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    mVarA.G(objN4);
                } else {
                    objN4 = new y6(dVar, iA, b2Var, 0, new Function2() { // from class: i1.i6
                        public final Object invoke(Object obj, Object obj2) {
                            return c.f(b2Var2, (p) obj, (p) obj2);
                        }
                    }, 8, null);
                    mVarA.G(objN4);
                }
                androidx.compose.ui.window.b.a((y6) objN4, function1, f.l(j(), i(), mVarA, 0), v.e(2063119149, true, new a(eVar5, z10, a1Var, b2Var2, w2Var4, x1Var3, j7, f11, f12, borderStroke, function3), mVarA, 54), mVarA, (i9 & 112) | 3072, 0);
                mVar2 = mVarA;
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            z9 = z10;
            w2Var3 = w2Var4;
            x1Var2 = x1Var3;
            jA = j7;
            f8 = f11;
            f9 = f12;
            borderStroke2 = borderStroke;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            x1Var2 = x1Var;
            f8 = f6;
            eVar3 = eVar2;
            w2Var3 = w2Var2;
            z9 = z7;
            f9 = f7;
            borderStroke2 = borderStroke;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.j6
                public final Object invoke(Object obj, Object obj2) {
                    return c.g(this.f13882a, z5, function0, eVar3, w2Var3, z9, x1Var2, jA, f8, f9, borderStroke2, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public abstract androidx.compose.ui.e h(@NotNull androidx.compose.ui.e eVar, boolean z5);

    public abstract boolean i();

    @NotNull
    public abstract String j();

    @NotNull
    public abstract androidx.compose.ui.e k(@NotNull androidx.compose.ui.e eVar, @NotNull String str, boolean z5);

    private c() {
    }
}
