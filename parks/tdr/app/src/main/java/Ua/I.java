package Ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\t\u001a+\u0010\u000e\u001a\u00028\u0000\"\u0010\b\u0000\u0010\f*\n\u0012\u0006\b\u0000\u0012\u00020\u00010\u000b*\u00020\u00002\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"", "", "f1", "(Ljava/lang/CharSequence;)C", "g1", "", "", "n", "e1", "(Ljava/lang/String;I)Ljava/lang/String;", "h1", "", "C", "destination", "i1", "(Ljava/lang/CharSequence;Ljava/util/Collection;)Ljava/util/Collection;", "", "j1", "(Ljava/lang/CharSequence;)Ljava/util/List;", "", "k1", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/text/StringsKt")
public class I extends H {
    public static String e1(String str, int i) {
        C1346t.f(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(Pa.f.e(i, str.length()));
            C1346t.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static char f1(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(G.a0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char g1(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static String h1(String str, int i) {
        C1346t.f(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, Pa.f.e(i, str.length()));
            C1346t.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    public static final <C extends Collection<? super Character>> C i1(CharSequence charSequence, C destination) {
        C1346t.f(charSequence, "<this>");
        C1346t.f(destination, "destination");
        for (int i = 0; i < charSequence.length(); i++) {
            destination.add(Character.valueOf(charSequence.charAt(i)));
        }
        return destination;
    }

    public static List<Character> j1(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? k1(charSequence) : C1321q.e(Character.valueOf(charSequence.charAt(0)));
        }
        return C1321q.k();
    }

    public static final List<Character> k1(CharSequence charSequence) {
        C1346t.f(charSequence, "<this>");
        return (List) i1(charSequence, new ArrayList(charSequence.length()));
    }
}
