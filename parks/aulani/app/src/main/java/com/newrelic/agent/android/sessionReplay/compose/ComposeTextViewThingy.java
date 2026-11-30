package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ComposeTextViewThingy.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001:\u0001HB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0012\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020+0 2\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\nH\u0016J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010 2\u0006\u00101\u001a\u00020\u0001H\u0016J\b\u00102\u001a\u00020\nH\u0016J\b\u00103\u001a\u000204H\u0016J\u0014\u00105\u001a\u0002062\n\u00107\u001a\u000608j\u0002`9H\u0002J\b\u0010:\u001a\u00020\nH\u0016J \u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\n2\u0006\u0010>\u001a\u00020\u001aH\u0004J\b\u0010?\u001a\u00020-H\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010 H\u0016J\n\u0010A\u001a\u0004\u0018\u00010BH\u0016J\b\u0010C\u001a\u00020-H\u0016J\u0012\u0010D\u001a\u00020\u001a2\b\u00101\u001a\u0004\u0018\u00010\u0001H\u0016J\u0006\u0010E\u001a\u00020\u001aJ\u0016\u0010F\u001a\u0002062\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010 H\u0016J\u0010\u0010G\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u0005H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "viewDetails", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "agentConfiguration", "Lcom/newrelic/agent/android/AgentConfiguration;", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/SemanticsNode;Lcom/newrelic/agent/android/AgentConfiguration;)V", TtmlNode.ATTR_TTS_FONT_FAMILY, "", TtmlNode.ATTR_TTS_FONT_SIZE, "", TtmlNode.ATTR_TTS_FONT_STYLE, TtmlNode.ATTR_TTS_FONT_WEIGHT, "formattedFontSize", "getFormattedFontSize", "()Ljava/lang/String;", "formattedFontSize$delegate", "Lkotlin/Lazy;", "labelText", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "shouldRecordSubviews", "", "getShouldRecordSubviews", "()Z", "setShouldRecordSubviews", "(Z)V", "subviews", "", TtmlNode.ATTR_TTS_TEXT_ALIGN, "textColor", "extractTextFromSemantics", "layoutInput", "Landroidx/compose/ui/text/TextLayoutInput;", "extractTextStyling", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy$TextStyling;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "generateAdditionNodes", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "parentId", "", "generateCssDescription", "generateDifferences", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "other", "generateInlineCss", "generateRRWebNode", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateTextCss", "", "cssBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getCssSelector", "getMaskedTextIfNeeded", "node", "text", "shouldMask", "getParentViewId", "getSubviews", "getViewDetails", "", "getViewId", "hasChanged", "isEditableText", "setSubviews", "shouldMaskComposeText", "TextStyling", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public class ComposeTextViewThingy implements SessionReplayViewThingyInterface {
    public static final int $stable = 8;
    private final String fontFamily;
    private final float fontSize;
    private final String fontStyle;
    private final String fontWeight;

    /* JADX INFO: renamed from: formattedFontSize$delegate, reason: from kotlin metadata */
    private final Lazy formattedFontSize;
    private final String labelText;
    private final SemanticsNode semanticsNode;
    private final SessionReplayConfiguration sessionReplayConfiguration;
    private boolean shouldRecordSubviews;
    private List<? extends SessionReplayViewThingyInterface> subviews;
    private final String textAlign;
    private final String textColor;
    private final ComposeViewDetails viewDetails;

    public ComposeTextViewThingy(ComposeViewDetails composeViewDetails, SemanticsNode semanticsNode, AgentConfiguration agentConfiguration) {
        Function1 action;
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        this.semanticsNode = semanticsNode;
        this.subviews = CollectionsKt.emptyList();
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        Intrinsics.checkNotNullExpressionValue(sessionReplayConfiguration, "agentConfiguration.sessionReplayConfiguration");
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        ArrayList arrayList = new ArrayList();
        AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsNode.getConfig(), SemanticsActions.INSTANCE.getGetTextLayoutResult());
        if (accessibilityAction != null && (action = accessibilityAction.getAction()) != null) {
        }
        TextLayoutResult textLayoutResult = (TextLayoutResult) CollectionsKt.firstOrNull(arrayList);
        TextLayoutInput layoutInput = textLayoutResult != null ? textLayoutResult.getLayoutInput() : null;
        TextStyle style = layoutInput != null ? layoutInput.getStyle() : null;
        this.labelText = getMaskedTextIfNeeded(semanticsNode, extractTextFromSemantics(layoutInput), shouldMaskComposeText(semanticsNode));
        TextStyling textStylingExtractTextStyling = extractTextStyling(style);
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

            public final String invoke() {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Arrays.copyOf(new Object[]{Float.valueOf(this.this$0.fontSize)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                return str;
            }
        });
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    protected final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    private final String extractTextFromSemantics(TextLayoutInput layoutInput) {
        return String.valueOf(layoutInput != null ? layoutInput.getText() : null);
    }

    private final boolean shouldMaskComposeText(SemanticsNode node) {
        if (node.getConfig().contains(SemanticsProperties.INSTANCE.getPassword())) {
            return true;
        }
        boolean zContains = node.getConfig().contains(SemanticsProperties.INSTANCE.getEditableText());
        SessionReplayConfiguration sessionReplayConfiguration = this.sessionReplayConfiguration;
        return zContains ? sessionReplayConfiguration.isMaskUserInputText() : sessionReplayConfiguration.isMaskApplicationText();
    }

    private final TextStyling extractTextStyling(TextStyle textStyle) {
        String str;
        String str2;
        TextAlign textAlign;
        float f = 14.0f;
        if (textStyle != null) {
            long j = textStyle.getFontSize-XSAIIZE();
            long j2 = TextUnit.getType-UIouoOA(j);
            if (TextUnitType.equals-impl0(j2, TextUnitType.Companion.getSp-UIouoOA())) {
                f = TextUnit.getValue-impl(j);
            } else if (TextUnitType.equals-impl0(j2, TextUnitType.Companion.getEm-UIouoOA())) {
                f = TextUnit.getValue-impl(j) * 16.0f;
            }
        }
        float f2 = f;
        String str3 = "left";
        if (textStyle != null && (textAlign = textStyle.getTextAlign-buA522U()) != null) {
            int i = textAlign.unbox-impl();
            if (TextAlign.equals-impl0(i, TextAlign.Companion.getCenter-e0LSkKk())) {
                str3 = "center";
            } else {
                if (TextAlign.equals-impl0(i, TextAlign.Companion.getEnd-e0LSkKk()) ? true : TextAlign.equals-impl0(i, TextAlign.Companion.getRight-e0LSkKk())) {
                    str3 = "right";
                } else if (!TextAlign.equals-impl0(i, TextAlign.Companion.getStart-e0LSkKk())) {
                    TextAlign.equals-impl0(i, TextAlign.Companion.getLeft-e0LSkKk());
                }
            }
        }
        String str4 = str3;
        String strSubstring = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
        if (textStyle != null) {
            String hexString = Integer.toHexString(ColorKt.toArgb-8_81llA(Color.constructor-impl(textStyle.getColor-0d7_KjU())));
            if (hexString.length() > 2) {
                Intrinsics.checkNotNullExpressionValue(hexString, "colorString");
                strSubstring = hexString.substring(2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
        }
        String str5 = strSubstring;
        FontFamily fontFamily = textStyle != null ? textStyle.getFontFamily() : null;
        if (Intrinsics.areEqual(fontFamily, FontFamily.Companion.getSerif())) {
            str = "serif";
        } else if (Intrinsics.areEqual(fontFamily, FontFamily.Companion.getMonospace())) {
            str = ComposeSessionReplayConstants.CSS.MONOSPACE;
        } else {
            str = Intrinsics.areEqual(fontFamily, FontFamily.Companion.getCursive()) ? ComposeSessionReplayConstants.CSS.CURSIVE : "sans-serif";
        }
        String str6 = str;
        FontWeight fontWeight = textStyle != null ? textStyle.getFontWeight() : null;
        boolean zAreEqual = Intrinsics.areEqual(fontWeight, FontWeight.Companion.getBold());
        String str7 = ComposeSessionReplayConstants.CSS.NORMAL;
        if (zAreEqual) {
            str2 = "bold";
        } else if (Intrinsics.areEqual(fontWeight, FontWeight.Companion.getLight())) {
            str2 = ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT;
        } else if (Intrinsics.areEqual(fontWeight, FontWeight.Companion.getMedium())) {
            str2 = ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM;
        } else if (Intrinsics.areEqual(fontWeight, FontWeight.Companion.getSemiBold())) {
            str2 = ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD;
        } else if (Intrinsics.areEqual(fontWeight, FontWeight.Companion.getExtraBold())) {
            str2 = ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD;
        } else {
            str2 = Intrinsics.areEqual(fontWeight, FontWeight.Companion.getBlack()) ? ComposeSessionReplayConstants.CSS.WEIGHT_BLACK : ComposeSessionReplayConstants.CSS.NORMAL;
        }
        FontStyle fontStyle = textStyle != null ? textStyle.getFontStyle-4Lr2A7w() : null;
        if (fontStyle == null ? false : FontStyle.equals-impl0(fontStyle.unbox-impl(), FontStyle.Companion.getItalic-_-LCdwA())) {
            str7 = "italic";
        }
        return new TextStyling(f2, str6, str5, str4, str7, str2);
    }

    /* JADX INFO: compiled from: ComposeTextViewThingy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy$TextStyling;", "", TtmlNode.ATTR_TTS_FONT_SIZE, "", TtmlNode.ATTR_TTS_FONT_FAMILY, "", "textColor", TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.ATTR_TTS_FONT_STYLE, TtmlNode.ATTR_TTS_FONT_WEIGHT, "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getFontSize", "()F", "getFontStyle", "getFontWeight", "getTextAlign", "getTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
    private static final /* data */ class TextStyling {
        private final String fontFamily;
        private final float fontSize;
        private final String fontStyle;
        private final String fontWeight;
        private final String textAlign;
        private final String textColor;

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

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFontFamily() {
            return this.fontFamily;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextColor() {
            return this.textColor;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFontStyle() {
            return this.fontStyle;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFontWeight() {
            return this.fontWeight;
        }

        public final TextStyling copy(float fontSize, String fontFamily, String textColor, String textAlign, String fontStyle, String fontWeight) {
            Intrinsics.checkNotNullParameter(fontFamily, TtmlNode.ATTR_TTS_FONT_FAMILY);
            Intrinsics.checkNotNullParameter(textColor, "textColor");
            Intrinsics.checkNotNullParameter(textAlign, TtmlNode.ATTR_TTS_TEXT_ALIGN);
            Intrinsics.checkNotNullParameter(fontStyle, TtmlNode.ATTR_TTS_FONT_STYLE);
            Intrinsics.checkNotNullParameter(fontWeight, TtmlNode.ATTR_TTS_FONT_WEIGHT);
            return new TextStyling(fontSize, fontFamily, textColor, textAlign, fontStyle, fontWeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextStyling)) {
                return false;
            }
            TextStyling textStyling = (TextStyling) other;
            return Intrinsics.areEqual(Float.valueOf(this.fontSize), Float.valueOf(textStyling.fontSize)) && Intrinsics.areEqual(this.fontFamily, textStyling.fontFamily) && Intrinsics.areEqual(this.textColor, textStyling.textColor) && Intrinsics.areEqual(this.textAlign, textStyling.textAlign) && Intrinsics.areEqual(this.fontStyle, textStyling.fontStyle) && Intrinsics.areEqual(this.fontWeight, textStyling.fontWeight);
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.fontSize) * 31) + this.fontFamily.hashCode()) * 31) + this.textColor.hashCode()) * 31) + this.textAlign.hashCode()) * 31) + this.fontStyle.hashCode()) * 31) + this.fontWeight.hashCode();
        }

        public String toString() {
            return "TextStyling(fontSize=" + this.fontSize + ", fontFamily=" + this.fontFamily + ", textColor=" + this.textColor + ", textAlign=" + this.textAlign + ", fontStyle=" + this.fontStyle + ", fontWeight=" + this.fontWeight + ')';
        }

        public TextStyling(float f, String str, String str2, String str3, String str4, String str5) {
            Intrinsics.checkNotNullParameter(str, TtmlNode.ATTR_TTS_FONT_FAMILY);
            Intrinsics.checkNotNullParameter(str2, "textColor");
            Intrinsics.checkNotNullParameter(str3, TtmlNode.ATTR_TTS_TEXT_ALIGN);
            Intrinsics.checkNotNullParameter(str4, TtmlNode.ATTR_TTS_FONT_STYLE);
            Intrinsics.checkNotNullParameter(str5, TtmlNode.ATTR_TTS_FONT_WEIGHT);
            this.fontSize = f;
            this.fontFamily = str;
            this.textColor = str2;
            this.textAlign = str3;
            this.fontStyle = str4;
            this.fontWeight = str5;
        }

        public /* synthetic */ TextStyling(float f, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, str, str2, str3, (i & 16) != 0 ? ComposeSessionReplayConstants.CSS.NORMAL : str4, (i & 32) != 0 ? ComposeSessionReplayConstants.CSS.NORMAL : str5);
        }

        public final float getFontSize() {
            return this.fontSize;
        }

        public final String getFontFamily() {
            return this.fontFamily;
        }

        public final String getTextColor() {
            return this.textColor;
        }

        public final String getTextAlign() {
            return this.textAlign;
        }

        public final String getFontStyle() {
            return this.fontStyle;
        }

        public final String getFontWeight() {
            return this.fontWeight;
        }
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> subviews) {
        Intrinsics.checkNotNullParameter(subviews, "subviews");
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        Intrinsics.checkNotNullExpressionValue(cssSelector, "viewDetails.cssSelector");
        return cssSelector;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateTextCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateTextCss(sb);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "cssBuilder.toString()");
        return string;
    }

    private final void generateTextCss(StringBuilder cssBuilder) {
        cssBuilder.append("white-space: pre-wrap;");
        cssBuilder.append("word-wrap: break-word;");
        cssBuilder.append(" ");
        cssBuilder.append("font-size: ");
        cssBuilder.append(getFormattedFontSize());
        cssBuilder.append("px; ");
        cssBuilder.append("color: #");
        cssBuilder.append(this.textColor);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("text-align: ");
        cssBuilder.append(this.textAlign);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        cssBuilder.append("line-height: normal; ");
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

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, CollectionsKt.arrayListOf(new RRWebNode[]{new RRWebTextNode(this.labelText, false, NewRelicIdGenerator.generateId())}));
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface other) {
        String str;
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof ComposeTextViewThingy)) {
            return CollectionsKt.emptyList();
        }
        if (!hasChanged(other)) {
            return CollectionsKt.emptyList();
        }
        HashMap map = new HashMap(10);
        ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
        ComposeViewDetails composeViewDetails = composeTextViewThingy.viewDetails;
        if (!Intrinsics.areEqual(this.viewDetails.frame, composeViewDetails.frame)) {
            HashMap map2 = map;
            map2.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map2.put(ComposeSessionReplayConstants.CSS.LINE_HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Intrinsics.areEqual(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor) && (str = composeViewDetails.backgroundColor) != null) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
        }
        if (!Intrinsics.areEqual(this.textColor, composeTextViewThingy.textColor)) {
            map.put("color", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + composeTextViewThingy.textColor);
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
        if (this.fontSize != composeTextViewThingy.fontSize) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, Arrays.copyOf(new Object[]{Float.valueOf(composeTextViewThingy.fontSize)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            map.put(ComposeSessionReplayConstants.CSS.FONT_SIZE, str2);
        }
        if (this.viewDetails.isHidden() != composeTextViewThingy.viewDetails.isHidden()) {
            map.put("visibility", composeTextViewThingy.viewDetails.isHidden() ? "hidden" : "visible");
        }
        ArrayList arrayList = new ArrayList(2);
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        HashMap map3 = map;
        attributes.metadata = map3;
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        if (!Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText)) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, composeTextViewThingy.labelText));
        }
        if (map3.isEmpty() && Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText)) {
            arrayList = null;
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map = rRWebElementNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map, "viewNode.attributes.metadata");
        map.put("style", generateInlineCss());
        return CollectionsKt.listOf(new RRWebMutationData.AddRecord[]{new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, new RRWebTextNode(this.labelText, false, NewRelicIdGenerator.generateId()))});
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeTextViewThingy)) {
            ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
            if (Intrinsics.areEqual(this.viewDetails, composeTextViewThingy.viewDetails) && Intrinsics.areEqual(this.labelText, composeTextViewThingy.labelText) && this.fontSize == composeTextViewThingy.fontSize && Intrinsics.areEqual(this.textColor, composeTextViewThingy.textColor) && Intrinsics.areEqual(this.textAlign, composeTextViewThingy.textAlign) && Intrinsics.areEqual(this.fontFamily, composeTextViewThingy.fontFamily) && Intrinsics.areEqual(this.fontStyle, composeTextViewThingy.fontStyle) && Intrinsics.areEqual(this.fontWeight, composeTextViewThingy.fontWeight)) {
                return false;
            }
        }
        return true;
    }

    protected final String getMaskedTextIfNeeded(SemanticsNode node, String text, boolean shouldMask) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return text;
        }
        String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
        return ((!shouldMask || (this.sessionReplayConfiguration.getMode().equals(ComposeSessionReplayConstants.Modes.CUSTOM) && effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.UNMASK))) && (shouldMask || !effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.MASK))) ? text : StringsKt.repeat("*", text.length());
    }

    public final boolean isEditableText() {
        return this.semanticsNode.getConfig().contains(SemanticsProperties.INSTANCE.getEditableText());
    }

    private final String getFormattedFontSize() {
        return (String) this.formattedFontSize.getValue();
    }
}
