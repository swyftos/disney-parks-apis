package p009p0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h2.e;
import j3.TextLayoutResult;
import j3.TextStyle;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.e2;
import p008n1.b2;
import p008n1.b3;
import p008n1.m;
import p008n1.q4;
import p008n1.w;
import p008n1.w3;
import t2.j0;
import t2.t0;
import u3.v;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001as\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lj3/e;", "text", "Landroidx/compose/ui/e;", "modifier", "Lj3/g3;", "style", "", "softWrap", "Lu3/v;", "overflow", "", "maxLines", "Lkotlin/Function1;", "Lj3/b3;", "", "onTextLayout", "onClick", "d", "(Lj3/e;Landroidx/compose/ui/e;Lj3/g3;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickableText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n1282#2,6:105\n1282#2,6:111\n1282#2,6:117\n1282#2,6:123\n*S KotlinDebug\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n*L\n78#1:105,6\n81#1:111,6\n83#1:117,6\n98#1:123,6\n*E\n"})
public final class r0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b2<TextLayoutResult> f20811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f20812b;

        /* JADX WARN: Multi-variable type inference failed */
        a(b2<TextLayoutResult> b2Var, Function1<? super Integer, Unit> function1) {
            this.f20811a = b2Var;
            this.f20812b = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(b2 b2Var, Function1 function1, e eVar) {
            TextLayoutResult textLayoutResult = (TextLayoutResult) b2Var.getValue();
            if (textLayoutResult != null) {
                function1.invoke(Integer.valueOf(textLayoutResult.x(eVar.getPackedValue())));
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final b2<TextLayoutResult> b2Var = this.f20811a;
            final Function1<Integer, Unit> function1 = this.f20812b;
            Object objK = e2.k(j0Var, null, null, null, new Function1() { // from class: p0.q0
                public final Object invoke(Object obj) {
                    return r0.a.b(b2Var, function1, (e) obj);
                }
            }, continuation, 7, null);
            return objK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK : Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0125  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0138  */
    /* JADX WARN: Code duplicated, block: B:108:0x013e  */
    /* JADX WARN: Code duplicated, block: B:110:0x014a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0155  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x0186  */
    /* JADX WARN: Code duplicated, block: B:122:0x0189  */
    /* JADX WARN: Code duplicated, block: B:125:0x0191  */
    /* JADX WARN: Code duplicated, block: B:127:0x0197  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:138:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:144:0x020f  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    @Deprecated(message = "Use Text or BasicText and pass an AnnotatedString that contains a LinkAnnotation. Check LinkAnnotation's documentation for more details and samples.")
    public static final void d(@NotNull final j3.e eVar, @Nullable androidx.compose.ui.e eVar2, @Nullable TextStyle textStyle, boolean z5, int i6, int i7, @Nullable Function1<? super TextLayoutResult, Unit> function1, @NotNull final Function1<? super Integer, Unit> function2, @Nullable m mVar, final int i8, final int i9) {
        j3.e eVar3;
        int i10;
        androidx.compose.ui.e eVar4;
        int i11;
        TextStyle textStyle2;
        int i12;
        int i13;
        int i14;
        int i15;
        int iA;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z6;
        m mVar2;
        final boolean z7;
        final int i22;
        final TextStyle textStyle3;
        final Function1<? super TextLayoutResult, Unit> function3;
        final androidx.compose.ui.e eVar5;
        final int i23;
        w3 w3VarC;
        TextStyle textStyleA;
        boolean z8;
        int i24;
        int i25;
        final Function1<? super TextLayoutResult, Unit> function4;
        Object objN;
        m.Companion companion;
        final b2 b2Var;
        boolean z9;
        Object objN2;
        boolean z10;
        Object objN3;
        Object objN4;
        m mVarA = mVar.A(-246609449);
        if ((i9 & 1) != 0) {
            i10 = i8 | 6;
            eVar3 = eVar;
        } else {
            eVar3 = eVar;
            if ((i8 & 6) == 0) {
                i10 = (mVarA.changed(eVar3) ? 4 : 2) | i8;
            } else {
                i10 = i8;
            }
        }
        int i26 = i9 & 2;
        if (i26 == 0) {
            if ((i8 & 48) == 0) {
                eVar4 = eVar2;
                i10 |= mVarA.changed(eVar4) ? 32 : 16;
            }
            i11 = i9 & 4;
            if (i11 != 0) {
                if ((i8 & 384) == 0) {
                    textStyle2 = textStyle;
                    if (mVarA.changed(textStyle2)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 8;
                if (i13 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (mVarA.t(z5)) {
                            i14 = 2048;
                        } else {
                            i14 = 1024;
                        }
                        i10 |= i14;
                    }
                    i15 = i9 & 16;
                    if (i15 != 0) {
                        if ((i8 & 24576) == 0) {
                            iA = i6;
                            if (mVarA.w(iA)) {
                                i16 = 16384;
                            } else {
                                i16 = 8192;
                            }
                            i10 |= i16;
                        }
                        i17 = i9 & 32;
                        if (i17 != 0) {
                            i10 |= 196608;
                        } else if ((i8 & 196608) == 0) {
                            if (mVarA.w(i7)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                            i10 |= i18;
                        }
                        i19 = i9 & 64;
                        if (i19 != 0) {
                            i10 |= 1572864;
                        } else if ((i8 & 1572864) == 0) {
                            if (mVarA.P(function1)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 128) != 0) {
                            i10 |= 12582912;
                        } else if ((i8 & 12582912) == 0) {
                            if (mVarA.P(function2)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 4793491) != 4793490) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (mVarA.e(z6, i10 & 1)) {
                            if (i26 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            }
                            if (i11 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            } else {
                                textStyleA = textStyle2;
                            }
                            if (i13 != 0) {
                                z8 = true;
                            } else {
                                z8 = z5;
                            }
                            if (i15 != 0) {
                                iA = v.INSTANCE.a();
                            }
                            if (i17 != 0) {
                                i25 = Integer.MAX_VALUE;
                                i24 = i19;
                            } else {
                                i24 = i19;
                                i25 = i7;
                            }
                            if (i24 != 0) {
                                objN4 = mVarA.N();
                                if (objN4 == m.INSTANCE.a()) {
                                    objN4 = new Function1() { // from class: p0.n0
                                        public final Object invoke(Object obj) {
                                            return r0.e((TextLayoutResult) obj);
                                        }
                                    };
                                    mVarA.G(objN4);
                                }
                                function4 = (Function1) objN4;
                            } else {
                                function4 = function1;
                            }
                            if (w.P()) {
                                w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                            }
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = q4.d(null, null, 2, null);
                                mVarA.G(objN);
                            }
                            b2Var = (b2) objN;
                            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                            if ((29360128 & i10) == 8388608) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            objN2 = mVarA.N();
                            if (z9 || objN2 == companion.a()) {
                                objN2 = new a(b2Var, function2);
                                mVarA.G(objN2);
                            }
                            androidx.compose.ui.e eVarThen = eVar4.then(t0.c(companion2, function2, (PointerInputEventHandler) objN2));
                            z10 = (i10 & 3670016) == 1048576;
                            objN3 = mVarA.N();
                            if (z10 || objN3 == companion.a()) {
                                objN3 = new Function1() { // from class: p0.o0
                                    public final Object invoke(Object obj) {
                                        return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            mVar2 = mVarA;
                            i0.p(eVar3, eVarThen, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                            if (w.P()) {
                                w.X();
                            }
                            function3 = function4;
                            textStyle3 = textStyleA;
                            z7 = z8;
                            i22 = i25;
                        } else {
                            mVar2 = mVarA;
                            mVar2.n();
                            z7 = z5;
                            i22 = i7;
                            textStyle3 = textStyle2;
                            function3 = function1;
                        }
                        eVar5 = eVar4;
                        i23 = iA;
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: p0.p0
                                public final Object invoke(Object obj, Object obj2) {
                                    return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i10 |= 24576;
                    iA = i6;
                    i17 = i9 & 32;
                    if (i17 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (mVarA.w(i7)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i10 |= i18;
                    }
                    i19 = i9 & 64;
                    if (i19 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i10 & 1)) {
                        if (i26 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i15 != 0) {
                            iA = v.INSTANCE.a();
                        }
                        if (i17 != 0) {
                            i25 = Integer.MAX_VALUE;
                            i24 = i19;
                        } else {
                            i24 = i19;
                            i25 = i7;
                        }
                        if (i24 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: p0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function1;
                        }
                        if (w.P()) {
                            w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen2 = eVar4.then(t0.c(companion3, function2, (PointerInputEventHandler) objN2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objN3 = mVarA.N();
                        if (z10) {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        mVar2 = mVarA;
                        i0.p(eVar3, eVarThen2, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z7 = z8;
                        i22 = i25;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z7 = z5;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    eVar5 = eVar4;
                    i23 = iA;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: p0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 3072;
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                            i16 = 16384;
                        } else {
                            i16 = 8192;
                        }
                        i10 |= i16;
                    }
                    i17 = i9 & 32;
                    if (i17 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (mVarA.w(i7)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i10 |= i18;
                    }
                    i19 = i9 & 64;
                    if (i19 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i10 & 1)) {
                        if (i26 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i15 != 0) {
                            iA = v.INSTANCE.a();
                        }
                        if (i17 != 0) {
                            i25 = Integer.MAX_VALUE;
                            i24 = i19;
                        } else {
                            i24 = i19;
                            i25 = i7;
                        }
                        if (i24 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: p0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function1;
                        }
                        if (w.P()) {
                            w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen3 = eVar4.then(t0.c(companion4, function2, (PointerInputEventHandler) objN2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objN3 = mVarA.N();
                        if (z10) {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        mVar2 = mVarA;
                        i0.p(eVar3, eVarThen3, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z7 = z8;
                        i22 = i25;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z7 = z5;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    eVar5 = eVar4;
                    i23 = iA;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: p0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                iA = i6;
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion5 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen4 = eVar4.then(t0.c(companion5, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen4, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 384;
            textStyle2 = textStyle;
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (mVarA.t(z5)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                            i16 = 16384;
                        } else {
                            i16 = 8192;
                        }
                        i10 |= i16;
                    }
                    i17 = i9 & 32;
                    if (i17 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (mVarA.w(i7)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i10 |= i18;
                    }
                    i19 = i9 & 64;
                    if (i19 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i10 & 1)) {
                        if (i26 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i15 != 0) {
                            iA = v.INSTANCE.a();
                        }
                        if (i17 != 0) {
                            i25 = Integer.MAX_VALUE;
                            i24 = i19;
                        } else {
                            i24 = i19;
                            i25 = i7;
                        }
                        if (i24 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: p0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function1;
                        }
                        if (w.P()) {
                            w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen5 = eVar4.then(t0.c(companion6, function2, (PointerInputEventHandler) objN2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objN3 = mVarA.N();
                        if (z10) {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        mVar2 = mVarA;
                        i0.p(eVar3, eVarThen5, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z7 = z8;
                        i22 = i25;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z7 = z5;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    eVar5 = eVar4;
                    i23 = iA;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: p0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                iA = i6;
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion7 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen6 = eVar4.then(t0.c(companion7, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen6, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i10 |= i16;
                }
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen7 = eVar4.then(t0.c(companion8, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen7, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            iA = i6;
            i17 = i9 & 32;
            if (i17 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (mVarA.w(i7)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i10 |= i18;
            }
            i19 = i9 & 64;
            if (i19 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i10 & 1)) {
                if (i26 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i15 != 0) {
                    iA = v.INSTANCE.a();
                }
                if (i17 != 0) {
                    i25 = Integer.MAX_VALUE;
                    i24 = i19;
                } else {
                    i24 = i19;
                    i25 = i7;
                }
                if (i24 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = new Function1() { // from class: p0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function1;
                }
                if (w.P()) {
                    w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                androidx.compose.ui.e.Companion companion9 = androidx.compose.ui.e.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarThen8 = eVar4.then(t0.c(companion9, function2, (PointerInputEventHandler) objN2));
                if ((i10 & 3670016) == 1048576) {
                }
                objN3 = mVarA.N();
                if (z10) {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                mVar2 = mVarA;
                i0.p(eVar3, eVarThen8, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z7 = z8;
                i22 = i25;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z7 = z5;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            eVar5 = eVar4;
            i23 = iA;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: p0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 48;
        eVar4 = eVar2;
        i11 = i9 & 4;
        if (i11 != 0) {
            if ((i8 & 384) == 0) {
                textStyle2 = textStyle;
                if (mVarA.changed(textStyle2)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i10 |= i12;
            }
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (mVarA.t(z5)) {
                        i14 = 2048;
                    } else {
                        i14 = 1024;
                    }
                    i10 |= i14;
                }
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        iA = i6;
                        if (mVarA.w(iA)) {
                            i16 = 16384;
                        } else {
                            i16 = 8192;
                        }
                        i10 |= i16;
                    }
                    i17 = i9 & 32;
                    if (i17 != 0) {
                        i10 |= 196608;
                    } else if ((i8 & 196608) == 0) {
                        if (mVarA.w(i7)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i10 |= i18;
                    }
                    i19 = i9 & 64;
                    if (i19 != 0) {
                        i10 |= 1572864;
                    } else if ((i8 & 1572864) == 0) {
                        if (mVarA.P(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (mVarA.P(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i10 & 1)) {
                        if (i26 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z8 = true;
                        } else {
                            z8 = z5;
                        }
                        if (i15 != 0) {
                            iA = v.INSTANCE.a();
                        }
                        if (i17 != 0) {
                            i25 = Integer.MAX_VALUE;
                            i24 = i19;
                        } else {
                            i24 = i19;
                            i25 = i7;
                        }
                        if (i24 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: p0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function4 = (Function1) objN4;
                        } else {
                            function4 = function1;
                        }
                        if (w.P()) {
                            w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(null, null, 2, null);
                            mVarA.G(objN);
                        }
                        b2Var = (b2) objN;
                        androidx.compose.ui.e.Companion companion10 = androidx.compose.ui.e.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new a(b2Var, function2);
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarThen9 = eVar4.then(t0.c(companion10, function2, (PointerInputEventHandler) objN2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objN3 = mVarA.N();
                        if (z10) {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: p0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(b2Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        mVar2 = mVarA;
                        i0.p(eVar3, eVarThen9, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (w.P()) {
                            w.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z7 = z8;
                        i22 = i25;
                    } else {
                        mVar2 = mVarA;
                        mVar2.n();
                        z7 = z5;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    eVar5 = eVar4;
                    i23 = iA;
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: p0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 24576;
                iA = i6;
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion11 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen10 = eVar4.then(t0.c(companion11, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen10, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i10 |= i16;
                }
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion12 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen11 = eVar4.then(t0.c(companion12, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen11, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            iA = i6;
            i17 = i9 & 32;
            if (i17 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (mVarA.w(i7)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i10 |= i18;
            }
            i19 = i9 & 64;
            if (i19 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i10 & 1)) {
                if (i26 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i15 != 0) {
                    iA = v.INSTANCE.a();
                }
                if (i17 != 0) {
                    i25 = Integer.MAX_VALUE;
                    i24 = i19;
                } else {
                    i24 = i19;
                    i25 = i7;
                }
                if (i24 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = new Function1() { // from class: p0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function1;
                }
                if (w.P()) {
                    w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                androidx.compose.ui.e.Companion companion13 = androidx.compose.ui.e.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarThen12 = eVar4.then(t0.c(companion13, function2, (PointerInputEventHandler) objN2));
                if ((i10 & 3670016) == 1048576) {
                }
                objN3 = mVarA.N();
                if (z10) {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                mVar2 = mVarA;
                i0.p(eVar3, eVarThen12, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z7 = z8;
                i22 = i25;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z7 = z5;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            eVar5 = eVar4;
            i23 = iA;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: p0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        textStyle2 = textStyle;
        i13 = i9 & 8;
        if (i13 != 0) {
            if ((i8 & 3072) == 0) {
                if (mVarA.t(z5)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i10 |= i14;
            }
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    iA = i6;
                    if (mVarA.w(iA)) {
                        i16 = 16384;
                    } else {
                        i16 = 8192;
                    }
                    i10 |= i16;
                }
                i17 = i9 & 32;
                if (i17 != 0) {
                    i10 |= 196608;
                } else if ((i8 & 196608) == 0) {
                    if (mVarA.w(i7)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i10 |= i18;
                }
                i19 = i9 & 64;
                if (i19 != 0) {
                    i10 |= 1572864;
                } else if ((i8 & 1572864) == 0) {
                    if (mVarA.P(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (mVarA.P(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i10 & 1)) {
                    if (i26 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z8 = true;
                    } else {
                        z8 = z5;
                    }
                    if (i15 != 0) {
                        iA = v.INSTANCE.a();
                    }
                    if (i17 != 0) {
                        i25 = Integer.MAX_VALUE;
                        i24 = i19;
                    } else {
                        i24 = i19;
                        i25 = i7;
                    }
                    if (i24 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == m.INSTANCE.a()) {
                            objN4 = new Function1() { // from class: p0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function4 = (Function1) objN4;
                    } else {
                        function4 = function1;
                    }
                    if (w.P()) {
                        w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(null, null, 2, null);
                        mVarA.G(objN);
                    }
                    b2Var = (b2) objN;
                    androidx.compose.ui.e.Companion companion14 = androidx.compose.ui.e.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(b2Var, function2);
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarThen13 = eVar4.then(t0.c(companion14, function2, (PointerInputEventHandler) objN2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objN3 = mVarA.N();
                    if (z10) {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: p0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(b2Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    mVar2 = mVarA;
                    i0.p(eVar3, eVarThen13, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (w.P()) {
                        w.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z7 = z8;
                    i22 = i25;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    z7 = z5;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                eVar5 = eVar4;
                i23 = iA;
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: p0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 24576;
            iA = i6;
            i17 = i9 & 32;
            if (i17 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (mVarA.w(i7)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i10 |= i18;
            }
            i19 = i9 & 64;
            if (i19 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i10 & 1)) {
                if (i26 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i15 != 0) {
                    iA = v.INSTANCE.a();
                }
                if (i17 != 0) {
                    i25 = Integer.MAX_VALUE;
                    i24 = i19;
                } else {
                    i24 = i19;
                    i25 = i7;
                }
                if (i24 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = new Function1() { // from class: p0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function1;
                }
                if (w.P()) {
                    w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                androidx.compose.ui.e.Companion companion15 = androidx.compose.ui.e.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarThen14 = eVar4.then(t0.c(companion15, function2, (PointerInputEventHandler) objN2));
                if ((i10 & 3670016) == 1048576) {
                }
                objN3 = mVarA.N();
                if (z10) {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                mVar2 = mVarA;
                i0.p(eVar3, eVarThen14, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z7 = z8;
                i22 = i25;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z7 = z5;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            eVar5 = eVar4;
            i23 = iA;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: p0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 3072;
        i15 = i9 & 16;
        if (i15 != 0) {
            if ((i8 & 24576) == 0) {
                iA = i6;
                if (mVarA.w(iA)) {
                    i16 = 16384;
                } else {
                    i16 = 8192;
                }
                i10 |= i16;
            }
            i17 = i9 & 32;
            if (i17 != 0) {
                i10 |= 196608;
            } else if ((i8 & 196608) == 0) {
                if (mVarA.w(i7)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i10 |= i18;
            }
            i19 = i9 & 64;
            if (i19 != 0) {
                i10 |= 1572864;
            } else if ((i8 & 1572864) == 0) {
                if (mVarA.P(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (mVarA.P(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i10 & 1)) {
                if (i26 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z8 = true;
                } else {
                    z8 = z5;
                }
                if (i15 != 0) {
                    iA = v.INSTANCE.a();
                }
                if (i17 != 0) {
                    i25 = Integer.MAX_VALUE;
                    i24 = i19;
                } else {
                    i24 = i19;
                    i25 = i7;
                }
                if (i24 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == m.INSTANCE.a()) {
                        objN4 = new Function1() { // from class: p0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function4 = (Function1) objN4;
                } else {
                    function4 = function1;
                }
                if (w.P()) {
                    w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(null, null, 2, null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                androidx.compose.ui.e.Companion companion16 = androidx.compose.ui.e.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(b2Var, function2);
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarThen15 = eVar4.then(t0.c(companion16, function2, (PointerInputEventHandler) objN2));
                if ((i10 & 3670016) == 1048576) {
                }
                objN3 = mVarA.N();
                if (z10) {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: p0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(b2Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                mVar2 = mVarA;
                i0.p(eVar3, eVarThen15, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (w.P()) {
                    w.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z7 = z8;
                i22 = i25;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                z7 = z5;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            eVar5 = eVar4;
            i23 = iA;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: p0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 24576;
        iA = i6;
        i17 = i9 & 32;
        if (i17 != 0) {
            i10 |= 196608;
        } else if ((i8 & 196608) == 0) {
            if (mVarA.w(i7)) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i10 |= i18;
        }
        i19 = i9 & 64;
        if (i19 != 0) {
            i10 |= 1572864;
        } else if ((i8 & 1572864) == 0) {
            if (mVarA.P(function1)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i10 |= i20;
        }
        if ((i9 & 128) != 0) {
            i10 |= 12582912;
        } else if ((i8 & 12582912) == 0) {
            if (mVarA.P(function2)) {
                i21 = 8388608;
            } else {
                i21 = 4194304;
            }
            i10 |= i21;
        }
        if ((i10 & 4793491) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i10 & 1)) {
            if (i26 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            }
            if (i11 != 0) {
                textStyleA = TextStyle.INSTANCE.a();
            } else {
                textStyleA = textStyle2;
            }
            if (i13 != 0) {
                z8 = true;
            } else {
                z8 = z5;
            }
            if (i15 != 0) {
                iA = v.INSTANCE.a();
            }
            if (i17 != 0) {
                i25 = Integer.MAX_VALUE;
                i24 = i19;
            } else {
                i24 = i19;
                i25 = i7;
            }
            if (i24 != 0) {
                objN4 = mVarA.N();
                if (objN4 == m.INSTANCE.a()) {
                    objN4 = new Function1() { // from class: p0.n0
                        public final Object invoke(Object obj) {
                            return r0.e((TextLayoutResult) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                function4 = (Function1) objN4;
            } else {
                function4 = function1;
            }
            if (w.P()) {
                w.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
            }
            objN = mVarA.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(null, null, 2, null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            androidx.compose.ui.e.Companion companion17 = androidx.compose.ui.e.INSTANCE;
            if ((29360128 & i10) == 8388608) {
                z9 = true;
            } else {
                z9 = false;
            }
            objN2 = mVarA.N();
            if (z9) {
                objN2 = new a(b2Var, function2);
                mVarA.G(objN2);
            } else {
                objN2 = new a(b2Var, function2);
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarThen16 = eVar4.then(t0.c(companion17, function2, (PointerInputEventHandler) objN2));
            if ((i10 & 3670016) == 1048576) {
            }
            objN3 = mVarA.N();
            if (z10) {
                objN3 = new Function1() { // from class: p0.o0
                    public final Object invoke(Object obj) {
                        return r0.f(b2Var, function4, (TextLayoutResult) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: p0.o0
                    public final Object invoke(Object obj) {
                        return r0.f(b2Var, function4, (TextLayoutResult) obj);
                    }
                };
                mVarA.G(objN3);
            }
            mVar2 = mVarA;
            i0.p(eVar3, eVarThen16, textStyleA, (Function1) objN3, iA, z8, i25, 0, null, null, null, mVar2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
            if (w.P()) {
                w.X();
            }
            function3 = function4;
            textStyle3 = textStyleA;
            z7 = z8;
            i22 = i25;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            z7 = z5;
            i22 = i7;
            textStyle3 = textStyle2;
            function3 = function1;
        }
        eVar5 = eVar4;
        i23 = iA;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return r0.g(eVar, eVar5, textStyle3, z7, i23, i22, function3, function2, i8, i9, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(TextLayoutResult textLayoutResult) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(b2 b2Var, Function1 function1, TextLayoutResult textLayoutResult) {
        b2Var.setValue(textLayoutResult);
        function1.invoke(textLayoutResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(j3.e eVar, androidx.compose.ui.e eVar2, TextStyle textStyle, boolean z5, int i6, int i7, Function1 function1, Function1 function2, int i8, int i9, m mVar, int i10) {
        d(eVar, eVar2, textStyle, z5, i6, i7, function1, function2, mVar, b3.a(i8 | 1), i9);
        return Unit.INSTANCE;
    }
}
