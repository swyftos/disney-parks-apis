package com.go.disney.disneycruise.athome.utils;

import com.disney.wdpro.R;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;

/* JADX INFO: compiled from: StepToRightAnimation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/StepToRightAnimation;", "Lcom/disney/wdpro/aligator/NavigationEntry$CustomAnimations;", "<init>", "()V", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class StepToRightAnimation extends NavigationEntry.CustomAnimations {
    public static final int $stable = 0;

    public StepToRightAnimation() {
        super(R.anim.slide_in_from_right, R.anim.slide_out_to_left, R.anim.slide_in_from_left, R.anim.slide_out_to_right);
    }
}
