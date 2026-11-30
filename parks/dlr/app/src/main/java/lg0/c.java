package lg0;

import com.disney.wdpro.ma.orion.cms.dynamicdata.pam.jam.OrionJamPurchaseModalScreenContent;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0002\u0018\u00002\u00020\u0001B¡\u0004\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005\u0012 \u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001bj\u0004\u0018\u0001`\u001d¢\u0006\u0004\b\u001f\u0010 R*\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b%\u0010$R*\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010$R*\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010$R*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b/\u0010$R*\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b+\u0010$R*\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b0\u0010$R*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010\"\u001a\u0004\b1\u0010$R*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010$R*\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010\"\u001a\u0004\b'\u0010$R*\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010\"\u001a\u0004\b)\u0010$R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u0010\"\u001a\u0004\b4\u0010$R*\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b5\u0010$R*\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b7\u0010$R0\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b5\u0010\"\u0012\u0004\b8\u00109\u001a\u0004\b-\u0010$R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b2\u0010$R*\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b!\u0010$R*\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010\"\u001a\u0004\b6\u0010$R4\u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001bj\u0004\u0018\u0001`\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, d2 = {"Llg0/c;", "Llg0/e;", "Lkotlin/Function1;", "Llg0/d;", "", "Lcom/mikepenz/markdown/compose/components/MarkdownComponent;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "eol", "codeFence", "codeBlock", "heading1", "heading2", "heading3", "heading4", "heading5", "heading6", "setextHeading1", "setextHeading2", "blockQuote", "paragraph", "orderedList", "unorderedList", "image", "linkDefinition", "horizontalRule", "table", "checkbox", "Lkotlin/Function2;", "Lqo0/a;", "Lcom/mikepenz/markdown/compose/components/CustomMarkdownComponent;", ComposeSessionReplayConstants.Modes.CUSTOM, "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;)V", "a", "Lkotlin/jvm/functions/Function3;", "getText", "()Lkotlin/jvm/functions/Function3;", "b", "p", "c", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "d", "e", "f", "j", "g", "i", "h", "k", "n", "l", "m", "o", "r", "q", "getImage", "getLinkDefinition$annotations", "()V", "t", "u", "v", "Lkotlin/jvm/functions/Function4;", "getCustom", "()Lkotlin/jvm/functions/Function4;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c implements e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> eol;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> codeFence;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> codeBlock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading2;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading3;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading4;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading5;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> heading6;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> setextHeading1;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> setextHeading2;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> blockQuote;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> paragraph;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> orderedList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> unorderedList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> image;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> linkDefinition;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> horizontalRule;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> table;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final Function3<MarkdownComponentModel, m, Integer, Unit> checkbox;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    private final Function4<qo0.a, MarkdownComponentModel, m, Integer, Unit> custom;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function3, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function4, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function5, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function6, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function7, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function8, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function9, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function10, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function11, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function12, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function13, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function14, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function15, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function16, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function17, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function18, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function19, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function20, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function21, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function22, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function23, @Nullable Function4<? super qo0.a, ? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function24) {
        Intrinsics.checkNotNullParameter(function3, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        Intrinsics.checkNotNullParameter(function4, "eol");
        Intrinsics.checkNotNullParameter(function5, "codeFence");
        Intrinsics.checkNotNullParameter(function6, "codeBlock");
        Intrinsics.checkNotNullParameter(function7, "heading1");
        Intrinsics.checkNotNullParameter(function8, "heading2");
        Intrinsics.checkNotNullParameter(function9, "heading3");
        Intrinsics.checkNotNullParameter(function10, "heading4");
        Intrinsics.checkNotNullParameter(function11, "heading5");
        Intrinsics.checkNotNullParameter(function12, "heading6");
        Intrinsics.checkNotNullParameter(function13, "setextHeading1");
        Intrinsics.checkNotNullParameter(function14, "setextHeading2");
        Intrinsics.checkNotNullParameter(function15, "blockQuote");
        Intrinsics.checkNotNullParameter(function16, "paragraph");
        Intrinsics.checkNotNullParameter(function17, "orderedList");
        Intrinsics.checkNotNullParameter(function18, "unorderedList");
        Intrinsics.checkNotNullParameter(function19, "image");
        Intrinsics.checkNotNullParameter(function20, "linkDefinition");
        Intrinsics.checkNotNullParameter(function21, "horizontalRule");
        Intrinsics.checkNotNullParameter(function22, "table");
        Intrinsics.checkNotNullParameter(function23, "checkbox");
        this.text = function3;
        this.eol = function4;
        this.codeFence = function5;
        this.codeBlock = function6;
        this.heading1 = function7;
        this.heading2 = function8;
        this.heading3 = function9;
        this.heading4 = function10;
        this.heading5 = function11;
        this.heading6 = function12;
        this.setextHeading1 = function13;
        this.setextHeading2 = function14;
        this.blockQuote = function15;
        this.paragraph = function16;
        this.orderedList = function17;
        this.unorderedList = function18;
        this.image = function19;
        this.linkDefinition = function20;
        this.horizontalRule = function21;
        this.table = function22;
        this.checkbox = function23;
        this.custom = function24;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> a() {
        return this.table;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> b() {
        return this.codeBlock;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> c() {
        return this.blockQuote;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> d() {
        return this.paragraph;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> e() {
        return this.heading1;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> f() {
        return this.heading5;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> g() {
        return this.linkDefinition;
    }

    @Override // lg0.e
    @Nullable
    public Function4<qo0.a, MarkdownComponentModel, m, Integer, Unit> getCustom() {
        return this.custom;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> getImage() {
        return this.image;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> getText() {
        return this.text;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> h() {
        return this.heading4;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> i() {
        return this.heading3;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> j() {
        return this.heading2;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> k() {
        return this.heading6;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> l() {
        return this.horizontalRule;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> m() {
        return this.setextHeading2;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> n() {
        return this.setextHeading1;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> o() {
        return this.orderedList;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> p() {
        return this.eol;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> q() {
        return this.checkbox;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> r() {
        return this.unorderedList;
    }

    @Override // lg0.e
    @NotNull
    public Function3<MarkdownComponentModel, m, Integer, Unit> s() {
        return this.codeFence;
    }
}
