package p032kotlin.reflect.jvm.internal.impl.renderer;

import Ua.s;
import java.util.List;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import p032kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class RenderingUtilsKt {
    public static final String render(Name name) {
        C1346t.f(name, "<this>");
        if (!shouldBeEscaped(name)) {
            String strAsString = name.asString();
            C1346t.e(strAsString, "asString(...)");
            return strAsString;
        }
        StringBuilder sb2 = new StringBuilder();
        String strAsString2 = name.asString();
        C1346t.e(strAsString2, "asString(...)");
        sb2.append('`' + strAsString2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String renderFqName(List<Name> pathSegments) {
        C1346t.f(pathSegments, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        for (Name name : pathSegments) {
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(render(name));
        }
        return sb2.toString();
    }

    public static final String replacePrefixesInTypeRepresentations(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        C1346t.f(lowerRendered, "lowerRendered");
        C1346t.f(lowerPrefix, "lowerPrefix");
        C1346t.f(upperRendered, "upperRendered");
        C1346t.f(upperPrefix, "upperPrefix");
        C1346t.f(foldedPrefix, "foldedPrefix");
        if (s.N(lowerRendered, lowerPrefix, false, 2, null) && s.N(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            C1346t.e(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            C1346t.e(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (C1346t.a(strSubstring, strSubstring2)) {
                return str;
            }
            if (typeStringsDifferOnlyInNullability(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    private static final boolean shouldBeEscaped(Name name) {
        String strAsString = name.asString();
        C1346t.e(strAsString, "asString(...)");
        if (KeywordStringsGenerated.KEYWORDS.contains(strAsString)) {
            return true;
        }
        for (int i = 0; i < strAsString.length(); i++) {
            char cCharAt = strAsString.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strAsString.length() == 0 || !Character.isJavaIdentifierStart(strAsString.codePointAt(0));
    }

    public static final boolean typeStringsDifferOnlyInNullability(String lower, String upper) {
        C1346t.f(lower, "lower");
        C1346t.f(upper, "upper");
        if (C1346t.a(lower, s.H(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (s.y(upper, "?", false, 2, null)) {
            if (C1346t.a(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(lower);
        sb2.append(")?");
        return C1346t.a(sb2.toString(), upper);
    }

    public static final String render(FqNameUnsafe fqNameUnsafe) {
        C1346t.f(fqNameUnsafe, "<this>");
        return renderFqName(fqNameUnsafe.pathSegments());
    }
}
