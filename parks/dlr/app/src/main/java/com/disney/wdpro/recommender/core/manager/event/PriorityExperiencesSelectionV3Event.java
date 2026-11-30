package com.disney.wdpro.recommender.core.manager.event;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.V3OnboardingErrorStates;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0017\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "Lcom/disney/wdpro/commons/t;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "Lcom/disney/wdpro/recommender/services/model/V3OnboardingErrorStates;", "<init>", "()V", "", "isSuccess", "()Z", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class PriorityExperiencesSelectionV3Event extends t<Pair<? extends List<? extends SelectedInterestOption>, ? extends V3OnboardingErrorStates>> {
    public static final int $stable = 8;

    public boolean isSuccess() {
        V3OnboardingErrorStates v3OnboardingErrorStates;
        V3OnboardingErrorStates v3OnboardingErrorStates2;
        if (getPayload() != null) {
            Pair pair = (Pair) getPayload();
            if (!((pair == null || (v3OnboardingErrorStates2 = (V3OnboardingErrorStates) pair.getSecond()) == null) ? false : Intrinsics.areEqual(v3OnboardingErrorStates2.getFailureToSaveParty(), Boolean.TRUE))) {
                Pair pair2 = (Pair) getPayload();
                if (!((pair2 == null || (v3OnboardingErrorStates = (V3OnboardingErrorStates) pair2.getSecond()) == null) ? false : Intrinsics.areEqual(v3OnboardingErrorStates.getFailureToSavePreferences(), Boolean.TRUE))) {
                    return true;
                }
            }
        }
        return false;
    }
}
