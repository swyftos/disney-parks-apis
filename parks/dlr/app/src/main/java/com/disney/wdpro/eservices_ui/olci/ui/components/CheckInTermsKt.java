package com.disney.wdpro.eservices_ui.olci.ui.components;

import android.text.Spanned;
import android.text.style.URLSpan;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.gf;
import i1.jg;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\u001a9\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u000f\u0010\u0011\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"", "title", "text", "link", "Lkotlin/Function0;", "", "onClickLink", "CheckInTerms", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "htmlText", "", "showDivider", "HtmlText", "(Ljava/lang/String;Ljava/lang/String;ZLn1/m;II)V", "HtmlTextPreview", "(Ln1/m;I)V", "HtmlTextNoTitlePreview", "CheckInTermsPreview", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInTerms.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInTerms.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTermsKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,198:1\n87#2:199\n84#2,9:200\n94#2:253\n87#2:258\n84#2,9:259\n94#2:300\n80#3,6:209\n87#3,3:224\n90#3,2:233\n94#3:252\n80#3,6:268\n87#3,3:283\n90#3,2:292\n94#3:299\n391#4,9:215\n400#4:235\n401#4,2:250\n391#4,9:274\n400#4:294\n401#4,2:297\n4360#5,6:227\n4360#5,6:286\n1574#6:236\n1394#6,6:237\n1508#6,6:243\n1574#6:254\n113#7:249\n113#7:257\n113#7:295\n113#7:296\n13805#8,2:255\n*S KotlinDebug\n*F\n+ 1 CheckInTerms.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTermsKt\n*L\n42#1:199\n42#1:200,9\n42#1:253\n135#1:258\n135#1:259,9\n135#1:300\n42#1:209,6\n42#1:224,3\n42#1:233,2\n42#1:252\n135#1:268,6\n135#1:283,3\n135#1:292,2\n135#1:299\n42#1:215,9\n42#1:235\n42#1:250,2\n135#1:274,9\n135#1:294\n135#1:297,2\n42#1:227,6\n135#1:286,6\n56#1:236\n57#1:237,6\n68#1:243,6\n103#1:254\n91#1:249\n135#1:257\n139#1:295\n148#1:296\n108#1:255,2\n*E\n"})
public final class CheckInTermsKt {
    public static final void CheckInTerms(@Nullable String str, @NotNull final String str2, @NotNull final String str3, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i, final int i2) {
        String str4;
        int i3;
        n1.m mVar2;
        final String str5;
        DefaultConstructorMarker defaultConstructorMarker;
        String str6;
        n1.m mVar3;
        Intrinsics.checkNotNullParameter(str2, "text");
        Intrinsics.checkNotNullParameter(str3, "link");
        Intrinsics.checkNotNullParameter(function0, "onClickLink");
        n1.m mVarA = mVar.A(184461363);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            str4 = str;
        } else if ((i & 6) == 0) {
            str4 = str;
            i3 = (mVarA.changed(str4) ? 4 : 2) | i;
        } else {
            str4 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function0) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                str4 = null;
            }
            if (n1.w.P()) {
                n1.w.Y(184461363, i3, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTerms (CheckInTerms.kt:40)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH = androidx.compose.foundation.layout.i3.h(aVar, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarH);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = n1.z4.a(mVarA);
            n1.z4.b(mVarA2, d0VarA, aVar2.e());
            n1.z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (str4 == null) {
                mVarA.s(394020148);
                mVarA.q();
                mVar3 = mVarA;
                str6 = str4;
                defaultConstructorMarker = null;
            } else {
                mVarA.s(394020149);
                j3.g3 g3VarC = j3.g3.c(TypeKt.getVistaTypography().q(), 0L, 0L, n3.e0.b.g(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null);
                long jA = e3.a.a(R.color.vista_on_surface, mVarA, 0);
                String str7 = str4;
                defaultConstructorMarker = null;
                jg.j(str7, (androidx.compose.ui.e) null, jA, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarC, mVarA, 0, 0, 131066);
                str6 = str7;
                mVar3 = mVarA;
                mVar3.q();
            }
            mVar3.s(1813836837);
            j3.e.b bVar = new j3.e.b(0, 1, defaultConstructorMarker);
            long jA2 = e3.a.a(R.color.vista_on_surface_variant, mVar3, (int) r11);
            n3.e0.a aVar3 = n3.e0.b;
            int iW = bVar.w(new j3.p2(jA2, TypeKt.getVistaTypography().e().l(), aVar3.l(), (n3.z) null, (n3.a0) null, TypeKt.getTwdc(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 65496, (DefaultConstructorMarker) null));
            try {
                j3.e.c cVar = j3.e.e;
                bVar.l(j3.o.d(cVar, str2, (j3.c3) null, (j3.q) null, 6, (Object) null));
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                int iT = bVar.t(new j3.p.a("tag", new j3.c3(new j3.p2(e3.a.a(R.color.vista_primary, mVar3, 0), TypeKt.getVistaTypography().e().l(), aVar3.m(), (n3.z) null, (n3.a0) null, TypeKt.getVistaTypography().e().j(), (String) null, TypeKt.getVistaTypography().c().q(), (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 65368, (DefaultConstructorMarker) null), (j3.p2) null, (j3.p2) null, (j3.p2) null, 14, (DefaultConstructorMarker) null), new j3.q() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsKt$CheckInTerms$1$2$2
                    public void onClick(j3.p link) {
                        Intrinsics.checkNotNullParameter(link, "link");
                        function0.invoke();
                    }
                }));
                try {
                    bVar.n(" " + j3.o.d(cVar, str3, (j3.c3) null, (j3.q) null, 6, (Object) null));
                    bVar.s(iT);
                    mVar2 = mVar3;
                    j3.e eVarX = bVar.x();
                    mVar2.q();
                    p0.i0.p(eVarX, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(8), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), new j3.g3(0L, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, TypeKt.getVistaTypography().e().s(), (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null), (Function1) null, 0, false, 0, 0, (Map) null, (androidx.compose.ui.graphics.l0) null, (p0.i3) null, mVar2, 48, 0, 2040);
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    str5 = str6;
                } catch (Throwable th) {
                    bVar.s(iT);
                    throw th;
                }
            } catch (Throwable th2) {
                bVar.s(iW);
                throw th2;
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            str5 = str4;
        }
        n1.w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.CheckInTerms$lambda$1(str5, str2, str3, function0, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTerms$lambda$1(String str, String str2, String str3, Function0 function0, int i, int i2, n1.m mVar, int i3) {
        CheckInTerms(str, str2, str3, function0, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void CheckInTermsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1764143672);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1764143672, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTermsPreview (CheckInTerms.kt:185)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTermsKt.INSTANCE.getLambda$1400804497$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z3
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.CheckInTermsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTermsPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInTermsPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[LOOP:0: B:41:0x00ab->B:42:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0142  */
    /* JADX WARN: Code duplicated, block: B:47:0x0147  */
    /* JADX WARN: Code duplicated, block: B:50:0x0151  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void HtmlText(@NotNull final String str, @NotNull final String str2, boolean z, @Nullable n1.m mVar, final int i, final int i2) {
        boolean z2;
        boolean z3;
        final boolean z4;
        n1.w3 w3VarC;
        final boolean z5;
        j3.e.b bVar;
        Spanned spannedA;
        URLSpan[] uRLSpanArr;
        int i3;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "htmlText");
        n1.m mVarA = mVar.A(1389896074);
        int i4 = (i & 6) == 0 ? (mVarA.changed(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= mVarA.changed(str2) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i4 |= mVarA.t(z2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i4 & 1)) {
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (n1.w.P()) {
                    n1.w.Y(1389896074, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.HtmlText (CheckInTerms.kt:101)");
                }
                mVarA.s(-44697354);
                bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                spannedA = v4.b.a(str2, 0);
                Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
                bVar.n(spannedA.toString());
                uRLSpanArr = (URLSpan[]) spannedA.getSpans(0, spannedA.length(), URLSpan.class);
                mVarA.s(-44689858);
                Intrinsics.checkNotNull(uRLSpanArr);
                for (URLSpan uRLSpan : uRLSpanArr) {
                    int spanStart = spannedA.getSpanStart(uRLSpan);
                    int spanEnd = spannedA.getSpanEnd(uRLSpan);
                    bVar.f(new j3.p2(e3.a.a(R.color.vista_primary, mVarA, 0), 0L, n3.e0.b.n(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, u3.k.b.d(), (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 61434, (DefaultConstructorMarker) null), spanStart, spanEnd);
                    String url = uRLSpan.getURL();
                    Intrinsics.checkNotNullExpressionValue(url, "getURL(...)");
                    bVar.c(new j3.p.b(url, (j3.c3) null, (j3.q) null, 6, (DefaultConstructorMarker) null), spanStart, spanEnd);
                }
                mVarA.q();
                final j3.e eVarX = bVar.x();
                mVarA.q();
                boolean z6 = z5;
                gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-696448603, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsKt.HtmlText$lambda$1(z5, str, eVarX, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, 12582912, 127);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z6;
            } else {
                mVarA.n();
                z4 = z2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b4
                    public final Object invoke(Object obj, Object obj2) {
                        return CheckInTermsKt.HtmlText$lambda$2(str, str2, z4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i4 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i4 & 1)) {
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (n1.w.P()) {
                n1.w.Y(1389896074, i4, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.HtmlText (CheckInTerms.kt:101)");
            }
            mVarA.s(-44697354);
            bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            spannedA = v4.b.a(str2, 0);
            Intrinsics.checkNotNullExpressionValue(spannedA, "fromHtml(...)");
            bVar.n(spannedA.toString());
            uRLSpanArr = (URLSpan[]) spannedA.getSpans(0, spannedA.length(), URLSpan.class);
            mVarA.s(-44689858);
            Intrinsics.checkNotNull(uRLSpanArr);
            while (i3 < r7) {
                int spanStart2 = spannedA.getSpanStart(uRLSpan);
                int spanEnd2 = spannedA.getSpanEnd(uRLSpan);
                bVar.f(new j3.p2(e3.a.a(R.color.vista_primary, mVarA, 0), 0L, n3.e0.b.n(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, u3.k.b.d(), (androidx.compose.ui.graphics.v1) null, (j3.m0) null, (j2.g) null, 61434, (DefaultConstructorMarker) null), spanStart2, spanEnd2);
                String url2 = uRLSpan.getURL();
                Intrinsics.checkNotNullExpressionValue(url2, "getURL(...)");
                bVar.c(new j3.p.b(url2, (j3.c3) null, (j3.q) null, 6, (DefaultConstructorMarker) null), spanStart2, spanEnd2);
            }
            mVarA.q();
            final j3.e eVarX2 = bVar.x();
            mVarA.q();
            boolean z7 = z5;
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(-696448603, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.HtmlText$lambda$1(z5, str, eVarX2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z7;
        } else {
            mVarA.n();
            z4 = z2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.HtmlText$lambda$2(str, str2, z4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlText$lambda$1(boolean z, String str, j3.e eVar, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-696448603, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.HtmlText.<anonymous> (CheckInTerms.kt:129)");
            }
            if (z) {
                mVar2.s(1086705106);
                i1.f6.c(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, ResortKeyFragment.ALPHA_INVISIBLE, 1, (Object) null), ResortKeyFragment.ALPHA_INVISIBLE, 0L, mVar2, 6, 6);
            } else {
                mVar2.s(1082020541);
            }
            mVar2.q();
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarR = androidx.compose.foundation.layout.p2.r(aVar, x3.h.h(f), x3.h.h(20), x3.h.h(f), ResortKeyFragment.ALPHA_INVISIBLE, 8, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarR);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = n1.z4.a(mVar2);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            if (str.length() > 0) {
                mVar2.s(1117210584);
                jg.j(str, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), 7, (Object) null), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(TypeKt.getVistaTypography().s(), e3.a.a(R.color.vista_outline_text_field_label, mVar2, 0), 0L, n3.e0.b.o(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777210, (Object) null), mVar, 48, 0, 131068);
                mVar2 = mVar;
            } else {
                mVar2.s(1112287443);
            }
            mVar2.q();
            jg.k(eVar, androidx.compose.foundation.layout.p2.r(aVar, ResortKeyFragment.ALPHA_INVISIBLE, x3.h.h(4), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 13, (Object) null), 0L, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new j3.g3(e3.a.a(R.color.vista_outline_text_field_label, mVar2, 0), TypeKt.getVistaTypography().g().l(), n3.e0.b.l(), (n3.z) null, (n3.a0) null, TypeKt.getTwdc(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777176, (DefaultConstructorMarker) null), mVar, 48, 0, 262140);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlText$lambda$2(String str, String str2, boolean z, int i, int i2, n1.m mVar, int i3) {
        HtmlText(str, str2, z, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void HtmlTextNoTitlePreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-85158785);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-85158785, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.HtmlTextNoTitlePreview (CheckInTerms.kt:173)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTermsKt.INSTANCE.m320getLambda$531305194$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.HtmlTextNoTitlePreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlTextNoTitlePreview$lambda$0(int i, n1.m mVar, int i2) {
        HtmlTextNoTitlePreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void HtmlTextPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-409374006);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-409374006, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.HtmlTextPreview (CheckInTerms.kt:161)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTermsKt.INSTANCE.getLambda$1434158611$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTermsKt.HtmlTextPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HtmlTextPreview$lambda$0(int i, n1.m mVar, int i2) {
        HtmlTextPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
