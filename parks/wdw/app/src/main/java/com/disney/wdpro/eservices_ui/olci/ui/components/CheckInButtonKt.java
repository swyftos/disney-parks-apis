package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import com.looksery.sdk.touch.Gestures;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a9\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001a/\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/Function0;", "", "onClick", "", "title", "Landroidx/compose/ui/e;", "modifier", "Lj3/g3;", "textStyle", "CheckInButton", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/e;Lj3/g3;Ln1/m;II)V", "CheckInOutlinedButton", "CheckInTextButton", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/e;Ln1/m;II)V", "CheckInButtonPreview", "(Ln1/m;I)V", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckInButtonKt {
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099 A[PHI: r2 r3
  0x0099: PHI (r2v14 int) = (r2v7 int), (r2v15 int) binds: [B:59:0x00a3, B:53:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r3v10 androidx.compose.ui.e) = (r3v5 androidx.compose.ui.e), (r3v12 androidx.compose.ui.e) binds: [B:59:0x00a3, B:53:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void CheckInButton(@NotNull final Function0<Unit> function0, @NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable j3.g3 g3Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        j3.g3 g3Var2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final j3.g3 g3Var3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final j3.g3 g3VarO;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(1519580100);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    g3Var2 = g3Var;
                    int i5 = mVarA.changed(g3Var2) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    g3Var2 = g3Var;
                }
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i4 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        g3VarO = TypeKt.getVistaTypography().o();
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1519580100, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButton (CheckInButton.kt:32)");
                    }
                    androidx.compose.ui.e eVar5 = eVar4;
                    i1.y0.f(function0, eVar5, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(1730630580, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInButtonKt.CheckInButton$lambda$0(str, g3VarO, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar5;
                    g3Var3 = g3VarO;
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar4 = eVar2;
                }
                g3VarO = g3Var2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1519580100, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButton (CheckInButton.kt:32)");
                }
                androidx.compose.ui.e eVar6 = eVar4;
                i1.y0.f(function0, eVar6, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(1730630580, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInButtonKt.CheckInButton$lambda$0(str, g3VarO, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar6;
                g3Var3 = g3VarO;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                g3Var3 = g3Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInButtonKt.CheckInButton$lambda$1(function0, str, eVar3, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                }
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            i3 |= i5;
        } else {
            g3Var2 = g3Var;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    g3VarO = TypeKt.getVistaTypography().o();
                } else {
                    g3VarO = g3Var2;
                }
            } else {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    g3VarO = TypeKt.getVistaTypography().o();
                } else {
                    g3VarO = g3Var2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1519580100, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButton (CheckInButton.kt:32)");
            }
            androidx.compose.ui.e eVar7 = eVar4;
            i1.y0.f(function0, eVar7, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(1730630580, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInButtonKt.CheckInButton$lambda$0(str, g3VarO, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar7;
            g3Var3 = g3VarO;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            g3Var3 = g3Var2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.j
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInButtonKt.CheckInButton$lambda$1(function0, str, eVar3, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInButton$lambda$0(String str, j3.g3 g3Var, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$Button");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1730630580, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButton.<anonymous> (CheckInButton.kt:37)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 131070);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInButton$lambda$1(Function0 function0, String str, androidx.compose.ui.e eVar, j3.g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        CheckInButton(function0, str, eVar, g3Var, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void CheckInButtonPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(409214486);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(409214486, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInButtonPreview (CheckInButton.kt:76)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInButtonKt.INSTANCE.getLambda$1087559327$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.o
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInButtonKt.CheckInButtonPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInButtonPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInButtonPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099 A[PHI: r2 r3
  0x0099: PHI (r2v14 int) = (r2v7 int), (r2v15 int) binds: [B:59:0x00a3, B:53:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x0099: PHI (r3v10 androidx.compose.ui.e) = (r3v5 androidx.compose.ui.e), (r3v12 androidx.compose.ui.e) binds: [B:59:0x00a3, B:53:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void CheckInOutlinedButton(@NotNull final Function0<Unit> function0, @NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable j3.g3 g3Var, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        j3.g3 g3Var2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final j3.g3 g3Var3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final j3.g3 g3VarE;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(-1406487866);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    g3Var2 = g3Var;
                    int i5 = mVarA.changed(g3Var2) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    g3Var2 = g3Var;
                }
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i4 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        g3VarE = TypeKt.getVistaTypography().E();
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1406487866, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInOutlinedButton (CheckInButton.kt:47)");
                    }
                    androidx.compose.ui.e eVar5 = eVar4;
                    i1.y0.k(function0, eVar5, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-953690824, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return CheckInButtonKt.CheckInOutlinedButton$lambda$0(str, g3VarE, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar5;
                    g3Var3 = g3VarE;
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar4 = eVar2;
                }
                g3VarE = g3Var2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1406487866, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInOutlinedButton (CheckInButton.kt:47)");
                }
                androidx.compose.ui.e eVar6 = eVar4;
                i1.y0.k(function0, eVar6, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-953690824, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInButtonKt.CheckInOutlinedButton$lambda$0(str, g3VarE, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar6;
                g3Var3 = g3VarE;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                g3Var3 = g3Var2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInButtonKt.CheckInOutlinedButton$lambda$1(function0, str, eVar3, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                g3Var2 = g3Var;
                if (mVarA.changed(g3Var2)) {
                }
                i3 |= i5;
            } else {
                g3Var2 = g3Var;
            }
            i3 |= i5;
        } else {
            g3Var2 = g3Var;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    g3VarE = TypeKt.getVistaTypography().E();
                } else {
                    g3VarE = g3Var2;
                }
            } else {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    g3VarE = TypeKt.getVistaTypography().E();
                } else {
                    g3VarE = g3Var2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1406487866, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInOutlinedButton (CheckInButton.kt:47)");
            }
            androidx.compose.ui.e eVar7 = eVar4;
            i1.y0.k(function0, eVar7, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-953690824, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInButtonKt.CheckInOutlinedButton$lambda$0(str, g3VarE, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar7;
            g3Var3 = g3VarE;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            g3Var3 = g3Var2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.l
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInButtonKt.CheckInOutlinedButton$lambda$1(function0, str, eVar3, g3Var3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOutlinedButton$lambda$0(String str, j3.g3 g3Var, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-953690824, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInOutlinedButton.<anonymous> (CheckInButton.kt:52)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3Var, mVar, 0, 0, 131070);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInOutlinedButton$lambda$1(Function0 function0, String str, androidx.compose.ui.e eVar, j3.g3 g3Var, int i, int i2, n1.m mVar, int i3) {
        CheckInOutlinedButton(function0, str, eVar, g3Var, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void CheckInTextButton(@NotNull final Function0<Unit> function0, @NotNull final String str, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        n1.w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(str, "title");
        n1.m mVarA = mVar.A(268801689);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(268801689, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextButton (CheckInButton.kt:61)");
                }
                androidx.compose.ui.e eVar5 = eVar4;
                i1.y0.m(function0, eVar5, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-443775082, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInButtonKt.CheckInTextButton$lambda$0(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar5;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInButtonKt.CheckInTextButton$lambda$1(function0, str, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(268801689, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextButton (CheckInButton.kt:61)");
            }
            androidx.compose.ui.e eVar6 = eVar4;
            i1.y0.m(function0, eVar6, false, (androidx.compose.ui.graphics.x1) null, (i1.q0) null, (i1.s0) null, (androidx.compose.foundation.t) null, (androidx.compose.foundation.layout.s2) null, (f0.m) null, v1.v.e(-443775082, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.m
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInButtonKt.CheckInTextButton$lambda$0(str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 805306368 | ((i3 >> 3) & 112), 508);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar6;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.n
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInButtonKt.CheckInTextButton$lambda$1(function0, str, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextButton$lambda$0(String str, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-443775082, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTextButton.<anonymous> (CheckInButton.kt:66)");
            }
            jg.j(str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_primary, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().c(), mVar, 0, 0, 131066);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTextButton$lambda$1(Function0 function0, String str, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        CheckInTextButton(function0, str, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
