package com.disney.wdpro.photopasslib.ui.compose.widget;

import android.content.Context;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassFontSizes;
import i1.jg;
import j3.b3;
import j3.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\b\u001aG\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d²\u0006\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lj3/e;", "text", "Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;", "photoPassFontSizes", "Landroidx/compose/ui/e;", "modifier", "", "DisclaimerText", "(Lj3/e;Lcom/disney/wdpro/photopasslib/ui/theme/PhotoPassFontSizes;Landroidx/compose/ui/e;Ln1/m;I)V", "DisclaimerContentLink", "", "colorResource", "Lx3/v;", "fontSize", "Lkotlin/Function1;", "Lj3/b3;", "onTextLayout", "TWDCFontLight-n82DnDo", "(Lj3/e;Landroidx/compose/ui/e;IJLkotlin/jvm/functions/Function1;Ln1/m;II)V", "TWDCFontLight", "TWDCFontBlack-JHQioms", "(Lj3/e;Landroidx/compose/ui/e;IJLn1/m;II)V", "TWDCFontBlack", "Ln3/m;", "TWCDFont", "Ln3/m;", "getTWCDFont", "()Ln3/m;", "textLayoutResult", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComponentTextUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComponentTextUI.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComponentTextUIKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,119:1\n75#2:120\n1282#3,6:121\n1282#3,6:127\n1282#3,6:133\n1282#3,6:139\n85#4:145\n117#4,2:146\n*S KotlinDebug\n*F\n+ 1 ComponentTextUI.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/ComponentTextUIKt\n*L\n43#1:120\n44#1:121,6\n48#1:127,6\n62#1:133,6\n76#1:139,6\n44#1:145\n44#1:146,2\n*E\n"})
public final class ComponentTextUIKt {

    @NotNull
    private static final n3.m TWCDFont;

    static {
        int i = R.font.twdc_font_roman;
        n3.e0.a aVar = n3.e0.b;
        TWCDFont = n3.n.c(new n3.l[]{n3.t.b(i, aVar.f(), 0, 0, 12, (Object) null), n3.t.b(R.font.twdc_font_light, aVar.d(), 0, 0, 12, (Object) null), n3.t.b(R.font.twdc_font_black_900, aVar.a(), 0, 0, 12, (Object) null)});
    }

