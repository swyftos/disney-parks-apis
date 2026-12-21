package com.urbanairship.android.layout.model;

import com.urbanairship.android.layout.environment.State;
import com.urbanairship.android.layout.info.ScoreToggleLayoutInfo;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"asSelected", "Lcom/urbanairship/android/layout/environment/State$Score$Selected;", "Lcom/urbanairship/android/layout/info/ScoreToggleLayoutInfo;", "urbanairship-layout_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ScoreInputToggleLayoutModelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final State.Score.Selected asSelected(ScoreToggleLayoutInfo scoreToggleLayoutInfo) {
        return new State.Score.Selected(scoreToggleLayoutInfo.getIdentifier(), scoreToggleLayoutInfo.getReportingValue(), scoreToggleLayoutInfo.getAttributeValue());
    }
}
