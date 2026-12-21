package com.disney.wdpro.support.ftue.step_by_step;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueFragment;
import com.disney.wdpro.support.ftue.FtueViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StepByStepFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/ftue/step_by_step/StepByStepFragment;", "T", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "Lcom/disney/wdpro/support/ftue/FtueFragment;", "()V", "callAction", "", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "isDeniedPermanently", "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class StepByStepFragment<T extends FtueViewModel> extends FtueFragment<T> {
    @Override // com.disney.wdpro.support.ftue.FtueFragment
    public void callAction(CTA cta, boolean isDeniedPermanently) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        super.callAction(cta, isDeniedPermanently);
        requireActivity().finish();
    }
}
