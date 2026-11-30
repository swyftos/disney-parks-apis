package com.newrelic.agent.android.sessionReplay.compose;

import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import g3.a0;
import g3.o;
import g3.p;
import g3.v;
import j3.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010&H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001eH\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010,\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u0006/"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposeEditTextThingy;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Lg3/v;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Lg3/v;Lcom/newrelic/agent/android/AgentConfiguration;)V", "node", "", "extractEditableText", "(Lg3/v;)Ljava/lang/String;", "extractRegularText", "getCurrentDisplayText", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/newrelic/agent/android/sessionReplay/models/RRWebTextNode;", "createTextNode", "(Ljava/lang/String;)Lcom/newrelic/agent/android/sessionReplay/models/RRWebTextNode;", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/SessionReplayViewThingyInterface;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "editableText", "Ljava/lang/String;", "hintText", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class ComposeEditTextThingy extends ComposeTextViewThingy implements SessionReplayViewThingyInterface {
    public static final int $stable = 8;

    @NotNull
    private final String editableText;

    @NotNull
    private final String hintText;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeEditTextThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull v vVar, @NotNull AgentConfiguration agentConfiguration) {
        super(composeViewDetails, vVar, agentConfiguration);
        Intrinsics.checkNotNullParameter(composeViewDetails, "viewDetails");
        Intrinsics.checkNotNullParameter(vVar, "semanticsNode");
        Intrinsics.checkNotNullParameter(agentConfiguration, "agentConfiguration");
        this.viewDetails = composeViewDetails;
        String strExtractEditableText = extractEditableText(vVar);
        this.editableText = strExtractEditableText;
        this.hintText = strExtractEditableText.length() == 0 ? extractRegularText(vVar) : "";
    }

    private final RRWebTextNode createTextNode(String text) {
        return new RRWebTextNode(text, Boolean.FALSE, NewRelicIdGenerator.generateId());
    }

    private final String extractEditableText(v node) {
        e eVar = (e) p.a(node.p(), a0.a.g());
        if (eVar == null) {
            return "";
        }
        return getMaskedTextIfNeeded(node, eVar.l(), getSessionReplayConfiguration().isMaskUserInputText());
    }

    private final String extractRegularText(v node) {
        List list;
        o oVarP = node.p();
        a0 a0Var = a0.a;
        return (!oVarP.g(a0Var.J()) || (list = (List) p.a(node.p(), a0Var.J())) == null || list.isEmpty()) ? "" : getMaskedTextIfNeeded(node, CollectionsKt.joinToString$default(list, Constants.WHITE_SPACE_STRING, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), getSessionReplayConfiguration().isMaskApplicationText());
    }

    private final String getCurrentDisplayText() {
        String str = this.editableText;
        return str.length() == 0 ? this.hintText : str;
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposeEditTextThingy)) {
            return false;
        }
        ComposeEditTextThingy composeEditTextThingy = (ComposeEditTextThingy) other;
        return Intrinsics.areEqual(this.viewDetails, composeEditTextThingy.viewDetails) && Intrinsics.areEqual(this.editableText, composeEditTextThingy.editableText) && Intrinsics.areEqual(this.hintText, composeEditTextThingy.hintText);
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
        String currentDisplayText = getCurrentDisplayText();
        if (this.editableText.length() == 0 && this.hintText.length() > 0) {
            Map<String, String> map = attributes.metadata;
            Intrinsics.checkNotNullExpressionValue(map, "attributes.metadata");
            map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, this.hintText);
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map2 = rRWebElementNode.attributes.metadata;
        Intrinsics.checkNotNullExpressionValue(map2, "viewNode.attributes.metadata");
        map2.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return CollectionsKt.listOf(new RRWebMutationData.AddRecord[]{new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, createTextNode(currentDisplayText))});
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @Nullable
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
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
            arrayList.addAll(listGenerateDifferences);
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
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        RRWebTextNode rRWebTextNodeCreateTextNode = createTextNode(getCurrentDisplayText());
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, CollectionsKt.arrayListOf(new RRWebNode[]{rRWebTextNodeCreateTextNode}));
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public boolean hasChanged(@Nullable SessionReplayViewThingyInterface other) {
        if (other == null || !(other instanceof ComposeEditTextThingy)) {
            return true;
        }
        return !equals(other);
    }

    @Override // com.newrelic.agent.android.sessionReplay.SessionReplayViewThingyInterface
    public int hashCode() {
        return (((this.viewDetails.hashCode() * 31) + this.editableText.hashCode()) * 31) + this.hintText.hashCode();
    }
}
