package com.go.disney.disneycruise.chat.model;

import android.text.TextUtils;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.chat.R$string;
import java.util.ArrayList;
import java.util.List;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ChatThreadInfo {
    private final String chatStatusText;
    private final String conversationType;
    private int detailIconDescription;
    private boolean groupChat = false;
    private boolean systemChat = false;
    private int detailIcon = -1;

    public ChatThreadInfo(String conversationType, String chatStatusText) {
        this.conversationType = conversationType;
        if (!TextUtils.isEmpty(chatStatusText)) {
            this.chatStatusText = chatStatusText;
        } else {
            this.chatStatusText = conversationType;
        }
        bindData();
    }

    private void bindData() {
        if (Message.Type.headline.name().equalsIgnoreCase(this.conversationType)) {
            this.systemChat = true;
            return;
        }
        if (Message.Type.chat.name().equalsIgnoreCase(this.conversationType)) {
            this.detailIcon = R$string.chat_one_to_one_icon;
            this.detailIconDescription = R$string.accessibility_detail_icon;
            this.groupChat = false;
        } else {
            this.detailIcon = R$string.chat_group_icon;
            this.detailIconDescription = R$string.accessibility_detail_group_icon;
            this.groupChat = true;
        }
    }

    public String getHeaderContentDescription(final List<String> contactList) {
        String strJoin;
        if (contactList == null) {
            strJoin = TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, new ArrayList());
        } else {
            strJoin = TextUtils.join(AnalyticsConstants.ANALYTICS_DELIMITER, contactList);
        }
        return (this.systemChat || this.groupChat) ? String.format("%s %s", strJoin, this.chatStatusText) : strJoin;
    }

    public String getChatStatusText() {
        return this.chatStatusText;
    }

    public int getDetailIcon() {
        return this.detailIcon;
    }

    public boolean isSystemChat() {
        return this.systemChat;
    }

    public boolean isGroupChat() {
        return this.groupChat;
    }
}
