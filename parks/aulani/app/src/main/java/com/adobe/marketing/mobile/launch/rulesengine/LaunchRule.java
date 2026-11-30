package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.Rule;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchRule.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "Lcom/adobe/marketing/mobile/rulesengine/Rule;", "condition", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "consequenceList", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "meta", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "(Lcom/adobe/marketing/mobile/rulesengine/Evaluable;Ljava/util/List;Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;)V", "getCondition", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "getConsequenceList", "()Ljava/util/List;", "getMeta", "()Lcom/adobe/marketing/mobile/launch/rulesengine/RuleMeta;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "getEvaluable", "hashCode", "", "toString", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class LaunchRule implements Rule {
    public static final int $stable = 8;
    private final Evaluable condition;
    private final List<RuleConsequence> consequenceList;
    private final RuleMeta meta;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LaunchRule(Evaluable evaluable, List<RuleConsequence> list) {
        this(evaluable, list, null, 4, null);
        Intrinsics.checkNotNullParameter(evaluable, "condition");
        Intrinsics.checkNotNullParameter(list, "consequenceList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaunchRule copy$default(LaunchRule launchRule, Evaluable evaluable, List list, RuleMeta ruleMeta, int i, Object obj) {
        if ((i & 1) != 0) {
            evaluable = launchRule.condition;
        }
        if ((i & 2) != 0) {
            list = launchRule.consequenceList;
        }
        if ((i & 4) != 0) {
            ruleMeta = launchRule.meta;
        }
        return launchRule.copy(evaluable, list, ruleMeta);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Evaluable getCondition() {
        return this.condition;
    }

    public final List<RuleConsequence> component2() {
        return this.consequenceList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RuleMeta getMeta() {
        return this.meta;
    }

    public final LaunchRule copy(Evaluable condition, List<RuleConsequence> consequenceList, RuleMeta meta) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(consequenceList, "consequenceList");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new LaunchRule(condition, consequenceList, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchRule)) {
            return false;
        }
        LaunchRule launchRule = (LaunchRule) other;
        return Intrinsics.areEqual(this.condition, launchRule.condition) && Intrinsics.areEqual(this.consequenceList, launchRule.consequenceList) && Intrinsics.areEqual(this.meta, launchRule.meta);
    }

    public int hashCode() {
        return (((this.condition.hashCode() * 31) + this.consequenceList.hashCode()) * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "LaunchRule(condition=" + this.condition + ", consequenceList=" + this.consequenceList + ", meta=" + this.meta + ')';
    }

    public LaunchRule(Evaluable evaluable, List<RuleConsequence> list, RuleMeta ruleMeta) {
        Intrinsics.checkNotNullParameter(evaluable, "condition");
        Intrinsics.checkNotNullParameter(list, "consequenceList");
        Intrinsics.checkNotNullParameter(ruleMeta, "meta");
        this.condition = evaluable;
        this.consequenceList = list;
        this.meta = ruleMeta;
    }

    public final Evaluable getCondition() {
        return this.condition;
    }

    public final List<RuleConsequence> getConsequenceList() {
        return this.consequenceList;
    }

    public /* synthetic */ LaunchRule(Evaluable evaluable, List list, RuleMeta ruleMeta, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(evaluable, list, (i & 4) != 0 ? new RuleMeta(false, 1, null) : ruleMeta);
    }

    public final RuleMeta getMeta() {
        return this.meta;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Rule
    public Evaluable getEvaluable() {
        return this.condition;
    }
}
