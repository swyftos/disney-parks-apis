package com.disney.wdpro.smed_ui.di;

import com.disney.wdpro.smed_ui.service.manager.HarmonyManager;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawAnimActivity;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawHistoryActivity;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawPastDetailActivity;
import com.disney.wdpro.smed_ui.ui.activities.LuckyDrawResultActivity;
import com.disney.wdpro.smed_ui.ui.activities.PartyConfirmActivity;
import com.disney.wdpro.smed_ui.ui.activities.SmedLandingActivity;
import com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity;
import com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawCurrentFragment;
import com.disney.wdpro.smed_ui.ui.fragment.LuckyDrawPastFragment;
import com.disney.wdpro.smed_ui.ui.fragment.TCContentFragment;
import com.disney.wdpro.smed_ui.ui.fragment.TCDialogFragment;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u0019H&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/di/HarmonyUIComponent;", "", "inject", "", ActionFloatingViewItem.a, "Lcom/disney/wdpro/smed_ui/ui/activities/SmedLandingActivity;", "fragment", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCDialogFragment;", "Lcom/disney/wdpro/smed_ui/ui/fragment/TCContentFragment;", "luckyDrawAnimActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawAnimActivity;", "luckyDrawResultActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawResultActivity;", "luckyDrawHistoryActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawHistoryActivity;", "luckyDrawCurrentFragment", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawCurrentFragment;", "luckyDrawPastFragment", "Lcom/disney/wdpro/smed_ui/ui/fragment/LuckyDrawPastFragment;", "luckyDrawPastDetailActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/LuckyDrawPastDetailActivity;", "wallPaperActivity", "Lcom/disney/wdpro/smed_ui/ui/activities/WallPaperActivity;", "Lcom/disney/wdpro/smed_ui/ui/activities/PartyConfirmActivity;", "getHarmonyManager", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyManager;", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface HarmonyUIComponent {
    HarmonyManager getHarmonyManager();

    void inject(LuckyDrawAnimActivity luckyDrawAnimActivity);

    void inject(LuckyDrawHistoryActivity luckyDrawHistoryActivity);

    void inject(LuckyDrawPastDetailActivity luckyDrawPastDetailActivity);

    void inject(LuckyDrawResultActivity luckyDrawResultActivity);

    void inject(PartyConfirmActivity activity);

    void inject(SmedLandingActivity activity);

    void inject(WallPaperActivity wallPaperActivity);

    void inject(LuckyDrawCurrentFragment luckyDrawCurrentFragment);

    void inject(LuckyDrawPastFragment luckyDrawPastFragment);

    void inject(TCContentFragment fragment);

    void inject(TCDialogFragment fragment);
}
