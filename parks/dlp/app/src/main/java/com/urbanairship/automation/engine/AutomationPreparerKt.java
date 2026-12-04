package com.urbanairship.automation.engine;

import com.urbanairship.automation.AutomationAudience;
import com.urbanairship.automation.AutomationCompoundAudience;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.AutomationScheduleKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0002¨\u0006\u0005"}, d2 = {"audienceMissBehaviorResult", "Lcom/urbanairship/automation/engine/SchedulePrepareResult;", "Lcom/urbanairship/automation/AutomationSchedule;", "evaluateExperiments", "", "urbanairship-automation_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class AutomationPreparerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final SchedulePrepareResult audienceMissBehaviorResult(AutomationSchedule automationSchedule) {
        AutomationAudience.MissBehavior missBehavior$urbanairship_automation_release;
        AutomationCompoundAudience compoundAudience = automationSchedule.getCompoundAudience();
        if (compoundAudience == null || (missBehavior$urbanairship_automation_release = compoundAudience.getMissBehavior$urbanairship_automation_release()) == null) {
            AutomationAudience audience = automationSchedule.getAudience();
            missBehavior$urbanairship_automation_release = audience != null ? audience.getMissBehavior$urbanairship_automation_release() : null;
            if (missBehavior$urbanairship_automation_release == null) {
                missBehavior$urbanairship_automation_release = AutomationAudience.MissBehavior.PENALIZE;
            }
        }
        return missBehavior$urbanairship_automation_release.toPrepareResult$urbanairship_automation_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean evaluateExperiments(AutomationSchedule automationSchedule) {
        return AutomationScheduleKt.isInAppMessageType(automationSchedule) && !Intrinsics.areEqual(automationSchedule.getBypassHoldoutGroups(), Boolean.TRUE);
    }
}
