package p000qk0;

import android.view.View;
import android.view.Window;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.j;
import i1.jg;
import i1.k;
import i1.r0;
import i1.s0;
import i1.y0;
import i1.z7;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.e0;
import n3.z;
import nk0.h;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.i18n.TextBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import v1.v;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aY\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aY\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\r2\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", MessageBundle.TITLE_ENTRY, TextBundle.TEXT_ENTRY, "Lkotlin/Function0;", "", "onDismiss", "onConfirm", "dismissText", "confirmText", "Landroidx/compose/ui/window/j;", "properties", "i", "(IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/ui/window/j;Ln1/m;II)V", "", "j", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/window/j;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlertDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/AlertDialogKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,96:1\n75#2:97\n*S KotlinDebug\n*F\n+ 1 AlertDialog.kt\ncom/salesforce/android/smi/ui/internal/common/component/AlertDialogKt\n*L\n55#1:97\n*E\n"})
public final class m {
    /* JADX WARN: Code duplicated, block: B:100:0x015b  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0148  */
    /* JADX WARN: Code duplicated, block: B:97:0x014f  */
    public static final void i(final int i, final int i2, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, int i3, int i4, @Nullable j jVar, @Nullable n1.m mVar, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        j jVar2;
        boolean z;
        final int i10;
        final int i11;
        final j jVar3;
        w3 w3VarC;
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onConfirm");
        n1.m mVarA = mVar.A(-1097934172);
        if ((i5 & 6) == 0) {
            i7 = (mVarA.w(i) ? 4 : 2) | i5;
        } else {
            i7 = i5;
        }
        if ((i5 & 48) == 0) {
            i7 |= mVarA.w(i2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i7 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i7 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            if ((i6 & 16) == 0) {
                i8 = i3;
                int i12 = mVarA.w(i8) ? 16384 : 8192;
                i7 |= i12;
            } else {
                i8 = i3;
            }
            i7 |= i12;
        } else {
            i8 = i3;
        }
        if ((196608 & i5) == 0) {
            if ((i6 & 32) == 0) {
                i9 = i4;
                int i13 = mVarA.w(i9) ? 131072 : 65536;
                i7 |= i13;
            } else {
                i9 = i4;
            }
            i7 |= i13;
        } else {
            i9 = i4;
        }
        int i14 = i6 & 64;
        if (i14 == 0) {
            if ((1572864 & i5) == 0) {
                jVar2 = jVar;
                i7 |= mVarA.changed(jVar2) ? 1048576 : 524288;
            }
            if ((599187 & i7) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i7 & 1)) {
                mVarA.Q();
                if ((i5 & 1) != 0 || mVarA.p()) {
                    if ((i6 & 16) != 0) {
                        i8 = h.smi_action_cancel;
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        i9 = h.smi_form_message_footer_submit;
                        i7 &= -458753;
                    }
                    if (i14 != 0) {
                        jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    }
                } else {
                    mVarA.n();
                    if ((i6 & 16) != 0) {
                        i7 &= -57345;
                    }
                    if ((i6 & 32) != 0) {
                        i7 &= -458753;
                    }
                }
                int i15 = i8;
                int i16 = i9;
                j jVar4 = jVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1097934172, i7, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog (AlertDialog.kt:27)");
                }
                j(e3.h.a(i, mVarA, i7 & 14), e3.h.a(i2, mVarA, (i7 >> 3) & 14), function0, function1, e3.h.a(i15, mVarA, (i7 >> 12) & 14), e3.h.a(i16, mVarA, (i7 >> 15) & 14), jVar4, mVarA, i7 & 3678080, 0);
                if (w.P()) {
                    w.X();
                }
                jVar3 = jVar4;
                i10 = i15;
                i11 = i16;
            } else {
                mVarA.n();
                i10 = i8;
                i11 = i9;
                jVar3 = jVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: qk0.e
                    public final Object invoke(Object obj, Object obj2) {
                        return m.k(i, i2, function0, function1, i10, i11, jVar3, i5, i6, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i7 |= 1572864;
        jVar2 = jVar;
        if ((599187 & i7) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i7 & 1)) {
            mVarA.Q();
            if ((i5 & 1) != 0) {
                if ((i6 & 16) != 0) {
                    i8 = h.smi_action_cancel;
                    i7 &= -57345;
                }
                if ((i6 & 32) != 0) {
                    i9 = h.smi_form_message_footer_submit;
                    i7 &= -458753;
                }
                if (i14 != 0) {
                    jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
            } else {
                if ((i6 & 16) != 0) {
                    i8 = h.smi_action_cancel;
                    i7 &= -57345;
                }
                if ((i6 & 32) != 0) {
                    i9 = h.smi_form_message_footer_submit;
                    i7 &= -458753;
                }
                if (i14 != 0) {
                    jVar2 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                }
            }
            int i17 = i8;
            int i18 = i9;
            j jVar5 = jVar2;
            mVarA.H();
            if (w.P()) {
                w.Y(-1097934172, i7, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog (AlertDialog.kt:27)");
            }
            j(e3.h.a(i, mVarA, i7 & 14), e3.h.a(i2, mVarA, (i7 >> 3) & 14), function0, function1, e3.h.a(i17, mVarA, (i7 >> 12) & 14), e3.h.a(i18, mVarA, (i7 >> 15) & 14), jVar5, mVarA, i7 & 3678080, 0);
            if (w.P()) {
                w.X();
            }
            jVar3 = jVar5;
            i10 = i17;
            i11 = i18;
        } else {
            mVarA.n();
            i10 = i8;
            i11 = i9;
            jVar3 = jVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.e
                public final Object invoke(Object obj, Object obj2) {
                    return m.k(i, i2, function0, function1, i10, i11, jVar3, i5, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1 A[PHI: r7 r8 r9
  0x00f1: PHI (r7v20 int) = (r7v13 int), (r7v22 int), (r7v23 int) binds: [B:88:0x0111, B:79:0x00ee, B:80:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r8v13 java.lang.String) = (r8v7 java.lang.String), (r8v5 java.lang.String), (r8v5 java.lang.String) binds: [B:88:0x0111, B:79:0x00ee, B:80:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r9v13 java.lang.String) = (r9v5 java.lang.String), (r9v3 java.lang.String), (r9v3 java.lang.String) binds: [B:88:0x0111, B:79:0x00ee, B:80:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x010a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c0  */
    public static final void j(@NotNull final String str, @NotNull final String str2, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable String str3, @Nullable String str4, @Nullable j jVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        String strA;
        String strA2;
        j jVar2;
        boolean z;
        n1.m mVar2;
        final String str5;
        final String str6;
        final j jVar3;
        w3 w3VarC;
        int i4;
        final String str7;
        final String str8;
        j jVar4;
        Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(str2, TextBundle.TEXT_ENTRY);
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onConfirm");
        n1.m mVarA = mVar.A(-833411624);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                strA = str3;
                int i5 = mVarA.changed(strA) ? 16384 : 8192;
                i3 |= i5;
            } else {
                strA = str3;
            }
            i3 |= i5;
        } else {
            strA = str3;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                strA2 = str4;
                int i6 = mVarA.changed(strA2) ? 131072 : 65536;
                i3 |= i6;
            } else {
                strA2 = str4;
            }
            i3 |= i6;
        } else {
            strA2 = str4;
        }
        int i7 = i2 & 64;
        if (i7 == 0) {
            if ((1572864 & i) == 0) {
                jVar2 = jVar;
                i3 |= mVarA.changed(jVar2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if ((i2 & 16) != 0) {
                        strA = e3.h.a(h.smi_action_cancel, mVarA, 0);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        strA2 = e3.h.a(h.smi_form_message_footer_submit, mVarA, 0);
                        i3 &= -458753;
                    }
                    if (i7 != 0) {
                        String str9 = strA2;
                        i4 = i3;
                        str7 = strA;
                        str8 = str9;
                        jVar4 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-833411624, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog (AlertDialog.kt:48)");
                    }
                    String str10 = str7;
                    mVar2 = mVarA;
                    String str11 = str8;
                    k.b(function0, v.e(-681718128, true, new Function2() { // from class: qk0.f
                        public final Object invoke(Object obj, Object obj2) {
                            return m.l(function1, str8, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), (e) null, v.e(-194644402, true, new Function2() { // from class: qk0.g
                        public final Object invoke(Object obj, Object obj2) {
                            return m.n(function0, str7, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), (Function2) null, v.e(292429324, true, new Function2() { // from class: qk0.h
                        public final Object invoke(Object obj, Object obj2) {
                            return m.p(str, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), v.e(535966187, true, new Function2() { // from class: qk0.i
                        public final Object invoke(Object obj, Object obj2) {
                            return m.q(str2, (m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), (x1) null, sl0.k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, 0.0f, jVar4, mVar2, ((i4 >> 6) & 14) | 1772592, (i4 >> 9) & 7168, 7828);
                    if (w.P()) {
                        w.X();
                    }
                    str5 = str10;
                    jVar3 = jVar4;
                    str6 = str11;
                } else {
                    mVarA.n();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                }
                String str12 = strA2;
                i4 = i3;
                str7 = strA;
                str8 = str12;
                jVar4 = jVar2;
                mVarA.H();
                if (w.P()) {
                    w.Y(-833411624, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog (AlertDialog.kt:48)");
                }
                String str13 = str7;
                mVar2 = mVarA;
                String str14 = str8;
                k.b(function0, v.e(-681718128, true, new Function2() { // from class: qk0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return m.l(function1, str8, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), (e) null, v.e(-194644402, true, new Function2() { // from class: qk0.g
                    public final Object invoke(Object obj, Object obj2) {
                        return m.n(function0, str7, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), (Function2) null, v.e(292429324, true, new Function2() { // from class: qk0.h
                    public final Object invoke(Object obj, Object obj2) {
                        return m.p(str, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), v.e(535966187, true, new Function2() { // from class: qk0.i
                    public final Object invoke(Object obj, Object obj2) {
                        return m.q(str2, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), (x1) null, sl0.k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, 0.0f, jVar4, mVar2, ((i4 >> 6) & 14) | 1772592, (i4 >> 9) & 7168, 7828);
                if (w.P()) {
                    w.X();
                }
                str5 = str13;
                jVar3 = jVar4;
                str6 = str14;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                str5 = strA;
                str6 = strA2;
                jVar3 = jVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: qk0.j
                    public final Object invoke(Object obj, Object obj2) {
                        return m.r(str, str2, function0, function1, str5, str6, jVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        jVar2 = jVar;
        if ((599187 & i3) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if ((i2 & 16) != 0) {
                    strA = e3.h.a(h.smi_action_cancel, mVarA, 0);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    strA2 = e3.h.a(h.smi_form_message_footer_submit, mVarA, 0);
                    i3 &= -458753;
                }
                if (i7 != 0) {
                    String str15 = strA2;
                    i4 = i3;
                    str7 = strA;
                    str8 = str15;
                    jVar4 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    String str16 = strA2;
                    i4 = i3;
                    str7 = strA;
                    str8 = str16;
                    jVar4 = jVar2;
                }
            } else {
                if ((i2 & 16) != 0) {
                    strA = e3.h.a(h.smi_action_cancel, mVarA, 0);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    strA2 = e3.h.a(h.smi_form_message_footer_submit, mVarA, 0);
                    i3 &= -458753;
                }
                if (i7 != 0) {
                    String str17 = strA2;
                    i4 = i3;
                    str7 = strA;
                    str8 = str17;
                    jVar4 = new j(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    String str18 = strA2;
                    i4 = i3;
                    str7 = strA;
                    str8 = str18;
                    jVar4 = jVar2;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-833411624, i4, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog (AlertDialog.kt:48)");
            }
            String str19 = str7;
            mVar2 = mVarA;
            String str110 = str8;
            k.b(function0, v.e(-681718128, true, new Function2() { // from class: qk0.f
                public final Object invoke(Object obj, Object obj2) {
                    return m.l(function1, str8, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (e) null, v.e(-194644402, true, new Function2() { // from class: qk0.g
                public final Object invoke(Object obj, Object obj2) {
                    return m.n(function0, str7, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (Function2) null, v.e(292429324, true, new Function2() { // from class: qk0.h
                public final Object invoke(Object obj, Object obj2) {
                    return m.p(str, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), v.e(535966187, true, new Function2() { // from class: qk0.i
                public final Object invoke(Object obj, Object obj2) {
                    return m.q(str2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), (x1) null, sl0.k.j(z7.a, mVarA, z7.b).getCommon().getCardBackground(), 0L, 0L, 0L, 0.0f, jVar4, mVar2, ((i4 >> 6) & 14) | 1772592, (i4 >> 9) & 7168, 7828);
            if (w.P()) {
                w.X();
            }
            str5 = str19;
            jVar3 = jVar4;
            str6 = str110;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str5 = strA;
            str6 = strA2;
            jVar3 = jVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qk0.j
                public final Object invoke(Object obj, Object obj2) {
                    return m.r(str, str2, function0, function1, str5, str6, jVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(int i, int i2, Function0 function0, Function0 function1, int i3, int i4, j jVar, int i5, int i6, n1.m mVar, int i7) {
        i(i, i2, function0, function1, i3, i4, jVar, mVar, b3.a(i5 | 1), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function0 function0, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-681718128, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous> (AlertDialog.kt:69)");
            }
            y0.m(function0, (e) null, false, (x1) null, r0.a.w(0L, sl0.k.j(z7.a, mVar, z7.b).getCommon().getButtonText(), 0L, 0L, mVar, r0.r << 12, 13), (s0) null, (t) null, (s2) null, (f0.m) null, v.e(1033670515, true, new Function3() { // from class: qk0.l
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.m(str, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 805306368, 494);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1033670515, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous>.<anonymous> (AlertDialog.kt:73)");
            }
            jg.j(str, (e) null, 0L, (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-194644402, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous> (AlertDialog.kt:77)");
            }
            y0.m(function0, (e) null, false, (x1) null, r0.a.w(0L, sl0.k.j(z7.a, mVar, z7.b).getCommon().getButtonText(), 0L, 0L, mVar, r0.r << 12, 13), (s0) null, (t) null, (s2) null, (f0.m) null, v.e(1520744241, true, new Function3() { // from class: qk0.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.o(str, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 805306368, 494);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(1520744241, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous>.<anonymous> (AlertDialog.kt:81)");
            }
            jg.j(str, (e) null, 0L, (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(String str, n1.m mVar, int i) {
        Window window;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(292429324, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous> (AlertDialog.kt:54)");
            }
            androidx.compose.ui.window.k parent = ((View) mVar.l(AndroidCompositionLocals_androidKt.k())).getParent();
            androidx.compose.ui.window.k kVar = parent instanceof androidx.compose.ui.window.k ? parent : null;
            if (kVar != null && (window = kVar.getWindow()) != null) {
                window.setDimAmount(0.2f);
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(str, (e) null, sl0.k.j(z7Var, mVar, i2).getCommon().getCardHeadlineText(), (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar, i2).A(), mVar, 0, 0, 131066);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(535966187, i, -1, "com.salesforce.android.smi.ui.internal.common.component.ChatFeedAlertDialog.<anonymous> (AlertDialog.kt:62)");
            }
            z7 z7Var = z7.a;
            int i2 = z7.b;
            jg.j(str, (e) null, sl0.k.j(z7Var, mVar, i2).getCommon().getCardSubheaderText(), (i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, z7Var.e(mVar, i2).C(), mVar, 0, 0, 131066);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, String str2, Function0 function0, Function0 function1, String str3, String str4, j jVar, int i, int i2, n1.m mVar, int i3) {
        j(str, str2, function0, function1, str3, str4, jVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
