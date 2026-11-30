package com.disney.wdpro.photopasslib.gallery.ui.menu;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.x2;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBMedia;
import com.disney.wdpro.photopass.services.dto.CBNavigateTo;
import com.disney.wdpro.photopass.services.dto.CBOverflowMenuLink;
import com.disney.wdpro.photopass.services.dto.CBOverflowMenuV1;
import com.disney.wdpro.photopass.services.dto.CBText;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivityActions;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassColorsKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import i1.f6;
import i1.f9;
import i1.gd;
import i1.id;
import i1.jg;
import i1.o9;
import i1.p0;
import ib.t;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.i3;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001aC\u0010\u0010\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u001a\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\u0012\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;", "galleryViewModel", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;", "galleryActivityActions", "", "PhotoPassGalleryMenuScreen", "(Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryViewModel;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;Ln1/m;I)V", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;", "overflowMenu", "Li1/gd;", "modalSheetState", "Lkotlin/Function1;", "Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuLink;", "onMenuClicked", "Lkotlin/Function0;", "onDismissRequest", "MenuContent", "(Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuV1;Li1/gd;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Landroidx/compose/ui/e;", "modifier", "overflowMenuLink", "MenuOption", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/photopass/services/dto/CBOverflowMenuLink;Ln1/m;I)V", "Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;", "destination", "actions", "handleMenuClick", "(Lcom/disney/wdpro/photopass/services/dto/CBNavigateTo;Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivityActions;)V", "MenuContentPreview", "(Ln1/m;I)V", "Lcom/disney/wdpro/photopasslib/common/ui/PhotoPassModalUIState;", "showMenuState", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassGalleryMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassGalleryMenu.kt\ncom/disney/wdpro/photopasslib/gallery/ui/menu/PhotoPassGalleryMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1282#2,6:184\n1282#2,6:190\n1282#2,6:196\n1282#2,6:202\n1282#2,6:249\n1282#2,6:295\n99#3:208\n96#3,9:209\n106#3:248\n80#4,6:218\n87#4,3:233\n90#4,2:242\n94#4:247\n80#4,6:266\n87#4,3:281\n90#4,2:290\n94#4:304\n391#5,9:224\n400#5,3:244\n391#5,9:272\n400#5:292\n401#5,2:302\n4360#6,6:236\n4360#6,6:284\n85#7:255\n87#8:256\n84#8,9:257\n94#8:305\n1878#9,2:293\n1880#9:301\n*S KotlinDebug\n*F\n+ 1 PhotoPassGalleryMenu.kt\ncom/disney/wdpro/photopasslib/gallery/ui/menu/PhotoPassGalleryMenuKt\n*L\n58#1:184,6\n59#1:190,6\n66#1:196,6\n80#1:202,6\n180#1:249,6\n109#1:295,6\n121#1:208\n121#1:209,9\n121#1:248\n121#1:218,6\n121#1:233,3\n121#1:242,2\n121#1:247\n90#1:266,6\n90#1:281,3\n90#1:290,2\n90#1:304\n121#1:224,9\n121#1:244,3\n90#1:272,9\n90#1:292\n90#1:302,2\n121#1:236,6\n90#1:284,6\n53#1:255\n90#1:256\n90#1:257,9\n90#1:305\n104#1:293,2\n104#1:301\n*E\n"})
public final class PhotoPassGalleryMenuKt {
    public static final void MenuContent(@NotNull final CBOverflowMenuV1 cBOverflowMenuV1, @NotNull final gd gdVar, @NotNull final Function1<? super CBOverflowMenuLink, Unit> function1, @NotNull final Function0<Unit> function0, @Nullable m mVar, final int i) {
        int i2;
        m mVar2;
        Intrinsics.checkNotNullParameter(cBOverflowMenuV1, "overflowMenu");
        Intrinsics.checkNotNullParameter(gdVar, "modalSheetState");
        Intrinsics.checkNotNullParameter(function1, "onMenuClicked");
        Intrinsics.checkNotNullParameter(function0, "onDismissRequest");
        m mVarA = mVar.A(343469694);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(cBOverflowMenuV1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(gdVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (w.P()) {
                w.Y(343469694, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.MenuContent (PhotoPassGalleryMenu.kt:72)");
            }
            long jK = i0.b.k();
            o0.g gVarF = o0.h.f(e3.e.a(R.dimen.pp_gallery_overflow_menu_rounded_corner, mVarA, 0), e3.e.a(R.dimen.pp_gallery_overflow_menu_rounded_corner, mVarA, 0), 0.0f, 0.0f, 12, (Object) null);
            long plum_500_A40 = PhotoPassColorsKt.getPlum_500_A40();
            boolean z = (i2 & 7168) == 2048;
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.h
                    public final Object invoke() {
                        return PhotoPassGalleryMenuKt.MenuContent$lambda$0$0(function0);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            f9.s((Function0) objN, (androidx.compose.ui.e) null, gdVar, 0.0f, false, gVarF, jK, 0L, 0.0f, plum_500_A40, ComposableSingletons$PhotoPassGalleryMenuKt.INSTANCE.m396getLambda$649784151$photopass_release(), (Function2) null, (o9) null, v.e(-685983908, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PhotoPassGalleryMenuKt.MenuContent$lambda$1(cBOverflowMenuV1, function1, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, ((i2 << 3) & 896) | 806879232, 3078, 6554);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.j
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMenuKt.MenuContent$lambda$2(cBOverflowMenuV1, gdVar, function1, function0, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContent$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContent$lambda$1(CBOverflowMenuV1 cBOverflowMenuV1, final Function1 function1, f0 f0Var, m mVar, int i) {
        int i2;
        int i3;
        androidx.compose.ui.e eVar;
        m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheet");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-685983908, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.MenuContent.<anonymous> (PhotoPassGalleryMenu.kt:89)");
            }
            androidx.compose.ui.e eVar2 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarO = p2.o(eVar2, e3.e.a(R.dimen.pp_gallery_overflow_menu_horizontal_padding, mVar2, 0), e3.e.a(R.dimen.pp_gallery_overflow_menu_vertical_padding, mVar2, 0));
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarO);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar.e());
            z4.b(mVarA, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar.f());
            g0 g0Var = g0.a;
            CBText menuTitle = cBOverflowMenuV1.getMenuTitle();
            if (menuTitle == null) {
                mVar2.s(493469303);
                mVar2.q();
                eVar = eVar2;
                i2 = 1;
                i3 = 0;
            } else {
                mVar2.s(493469304);
                String text = menuTitle.getText();
                if (text == null) {
                    text = "";
                }
                long jI = x3.w.i(20);
                String hex = menuTitle.getHex();
                i2 = 1;
                i3 = 0;
                eVar = eVar2;
                jg.j(text, (androidx.compose.ui.e) null, hex != null ? PhotoPassExtensionsUtils.toComposeColor(hex) : i0.b.j(), (i3) null, jI, (z) null, e0.b.c(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 1597440, 0, 262058);
                mVar2 = mVar;
                mVar2.q();
            }
            l3.a(androidx.compose.foundation.layout.i3.i(eVar, e3.e.a(R.dimen.pp_gallery_overflow_menu_title_content_space, mVar2, i3)), mVar2, i3);
            List links = cBOverflowMenuV1.getLinks();
            if (links == null) {
                mVar2.s(493883339);
            } else {
                mVar2.s(493883340);
                int i4 = i3;
                for (Object obj : links) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final CBOverflowMenuLink cBOverflowMenuLink = (CBOverflowMenuLink) obj;
                    List links2 = cBOverflowMenuV1.getLinks();
                    int i6 = i4 < (links2 != null ? links2.size() : i3) + (-1) ? i2 : i3;
                    int i7 = i2;
                    androidx.compose.ui.e eVarP = p2.p(androidx.compose.ui.e.a, 0.0f, e3.e.a(R.dimen.pp_gallery_overflow_menu_option_vertical_padding, mVar2, i3), i7, (Object) null);
                    boolean zChanged = mVar2.changed(function1) | mVar2.P(cBOverflowMenuLink);
                    Object objN = mVar2.N();
                    if (zChanged || objN == m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.g
                            public final Object invoke() {
                                return PhotoPassGalleryMenuKt.MenuContent$lambda$1$0$1$0$0(function1, cBOverflowMenuLink);
                            }
                        };
                        mVar2.G(objN);
                    }
                    MenuOption(androidx.compose.foundation.z.j(eVarP, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null), cBOverflowMenuLink, mVar2, i3);
                    if (i6 != 0) {
                        mVar2.s(1729890057);
                        f6.c((androidx.compose.ui.e) null, 0.0f, PhotoPassColorsKt.getPhotoPass_DividerContentColor(), mVar2, 384, 3);
                    } else {
                        mVar2.s(2081445137);
                    }
                    mVar2.q();
                    i4 = i5;
                    i2 = i7;
                }
            }
            mVar2.q();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContent$lambda$1$0$1$0$0(Function1 function1, CBOverflowMenuLink cBOverflowMenuLink) {
        function1.invoke(cBOverflowMenuLink);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContent$lambda$2(CBOverflowMenuV1 cBOverflowMenuV1, gd gdVar, Function1 function1, Function0 function0, int i, m mVar, int i2) {
        MenuContent(cBOverflowMenuV1, gdVar, function1, function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MenuContentPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-1218334198);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-1218334198, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.MenuContentPreview (PhotoPassGalleryMenu.kt:157)");
            }
            gd gdVarD = p0.d(id.Expanded, (Function1) null, false, mVarA, 6, 6);
            CBOverflowMenuV1 cBOverflowMenuV1 = new CBOverflowMenuV1(CollectionsKt.listOf(new CBOverflowMenuLink[]{new CBOverflowMenuLink(new CBText("Learn More About PhotoPass", "1C69AD", (String) null, (String) null, "medium", 12, (DefaultConstructorMarker) null), (CBNavigateTo) null, (CBMedia) null, (CBAnalytics) null, 14, (DefaultConstructorMarker) null), new CBOverflowMenuLink(new CBText("Purchase Photos", "1C69AD", (String) null, (String) null, "medium", 12, (DefaultConstructorMarker) null), (CBNavigateTo) null, (CBMedia) null, (CBAnalytics) null, 14, (DefaultConstructorMarker) null), new CBOverflowMenuLink(new CBText("Explore Lenses", "1C69AD", (String) null, (String) null, "medium", 12, (DefaultConstructorMarker) null), (CBNavigateTo) null, (CBMedia) null, (CBAnalytics) null, 14, (DefaultConstructorMarker) null), new CBOverflowMenuLink(new CBText("Link Photos", "1C69AD", (String) null, (String) null, "medium", 12, (DefaultConstructorMarker) null), (CBNavigateTo) null, (CBMedia) null, (CBAnalytics) null, 14, (DefaultConstructorMarker) null), new CBOverflowMenuLink(new CBText("Get Help", "1C69AD", (String) null, (String) null, "medium", 12, (DefaultConstructorMarker) null), (CBNavigateTo) null, (CBMedia) null, (CBAnalytics) null, 14, (DefaultConstructorMarker) null)}), new CBText("More PhotoPass Options", "182549", (String) null, (String) null, "black", 12, (DefaultConstructorMarker) null));
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.d
                    public final Object invoke(Object obj) {
                        return PhotoPassGalleryMenuKt.MenuContentPreview$lambda$0$0((CBOverflowMenuLink) obj);
                    }
                };
                mVarA.G(objN);
            }
            Function1 function1 = (Function1) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.e
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            MenuContent(cBOverflowMenuV1, gdVarD, function1, (Function0) objN2, mVarA, 3456);
            mVarA = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.f
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMenuKt.MenuContentPreview$lambda$2(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContentPreview$lambda$0$0(CBOverflowMenuLink cBOverflowMenuLink) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuContentPreview$lambda$2(int i, m mVar, int i2) {
        MenuContentPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MenuOption(@NotNull final androidx.compose.ui.e eVar, @NotNull final CBOverflowMenuLink cBOverflowMenuLink, @Nullable m mVar, final int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(cBOverflowMenuLink, "overflowMenuLink");
        m mVarA = mVar.A(-66716537);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(cBOverflowMenuLink) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-66716537, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.MenuOption (PhotoPassGalleryMenu.kt:118)");
            }
            CBText title = cBOverflowMenuLink.getTitle();
            if (title == null) {
                mVarA.s(1017633211);
            } else {
                mVarA.s(1017633212);
                String accessibilityIdentifier = title.getAccessibilityIdentifier();
                if (accessibilityIdentifier == null) {
                    accessibilityIdentifier = "";
                }
                androidx.compose.ui.e eVarA = x2.a(eVar, accessibilityIdentifier);
                d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA, 48);
                int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
                n1.i0 i0VarF = mVarA.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarA);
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
                m mVarA2 = z4.a(mVarA);
                z4.b(mVarA2, d0VarB, aVar.e());
                z4.b(mVarA2, i0VarF, aVar.g());
                Function2 function2B = aVar.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                    mVarA2.G(Integer.valueOf(iHashCode));
                    mVarA2.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA2, eVarE, aVar.f());
                androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                CBMedia icon = cBOverflowMenuLink.getIcon();
                if (icon == null) {
                    mVarA.s(11107079);
                    mVarA.q();
                    i3 = 0;
                } else {
                    mVarA.s(11107080);
                    i3 = 0;
                    t.a(icon.getSrc(), icon.getAccessibility(), androidx.compose.foundation.layout.i3.r(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_gallery_overflow_menu_icon_size, mVarA, 0)), (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, false, mVarA, 0, 0, 2040);
                    mVarA.q();
                }
                l3.a(p2.p(androidx.compose.ui.e.a, e3.e.a(R.dimen.pp_gallery_overflow_menu_icon_spacing, mVarA, i3), 0.0f, 2, (Object) null), mVarA, i3);
                String text = title.getText();
                String str = text == null ? "" : text;
                long jI = x3.w.i(16);
                String hex = title.getHex();
                jg.j(str, (androidx.compose.ui.e) null, hex != null ? PhotoPassExtensionsUtils.toComposeColor(hex) : i0.b.j(), (i3) null, jI, (z) null, e0.b.e(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, 1597440, 0, 262058);
                mVarA = mVarA;
                mVarA.i();
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.b
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMenuKt.MenuOption$lambda$1(eVar, cBOverflowMenuLink, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MenuOption$lambda$1(androidx.compose.ui.e eVar, CBOverflowMenuLink cBOverflowMenuLink, int i, m mVar, int i2) {
        MenuOption(eVar, cBOverflowMenuLink, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PhotoPassGalleryMenuScreen(@NotNull final GalleryViewModel galleryViewModel, @NotNull final GalleryActivityActions galleryActivityActions, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(galleryViewModel, "galleryViewModel");
        Intrinsics.checkNotNullParameter(galleryActivityActions, "galleryActivityActions");
        m mVarA = mVar.A(-2075802316);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(galleryViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? mVarA.changed(galleryActivityActions) : mVarA.P(galleryActivityActions) ? 32 : 16;
        }
        boolean z = false;
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(-2075802316, i2, -1, "com.disney.wdpro.photopasslib.gallery.ui.menu.PhotoPassGalleryMenuScreen (PhotoPassGalleryMenu.kt:50)");
            }
            gd gdVarT = f9.T(true, (Function1) null, mVarA, 6, 2);
            v4 v4VarC = w1.c.c(galleryViewModel.getOverflowMenuState(), PhotoPassModalUIState.Hide.INSTANCE, mVarA, 48);
            if (PhotoPassGalleryMenuScreen$lambda$0(v4VarC) instanceof PhotoPassModalUIState.Show) {
                mVarA.s(-1287303431);
                PhotoPassModalUIState<CBOverflowMenuV1> photoPassModalUIStatePhotoPassGalleryMenuScreen$lambda$0 = PhotoPassGalleryMenuScreen$lambda$0(v4VarC);
                Intrinsics.checkNotNull(photoPassModalUIStatePhotoPassGalleryMenuScreen$lambda$0, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.common.ui.PhotoPassModalUIState.Show<com.disney.wdpro.photopass.services.dto.CBOverflowMenuV1>");
                CBOverflowMenuV1 cBOverflowMenuV1 = (CBOverflowMenuV1) ((PhotoPassModalUIState.Show) photoPassModalUIStatePhotoPassGalleryMenuScreen$lambda$0).getData();
                Unit unit = Unit.INSTANCE;
                boolean zChanged = mVarA.changed(gdVarT);
                Object objN = mVarA.N();
                if (zChanged || objN == m.a.a()) {
                    objN = new PhotoPassGalleryMenuKt$PhotoPassGalleryMenuScreen$1$1(gdVarT, null);
                    mVarA.G(objN);
                }
                z0.g(unit, (Function2) objN, mVarA, 6);
                boolean zP = mVarA.P(galleryViewModel);
                if ((i2 & 112) == 32 || ((i2 & 64) != 0 && mVarA.P(galleryActivityActions))) {
                    z = true;
                }
                boolean z2 = zP | z;
                Object objN2 = mVarA.N();
                if (z2 || objN2 == m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.k
                        public final Object invoke(Object obj) {
                            return PhotoPassGalleryMenuKt.PhotoPassGalleryMenuScreen$lambda$2$0(galleryViewModel, galleryActivityActions, (CBOverflowMenuLink) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function1 = (Function1) objN2;
                boolean zP2 = mVarA.P(galleryViewModel);
                Object objN3 = mVarA.N();
                if (zP2 || objN3 == m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.l
                        public final Object invoke() {
                            return PhotoPassGalleryMenuKt.PhotoPassGalleryMenuScreen$lambda$3$0(galleryViewModel);
                        }
                    };
                    mVarA.G(objN3);
                }
                MenuContent(cBOverflowMenuV1, gdVarT, function1, (Function0) objN3, mVarA, 0);
            } else {
                mVarA.s(-1290037042);
            }
            mVarA.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.menu.c
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassGalleryMenuKt.PhotoPassGalleryMenuScreen$lambda$4(galleryViewModel, galleryActivityActions, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PhotoPassModalUIState<CBOverflowMenuV1> PhotoPassGalleryMenuScreen$lambda$0(v4<? extends PhotoPassModalUIState<CBOverflowMenuV1>> v4Var) {
        return (PhotoPassModalUIState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMenuScreen$lambda$2$0(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions, CBOverflowMenuLink cBOverflowMenuLink) {
        galleryViewModel.hideOverflowMenu();
        if (cBOverflowMenuLink != null) {
            galleryViewModel.sendPhotoPassMenuAnalytics(cBOverflowMenuLink.getAnalytics());
            handleMenuClick(cBOverflowMenuLink.getNavigateTo(), galleryActivityActions);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMenuScreen$lambda$3$0(GalleryViewModel galleryViewModel) {
        galleryViewModel.hideOverflowMenu();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassGalleryMenuScreen$lambda$4(GalleryViewModel galleryViewModel, GalleryActivityActions galleryActivityActions, int i, m mVar, int i2) {
        PhotoPassGalleryMenuScreen(galleryViewModel, galleryActivityActions, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void handleMenuClick(@Nullable CBNavigateTo cBNavigateTo, @NotNull GalleryActivityActions galleryActivityActions) {
        String link;
        Intrinsics.checkNotNullParameter(galleryActivityActions, "actions");
        String type = cBNavigateTo != null ? cBNavigateTo.getType() : null;
        if (Intrinsics.areEqual(type, NavigationType.DEEPLINK.getTypeName())) {
            String link2 = cBNavigateTo.getLink();
            if (link2 != null) {
                galleryActivityActions.navigateToDeepLinkFromActivity(link2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, NavigationType.URL.getTypeName()) || (link = cBNavigateTo.getLink()) == null) {
            return;
        }
        galleryActivityActions.navigateUrlFromActivity(link);
    }
}
