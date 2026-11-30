package com.disney.wdpro.message_center.service.manager;

import com.disney.wdpro.message_center.service.business.MessageApiClient;
import com.disney.wdpro.support.exception.ExceptionHandler;
import java.io.IOException;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MessageCenterManagerImpl implements MessageCenterManager {
    private MessageApiClient apiClient;

    @Inject
    public MessageCenterManagerImpl(MessageApiClient messageApiClient) {
        this.apiClient = messageApiClient;
    }

    @Override // com.disney.wdpro.message_center.service.manager.MessageCenterManager
    public MessageCenterManager.AddNotificationTagEvent addNotificationTag(String str, String str2) {
        MessageCenterManager.AddNotificationTagEvent addNotificationTagEvent = new MessageCenterManager.AddNotificationTagEvent();
        try {
            this.apiClient.addNotificationTag(str, str2);
            addNotificationTagEvent.setResult(true);
            return addNotificationTagEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            addNotificationTagEvent.setException(e);
            return addNotificationTagEvent;
        }
    }

    @Override // com.disney.wdpro.message_center.service.manager.MessageCenterManager
    public MessageCenterManager.DeleteMessageEvent deleteMessage(String str) {
        MessageCenterManager.DeleteMessageEvent deleteMessageEvent = new MessageCenterManager.DeleteMessageEvent();
        try {
            this.apiClient.deleteMessage(str);
            deleteMessageEvent.setResult(true);
            return deleteMessageEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            deleteMessageEvent.setException(e);
            return deleteMessageEvent;
        }
    }

    @Override // com.disney.wdpro.message_center.service.manager.MessageCenterManager
    public MessageCenterManager.MessageListEvent fetchMessageList(String str, int i) {
        MessageCenterManager.MessageListEvent messageListEvent = new MessageCenterManager.MessageListEvent();
        try {
            messageListEvent.setResult(this.apiClient.getMessageList(str, i));
            return messageListEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            messageListEvent.setException(e);
            return messageListEvent;
        }
    }

    @Override // com.disney.wdpro.message_center.service.manager.MessageCenterManager
    public MessageCenterManager.UnreadMessageResultEvent fetchUnreadMessageResult(String str, String str2) {
        MessageCenterManager.UnreadMessageResultEvent unreadMessageResultEvent = new MessageCenterManager.UnreadMessageResultEvent();
        try {
            unreadMessageResultEvent.setResult(this.apiClient.getUnreadMessageResult(str, str2));
            return unreadMessageResultEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            unreadMessageResultEvent.setException(e);
            return unreadMessageResultEvent;
        }
    }

    @Override // com.disney.wdpro.message_center.service.manager.MessageCenterManager
    public MessageCenterManager.MarkMessageReadEvent markMessageRead(String str) {
        MessageCenterManager.MarkMessageReadEvent markMessageReadEvent = new MessageCenterManager.MarkMessageReadEvent();
        try {
            this.apiClient.markMessageRead(str);
            markMessageReadEvent.setResult(true);
            return markMessageReadEvent;
        } catch (IOException e) {
            ExceptionHandler.normal(e).handleException();
            markMessageReadEvent.setException(e);
            return markMessageReadEvent;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public MessageCenterManager noCache() {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.midichlorian.CacheContextModifier
    public MessageCenterManager preload() {
        throw new UnsupportedOperationException();
    }
}
