package lg0;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R'\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000bR'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0010\u0010\u000bR'\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\r\u0010\u000bR'\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u0014\u0010\u000bR'\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0016\u0010\u000bR'\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0018\u0010\u000bR'\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u001a\u0010\u000bR'\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\t\u001a\u0004\b\u001c\u0010\u000bR'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001e\u0010\u000bR'\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b \u0010\u000bR'\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\t\u001a\u0004\b#\u0010\u000bR'\u0010'\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b%\u0010\t\u001a\u0004\b&\u0010\u000bR'\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b)\u0010\u000bR'\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b+\u0010\t\u001a\u0004\b+\u0010\u000bR'\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b)\u0010\t\u001a\u0004\b-\u0010\u000bR'\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b \u0010\t\u001a\u0004\b%\u0010\u000bR0\u00101\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\t\u0012\u0004\b0\u0010\u0003\u001a\u0004\b(\u0010\u000bR'\u00103\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b2\u0010\t\u001a\u0004\b\"\u0010\u000bR'\u00104\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b2\u0010\u000bR'\u00105\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b-\u0010\t\u001a\u0004\b\b\u0010\u000bR1\u0010<\u001a\u001c\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u000106j\u0004\u0018\u0001`88\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b\u0012\u0010;¨\u0006="}, d2 = {"Llg0/b;", "", "<init>", "()V", "Lkotlin/Function1;", "Llg0/d;", "", "Lcom/mikepenz/markdown/compose/components/MarkdownComponent;", "b", "Lkotlin/jvm/functions/Function3;", "u", "()Lkotlin/jvm/functions/Function3;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "c", "f", "eol", "d", "codeFence", "e", "codeBlock", "g", "heading1", "h", "heading2", "i", "heading3", "j", "heading4", "k", "heading5", "l", "heading6", "r", "setextHeading1", "m", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "setextHeading2", "n", "a", "blockQuote", "o", "q", "paragraph", "p", "orderedList", "v", "unorderedList", "image", "getLinkDefinition$annotations", "linkDefinition", "t", "horizontalRule", "table", "checkbox", "Lkotlin/Function2;", "Lqo0/a;", "Lcom/mikepenz/markdown/compose/components/CustomMarkdownComponent;", "w", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", ComposeSessionReplayConstants.Modes.CUSTOM, "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> eol;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> codeFence;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> codeBlock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading1;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading2;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading3;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading4;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading5;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> heading6;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> setextHeading1;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> setextHeading2;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> blockQuote;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> paragraph;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> orderedList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> unorderedList;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> image;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> linkDefinition;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> horizontalRule;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> table;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    private static final Function3<MarkdownComponentModel, m, Integer, Unit> checkbox;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    private static final Function4<qo0.a, MarkdownComponentModel, m, Integer, Unit> custom = null;

    static {
        a aVar = a.a;
        text = aVar.q();
        eol = aVar.r();
        codeFence = aVar.k();
        codeBlock = aVar.n();
        heading1 = aVar.j();
        heading2 = aVar.s();
        heading3 = aVar.m();
        heading4 = aVar.e();
        heading5 = aVar.h();
        heading6 = aVar.u();
        setextHeading1 = aVar.v();
        setextHeading2 = aVar.p();
        blockQuote = aVar.c();
        paragraph = aVar.g();
        orderedList = aVar.a();
        unorderedList = aVar.f();
        image = aVar.o();
        linkDefinition = aVar.d();
        horizontalRule = aVar.l();
        table = aVar.i();
        checkbox = aVar.b();
    }

    private b() {
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> a() {
        return blockQuote;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> b() {
        return checkbox;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> c() {
        return codeBlock;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> d() {
        return codeFence;
    }

    @Nullable
    public final Function4<qo0.a, MarkdownComponentModel, m, Integer, Unit> e() {
        return custom;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> f() {
        return eol;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> g() {
        return heading1;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> h() {
        return heading2;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> i() {
        return heading3;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> j() {
        return heading4;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> k() {
        return heading5;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> l() {
        return heading6;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> m() {
        return horizontalRule;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> n() {
        return image;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> o() {
        return linkDefinition;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> p() {
        return orderedList;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> q() {
        return paragraph;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> r() {
        return setextHeading1;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> s() {
        return setextHeading2;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> t() {
        return table;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> u() {
        return text;
    }

    @NotNull
    public final Function3<MarkdownComponentModel, m, Integer, Unit> v() {
        return unorderedList;
    }
}