    public static final void DisclaimerContentLink(@NotNull j3.e eVar, @NotNull final PhotoPassFontSizes photoPassFontSizes, @NotNull final androidx.compose.ui.e eVar2, @Nullable n1.m mVar, final int i) {
        int i2;
        final j3.e eVar3;
        Intrinsics.checkNotNullParameter(eVar, "text");
        Intrinsics.checkNotNullParameter(photoPassFontSizes, "photoPassFontSizes");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        n1.m mVarA = mVar.A(-1702347265);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(photoPassFontSizes) : mVarA.P(photoPassFontSizes) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(eVar2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1702347265, i2, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.DisclaimerContentLink (ComponentTextUI.kt:41)");
            }
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            Unit unit = Unit.INSTANCE;
            int i3 = i2 & 14;
            boolean zP = mVarA.P(context) | (i3 == 4);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new ComponentTextUIKt$DisclaimerContentLink$1$1(eVar, b2Var, context);
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarC = t2.t0.c(eVar2, unit, (PointerInputEventHandler) objN2);
            int i4 = R.color.text_dark_blue;
            long jMo449getContentSmallXSAIIZE = photoPassFontSizes.mo449getContentSmallXSAIIZE();
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.g
                    public final Object invoke(Object obj) {
                        return ComponentTextUIKt.DisclaimerContentLink$lambda$4$0(b2Var, (b3) obj);
                    }
                };
                mVarA.G(objN3);
            }
            eVar3 = eVar;
            m406TWDCFontLightn82DnDo(eVar3, eVarC, i4, jMo449getContentSmallXSAIIZE, (Function1) objN3, mVarA, i3 | 24576, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            eVar3 = eVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.h
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentTextUIKt.DisclaimerContentLink$lambda$5(eVar3, photoPassFontSizes, eVar2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b3 DisclaimerContentLink$lambda$1(b2<b3> b2Var) {
        return (b3) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclaimerContentLink$lambda$4$0(b2 b2Var, b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "result");
        b2Var.setValue(b3Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclaimerContentLink$lambda$5(j3.e eVar, PhotoPassFontSizes photoPassFontSizes, androidx.compose.ui.e eVar2, int i, n1.m mVar, int i2) {
        DisclaimerContentLink(eVar, photoPassFontSizes, eVar2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DisclaimerText(@NotNull j3.e eVar, @NotNull final PhotoPassFontSizes photoPassFontSizes, @NotNull androidx.compose.ui.e eVar2, @Nullable n1.m mVar, final int i) {
        int i2;
        final j3.e eVar3;
        final androidx.compose.ui.e eVar4;
        Intrinsics.checkNotNullParameter(eVar, "text");
        Intrinsics.checkNotNullParameter(photoPassFontSizes, "photoPassFontSizes");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        n1.m mVarA = mVar.A(-2008159373);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(photoPassFontSizes) : mVarA.P(photoPassFontSizes) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.changed(eVar2) ? 256 : 128;
        }
        if (mVarA.e((i2 & 147) != 146, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2008159373, i2, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.DisclaimerText (ComponentTextUI.kt:31)");
            }
            eVar3 = eVar;
            eVar4 = eVar2;
            m406TWDCFontLightn82DnDo(eVar3, eVar4, R.color.text_dark_blue, photoPassFontSizes.mo449getContentSmallXSAIIZE(), null, mVarA, (i2 & 14) | ((i2 >> 3) & 112), 16);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            eVar3 = eVar;
            eVar4 = eVar2;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.j
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentTextUIKt.DisclaimerText$lambda$0(eVar3, photoPassFontSizes, eVar4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisclaimerText$lambda$0(j3.e eVar, PhotoPassFontSizes photoPassFontSizes, androidx.compose.ui.e eVar2, int i, n1.m mVar, int i2) {
        DisclaimerText(eVar, photoPassFontSizes, eVar2, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TWDCFontBlack-JHQioms, reason: not valid java name */
    public static final void m405TWDCFontBlackJHQioms(@NotNull final j3.e eVar, @NotNull final androidx.compose.ui.e eVar2, int i, final long j, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        n1.m mVar2;
        final int i6;
        Intrinsics.checkNotNullParameter(eVar, "text");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        n1.m mVarA = mVar.A(-1844998167);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(eVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i7 = mVarA.w(i5) ? 256 : 128;
                i4 |= i7;
            } else {
                i5 = i;
            }
            i4 |= i7;
        } else {
            i5 = i;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.x(j) ? 2048 : 1024;
        }
        if (mVarA.e((i4 & 1171) != 1170, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
            } else if ((i3 & 4) != 0) {
                i5 = R.color.text_gray;
                i4 &= -897;
            }
            int i8 = i5;
            int i9 = i4;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1844998167, i9, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.TWDCFontBlack (ComponentTextUI.kt:98)");
            }
            mVar2 = mVarA;
            jg.k(eVar, eVar2, e3.a.a(i8, mVarA, (i9 >> 6) & 14), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new g3(0L, j, n3.e0.b.b(), (n3.z) null, (n3.a0) null, TWCDFont, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777177, (DefaultConstructorMarker) null), mVar2, i9 & 126, 0, 262136);
            if (n1.w.P()) {
                n1.w.X();
            }
            i6 = i8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            i6 = i5;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.i
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentTextUIKt.TWDCFontBlack_JHQioms$lambda$0(eVar, eVar2, i6, j, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TWDCFontBlack_JHQioms$lambda$0(j3.e eVar, androidx.compose.ui.e eVar2, int i, long j, int i2, int i3, n1.m mVar, int i4) {
        m405TWDCFontBlackJHQioms(eVar, eVar2, i, j, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9 A[PHI: r5 r6
  0x00a9: PHI (r5v13 int) = (r5v8 int), (r5v7 int), (r5v15 int) binds: [B:64:0x00b6, B:58:0x00a5, B:59:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r6v12 int) = (r6v6 int), (r6v3 int), (r6v3 int) binds: [B:64:0x00b6, B:58:0x00a5, B:59:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x0169  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    /* JADX WARN: Code duplicated, block: B:79:0x017e  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: TWDCFontLight-n82DnDo, reason: not valid java name */
    public static final void m406TWDCFontLightn82DnDo(@NotNull final j3.e eVar, @NotNull final androidx.compose.ui.e eVar2, int i, final long j, @Nullable Function1<? super b3, Unit> function1, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        int i5;
        Function1<? super b3, Unit> function2;
        boolean z;
        n1.m mVar2;
        final int i6;
        final Function1<? super b3, Unit> function3;
        w3 w3VarC;
        Object objN;
        Function1<? super b3, Unit> function4;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(eVar, "text");
        Intrinsics.checkNotNullParameter(eVar2, "modifier");
        n1.m mVarA = mVar.A(1192224453);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.changed(eVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(eVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                i5 = i;
                int i9 = mVarA.w(i5) ? 256 : 128;
                i4 |= i9;
            } else {
                i5 = i;
            }
            i4 |= i9;
        } else {
            i5 = i;
        }
        if ((i2 & 3072) == 0) {
            i4 |= mVarA.x(j) ? 2048 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                function2 = function1;
                i4 |= mVarA.P(function2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i4 & 1)) {
                mVarA.Q();
                if ((i2 & 1) != 0 || mVarA.p()) {
                    if ((i3 & 4) != 0) {
                        i5 = R.color.text_gray;
                        i4 &= -897;
                    }
                    if (i10 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.e
                                public final Object invoke(Object obj) {
                                    return ComponentTextUIKt.TWDCFontLight_n82DnDo$lambda$0$0((b3) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function4 = (Function1) objN;
                        int i11 = i5;
                        i7 = i4;
                        i8 = i11;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(1192224453, i7, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.TWDCFontLight (ComponentTextUI.kt:76)");
                    }
                    mVar2 = mVarA;
                    int i12 = i8;
                    Function1<? super b3, Unit> function5 = function4;
                    jg.k(eVar, eVar2, e3.a.a(i8, mVarA, (i7 >> 6) & 14), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, function5, new g3(0L, j, n3.e0.b.d(), (n3.z) null, (n3.a0) null, TWCDFont, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777177, (DefaultConstructorMarker) null), mVar2, i7 & 126, (i7 << 9) & 29360128, 131064);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function3 = function5;
                    i6 = i12;
                } else {
                    mVarA.n();
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                }
                int i13 = i5;
                i7 = i4;
                i8 = i13;
                function4 = function2;
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(1192224453, i7, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.TWDCFontLight (ComponentTextUI.kt:76)");
                }
                mVar2 = mVarA;
                int i14 = i8;
                Function1<? super b3, Unit> function6 = function4;
                jg.k(eVar, eVar2, e3.a.a(i8, mVarA, (i7 >> 6) & 14), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, function6, new g3(0L, j, n3.e0.b.d(), (n3.z) null, (n3.a0) null, TWCDFont, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777177, (DefaultConstructorMarker) null), mVar2, i7 & 126, (i7 << 9) & 29360128, 131064);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function3 = function6;
                i6 = i14;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                i6 = i5;
                function3 = function2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.f
                    public final Object invoke(Object obj, Object obj2) {
                        return ComponentTextUIKt.TWDCFontLight_n82DnDo$lambda$1(eVar, eVar2, i6, j, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        function2 = function1;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0) {
                if ((i3 & 4) != 0) {
                    i5 = R.color.text_gray;
                    i4 &= -897;
                }
                if (i10 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.e
                            public final Object invoke(Object obj) {
                                return ComponentTextUIKt.TWDCFontLight_n82DnDo$lambda$0$0((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function4 = (Function1) objN;
                    int i15 = i5;
                    i7 = i4;
                    i8 = i15;
                } else {
                    int i16 = i5;
                    i7 = i4;
                    i8 = i16;
                    function4 = function2;
                }
            } else {
                if ((i3 & 4) != 0) {
                    i5 = R.color.text_gray;
                    i4 &= -897;
                }
                if (i10 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.e
                            public final Object invoke(Object obj) {
                                return ComponentTextUIKt.TWDCFontLight_n82DnDo$lambda$0$0((b3) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function4 = (Function1) objN;
                    int i17 = i5;
                    i7 = i4;
                    i8 = i17;
                } else {
                    int i18 = i5;
                    i7 = i4;
                    i8 = i18;
                    function4 = function2;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1192224453, i7, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.TWDCFontLight (ComponentTextUI.kt:76)");
            }
            mVar2 = mVarA;
            int i19 = i8;
            Function1<? super b3, Unit> function7 = function4;
            jg.k(eVar, eVar2, e3.a.a(i8, mVarA, (i7 >> 6) & 14), (i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, function7, new g3(0L, j, n3.e0.b.d(), (n3.z) null, (n3.a0) null, TWCDFont, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777177, (DefaultConstructorMarker) null), mVar2, i7 & 126, (i7 << 9) & 29360128, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
            function3 = function7;
            i6 = i19;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            i6 = i5;
            function3 = function2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.f
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentTextUIKt.TWDCFontLight_n82DnDo$lambda$1(eVar, eVar2, i6, j, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TWDCFontLight_n82DnDo$lambda$0$0(b3 b3Var) {
        Intrinsics.checkNotNullParameter(b3Var, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TWDCFontLight_n82DnDo$lambda$1(j3.e eVar, androidx.compose.ui.e eVar2, int i, long j, Function1 function1, int i2, int i3, n1.m mVar, int i4) {
        m406TWDCFontLightn82DnDo(eVar, eVar2, i, j, function1, mVar, n1.b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final n3.m getTWCDFont() {
        return TWCDFont;
    }
}
