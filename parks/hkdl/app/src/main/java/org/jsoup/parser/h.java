package org.jsoup.parser;

import com.wdpr.ee.ra.rahybrid.server.AjaxWriteHandler.AjaxInterceptJavascriptInterface;
import io.jsonwebtoken.Claims;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.metadata.ClimateForcast;
import org.apache.tika.metadata.Font;
import org.apache.tika.metadata.Office;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class h implements Cloneable {
    private static final Map<String, h> j = new HashMap();
    private static final String[] k;
    private static final String[] l;
    private static final String[] m;
    private static final String[] n;
    private static final String[] o;
    private static final String[] p;
    private static final String[] q;
    private String a;
    private String b;
    private boolean c = true;
    private boolean d = true;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;

    static {
        String[] strArr = {"html", AjaxInterceptJavascriptInterface.HEAD, "body", "frameset", "script", "noscript", "style", Office.PREFIX_DOC_META, "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center"};
        k = strArr;
        l = new String[]{"object", "base", Font.PREFIX_FONT_META, "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", MimeTypesReaderMetKeys.ACRONYM_TAG, "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", Claims.SUBJECT, "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", ClimateForcast.SOURCE, "track", "summary", ExternalParsersConfigReaderMetKeys.COMMAND_TAG, "device", "area", "basefont", "bgsound", "menuitem", "param", ClimateForcast.SOURCE, "track", "data", "bdi", "s"};
        m = new String[]{Office.PREFIX_DOC_META, "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", ExternalParsersConfigReaderMetKeys.COMMAND_TAG, "device", "area", "basefont", "bgsound", "menuitem", "param", ClimateForcast.SOURCE, "track"};
        n = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        o = new String[]{"pre", "plaintext", "title", "textarea"};
        p = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        q = new String[]{"input", "keygen", "object", "select", "textarea"};
        for (String str : strArr) {
            n(new h(str));
        }
        for (String str2 : l) {
            h hVar = new h(str2);
            hVar.c = false;
            hVar.d = false;
            n(hVar);
        }
        for (String str3 : m) {
            h hVar2 = j.get(str3);
            zp0.b.i(hVar2);
            hVar2.e = true;
        }
        for (String str4 : n) {
            h hVar3 = j.get(str4);
            zp0.b.i(hVar3);
            hVar3.d = false;
        }
        for (String str5 : o) {
            h hVar4 = j.get(str5);
            zp0.b.i(hVar4);
            hVar4.g = true;
        }
        for (String str6 : p) {
            h hVar5 = j.get(str6);
            zp0.b.i(hVar5);
            hVar5.h = true;
        }
        for (String str7 : q) {
            h hVar6 = j.get(str7);
            zp0.b.i(hVar6);
            hVar6.i = true;
        }
    }

    private h(String str) {
        this.a = str;
        this.b = aq0.a.a(str);
    }

    private static void n(h hVar) {
        j.put(hVar.a, hVar);
    }

    public static h p(String str) {
        return r(str, f.d);
    }

    public static h r(String str, f fVar) {
        zp0.b.i(str);
        Map<String, h> map = j;
        h hVar = map.get(str);
        if (hVar != null) {
            return hVar;
        }
        String strC = fVar.c(str);
        zp0.b.g(strC);
        String strA = aq0.a.a(strC);
        h hVar2 = map.get(strA);
        if (hVar2 == null) {
            h hVar3 = new h(strC);
            hVar3.c = false;
            return hVar3;
        }
        if (!fVar.e() || strC.equals(strA)) {
            return hVar2;
        }
        h hVarClone = hVar2.clone();
        hVarClone.a = strC;
        return hVarClone;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            return (h) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean b() {
        return this.d;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c;
    }

    public boolean e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.a.equals(hVar.a) && this.e == hVar.e && this.d == hVar.d && this.c == hVar.c && this.g == hVar.g && this.f == hVar.f && this.h == hVar.h && this.i == hVar.i;
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return !this.c;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }

    public boolean j() {
        return j.containsKey(this.a);
    }

    public boolean k() {
        return this.e || this.f;
    }

    public String l() {
        return this.b;
    }

    public boolean m() {
        return this.g;
    }

    h o() {
        this.f = true;
        return this;
    }

    public String toString() {
        return this.a;
    }
}
