package com.disney.messaging.mobile.android.lib.webService.inbox;

import com.disney.messaging.mobile.android.lib.model.inbox.InboxMessage;
import com.disney.messaging.mobile.android.lib.model.inbox.InboxPage;
import org.jivesoftware.smackx.jingle_filetransfer.element.Range;
import retrofit2.Call;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
public interface InboxWebService {
    @DELETE("/guests/{externalId}/inboxes/{inboxId}/messages/{messageId}")
    Call<Object> deleteMessage(@Path("externalId") String str, @Path("messageId") String str2, @Path("inboxId") String str3);

    @GET("guests/{externalId}/inboxes/{inboxId}/messages/")
    Call<InboxPage> getInboxList(@Path("externalId") String str, @Path("inboxId") String str2, @Query(Range.ATTR_OFFSET) int i, @Query("limit") int i2);

    @GET("guests/{externalId}/inboxes/{inboxId}/messages/{messageId}")
    Call<InboxMessage> getItemDetail(@Path("externalId") String str, @Path("messageId") String str2, @Path("inboxId") String str3);

    @POST("guests/{externalId}/inboxes/{inboxId}/messages/{messageId}/read")
    Call<String> markAsRead(@Path("externalId") String str, @Path("messageId") String str2, @Path("inboxId") String str3);

    @POST("guests/{externalId}/inboxes/{inboxId}/messages/{messageId}/unread")
    Call<Void> markAsUnread(@Path("externalId") String str, @Path("messageId") String str2, @Path("inboxId") String str3);
}
