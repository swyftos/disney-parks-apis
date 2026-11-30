package p009o0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import e2.e;
import g3.TextLayoutResult;
import g3.TextStyle;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import p002c0.d2;
import p008k1.d3;
import p008k1.k2;
import p008k1.o1;
import q2.j0;
import q2.t0;
import r3.v;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001as\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lg3/e;", "text", "Landroidx/compose/ui/Modifier;", "modifier", "Lg3/z2;", "style", "", "softWrap", "Lr3/v;", "overflow", "", "maxLines", "Lkotlin/Function1;", "Lg3/u2;", "", "onTextLayout", "onClick", "d", "(Lg3/e;Landroidx/compose/ui/Modifier;Lg3/z2;ZIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickableText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,104:1\n1282#2,6:105\n1282#2,6:111\n1282#2,6:117\n1282#2,6:123\n*S KotlinDebug\n*F\n+ 1 ClickableText.kt\nandroidx/compose/foundation/text/ClickableTextKt\n*L\n78#1:105,6\n81#1:111,6\n83#1:117,6\n98#1:123,6\n*E\n"})
public final class r0 {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o1<TextLayoutResult> f20315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Integer, Unit> f20316b;

        /* JADX WARN: Multi-variable type inference failed */
        a(o1<TextLayoutResult> o1Var, Function1<? super Integer, Unit> function1) {
            this.f20315a = o1Var;
            this.f20316b = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(o1 o1Var, Function1 function1, e eVar) {
            TextLayoutResult textLayoutResult = (TextLayoutResult) o1Var.getValue();
            if (textLayoutResult != null) {
                function1.invoke(Integer.valueOf(textLayoutResult.x(eVar.getPackedValue())));
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(j0 j0Var, Continuation<? super Unit> continuation) {
            final o1<TextLayoutResult> o1Var = this.f20315a;
            final Function1<Integer, Unit> function1 = this.f20316b;
            Object objK = d2.k(j0Var, null, null, null, new Function1() { // from class: o0.q0
                public final Object invoke(Object obj) {
                    return r0.a.b(o1Var, function1, (e) obj);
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
    public static final void d(final g3.e eVar, Modifier modifier, TextStyle textStyle, boolean z6, int i6, int i7, Function1<? super TextLayoutResult, Unit> function1, final Function1<? super Integer, Unit> function2, Composer composer, final int i8, final int i9) {
        g3.e eVar2;
        int i10;
        Modifier modifier2;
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
        boolean z7;
        Composer composer2;
        final boolean z8;
        final int i22;
        final TextStyle textStyle3;
        final Function1<? super TextLayoutResult, Unit> function3;
        final Modifier modifier3;
        final int i23;
        d3 d3VarF;
        TextStyle textStyleA;
        boolean z9;
        int i24;
        int i25;
        final Function1<? super TextLayoutResult, Unit> function4;
        Object objO;
        Composer.Companion companion;
        final o1 o1Var;
        boolean z10;
        Object objO2;
        boolean z11;
        Object objO3;
        Object objO4;
        Composer composerD = composer.D(-246609449);
        if ((i9 & 1) != 0) {
            i10 = i8 | 6;
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            if ((i8 & 6) == 0) {
                i10 = (composerD.changed(eVar2) ? 4 : 2) | i8;
            } else {
                i10 = i8;
            }
        }
        int i26 = i9 & 2;
        if (i26 == 0) {
            if ((i8 & 48) == 0) {
                modifier2 = modifier;
                i10 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i11 = i9 & 4;
            if (i11 != 0) {
                if ((i8 & 384) == 0) {
                    textStyle2 = textStyle;
                    if (composerD.changed(textStyle2)) {
                        i12 = 256;
                    } else {
                        i12 = 128;
                    }
                    i10 |= i12;
                }
                i13 = i9 & 8;
                if (i13 != 0) {
                    if ((i8 & 3072) == 0) {
                        if (composerD.w(z6)) {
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
                            if (composerD.z(iA)) {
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
                            if (composerD.z(i7)) {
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
                            if (composerD.R(function1)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i10 |= i20;
                        }
                        if ((i9 & 128) != 0) {
                            i10 |= 12582912;
                        } else if ((i8 & 12582912) == 0) {
                            if (composerD.R(function2)) {
                                i21 = 8388608;
                            } else {
                                i21 = 4194304;
                            }
                            i10 |= i21;
                        }
                        if ((i10 & 4793491) != 4793490) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (composerD.g(z7, i10 & 1)) {
                            if (i26 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i11 != 0) {
                                textStyleA = TextStyle.INSTANCE.a();
                            } else {
                                textStyleA = textStyle2;
                            }
                            if (i13 != 0) {
                                z9 = true;
                            } else {
                                z9 = z6;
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
                                objO4 = composerD.O();
                                if (objO4 == Composer.INSTANCE.a()) {
                                    objO4 = new Function1() { // from class: o0.n0
                                        public final Object invoke(Object obj) {
                                            return r0.e((TextLayoutResult) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                }
                                function4 = (Function1) objO4;
                            } else {
                                function4 = function1;
                            }
                            if (d.P()) {
                                d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = k0.d(null, null, 2, null);
                                composerD.I(objO);
                            }
                            o1Var = (o1) objO;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            if ((29360128 & i10) == 8388608) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO2 = composerD.O();
                            if (z10 || objO2 == companion.a()) {
                                objO2 = new a(o1Var, function2);
                                composerD.I(objO2);
                            }
                            Modifier modifierThen = modifier2.then(t0.c(companion2, function2, (PointerInputEventHandler) objO2));
                            z11 = (i10 & 3670016) == 1048576;
                            objO3 = composerD.O();
                            if (z11 || objO3 == companion.a()) {
                                objO3 = new Function1() { // from class: o0.o0
                                    public final Object invoke(Object obj) {
                                        return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            composer2 = composerD;
                            i0.p(eVar2, modifierThen, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                            if (d.P()) {
                                d.X();
                            }
                            function3 = function4;
                            textStyle3 = textStyleA;
                            z8 = z9;
                            i22 = i25;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            z8 = z6;
                            i22 = i7;
                            textStyle3 = textStyle2;
                            function3 = function1;
                        }
                        modifier3 = modifier2;
                        i23 = iA;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: o0.p0
                                public final Object invoke(Object obj, Object obj2) {
                                    return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                        if (composerD.z(i7)) {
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
                        if (composerD.R(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i10 & 1)) {
                        if (i26 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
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
                            objO4 = composerD.O();
                            if (objO4 == Composer.INSTANCE.a()) {
                                objO4 = new Function1() { // from class: o0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = (Function1) objO4;
                        } else {
                            function4 = function1;
                        }
                        if (d.P()) {
                            d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO2 = composerD.O();
                        if (z10) {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        } else {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        }
                        Modifier modifierThen2 = modifier2.then(t0.c(companion3, function2, (PointerInputEventHandler) objO2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        composer2 = composerD;
                        i0.p(eVar2, modifierThen2, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (d.P()) {
                            d.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z8 = z9;
                        i22 = i25;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z8 = z6;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    modifier3 = modifier2;
                    i23 = iA;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i10 |= 3072;
                i15 = i9 & 16;
                if (i15 != 0) {
                    if ((i8 & 24576) == 0) {
                        iA = i6;
                        if (composerD.z(iA)) {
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
                        if (composerD.z(i7)) {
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
                        if (composerD.R(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i10 & 1)) {
                        if (i26 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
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
                            objO4 = composerD.O();
                            if (objO4 == Composer.INSTANCE.a()) {
                                objO4 = new Function1() { // from class: o0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = (Function1) objO4;
                        } else {
                            function4 = function1;
                        }
                        if (d.P()) {
                            d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO2 = composerD.O();
                        if (z10) {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        } else {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        }
                        Modifier modifierThen3 = modifier2.then(t0.c(companion4, function2, (PointerInputEventHandler) objO2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        composer2 = composerD;
                        i0.p(eVar2, modifierThen3, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (d.P()) {
                            d.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z8 = z9;
                        i22 = i25;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z8 = z6;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    modifier3 = modifier2;
                    i23 = iA;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen4 = modifier2.then(t0.c(companion5, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen4, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 384;
            textStyle2 = textStyle;
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (composerD.w(z6)) {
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
                        if (composerD.z(iA)) {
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
                        if (composerD.z(i7)) {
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
                        if (composerD.R(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i10 & 1)) {
                        if (i26 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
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
                            objO4 = composerD.O();
                            if (objO4 == Composer.INSTANCE.a()) {
                                objO4 = new Function1() { // from class: o0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = (Function1) objO4;
                        } else {
                            function4 = function1;
                        }
                        if (d.P()) {
                            d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO2 = composerD.O();
                        if (z10) {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        } else {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        }
                        Modifier modifierThen5 = modifier2.then(t0.c(companion6, function2, (PointerInputEventHandler) objO2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        composer2 = composerD;
                        i0.p(eVar2, modifierThen5, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (d.P()) {
                            d.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z8 = z9;
                        i22 = i25;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z8 = z6;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    modifier3 = modifier2;
                    i23 = iA;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen6 = modifier2.then(t0.c(companion7, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen6, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    iA = i6;
                    if (composerD.z(iA)) {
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen7 = modifier2.then(t0.c(companion8, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen7, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.z(i7)) {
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
                if (composerD.R(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i10 & 1)) {
                if (i26 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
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
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = new Function1() { // from class: o0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function4 = (Function1) objO4;
                } else {
                    function4 = function1;
                }
                if (d.P()) {
                    d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Modifier.Companion companion9 = Modifier.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                }
                Modifier modifierThen8 = modifier2.then(t0.c(companion9, function2, (PointerInputEventHandler) objO2));
                if ((i10 & 3670016) == 1048576) {
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                i0.p(eVar2, modifierThen8, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z8 = z9;
                i22 = i25;
            } else {
                composer2 = composerD;
                composer2.r();
                z8 = z6;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            modifier3 = modifier2;
            i23 = iA;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 48;
        modifier2 = modifier;
        i11 = i9 & 4;
        if (i11 != 0) {
            if ((i8 & 384) == 0) {
                textStyle2 = textStyle;
                if (composerD.changed(textStyle2)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i10 |= i12;
            }
            i13 = i9 & 8;
            if (i13 != 0) {
                if ((i8 & 3072) == 0) {
                    if (composerD.w(z6)) {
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
                        if (composerD.z(iA)) {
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
                        if (composerD.z(i7)) {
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
                        if (composerD.R(function1)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i10 |= i20;
                    }
                    if ((i9 & 128) != 0) {
                        i10 |= 12582912;
                    } else if ((i8 & 12582912) == 0) {
                        if (composerD.R(function2)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i10 |= i21;
                    }
                    if ((i10 & 4793491) != 4793490) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i10 & 1)) {
                        if (i26 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i11 != 0) {
                            textStyleA = TextStyle.INSTANCE.a();
                        } else {
                            textStyleA = textStyle2;
                        }
                        if (i13 != 0) {
                            z9 = true;
                        } else {
                            z9 = z6;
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
                            objO4 = composerD.O();
                            if (objO4 == Composer.INSTANCE.a()) {
                                objO4 = new Function1() { // from class: o0.n0
                                    public final Object invoke(Object obj) {
                                        return r0.e((TextLayoutResult) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = (Function1) objO4;
                        } else {
                            function4 = function1;
                        }
                        if (d.P()) {
                            d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = k0.d(null, null, 2, null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        if ((29360128 & i10) == 8388608) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO2 = composerD.O();
                        if (z10) {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        } else {
                            objO2 = new a(o1Var, function2);
                            composerD.I(objO2);
                        }
                        Modifier modifierThen9 = modifier2.then(t0.c(companion10, function2, (PointerInputEventHandler) objO2));
                        if ((i10 & 3670016) == 1048576) {
                        }
                        objO3 = composerD.O();
                        if (z11) {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: o0.o0
                                public final Object invoke(Object obj) {
                                    return r0.f(o1Var, function4, (TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        composer2 = composerD;
                        i0.p(eVar2, modifierThen9, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                        if (d.P()) {
                            d.X();
                        }
                        function3 = function4;
                        textStyle3 = textStyleA;
                        z8 = z9;
                        i22 = i25;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        z8 = z6;
                        i22 = i7;
                        textStyle3 = textStyle2;
                        function3 = function1;
                    }
                    modifier3 = modifier2;
                    i23 = iA;
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: o0.p0
                            public final Object invoke(Object obj, Object obj2) {
                                return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion11 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen10 = modifier2.then(t0.c(companion11, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen10, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i10 |= 3072;
            i15 = i9 & 16;
            if (i15 != 0) {
                if ((i8 & 24576) == 0) {
                    iA = i6;
                    if (composerD.z(iA)) {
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen11 = modifier2.then(t0.c(companion12, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen11, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.z(i7)) {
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
                if (composerD.R(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i10 & 1)) {
                if (i26 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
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
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = new Function1() { // from class: o0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function4 = (Function1) objO4;
                } else {
                    function4 = function1;
                }
                if (d.P()) {
                    d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Modifier.Companion companion13 = Modifier.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                }
                Modifier modifierThen12 = modifier2.then(t0.c(companion13, function2, (PointerInputEventHandler) objO2));
                if ((i10 & 3670016) == 1048576) {
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                i0.p(eVar2, modifierThen12, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z8 = z9;
                i22 = i25;
            } else {
                composer2 = composerD;
                composer2.r();
                z8 = z6;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            modifier3 = modifier2;
            i23 = iA;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 384;
        textStyle2 = textStyle;
        i13 = i9 & 8;
        if (i13 != 0) {
            if ((i8 & 3072) == 0) {
                if (composerD.w(z6)) {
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
                    if (composerD.z(iA)) {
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
                    if (composerD.z(i7)) {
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
                    if (composerD.R(function1)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i10 |= i20;
                }
                if ((i9 & 128) != 0) {
                    i10 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i10 |= i21;
                }
                if ((i10 & 4793491) != 4793490) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i10 & 1)) {
                    if (i26 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i11 != 0) {
                        textStyleA = TextStyle.INSTANCE.a();
                    } else {
                        textStyleA = textStyle2;
                    }
                    if (i13 != 0) {
                        z9 = true;
                    } else {
                        z9 = z6;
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
                        objO4 = composerD.O();
                        if (objO4 == Composer.INSTANCE.a()) {
                            objO4 = new Function1() { // from class: o0.n0
                                public final Object invoke(Object obj) {
                                    return r0.e((TextLayoutResult) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = (Function1) objO4;
                    } else {
                        function4 = function1;
                    }
                    if (d.P()) {
                        d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = k0.d(null, null, 2, null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    if ((29360128 & i10) == 8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO2 = composerD.O();
                    if (z10) {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    } else {
                        objO2 = new a(o1Var, function2);
                        composerD.I(objO2);
                    }
                    Modifier modifierThen13 = modifier2.then(t0.c(companion14, function2, (PointerInputEventHandler) objO2));
                    if ((i10 & 3670016) == 1048576) {
                    }
                    objO3 = composerD.O();
                    if (z11) {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: o0.o0
                            public final Object invoke(Object obj) {
                                return r0.f(o1Var, function4, (TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    composer2 = composerD;
                    i0.p(eVar2, modifierThen13, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                    if (d.P()) {
                        d.X();
                    }
                    function3 = function4;
                    textStyle3 = textStyleA;
                    z8 = z9;
                    i22 = i25;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    z8 = z6;
                    i22 = i7;
                    textStyle3 = textStyle2;
                    function3 = function1;
                }
                modifier3 = modifier2;
                i23 = iA;
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: o0.p0
                        public final Object invoke(Object obj, Object obj2) {
                            return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
                if (composerD.z(i7)) {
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
                if (composerD.R(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i10 & 1)) {
                if (i26 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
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
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = new Function1() { // from class: o0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function4 = (Function1) objO4;
                } else {
                    function4 = function1;
                }
                if (d.P()) {
                    d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Modifier.Companion companion15 = Modifier.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                }
                Modifier modifierThen14 = modifier2.then(t0.c(companion15, function2, (PointerInputEventHandler) objO2));
                if ((i10 & 3670016) == 1048576) {
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                i0.p(eVar2, modifierThen14, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z8 = z9;
                i22 = i25;
            } else {
                composer2 = composerD;
                composer2.r();
                z8 = z6;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            modifier3 = modifier2;
            i23 = iA;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i10 |= 3072;
        i15 = i9 & 16;
        if (i15 != 0) {
            if ((i8 & 24576) == 0) {
                iA = i6;
                if (composerD.z(iA)) {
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
                if (composerD.z(i7)) {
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
                if (composerD.R(function1)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i10 |= i20;
            }
            if ((i9 & 128) != 0) {
                i10 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i10 |= i21;
            }
            if ((i10 & 4793491) != 4793490) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i10 & 1)) {
                if (i26 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i11 != 0) {
                    textStyleA = TextStyle.INSTANCE.a();
                } else {
                    textStyleA = textStyle2;
                }
                if (i13 != 0) {
                    z9 = true;
                } else {
                    z9 = z6;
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
                    objO4 = composerD.O();
                    if (objO4 == Composer.INSTANCE.a()) {
                        objO4 = new Function1() { // from class: o0.n0
                            public final Object invoke(Object obj) {
                                return r0.e((TextLayoutResult) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function4 = (Function1) objO4;
                } else {
                    function4 = function1;
                }
                if (d.P()) {
                    d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = k0.d(null, null, 2, null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Modifier.Companion companion16 = Modifier.INSTANCE;
                if ((29360128 & i10) == 8388608) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO2 = composerD.O();
                if (z10) {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                } else {
                    objO2 = new a(o1Var, function2);
                    composerD.I(objO2);
                }
                Modifier modifierThen15 = modifier2.then(t0.c(companion16, function2, (PointerInputEventHandler) objO2));
                if ((i10 & 3670016) == 1048576) {
                }
                objO3 = composerD.O();
                if (z11) {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: o0.o0
                        public final Object invoke(Object obj) {
                            return r0.f(o1Var, function4, (TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                i0.p(eVar2, modifierThen15, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
                textStyle3 = textStyleA;
                z8 = z9;
                i22 = i25;
            } else {
                composer2 = composerD;
                composer2.r();
                z8 = z6;
                i22 = i7;
                textStyle3 = textStyle2;
                function3 = function1;
            }
            modifier3 = modifier2;
            i23 = iA;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: o0.p0
                    public final Object invoke(Object obj, Object obj2) {
                        return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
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
            if (composerD.z(i7)) {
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
            if (composerD.R(function1)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i10 |= i20;
        }
        if ((i9 & 128) != 0) {
            i10 |= 12582912;
        } else if ((i8 & 12582912) == 0) {
            if (composerD.R(function2)) {
                i21 = 8388608;
            } else {
                i21 = 4194304;
            }
            i10 |= i21;
        }
        if ((i10 & 4793491) != 4793490) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i10 & 1)) {
            if (i26 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (i11 != 0) {
                textStyleA = TextStyle.INSTANCE.a();
            } else {
                textStyleA = textStyle2;
            }
            if (i13 != 0) {
                z9 = true;
            } else {
                z9 = z6;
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
                objO4 = composerD.O();
                if (objO4 == Composer.INSTANCE.a()) {
                    objO4 = new Function1() { // from class: o0.n0
                        public final Object invoke(Object obj) {
                            return r0.e((TextLayoutResult) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                function4 = (Function1) objO4;
            } else {
                function4 = function1;
            }
            if (d.P()) {
                d.Y(-246609449, i10, -1, "androidx.compose.foundation.text.ClickableText (ClickableText.kt:79)");
            }
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = k0.d(null, null, 2, null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            Modifier.Companion companion17 = Modifier.INSTANCE;
            if ((29360128 & i10) == 8388608) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO2 = composerD.O();
            if (z10) {
                objO2 = new a(o1Var, function2);
                composerD.I(objO2);
            } else {
                objO2 = new a(o1Var, function2);
                composerD.I(objO2);
            }
            Modifier modifierThen16 = modifier2.then(t0.c(companion17, function2, (PointerInputEventHandler) objO2));
            if ((i10 & 3670016) == 1048576) {
            }
            objO3 = composerD.O();
            if (z11) {
                objO3 = new Function1() { // from class: o0.o0
                    public final Object invoke(Object obj) {
                        return r0.f(o1Var, function4, (TextLayoutResult) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: o0.o0
                    public final Object invoke(Object obj) {
                        return r0.f(o1Var, function4, (TextLayoutResult) obj);
                    }
                };
                composerD.I(objO3);
            }
            composer2 = composerD;
            i0.p(eVar2, modifierThen16, textStyleA, (Function1) objO3, iA, z9, i25, 0, null, null, null, composer2, (58254 & i10) | (458752 & (i10 << 6)) | ((i10 << 3) & 3670016), 0, 1920);
            if (d.P()) {
                d.X();
            }
            function3 = function4;
            textStyle3 = textStyleA;
            z8 = z9;
            i22 = i25;
        } else {
            composer2 = composerD;
            composer2.r();
            z8 = z6;
            i22 = i7;
            textStyle3 = textStyle2;
            function3 = function1;
        }
        modifier3 = modifier2;
        i23 = iA;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: o0.p0
                public final Object invoke(Object obj, Object obj2) {
                    return r0.g(eVar, modifier3, textStyle3, z8, i23, i22, function3, function2, i8, i9, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(TextLayoutResult textLayoutResult) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(o1 o1Var, Function1 function1, TextLayoutResult textLayoutResult) {
        o1Var.setValue(textLayoutResult);
        function1.invoke(textLayoutResult);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(g3.e eVar, Modifier modifier, TextStyle textStyle, boolean z6, int i6, int i7, Function1 function1, Function1 function2, int i8, int i9, Composer composer, int i10) {
        d(eVar, modifier, textStyle, z6, i6, i7, function1, function2, composer, k2.a(i8 | 1), i9);
        return Unit.INSTANCE;
    }
}
