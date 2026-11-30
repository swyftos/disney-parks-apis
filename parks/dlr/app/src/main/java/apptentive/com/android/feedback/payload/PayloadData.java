package apptentive.com.android.feedback.payload;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.utils.StreamSearcher;
import bb.n;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b.\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0019J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0019J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J\u0010\u0010)\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b/\u00100J\u0084\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u00108R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u00103\u001a\u0004\b9\u0010\u0019\"\u0004\b:\u00108R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010;\u001a\u0004\b\b\u0010%\"\u0004\b<\u0010=R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010'R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b@\u0010\u0019R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010A\u001a\u0004\bB\u0010*R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bD\u0010,R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010E\u001a\u0004\bF\u0010.\"\u0004\bG\u0010HR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010I\u001a\u0004\bJ\u00100¨\u0006K"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadData;", "", "", "nonce", "tag", NotificationUtils.KEY_TOKEN, "conversationId", "", "isEncrypted", "Lapptentive/com/android/feedback/payload/PayloadType;", "type", "path", "Lbb/n;", "method", "Lapptentive/com/android/feedback/payload/MediaType;", "mediaType", "", "data", "Lapptentive/com/android/feedback/payload/SidecarData;", "sidecarData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLapptentive/com/android/feedback/payload/PayloadType;Ljava/lang/String;Lbb/n;Lapptentive/com/android/feedback/payload/MediaType;[BLapptentive/com/android/feedback/payload/SidecarData;)V", "resolvePath", "(Ljava/lang/String;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "component1", "component2", "component3", "component4", "component5", "()Z", "component6", "()Lapptentive/com/android/feedback/payload/PayloadType;", "component7", "component8", "()Lbb/n;", "component9", "()Lapptentive/com/android/feedback/payload/MediaType;", "component10", "()[B", "component11", "()Lapptentive/com/android/feedback/payload/SidecarData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLapptentive/com/android/feedback/payload/PayloadType;Ljava/lang/String;Lbb/n;Lapptentive/com/android/feedback/payload/MediaType;[BLapptentive/com/android/feedback/payload/SidecarData;)Lapptentive/com/android/feedback/payload/PayloadData;", "Ljava/lang/String;", "getNonce", "getTag", "getToken", "setToken", "(Ljava/lang/String;)V", "getConversationId", "setConversationId", "Z", "setEncrypted", "(Z)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getType", "getPath", "Lbb/n;", "getMethod", "Lapptentive/com/android/feedback/payload/MediaType;", "getMediaType", "[B", "getData", "setData", "([B)V", "Lapptentive/com/android/feedback/payload/SidecarData;", "getSidecarData", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PayloadData {

    @Nullable
    private String conversationId;

    @NotNull
    private byte[] data;
    private boolean isEncrypted;

    @Nullable
    private final MediaType mediaType;

    @NotNull
    private final n method;

    @NotNull
    private final String nonce;

    @NotNull
    private final String path;

    @NotNull
    private final transient SidecarData sidecarData;

    @NotNull
    private final String tag;

    @Nullable
    private String token;

    @NotNull
    private final PayloadType type;

    public PayloadData(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, boolean z, @NotNull PayloadType payloadType, @NotNull String str5, @NotNull n nVar, @Nullable MediaType mediaType, @NotNull byte[] bArr, @NotNull SidecarData sidecarData) {
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "tag");
        Intrinsics.checkNotNullParameter(payloadType, "type");
        Intrinsics.checkNotNullParameter(str5, "path");
        Intrinsics.checkNotNullParameter(nVar, "method");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(sidecarData, "sidecarData");
        this.nonce = str;
        this.tag = str2;
        this.token = str3;
        this.conversationId = str4;
        this.isEncrypted = z;
        this.type = payloadType;
        this.path = str5;
        this.method = nVar;
        this.mediaType = mediaType;
        this.data = bArr;
        this.sidecarData = sidecarData;
    }

    public static /* synthetic */ PayloadData copy$default(PayloadData payloadData, String str, String str2, String str3, String str4, boolean z, PayloadType payloadType, String str5, n nVar, MediaType mediaType, byte[] bArr, SidecarData sidecarData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payloadData.nonce;
        }
        if ((i & 2) != 0) {
            str2 = payloadData.tag;
        }
        if ((i & 4) != 0) {
            str3 = payloadData.token;
        }
        if ((i & 8) != 0) {
            str4 = payloadData.conversationId;
        }
        if ((i & 16) != 0) {
            z = payloadData.isEncrypted;
        }
        if ((i & 32) != 0) {
            payloadType = payloadData.type;
        }
        if ((i & 64) != 0) {
            str5 = payloadData.path;
        }
        if ((i & 128) != 0) {
            nVar = payloadData.method;
        }
        if ((i & 256) != 0) {
            mediaType = payloadData.mediaType;
        }
        if ((i & 512) != 0) {
            bArr = payloadData.data;
        }
        if ((i & StreamSearcher.MAX_PATTERN_LENGTH) != 0) {
            sidecarData = payloadData.sidecarData;
        }
        byte[] bArr2 = bArr;
        SidecarData sidecarData2 = sidecarData;
        n nVar2 = nVar;
        MediaType mediaType2 = mediaType;
        PayloadType payloadType2 = payloadType;
        String str6 = str5;
        boolean z2 = z;
        String str7 = str3;
        return payloadData.copy(str, str2, str7, str4, z2, payloadType2, str6, nVar2, mediaType2, bArr2, sidecarData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SidecarData getSidecarData() {
        return this.sidecarData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PayloadType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final n getMethod() {
        return this.method;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final PayloadData copy(@NotNull String nonce, @NotNull String tag, @Nullable String token, @Nullable String conversationId, boolean isEncrypted, @NotNull PayloadType type, @NotNull String path, @NotNull n method, @Nullable MediaType mediaType, @NotNull byte[] data, @NotNull SidecarData sidecarData) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sidecarData, "sidecarData");
        return new PayloadData(nonce, tag, token, conversationId, isEncrypted, type, path, method, mediaType, data, sidecarData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(PayloadData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type apptentive.com.android.feedback.payload.PayloadData");
        PayloadData payloadData = (PayloadData) other;
        return Intrinsics.areEqual(this.nonce, payloadData.nonce) && Intrinsics.areEqual(this.tag, payloadData.tag) && Intrinsics.areEqual(this.token, payloadData.token) && Intrinsics.areEqual(this.conversationId, payloadData.conversationId) && this.isEncrypted == payloadData.isEncrypted && this.type == payloadData.type && Intrinsics.areEqual(this.path, payloadData.path) && this.method == payloadData.method && Intrinsics.areEqual(this.mediaType, payloadData.mediaType) && Intrinsics.areEqual(this.sidecarData, payloadData.sidecarData) && Arrays.equals(this.data, payloadData.data);
    }

    @Nullable
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final byte[] getData() {
        return this.data;
    }

    @Nullable
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    @NotNull
    public final n getMethod() {
        return this.method;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final SidecarData getSidecarData() {
        return this.sidecarData;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final PayloadType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((this.nonce.hashCode() * 31) + this.type.hashCode()) * 31) + this.tag.hashCode()) * 31;
        String str = this.token;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.conversationId;
        int iHashCode3 = (((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEncrypted)) * 31) + this.path.hashCode()) * 31) + this.method.hashCode()) * 31;
        MediaType mediaType = this.mediaType;
        return ((((iHashCode3 + (mediaType != null ? mediaType.hashCode() : 0)) * 31) + this.sidecarData.hashCode()) * 31) + Arrays.hashCode(this.data);
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    @NotNull
    public final String resolvePath(@NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return StringsKt.replace$default(this.path, ":conversation_id", conversationId, false, 4, (Object) null);
    }

    public final void setConversationId(@Nullable String str) {
        this.conversationId = str;
    }

    public final void setData(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.data = bArr;
    }

    public final void setEncrypted(boolean z) {
        this.isEncrypted = z;
    }

    public final void setToken(@Nullable String str) {
        this.token = str;
    }

    @NotNull
    public String toString() {
        return PayloadData.class.getSimpleName() + "(nonce=" + this.nonce + ", type=" + this.type + ", tag=" + this.tag + ", token=" + this.token + ", conversationId = " + this.conversationId + ", isEncrypted=" + this.isEncrypted + ", mediaType=" + this.mediaType + ", dataFilePath=" + this.sidecarData.getDataFilePath() + ", data=" + this.data.length + " bytes)";
    }

    public /* synthetic */ PayloadData(String str, String str2, String str3, String str4, boolean z, PayloadType payloadType, String str5, n nVar, MediaType mediaType, byte[] bArr, SidecarData sidecarData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? fb.n.a() : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z, payloadType, str5, nVar, mediaType, bArr, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? new SidecarData(null, null, 3, null) : sidecarData);
    }
}
