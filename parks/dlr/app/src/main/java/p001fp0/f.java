package p001fp0;

import ap0.a;
import bp0.c;
import bp0.e;
import bp0.g;
import cp0.b;
import dp0.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.CryptoServicesPermission;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001a\u00020\u00142\n\u0010\u0007\u001a\u00060\u0005R\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lfp0/f;", "Ldp0/d;", "Lbp0/e$a;", "<init>", "()V", "Lbp0/c$a;", "Lbp0/c;", "pos", "Lcp0/b;", CryptoServicesPermission.CONSTRAINTS, "", "c", "(Lbp0/c$a;Lcp0/b;)I", "Lbp0/g;", "productionHolder", "stateInfo", "", "Ldp0/b;", "b", "(Lbp0/c$a;Lbp0/g;Lbp0/e$a;)Ljava/util/List;", "", "a", "(Lbp0/c$a;Lcp0/b;)Z", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHtmlBlockProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HtmlBlockProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/HtmlBlockProvider\n+ 2 Compat.kt\norg/intellij/markdown/lexer/Compat\n*L\n1#1,91:1\n107#2,4:92\n107#2,4:96\n*S KotlinDebug\n*F\n+ 1 HtmlBlockProvider.kt\norg/intellij/markdown/parser/markerblocks/providers/HtmlBlockProvider\n*L\n38#1:92,4\n44#1:96,4\n*E\n"})
public final class f implements d<e.a> {

    @NotNull
    private static final String c = "address, article, aside, base, basefont, blockquote, body, caption, center, col, colgroup, dd, details, dialog, dir, div, dl, dt, fieldset, figcaption, figure, footer, form, frame, frameset, h1, head, header, hr, html, legend, li, link, main, menu, menuitem, meta, nav, noframes, ol, optgroup, option, p, param, pre, section, source, title, summary, table, tbody, td, tfoot, th, thead, title, tr, track, ul";

    @NotNull
    private static final String d = "[a-zA-Z][a-zA-Z0-9-]*";

    @NotNull
    private static final String e = "[A-Za-z:_][A-Za-z0-9_.:-]*";

    @NotNull
    private static final String f = "\\s*=\\s*(?:[^ \"'=<>`]+|'[^']*'|\"[^\"]*\")";

    @NotNull
    private static final String g;

    @NotNull
    private static final String h;

    @NotNull
    private static final String i;

    @NotNull
    private static final List<kotlin.Pair<Regex, Regex>> j;

    @NotNull
    private static final Regex k;

    /* JADX INFO: renamed from: fp0.f$a, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Pair;", "Lkotlin/text/Regex;", "it", "", "a", "(Lkotlin/Pair;)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 7, 0})
    static final class Pair extends Lambda implements Function1<kotlin.Pair<? extends Regex, ? extends Regex>, CharSequence> {
        public static final Pair l = new Pair();

        Pair() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(kotlin.Pair<Regex, Regex> pair) {
            Intrinsics.checkNotNullParameter(pair, "it");
            return '(' + ((Regex) pair.getFirst()).getPattern() + ')';
        }
    }

    static {
        String str = "\\s+[A-Za-z:_][A-Za-z0-9_.:-]*(?:\\s*=\\s*(?:[^ \"'=<>`]+|'[^']*'|\"[^\"]*\"))?";
        g = str;
        String str2 = "<[a-zA-Z][a-zA-Z0-9-]*(?:" + str + ")*\\s*/?>";
        h = str2;
        String str3 = "</[a-zA-Z][a-zA-Z0-9-]*\\s*>";
        i = str3;
        RegexOption regexOption = RegexOption.IGNORE_CASE;
        List<kotlin.Pair<Regex, Regex>> listListOf = CollectionsKt.listOf(new kotlin.Pair[]{new kotlin.Pair(new Regex("<(?:script|pre|style)(?: |>|$)", regexOption), new Regex("</(?:script|style|pre)>", regexOption)), new kotlin.Pair(new Regex("<!--"), new Regex("-->")), new kotlin.Pair(new Regex("<\\?"), new Regex("\\?>")), new kotlin.Pair(new Regex("<![A-Z]"), new Regex(">")), new kotlin.Pair(new Regex("<!\\[CDATA\\["), new Regex("\\]\\]>")), new kotlin.Pair(new Regex("</?(?:" + StringsKt.replace$default("address, article, aside, base, basefont, blockquote, body, caption, center, col, colgroup, dd, details, dialog, dir, div, dl, dt, fieldset, figcaption, figure, footer, form, frame, frameset, h1, head, header, hr, html, legend, li, link, main, menu, menuitem, meta, nav, noframes, ol, optgroup, option, p, param, pre, section, source, title, summary, table, tbody, td, tfoot, th, thead, title, tr, track, ul", ", ", "|", false, 4, (Object) null) + ")(?: |/?>|$)", regexOption), (Object) null), new kotlin.Pair(new Regex("(?:" + str2 + '|' + str3 + ")(?: |$)"), (Object) null)});
        j = listListOf;
        StringBuilder sb = new StringBuilder();
        sb.append("^(");
        sb.append(CollectionsKt.joinToString$default(listListOf, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Pair.l, 30, (Object) null));
        sb.append(')');
        k = new Regex(sb.toString());
    }

    private final int c(c.a pos, b constraints) {
        MatchResult matchResultFind$default;
        d.Companion companion = d.INSTANCE;
        if (!companion.a(pos, constraints)) {
            return -1;
        }
        CharSequence charSequenceD = pos.d();
        int iC = d.Companion.c(companion, charSequenceD, 0, 2, null);
        if (iC >= charSequenceD.length() || charSequenceD.charAt(iC) != '<' || (matchResultFind$default = Regex.find$default(k, charSequenceD.subSequence(iC, charSequenceD.length()).toString(), 0, 2, (Object) null)) == null) {
            return -1;
        }
        a aVar = a.a;
        int size = matchResultFind$default.getGroups().size();
        List<kotlin.Pair<Regex, Regex>> list = j;
        if (!(size == list.size() + 2)) {
            throw new qo0.d("There are some excess capturing groups probably!");
        }
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (matchResultFind$default.getGroups().get(i2 + 2) != null) {
                return i2;
            }
        }
        a aVar2 = a.a;
        throw new qo0.d("Match found but all groups are empty!");
    }

    @Override // dp0.d
    public boolean a(@NotNull c.a pos, @NotNull b constraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(constraints, CryptoServicesPermission.CONSTRAINTS);
        int iC = c(pos, constraints);
        return iC >= 0 && iC < 6;
    }

    @Override // dp0.d
    @NotNull
    public List<dp0.b> b(@NotNull c.a pos, @NotNull g productionHolder, @NotNull e.a stateInfo) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(productionHolder, "productionHolder");
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        int iC = c(pos, stateInfo.getCurrentConstraints());
        return iC != -1 ? CollectionsKt.listOf(new ep0.f(stateInfo.getCurrentConstraints(), productionHolder, (Regex) j.get(iC).getSecond(), pos)) : CollectionsKt.emptyList();
    }
}
