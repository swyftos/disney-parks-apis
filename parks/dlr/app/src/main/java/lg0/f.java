package lg0;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002rg0.C0106c;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001aÓ\u0004\u0010!\u001a\u00020 2\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\u0018\b\u0002\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004j\u0002`\u00062\"\b\u0002\u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001cj\u0004\u0018\u0001`\u001e¢\u0006\u0004\b!\u0010\"*\"\u0010#\"\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u00042\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004*.\u0010$\"\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u001c2\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u001c¨\u0006%"}, d2 = {"Llg0/d;", "", "b", "(Llg0/d;)Ljava/lang/String;", "Lkotlin/Function1;", "", "Lcom/mikepenz/markdown/compose/components/MarkdownComponent;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "eol", "codeFence", "codeBlock", "heading1", "heading2", "heading3", "heading4", "heading5", "heading6", "setextHeading1", "setextHeading2", "blockQuote", "paragraph", "orderedList", "unorderedList", "image", "linkDefinition", "horizontalRule", "table", "checkbox", "Lkotlin/Function2;", "Lqo0/a;", "Lcom/mikepenz/markdown/compose/components/CustomMarkdownComponent;", ComposeSessionReplayConstants.Modes.CUSTOM, "Llg0/e;", "c", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;)Llg0/e;", "MarkdownComponent", "CustomMarkdownComponent", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(MarkdownComponentModel markdownComponentModel) {
        return C0106c.c(markdownComponentModel.getNode(), markdownComponentModel.getContent());
    }

    @NotNull
    public static final e c(@NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function3, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function4, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function5, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function6, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function7, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function8, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function9, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function10, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function11, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function12, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function13, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function14, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function15, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function16, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function17, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function18, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function19, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function20, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function21, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function22, @NotNull Function3<? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function23, @Nullable Function4<? super qo0.a, ? super MarkdownComponentModel, ? super m, ? super Integer, Unit> function24) {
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
        return new c(function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function22, function23, function24);
    }

    public static /* synthetic */ e d(Function3 function3, Function3 function4, Function3 function5, Function3 function6, Function3 function7, Function3 function8, Function3 function9, Function3 function10, Function3 function11, Function3 function12, Function3 function13, Function3 function14, Function3 function15, Function3 function16, Function3 function17, Function3 function18, Function3 function19, Function3 function20, Function3 function21, Function3 function22, Function3 function23, Function4 function24, int i, Object obj) {
        Function3 function3U = (i & 1) != 0 ? b.a.u() : function3;
        Function3 function3F = (i & 2) != 0 ? b.a.f() : function4;
        Function3 function3D = (i & 4) != 0 ? b.a.d() : function5;
        Function3 function3C = (i & 8) != 0 ? b.a.c() : function6;
        Function3 function3G = (i & 16) != 0 ? b.a.g() : function7;
        Function3 function3H = (i & 32) != 0 ? b.a.h() : function8;
        Function3 function3I = (i & 64) != 0 ? b.a.i() : function9;
        Function3 function3J = (i & Gestures.TYPE_LONG_PRESS) != 0 ? b.a.j() : function10;
        Function3 function3K = (i & 256) != 0 ? b.a.k() : function11;
        Function3 function3L = (i & 512) != 0 ? b.a.l() : function12;
        Function3 function3R = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? b.a.r() : function13;
        Function3 function3S = (i & 2048) != 0 ? b.a.s() : function14;
        Function3 function3A = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? b.a.a() : function15;
        Function3 function3Q = (i & 8192) != 0 ? b.a.q() : function16;
        Function3 function3P = (i & 16384) != 0 ? b.a.p() : function17;
        Function3 function3V = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? b.a.v() : function18;
        Function3 function3N = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? b.a.n() : function19;
        Function3 function3T = (i & 131072) != 0 ? a.a.t() : function20;
        Function3 function3M = (i & 262144) != 0 ? b.a.m() : function21;
        Function3 function3T2 = (i & 524288) != 0 ? b.a.t() : function22;
        Function3 function3B = (i & 1048576) != 0 ? b.a.b() : function23;
        if ((i & 2097152) != 0) {
            function24 = b.a.e();
        }
        return c(function3U, function3F, function3D, function3C, function3G, function3H, function3I, function3J, function3K, function3L, function3R, function3S, function3A, function3Q, function3P, function3V, function3N, function3T, function3M, function3T2, function3B, function24);
    }
}
