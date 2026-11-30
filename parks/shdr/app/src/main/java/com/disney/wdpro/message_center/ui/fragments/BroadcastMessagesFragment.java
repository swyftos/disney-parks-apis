package com.disney.wdpro.message_center.ui.fragments;

import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.message_center.MessageCenterConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class BroadcastMessagesFragment extends MessageListBaseFragment {
    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment
    public String getAnalyticsCategory() {
        return MessageCenterConstants.BROADCAST_LINK_CATEGORY;
    }

    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment, com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment
    public String getAnalyticsStateName() {
        return MessageCenterConstants.STATE_BROADCAST_CONTENT;
    }

    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment
    public int getMessageType() {
        return 0;
    }

    @Override // com.disney.wdpro.message_center.ui.fragments.MessageListBaseFragment
    public String getMessageTypeStr() {
        return MessageCenterConstants.MESSAGE_TYPE_NAME_BROADCAST;
    }
}
