package p144kotlin.reflect.jvm.internal.impl.renderer;

import Ua.s;
import java.util.List;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import p144kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: compiled from: RenderingUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class RenderingUtilsKt {
    public static final String render(Name name) {
        C4448t.f(name, "<this>");
        if (!shouldBeEscaped(name)) {
            String strAsString = name.asString();
            C4448t.e(strAsString, "asString(...)");
            return strAsString;
        }
        StringBuilder sb2 = new StringBuilder();
        String strAsString2 = name.asString();
        C4448t.e(strAsString2, "asString(...)");
        sb2.append('`' + strAsString2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String renderFqName(List<Name> pathSegments) {
        C4448t.f(pathSegments, "pathSegments");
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
        C4448t.f(lowerRendered, "lowerRendered");
        C4448t.f(lowerPrefix, "lowerPrefix");
        C4448t.f(upperRendered, "upperRendered");
        C4448t.f(upperPrefix, "upperPrefix");
        C4448t.f(foldedPrefix, "foldedPrefix");
        if (s.N(lowerRendered, lowerPrefix, false, 2, null) && s.N(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            C4448t.e(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            C4448t.e(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (C4448t.a(strSubstring, strSubstring2)) {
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
        C4448t.e(strAsString, "asString(...)");
        if (KeywordStringsGenerated.KEYWORDS.contains(strAsString)) {
            return true;
        }
        for (int i10 = 0; i10 < strAsString.length(); i10++) {
            char cCharAt = strAsString.charAt(i10);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strAsString.length() == 0 || !Character.isJavaIdentifierStart(strAsString.codePointAt(0));
    }

    public static final boolean typeStringsDifferOnlyInNullability(String lower, String upper) {
        C4448t.f(lower, "lower");
        C4448t.f(upper, "upper");
        if (C4448t.a(lower, s.H(upper, "?", "", false, 4, null))) {
            return true;
        }
        if (s.y(upper, "?", false, 2, null)) {
            if (C4448t.a(lower + '?', upper)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(lower);
        sb2.append(")?");
        return C4448t.a(sb2.toString(), upper);
    }

    public static final String render(FqNameUnsafe fqNameUnsafe) {
        C4448t.f(fqNameUnsafe, "<this>");
        return renderFqName(fqNameUnsafe.pathSegments());
    }
}
