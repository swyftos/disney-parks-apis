package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AnnotatedString;
import androidx.media3.container.NalUnitUtil;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeEditTextThingy.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00182\u0006\u0010\u0012\u001a\u00020\u0002H\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u000bH\u0002J\u0012\u0010!\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\"\u001a\u00020\u001bH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeEditTextThingy;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "viewDetails", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "semanticsNode", "Landroidx/compose/ui/semantics/SemanticsNode;", "agentConfiguration", "Lcom/newrelic/agent/android/AgentConfiguration;", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/SemanticsNode;Lcom/newrelic/agent/android/AgentConfiguration;)V", "editableText", "", "hintText", "createTextNode", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebTextNode;", "text", "equals", "", "other", "", "extractEditableText", "node", "extractRegularText", "generateAdditionNodes", "", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "parentId", "", "generateDifferences", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateRRWebNode", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "getCurrentDisplayText", "hasChanged", "hashCode", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class ComposeEditTextThingy extends ComposeTextViewThingy implements SessionReplayViewThingyInterface {
    public static final int $stable = 8;
    private final String editableText;
    private final String hintText;
    private final ComposeViewDetails viewDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeEditTextThingy(ComposeViewDetails composeViewDetails, SemanticsNode semanticsNode, AgentConfiguration agentConfiguration) {
        String strExtractRegularText;
        super(composeViewDetails, semanticsNode, agentConfiguration);
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(semanticsNode, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        String strExtractEditableText = extractEditableText(semanticsNode);
        this.editableText = strExtractEditableText;
        if (strExtractEditableText.length() == 0) {
            strExtractRegularText = extractRegularText(semanticsNode);
        } else {
            strExtractRegularText = "";
        }
        this.hintText = strExtractRegularText;
    }

    private final String extractEditableText(SemanticsNode node) {
        AnnotatedString annotatedString = (AnnotatedString) SemanticsConfigurationKt.getOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getEditableText());
        if (annotatedString == null) {
            return "";
        }
        return getMaskedTextIfNeeded(node, annotatedString.getText(), getSessionReplayConfiguration().isMaskUserInputText());
    }

    private final String extractRegularText(SemanticsNode node) {
        List list;
        if (node.getConfig().contains(SemanticsProperties.INSTANCE.getText()) && (list = (List) SemanticsConfigurationKt.getOrNull(node.getConfig(), SemanticsProperties.INSTANCE.getText())) != null && !list.isEmpty()) {
            return getMaskedTextIfNeeded(node, CollectionsKt.joinToString$default(list, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), getSessionReplayConfiguration().isMaskApplicationText());
        }
        return "";
    }

    private final String getCurrentDisplayText() {
        String str = this.editableText;
        if (str.length() == 0) {
            str = this.hintText;
        }
        return str;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        RRWebTextNode rRWebTextNodeCreateTextNode = createTextNode(getCurrentDisplayText());
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "text";
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, CollectionsKt.arrayListOf(new RRWebNode[]{rRWebTextNodeCreateTextNode}));
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (!(other instanceof ComposeEditTextThingy)) {
            return CollectionsKt.emptyList();
        }
        String currentDisplayText = getCurrentDisplayText();
        ComposeEditTextThingy composeEditTextThingy = (ComposeEditTextThingy) other;
        String currentDisplayText2 = composeEditTextThingy.getCurrentDisplayText();
        boolean z = this.editableText.length() > 0;
        boolean z2 = composeEditTextThingy.editableText.length() > 0;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(other);
        boolean zAreEqual = Intrinsics.areEqual(currentDisplayText, currentDisplayText2);
        boolean z3 = z != z2;
        List<MutationRecord> list = listGenerateDifferences;
        if ((list == null || list.isEmpty()) && zAreEqual && !z3) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList((listGenerateDifferences != null ? listGenerateDifferences.size() : 0) + 2);
        if (listGenerateDifferences != null) {
            arrayList.addAll(list);
        }
        if (!zAreEqual) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, currentDisplayText2));
        }
        if (z3) {
            Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
            if (z2) {
                Map<String, String> map = attributes.metadata;
                Intrinsics.checkNotNullExpressionValue(map, "attributes.metadata");
                map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, "");
            } else {
                Map<String, String> map2 = attributes.metadata;
                Intrinsics.checkNotNullExpressionValue(map2, "attributes.metadata");
                map2.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, composeEditTextThingy.hintText);
            }
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        return arrayList2;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "text";
        String currentDisplayText = getCurrentDisplayText();
        if (this.editableText.length() == 0 && this.hintText.length() > 0) {
            Map<String, String> map = attributes.metadata;
            Intrinsics.checkNotNullExpressionValue(map, "attributes.metadata");
            map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, this.hintText);
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map2 = rRWebElementNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map2, "viewNode.attributes.metadata");
        map2.put("style", generateInlineCss());
        return CollectionsKt.listOf(new RRWebMutationData.AddRecord[]{new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, createTextNode(currentDisplayText))});
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other == null || !(other instanceof ComposeEditTextThingy)) {
            return true;
        }
        return !equals(other);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposeEditTextThingy)) {
            return false;
        }
        ComposeEditTextThingy composeEditTextThingy = (ComposeEditTextThingy) other;
        return Intrinsics.areEqual(this.viewDetails, composeEditTextThingy.viewDetails) && Intrinsics.areEqual(this.editableText, composeEditTextThingy.editableText) && Intrinsics.areEqual(this.hintText, composeEditTextThingy.hintText);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int hashCode() {
        return (((this.viewDetails.hashCode() * 31) + this.editableText.hashCode()) * 31) + this.hintText.hashCode();
    }

    private final RRWebTextNode createTextNode(String text) {
        return new RRWebTextNode(text, false, NewRelicIdGenerator.generateId());
    }
}
