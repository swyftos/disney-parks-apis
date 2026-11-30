package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a)\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onClick", "CloseButton", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonDimensions;", "closeButtonDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonDimensions;", "CloseButtonPreview", "(Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCloseButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloseButton.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,73:1\n1282#2,6:74\n1282#2,6:80\n70#3:86\n67#3,9:87\n77#3:126\n80#4,6:96\n87#4,3:111\n90#4,2:120\n94#4:125\n391#5,9:102\n400#5,3:122\n4360#6,6:114\n*S KotlinDebug\n*F\n+ 1 CloseButton.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/CloseButtonKt\n*L\n29#1:74,6\n62#1:80,6\n69#1:86\n69#1:87,9\n69#1:126\n69#1:96,6\n69#1:111,3\n69#1:120,2\n69#1:125\n69#1:102,9\n69#1:122,3\n69#1:114,6\n*E\n"})
public final class CloseButtonKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    public static final void CloseButton(@Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final Function0<Unit> function1;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        Function0<Unit> function2;
        Object objN;
        n1.m mVarA = mVar.A(-932646215);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= mVarA.P(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function0) objN;
                } else {
                    function2 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-932646215, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CloseButton (CloseButton.kt:29)");
                }
                CloseButtonDimensions closeButtonDimensions = closeButtonDimensions(mVarA, 0);
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_header_close, mVarA, 0)), androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.z.j(androidx.compose.foundation.layout.i3.r(androidx.compose.ui.platform.x2.a(eVar3, DetailViewTestTags.CLOSE_BUTTON), closeButtonDimensions.getIconSize()), false, (String) null, (g3.j) null, (f0.m) null, function2, 15, (Object) null), closeButtonDimensions.getIconPadding()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA, 0, 120);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function1 = function2;
            } else {
                mVarA.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c
                    public final Object invoke(Object obj, Object obj2) {
                        return CloseButtonKt.CloseButton$lambda$1(eVar3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                function2 = (Function0) objN;
            } else {
                function2 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-932646215, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CloseButton (CloseButton.kt:29)");
            }
            CloseButtonDimensions closeButtonDimensions2 = closeButtonDimensions(mVarA, 0);
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_close_modal, mVarA, 0), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_header_close, mVarA, 0)), androidx.compose.foundation.layout.p2.n(androidx.compose.foundation.z.j(androidx.compose.foundation.layout.i3.r(androidx.compose.ui.platform.x2.a(eVar3, DetailViewTestTags.CLOSE_BUTTON), closeButtonDimensions2.getIconSize()), false, (String) null, (g3.j) null, (f0.m) null, function2, 15, (Object) null), closeButtonDimensions2.getIconPadding()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA, 0, 120);
            if (n1.w.P()) {
                n1.w.X();
            }
            function1 = function2;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c
                public final Object invoke(Object obj, Object obj2) {
                    return CloseButtonKt.CloseButton$lambda$1(eVar3, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseButton$lambda$1(androidx.compose.ui.e eVar, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CloseButton(eVar, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CloseButtonPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1932749428);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1932749428, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.CloseButtonPreview (CloseButton.kt:67)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.d(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            CloseButton(null, null, mVarA, 0, 3);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a
                public final Object invoke(Object obj, Object obj2) {
                    return CloseButtonKt.CloseButtonPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CloseButtonPreview$lambda$1(int i, n1.m mVar, int i2) {
        CloseButtonPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final CloseButtonDimensions closeButtonDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(546305864, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.closeButtonDimensions (CloseButton.kt:61)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new CloseButtonPortraitDimensions();
            mVar.G(objN);
        }
        CloseButtonPortraitDimensions closeButtonPortraitDimensions = (CloseButtonPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return closeButtonPortraitDimensions;
    }
}
