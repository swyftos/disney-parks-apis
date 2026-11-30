package com.disney.wdpro.photopasslib.ui.compose.widget;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.ui.extentions.StringExtensionsKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassTheme;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import i1.h7;
import i1.jg;
import i1.l7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\\\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0019\b\u0002\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0013\u001a\u000f\u0010\u0015\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/photopass/services/dto/CBText;", "title", "Lcom/disney/wdpro/photopass/services/dto/CBMedia;", "closeIcon", "Lkotlin/Function0;", "", "onClose", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "actions", "PhotoPassToolbar", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/photopass/services/dto/CBText;Lcom/disney/wdpro/photopass/services/dto/CBMedia;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassToolbarDimensions;", "photoPassToolbarDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassToolbarDimensions;", "PhotoPassToolbarWithClosePreview", "(Ln1/m;I)V", "PhotoPassToolbarTitleOnlyPreview", "PhotoPassToolbarWithActionsPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassToolbar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassToolbarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,165:1\n1282#2,6:166\n1282#2,6:213\n99#3:172\n96#3,9:173\n106#3:212\n80#4,6:182\n87#4,3:197\n90#4,2:206\n94#4:211\n391#5,9:188\n400#5,3:208\n4360#6,6:200\n*S KotlinDebug\n*F\n+ 1 PhotoPassToolbar.kt\ncom/disney/wdpro/photopasslib/ui/compose/widget/PhotoPassToolbarKt\n*L\n57#1:166,6\n118#1:213,6\n61#1:172\n61#1:173,9\n61#1:212\n61#1:182,6\n61#1:197,3\n61#1:206,2\n61#1:211\n61#1:188,9\n61#1:208,3\n61#1:200,6\n*E\n"})
public final class PhotoPassToolbarKt {
    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:105:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:111:0x0270  */
    /* JADX WARN: Code duplicated, block: B:113:0x027a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0288  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0145  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x0172  */
    /* JADX WARN: Code duplicated, block: B:99:0x018b  */
    public static final void PhotoPassToolbar(@Nullable androidx.compose.ui.e eVar, @Nullable CBText cBText, @Nullable CBMedia cBMedia, @Nullable Function0<Unit> function0, @Nullable Function3<? super f3, ? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        CBText cBText2;
        int i4;
        CBMedia cBMedia2;
        int i5;
        int i6;
        Function0<Unit> function1;
        int i7;
        int i8;
        Function3<? super f3, ? super n1.m, ? super Integer, Unit> function4;
        int i9;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final CBText cBText3;
        final CBMedia cBMedia3;
        final Function0<Unit> function2;
        final Function3<? super f3, ? super n1.m, ? super Integer, Unit> function5;
        w3 w3VarC;
        CBText cBText4;
        final CBMedia cBMedia4;
        Function0<Unit> function6;
        Function3<? super f3, ? super n1.m, ? super Integer, Unit> function3M410getLambda$1906179838$photopass_release;
        PhotoPassToolbarDimensions photoPassToolbarDimensions;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        g3 g3Var;
        Function3<? super f3, ? super n1.m, ? super Integer, Unit> function7;
        String text;
        g3 g3Var2;
        Object objN;
        n1.m mVarA2 = mVar.A(1394195963);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                cBText2 = cBText;
                i3 |= mVarA2.P(cBText2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    cBMedia2 = cBMedia;
                    if (mVarA2.P(cBMedia2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function1 = function0;
                        if (mVarA2.P(function1)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function4 = function3;
                            if (mVarA2.P(function4)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA2.e(z, i3 & 1)) {
                            if (i10 != 0) {
                                eVar3 = androidx.compose.ui.e.a;
                            } else {
                                eVar3 = eVar2;
                            }
                            if (i11 != 0) {
                                cBText4 = null;
                            } else {
                                cBText4 = cBText2;
                            }
                            if (i4 != 0) {
                                cBMedia4 = null;
                            } else {
                                cBMedia4 = cBMedia2;
                            }
                            if (i6 != 0) {
                                objN = mVarA2.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN);
                                }
                                function6 = (Function0) objN;
                            } else {
                                function6 = function1;
                            }
                            if (i8 != 0) {
                                function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                            } else {
                                function3M410getLambda$1906179838$photopass_release = function4;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                            }
                            photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                            b2.e.c cVarI = b2.e.a.i();
                            androidx.compose.ui.e eVarP = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                            x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA2, 48);
                            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarP);
                            z2.g.a aVar = z2.g.k0;
                            function0A = aVar.a();
                            if (mVarA2.B() == null) {
                                n1.h.d();
                            }
                            mVarA2.k();
                            if (mVarA2.z()) {
                                mVarA2.T(function0A);
                            } else {
                                mVarA2.g();
                            }
                            mVarA = z4.a(mVarA2);
                            z4.b(mVarA, d0VarB, aVar.e());
                            z4.b(mVarA, i0VarF, aVar.g());
                            function2B = aVar.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar.f());
                            g3Var = g3.a;
                            if (cBMedia4 != null) {
                                mVarA2.s(-550825517);
                                function7 = function3M410getLambda$1906179838$photopass_release;
                                l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                                    public final Object invoke(Object obj, Object obj2) {
                                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                                    }
                                }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                            } else {
                                function7 = function3M410getLambda$1906179838$photopass_release;
                                mVarA2.s(-553863765);
                            }
                            mVarA2.q();
                            if (cBText4 == null) {
                                mVarA2.s(-550404755);
                                mVarA2.q();
                                g3Var2 = g3Var;
                            } else {
                                mVarA2.s(-550404754);
                                text = cBText4.getText();
                                if (text == null) {
                                    text = "";
                                }
                                g3Var2 = g3Var;
                                String str = text;
                                jg.j(str, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                                mVarA2 = mVarA2;
                                mVarA2.q();
                            }
                            function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            CBMedia cBMedia5 = cBMedia4;
                            function5 = function7;
                            cBText3 = cBText4;
                            cBMedia3 = cBMedia5;
                            function2 = function6;
                        } else {
                            mVarA2.n();
                            eVar3 = eVar2;
                            cBText3 = cBText2;
                            cBMedia3 = cBMedia2;
                            function2 = function1;
                            function5 = function4;
                        }
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function4 = function3;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            cBText4 = null;
                        } else {
                            cBText4 = cBText2;
                        }
                        if (i4 != 0) {
                            cBMedia4 = null;
                        } else {
                            cBMedia4 = cBMedia2;
                        }
                        if (i6 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function6 = (Function0) objN;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                        } else {
                            function3M410getLambda$1906179838$photopass_release = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                        }
                        photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                        b2.e.c cVarI2 = b2.e.a.i();
                        androidx.compose.ui.e eVarP2 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                        x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI2, mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarP2);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB2, aVar2.e());
                        z4.b(mVarA, i0VarF2, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE2, aVar2.f());
                        g3Var = g3.a;
                        if (cBMedia4 != null) {
                            mVarA2.s(-550825517);
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                        } else {
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            mVarA2.s(-553863765);
                        }
                        mVarA2.q();
                        if (cBText4 == null) {
                            mVarA2.s(-550404755);
                            mVarA2.q();
                            g3Var2 = g3Var;
                        } else {
                            mVarA2.s(-550404754);
                            text = cBText4.getText();
                            if (text == null) {
                                text = "";
                            }
                            g3Var2 = g3Var;
                            String str2 = text;
                            jg.j(str2, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        }
                        function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        CBMedia cBMedia6 = cBMedia4;
                        function5 = function7;
                        cBText3 = cBText4;
                        cBMedia3 = cBMedia6;
                        function2 = function6;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        cBText3 = cBText2;
                        cBMedia3 = cBMedia2;
                        function2 = function1;
                        function5 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function1 = function0;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (mVarA2.P(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            cBText4 = null;
                        } else {
                            cBText4 = cBText2;
                        }
                        if (i4 != 0) {
                            cBMedia4 = null;
                        } else {
                            cBMedia4 = cBMedia2;
                        }
                        if (i6 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function6 = (Function0) objN;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                        } else {
                            function3M410getLambda$1906179838$photopass_release = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                        }
                        photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                        b2.e.c cVarI3 = b2.e.a.i();
                        androidx.compose.ui.e eVarP3 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                        x2.d0 d0VarB3 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI3, mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarP3);
                        z2.g.a aVar3 = z2.g.k0;
                        function0A = aVar3.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB3, aVar3.e());
                        z4.b(mVarA, i0VarF3, aVar3.g());
                        function2B = aVar3.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE3, aVar3.f());
                        g3Var = g3.a;
                        if (cBMedia4 != null) {
                            mVarA2.s(-550825517);
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                        } else {
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            mVarA2.s(-553863765);
                        }
                        mVarA2.q();
                        if (cBText4 == null) {
                            mVarA2.s(-550404755);
                            mVarA2.q();
                            g3Var2 = g3Var;
                        } else {
                            mVarA2.s(-550404754);
                            text = cBText4.getText();
                            if (text == null) {
                                text = "";
                            }
                            g3Var2 = g3Var;
                            String str3 = text;
                            jg.j(str3, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        }
                        function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        CBMedia cBMedia7 = cBMedia4;
                        function5 = function7;
                        cBText3 = cBText4;
                        cBMedia3 = cBMedia7;
                        function2 = function6;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        cBText3 = cBText2;
                        cBMedia3 = cBMedia2;
                        function2 = function1;
                        function5 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI4 = b2.e.a.i();
                    androidx.compose.ui.e eVarP4 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB4 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI4, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarP4);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB4, aVar4.e());
                    z4.b(mVarA, i0VarF4, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar4.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str4 = text;
                        jg.j(str4, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia8 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia8;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            cBMedia2 = cBMedia;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (mVarA2.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (mVarA2.P(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            cBText4 = null;
                        } else {
                            cBText4 = cBText2;
                        }
                        if (i4 != 0) {
                            cBMedia4 = null;
                        } else {
                            cBMedia4 = cBMedia2;
                        }
                        if (i6 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function6 = (Function0) objN;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                        } else {
                            function3M410getLambda$1906179838$photopass_release = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                        }
                        photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                        b2.e.c cVarI5 = b2.e.a.i();
                        androidx.compose.ui.e eVarP5 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                        x2.d0 d0VarB5 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI5, mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarP5);
                        z2.g.a aVar5 = z2.g.k0;
                        function0A = aVar5.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB5, aVar5.e());
                        z4.b(mVarA, i0VarF5, aVar5.g());
                        function2B = aVar5.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE5, aVar5.f());
                        g3Var = g3.a;
                        if (cBMedia4 != null) {
                            mVarA2.s(-550825517);
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                        } else {
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            mVarA2.s(-553863765);
                        }
                        mVarA2.q();
                        if (cBText4 == null) {
                            mVarA2.s(-550404755);
                            mVarA2.q();
                            g3Var2 = g3Var;
                        } else {
                            mVarA2.s(-550404754);
                            text = cBText4.getText();
                            if (text == null) {
                                text = "";
                            }
                            g3Var2 = g3Var;
                            String str5 = text;
                            jg.j(str5, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        }
                        function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        CBMedia cBMedia9 = cBMedia4;
                        function5 = function7;
                        cBText3 = cBText4;
                        cBMedia3 = cBMedia9;
                        function2 = function6;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        cBText3 = cBText2;
                        cBMedia3 = cBMedia2;
                        function2 = function1;
                        function5 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI6 = b2.e.a.i();
                    androidx.compose.ui.e eVarP6 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB6 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI6, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarP6);
                    z2.g.a aVar6 = z2.g.k0;
                    function0A = aVar6.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB6, aVar6.e());
                    z4.b(mVarA, i0VarF6, aVar6.g());
                    function2B = aVar6.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE6, aVar6.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str6 = text;
                        jg.j(str6, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia10 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia10;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (mVarA2.P(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI7 = b2.e.a.i();
                    androidx.compose.ui.e eVarP7 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB7 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI7, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarP7);
                    z2.g.a aVar7 = z2.g.k0;
                    function0A = aVar7.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB7, aVar7.e());
                    z4.b(mVarA, i0VarF7, aVar7.g());
                    function2B = aVar7.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar7.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str7 = text;
                        jg.j(str7, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia11 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia11;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    cBText4 = null;
                } else {
                    cBText4 = cBText2;
                }
                if (i4 != 0) {
                    cBMedia4 = null;
                } else {
                    cBMedia4 = cBMedia2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function6 = (Function0) objN;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                } else {
                    function3M410getLambda$1906179838$photopass_release = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                }
                photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                b2.e.c cVarI8 = b2.e.a.i();
                androidx.compose.ui.e eVarP8 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                x2.d0 d0VarB8 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI8, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarP8);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB8, aVar8.e());
                z4.b(mVarA, i0VarF8, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE8, aVar8.f());
                g3Var = g3.a;
                if (cBMedia4 != null) {
                    mVarA2.s(-550825517);
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                } else {
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    mVarA2.s(-553863765);
                }
                mVarA2.q();
                if (cBText4 == null) {
                    mVarA2.s(-550404755);
                    mVarA2.q();
                    g3Var2 = g3Var;
                } else {
                    mVarA2.s(-550404754);
                    text = cBText4.getText();
                    if (text == null) {
                        text = "";
                    }
                    g3Var2 = g3Var;
                    String str8 = text;
                    jg.j(str8, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                    mVarA2 = mVarA2;
                    mVarA2.q();
                }
                function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                CBMedia cBMedia12 = cBMedia4;
                function5 = function7;
                cBText3 = cBText4;
                cBMedia3 = cBMedia12;
                function2 = function6;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                cBText3 = cBText2;
                cBMedia3 = cBMedia2;
                function2 = function1;
                function5 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        cBText2 = cBText;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                cBMedia2 = cBMedia;
                if (mVarA2.P(cBMedia2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function1 = function0;
                    if (mVarA2.P(function1)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function3;
                        if (mVarA2.P(function4)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar3 = androidx.compose.ui.e.a;
                        } else {
                            eVar3 = eVar2;
                        }
                        if (i11 != 0) {
                            cBText4 = null;
                        } else {
                            cBText4 = cBText2;
                        }
                        if (i4 != 0) {
                            cBMedia4 = null;
                        } else {
                            cBMedia4 = cBMedia2;
                        }
                        if (i6 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN);
                            }
                            function6 = (Function0) objN;
                        } else {
                            function6 = function1;
                        }
                        if (i8 != 0) {
                            function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                        } else {
                            function3M410getLambda$1906179838$photopass_release = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                        }
                        photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                        b2.e.c cVarI9 = b2.e.a.i();
                        androidx.compose.ui.e eVarP9 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                        x2.d0 d0VarB9 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI9, mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarP9);
                        z2.g.a aVar9 = z2.g.k0;
                        function0A = aVar9.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        z4.b(mVarA, d0VarB9, aVar9.e());
                        z4.b(mVarA, i0VarF9, aVar9.g());
                        function2B = aVar9.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE9, aVar9.f());
                        g3Var = g3.a;
                        if (cBMedia4 != null) {
                            mVarA2.s(-550825517);
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                                public final Object invoke(Object obj, Object obj2) {
                                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                        } else {
                            function7 = function3M410getLambda$1906179838$photopass_release;
                            mVarA2.s(-553863765);
                        }
                        mVarA2.q();
                        if (cBText4 == null) {
                            mVarA2.s(-550404755);
                            mVarA2.q();
                            g3Var2 = g3Var;
                        } else {
                            mVarA2.s(-550404754);
                            text = cBText4.getText();
                            if (text == null) {
                                text = "";
                            }
                            g3Var2 = g3Var;
                            String str9 = text;
                            jg.j(str9, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        }
                        function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        CBMedia cBMedia13 = cBMedia4;
                        function5 = function7;
                        cBText3 = cBText4;
                        cBMedia3 = cBMedia13;
                        function2 = function6;
                    } else {
                        mVarA2.n();
                        eVar3 = eVar2;
                        cBText3 = cBText2;
                        cBMedia3 = cBMedia2;
                        function2 = function1;
                        function5 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function3;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI10 = b2.e.a.i();
                    androidx.compose.ui.e eVarP10 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB10 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI10, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarP10);
                    z2.g.a aVar10 = z2.g.k0;
                    function0A = aVar10.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB10, aVar10.e());
                    z4.b(mVarA, i0VarF10, aVar10.g());
                    function2B = aVar10.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE10, aVar10.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str10 = text;
                        jg.j(str10, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia14 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia14;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function1 = function0;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (mVarA2.P(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI11 = b2.e.a.i();
                    androidx.compose.ui.e eVarP11 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB11 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI11, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarP11);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB11, aVar11.e());
                    z4.b(mVarA, i0VarF11, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE11, aVar11.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str11 = text;
                        jg.j(str11, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia15 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia15;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    cBText4 = null;
                } else {
                    cBText4 = cBText2;
                }
                if (i4 != 0) {
                    cBMedia4 = null;
                } else {
                    cBMedia4 = cBMedia2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function6 = (Function0) objN;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                } else {
                    function3M410getLambda$1906179838$photopass_release = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                }
                photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                b2.e.c cVarI12 = b2.e.a.i();
                androidx.compose.ui.e eVarP12 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                x2.d0 d0VarB12 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI12, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarP12);
                z2.g.a aVar12 = z2.g.k0;
                function0A = aVar12.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB12, aVar12.e());
                z4.b(mVarA, i0VarF12, aVar12.g());
                function2B = aVar12.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE12, aVar12.f());
                g3Var = g3.a;
                if (cBMedia4 != null) {
                    mVarA2.s(-550825517);
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                } else {
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    mVarA2.s(-553863765);
                }
                mVarA2.q();
                if (cBText4 == null) {
                    mVarA2.s(-550404755);
                    mVarA2.q();
                    g3Var2 = g3Var;
                } else {
                    mVarA2.s(-550404754);
                    text = cBText4.getText();
                    if (text == null) {
                        text = "";
                    }
                    g3Var2 = g3Var;
                    String str12 = text;
                    jg.j(str12, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                    mVarA2 = mVarA2;
                    mVarA2.q();
                }
                function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                CBMedia cBMedia16 = cBMedia4;
                function5 = function7;
                cBText3 = cBText4;
                cBMedia3 = cBMedia16;
                function2 = function6;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                cBText3 = cBText2;
                cBMedia3 = cBMedia2;
                function2 = function1;
                function5 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        cBMedia2 = cBMedia;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                if (mVarA2.P(function1)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function3;
                    if (mVarA2.P(function4)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i11 != 0) {
                        cBText4 = null;
                    } else {
                        cBText4 = cBText2;
                    }
                    if (i4 != 0) {
                        cBMedia4 = null;
                    } else {
                        cBMedia4 = cBMedia2;
                    }
                    if (i6 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN);
                        }
                        function6 = (Function0) objN;
                    } else {
                        function6 = function1;
                    }
                    if (i8 != 0) {
                        function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                    } else {
                        function3M410getLambda$1906179838$photopass_release = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                    }
                    photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                    b2.e.c cVarI13 = b2.e.a.i();
                    androidx.compose.ui.e eVarP13 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                    x2.d0 d0VarB13 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI13, mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarP13);
                    z2.g.a aVar13 = z2.g.k0;
                    function0A = aVar13.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB13, aVar13.e());
                    z4.b(mVarA, i0VarF13, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar13.f());
                    g3Var = g3.a;
                    if (cBMedia4 != null) {
                        mVarA2.s(-550825517);
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                            public final Object invoke(Object obj, Object obj2) {
                                return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                    } else {
                        function7 = function3M410getLambda$1906179838$photopass_release;
                        mVarA2.s(-553863765);
                    }
                    mVarA2.q();
                    if (cBText4 == null) {
                        mVarA2.s(-550404755);
                        mVarA2.q();
                        g3Var2 = g3Var;
                    } else {
                        mVarA2.s(-550404754);
                        text = cBText4.getText();
                        if (text == null) {
                            text = "";
                        }
                        g3Var2 = g3Var;
                        String str13 = text;
                        jg.j(str13, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    }
                    function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    CBMedia cBMedia17 = cBMedia4;
                    function5 = function7;
                    cBText3 = cBText4;
                    cBMedia3 = cBMedia17;
                    function2 = function6;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    cBText3 = cBText2;
                    cBMedia3 = cBMedia2;
                    function2 = function1;
                    function5 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function3;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    cBText4 = null;
                } else {
                    cBText4 = cBText2;
                }
                if (i4 != 0) {
                    cBMedia4 = null;
                } else {
                    cBMedia4 = cBMedia2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function6 = (Function0) objN;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                } else {
                    function3M410getLambda$1906179838$photopass_release = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                }
                photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                b2.e.c cVarI14 = b2.e.a.i();
                androidx.compose.ui.e eVarP14 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                x2.d0 d0VarB14 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI14, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarP14);
                z2.g.a aVar14 = z2.g.k0;
                function0A = aVar14.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB14, aVar14.e());
                z4.b(mVarA, i0VarF14, aVar14.g());
                function2B = aVar14.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE14, aVar14.f());
                g3Var = g3.a;
                if (cBMedia4 != null) {
                    mVarA2.s(-550825517);
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                } else {
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    mVarA2.s(-553863765);
                }
                mVarA2.q();
                if (cBText4 == null) {
                    mVarA2.s(-550404755);
                    mVarA2.q();
                    g3Var2 = g3Var;
                } else {
                    mVarA2.s(-550404754);
                    text = cBText4.getText();
                    if (text == null) {
                        text = "";
                    }
                    g3Var2 = g3Var;
                    String str14 = text;
                    jg.j(str14, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                    mVarA2 = mVarA2;
                    mVarA2.q();
                }
                function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                CBMedia cBMedia18 = cBMedia4;
                function5 = function7;
                cBText3 = cBText4;
                cBMedia3 = cBMedia18;
                function2 = function6;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                cBText3 = cBText2;
                cBMedia3 = cBMedia2;
                function2 = function1;
                function5 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function1 = function0;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function4 = function3;
                if (mVarA2.P(function4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i11 != 0) {
                    cBText4 = null;
                } else {
                    cBText4 = cBText2;
                }
                if (i4 != 0) {
                    cBMedia4 = null;
                } else {
                    cBMedia4 = cBMedia2;
                }
                if (i6 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN);
                    }
                    function6 = (Function0) objN;
                } else {
                    function6 = function1;
                }
                if (i8 != 0) {
                    function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
                } else {
                    function3M410getLambda$1906179838$photopass_release = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
                }
                photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
                b2.e.c cVarI15 = b2.e.a.i();
                androidx.compose.ui.e eVarP15 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
                x2.d0 d0VarB15 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI15, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarP15);
                z2.g.a aVar15 = z2.g.k0;
                function0A = aVar15.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB15, aVar15.e());
                z4.b(mVarA, i0VarF15, aVar15.g());
                function2B = aVar15.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE15, aVar15.f());
                g3Var = g3.a;
                if (cBMedia4 != null) {
                    mVarA2.s(-550825517);
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                        public final Object invoke(Object obj, Object obj2) {
                            return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
                } else {
                    function7 = function3M410getLambda$1906179838$photopass_release;
                    mVarA2.s(-553863765);
                }
                mVarA2.q();
                if (cBText4 == null) {
                    mVarA2.s(-550404755);
                    mVarA2.q();
                    g3Var2 = g3Var;
                } else {
                    mVarA2.s(-550404754);
                    text = cBText4.getText();
                    if (text == null) {
                        text = "";
                    }
                    g3Var2 = g3Var;
                    String str15 = text;
                    jg.j(str15, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                    mVarA2 = mVarA2;
                    mVarA2.q();
                }
                function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                CBMedia cBMedia19 = cBMedia4;
                function5 = function7;
                cBText3 = cBText4;
                cBMedia3 = cBMedia19;
                function2 = function6;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                cBText3 = cBText2;
                cBMedia3 = cBMedia2;
                function2 = function1;
                function5 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function4 = function3;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i11 != 0) {
                cBText4 = null;
            } else {
                cBText4 = cBText2;
            }
            if (i4 != 0) {
                cBMedia4 = null;
            } else {
                cBMedia4 = cBMedia2;
            }
            if (i6 != 0) {
                objN = mVarA2.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.q0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN);
                }
                function6 = (Function0) objN;
            } else {
                function6 = function1;
            }
            if (i8 != 0) {
                function3M410getLambda$1906179838$photopass_release = ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m410getLambda$1906179838$photopass_release();
            } else {
                function3M410getLambda$1906179838$photopass_release = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(1394195963, i3, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar (PhotoPassToolbar.kt:58)");
            }
            photoPassToolbarDimensions = photoPassToolbarDimensions(mVarA2, 0);
            b2.e.c cVarI16 = b2.e.a.i();
            androidx.compose.ui.e eVarP16 = p2.p(i3.i(i3.h(eVar3, 0.0f, 1, (Object) null), photoPassToolbarDimensions.getHeight()), photoPassToolbarDimensions.getHorizontalPadding(), 0.0f, 2, (Object) null);
            x2.d0 d0VarB16 = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI16, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarP16);
            z2.g.a aVar16 = z2.g.k0;
            function0A = aVar16.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB16, aVar16.e());
            z4.b(mVarA, i0VarF16, aVar16.g());
            function2B = aVar16.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE16, aVar16.f());
            g3Var = g3.a;
            if (cBMedia4 != null) {
                mVarA2.s(-550825517);
                function7 = function3M410getLambda$1906179838$photopass_release;
                l7.c(function6, i3.r(androidx.compose.ui.e.a, photoPassToolbarDimensions.getIconSize()), false, (h7) null, (f0.m) null, (x1) null, v1.v.e(144469694, true, new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.r0
                    public final Object invoke(Object obj, Object obj2) {
                        return PhotoPassToolbarKt.PhotoPassToolbar$lambda$1$0(cBMedia4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, ((i3 >> 9) & 14) | 1572864, 60);
            } else {
                function7 = function3M410getLambda$1906179838$photopass_release;
                mVarA2.s(-553863765);
            }
            mVarA2.q();
            if (cBText4 == null) {
                mVarA2.s(-550404755);
                mVarA2.q();
                g3Var2 = g3Var;
            } else {
                mVarA2.s(-550404754);
                text = cBText4.getText();
                if (text == null) {
                    text = "";
                }
                g3Var2 = g3Var;
                String str16 = text;
                jg.j(str16, f3.d(g3Var, androidx.compose.ui.e.a, 1.0f, false, 2, (Object) null), StringExtensionsKt.m429toComposeColor4WTKRHQ(cBText4.getHex(), androidx.compose.ui.graphics.i0.b.j()), (p0.i3) null, PhotoPassTheme.INSTANCE.getTypography(mVarA2, 6).mo454getToolbarTitleXSAIIZE(), (n3.z) null, PhotoPassExtensionsUtils.toComposeFontWeight(cBText4.getFontWeight()), (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA2, 0, 0, 261032);
                mVarA2 = mVarA2;
                mVarA2.q();
            }
            function7.invoke(g3Var2, mVarA2, Integer.valueOf(6 | ((i3 >> 9) & 112)));
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            CBMedia cBMedia110 = cBMedia4;
            function5 = function7;
            cBText3 = cBText4;
            cBMedia3 = cBMedia110;
            function2 = function6;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            cBText3 = cBText2;
            cBMedia3 = cBMedia2;
            function2 = function1;
            function5 = function4;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.s0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassToolbarKt.PhotoPassToolbar$lambda$2(eVar3, cBText3, cBMedia3, function2, function5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbar$lambda$1$0(CBMedia cBMedia, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(144469694, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbar.<anonymous>.<anonymous> (PhotoPassToolbar.kt:73)");
            }
            ib.t.a(cBMedia.getSrc(), cBMedia.getAccessibility(), (androidx.compose.ui.e) null, (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVar, 0, 0, 2044);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbar$lambda$2(androidx.compose.ui.e eVar, CBText cBText, CBMedia cBMedia, Function0 function0, Function3 function3, int i, int i2, n1.m mVar, int i3) {
        PhotoPassToolbar(eVar, cBText, cBMedia, function0, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassToolbarTitleOnlyPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-134501323);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-134501323, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarTitleOnlyPreview (PhotoPassToolbar.kt:137)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassToolbarKt.INSTANCE.getLambda$594338026$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.p0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassToolbarKt.PhotoPassToolbarTitleOnlyPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbarTitleOnlyPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassToolbarTitleOnlyPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassToolbarWithActionsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(53344040);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(53344040, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarWithActionsPreview (PhotoPassToolbar.kt:147)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassToolbarKt.INSTANCE.getLambda$388289181$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.o0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassToolbarKt.PhotoPassToolbarWithActionsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbarWithActionsPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassToolbarWithActionsPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassToolbarWithClosePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1710955875);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1710955875, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassToolbarWithClosePreview (PhotoPassToolbar.kt:125)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassToolbarKt.INSTANCE.m409getLambda$1855172072$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.ui.compose.widget.n0
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassToolbarKt.PhotoPassToolbarWithClosePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassToolbarWithClosePreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassToolbarWithClosePreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final PhotoPassToolbarDimensions photoPassToolbarDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(1624026635, i, -1, "com.disney.wdpro.photopasslib.ui.compose.widget.photoPassToolbarDimensions (PhotoPassToolbar.kt:117)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new ToolbarPortraitDimensions();
            mVar.G(objN);
        }
        ToolbarPortraitDimensions toolbarPortraitDimensions = (ToolbarPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return toolbarPortraitDimensions;
    }
}
