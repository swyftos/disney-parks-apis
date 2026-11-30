package com.disney.wdpro.message_center.service.business;

import com.disney.wdpro.message_center.service.model.MessageList;
import com.disney.wdpro.message_center.service.model.UnreadMessageResult;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface MessageApiClient {
    @CacheEvict
    void addNotificationTag(String str, String str2) throws IOException;

    @CacheEvict
    void deleteMessage(String str) throws IOException;

    @Cacheable
    MessageList getMessageList(String str, int i) throws IOException;

    @CacheEvict
    UnreadMessageResult getUnreadMessageResult(String str, String str2) throws IOException;

    @CacheEvict
    void markMessageRead(String str) throws IOException;
}
