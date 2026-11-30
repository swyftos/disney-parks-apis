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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001R$\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R$\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R$\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R$\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R$\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R$\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R$\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R$\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R$\u0010 \u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R$\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R*\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X§\u0004¢\u0006\f\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0007R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R$\u00102\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R.\u00108\u001a\u001c\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u000103j\u0004\u0018\u0001`58&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Llg0/e;", "", "Lkotlin/Function1;", "Llg0/d;", "", "Lcom/mikepenz/markdown/compose/components/MarkdownComponent;", "getText", "()Lkotlin/jvm/functions/Function3;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "p", "eol", OrionJamPurchaseModalScreenContent.PluralTemplates.DEFAULT_PLURAL_SUFFIX_PLURAL, "codeFence", "b", "codeBlock", "e", "heading1", "j", "heading2", "i", "heading3", "h", "heading4", "f", "heading5", "k", "heading6", "n", "setextHeading1", "m", "setextHeading2", "c", "blockQuote", "d", "paragraph", "o", "orderedList", "r", "unorderedList", "getImage", "image", "g", "getLinkDefinition$annotations", "()V", "linkDefinition", "l", "horizontalRule", "a", "table", "q", "checkbox", "Lkotlin/Function2;", "Lqo0/a;", "Lcom/mikepenz/markdown/compose/components/CustomMarkdownComponent;", "getCustom", "()Lkotlin/jvm/functions/Function4;", ComposeSessionReplayConstants.Modes.CUSTOM, "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface e {
    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> a();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> b();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> c();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> d();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> e();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> f();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> g();

    @Nullable
    Function4<qo0.a, MarkdownComponentModel, m, Integer, Unit> getCustom();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> getImage();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> getText();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> h();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> i();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> j();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> k();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> l();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> m();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> n();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> o();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> p();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> q();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> r();

    @NotNull
    Function3<MarkdownComponentModel, m, Integer, Unit> s();
}
