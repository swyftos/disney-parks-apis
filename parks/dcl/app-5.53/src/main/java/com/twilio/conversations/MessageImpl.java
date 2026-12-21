package com.twilio.conversations;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.hybrid.data.HexAttribute;
import com.twilio.conversations.content.ContentData;
import com.twilio.conversations.content.ContentExtensionsKt;
import com.twilio.conversations.extensions.MediaClientExtensionsKt;
import com.twilio.conversations.internal.CallbackListenerForwarder;
import com.twilio.conversations.internal.DateUtils;
import com.twilio.conversations.internal.StatusListenerForwarder;
import com.twilio.conversations.media.MediaClient;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.util.TwilioException;
import com.twilio.util.TwilioLogger;
import com.twilio.util.TwilioLoggerKt;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.json.JSONException;

/* JADX INFO: compiled from: MessageImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001cB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u0015\u001a\u00020\u0016H\u0096 J\t\u0010\u0017\u001a\u00020\u0016H\u0096 J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016J\t\u0010\u0019\u001a\u00020\u0016H\u0096 J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0016H\u0096 J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0096 J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0016H\u0016J\u0016\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$H\u0016J\u000e\u0010&\u001a\u00020%H\u0082@¢\u0006\u0002\u0010'J\u001c\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u00162\b\u0010#\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020\u0016H\u0016J\b\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u0016H\u0016J\b\u00100\u001a\u000201H\u0016J\t\u00102\u001a\u00020\u0004H\u0096 J\b\u00103\u001a\u000204H\u0016J\u001a\u00105\u001a\u00020)2\u0006\u00106\u001a\u0002042\b\u0010#\u001a\u0004\u0018\u00010+H\u0016J\b\u00107\u001a\u000208H\u0016J\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=H\u0016J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020;0:H\u0016J\n\u0010@\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010@\u001a\u0004\u0018\u00010;2\u0006\u0010A\u001a\u00020\u0016H\u0016J\n\u0010B\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010B\u001a\u0004\u0018\u00010;2\u0006\u0010A\u001a\u00020\u0016H\u0016J\"\u0010C\u001a\u00020\"2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160D0$H\u0016J0\u0010E\u001a\u00020\"2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020;0:2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160D0$H\u0016J0\u0010G\u001a\u00020\"2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00160:2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160D0$H\u0016J\u001e\u0010I\u001a\u00020)2\u0014\u0010#\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0:\u0018\u00010$H\u0016J\b\u0010K\u001a\u00020)H\u0016J\u001e\u0010L\u001a\u00020\"2\u0006\u0010M\u001a\u00020\u00162\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00160$H\u0002J\u0010\u0010N\u001a\u00020)2\u0006\u0010O\u001a\u00020\u0016H\u0002J\t\u0010P\u001a\u00020QH\u0082 J\t\u0010R\u001a\u00020\u0016H\u0082 J\t\u0010S\u001a\u00020.H\u0082 J\t\u0010T\u001a\u00020\u0016H\u0082 J\t\u0010U\u001a\u000201H\u0082 J\u000b\u0010V\u001a\u0004\u0018\u00010\u0016H\u0082 J\u000b\u0010W\u001a\u0004\u0018\u00010\u0016H\u0082 J\t\u0010X\u001a\u00020\u0016H\u0082 J\u001b\u0010Y\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020+H\u0082 J\u0019\u0010Z\u001a\u00020)2\u0006\u0010[\u001a\u00020\u00162\u0006\u0010#\u001a\u00020+H\u0082 J\t\u0010\\\u001a\u00020\u0016H\u0082 J\t\u0010]\u001a\u000208H\u0082 J\u001d\u0010^\u001a\u00020)2\u0012\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0:0$H\u0082 J\"\u0010_\u001a\b\u0012\u0004\u0012\u00020;0:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00160`H\u0082 ¢\u0006\u0002\u0010aJ\t\u0010b\u001a\u00020)H\u0082 R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR#\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013¨\u0006d"}, d2 = {"Lcom/twilio/conversations/MessageImpl;", "Lcom/twilio/conversations/Message;", "Lcom/twilio/conversations/Disposable;", "nativeHandle", "", "<init>", "(J)V", "isDisposed", "", "mediaClient", "Lcom/twilio/conversations/media/MediaClient;", "getMediaClient", "()Lcom/twilio/conversations/media/MediaClient;", "mediaClient$delegate", "Lkotlin/Lazy;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "kotlin.jvm.PlatformType", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "coroutineScope$delegate", "getSid", "", "getAuthor", "getSubject", "getDateCreated", "getDateCreatedAsDate", "Ljava/util/Date;", "getDateUpdated", "getDateUpdatedAsDate", "getLastUpdatedBy", "getBody", "getContentSid", "getContentData", "Lcom/twilio/conversations/CancellationToken;", "listener", "Lcom/twilio/conversations/CallbackListener;", "Lcom/twilio/conversations/content/ContentData;", "downloadContentData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBody", "", "body", "Lcom/twilio/conversations/StatusListener;", "getConversationSid", "getConversation", "Lcom/twilio/conversations/Conversation;", "getParticipantSid", "getParticipant", "Lcom/twilio/conversations/Participant;", "getMessageIndex", "getAttributes", "Lcom/twilio/conversations/Attributes;", "setAttributes", "attributes", "getAggregatedDeliveryReceipt", "Lcom/twilio/conversations/AggregatedDeliveryReceipt;", "getMediaByCategories", "", "Lcom/twilio/conversations/Media;", "categories", "", "Lcom/twilio/conversations/MediaCategory;", "getAttachedMedia", "getEmailBody", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, "getEmailHistory", "getTemporaryContentUrlsForAttachedMedia", "", "getTemporaryContentUrlsForMedia", "media", "getTemporaryContentUrlsForMediaSids", "mediaSids", "getDetailedDeliveryReceiptList", "Lcom/twilio/conversations/DetailedDeliveryReceipt;", "dispose", "getTemporaryContentUrl", "mediaSid", "checkDisposed", HexAttribute.HEX_ATTR_JSERROR_METHOD, "nativeGetConversationsClient", "Lcom/twilio/conversations/ConversationsClientImpl;", "nativeGetChannelSid", "nativeGetChannel", "nativeGetMemberSid", "nativeGetMember", "nativeGetSubject", "nativeGetContentSid", "nativeGetMessageBody", "nativeUpdateMessageBody", "nativeUpdateAttributes", "attrString", "nativeGetAttributes", "nativeGetAggregatedDelivery", "nativeGetDetailedDeliveryReceiptList", "nativeGetMediaByCategories", "", "([Ljava/lang/String;)Ljava/util/List;", "nativeDispose", "MediaImpl", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMessageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageImpl.kt\ncom/twilio/conversations/MessageImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,268:1\n230#2,2:269\n1557#2:272\n1628#2,3:273\n295#2,2:278\n295#2,2:280\n96#3:271\n37#4,2:276\n*S KotlinDebug\n*F\n+ 1 MessageImpl.kt\ncom/twilio/conversations/MessageImpl\n*L\n112#1:269,2\n175#1:272\n175#1:273,3\n186#1:278,2\n194#1:280,2\n115#1:271\n175#1:276,2\n*E\n"})
public final class MessageImpl implements Message, Disposable {
    private boolean isDisposed;
    private long nativeHandle;

    /* JADX INFO: renamed from: mediaClient$delegate, reason: from kotlin metadata */
    private final Lazy mediaClient = LazyKt.lazy(new Function0() { // from class: com.twilio.conversations.MessageImpl$$ExternalSyntheticLambda2
        public final Object invoke() {
            return MessageImpl.mediaClient_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: coroutineScope$delegate, reason: from kotlin metadata */
    private final Lazy coroutineScope = LazyKt.lazy(new Function0() { // from class: com.twilio.conversations.MessageImpl$$ExternalSyntheticLambda3
        public final Object invoke() {
            return MessageImpl.coroutineScope_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: com.twilio.conversations.MessageImpl$downloadContentData$1, reason: invalid class name */
    /* JADX INFO: compiled from: MessageImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.MessageImpl", f = "MessageImpl.kt", i = {0, 0}, l = {114}, m = "downloadContentData", n = {"twilioPrefix", "contentMedia"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessageImpl.this.downloadContentData(this);
        }
    }

    private final native void nativeDispose();

    private final native AggregatedDeliveryReceipt nativeGetAggregatedDelivery();

    private final native String nativeGetAttributes();

    private final native Conversation nativeGetChannel();

    private final native String nativeGetChannelSid();

    private final native String nativeGetContentSid();

    private final native ConversationsClientImpl nativeGetConversationsClient();

    private final native void nativeGetDetailedDeliveryReceiptList(CallbackListener<List<DetailedDeliveryReceipt>> listener);

    private final native List<Media> nativeGetMediaByCategories(String[] categories);

    private final native Participant nativeGetMember();

    private final native String nativeGetMemberSid();

    private final native String nativeGetMessageBody();

    private final native String nativeGetSubject();

    private final native void nativeUpdateAttributes(String attrString, StatusListener listener);

    private final native void nativeUpdateMessageBody(String body, StatusListener listener);

    @Override // com.twilio.conversations.Message
    public native String getAuthor();

    @Override // com.twilio.conversations.Message
    public native String getDateCreated();

    @Override // com.twilio.conversations.Message
    public native String getDateUpdated();

    @Override // com.twilio.conversations.Message
    public native String getLastUpdatedBy();

    @Override // com.twilio.conversations.Message
    public native long getMessageIndex();

    @Override // com.twilio.conversations.Message
    public native String getSid();

    protected MessageImpl(long j) {
        this.nativeHandle = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaClient getMediaClient() {
        Object value = this.mediaClient.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MediaClient) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaClient mediaClient_delegate$lambda$0(MessageImpl messageImpl) {
        Intrinsics.checkNotNullParameter(messageImpl, "this$0");
        return messageImpl.nativeGetConversationsClient().getMediaClient();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope coroutineScope_delegate$lambda$1(MessageImpl messageImpl) {
        Intrinsics.checkNotNullParameter(messageImpl, "this$0");
        return messageImpl.nativeGetConversationsClient().getCoroutineScope();
    }

    private final CoroutineScope getCoroutineScope() {
        return (CoroutineScope) this.coroutineScope.getValue();
    }

    /* JADX INFO: compiled from: MessageImpl.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/twilio/conversations/MessageImpl$MediaImpl;", "Lcom/twilio/conversations/Media;", "message", "Lcom/twilio/conversations/MessageImpl;", "sid", "", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE, "filename", "size", "", "<init>", "(Lcom/twilio/conversations/MessageImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getSid", "()Ljava/lang/String;", "getContentType", "getFilename", "getSize", "()J", "Lcom/twilio/conversations/MediaCategory;", "getCategory", "()Lcom/twilio/conversations/MediaCategory;", "getTemporaryContentUrl", "Lcom/twilio/conversations/CancellationToken;", "listener", "Lcom/twilio/conversations/CallbackListener;", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class MediaImpl implements Media {
        private final MediaCategory category;
        private final String contentType;
        private final String filename;
        private final MessageImpl message;
        private final String sid;
        private final long size;

        public MediaImpl(MessageImpl messageImpl, String str, String str2, String str3, String str4, long j) {
            Intrinsics.checkNotNullParameter(messageImpl, "message");
            Intrinsics.checkNotNullParameter(str, "sid");
            Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str3, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE);
            this.message = messageImpl;
            this.sid = str;
            this.contentType = str2;
            this.filename = str4;
            this.size = j;
            this.category = MediaCategory.INSTANCE.fromString(str3);
        }

        @Override // com.twilio.conversations.Media
        public String getSid() {
            return this.sid;
        }

        @Override // com.twilio.conversations.Media
        public String getContentType() {
            return this.contentType;
        }

        @Override // com.twilio.conversations.Media
        public String getFilename() {
            return this.filename;
        }

        @Override // com.twilio.conversations.Media
        public long getSize() {
            return this.size;
        }

        @Override // com.twilio.conversations.Media
        public MediaCategory getCategory() {
            return this.category;
        }

        @Override // com.twilio.conversations.Media
        public CancellationToken getTemporaryContentUrl(CallbackListener<String> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            return this.message.getTemporaryContentUrl(getSid(), listener);
        }
    }

    @Override // com.twilio.conversations.Message
    public String getSubject() {
        checkDisposed("getSubject");
        return nativeGetSubject();
    }

    @Override // com.twilio.conversations.Message
    public Date getDateCreatedAsDate() {
        checkDisposed("getDateCreatedAsDate");
        Date iso8601DateTime = DateUtils.parseIso8601DateTime(getDateCreated());
        Intrinsics.checkNotNullExpressionValue(iso8601DateTime, "parseIso8601DateTime(...)");
        return iso8601DateTime;
    }

    @Override // com.twilio.conversations.Message
    public Date getDateUpdatedAsDate() {
        checkDisposed("getDateUpdatedAsDate");
        Date iso8601DateTime = DateUtils.parseIso8601DateTime(getDateUpdated());
        Intrinsics.checkNotNullExpressionValue(iso8601DateTime, "parseIso8601DateTime(...)");
        return iso8601DateTime;
    }

    @Override // com.twilio.conversations.Message
    public String getBody() {
        checkDisposed("getMessageBody");
        return nativeGetMessageBody();
    }

    @Override // com.twilio.conversations.Message
    public String getContentSid() {
        checkDisposed("getContentSid");
        return nativeGetContentSid();
    }

    @Override // com.twilio.conversations.Message
    public CancellationToken getContentData(CallbackListener<ContentData> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CallbackListenerForwarder callbackListenerForwarder = new CallbackListenerForwarder(listener);
        CoroutineScope coroutineScope = getCoroutineScope();
        Intrinsics.checkNotNullExpressionValue(coroutineScope, "<get-coroutineScope>(...)");
        final Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new MessageImpl$getContentData$job$1(callbackListenerForwarder, this, null), 3, (Object) null);
        return new CancellationToken() { // from class: com.twilio.conversations.MessageImpl$$ExternalSyntheticLambda0
            @Override // com.twilio.conversations.CancellationToken
            public final void cancel() {
                MessageImpl.getContentData$lambda$2(jobLaunch$default);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getContentData$lambda$2(Job job) {
        Intrinsics.checkNotNullParameter(job, "$job");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object downloadContentData(Continuation<? super ContentData> continuation) throws TwilioException {
        AnonymousClass1 anonymousClass1;
        Media media;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objDownloadJsonMediaAsText = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDownloadJsonMediaAsText);
            if (getContentSid() == null) {
                throw new TwilioException(new ErrorInfo(ErrorReason.NoContentSid, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null), null, 2, null);
            }
            for (Media media2 : getMediaByCategories(SetsKt.setOf(MediaCategory.BODY))) {
                if (StringsKt.startsWith$default(media2.getContentType(), "application/x-vnd.com.twilio.rich.", false, 2, (Object) null)) {
                    MediaClient mediaClient = getMediaClient();
                    String sid = media2.getSid();
                    anonymousClass1.L$0 = "application/x-vnd.com.twilio.rich.";
                    anonymousClass1.L$1 = media2;
                    anonymousClass1.label = 1;
                    objDownloadJsonMediaAsText = mediaClient.downloadJsonMediaAsText(sid, anonymousClass1);
                    if (objDownloadJsonMediaAsText == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    media = media2;
                    str = "application/x-vnd.com.twilio.rich.";
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        media = (Media) anonymousClass1.L$1;
        str = (String) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objDownloadJsonMediaAsText);
        Json json = InternalUtilsKt.getJson();
        json.getSerializersModule();
        return ContentExtensionsKt.toContentData(JsonElementKt.getJsonObject((JsonElement) CollectionsKt.first(((JsonObject) json.decodeFromString(JsonObject.Companion.serializer(), (String) objDownloadJsonMediaAsText)).values())), StringsKt.replace$default(StringsKt.removePrefix(media.getContentType(), str), '.', '/', false, 4, (Object) null));
    }

    @Override // com.twilio.conversations.Message
    public void updateBody(String body, StatusListener listener) {
        checkDisposed("updateMessageBody");
        nativeUpdateMessageBody(body, new StatusListenerForwarder(listener));
    }

    @Override // com.twilio.conversations.Message
    public String getConversationSid() {
        checkDisposed("getConversationSid");
        return nativeGetChannelSid();
    }

    @Override // com.twilio.conversations.Message
    public Conversation getConversation() {
        checkDisposed("getConversation");
        return nativeGetChannel();
    }

    @Override // com.twilio.conversations.Message
    public String getParticipantSid() {
        checkDisposed("getParticipantSid");
        return nativeGetMemberSid();
    }

    @Override // com.twilio.conversations.Message
    public Participant getParticipant() {
        checkDisposed("getParticipant");
        return nativeGetMember();
    }

    @Override // com.twilio.conversations.Message
    public Attributes getAttributes() {
        checkDisposed("getAttributes");
        try {
            return Attributes.parse(nativeGetAttributes());
        } catch (JSONException e) {
            TwilioLoggerKt.getLogger(this).e("Unable to parse message attributes", e);
            return Attributes.DEFAULT;
        }
    }

    @Override // com.twilio.conversations.Message
    public void setAttributes(Attributes attributes, StatusListener listener) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        checkDisposed("setAttributes");
        nativeUpdateAttributes(String.valueOf(attributes), new StatusListenerForwarder(listener));
    }

    @Override // com.twilio.conversations.Message
    public AggregatedDeliveryReceipt getAggregatedDeliveryReceipt() {
        checkDisposed("getAggregatedDeliveryReceipt");
        return nativeGetAggregatedDelivery();
    }

    @Override // com.twilio.conversations.Message
    public List<Media> getMediaByCategories(Set<? extends MediaCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        checkDisposed("getMediaByCategories");
        Set<? extends MediaCategory> set = categories;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaCategory) it.next()).getValue());
        }
        return nativeGetMediaByCategories((String[]) arrayList.toArray(new String[0]));
    }

    @Override // com.twilio.conversations.Message
    public List<Media> getAttachedMedia() {
        return getMediaByCategories(SetsKt.setOf(MediaCategory.MEDIA));
    }

    @Override // com.twilio.conversations.Message
    public Media getEmailBody() {
        return getEmailBody("text/plain");
    }

    @Override // com.twilio.conversations.Message
    public Media getEmailBody(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Object obj = null;
        if (!getConversation().getLimits().getEmailBodiesAllowedContentTypes().contains(contentType)) {
            return null;
        }
        for (Object obj2 : getMediaByCategories(SetsKt.setOf(MediaCategory.BODY))) {
            if (Intrinsics.areEqual(((Media) obj2).getContentType(), contentType)) {
                obj = obj2;
                break;
            }
        }
        return (Media) obj;
    }

    @Override // com.twilio.conversations.Message
    public Media getEmailHistory() {
        return getEmailHistory("text/plain");
    }

    @Override // com.twilio.conversations.Message
    public Media getEmailHistory(String contentType) {
        Intrinsics.checkNotNullParameter(contentType, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        Object obj = null;
        if (!getConversation().getLimits().getEmailHistoriesAllowedContentTypes().contains(contentType)) {
            return null;
        }
        for (Object obj2 : getMediaByCategories(SetsKt.setOf(MediaCategory.HISTORY))) {
            if (Intrinsics.areEqual(((Media) obj2).getContentType(), contentType)) {
                obj = obj2;
                break;
            }
        }
        return (Media) obj;
    }

    @Override // com.twilio.conversations.Message
    public CancellationToken getTemporaryContentUrlsForAttachedMedia(CallbackListener<Map<String, String>> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return getTemporaryContentUrlsForMedia(getAttachedMedia(), listener);
    }

    @Override // com.twilio.conversations.Message
    public CancellationToken getTemporaryContentUrlsForMedia(List<? extends Media> media, CallbackListener<Map<String, String>> listener) {
        Intrinsics.checkNotNullParameter(media, "media");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MediaClient mediaClient = getMediaClient();
        CoroutineScope coroutineScope = getCoroutineScope();
        Intrinsics.checkNotNullExpressionValue(coroutineScope, "<get-coroutineScope>(...)");
        return MediaClientExtensionsKt.getTemporaryContentUrlsForMedia(mediaClient, coroutineScope, media, listener);
    }

    @Override // com.twilio.conversations.Message
    public CancellationToken getTemporaryContentUrlsForMediaSids(List<String> mediaSids, CallbackListener<Map<String, String>> listener) {
        Intrinsics.checkNotNullParameter(mediaSids, "mediaSids");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MediaClient mediaClient = getMediaClient();
        CoroutineScope coroutineScope = getCoroutineScope();
        Intrinsics.checkNotNullExpressionValue(coroutineScope, "<get-coroutineScope>(...)");
        return MediaClientExtensionsKt.getTemporaryContentUrlsForMediaSids(mediaClient, coroutineScope, mediaSids, listener);
    }

    @Override // com.twilio.conversations.Message
    public void getDetailedDeliveryReceiptList(CallbackListener<List<DetailedDeliveryReceipt>> listener) {
        checkDisposed("getDetailedDeliveryReceiptList");
        nativeGetDetailedDeliveryReceiptList(new CallbackListenerForwarder(listener));
    }

    @Override // com.twilio.conversations.Disposable
    public void dispose() {
        synchronized (this) {
            try {
                checkDisposed("dispose");
                if (!this.isDisposed) {
                    nativeDispose();
                }
                this.nativeHandle = 0L;
                this.isDisposed = true;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CancellationToken getTemporaryContentUrl(String mediaSid, CallbackListener<String> listener) {
        CallbackListenerForwarder callbackListenerForwarder = new CallbackListenerForwarder(listener);
        CoroutineScope coroutineScope = getCoroutineScope();
        Intrinsics.checkNotNullExpressionValue(coroutineScope, "<get-coroutineScope>(...)");
        final Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new MessageImpl$getTemporaryContentUrl$job$1(callbackListenerForwarder, this, mediaSid, null), 3, (Object) null);
        return new CancellationToken() { // from class: com.twilio.conversations.MessageImpl$$ExternalSyntheticLambda1
            @Override // com.twilio.conversations.CancellationToken
            public final void cancel() {
                MessageImpl.getTemporaryContentUrl$lambda$8(jobLaunch$default);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTemporaryContentUrl$lambda$8(Job job) {
        Intrinsics.checkNotNullParameter(job, "$job");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
    }

    private final void checkDisposed(String method) {
        if (this.isDisposed) {
            TwilioLogger.e$default(TwilioLoggerKt.getLogger(this), "Attempt to use disposed object in Message#" + method, (Throwable) null, 2, (Object) null);
        }
    }
}
