package vj0;

import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import g3.d0;
import g3.g0;
import i1.jg;
import i1.z7;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n3.e0;
import n3.z;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aG\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "displayValidationErrors", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "", AnnotatedPrivateKey.LABEL, "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/v;", "fontSize", "", "c", "(Landroidx/compose/ui/e;ZLcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;Ljava/lang/String;JJLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void c(@Nullable androidx.compose.ui.e eVar, boolean z, @NotNull final PreChatErrorType preChatErrorType, @NotNull final String str, long j, long j2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z2;
        long prechatError;
        long jL;
        boolean z3;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final boolean z4;
        final long j3;
        final long j4;
        w3 w3VarC;
        long j5;
        long j6;
        int i4;
        String strE;
        final String strB;
        boolean zChanged;
        Object objN;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(preChatErrorType, "validationError");
        Intrinsics.checkNotNullParameter(str, AnnotatedPrivateKey.LABEL);
        n1.m mVarA = mVar.A(1449957152);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= mVarA.t(z2) ? 32 : 16;
            }
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                if (mVarA.w(preChatErrorType.ordinal())) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i3 |= i6;
            }
            if ((i & 3072) == 0) {
                if (mVarA.changed(str)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    prechatError = j;
                    int i9 = mVarA.x(prechatError) ? 16384 : 8192;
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
                    int i10 = mVarA.x(jL) ? 131072 : 65536;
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
            if (mVarA.e(z3, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i7 != 0) {
                        eVar2 = androidx.compose.ui.e.a;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if ((i2 & 16) != 0) {
                        prechatError = zj0.k.j(z7.a, mVarA, z7.b).getPreChat().getPrechatError();
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        jL = z7.a.e(mVarA, z7.b).y().l();
                        i3 &= -458753;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                }
                j5 = jL;
                j6 = prechatError;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1449957152, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatValidationError (PreChatValidationError.kt:24)");
                }
                if (z2) {
                    mVarA.s(1839431734);
                    i4 = i3 >> 6;
                    strE = xj0.a.e(preChatErrorType, mVarA, i4 & 14);
                    if (strE == null) {
                        mVarA.s(1187808907);
                        mVarA.q();
                        mVar2 = mVarA;
                    } else {
                        mVarA.s(1187808908);
                        strB = e3.h.b(ui0.h.Q0, new Object[]{str, strE}, mVarA, 0);
                        zChanged = mVarA.changed(strB);
                        objN = mVarA.N();
                        if (zChanged || objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: vj0.u
                                public final Object invoke(Object obj) {
                                    return w.d(strB, (g0) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        jg.j(strE, g3.u.f(eVar2, false, (Function1) objN, 1, (Object) null), j6, (i3) null, j5, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, (i4 & 896) | ((i3 >> 3) & 57344), 0, 262120);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                } else {
                    mVar2 = mVarA;
                    mVar2.s(1186671394);
                }
                mVar2.q();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar2;
                z4 = z2;
                j3 = j6;
                j4 = j5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                z4 = z2;
                j3 = prechatError;
                j4 = jL;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.v
                    public final Object invoke(Object obj, Object obj2) {
                        return w.e(eVar3, z4, preChatErrorType, str, j3, j4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            if (mVarA.w(preChatErrorType.ordinal())) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i & 3072) == 0) {
            if (mVarA.changed(str)) {
                i5 = NewHope.SENDB_BYTES;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                prechatError = j;
                if (mVarA.x(prechatError)) {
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
                if (mVarA.x(jL)) {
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
        if (mVarA.e(z3, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if ((i2 & 16) != 0) {
                    prechatError = zj0.k.j(z7.a, mVarA, z7.b).getPreChat().getPrechatError();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    jL = z7.a.e(mVarA, z7.b).y().l();
                    i3 &= -458753;
                }
            } else {
                if (i7 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if ((i2 & 16) != 0) {
                    prechatError = zj0.k.j(z7.a, mVarA, z7.b).getPreChat().getPrechatError();
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    jL = z7.a.e(mVarA, z7.b).y().l();
                    i3 &= -458753;
                }
            }
            j5 = jL;
            j6 = prechatError;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1449957152, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.PreChatValidationError (PreChatValidationError.kt:24)");
            }
            if (z2) {
                mVarA.s(1839431734);
                i4 = i3 >> 6;
                strE = xj0.a.e(preChatErrorType, mVarA, i4 & 14);
                if (strE == null) {
                    mVarA.s(1187808907);
                    mVarA.q();
                    mVar2 = mVarA;
                } else {
                    mVarA.s(1187808908);
                    strB = e3.h.b(ui0.h.Q0, new Object[]{str, strE}, mVarA, 0);
                    zChanged = mVarA.changed(strB);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = new Function1() { // from class: vj0.u
                            public final Object invoke(Object obj) {
                                return w.d(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    } else {
                        objN = new Function1() { // from class: vj0.u
                            public final Object invoke(Object obj) {
                                return w.d(strB, (g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    jg.j(strE, g3.u.f(eVar2, false, (Function1) objN, 1, (Object) null), j6, (i3) null, j5, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, (i4 & 896) | ((i3 >> 3) & 57344), 0, 262120);
                    mVar2 = mVarA;
                    mVar2.q();
                }
            } else {
                mVar2 = mVarA;
                mVar2.s(1186671394);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar2;
            z4 = z2;
            j3 = j6;
            j4 = j5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            z4 = z2;
            j3 = prechatError;
            j4 = jL;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vj0.v
                public final Object invoke(Object obj, Object obj2) {
                    return w.e(eVar3, z4, preChatErrorType, str, j3, j4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(androidx.compose.ui.e eVar, boolean z, PreChatErrorType preChatErrorType, String str, long j, long j2, int i, int i2, n1.m mVar, int i3) {
        c(eVar, z, preChatErrorType, str, j, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
