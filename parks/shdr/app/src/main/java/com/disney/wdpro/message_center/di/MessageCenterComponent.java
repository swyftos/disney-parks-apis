package com.disney.wdpro.message_center.di;

import com.disney.wdpro.message_center.service.manager.MessageCenterManager;
import com.disney.wdpro.message_center.ui.activities.MessageListActivity;
import com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MessageCenterComponent {
    MessageCenterManager getMessageCenterManager();

    void inject(MessageListActivity messageListActivity);

    void inject(MessageListBaseFragment messageListBaseFragment);
}
