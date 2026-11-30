package com.disney.wdpro.photopasslib.gallery.ui.composables;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryBodyItem;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryContentState;
import com.disney.wdpro.photopasslib.gallery.ui.composables.model.EmptyGalleryLink;
import com.disney.wdpro.photopasslib.ui.NavigationType;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextKt;
import com.disney.wdpro.photopasslib.ui.compose.widget.PhotoPassGlueTextSource;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassGalleryColors;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import i1.jg;
import j3.c3;
import j3.g3;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0083\u0001\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u000226\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aa\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u001526\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001e\u0010\u001d\u001a\u000f\u0010\u001f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryContentState;", "state", "Lkotlin/Function0;", "", "onLinkPhotosClick", "onVisitSupportClick", "Lkotlin/Function2;", "Lcom/disney/wdpro/photopasslib/ui/NavigationType;", "Lkotlin/ParameterName;", "name", "type", "", "navigateTo", "onBodyLinkClick", "onBuyPhotosClick", "Landroidx/compose/ui/e;", "modifier", "PhotoPassEmptyGalleryContent", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryContentState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryBodyItem;", "item", "Lcom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryDimensions;", "dimens", "onLinkClick", "EmptyGalleryBodyItemRow", "(Lcom/disney/wdpro/photopasslib/gallery/ui/composables/model/EmptyGalleryBodyItem;Lcom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryDimensions;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/e;Ln1/m;II)V", "emptyGalleryDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/ui/composables/EmptyGalleryDimensions;", "PhotoPassEmptyGalleryContentWdwPreview", "(Ln1/m;I)V", "PhotoPassEmptyGalleryContentDlrPreview", "PhotoPassEmptyGalleryContentNoBodyPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoPassEmptyGalleryContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassEmptyGalleryContentKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,368:1\n87#2:369\n84#2,9:370\n94#2:417\n80#3,6:379\n87#3,3:394\n90#3,2:403\n94#3:416\n391#4,9:385\n400#4:405\n401#4,2:414\n4360#5,6:397\n1282#6,6:406\n1282#6,3:418\n1285#6,3:425\n1282#6,6:428\n1282#6,6:434\n1869#7,2:412\n1878#7,3:422\n1574#8:421\n*S KotlinDebug\n*F\n+ 1 PhotoPassEmptyGalleryContent.kt\ncom/disney/wdpro/photopasslib/gallery/ui/composables/PhotoPassEmptyGalleryContentKt\n*L\n78#1:369\n78#1:370,9\n78#1:417\n78#1:379,6\n78#1:394,3\n78#1:403,2\n78#1:416\n78#1:385,9\n78#1:405\n78#1:414,2\n78#1:397,6\n105#1:406,6\n161#1:418,3\n161#1:425,3\n212#1:428,6\n263#1:434,6\n112#1:412,2\n165#1:422,3\n162#1:421\n*E\n"})
public final class PhotoPassEmptyGalleryContentKt {
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:72:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x021d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0222  */
    /* JADX WARN: Code duplicated, block: B:82:0x022e  */
    /* JADX WARN: Code duplicated, block: B:86:0x013b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    private static final void EmptyGalleryBodyItemRow(final EmptyGalleryBodyItem emptyGalleryBodyItem, final EmptyGalleryDimensions emptyGalleryDimensions, final Function2<? super NavigationType, ? super String, Unit> function2, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i3;
        boolean zChanged;
        Object objN;
        int i4;
        int iIntValue;
        final String accessibilityDescription;
        androidx.compose.ui.e eVarF;
        boolean zChanged2;
        Object objN2;
        n1.m mVarA = mVar.A(-759040447);
        int i5 = (i & 6) == 0 ? (mVarA.P(emptyGalleryBodyItem) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= (i & 64) == 0 ? mVarA.changed(emptyGalleryDimensions) : mVarA.P(emptyGalleryDimensions) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= mVarA.P(function2) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i5 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i5 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i5 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                i3 = -1;
                if (n1.w.P()) {
                    n1.w.Y(-759040447, i5, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryBodyItemRow (PhotoPassEmptyGalleryContent.kt:159)");
                }
                zChanged = mVarA.changed(emptyGalleryBodyItem);
                objN = mVarA.N();
                if (zChanged || objN == n1.m.a.a()) {
                    j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                    bVar.n(emptyGalleryBodyItem.getText());
                    i4 = 0;
                    for (Object obj : emptyGalleryBodyItem.getLinks()) {
                        int i7 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        final EmptyGalleryLink emptyGalleryLink = (EmptyGalleryLink) obj;
                        Pair pairA = com.disney.wdpro.photopasscommons.ext.n.a(emptyGalleryBodyItem.getText(), emptyGalleryLink.getLinkText());
                        iIntValue = ((Number) pairA.component1()).intValue();
                        int iIntValue2 = ((Number) pairA.component2()).intValue();
                        if (iIntValue == i3 && iIntValue2 != i3) {
                            bVar.f(new j3.p2(PhotoPassGalleryColors.INSTANCE.m462getEmptyGalleryLinkText0d7_KjU(), 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, u3.k.b.c(), (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 61438, (DefaultConstructorMarker) null), iIntValue, iIntValue2);
                            bVar.b(new j3.p.a(String.valueOf(i4), (c3) null, new j3.q() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.k1
                                public final void onClick(j3.p pVar) {
                                    PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$0$0$0$0(function2, emptyGalleryLink, pVar);
                                }
                            }, 2, (DefaultConstructorMarker) null), iIntValue, iIntValue2);
                        }
                        i4 = i7;
                        i3 = -1;
                    }
                    objN = bVar.x();
                    mVarA.G(objN);
                }
                j3.e eVar5 = (j3.e) objN;
                accessibilityDescription = emptyGalleryBodyItem.getAccessibilityDescription();
                g3 g3Var = new g3(PhotoPassGalleryColors.INSTANCE.m455getEmptyGalleryBodyText0d7_KjU(), emptyGalleryDimensions.getBodyTextSize(), n3.e0.b.d(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, u3.j.b.a(), 0, emptyGalleryDimensions.getBodyLineHeight(), (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16613368, (DefaultConstructorMarker) null);
                androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), emptyGalleryDimensions.getHorizontalPadding(), emptyGalleryDimensions.getBodyVerticalPadding());
                if (accessibilityDescription != null) {
                    mVarA.s(430976924);
                    androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                    zChanged2 = mVarA.changed(accessibilityDescription);
                    objN2 = mVarA.N();
                    if (zChanged2 || objN2 == n1.m.a.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l1
                            public final Object invoke(Object obj2) {
                                return PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$1$0(accessibilityDescription, (g3.g0) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    eVarF = g3.u.f(aVar, false, (Function1) objN2, 1, (Object) null);
                    mVarA.q();
                } else {
                    mVarA.s(706642473);
                    mVarA.q();
                    eVarF = androidx.compose.ui.e.a;
                }
                androidx.compose.ui.e eVar6 = eVar4;
                mVar2 = mVarA;
                jg.k(eVar5, eVarO.then(eVarF), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3Var, mVar2, 0, 0, 262140);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar6;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.m1
                    public final Object invoke(Object obj2, Object obj3) {
                        return PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$2(emptyGalleryBodyItem, emptyGalleryDimensions, function2, eVar3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        eVar2 = eVar;
        if ((i5 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i5 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            i3 = -1;
            if (n1.w.P()) {
                n1.w.Y(-759040447, i5, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.EmptyGalleryBodyItemRow (PhotoPassEmptyGalleryContent.kt:159)");
            }
            zChanged = mVarA.changed(emptyGalleryBodyItem);
            objN = mVarA.N();
            if (zChanged) {
                j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar2.n(emptyGalleryBodyItem.getText());
                i4 = 0;
                while (r6.hasNext()) {
                    int i8 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final EmptyGalleryLink emptyGalleryLink2 = (EmptyGalleryLink) obj;
                    Pair pairA2 = com.disney.wdpro.photopasscommons.ext.n.a(emptyGalleryBodyItem.getText(), emptyGalleryLink2.getLinkText());
                    iIntValue = ((Number) pairA2.component1()).intValue();
                    int iIntValue3 = ((Number) pairA2.component2()).intValue();
                    if (iIntValue == i3) {
                    }
                    i4 = i8;
                    i3 = -1;
                }
                objN = bVar2.x();
                mVarA.G(objN);
            } else {
                j3.e.b bVar3 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar3.n(emptyGalleryBodyItem.getText());
                i4 = 0;
                while (r6.hasNext()) {
                    int i9 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final EmptyGalleryLink emptyGalleryLink3 = (EmptyGalleryLink) obj;
                    Pair pairA3 = com.disney.wdpro.photopasscommons.ext.n.a(emptyGalleryBodyItem.getText(), emptyGalleryLink3.getLinkText());
                    iIntValue = ((Number) pairA3.component1()).intValue();
                    int iIntValue4 = ((Number) pairA3.component2()).intValue();
                    if (iIntValue == i3) {
                    }
                    i4 = i9;
                    i3 = -1;
                }
                objN = bVar3.x();
                mVarA.G(objN);
            }
            j3.e eVar7 = (j3.e) objN;
            accessibilityDescription = emptyGalleryBodyItem.getAccessibilityDescription();
            g3 g3Var2 = new g3(PhotoPassGalleryColors.INSTANCE.m455getEmptyGalleryBodyText0d7_KjU(), emptyGalleryDimensions.getBodyTextSize(), n3.e0.b.d(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, u3.j.b.a(), 0, emptyGalleryDimensions.getBodyLineHeight(), (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16613368, (DefaultConstructorMarker) null);
            androidx.compose.ui.e eVarO2 = androidx.compose.foundation.layout.p2.o(i3.h(eVar4, 0.0f, 1, (Object) null), emptyGalleryDimensions.getHorizontalPadding(), emptyGalleryDimensions.getBodyVerticalPadding());
            if (accessibilityDescription != null) {
                mVarA.s(430976924);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                zChanged2 = mVarA.changed(accessibilityDescription);
                objN2 = mVarA.N();
                if (zChanged2) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l1
                        public final Object invoke(Object obj2) {
                            return PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$1$0(accessibilityDescription, (g3.g0) obj2);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.l1
                        public final Object invoke(Object obj2) {
                            return PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$1$0(accessibilityDescription, (g3.g0) obj2);
                        }
                    };
                    mVarA.G(objN2);
                }
                eVarF = g3.u.f(aVar2, false, (Function1) objN2, 1, (Object) null);
                mVarA.q();
            } else {
                mVarA.s(706642473);
                mVarA.q();
                eVarF = androidx.compose.ui.e.a;
            }
            androidx.compose.ui.e eVar8 = eVar4;
            mVar2 = mVarA;
            jg.k(eVar7, eVarO2.then(eVarF), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3Var2, mVar2, 0, 0, 262140);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar8;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.m1
                public final Object invoke(Object obj2, Object obj3) {
                    return PhotoPassEmptyGalleryContentKt.EmptyGalleryBodyItemRow$lambda$2(emptyGalleryBodyItem, emptyGalleryDimensions, function2, eVar3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyGalleryBodyItemRow$lambda$0$0$0$0(Function2 function2, EmptyGalleryLink emptyGalleryLink, j3.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "it");
        function2.invoke(emptyGalleryLink.getNavigationType(), emptyGalleryLink.getNavigateTo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyGalleryBodyItemRow$lambda$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyGalleryBodyItemRow$lambda$2(EmptyGalleryBodyItem emptyGalleryBodyItem, EmptyGalleryDimensions emptyGalleryDimensions, Function2 function2, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        EmptyGalleryBodyItemRow(emptyGalleryBodyItem, emptyGalleryDimensions, function2, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0110  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x021e A[LOOP:0: B:79:0x0218->B:81:0x021e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x02af  */
    /* JADX WARN: Code duplicated, block: B:86:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void PhotoPassEmptyGalleryContent(@NotNull final EmptyGalleryContentState emptyGalleryContentState, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @NotNull final Function2<? super NavigationType, ? super String, Unit> function2, @NotNull final Function0<Unit> function3, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        EmptyGalleryDimensions emptyGalleryDimensions;
        int i4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i5;
        final String headerAccessibility;
        boolean zChanged;
        Object objN;
        Object obj;
        Iterator<T> it;
        Function2<? super NavigationType, ? super String, Unit> function4 = function2;
        Intrinsics.checkNotNullParameter(emptyGalleryContentState, "state");
        Intrinsics.checkNotNullParameter(function0, "onLinkPhotosClick");
        Intrinsics.checkNotNullParameter(function1, "onVisitSupportClick");
        Intrinsics.checkNotNullParameter(function4, "onBodyLinkClick");
        Intrinsics.checkNotNullParameter(function3, "onBuyPhotosClick");
        n1.m mVarA2 = mVar.A(446773117);
        if ((i & 6) == 0) {
            i3 = (mVarA2.P(emptyGalleryContentState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.P(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA2.P(function4) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA2.P(function3) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 == 0) {
            if ((196608 & i) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 131072 : 65536;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(446773117, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassEmptyGalleryContent (PhotoPassEmptyGalleryContent.kt:75)");
                }
                emptyGalleryDimensions = emptyGalleryDimensions(mVarA2, 0);
                b2.e.b bVarG = b2.e.a.g();
                i4 = i3;
                androidx.compose.ui.e eVarA = i3.A(i3.h(eVar3, 0.0f, 1, (Object) null), (b2.e.c) null, false, 3, (Object) null);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG, mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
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
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                l2.d dVarC = e3.d.c(R.drawable.ic_media, mVarA2, 0);
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                i5 = 0;
                androidx.compose.foundation.d1.c(dVarC, (String) null, i3.r(androidx.compose.foundation.layout.p2.r(aVar2, 0.0f, emptyGalleryDimensions.getIconTopMargin(), 0.0f, 0.0f, 13, (Object) null), emptyGalleryDimensions.getIconSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 120);
                headerAccessibility = emptyGalleryContentState.getHeaderAccessibility();
                PhotoPassGlueTextSource.FromString fromString = new PhotoPassGlueTextSource.FromString(emptyGalleryContentState.getHeaderText());
                long jM460getEmptyGalleryHeaderText0d7_KjU = PhotoPassGalleryColors.INSTANCE.m460getEmptyGalleryHeaderText0d7_KjU();
                long headerTextSize = emptyGalleryDimensions.getHeaderTextSize();
                n3.e0 e0VarA = n3.e0.b.a();
                int iA = u3.j.b.a();
                androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(aVar2, emptyGalleryDimensions.getHorizontalPadding(), emptyGalleryDimensions.getHeaderVerticalPadding());
                zChanged = mVarA2.changed(headerAccessibility);
                objN = mVarA2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g1
                        public final Object invoke(Object obj2) {
                            return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent$lambda$0$0$0(headerAccessibility, (g3.g0) obj2);
                        }
                    };
                    mVarA2.G(objN);
                }
                obj = null;
                PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(g3.u.f(eVarO, false, (Function1) objN, 1, (Object) null), fromString, jM460getEmptyGalleryHeaderText0d7_KjU, headerTextSize, e0VarA, u3.j.h(iA), 0L, 0, 0, null, mVarA2, 24960, 960);
                mVarA2 = mVarA2;
                mVarA2.s(607861357);
                it = emptyGalleryContentState.getBodyItems().iterator();
                while (it.hasNext()) {
                    n1.m mVar2 = mVarA2;
                    EmptyGalleryBodyItemRow((EmptyGalleryBodyItem) it.next(), emptyGalleryDimensions, function4, null, mVar2, (i4 >> 3) & 896, 8);
                    function4 = function2;
                    i5 = i5;
                    obj = obj;
                    mVarA2 = mVar2;
                    eVar3 = eVar3;
                }
                androidx.compose.ui.e eVar4 = eVar3;
                int i7 = i5;
                mVarA2.q();
                androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                l3.a(i3.i(aVar3, emptyGalleryDimensions.getMissingPhotosBannerTopMargin()), mVarA2, i7);
                PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner(emptyGalleryContentState.getMissingPhotosBannerState(), function0, function1, androidx.compose.foundation.layout.p2.p(aVar3, PhotoPassMissingPhotosBannerDefaults.INSTANCE.m361getOUTER_MARGIN_HORIZONTALD9Ej5fM(), 0.0f, 2, obj), mVarA2, (i4 & 112) | 3072 | (i4 & 896), 0);
                PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner(androidx.compose.foundation.layout.p2.q(aVar3, emptyGalleryDimensions.getPurchaseBannerMarginHorizontal(), emptyGalleryDimensions.getPurchaseBannerMarginTop(), emptyGalleryDimensions.getPurchaseBannerMarginHorizontal(), emptyGalleryDimensions.getPurchaseBannerMarginBottom()), emptyGalleryContentState.getBuyPhotosHeader(), emptyGalleryContentState.getBuyPhotosDescription(), function3, mVarA2, (i4 >> 3) & 7168, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar4;
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar5 = eVar2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.h1
                    public final Object invoke(Object obj2, Object obj3) {
                        return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent$lambda$1(emptyGalleryContentState, function0, function1, function2, function3, eVar5, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        eVar2 = eVar;
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i6 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(446773117, i3, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassEmptyGalleryContent (PhotoPassEmptyGalleryContent.kt:75)");
            }
            emptyGalleryDimensions = emptyGalleryDimensions(mVarA2, 0);
            b2.e.b bVarG2 = b2.e.a.g();
            i4 = i3;
            androidx.compose.ui.e eVarA2 = i3.A(i3.h(eVar3, 0.0f, 1, (Object) null), (b2.e.c) null, false, 3, (Object) null);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), bVarG2, mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA2);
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
            z4.b(mVarA, d0VarA2, aVar4.e());
            z4.b(mVarA, i0VarF2, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            l2.d dVarC2 = e3.d.c(R.drawable.ic_media, mVarA2, 0);
            androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
            i5 = 0;
            androidx.compose.foundation.d1.c(dVarC2, (String) null, i3.r(androidx.compose.foundation.layout.p2.r(aVar5, 0.0f, emptyGalleryDimensions.getIconTopMargin(), 0.0f, 0.0f, 13, (Object) null), emptyGalleryDimensions.getIconSize()), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA2, 48, 120);
            headerAccessibility = emptyGalleryContentState.getHeaderAccessibility();
            PhotoPassGlueTextSource.FromString fromString2 = new PhotoPassGlueTextSource.FromString(emptyGalleryContentState.getHeaderText());
            long jM460getEmptyGalleryHeaderText0d7_KjU2 = PhotoPassGalleryColors.INSTANCE.m460getEmptyGalleryHeaderText0d7_KjU();
            long headerTextSize2 = emptyGalleryDimensions.getHeaderTextSize();
            n3.e0 e0VarA2 = n3.e0.b.a();
            int iA2 = u3.j.b.a();
            androidx.compose.ui.e eVarO2 = androidx.compose.foundation.layout.p2.o(aVar5, emptyGalleryDimensions.getHorizontalPadding(), emptyGalleryDimensions.getHeaderVerticalPadding());
            zChanged = mVarA2.changed(headerAccessibility);
            objN = mVarA2.N();
            if (zChanged) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g1
                    public final Object invoke(Object obj2) {
                        return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent$lambda$0$0$0(headerAccessibility, (g3.g0) obj2);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.g1
                    public final Object invoke(Object obj2) {
                        return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent$lambda$0$0$0(headerAccessibility, (g3.g0) obj2);
                    }
                };
                mVarA2.G(objN);
            }
            obj = null;
            PhotoPassGlueTextKt.m412PhotoPassGlueTextjsLyaag(g3.u.f(eVarO2, false, (Function1) objN, 1, (Object) null), fromString2, jM460getEmptyGalleryHeaderText0d7_KjU2, headerTextSize2, e0VarA2, u3.j.h(iA2), 0L, 0, 0, null, mVarA2, 24960, 960);
            mVarA2 = mVarA2;
            mVarA2.s(607861357);
            it = emptyGalleryContentState.getBodyItems().iterator();
            while (it.hasNext()) {
                n1.m mVar3 = mVarA2;
                EmptyGalleryBodyItemRow((EmptyGalleryBodyItem) it.next(), emptyGalleryDimensions, function4, null, mVar3, (i4 >> 3) & 896, 8);
                function4 = function2;
                i5 = i5;
                obj = obj;
                mVarA2 = mVar3;
                eVar3 = eVar3;
            }
            androidx.compose.ui.e eVar6 = eVar3;
            int i8 = i5;
            mVarA2.q();
            androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
            l3.a(i3.i(aVar6, emptyGalleryDimensions.getMissingPhotosBannerTopMargin()), mVarA2, i8);
            PhotoPassMissingPhotosBannerKt.PhotoPassMissingPhotosBanner(emptyGalleryContentState.getMissingPhotosBannerState(), function0, function1, androidx.compose.foundation.layout.p2.p(aVar6, PhotoPassMissingPhotosBannerDefaults.INSTANCE.m361getOUTER_MARGIN_HORIZONTALD9Ej5fM(), 0.0f, 2, obj), mVarA2, (i4 & 112) | 3072 | (i4 & 896), 0);
            PhotoPassPurchaseBannerKt.PhotoPassPurchaseBanner(androidx.compose.foundation.layout.p2.q(aVar6, emptyGalleryDimensions.getPurchaseBannerMarginHorizontal(), emptyGalleryDimensions.getPurchaseBannerMarginTop(), emptyGalleryDimensions.getPurchaseBannerMarginHorizontal(), emptyGalleryDimensions.getPurchaseBannerMarginBottom()), emptyGalleryContentState.getBuyPhotosHeader(), emptyGalleryContentState.getBuyPhotosDescription(), function3, mVarA2, (i4 >> 3) & 7168, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar6;
        } else {
            mVarA2.n();
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar7 = eVar2;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.h1
                public final Object invoke(Object obj2, Object obj3) {
                    return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContent$lambda$1(emptyGalleryContentState, function0, function1, function2, function3, eVar7, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEmptyGalleryContent$lambda$0$0$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        if (str != null) {
            g3.d0.f0(g0Var, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEmptyGalleryContent$lambda$1(EmptyGalleryContentState emptyGalleryContentState, Function0 function0, Function0 function1, Function2 function2, Function0 function3, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        PhotoPassEmptyGalleryContent(emptyGalleryContentState, function0, function1, function2, function3, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PhotoPassEmptyGalleryContentDlrPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1006738909);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1006738909, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassEmptyGalleryContentDlrPreview (PhotoPassEmptyGalleryContent.kt:314)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassEmptyGalleryContentKt.INSTANCE.getLambda$1066397064$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.n1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContentDlrPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEmptyGalleryContentDlrPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassEmptyGalleryContentDlrPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassEmptyGalleryContentNoBodyPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1203382406);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1203382406, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassEmptyGalleryContentNoBodyPreview (PhotoPassEmptyGalleryContent.kt:344)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassEmptyGalleryContentKt.INSTANCE.getLambda$363017467$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.i1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContentNoBodyPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEmptyGalleryContentNoBodyPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassEmptyGalleryContentNoBodyPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void PhotoPassEmptyGalleryContentWdwPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-692315267);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-692315267, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.PhotoPassEmptyGalleryContentWdwPreview (PhotoPassEmptyGalleryContent.kt:270)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, ComposableSingletons$PhotoPassEmptyGalleryContentKt.INSTANCE.m309getLambda$632657112$photopass_release(), mVarA, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.ui.composables.j1
                public final Object invoke(Object obj, Object obj2) {
                    return PhotoPassEmptyGalleryContentKt.PhotoPassEmptyGalleryContentWdwPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PhotoPassEmptyGalleryContentWdwPreview$lambda$0(int i, n1.m mVar, int i2) {
        PhotoPassEmptyGalleryContentWdwPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final EmptyGalleryDimensions emptyGalleryDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-969761170, i, -1, "com.disney.wdpro.photopasslib.gallery.ui.composables.emptyGalleryDimensions (PhotoPassEmptyGalleryContent.kt:262)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new EmptyGalleryPortraitDimensions();
            mVar.G(objN);
        }
        EmptyGalleryPortraitDimensions emptyGalleryPortraitDimensions = (EmptyGalleryPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return emptyGalleryPortraitDimensions;
    }
}
