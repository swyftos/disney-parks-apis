package lk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import g1.af;
import g1.u7;
import g3.z2;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aG\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "displayValidationErrors", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "", "label", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/v;", "fontSize", "", "c", "(Landroidx/compose/ui/Modifier;ZLcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;Ljava/lang/String;JJLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatValidationError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatValidationError.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatValidationErrorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,42:1\n1282#2,6:43\n*S KotlinDebug\n*F\n+ 1 PreChatValidationError.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/PreChatValidationErrorKt\n*L\n32#1:43,6\n*E\n"})
public final class w {
    /* JADX WARN: Code duplicated, block: B:102:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0126  */
    /* JADX WARN: Code duplicated, block: B:92:0x012e  */
    /* JADX WARN: Code duplicated, block: B:94:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0149  */
    /* JADX WARN: Code duplicated, block: B:99:0x016c  */
    public static final void c(Modifier modifier, boolean z, final PreChatErrorType preChatErrorType, final String str, long j, long j2, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        long prechatError;
        long jL;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        final boolean z4;
        final long j3;
        final long j4;
        d3 d3VarF;
        long j5;
        long j6;
        int i4;
        String strE;
        final String strB;
        boolean zChanged;
        Object objO;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(preChatErrorType, "validationError");
        Intrinsics.checkNotNullParameter(str, "label");
        Composer composerD = composer.D(1449957152);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerD.z(preChatErrorType.ordinal())) {
                    i6 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                } else {
                    i6 = 128;
                }
                i3 |= i6;
            }
            if ((i & 3072) == 0) {
                if (composerD.changed(str)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    prechatError = j;
                    int i9 = composerD.A(prechatError) ? 16384 : 8192;
                    i3 |= i9;
                } else {
                    prechatError = j;
                }
                i3 |= i9;
            } else {
                prechatError = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    jL = j2;
                    int i10 = composerD.A(jL) ? 131072 : 65536;
                    i3 |= i10;
                } else {
                    jL = j2;
                }
                i3 |= i10;
            } else {
                jL = j2;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i7 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if ((i2 & 16) != 0) {
                        prechatError = pk0.k.j(u7.a, composerD, u7.b).getPreChat().getPrechatError();
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        jL = u7.a.e(composerD, u7.b).w().l();
                        i3 &= -458753;
                    }
                } else {
                    composerD.r();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                }
                j5 = jL;
                j6 = prechatError;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1449957152, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatValidationError (PreChatValidationError.kt:24)");
                }
                if (z2) {
                    composerD.v(1839431734);
                    i4 = i3 >> 6;
                    strE = nk0.a.e(preChatErrorType, composerD, i4 & 14);
                    if (strE == null) {
                        composerD.v(1187808907);
                        composerD.t();
                        composer2 = composerD;
                    } else {
                        composerD.v(1187808908);
                        strB = b3.h.b(kj0.h.Q0, new Object[]{str, strE}, composerD, 0);
                        zChanged = composerD.changed(strB);
                        objO = composerD.O();
                        if (zChanged || objO == Composer.a.a()) {
                            objO = new Function1() { // from class: lk0.u
                                public final Object invoke(Object obj) {
                                    return w.d(strB, (f0) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        af.g(strE, d3.u.f(modifier2, false, (Function1) objO, 1, (Object) null), j6, (i3) null, j5, (y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, (i4 & 896) | ((i3 >> 3) & 57344), 0, 262120);
                        composer2 = composerD;
                        composer2.t();
                    }
                } else {
                    composer2 = composerD;
                    composer2.v(1186671394);
                }
                composer2.t();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier2;
                z4 = z2;
                j3 = j6;
                j4 = j5;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z4 = z2;
                j3 = prechatError;
                j4 = jL;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.e(modifier3, z4, preChatErrorType, str, j3, j4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 384) == 0) {
            if (composerD.z(preChatErrorType.ordinal())) {
                i6 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i & 3072) == 0) {
            if (composerD.changed(str)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                prechatError = j;
                if (composerD.A(prechatError)) {
                }
                i3 |= i9;
            } else {
                prechatError = j;
            }
            i3 |= i9;
        } else {
            prechatError = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                jL = j2;
                if (composerD.A(jL)) {
                }
                i3 |= i10;
            } else {
                jL = j2;
            }
            i3 |= i10;
        } else {
            jL = j2;
        }
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if ((i2 & 16) != 0) {
                    prechatError = pk0.k.j(u7.a, composerD, u7.b).getPreChat().getPrechatError();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    jL = u7.a.e(composerD, u7.b).w().l();
                    i3 &= -458753;
                }
            } else {
                if (i7 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if ((i2 & 16) != 0) {
                    prechatError = pk0.k.j(u7.a, composerD, u7.b).getPreChat().getPrechatError();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    jL = u7.a.e(composerD, u7.b).w().l();
                    i3 &= -458753;
                }
            }
            j5 = jL;
            j6 = prechatError;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1449957152, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatValidationError (PreChatValidationError.kt:24)");
            }
            if (z2) {
                composerD.v(1839431734);
                i4 = i3 >> 6;
                strE = nk0.a.e(preChatErrorType, composerD, i4 & 14);
                if (strE == null) {
                    composerD.v(1187808907);
                    composerD.t();
                    composer2 = composerD;
                } else {
                    composerD.v(1187808908);
                    strB = b3.h.b(kj0.h.Q0, new Object[]{str, strE}, composerD, 0);
                    zChanged = composerD.changed(strB);
                    objO = composerD.O();
                    if (zChanged) {
                        objO = new Function1() { // from class: lk0.u
                            public final Object invoke(Object obj) {
                                return w.d(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: lk0.u
                            public final Object invoke(Object obj) {
                                return w.d(strB, (f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    af.g(strE, d3.u.f(modifier2, false, (Function1) objO, 1, (Object) null), j6, (i3) null, j5, (y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, (i4 & 896) | ((i3 >> 3) & 57344), 0, 262120);
                    composer2 = composerD;
                    composer2.t();
                }
            } else {
                composer2 = composerD;
                composer2.v(1186671394);
            }
            composer2.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier2;
            z4 = z2;
            j3 = j6;
            j4 = j5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z4 = z2;
            j3 = prechatError;
            j4 = jL;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: lk0.v
                public final Object invoke(Object obj, Object obj2) {
                    return w.e(modifier3, z4, preChatErrorType, str, j3, j4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(Modifier modifier, boolean z, PreChatErrorType preChatErrorType, String str, long j, long j2, int i, int i2, Composer composer, int i3) {
        c(modifier, z, preChatErrorType, str, j, j2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
