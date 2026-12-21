package Ua;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u000f2\u00060\u0001j\u0002`\u0002:\u0001#B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00152\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"LUa/p;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "", "input", "", "i", "(Ljava/lang/CharSequence;)Z", "b", "", "startIndex", "LUa/l;", "c", "(Ljava/lang/CharSequence;I)LUa/l;", "LTa/j;", "e", "(Ljava/lang/CharSequence;I)LTa/j;", "h", "(Ljava/lang/CharSequence;)LUa/l;", "replacement", "j", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "limit", "", "k", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "a", "Ljava/util/regex/Pattern;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Pattern nativePattern;

    /* JADX INFO: compiled from: Regex.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class b extends C4446q implements Ka.l<l, l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f11879a = new b();

        b() {
            super(1, l.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final l invoke(l p10) {
            C4448t.f(p10, "p0");
            return p10.next();
        }
    }

    public p(Pattern nativePattern) {
        C4448t.f(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ l d(p pVar, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return pVar.c(charSequence, i10);
    }

    public static /* synthetic */ Ta.j f(p pVar, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return pVar.e(charSequence, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l g(p pVar, CharSequence charSequence, int i10) {
        return pVar.c(charSequence, i10);
    }

    public final boolean b(CharSequence input) {
        C4448t.f(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final l c(CharSequence input, int startIndex) {
        C4448t.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C4448t.e(matcher, "matcher(...)");
        return q.e(matcher, startIndex, input);
    }

    public final Ta.j<l> e(final CharSequence input, final int startIndex) {
        C4448t.f(input, "input");
        if (startIndex >= 0 && startIndex <= input.length()) {
            return Ta.m.o(new Ka.a() { // from class: Ua.o
                @Override // Ka.a
                public final Object invoke() {
                    return p.g(this.f11874a, input, startIndex);
                }
            }, b.f11879a);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + startIndex + ", input length: " + input.length());
    }

    public final l h(CharSequence input) {
        C4448t.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        C4448t.e(matcher, "matcher(...)");
        return q.f(matcher, input);
    }

    public final boolean i(CharSequence input) {
        C4448t.f(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final String j(CharSequence input, String replacement) {
        C4448t.f(input, "input");
        C4448t.f(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        C4448t.e(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final List<String> k(CharSequence input, int limit) {
        C4448t.f(input, "input");
        G.D0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return C4423q.e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? Pa.f.e(limit, 10) : 10);
        int i10 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i10 >= 0 && arrayList.size() == i10) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        C4448t.e(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(String pattern) {
        C4448t.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        C4448t.e(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
