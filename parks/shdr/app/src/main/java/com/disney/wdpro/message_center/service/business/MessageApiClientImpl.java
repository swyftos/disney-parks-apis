package com.disney.wdpro.message_center.service.business;

import com.disney.wdpro.commons.CommonsEnvironment;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.message_center.service.model.MessageList;
import com.disney.wdpro.message_center.service.model.UnreadMessageResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MessageApiClientImpl implements MessageApiClient {
    private static final String MARK_MESSAGE_PATH = "markAsRead";
    private static final String MESSAGE_PATH = "unified-messaging-platform/v2/guest/messages";
    private static final String NOTIFICATION_DEVICE_ID = "deviceId";
    private static final String NOTIFICATION_TAG = "tag";
    private static final String NOTIFICATION_TAG_PATH = "unified-messaging-platform/tag/device";
    private static final String UNREAD_STATUS_PATH = "unreadStatus";
    private CommonsEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    MessageApiClientImpl(OAuthApiClient oAuthApiClient, CommonsEnvironment commonsEnvironment) {
        this.oAuthApiClient = oAuthApiClient;
        this.environment = commonsEnvironment;
    }

    @Override // com.disney.wdpro.message_center.service.business.MessageApiClient
    public void addNotificationTag(String str, String str2) throws IOException {
        Preconditions.checkNotNull(str, "The deviceId cannot be null");
        Preconditions.checkNotNull(str2, "The tag cannot be null");
        HashMap mapNewHashMap = Maps.newHashMap();
        mapNewHashMap.put(NOTIFICATION_DEVICE_ID, str);
        mapNewHashMap.put(NOTIFICATION_TAG, str2);
        this.oAuthApiClient.post(this.environment.getServiceBaseUrl(), Void.class).withPublicAuthentication().appendEncodedPath(NOTIFICATION_TAG_PATH).withBody(mapNewHashMap).setJsonContentType().acceptsAll().execute();
    }

    @Override // com.disney.wdpro.message_center.service.business.MessageApiClient
    public void deleteMessage(String str) throws IOException {
        Preconditions.checkNotNull(str, "The messageId cannot be null");
        this.oAuthApiClient.delete(this.environment.getServiceBaseUrl(), Void.class).withGuestAuthentication().appendEncodedPath(MESSAGE_PATH).appendPath(str).acceptsAll().execute();
    }

    @Override // com.disney.wdpro.message_center.service.business.MessageApiClient
    public MessageList getMessageList(String str, int i) throws IOException {
        Preconditions.checkNotNull(str, "The messageType cannot be null");
        return (MessageList) this.oAuthApiClient.get(this.environment.getServiceBaseUrl(), MessageList.class).withGuestAuthentication().appendEncodedPath(MESSAGE_PATH).appendPath(str).appendPath(String.valueOf(i)).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.wdpro.message_center.service.business.MessageApiClient
    public UnreadMessageResult getUnreadMessageResult(String str, String str2) throws IOException {
        Preconditions.checkNotNull(str, "The broadcastMessageTimeStamp cannot be null");
        Preconditions.checkNotNull(str2, "The personalMessageTimeStamp cannot be null");
        return (UnreadMessageResult) this.oAuthApiClient.get(this.environment.getServiceBaseUrl(), UnreadMessageResult.class).withGuestAuthentication().appendEncodedPath(MESSAGE_PATH).appendEncodedPath(UNREAD_STATUS_PATH).appendPath(str).appendPath(str2).withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().setJsonContentType().execute().getPayload();
    }

    @Override // com.disney.wdpro.message_center.service.business.MessageApiClient
    public void markMessageRead(String str) throws IOException {
        Preconditions.checkNotNull(str, "The messageId cannot be null");
        this.oAuthApiClient.put(this.environment.getServiceBaseUrl(), Void.class).withGuestAuthentication().appendEncodedPath(MESSAGE_PATH).appendEncodedPath(MARK_MESSAGE_PATH).appendPath(str).acceptsAll().execute();
    }
}
