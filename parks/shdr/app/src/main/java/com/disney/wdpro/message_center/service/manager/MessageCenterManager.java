package com.disney.wdpro.message_center.service.manager;

import com.disney.wdpro.message_center.service.model.MessageList;
import com.disney.wdpro.message_center.service.model.UnreadMessageResult;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.support.remoteconfig.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MessageCenterManager extends CacheContextModifier<MessageCenterManager> {

    public static class AddNotificationTagEvent extends ResponseEvent<Void> {
    }

    public static class DeleteMessageEvent extends ResponseEvent<Void> {
    }

    public static class MarkMessageReadEvent extends ResponseEvent<Void> {
    }

    public static class MessageListEvent extends ResponseEvent<MessageList> {
    }

    public static class UnreadMessageResultEvent extends ResponseEvent<UnreadMessageResult> {
    }

    @UIEvent
    AddNotificationTagEvent addNotificationTag(String str, String str2);

    @UIEvent
    DeleteMessageEvent deleteMessage(String str);

    @UIEvent
    MessageListEvent fetchMessageList(String str, int i);

    @UIEvent
    UnreadMessageResultEvent fetchUnreadMessageResult(String str, String str2);

    @UIEvent
    MarkMessageReadEvent markMessageRead(String str);
}
