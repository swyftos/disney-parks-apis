package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import g3.a0;
import g3.n;
import g3.o;
import g3.p;
import g3.v;
import j3.a3;
import j3.b3;
import j3.g3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import n3.e0;
import n3.m;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import u3.j;
import x3.x;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001:\u0001]B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010*J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001e2\u0006\u00100\u001a\u00020\u0001H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001e2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u000204H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000204H\u0016¢\u0006\u0004\b;\u0010:J\u0019\u0010<\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b<\u0010=J'\u0010@\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0010H\u0004¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0010¢\u0006\u0004\bB\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010ER\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010F\u001a\u0004\bG\u0010(\"\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010O\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010P\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010KR\u0014\u0010Q\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010KR\u0014\u0010R\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010KR\u0014\u0010S\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010KR\u001a\u0010U\u001a\u00020T8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010*¨\u0006^"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Lg3/v;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Lg3/v;Lcom/newrelic/agent/android/AgentConfiguration;)V", "Lj3/a3;", "layoutInput", "", "extractTextFromSemantics", "(Lj3/a3;)Ljava/lang/String;", "node", "", "shouldMaskComposeText", "(Lg3/v;)Z", "Lj3/g3;", "textStyle", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy$TextStyling;", "extractTextStyling", "(Lj3/g3;)Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy$TextStyling;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cssBuilder", "", "generateTextCss", "(Ljava/lang/StringBuilder;)V", "", "getSubviews", "()Ljava/util/List;", "subviews", "setSubviews", "(Ljava/util/List;)V", "", "getViewDetails", "()Ljava/lang/Object;", "shouldRecordSubviews", "()Z", "getCssSelector", "()Ljava/lang/String;", "generateCssDescription", "generateInlineCss", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "getViewId", "()I", "getParentViewId", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Z", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "shouldMask", "getMaskedTextIfNeeded", "(Lg3/v;Ljava/lang/String;Z)Ljava/lang/String;", "isEditableText", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "Lg3/v;", "Ljava/util/List;", "Z", "getShouldRecordSubviews", "setShouldRecordSubviews", "(Z)V", "labelText", "Ljava/lang/String;", "", "fontSize", "F", "fontFamily", "textColor", "textAlign", "fontWeight", "fontStyle", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "formattedFontSize$delegate", "Lkotlin/Lazy;", "getFormattedFontSize", "formattedFontSize", "TextStyling", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public class ComposeTextViewThingy implements SessionReplayViewThingyInterface {
    public static final int $stable = 8;

    @NotNull
    private final String fontFamily;
    private final float fontSize;

    @NotNull
    private final String fontStyle;

    @NotNull
    private final String fontWeight;

    /* JADX INFO: renamed from: formattedFontSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy formattedFontSize;

    @NotNull
    private final String labelText;

    @NotNull
    private final v semanticsNode;

    @NotNull
    private final SessionReplayConfiguration sessionReplayConfiguration;
    private boolean shouldRecordSubviews;

    @NotNull
    private List<? extends SessionReplayViewThingyInterface> subviews;

    @NotNull
    private final String textAlign;

    @NotNull
    private final String textColor;

    @NotNull
    private final ComposeViewDetails viewDetails;

    public ComposeTextViewThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull v vVar, @NotNull AgentConfiguration agentConfiguration) {
        Function1 function1A;
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(vVar, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        this.semanticsNode = vVar;
        this.subviews = CollectionsKt.emptyList();
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        Intrinsics.checkNotNullExpressionValue(sessionReplayConfiguration, "agentConfiguration.sessionReplayConfiguration");
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        ArrayList arrayList = new ArrayList();
        g3.a aVar = (g3.a) p.a(vVar.p(), n.a.i());
        if (aVar != null && (function1A = aVar.a()) != null) {
        }
        b3 b3Var = (b3) CollectionsKt.firstOrNull(arrayList);
        a3 a3VarL = b3Var != null ? b3Var.l() : null;
        g3 g3VarI = a3VarL != null ? a3VarL.i() : null;
        this.labelText = getMaskedTextIfNeeded(vVar, extractTextFromSemantics(a3VarL), shouldMaskComposeText(vVar));
        TextStyling textStylingExtractTextStyling = extractTextStyling(g3VarI);
        this.fontSize = textStylingExtractTextStyling.getFontSize();
        this.fontFamily = textStylingExtractTextStyling.getFontFamily();
        this.textColor = textStylingExtractTextStyling.getTextColor();
        this.textAlign = textStylingExtractTextStyling.getTextAlign();
        this.fontStyle = textStylingExtractTextStyling.getFontStyle();
        this.fontWeight = textStylingExtractTextStyling.getFontWeight();
        this.formattedFontSize = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy$formattedFontSize$2
            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Arrays.copyOf(new Object[]{Float.valueOf(this.this$0.fontSize)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                return str;
            }
        });
    }

    private final String extractTextFromSemantics(a3 layoutInput) {
        return String.valueOf(layoutInput != null ? layoutInput.j() : null);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0136  */
    /* JADX WARN: Code duplicated, block: B:74:0x0142  */
    /* JADX WARN: Code duplicated, block: B:75:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e  */
    private final TextStyling extractTextStyling(g3 textStyle) {
        String str;
        String str2;
        String str3;
        z zVarM;
        int iA;
        boolean zF;
        j jVarZ;
        float fH = 14.0f;
        if (textStyle != null) {
            long jL = textStyle.l();
            long jG = x3.v.g(jL);
            x.a aVar = x.b;
            if (x.g(jG, aVar.b())) {
                fH = x3.v.h(jL);
            } else if (x.g(jG, aVar.a())) {
                fH = x3.v.h(jL) * 16.0f;
            }
        }
        float f = fH;
        String str4 = "left";
        if (textStyle != null && (jVarZ = textStyle.z()) != null) {
            int iN = jVarZ.n();
            j.a aVar2 = j.b;
            if (j.k(iN, aVar2.a())) {
                str4 = ComposeSessionReplayConstants.CSS.CENTER;
            } else {
                if (j.k(iN, aVar2.b()) ? true : j.k(iN, aVar2.e())) {
                    str4 = ComposeSessionReplayConstants.CSS.RIGHT;
                } else if (!j.k(iN, aVar2.f())) {
                    j.k(iN, aVar2.d());
                }
            }
        }
        String str5 = str4;
        String strSubstring = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
        if (textStyle != null) {
            String hexString = Integer.toHexString(k0.j(i0.n(textStyle.h())));
            if (hexString.length() > 2) {
                Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                strSubstring = hexString.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
        }
        String str6 = strSubstring;
        m mVarJ = textStyle != null ? textStyle.j() : null;
        m.a aVar3 = m.b;
        if (Intrinsics.areEqual(mVarJ, aVar3.e())) {
            str = ComposeSessionReplayConstants.CSS.SERIF;
        } else if (Intrinsics.areEqual(mVarJ, aVar3.c())) {
            str = ComposeSessionReplayConstants.CSS.MONOSPACE;
        } else {
            str = Intrinsics.areEqual(mVarJ, aVar3.a()) ? ComposeSessionReplayConstants.CSS.CURSIVE : ComposeSessionReplayConstants.CSS.SANS_SERIF;
        }
        String str7 = str;
        e0 e0VarO = textStyle != null ? textStyle.o() : null;
        e0.a aVar4 = e0.b;
        boolean zAreEqual = Intrinsics.areEqual(e0VarO, aVar4.b());
        String str8 = ComposeSessionReplayConstants.CSS.NORMAL;
        if (zAreEqual) {
            str3 = ComposeSessionReplayConstants.CSS.BOLD;
        } else if (Intrinsics.areEqual(e0VarO, aVar4.d())) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT;
        } else if (Intrinsics.areEqual(e0VarO, aVar4.e())) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM;
        } else if (Intrinsics.areEqual(e0VarO, aVar4.g())) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD;
        } else {
            if (!Intrinsics.areEqual(e0VarO, aVar4.c())) {
                if (Intrinsics.areEqual(e0VarO, aVar4.a())) {
                    str3 = ComposeSessionReplayConstants.CSS.WEIGHT_BLACK;
                } else {
                    str2 = ComposeSessionReplayConstants.CSS.NORMAL;
                }
                zVarM = textStyle != null ? textStyle.m() : null;
                iA = z.b.a();
                if (zVarM == null) {
                    zF = false;
                } else {
                    zF = z.f(zVarM.i(), iA);
                }
                if (zF) {
                    str8 = ComposeSessionReplayConstants.CSS.ITALIC;
                }
                return new TextStyling(f, str7, str6, str5, str8, str2);
            }
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD;
        }
        str2 = str3;
        if (textStyle != null) {
        }
        iA = z.b.a();
        if (zVarM == null) {
            zF = false;
        } else {
            zF = z.f(zVarM.i(), iA);
        }
        if (zF) {
            str8 = ComposeSessionReplayConstants.CSS.ITALIC;
        }
        return new TextStyling(f, str7, str6, str5, str8, str2);
    }

    private final void generateTextCss(StringBuilder cssBuilder) {
        cssBuilder.append("white-space: pre-wrap;overflow: hidden;text-overflow: ellipsis;");
        cssBuilder.append(Constants.WHITE_SPACE_STRING);
        cssBuilder.append("font-size: ");
        cssBuilder.append(getFormattedFontSize());
        cssBuilder.append("px; ");
        cssBuilder.append("color: #");
        cssBuilder.append(this.textColor);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("text-align: ");
        cssBuilder.append(this.textAlign);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("font-family: ");
        cssBuilder.append(this.fontFamily);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("font-style: ");
        cssBuilder.append(this.fontStyle);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("font-weight: ");
        cssBuilder.append(this.fontWeight);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
    }

    private final String getFormattedFontSize() {
        return (String) this.formattedFontSize.getValue();
    }

    private final boolean shouldMaskComposeText(v node) {
        o oVarP = node.p();
        a0 a0Var = a0.a;
        if (oVarP.g(a0Var.B())) {
            return true;
        }
        boolean zG = node.p().g(a0Var.g());
        SessionReplayConfiguration sessionReplayConfiguration = this.sessionReplayConfiguration;
        return zG ? sessionReplayConfiguration.isMaskUserInputText() : sessionReplayConfiguration.isMaskApplicationText();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map = rRWebElementNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map, "viewNode.attributes.metadata");
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return CollectionsKt.listOf(new RRWebMutationData.AddRecord[]{new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId()))});
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateTextCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @Nullable
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        String str;
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof ComposeTextViewThingy) && hasChanged(other)) {
            HashMap map = new HashMap(10);
            ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
            ComposeViewDetails composeViewDetails = composeTextViewThingy.viewDetails;
            if (!Intrinsics.areEqual(this.viewDetails.frame, composeViewDetails.frame)) {
                map.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
                map.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
                map.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
                map.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
                map.put(ComposeSessionReplayConstants.CSS.LINE_HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            }
            if (!Intrinsics.areEqual(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor) && (str = composeViewDetails.backgroundColor) != null) {
                map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
            }
            if (!Intrinsics.areEqual(this.textColor, composeTextViewThingy.textColor)) {
                map.put("color", '#' + composeTextViewThingy.textColor);
            }
            if (!Intrinsics.areEqual(this.fontFamily, composeTextViewThingy.fontFamily)) {
                map.put(ComposeSessionReplayConstants.CSS.FONT_FAMILY, composeTextViewThingy.fontFamily);
            }
            if (!Intrinsics.areEqual(this.fontStyle, composeTextViewThingy.fontStyle)) {
                map.put(ComposeSessionReplayConstants.CSS.FONT_STYLE, composeTextViewThingy.fontStyle);
            }
            if (!Intrinsics.areEqual(this.fontWeight, composeTextViewThingy.fontWeight)) {
                map.put(ComposeSessionReplayConstants.CSS.FONT_WEIGHT, composeTextViewThingy.fontWeight);
            }
            if (!Intrinsics.areEqual(this.textAlign, composeTextViewThingy.textAlign)) {
                map.put(ComposeSessionReplayConstants.CSS.TEXT_ALIGN, composeTextViewThingy.textAlign);
            }
            float f = this.fontSize;
            float f2 = composeTextViewThingy.fontSize;
            if (f != f2) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                map.put(ComposeSessionReplayConstants.CSS.FONT_SIZE, str2);
            }
            if (this.viewDetails.isHidden() != composeTextViewThingy.viewDetails.isHidden()) {
                map.put("visibility", composeTextViewThingy.viewDetails.isHidden() ? "hidden" : "visible");
            }
            ArrayList arrayList = new ArrayList(2);
            Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
            attributes.metadata = map;
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
            if (!Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText)) {
                arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, composeTextViewThingy.labelText));
            }
            if (map.isEmpty() && Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText)) {
                return null;
            }
            return arrayList;
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(Constants.WHITE_SPACE_STRING);
        generateTextCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, CollectionsKt.arrayListOf(new RRWebNode[]{new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId())}));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        Intrinsics.checkNotNullExpressionValue(cssSelector, "viewDetails.cssSelector");
        return cssSelector;
    }

    @NotNull
    protected final String getMaskedTextIfNeeded(@NotNull v node, @NotNull String text, boolean shouldMask) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        if (text.length() == 0) {
            return text;
        }
        String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
        return ((!shouldMask || (this.sessionReplayConfiguration.getMode().equals(ComposeSessionReplayConstants.Modes.CUSTOM) && effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.UNMASK))) && (shouldMask || !effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.MASK))) ? text : StringsKt.repeat(ComposeSessionReplayConstants.Masking.MASK_CHARACTER, text.length());
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @NotNull
    protected final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public List<SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @Nullable
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(@Nullable SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeTextViewThingy)) {
            ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
            if (Intrinsics.areEqual(this.viewDetails, composeTextViewThingy.viewDetails) && Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText) && this.fontSize == composeTextViewThingy.fontSize && Intrinsics.areEqual(this.textColor, composeTextViewThingy.textColor) && Intrinsics.areEqual(this.textAlign, composeTextViewThingy.textAlign) && Intrinsics.areEqual(this.fontFamily, composeTextViewThingy.fontFamily) && Intrinsics.areEqual(this.fontStyle, composeTextViewThingy.fontStyle) && Intrinsics.areEqual(this.fontWeight, composeTextViewThingy.fontWeight)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEditableText() {
        return this.semanticsNode.p().g(a0.a.g());
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(@NotNull List<? extends SessionReplayViewThingyInterface> subviews) {
        Intrinsics.checkNotNullParameter(subviews, "subviews");
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy$TextStyling;", "", "fontSize", "", "fontFamily", "", "textColor", "textAlign", "fontStyle", "fontWeight", "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getFontSize", "()F", "getFontStyle", "getFontWeight", "getTextAlign", "getTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
    private static final /* data */ class TextStyling {

        @NotNull
        private final String fontFamily;
        private final float fontSize;

        @NotNull
        private final String fontStyle;

        @NotNull
        private final String fontWeight;

        @NotNull
        private final String textAlign;

        @NotNull
        private final String textColor;

        public TextStyling(float f, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "fontFamily");
            Intrinsics.checkNotNullParameter(str2, "textColor");
            Intrinsics.checkNotNullParameter(str3, "textAlign");
            Intrinsics.checkNotNullParameter(str4, "fontStyle");
            Intrinsics.checkNotNullParameter(str5, "fontWeight");
            this.fontSize = f;
            this.fontFamily = str;
            this.textColor = str2;
            this.textAlign = str3;
            this.fontStyle = str4;
            this.fontWeight = str5;
        }

        public static /* synthetic */ TextStyling copy$default(TextStyling textStyling, float f, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                f = textStyling.fontSize;
            }
            if ((i & 2) != 0) {
                str = textStyling.fontFamily;
            }
            if ((i & 4) != 0) {
                str2 = textStyling.textColor;
            }
            if ((i & 8) != 0) {
                str3 = textStyling.textAlign;
            }
            if ((i & 16) != 0) {
                str4 = textStyling.fontStyle;
            }
            if ((i & 32) != 0) {
                str5 = textStyling.fontWeight;
            }
            String str6 = str4;
            String str7 = str5;
            return textStyling.copy(f, str, str2, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getFontSize() {
            return this.fontSize;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFontFamily() {
            return this.fontFamily;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextColor() {
            return this.textColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFontStyle() {
            return this.fontStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFontWeight() {
            return this.fontWeight;
        }

        @NotNull
        public final TextStyling copy(float fontSize, @NotNull String fontFamily, @NotNull String textColor, @NotNull String textAlign, @NotNull String fontStyle, @NotNull String fontWeight) {
            Intrinsics.checkNotNullParameter(fontFamily, "fontFamily");
            Intrinsics.checkNotNullParameter(textColor, "textColor");
            Intrinsics.checkNotNullParameter(textAlign, "textAlign");
            Intrinsics.checkNotNullParameter(fontStyle, "fontStyle");
            Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
            return new TextStyling(fontSize, fontFamily, textColor, textAlign, fontStyle, fontWeight);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextStyling)) {
                return false;
            }
            TextStyling textStyling = (TextStyling) other;
            return Intrinsics.areEqual(Float.valueOf(this.fontSize), Float.valueOf(textStyling.fontSize)) && Intrinsics.areEqual(this.fontFamily, textStyling.fontFamily) && Intrinsics.areEqual(this.textColor, textStyling.textColor) && Intrinsics.areEqual(this.textAlign, textStyling.textAlign) && Intrinsics.areEqual(this.fontStyle, textStyling.fontStyle) && Intrinsics.areEqual(this.fontWeight, textStyling.fontWeight);
        }

        @NotNull
        public final String getFontFamily() {
            return this.fontFamily;
        }

        public final float getFontSize() {
            return this.fontSize;
        }

        @NotNull
        public final String getFontStyle() {
            return this.fontStyle;
        }

        @NotNull
        public final String getFontWeight() {
            return this.fontWeight;
        }

        @NotNull
        public final String getTextAlign() {
            return this.textAlign;
        }

        @NotNull
        public final String getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.fontSize) * 31) + this.fontFamily.hashCode()) * 31) + this.textColor.hashCode()) * 31) + this.textAlign.hashCode()) * 31) + this.fontStyle.hashCode()) * 31) + this.fontWeight.hashCode();
        }

        @NotNull
        public String toString() {
            return "TextStyling(fontSize=" + this.fontSize + ", fontFamily=" + this.fontFamily + ", textColor=" + this.textColor + ", textAlign=" + this.textAlign + ", fontStyle=" + this.fontStyle + ", fontWeight=" + this.fontWeight + ')';
        }

        public /* synthetic */ TextStyling(float f, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, str, str2, str3, (i & 16) != 0 ? ComposeSessionReplayConstants.CSS.NORMAL : str4, (i & 32) != 0 ? ComposeSessionReplayConstants.CSS.NORMAL : str5);
        }
    }
}
