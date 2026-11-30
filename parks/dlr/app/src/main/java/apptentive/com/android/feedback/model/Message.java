package apptentive.com.android.feedback.model;

import apptentive.com.android.core.w;
import apptentive.com.android.feedback.model.payloads.MessagePayload;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.utils.StreamSearcher;
import fb.d;
import fb.g;
import fb.n;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b6\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 T2\u00020\u0001:\u0003STUB·\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\f\b\u0002\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018¢\u0006\u0002\u0010\u0019J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010>\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\r\u0010?\u001a\u00060\u0014j\u0002`\u0015HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0019\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010G\u001a\u00020\rHÆ\u0003J\t\u0010H\u001a\u00020\u000fHÆ\u0003J\u0010\u0010I\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJÆ\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\f\b\u0002\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0018\b\u0002\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u000f2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\u0006\u0010P\u001a\u00020QJ\t\u0010R\u001a\u00020\u0003HÖ\u0001R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001e\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R!\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010+R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b,\u0010\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\"R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b5\u0010\u001f\"\u0004\b6\u00107R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\"\"\u0004\b;\u0010+¨\u0006V"}, d2 = {"Lapptentive/com/android/feedback/model/Message;", "", "id", "", "nonce", "type", "sender", "Lapptentive/com/android/feedback/model/Sender;", NotificationUtils.BODY_DEFAULT, "attachments", "", "Lapptentive/com/android/feedback/model/Message$Attachment;", "messageStatus", "Lapptentive/com/android/feedback/model/Message$Status;", "inbound", "", "hidden", "automated", "read", "createdAt", "", "Lapptentive/com/android/core/TimeInterval;", "groupTimestamp", "customData", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/model/Sender;Ljava/lang/String;Ljava/util/List;Lapptentive/com/android/feedback/model/Message$Status;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;DLjava/lang/String;Ljava/util/Map;)V", "getAttachments", "()Ljava/util/List;", "setAttachments", "(Ljava/util/List;)V", "getAutomated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBody", "()Ljava/lang/String;", "getCreatedAt", "()D", "setCreatedAt", "(D)V", "getCustomData", "()Ljava/util/Map;", "getGroupTimestamp", "setGroupTimestamp", "(Ljava/lang/String;)V", "getHidden", "getId", "getInbound", "()Z", "getMessageStatus", "()Lapptentive/com/android/feedback/model/Message$Status;", "setMessageStatus", "(Lapptentive/com/android/feedback/model/Message$Status;)V", "getNonce", "getRead", "setRead", "(Ljava/lang/Boolean;)V", "getSender", "()Lapptentive/com/android/feedback/model/Sender;", "getType", "setType", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/model/Sender;Ljava/lang/String;Ljava/util/List;Lapptentive/com/android/feedback/model/Message$Status;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;DLjava/lang/String;Ljava/util/Map;)Lapptentive/com/android/feedback/model/Message;", "equals", "other", "hashCode", "", "toMessagePayload", "Lapptentive/com/android/feedback/model/payloads/MessagePayload;", "toString", "Attachment", "Companion", "Status", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Message {

    @NotNull
    public static final String MESSAGE_TYPE_COMPOUND = "CompoundMessage";

    @NotNull
    public static final String MESSAGE_TYPE_TEXT = "Text";

    @Nullable
    private List<Attachment> attachments;

    @Nullable
    private final Boolean automated;

    @Nullable
    private final String body;
    private double createdAt;

    @Nullable
    private final Map<String, Object> customData;

    @Nullable
    private String groupTimestamp;

    @Nullable
    private final Boolean hidden;

    @Nullable
    private final String id;
    private final boolean inbound;

    @NotNull
    private Status messageStatus;

    @NotNull
    private final String nonce;

    @Nullable
    private Boolean read;

    @Nullable
    private final Sender sender;

    @Nullable
    private String type;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\f\b\u0002\u0010\n\u001a\u00060\u000bj\u0002`\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\r\u0010/\u001a\u00060\u000bj\u0002`\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000fHÆ\u0003Js\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\f\b\u0002\u0010\n\u001a\u00060\u000bj\u0002`\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u00103\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u00105\u001a\u00020\u000fJ\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\n\u001a\u00060\u000bj\u0002`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014¨\u00069"}, d2 = {"Lapptentive/com/android/feedback/model/Message$Attachment;", "", "id", "", "contentType", "size", "", "url", "sourceUriOrPath", "localFilePath", "creationTime", "", "Lapptentive/com/android/core/TimeInterval;", "originalName", "isLoading", "", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Z)V", "getContentType", "()Ljava/lang/String;", "setContentType", "(Ljava/lang/String;)V", "getCreationTime", "()D", "setCreationTime", "(D)V", "getId", "setId", "()Z", "setLoading", "(Z)V", "getLocalFilePath", "setLocalFilePath", "getOriginalName", "setOriginalName", "getSize", "()J", "setSize", "(J)V", "getSourceUriOrPath", "getUrl", "setUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hasLocalFile", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Attachment {

        @Nullable
        private String contentType;
        private double creationTime;

        @Nullable
        private String id;
        private boolean isLoading;

        @Nullable
        private String localFilePath;

        @Nullable
        private String originalName;
        private long size;

        @Nullable
        private final String sourceUriOrPath;

        @Nullable
        private String url;

        public Attachment() {
            this(null, null, 0L, null, null, null, 0.0d, null, false, 511, null);
        }

        public static /* synthetic */ Attachment copy$default(Attachment attachment, String str, String str2, long j, String str3, String str4, String str5, double d, String str6, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attachment.id;
            }
            if ((i & 2) != 0) {
                str2 = attachment.contentType;
            }
            if ((i & 4) != 0) {
                j = attachment.size;
            }
            if ((i & 8) != 0) {
                str3 = attachment.url;
            }
            if ((i & 16) != 0) {
                str4 = attachment.sourceUriOrPath;
            }
            if ((i & 32) != 0) {
                str5 = attachment.localFilePath;
            }
            if ((i & 64) != 0) {
                d = attachment.creationTime;
            }
            if ((i & 128) != 0) {
                str6 = attachment.originalName;
            }
            if ((i & 256) != 0) {
                z = attachment.isLoading;
            }
            double d2 = d;
            String str7 = str5;
            String str8 = str3;
            long j2 = j;
            return attachment.copy(str, str2, j2, str8, str4, str7, d2, str6, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSourceUriOrPath() {
            return this.sourceUriOrPath;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLocalFilePath() {
            return this.localFilePath;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final double getCreationTime() {
            return this.creationTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getOriginalName() {
            return this.originalName;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final Attachment copy(@Nullable String id2, @Nullable String contentType, long size, @Nullable String url, @Nullable String sourceUriOrPath, @Nullable String localFilePath, double creationTime, @Nullable String originalName, boolean isLoading) {
            return new Attachment(id2, contentType, size, url, sourceUriOrPath, localFilePath, creationTime, originalName, isLoading);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attachment)) {
                return false;
            }
            Attachment attachment = (Attachment) other;
            return Intrinsics.areEqual(this.id, attachment.id) && Intrinsics.areEqual(this.contentType, attachment.contentType) && this.size == attachment.size && Intrinsics.areEqual(this.url, attachment.url) && Intrinsics.areEqual(this.sourceUriOrPath, attachment.sourceUriOrPath) && Intrinsics.areEqual(this.localFilePath, attachment.localFilePath) && Double.compare(this.creationTime, attachment.creationTime) == 0 && Intrinsics.areEqual(this.originalName, attachment.originalName) && this.isLoading == attachment.isLoading;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        public final double getCreationTime() {
            return this.creationTime;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getLocalFilePath() {
            return this.localFilePath;
        }

        @Nullable
        public final String getOriginalName() {
            return this.originalName;
        }

        public final long getSize() {
            return this.size;
        }

        @Nullable
        public final String getSourceUriOrPath() {
            return this.sourceUriOrPath;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final boolean hasLocalFile() {
            String str = this.localFilePath;
            if (str == null || str.length() == 0) {
                return false;
            }
            String str2 = this.localFilePath;
            if (str2 == null) {
                str2 = "";
            }
            return new File(str2).exists();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v18, types: [int] */
        /* JADX WARN: Type inference failed for: r4v2, types: [int] */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4 */
        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.contentType;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.size)) * 31;
            String str3 = this.url;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.sourceUriOrPath;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.localFilePath;
            int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Double.hashCode(this.creationTime)) * 31;
            String str6 = this.originalName;
            int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            boolean z = this.isLoading;
            ?? r4 = z;
            if (z) {
                r4 = 1;
            }
            return iHashCode6 + r4;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final void setContentType(@Nullable String str) {
            this.contentType = str;
        }

        public final void setCreationTime(double d) {
            this.creationTime = d;
        }

        public final void setId(@Nullable String str) {
            this.id = str;
        }

        public final void setLoading(boolean z) {
            this.isLoading = z;
        }

        public final void setLocalFilePath(@Nullable String str) {
            this.localFilePath = str;
        }

        public final void setOriginalName(@Nullable String str) {
            this.originalName = str;
        }

        public final void setSize(long j) {
            this.size = j;
        }

        public final void setUrl(@Nullable String str) {
            this.url = str;
        }

        @NotNull
        public String toString() {
            return "Attachment(id=" + this.id + ", contentType=" + this.contentType + ", size=" + this.size + ", url=" + this.url + ", sourceUriOrPath=" + this.sourceUriOrPath + ", localFilePath=" + this.localFilePath + ", creationTime=" + this.creationTime + ", originalName=" + this.originalName + ", isLoading=" + this.isLoading + ')';
        }

        public Attachment(@Nullable String str, @Nullable String str2, long j, @Nullable String str3, @Nullable String str4, @Nullable String str5, double d, @Nullable String str6, boolean z) {
            this.id = str;
            this.contentType = str2;
            this.size = j;
            this.url = str3;
            this.sourceUriOrPath = str4;
            this.localFilePath = str5;
            this.creationTime = d;
            this.originalName = str6;
            this.isLoading = z;
        }

        public /* synthetic */ Attachment(String str, String str2, long j, String str3, String str4, String str5, double d, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? w.g(System.currentTimeMillis()) : d, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lapptentive/com/android/feedback/model/Message$Status;", "", "(Ljava/lang/String;I)V", "Sending", "Sent", "Failed", "Saved", "Unknown", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Status {
        Sending,
        Sent,
        Failed,
        Saved,
        Unknown;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/model/Message$Status$Companion;", "", "()V", "parse", "Lapptentive/com/android/feedback/model/Message$Status;", "state", "", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Status parse(@NotNull String state) {
                Intrinsics.checkNotNullParameter(state, "state");
                try {
                    return Status.valueOf(state);
                } catch (IllegalArgumentException unused) {
                    d.d(g.a.p(), "Error parsing unknown Message.status: " + state);
                    return Status.Unknown;
                }
            }

            private Companion() {
            }
        }
    }

    public Message(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable Sender sender, @Nullable String str4, @Nullable List<Attachment> list, @NotNull Status status, boolean z, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, double d, @Nullable String str5, @Nullable Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str2, "nonce");
        Intrinsics.checkNotNullParameter(status, "messageStatus");
        this.id = str;
        this.nonce = str2;
        this.type = str3;
        this.sender = sender;
        this.body = str4;
        this.attachments = list;
        this.messageStatus = status;
        this.inbound = z;
        this.hidden = bool;
        this.automated = bool2;
        this.read = bool3;
        this.createdAt = d;
        this.groupTimestamp = str5;
        this.customData = map;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getAutomated() {
        return this.automated;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getRead() {
        return this.read;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGroupTimestamp() {
        return this.groupTimestamp;
    }

    @Nullable
    public final Map<String, Object> component14() {
        return this.customData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Sender getSender() {
        return this.sender;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @Nullable
    public final List<Attachment> component6() {
        return this.attachments;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Status getMessageStatus() {
        return this.messageStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getInbound() {
        return this.inbound;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    @NotNull
    public final Message copy(@Nullable String id2, @NotNull String nonce, @Nullable String type, @Nullable Sender sender, @Nullable String body, @Nullable List<Attachment> attachments, @NotNull Status messageStatus, boolean inbound, @Nullable Boolean hidden, @Nullable Boolean automated, @Nullable Boolean read, double createdAt, @Nullable String groupTimestamp, @Nullable Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(messageStatus, "messageStatus");
        return new Message(id2, nonce, type, sender, body, attachments, messageStatus, inbound, hidden, automated, read, createdAt, groupTimestamp, customData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.id, message.id) && Intrinsics.areEqual(this.nonce, message.nonce) && Intrinsics.areEqual(this.type, message.type) && Intrinsics.areEqual(this.sender, message.sender) && Intrinsics.areEqual(this.body, message.body) && Intrinsics.areEqual(this.attachments, message.attachments) && this.messageStatus == message.messageStatus && this.inbound == message.inbound && Intrinsics.areEqual(this.hidden, message.hidden) && Intrinsics.areEqual(this.automated, message.automated) && Intrinsics.areEqual(this.read, message.read) && Double.compare(this.createdAt, message.createdAt) == 0 && Intrinsics.areEqual(this.groupTimestamp, message.groupTimestamp) && Intrinsics.areEqual(this.customData, message.customData);
    }

    @Nullable
    public final List<Attachment> getAttachments() {
        return this.attachments;
    }

    @Nullable
    public final Boolean getAutomated() {
        return this.automated;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    public final double getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    @Nullable
    public final String getGroupTimestamp() {
        return this.groupTimestamp;
    }

    @Nullable
    public final Boolean getHidden() {
        return this.hidden;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final boolean getInbound() {
        return this.inbound;
    }

    @NotNull
    public final Status getMessageStatus() {
        return this.messageStatus;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @Nullable
    public final Boolean getRead() {
        return this.read;
    }

    @Nullable
    public final Sender getSender() {
        return this.sender;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17, types: [int] */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v41 */
    public int hashCode() {
        String str = this.id;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.nonce.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Sender sender = this.sender;
        int iHashCode3 = (iHashCode2 + (sender == null ? 0 : sender.hashCode())) * 31;
        String str3 = this.body;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Attachment> list = this.attachments;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.messageStatus.hashCode()) * 31;
        boolean z = this.inbound;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode5 + r2) * 31;
        Boolean bool = this.hidden;
        int iHashCode6 = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.automated;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.read;
        int iHashCode8 = (((iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31) + Double.hashCode(this.createdAt)) * 31;
        String str4 = this.groupTimestamp;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, Object> map = this.customData;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final void setAttachments(@Nullable List<Attachment> list) {
        this.attachments = list;
    }

    public final void setCreatedAt(double d) {
        this.createdAt = d;
    }

    public final void setGroupTimestamp(@Nullable String str) {
        this.groupTimestamp = str;
    }

    public final void setMessageStatus(@NotNull Status status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.messageStatus = status;
    }

    public final void setRead(@Nullable Boolean bool) {
        this.read = bool;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    @NotNull
    public final MessagePayload toMessagePayload() {
        String str = this.nonce;
        List<Attachment> listEmptyList = this.attachments;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new MessagePayload(str, listEmptyList, this.body, this.hidden, this.automated, this.customData);
    }

    @NotNull
    public String toString() {
        return "Message(id=" + this.id + ", nonce=" + this.nonce + ", type=" + this.type + ", sender=" + this.sender + ", body=" + this.body + ", attachments=" + this.attachments + ", messageStatus=" + this.messageStatus + ", inbound=" + this.inbound + ", hidden=" + this.hidden + ", automated=" + this.automated + ", read=" + this.read + ", createdAt=" + this.createdAt + ", groupTimestamp=" + this.groupTimestamp + ", customData=" + this.customData + ')';
    }

    public /* synthetic */ Message(String str, String str2, String str3, Sender sender, String str4, List list, Status status, boolean z, Boolean bool, Boolean bool2, Boolean bool3, double d, String str5, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? n.a() : str2, str3, sender, str4, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? Status.Unknown : status, (i & 128) != 0 ? false : z, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : bool2, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? Boolean.TRUE : bool3, (i & 2048) != 0 ? w.g(System.currentTimeMillis()) : d, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : map);
    }
}
