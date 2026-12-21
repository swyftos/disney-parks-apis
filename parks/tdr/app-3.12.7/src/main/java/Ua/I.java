package Ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Strings.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\n\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\t\u001a+\u0010\u000e\u001a\u00028\u0000\"\u0010\b\u0000\u0010\f*\n\u0012\u0006\b\u0000\u0012\u00020\u00010\u000b*\u00020\u00002\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"", "", "f1", "(Ljava/lang/CharSequence;)C", "g1", "", "", "n", "e1", "(Ljava/lang/String;I)Ljava/lang/String;", "h1", "", "C", "destination", "i1", "(Ljava/lang/CharSequence;Ljava/util/Collection;)Ljava/util/Collection;", "", "j1", "(Ljava/lang/CharSequence;)Ljava/util/List;", "", "k1", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class I extends H {
    public static String e1(String str, int i10) {
        C4448t.f(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(Pa.f.e(i10, str.length()));
            C4448t.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static char f1(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(G.a0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char g1(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    public static String h1(String str, int i10) {
        C4448t.f(str, "<this>");
        if (i10 >= 0) {
            String strSubstring = str.substring(0, Pa.f.e(i10, str.length()));
            C4448t.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }

    public static final <C extends Collection<? super Character>> C i1(CharSequence charSequence, C destination) {
        C4448t.f(charSequence, "<this>");
        C4448t.f(destination, "destination");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            destination.add(Character.valueOf(charSequence.charAt(i10)));
        }
        return destination;
    }

    public static List<Character> j1(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? k1(charSequence) : C4423q.e(Character.valueOf(charSequence.charAt(0)));
        }
        return C4423q.k();
    }

    public static final List<Character> k1(CharSequence charSequence) {
        C4448t.f(charSequence, "<this>");
        return (List) i1(charSequence, new ArrayList(charSequence.length()));
    }
}
