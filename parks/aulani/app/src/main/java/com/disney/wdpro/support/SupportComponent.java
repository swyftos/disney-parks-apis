package com.disney.wdpro.support;

import com.disney.wdpro.support.bottombar.BottomNavigationFragment;
import com.disney.wdpro.support.ftue.FtueActivity;
import com.disney.wdpro.support.ftue.full_stack.multi.FullStackMultiFragment;
import com.disney.wdpro.support.ftue.full_stack.single.FullStackSingleFragment;
import com.disney.wdpro.support.ftue.half_stack.HalfStackFragment;
import com.disney.wdpro.support.ftue.step_by_step.half.StepByStepHalfFragment;
import com.disney.wdpro.support.ftue.step_by_step.single.StepByStepSingleFragment;
import com.disney.wdpro.support.linking.CameraScanFragment;
import com.disney.wdpro.support.util.SystemWebViewDisabledDialogFragment;
import com.disney.wdpro.support.views.BottomBarImageView;
import com.disney.wdpro.support.views.GlueTextView;
import dagger.Subcomponent;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Subcomponent
public interface SupportComponent {
    void inject(BottomNavigationFragment fragment);

    void inject(FtueActivity activity);

    void inject(FullStackMultiFragment fragment);

    void inject(FullStackSingleFragment fragment);

    void inject(HalfStackFragment fragment);

    void inject(StepByStepHalfFragment fragment);

    void inject(StepByStepSingleFragment fragment);

    void inject(CameraScanFragment fragment);

    void inject(SystemWebViewDisabledDialogFragment systemWebViewDisabledDialogFragment);

    void inject(BottomBarImageView bottomBarImageView);

    void inject(GlueTextView glueTextView);
}
