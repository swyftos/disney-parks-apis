package com.adobe.marketing.mobile.launch.rulesengine;

import com.adobe.marketing.mobile.rulesengine.Evaluable;
import com.adobe.marketing.mobile.rulesengine.Rule;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LaunchRule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/launch/rulesengine/LaunchRule;", "Lcom/adobe/marketing/mobile/rulesengine/Rule;", "condition", "Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "consequenceList", "", "Lcom/adobe/marketing/mobile/launch/rulesengine/RuleConsequence;", "(Lcom/adobe/marketing/mobile/rulesengine/Evaluable;Ljava/util/List;)V", "getCondition", "()Lcom/adobe/marketing/mobile/rulesengine/Evaluable;", "getConsequenceList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "getEvaluable", "hashCode", "", "toString", "", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class LaunchRule implements Rule {
    public static final int $stable = 8;
    private final Evaluable condition;
    private final List<RuleConsequence> consequenceList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LaunchRule copy$default(LaunchRule launchRule, Evaluable evaluable, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            evaluable = launchRule.condition;
        }
        if ((i & 2) != 0) {
            list = launchRule.consequenceList;
        }
        return launchRule.copy(evaluable, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Evaluable getCondition() {
        return this.condition;
    }

    public final List<RuleConsequence> component2() {
        return this.consequenceList;
    }

    public final LaunchRule copy(Evaluable condition, List<RuleConsequence> consequenceList) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(consequenceList, "consequenceList");
        return new LaunchRule(condition, consequenceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LaunchRule)) {
            return false;
        }
        LaunchRule launchRule = (LaunchRule) other;
        return Intrinsics.areEqual(this.condition, launchRule.condition) && Intrinsics.areEqual(this.consequenceList, launchRule.consequenceList);
    }

    public int hashCode() {
        return (this.condition.hashCode() * 31) + this.consequenceList.hashCode();
    }

    public String toString() {
        return "LaunchRule(condition=" + this.condition + ", consequenceList=" + this.consequenceList + ')';
    }

    public LaunchRule(Evaluable evaluable, List<RuleConsequence> list) {
        Intrinsics.checkNotNullParameter(evaluable, "condition");
        Intrinsics.checkNotNullParameter(list, "consequenceList");
        this.condition = evaluable;
        this.consequenceList = list;
    }

    public final Evaluable getCondition() {
        return this.condition;
    }

    public final List<RuleConsequence> getConsequenceList() {
        return this.consequenceList;
    }

    @Override // com.adobe.marketing.mobile.rulesengine.Rule
    public Evaluable getEvaluable() {
        return this.condition;
    }
}
