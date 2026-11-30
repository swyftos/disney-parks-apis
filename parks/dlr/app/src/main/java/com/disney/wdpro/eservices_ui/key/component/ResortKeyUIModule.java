package com.disney.wdpro.eservices_ui.key.component;

import com.disney.wdpro.eservices_ui.key.ui.activities.BaseUnlockActivity;
import com.disney.wdpro.eservices_ui.key.ui.activities.MagicBandReminderActivity;
import com.disney.wdpro.eservices_ui.key.ui.activities.MultiRoomActivity;
import com.disney.wdpro.eservices_ui.key.ui.activities.UnlockActivity;
import com.disney.wdpro.eservices_ui.key.ui.fragments.MagicBandReminderFragment;
import com.disney.wdpro.eservices_ui.key.ui.fragments.MultiRoomFragment;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/component/ResortKeyUIModule;", "", "<init>", "()V", "contributeBaseUnlockActivity", "Lcom/disney/wdpro/eservices_ui/key/ui/activities/BaseUnlockActivity;", "contributeMagicBandReminderActivity", "Lcom/disney/wdpro/eservices_ui/key/ui/activities/MagicBandReminderActivity;", "contributeMultiRoomActivity", "Lcom/disney/wdpro/eservices_ui/key/ui/activities/MultiRoomActivity;", "contributeUnlockActivity", "Lcom/disney/wdpro/eservices_ui/key/ui/activities/UnlockActivity;", "contributeMagicBandReminderFragment", "Lcom/disney/wdpro/eservices_ui/key/ui/fragments/MagicBandReminderFragment;", "contributeMultiRoomFragment", "Lcom/disney/wdpro/eservices_ui/key/ui/fragments/MultiRoomFragment;", "contributeResortKeyFragment", "Lcom/disney/wdpro/eservices_ui/key/ui/fragments/ResortKeyFragment;", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ResortKeyUIModule {
    @NotNull
    public abstract BaseUnlockActivity contributeBaseUnlockActivity();

    @NotNull
    public abstract MagicBandReminderActivity contributeMagicBandReminderActivity();

    @NotNull
    public abstract MagicBandReminderFragment contributeMagicBandReminderFragment();

    @NotNull
    public abstract MultiRoomActivity contributeMultiRoomActivity();

    @NotNull
    public abstract MultiRoomFragment contributeMultiRoomFragment();

    @NotNull
    public abstract ResortKeyFragment contributeResortKeyFragment();

    @NotNull
    public abstract UnlockActivity contributeUnlockActivity();
}
