package Ua;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001'B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0004\b\u001f\u0010 J%\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\"2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\u0010¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"LUa/p;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "", "input", "", "i", "(Ljava/lang/CharSequence;)Z", "b", "", "startIndex", "LUa/l;", "c", "(Ljava/lang/CharSequence;I)LUa/l;", "LTa/j;", "e", "(Ljava/lang/CharSequence;I)LTa/j;", "h", "(Ljava/lang/CharSequence;)LUa/l;", "replacement", "k", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", "j", "(Ljava/lang/CharSequence;LKa/l;)Ljava/lang/String;", "limit", "", "l", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "a", "Ljava/util/regex/Pattern;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p implements Serializable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Pattern nativePattern;

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class b extends C1344q implements Ka.l<l, l> {
        public static final b a = new b();

        b() {
            super(1, l.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l invoke(l p0) {
            C1346t.f(p0, "p0");
            return p0.next();
        }
    }

    public p(Pattern nativePattern) {
        C1346t.f(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ l d(p pVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return pVar.c(charSequence, i);
    }

    public static /* synthetic */ Ta.j f(p pVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return pVar.e(charSequence, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l g(p pVar, CharSequence charSequence, int i) {
        return pVar.c(charSequence, i);
    }

    public final boolean b(CharSequence input) {
        C1346t.f(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final l c(CharSequence input, int startIndex) {
        C1346t.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C1346t.e(matcher, "matcher(...)");
        return q.e(matcher, startIndex, input);
    }

    public final Ta.j<l> e(final CharSequence input, final int startIndex) {
        C1346t.f(input, "input");
        if (startIndex >= 0 && startIndex <= input.length()) {
            return Ta.m.o(new Ka.a() { // from class: Ua.o
                @Override // Ka.a
                public final Object invoke() {
                    return p.g(this.a, input, startIndex);
                }
            }, b.a);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + startIndex + ", input length: " + input.length());
    }

    public final l h(CharSequence input) {
        C1346t.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C1346t.e(matcher, "matcher(...)");
        return q.f(matcher, input);
    }

    public final boolean i(CharSequence input) {
        C1346t.f(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final String j(CharSequence input, Ka.l<? super l, ? extends CharSequence> transform) {
        C1346t.f(input, "input");
        C1346t.f(transform, "transform");
        int iIntValue = 0;
        l lVarD = d(this, input, 0, 2, null);
        if (lVarD == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(input, iIntValue, lVarD.c().a().intValue());
            sb2.append(transform.invoke(lVarD));
            iIntValue = lVarD.c().g().intValue() + 1;
            lVarD = lVarD.next();
            if (iIntValue >= length) {
                break;
            }
        } while (lVarD != null);
        if (iIntValue < length) {
            sb2.append(input, iIntValue, length);
        }
        String string = sb2.toString();
        C1346t.e(string, "toString(...)");
        return string;
    }

    public final String k(CharSequence input, String replacement) {
        C1346t.f(input, "input");
        C1346t.f(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        C1346t.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List<String> l(CharSequence input, int limit) {
        C1346t.f(input, "input");
        G.D0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return C1321q.e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? Pa.f.e(limit, 10) : 10);
        int i = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i >= 0 && arrayList.size() == i) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        C1346t.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(String pattern) {
        C1346t.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        C1346t.e(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
