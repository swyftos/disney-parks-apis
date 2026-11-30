package org.jsoup.parser;

import com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler.AjaxInterceptJavascriptInterface;
import io.flutter.Build;
import io.heap.core.common.proto.TrackProtos$Message;
import java.util.ArrayList;
import org.apache.tika.metadata.ClimateForcast;
import org.apache.tika.metadata.Font;
import org.apache.tika.metadata.Office;
import org.apache.tika.metadata.XMP;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c AfterAfterBody;
    public static final c AfterAfterFrameset;
    public static final c AfterBody;
    public static final c AfterFrameset;
    public static final c AfterHead;
    public static final c BeforeHead;
    public static final c BeforeHtml;
    public static final c ForeignContent;
    public static final c InBody;
    public static final c InCaption;
    public static final c InCell;
    public static final c InColumnGroup;
    public static final c InFrameset;
    public static final c InHead;
    public static final c InHeadNoscript;
    public static final c InRow;
    public static final c InSelect;
    public static final c InSelectInTable;
    public static final c InTable;
    public static final c InTableBody;
    public static final c InTableText;
    public static final c Initial;
    public static final c Text;
    private static final String nullString;

    final enum k extends c {
        k(String str, int i) {
            super(str, i, null);
        }

        @Override // org.jsoup.parser.c
        boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
            if (c.isWhitespace(iVar)) {
                return true;
            }
            if (iVar.h()) {
                bVar.Q(iVar.b());
            } else {
                if (!iVar.i()) {
                    bVar.D0(c.BeforeHtml);
                    return bVar.g(iVar);
                }
                org.jsoup.parser.i.e eVarC = iVar.c();
                org.jsoup.nodes.g gVar = new org.jsoup.nodes.g(bVar.h.c(eVarC.p()), eVarC.r(), eVarC.s());
                gVar.d0(eVarC.q());
                bVar.y().c0(gVar);
                if (eVarC.t()) {
                    bVar.y().W0(org.jsoup.nodes.f.b.quirks);
                }
                bVar.D0(c.BeforeHtml);
            }
            return true;
        }
    }

    static /* synthetic */ class p {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[org.jsoup.parser.i.j.values().length];
            a = iArr;
            try {
                iArr[org.jsoup.parser.i.j.Comment.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[org.jsoup.parser.i.j.Doctype.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[org.jsoup.parser.i.j.StartTag.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[org.jsoup.parser.i.j.EndTag.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[org.jsoup.parser.i.j.Character.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[org.jsoup.parser.i.j.EOF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static final class y {
        static final String[] a = {"base", "basefont", "bgsound", ExternalParsersConfigReaderMetKeys.COMMAND_TAG, "link"};
        static final String[] b = {"noframes", "style"};
        static final String[] c = {"body", "br", "html"};
        static final String[] d = {"body", "html"};
        static final String[] e = {"body", "br", AjaxInterceptJavascriptInterface.HEAD, "html"};
        static final String[] f = {"basefont", "bgsound", "link", Office.PREFIX_DOC_META, "noframes", "style"};
        static final String[] g = {"base", "basefont", "bgsound", ExternalParsersConfigReaderMetKeys.COMMAND_TAG, "link", Office.PREFIX_DOC_META, "noframes", "script", "style", "title"};
        static final String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
        static final String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
        static final String[] j = {"address", "div", "p"};
        static final String[] k = {"dd", "dt"};
        static final String[] l = {"b", "big", "code", "em", Font.PREFIX_FONT_META, "i", "s", "small", "strike", "strong", "tt", "u"};
        static final String[] m = {"applet", "marquee", "object"};
        static final String[] n = {"area", "br", "embed", "img", "keygen", "wbr"};
        static final String[] o = {"param", ClimateForcast.SOURCE, "track"};
        static final String[] p = {"action", "name", "prompt"};
        static final String[] q = {"caption", "col", "colgroup", "frame", AjaxInterceptJavascriptInterface.HEAD, "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] r = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
        static final String[] s = {"a", "b", "big", "code", "em", Font.PREFIX_FONT_META, "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
        static final String[] t = {"table", "tbody", "tfoot", "thead", "tr"};
        static final String[] u = {"tbody", "tfoot", "thead"};
        static final String[] v = {"td", "th", "tr"};
        static final String[] w = {"script", "style"};
        static final String[] x = {"td", "th"};
        static final String[] y = {"body", "caption", "col", "colgroup", "html"};
        static final String[] z = {"table", "tbody", "tfoot", "thead", "tr"};
        static final String[] A = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] B = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] C = {"table", "tbody", "tfoot", "thead", "tr"};
        static final String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
        static final String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
        static final String[] F = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
        static final String[] G = {"body", "caption", "col", "colgroup", "html", "td", "th"};
        static final String[] H = {"input", "keygen", "textarea"};
        static final String[] I = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
        static final String[] J = {"tbody", "tfoot", "thead"};
        static final String[] K = {AjaxInterceptJavascriptInterface.HEAD, "noscript"};
        static final String[] L = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
    }

    static {
        k kVar = new k("Initial", 0);
        Initial = kVar;
        c cVar = new c("BeforeHtml", 1) { // from class: org.jsoup.parser.c.q
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                bVar.X("html");
                bVar.D0(c.BeforeHead);
                return bVar.g(iVar);
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.i()) {
                    bVar.r(this);
                    return false;
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.l() && iVar.e().D().equals("html")) {
                    bVar.N(iVar.e());
                    bVar.D0(c.BeforeHead);
                    return true;
                }
                if ((!iVar.k() || !aq0.b.d(iVar.d().D(), y.e)) && iVar.k()) {
                    bVar.r(this);
                    return false;
                }
                return anythingElse(iVar, bVar);
            }
        };
        BeforeHtml = cVar;
        c cVar2 = new c("BeforeHead", 2) { // from class: org.jsoup.parser.c.r
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i()) {
                    bVar.r(this);
                    return false;
                }
                if (iVar.l() && iVar.e().D().equals("html")) {
                    return c.InBody.process(iVar, bVar);
                }
                if (iVar.l() && iVar.e().D().equals(AjaxInterceptJavascriptInterface.HEAD)) {
                    bVar.B0(bVar.N(iVar.e()));
                    bVar.D0(c.InHead);
                    return true;
                }
                if (iVar.k() && aq0.b.d(iVar.d().D(), y.e)) {
                    bVar.i(AjaxInterceptJavascriptInterface.HEAD);
                    return bVar.g(iVar);
                }
                if (iVar.k()) {
                    bVar.r(this);
                    return false;
                }
                bVar.i(AjaxInterceptJavascriptInterface.HEAD);
                return bVar.g(iVar);
            }
        };
        BeforeHead = cVar2;
        c cVar3 = new c("InHead", 3) { // from class: org.jsoup.parser.c.s
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.m mVar) {
                mVar.h(AjaxInterceptJavascriptInterface.HEAD);
                return mVar.g(iVar);
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                int i2 = p.a[iVar.a.ordinal()];
                if (i2 == 1) {
                    bVar.Q(iVar.b());
                } else {
                    if (i2 == 2) {
                        bVar.r(this);
                        return false;
                    }
                    if (i2 == 3) {
                        org.jsoup.parser.i.h hVarE = iVar.e();
                        String strD = hVarE.D();
                        if (strD.equals("html")) {
                            return c.InBody.process(iVar, bVar);
                        }
                        if (aq0.b.d(strD, y.a)) {
                            org.jsoup.nodes.h hVarR = bVar.R(hVarE);
                            if (strD.equals("base") && hVarR.s("href")) {
                                bVar.g0(hVarR);
                            }
                        } else if (strD.equals(Office.PREFIX_DOC_META)) {
                            bVar.R(hVarE);
                        } else if (strD.equals("title")) {
                            c.handleRcData(hVarE, bVar);
                        } else if (aq0.b.d(strD, y.b)) {
                            c.handleRawtext(hVarE, bVar);
                        } else if (strD.equals("noscript")) {
                            bVar.N(hVarE);
                            bVar.D0(c.InHeadNoscript);
                        } else {
                            if (!strD.equals("script")) {
                                if (!strD.equals(AjaxInterceptJavascriptInterface.HEAD)) {
                                    return anythingElse(iVar, bVar);
                                }
                                bVar.r(this);
                                return false;
                            }
                            bVar.c.v(org.jsoup.parser.l.ScriptData);
                            bVar.f0();
                            bVar.D0(c.Text);
                            bVar.N(hVarE);
                        }
                    } else {
                        if (i2 != 4) {
                            return anythingElse(iVar, bVar);
                        }
                        String strD2 = iVar.d().D();
                        if (!strD2.equals(AjaxInterceptJavascriptInterface.HEAD)) {
                            if (aq0.b.d(strD2, y.c)) {
                                return anythingElse(iVar, bVar);
                            }
                            bVar.r(this);
                            return false;
                        }
                        bVar.k0();
                        bVar.D0(c.AfterHead);
                    }
                }
                return true;
            }
        };
        InHead = cVar3;
        c cVar4 = new c("InHeadNoscript", 4) { // from class: org.jsoup.parser.c.t
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                bVar.r(this);
                bVar.P(new org.jsoup.parser.i.c().p(iVar.toString()));
                return true;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.i()) {
                    bVar.r(this);
                    return true;
                }
                if (iVar.l() && iVar.e().D().equals("html")) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (iVar.k() && iVar.d().D().equals("noscript")) {
                    bVar.k0();
                    bVar.D0(c.InHead);
                    return true;
                }
                if (c.isWhitespace(iVar) || iVar.h() || (iVar.l() && aq0.b.d(iVar.e().D(), y.f))) {
                    return bVar.o0(iVar, c.InHead);
                }
                if (iVar.k() && iVar.d().D().equals("br")) {
                    return anythingElse(iVar, bVar);
                }
                if ((!iVar.l() || !aq0.b.d(iVar.e().D(), y.K)) && !iVar.k()) {
                    return anythingElse(iVar, bVar);
                }
                bVar.r(this);
                return false;
            }
        };
        InHeadNoscript = cVar4;
        c cVar5 = new c("AfterHead", 5) { // from class: org.jsoup.parser.c.u
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                bVar.i("body");
                bVar.s(true);
                return bVar.g(iVar);
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i()) {
                    bVar.r(this);
                    return true;
                }
                if (!iVar.l()) {
                    if (!iVar.k()) {
                        anythingElse(iVar, bVar);
                        return true;
                    }
                    if (aq0.b.d(iVar.d().D(), y.d)) {
                        anythingElse(iVar, bVar);
                        return true;
                    }
                    bVar.r(this);
                    return false;
                }
                org.jsoup.parser.i.h hVarE = iVar.e();
                String strD = hVarE.D();
                if (strD.equals("html")) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (strD.equals("body")) {
                    bVar.N(hVarE);
                    bVar.s(false);
                    bVar.D0(c.InBody);
                    return true;
                }
                if (strD.equals("frameset")) {
                    bVar.N(hVarE);
                    bVar.D0(c.InFrameset);
                    return true;
                }
                if (!aq0.b.d(strD, y.g)) {
                    if (strD.equals(AjaxInterceptJavascriptInterface.HEAD)) {
                        bVar.r(this);
                        return false;
                    }
                    anythingElse(iVar, bVar);
                    return true;
                }
                bVar.r(this);
                org.jsoup.nodes.h hVarB = bVar.B();
                bVar.p0(hVarB);
                bVar.o0(iVar, c.InHead);
                bVar.t0(hVarB);
                return true;
            }
        };
        AfterHead = cVar5;
        c cVar6 = new c("InBody", 6) { // from class: org.jsoup.parser.c.v
            {
                k kVar2 = null;
            }

            private boolean inBodyEndTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                org.jsoup.parser.i.g gVarD = iVar.d();
                String strD = gVarD.D();
                strD.getClass();
                switch (strD) {
                    case "p":
                        if (!bVar.E(strD)) {
                            bVar.r(this);
                            bVar.i(strD);
                            return bVar.g(gVarD);
                        }
                        bVar.v(strD);
                        if (!bVar.a().B0().equals(strD)) {
                            bVar.r(this);
                        }
                        bVar.m0(strD);
                        return true;
                    case "br":
                        bVar.r(this);
                        bVar.i("br");
                        return false;
                    case "dd":
                    case "dt":
                        if (!bVar.G(strD)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.v(strD);
                        if (!bVar.a().B0().equals(strD)) {
                            bVar.r(this);
                        }
                        bVar.m0(strD);
                        return true;
                    case "h1":
                    case "h2":
                    case "h3":
                    case "h4":
                    case "h5":
                    case "h6":
                        String[] strArr = y.i;
                        if (!bVar.I(strArr)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.v(strD);
                        if (!bVar.a().B0().equals(strD)) {
                            bVar.r(this);
                        }
                        bVar.n0(strArr);
                        return true;
                    case "li":
                        if (!bVar.F(strD)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.v(strD);
                        if (!bVar.a().B0().equals(strD)) {
                            bVar.r(this);
                        }
                        bVar.m0(strD);
                        return true;
                    case "body":
                        if (bVar.G("body")) {
                            bVar.D0(c.AfterBody);
                            return true;
                        }
                        bVar.r(this);
                        return false;
                    case "form":
                        org.jsoup.nodes.k kVarZ = bVar.z();
                        bVar.z0(null);
                        if (kVarZ == null || !bVar.G(strD)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.u();
                        if (!bVar.a().B0().equals(strD)) {
                            bVar.r(this);
                        }
                        bVar.t0(kVarZ);
                        return true;
                    case "html":
                        if (bVar.h("body")) {
                            return bVar.g(gVarD);
                        }
                        return true;
                    case "span":
                    case "sarcasm":
                        return anyOtherEndTag(iVar, bVar);
                    default:
                        if (aq0.b.d(strD, y.s)) {
                            return inBodyEndTagAdoption(iVar, bVar);
                        }
                        if (aq0.b.d(strD, y.r)) {
                            if (!bVar.G(strD)) {
                                bVar.r(this);
                                return false;
                            }
                            bVar.u();
                            if (!bVar.a().B0().equals(strD)) {
                                bVar.r(this);
                            }
                            bVar.m0(strD);
                        } else {
                            if (!aq0.b.d(strD, y.m)) {
                                return anyOtherEndTag(iVar, bVar);
                            }
                            if (!bVar.G("name")) {
                                if (!bVar.G(strD)) {
                                    bVar.r(this);
                                    return false;
                                }
                                bVar.u();
                                if (!bVar.a().B0().equals(strD)) {
                                    bVar.r(this);
                                }
                                bVar.m0(strD);
                                bVar.m();
                            }
                        }
                        return true;
                }
            }

            private boolean inBodyEndTagAdoption(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                String strD = iVar.d().D();
                ArrayList<org.jsoup.nodes.h> arrayListD = bVar.D();
                for (int i2 = 0; i2 < 8; i2++) {
                    org.jsoup.nodes.h hVarW = bVar.w(strD);
                    if (hVarW == null) {
                        return anyOtherEndTag(iVar, bVar);
                    }
                    if (!bVar.i0(hVarW)) {
                        bVar.r(this);
                        bVar.s0(hVarW);
                        return true;
                    }
                    if (!bVar.G(hVarW.B0())) {
                        bVar.r(this);
                        return false;
                    }
                    if (bVar.a() != hVarW) {
                        bVar.r(this);
                    }
                    int size = arrayListD.size();
                    org.jsoup.nodes.h hVar = null;
                    boolean z = false;
                    org.jsoup.nodes.h hVar2 = null;
                    for (int i3 = 0; i3 < size && i3 < 64; i3++) {
                        org.jsoup.nodes.h hVar3 = arrayListD.get(i3);
                        if (hVar3 != hVarW) {
                            if (z && bVar.d0(hVar3)) {
                                hVar = hVar3;
                                break;
                            }
                        } else {
                            hVar2 = arrayListD.get(i3 - 1);
                            z = true;
                        }
                    }
                    if (hVar == null) {
                        bVar.m0(hVarW.B0());
                        bVar.s0(hVarW);
                        return true;
                    }
                    org.jsoup.nodes.h hVarL = hVar;
                    org.jsoup.nodes.h hVar4 = hVarL;
                    for (int i4 = 0; i4 < 3; i4++) {
                        if (bVar.i0(hVarL)) {
                            hVarL = bVar.l(hVarL);
                        }
                        if (!bVar.b0(hVarL)) {
                            bVar.t0(hVarL);
                        } else {
                            if (hVarL == hVarW) {
                                break;
                            }
                            org.jsoup.nodes.h hVar5 = new org.jsoup.nodes.h(org.jsoup.parser.h.r(hVarL.x(), org.jsoup.parser.f.d), bVar.x());
                            bVar.v0(hVarL, hVar5);
                            bVar.x0(hVarL, hVar5);
                            if (hVar4.H() != null) {
                                hVar4.L();
                            }
                            hVar5.c0(hVar4);
                            hVarL = hVar5;
                            hVar4 = hVarL;
                        }
                    }
                    if (aq0.b.d(hVar2.B0(), y.t)) {
                        if (hVar4.H() != null) {
                            hVar4.L();
                        }
                        bVar.T(hVar4);
                    } else {
                        if (hVar4.H() != null) {
                            hVar4.L();
                        }
                        hVar2.c0(hVar4);
                    }
                    org.jsoup.nodes.h hVar6 = new org.jsoup.nodes.h(hVarW.N0(), bVar.x());
                    hVar6.e().g(hVarW.e());
                    for (org.jsoup.nodes.m mVar : (org.jsoup.nodes.m[]) hVar.l().toArray(new org.jsoup.nodes.m[0])) {
                        hVar6.c0(mVar);
                    }
                    hVar.c0(hVar6);
                    bVar.s0(hVarW);
                    bVar.t0(hVarW);
                    bVar.W(hVar, hVar6);
                }
                return true;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:278:0x04ef  */
            /* JADX WARN: Code duplicated, block: B:304:0x0575  */
            /* JADX WARN: Code duplicated, block: B:4:0x002f  */
            private boolean inBodyStartTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                byte b2;
                byte b3;
                org.jsoup.parser.i.h hVarE = iVar.e();
                String strD = hVarE.D();
                strD.getClass();
                switch (strD.hashCode()) {
                    case -1644953643:
                        if (strD.equals("frameset")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1377687758:
                        if (strD.equals("button")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1191214428:
                        if (strD.equals("iframe")) {
                            b2 = 2;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1010136971:
                        if (strD.equals("option")) {
                            b3 = 3;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1003243718:
                        if (strD.equals("textarea")) {
                            b3 = 4;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -906021636:
                        if (strD.equals("select")) {
                            b3 = 5;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -80773204:
                        if (strD.equals("optgroup")) {
                            b3 = 6;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 97:
                        if (strD.equals("a")) {
                            b3 = 7;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3200:
                        if (strD.equals("dd")) {
                            b3 = 8;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3216:
                        if (strD.equals("dt")) {
                            b3 = 9;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3273:
                        if (strD.equals("h1")) {
                            b3 = 10;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3274:
                        if (strD.equals("h2")) {
                            b3 = 11;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3275:
                        if (strD.equals("h3")) {
                            b3 = 12;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3276:
                        if (strD.equals("h4")) {
                            b3 = 13;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3277:
                        if (strD.equals("h5")) {
                            b3 = 14;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3278:
                        if (strD.equals("h6")) {
                            b3 = 15;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3338:
                        if (strD.equals("hr")) {
                            b3 = 16;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3453:
                        if (strD.equals("li")) {
                            b3 = 17;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3646:
                        if (strD.equals("rp")) {
                            b3 = 18;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3650:
                        if (strD.equals("rt")) {
                            b3 = 19;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 111267:
                        if (strD.equals("pre")) {
                            b3 = 20;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 114276:
                        if (strD.equals("svg")) {
                            b3 = 21;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 118811:
                        if (strD.equals(XMP.PREFIX)) {
                            b3 = 22;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3029410:
                        if (strD.equals("body")) {
                            b3 = 23;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3148996:
                        if (strD.equals("form")) {
                            b3 = 24;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3213227:
                        if (strD.equals("html")) {
                            b3 = 25;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3344136:
                        if (strD.equals("math")) {
                            b3 = 26;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3386833:
                        if (strD.equals("nobr")) {
                            b3 = 27;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 3536714:
                        if (strD.equals("span")) {
                            b3 = 28;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 100313435:
                        if (strD.equals("image")) {
                            b3 = 29;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 100358090:
                        if (strD.equals("input")) {
                            b3 = 30;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 110115790:
                        if (strD.equals("table")) {
                            b3 = 31;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 181975684:
                        if (strD.equals("listing")) {
                            b3 = 32;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1973234167:
                        if (strD.equals("plaintext")) {
                            b3 = 33;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 2091304424:
                        if (strD.equals("isindex")) {
                            b3 = 34;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 2115613112:
                        if (strD.equals("noembed")) {
                            b3 = 35;
                            b2 = b3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                switch (b2) {
                    case 0:
                        bVar.r(this);
                        ArrayList<org.jsoup.nodes.h> arrayListD = bVar.D();
                        if (arrayListD.size() == 1) {
                            return false;
                        }
                        if ((arrayListD.size() > 2 && !arrayListD.get(1).B0().equals("body")) || !bVar.t()) {
                            return false;
                        }
                        org.jsoup.nodes.h hVar = arrayListD.get(1);
                        if (hVar.H() != null) {
                            hVar.L();
                        }
                        while (arrayListD.size() > 1) {
                            arrayListD.remove(arrayListD.size() - 1);
                        }
                        bVar.N(hVarE);
                        bVar.D0(c.InFrameset);
                        return true;
                    case 1:
                        if (bVar.E("button")) {
                            bVar.r(this);
                            bVar.h("button");
                            bVar.g(hVarE);
                        } else {
                            bVar.r0();
                            bVar.N(hVarE);
                            bVar.s(false);
                        }
                        return true;
                    case 2:
                        bVar.s(false);
                        c.handleRawtext(hVarE, bVar);
                        return true;
                    case 3:
                    case 6:
                        if (bVar.a().B0().equals("option")) {
                            bVar.h("option");
                        }
                        bVar.r0();
                        bVar.N(hVarE);
                        return true;
                    case 4:
                        bVar.N(hVarE);
                        if (!hVarE.z()) {
                            bVar.c.v(org.jsoup.parser.l.Rcdata);
                            bVar.f0();
                            bVar.s(false);
                            bVar.D0(c.Text);
                        }
                        return true;
                    case 5:
                        bVar.r0();
                        bVar.N(hVarE);
                        bVar.s(false);
                        c cVarC0 = bVar.C0();
                        if (cVarC0.equals(c.InTable) || cVarC0.equals(c.InCaption) || cVarC0.equals(c.InTableBody) || cVarC0.equals(c.InRow) || cVarC0.equals(c.InCell)) {
                            bVar.D0(c.InSelectInTable);
                        } else {
                            bVar.D0(c.InSelect);
                        }
                        return true;
                    case 7:
                        if (bVar.w("a") != null) {
                            bVar.r(this);
                            bVar.h("a");
                            org.jsoup.nodes.h hVarA = bVar.A("a");
                            if (hVarA != null) {
                                bVar.s0(hVarA);
                                bVar.t0(hVarA);
                            }
                        }
                        bVar.r0();
                        bVar.q0(bVar.N(hVarE));
                        return true;
                    case 8:
                    case 9:
                        bVar.s(false);
                        ArrayList<org.jsoup.nodes.h> arrayListD2 = bVar.D();
                        for (int size = arrayListD2.size() - 1; size > 0; size--) {
                            org.jsoup.nodes.h hVar2 = arrayListD2.get(size);
                            if (aq0.b.d(hVar2.B0(), y.k)) {
                                bVar.h(hVar2.B0());
                            } else if (!bVar.d0(hVar2) || aq0.b.d(hVar2.B0(), y.j)) {
                            }
                            if (bVar.E("p")) {
                                bVar.h("p");
                            }
                            bVar.N(hVarE);
                            return true;
                        }
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.N(hVarE);
                        return true;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        if (aq0.b.d(bVar.a().B0(), y.i)) {
                            bVar.r(this);
                            bVar.k0();
                        }
                        bVar.N(hVarE);
                        return true;
                    case 16:
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.R(hVarE);
                        bVar.s(false);
                        return true;
                    case 17:
                        bVar.s(false);
                        ArrayList<org.jsoup.nodes.h> arrayListD3 = bVar.D();
                        for (int size2 = arrayListD3.size() - 1; size2 > 0; size2--) {
                            org.jsoup.nodes.h hVar3 = arrayListD3.get(size2);
                            if (hVar3.B0().equals("li")) {
                                bVar.h("li");
                            } else if (!bVar.d0(hVar3) || aq0.b.d(hVar3.B0(), y.j)) {
                            }
                            if (bVar.E("p")) {
                                bVar.h("p");
                            }
                            bVar.N(hVarE);
                            return true;
                        }
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.N(hVarE);
                        return true;
                    case TrackProtos$Message.ACTIVE_CONTEXTS_FIELD_NUMBER /* 18 */:
                    case TrackProtos$Message.IDENTITY_FIELD_NUMBER /* 19 */:
                        if (bVar.G("ruby")) {
                            bVar.u();
                            if (!bVar.a().B0().equals("ruby")) {
                                bVar.r(this);
                                bVar.l0("ruby");
                            }
                            bVar.N(hVarE);
                        }
                        return true;
                    case 20:
                    case 32:
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.N(hVarE);
                        bVar.b.w("\n");
                        bVar.s(false);
                        return true;
                    case Build.API_LEVELS.API_21 /* 21 */:
                        bVar.r0();
                        bVar.N(hVarE);
                        return true;
                    case Build.API_LEVELS.API_22 /* 22 */:
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.r0();
                        bVar.s(false);
                        c.handleRawtext(hVarE, bVar);
                        return true;
                    case Build.API_LEVELS.API_23 /* 23 */:
                        bVar.r(this);
                        ArrayList<org.jsoup.nodes.h> arrayListD4 = bVar.D();
                        if (arrayListD4.size() == 1) {
                            return false;
                        }
                        if (arrayListD4.size() > 2 && !arrayListD4.get(1).B0().equals("body")) {
                            return false;
                        }
                        bVar.s(false);
                        org.jsoup.nodes.h hVar4 = arrayListD4.get(1);
                        for (org.jsoup.nodes.a aVar : hVarE.y()) {
                            if (!hVar4.s(aVar.getKey())) {
                                hVar4.e().I(aVar);
                            }
                        }
                        return true;
                    case 24:
                        if (bVar.z() != null) {
                            bVar.r(this);
                            return false;
                        }
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.S(hVarE, true);
                        return true;
                    case Build.API_LEVELS.API_25 /* 25 */:
                        bVar.r(this);
                        org.jsoup.nodes.h hVar5 = bVar.D().get(0);
                        for (org.jsoup.nodes.a aVar2 : hVarE.y()) {
                            if (!hVar5.s(aVar2.getKey())) {
                                hVar5.e().I(aVar2);
                            }
                        }
                        return true;
                    case Build.API_LEVELS.API_26 /* 26 */:
                        bVar.r0();
                        bVar.N(hVarE);
                        return true;
                    case Build.API_LEVELS.API_27 /* 27 */:
                        bVar.r0();
                        if (bVar.G("nobr")) {
                            bVar.r(this);
                            bVar.h("nobr");
                            bVar.r0();
                        }
                        bVar.q0(bVar.N(hVarE));
                        return true;
                    case Build.API_LEVELS.API_28 /* 28 */:
                        bVar.r0();
                        bVar.N(hVarE);
                        return true;
                    case Build.API_LEVELS.API_29 /* 29 */:
                        if (bVar.A("svg") == null) {
                            return bVar.g(hVarE.B("img"));
                        }
                        bVar.N(hVarE);
                        return true;
                    case 30:
                        bVar.r0();
                        if (!bVar.R(hVarE).c("type").equalsIgnoreCase("hidden")) {
                            bVar.s(false);
                        }
                        return true;
                    case Build.API_LEVELS.API_31 /* 31 */:
                        if (bVar.y().V0() != org.jsoup.nodes.f.b.quirks && bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.N(hVarE);
                        bVar.s(false);
                        bVar.D0(c.InTable);
                        return true;
                    case Build.API_LEVELS.API_33 /* 33 */:
                        if (bVar.E("p")) {
                            bVar.h("p");
                        }
                        bVar.N(hVarE);
                        bVar.c.v(org.jsoup.parser.l.PLAINTEXT);
                        return true;
                    case Build.API_LEVELS.API_34 /* 34 */:
                        bVar.r(this);
                        if (bVar.z() != null) {
                            return false;
                        }
                        bVar.i("form");
                        if (hVarE.j.u("action")) {
                            bVar.z().f0("action", hVarE.j.r("action"));
                        }
                        bVar.i("hr");
                        bVar.i("label");
                        bVar.g(new org.jsoup.parser.i.c().p(hVarE.j.u("prompt") ? hVarE.j.r("prompt") : "This is a searchable index. Enter search keywords: "));
                        org.jsoup.nodes.b bVar2 = new org.jsoup.nodes.b();
                        for (org.jsoup.nodes.a aVar3 : hVarE.j) {
                            if (!aq0.b.d(aVar3.getKey(), y.p)) {
                                bVar2.I(aVar3);
                            }
                        }
                        bVar2.H("name", "isindex");
                        bVar.j("input", bVar2);
                        bVar.h("label");
                        bVar.i("hr");
                        bVar.h("form");
                        return true;
                    case Build.API_LEVELS.API_35 /* 35 */:
                        c.handleRawtext(hVarE, bVar);
                        return true;
                    default:
                        if (aq0.b.d(strD, y.n)) {
                            bVar.r0();
                            bVar.R(hVarE);
                            bVar.s(false);
                        } else if (aq0.b.d(strD, y.h)) {
                            if (bVar.E("p")) {
                                bVar.h("p");
                            }
                            bVar.N(hVarE);
                        } else {
                            if (aq0.b.d(strD, y.g)) {
                                return bVar.o0(iVar, c.InHead);
                            }
                            if (aq0.b.d(strD, y.l)) {
                                bVar.r0();
                                bVar.q0(bVar.N(hVarE));
                            } else if (aq0.b.d(strD, y.m)) {
                                bVar.r0();
                                bVar.N(hVarE);
                                bVar.U();
                                bVar.s(false);
                            } else if (aq0.b.d(strD, y.o)) {
                                bVar.R(hVarE);
                            } else {
                                if (aq0.b.d(strD, y.q)) {
                                    bVar.r(this);
                                    return false;
                                }
                                bVar.r0();
                                bVar.N(hVarE);
                            }
                        }
                        return true;
                }
            }

            boolean anyOtherEndTag(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                String str = iVar.d().c;
                ArrayList<org.jsoup.nodes.h> arrayListD = bVar.D();
                for (int size = arrayListD.size() - 1; size >= 0; size--) {
                    org.jsoup.nodes.h hVar = arrayListD.get(size);
                    if (hVar.B0().equals(str)) {
                        bVar.v(str);
                        if (!str.equals(bVar.a().B0())) {
                            bVar.r(this);
                        }
                        bVar.m0(str);
                        break;
                    }
                    if (bVar.d0(hVar)) {
                        bVar.r(this);
                        return false;
                    }
                }
                return true;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                int i2 = p.a[iVar.a.ordinal()];
                if (i2 == 1) {
                    bVar.Q(iVar.b());
                } else {
                    if (i2 == 2) {
                        bVar.r(this);
                        return false;
                    }
                    if (i2 == 3) {
                        return inBodyStartTag(iVar, bVar);
                    }
                    if (i2 == 4) {
                        return inBodyEndTag(iVar, bVar);
                    }
                    if (i2 == 5) {
                        org.jsoup.parser.i.c cVarA = iVar.a();
                        if (cVarA.q().equals(c.nullString)) {
                            bVar.r(this);
                            return false;
                        }
                        if (bVar.t() && c.isWhitespace(cVarA)) {
                            bVar.r0();
                            bVar.P(cVarA);
                        } else {
                            bVar.r0();
                            bVar.P(cVarA);
                            bVar.s(false);
                        }
                    }
                }
                return true;
            }
        };
        InBody = cVar6;
        c cVar7 = new c("Text", 7) { // from class: org.jsoup.parser.c.w
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.g()) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.j()) {
                    bVar.r(this);
                    bVar.k0();
                    bVar.D0(bVar.j0());
                    return bVar.g(iVar);
                }
                if (!iVar.k()) {
                    return true;
                }
                bVar.k0();
                bVar.D0(bVar.j0());
                return true;
            }
        };
        Text = cVar7;
        c cVar8 = new c("InTable", 8) { // from class: org.jsoup.parser.c.x
            {
                k kVar2 = null;
            }

            boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                bVar.r(this);
                if (!aq0.b.d(bVar.a().B0(), y.C)) {
                    return bVar.o0(iVar, c.InBody);
                }
                bVar.A0(true);
                boolean zO0 = bVar.o0(iVar, c.InBody);
                bVar.A0(false);
                return zO0;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.g()) {
                    bVar.h0();
                    bVar.f0();
                    bVar.D0(c.InTableText);
                    return bVar.g(iVar);
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i()) {
                    bVar.r(this);
                    return false;
                }
                if (!iVar.l()) {
                    if (!iVar.k()) {
                        if (!iVar.j()) {
                            return anythingElse(iVar, bVar);
                        }
                        if (bVar.a().B0().equals("html")) {
                            bVar.r(this);
                        }
                        return true;
                    }
                    String strD = iVar.d().D();
                    if (!strD.equals("table")) {
                        if (!aq0.b.d(strD, y.B)) {
                            return anythingElse(iVar, bVar);
                        }
                        bVar.r(this);
                        return false;
                    }
                    if (!bVar.M(strD)) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.m0("table");
                    bVar.y0();
                    return true;
                }
                org.jsoup.parser.i.h hVarE = iVar.e();
                String strD2 = hVarE.D();
                if (strD2.equals("caption")) {
                    bVar.p();
                    bVar.U();
                    bVar.N(hVarE);
                    bVar.D0(c.InCaption);
                } else if (strD2.equals("colgroup")) {
                    bVar.p();
                    bVar.N(hVarE);
                    bVar.D0(c.InColumnGroup);
                } else {
                    if (strD2.equals("col")) {
                        bVar.i("colgroup");
                        return bVar.g(iVar);
                    }
                    if (aq0.b.d(strD2, y.u)) {
                        bVar.p();
                        bVar.N(hVarE);
                        bVar.D0(c.InTableBody);
                    } else {
                        if (aq0.b.d(strD2, y.v)) {
                            bVar.i("tbody");
                            return bVar.g(iVar);
                        }
                        if (strD2.equals("table")) {
                            bVar.r(this);
                            if (bVar.h("table")) {
                                return bVar.g(iVar);
                            }
                        } else {
                            if (aq0.b.d(strD2, y.w)) {
                                return bVar.o0(iVar, c.InHead);
                            }
                            if (strD2.equals("input")) {
                                if (!hVarE.j.r("type").equalsIgnoreCase("hidden")) {
                                    return anythingElse(iVar, bVar);
                                }
                                bVar.R(hVarE);
                            } else {
                                if (!strD2.equals("form")) {
                                    return anythingElse(iVar, bVar);
                                }
                                bVar.r(this);
                                if (bVar.z() != null) {
                                    return false;
                                }
                                bVar.S(hVarE, false);
                            }
                        }
                    }
                }
                return true;
            }
        };
        InTable = cVar8;
        c cVar9 = new c("InTableText", 9) { // from class: org.jsoup.parser.c.a
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.a == org.jsoup.parser.i.j.Character) {
                    org.jsoup.parser.i.c cVarA = iVar.a();
                    if (cVarA.q().equals(c.nullString)) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.C().add(cVarA.q());
                    return true;
                }
                if (bVar.C().size() > 0) {
                    for (String str : bVar.C()) {
                        if (c.isWhitespace(str)) {
                            bVar.P(new org.jsoup.parser.i.c().p(str));
                        } else {
                            bVar.r(this);
                            if (aq0.b.d(bVar.a().B0(), y.C)) {
                                bVar.A0(true);
                                bVar.o0(new org.jsoup.parser.i.c().p(str), c.InBody);
                                bVar.A0(false);
                            } else {
                                bVar.o0(new org.jsoup.parser.i.c().p(str), c.InBody);
                            }
                        }
                    }
                    bVar.h0();
                }
                bVar.D0(bVar.j0());
                return bVar.g(iVar);
            }
        };
        InTableText = cVar9;
        c cVar10 = new c("InCaption", 10) { // from class: org.jsoup.parser.c.b
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.k() && iVar.d().D().equals("caption")) {
                    if (!bVar.M(iVar.d().D())) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.u();
                    if (!bVar.a().B0().equals("caption")) {
                        bVar.r(this);
                    }
                    bVar.m0("caption");
                    bVar.m();
                    bVar.D0(c.InTable);
                    return true;
                }
                if ((iVar.l() && aq0.b.d(iVar.e().D(), y.A)) || (iVar.k() && iVar.d().D().equals("table"))) {
                    bVar.r(this);
                    if (bVar.h("caption")) {
                        return bVar.g(iVar);
                    }
                    return true;
                }
                if (!iVar.k() || !aq0.b.d(iVar.d().D(), y.L)) {
                    return bVar.o0(iVar, c.InBody);
                }
                bVar.r(this);
                return false;
            }
        };
        InCaption = cVar10;
        c cVar11 = new c("InColumnGroup", 11) { // from class: org.jsoup.parser.c.c
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.m mVar) {
                if (mVar.h("colgroup")) {
                    return mVar.g(iVar);
                }
                return true;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                int i2 = p.a[iVar.a.ordinal()];
                if (i2 == 1) {
                    bVar.Q(iVar.b());
                } else if (i2 == 2) {
                    bVar.r(this);
                } else if (i2 == 3) {
                    org.jsoup.parser.i.h hVarE = iVar.e();
                    String strD = hVarE.D();
                    strD.getClass();
                    if (!strD.equals("col")) {
                        return !strD.equals("html") ? anythingElse(iVar, bVar) : bVar.o0(iVar, c.InBody);
                    }
                    bVar.R(hVarE);
                } else {
                    if (i2 != 4) {
                        if (i2 == 6 && bVar.a().B0().equals("html")) {
                            return true;
                        }
                        return anythingElse(iVar, bVar);
                    }
                    if (!iVar.d().c.equals("colgroup")) {
                        return anythingElse(iVar, bVar);
                    }
                    if (bVar.a().B0().equals("html")) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.k0();
                    bVar.D0(c.InTable);
                }
                return true;
            }
        };
        InColumnGroup = cVar11;
        c cVar12 = new c("InTableBody", 12) { // from class: org.jsoup.parser.c.d
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                return bVar.o0(iVar, c.InTable);
            }

            private boolean exitTableBody(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (!bVar.M("tbody") && !bVar.M("thead") && !bVar.G("tfoot")) {
                    bVar.r(this);
                    return false;
                }
                bVar.o();
                bVar.h(bVar.a().B0());
                return bVar.g(iVar);
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                int i2 = p.a[iVar.a.ordinal()];
                if (i2 == 3) {
                    org.jsoup.parser.i.h hVarE = iVar.e();
                    String strD = hVarE.D();
                    if (strD.equals("template")) {
                        bVar.N(hVarE);
                        return true;
                    }
                    if (strD.equals("tr")) {
                        bVar.o();
                        bVar.N(hVarE);
                        bVar.D0(c.InRow);
                        return true;
                    }
                    if (!aq0.b.d(strD, y.x)) {
                        return aq0.b.d(strD, y.D) ? exitTableBody(iVar, bVar) : anythingElse(iVar, bVar);
                    }
                    bVar.r(this);
                    bVar.i("tr");
                    return bVar.g(hVarE);
                }
                if (i2 != 4) {
                    return anythingElse(iVar, bVar);
                }
                String strD2 = iVar.d().D();
                if (!aq0.b.d(strD2, y.J)) {
                    if (strD2.equals("table")) {
                        return exitTableBody(iVar, bVar);
                    }
                    if (!aq0.b.d(strD2, y.E)) {
                        return anythingElse(iVar, bVar);
                    }
                    bVar.r(this);
                    return false;
                }
                if (!bVar.M(strD2)) {
                    bVar.r(this);
                    return false;
                }
                bVar.o();
                bVar.k0();
                bVar.D0(c.InTable);
                return true;
            }
        };
        InTableBody = cVar12;
        c cVar13 = new c("InRow", 13) { // from class: org.jsoup.parser.c.e
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                return bVar.o0(iVar, c.InTable);
            }

            private boolean handleMissingTr(org.jsoup.parser.i iVar, org.jsoup.parser.m mVar) {
                if (mVar.h("tr")) {
                    return mVar.g(iVar);
                }
                return false;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.l()) {
                    org.jsoup.parser.i.h hVarE = iVar.e();
                    String strD = hVarE.D();
                    if (strD.equals("template")) {
                        bVar.N(hVarE);
                        return true;
                    }
                    if (!aq0.b.d(strD, y.x)) {
                        return aq0.b.d(strD, y.F) ? handleMissingTr(iVar, bVar) : anythingElse(iVar, bVar);
                    }
                    bVar.q();
                    bVar.N(hVarE);
                    bVar.D0(c.InCell);
                    bVar.U();
                    return true;
                }
                if (!iVar.k()) {
                    return anythingElse(iVar, bVar);
                }
                String strD2 = iVar.d().D();
                if (strD2.equals("tr")) {
                    if (!bVar.M(strD2)) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.q();
                    bVar.k0();
                    bVar.D0(c.InTableBody);
                    return true;
                }
                if (strD2.equals("table")) {
                    return handleMissingTr(iVar, bVar);
                }
                if (!aq0.b.d(strD2, y.u)) {
                    if (!aq0.b.d(strD2, y.G)) {
                        return anythingElse(iVar, bVar);
                    }
                    bVar.r(this);
                    return false;
                }
                if (bVar.M(strD2)) {
                    bVar.h("tr");
                    return bVar.g(iVar);
                }
                bVar.r(this);
                return false;
            }
        };
        InRow = cVar13;
        c cVar14 = new c("InCell", 14) { // from class: org.jsoup.parser.c.f
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                return bVar.o0(iVar, c.InBody);
            }

            private void closeCell(org.jsoup.parser.b bVar) {
                if (bVar.M("td")) {
                    bVar.h("td");
                } else {
                    bVar.h("th");
                }
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (!iVar.k()) {
                    if (!iVar.l() || !aq0.b.d(iVar.e().D(), y.A)) {
                        return anythingElse(iVar, bVar);
                    }
                    if (bVar.M("td") || bVar.M("th")) {
                        closeCell(bVar);
                        return bVar.g(iVar);
                    }
                    bVar.r(this);
                    return false;
                }
                String strD = iVar.d().D();
                if (!aq0.b.d(strD, y.x)) {
                    if (aq0.b.d(strD, y.y)) {
                        bVar.r(this);
                        return false;
                    }
                    if (!aq0.b.d(strD, y.z)) {
                        return anythingElse(iVar, bVar);
                    }
                    if (bVar.M(strD)) {
                        closeCell(bVar);
                        return bVar.g(iVar);
                    }
                    bVar.r(this);
                    return false;
                }
                if (!bVar.M(strD)) {
                    bVar.r(this);
                    bVar.D0(c.InRow);
                    return false;
                }
                bVar.u();
                if (!bVar.a().B0().equals(strD)) {
                    bVar.r(this);
                }
                bVar.m0(strD);
                bVar.m();
                bVar.D0(c.InRow);
                return true;
            }
        };
        InCell = cVar14;
        c cVar15 = new c("InSelect", 15) { // from class: org.jsoup.parser.c.g
            {
                k kVar2 = null;
            }

            private boolean anythingElse(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                bVar.r(this);
                return false;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                switch (p.a[iVar.a.ordinal()]) {
                    case 1:
                        bVar.Q(iVar.b());
                        return true;
                    case 2:
                        bVar.r(this);
                        return false;
                    case 3:
                        org.jsoup.parser.i.h hVarE = iVar.e();
                        String strD = hVarE.D();
                        if (strD.equals("html")) {
                            return bVar.o0(hVarE, c.InBody);
                        }
                        if (strD.equals("option")) {
                            if (bVar.a().B0().equals("option")) {
                                bVar.h("option");
                            }
                            bVar.N(hVarE);
                        } else {
                            if (!strD.equals("optgroup")) {
                                if (strD.equals("select")) {
                                    bVar.r(this);
                                    return bVar.h("select");
                                }
                                if (!aq0.b.d(strD, y.H)) {
                                    return strD.equals("script") ? bVar.o0(iVar, c.InHead) : anythingElse(iVar, bVar);
                                }
                                bVar.r(this);
                                if (!bVar.J("select")) {
                                    return false;
                                }
                                bVar.h("select");
                                return bVar.g(hVarE);
                            }
                            if (bVar.a().B0().equals("option")) {
                                bVar.h("option");
                            }
                            if (bVar.a().B0().equals("optgroup")) {
                                bVar.h("optgroup");
                            }
                            bVar.N(hVarE);
                        }
                        return true;
                    case 4:
                        String strD2 = iVar.d().D();
                        strD2.getClass();
                        switch (strD2) {
                            case "option":
                                if (bVar.a().B0().equals("option")) {
                                    bVar.k0();
                                } else {
                                    bVar.r(this);
                                }
                                return true;
                            case "select":
                                if (!bVar.J(strD2)) {
                                    bVar.r(this);
                                    return false;
                                }
                                bVar.m0(strD2);
                                bVar.y0();
                                return true;
                            case "optgroup":
                                if (bVar.a().B0().equals("option") && bVar.l(bVar.a()) != null && bVar.l(bVar.a()).B0().equals("optgroup")) {
                                    bVar.h("option");
                                }
                                if (bVar.a().B0().equals("optgroup")) {
                                    bVar.k0();
                                } else {
                                    bVar.r(this);
                                }
                                return true;
                            default:
                                return anythingElse(iVar, bVar);
                        }
                    case 5:
                        org.jsoup.parser.i.c cVarA = iVar.a();
                        if (cVarA.q().equals(c.nullString)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.P(cVarA);
                        return true;
                    case 6:
                        if (!bVar.a().B0().equals("html")) {
                            bVar.r(this);
                        }
                        return true;
                    default:
                        return anythingElse(iVar, bVar);
                }
            }
        };
        InSelect = cVar15;
        c cVar16 = new c("InSelectInTable", 16) { // from class: org.jsoup.parser.c.h
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.l() && aq0.b.d(iVar.e().D(), y.I)) {
                    bVar.r(this);
                    bVar.h("select");
                    return bVar.g(iVar);
                }
                if (!iVar.k() || !aq0.b.d(iVar.d().D(), y.I)) {
                    return bVar.o0(iVar, c.InSelect);
                }
                bVar.r(this);
                if (!bVar.M(iVar.d().D())) {
                    return false;
                }
                bVar.h("select");
                return bVar.g(iVar);
            }
        };
        InSelectInTable = cVar16;
        c cVar17 = new c("AfterBody", 17) { // from class: org.jsoup.parser.c.i
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i()) {
                    bVar.r(this);
                    return false;
                }
                if (iVar.l() && iVar.e().D().equals("html")) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (iVar.k() && iVar.d().D().equals("html")) {
                    if (bVar.a0()) {
                        bVar.r(this);
                        return false;
                    }
                    bVar.D0(c.AfterAfterBody);
                    return true;
                }
                if (iVar.j()) {
                    return true;
                }
                bVar.r(this);
                bVar.D0(c.InBody);
                return bVar.g(iVar);
            }
        };
        AfterBody = cVar17;
        c cVar18 = new c("InFrameset", 18) { // from class: org.jsoup.parser.c.j
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                } else if (iVar.h()) {
                    bVar.Q(iVar.b());
                } else {
                    if (iVar.i()) {
                        bVar.r(this);
                        return false;
                    }
                    if (iVar.l()) {
                        org.jsoup.parser.i.h hVarE = iVar.e();
                        String strD = hVarE.D();
                        strD.getClass();
                        switch (strD) {
                            case "frameset":
                                bVar.N(hVarE);
                                break;
                            case "html":
                                return bVar.o0(hVarE, c.InBody);
                            case "frame":
                                bVar.R(hVarE);
                                break;
                            case "noframes":
                                return bVar.o0(hVarE, c.InHead);
                            default:
                                bVar.r(this);
                                return false;
                        }
                    } else if (iVar.k() && iVar.d().D().equals("frameset")) {
                        if (bVar.a().B0().equals("html")) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.k0();
                        if (!bVar.a0() && !bVar.a().B0().equals("frameset")) {
                            bVar.D0(c.AfterFrameset);
                        }
                    } else {
                        if (!iVar.j()) {
                            bVar.r(this);
                            return false;
                        }
                        if (!bVar.a().B0().equals("html")) {
                            bVar.r(this);
                        }
                    }
                }
                return true;
            }
        };
        InFrameset = cVar18;
        c cVar19 = new c("AfterFrameset", 19) { // from class: org.jsoup.parser.c.l
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (c.isWhitespace(iVar)) {
                    bVar.P(iVar.a());
                    return true;
                }
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i()) {
                    bVar.r(this);
                    return false;
                }
                if (iVar.l() && iVar.e().D().equals("html")) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (iVar.k() && iVar.d().D().equals("html")) {
                    bVar.D0(c.AfterAfterFrameset);
                    return true;
                }
                if (iVar.l() && iVar.e().D().equals("noframes")) {
                    return bVar.o0(iVar, c.InHead);
                }
                if (iVar.j()) {
                    return true;
                }
                bVar.r(this);
                return false;
            }
        };
        AfterFrameset = cVar19;
        c cVar20 = new c("AfterAfterBody", 20) { // from class: org.jsoup.parser.c.m
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i() || (iVar.l() && iVar.e().D().equals("html"))) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (c.isWhitespace(iVar)) {
                    org.jsoup.nodes.h hVarM0 = bVar.m0("html");
                    bVar.P(iVar.a());
                    bVar.e.add(hVarM0);
                    bVar.e.add(hVarM0.L0("body"));
                    return true;
                }
                if (iVar.j()) {
                    return true;
                }
                bVar.r(this);
                bVar.D0(c.InBody);
                return bVar.g(iVar);
            }
        };
        AfterAfterBody = cVar20;
        c cVar21 = new c("AfterAfterFrameset", 21) { // from class: org.jsoup.parser.c.n
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                if (iVar.h()) {
                    bVar.Q(iVar.b());
                    return true;
                }
                if (iVar.i() || c.isWhitespace(iVar) || (iVar.l() && iVar.e().D().equals("html"))) {
                    return bVar.o0(iVar, c.InBody);
                }
                if (iVar.j()) {
                    return true;
                }
                if (iVar.l() && iVar.e().D().equals("noframes")) {
                    return bVar.o0(iVar, c.InHead);
                }
                bVar.r(this);
                return false;
            }
        };
        AfterAfterFrameset = cVar21;
        c cVar22 = new c("ForeignContent", 22) { // from class: org.jsoup.parser.c.o
            {
                k kVar2 = null;
            }

            @Override // org.jsoup.parser.c
            boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar) {
                return true;
            }
        };
        ForeignContent = cVar22;
        $VALUES = new c[]{kVar, cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, cVar19, cVar20, cVar21, cVar22};
        nullString = String.valueOf((char) 0);
    }

    private c(String str, int i2) {
        super(str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRawtext(org.jsoup.parser.i.h hVar, org.jsoup.parser.b bVar) {
        bVar.c.v(org.jsoup.parser.l.Rawtext);
        bVar.f0();
        bVar.D0(Text);
        bVar.N(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleRcData(org.jsoup.parser.i.h hVar, org.jsoup.parser.b bVar) {
        bVar.c.v(org.jsoup.parser.l.Rcdata);
        bVar.f0();
        bVar.D0(Text);
        bVar.N(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(org.jsoup.parser.i iVar) {
        if (iVar.g()) {
            return aq0.b.f(iVar.a().q());
        }
        return false;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    abstract boolean process(org.jsoup.parser.i iVar, org.jsoup.parser.b bVar);

    /* synthetic */ c(String str, int i2, k kVar) {
        this(str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isWhitespace(String str) {
        return aq0.b.f(str);
    }
}
