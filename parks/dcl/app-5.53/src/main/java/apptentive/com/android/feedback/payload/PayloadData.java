package apptentive.com.android.feedback.payload;

import apptentive.com.android.feedback.utils.StreamSearcher;
import apptentive.com.android.network.HttpMethod;
import apptentive.com.android.util.UUIDUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PayloadData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0011HÆ\u0003J\t\u0010/\u001a\u00020\u0013HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\rHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u000fHÆ\u0003J}\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001J\u0013\u00109\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010;\u001a\u00020<H\u0016J\u000e\u0010=\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J\b\u0010>\u001a\u00020\u0003H\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006?"}, d2 = {"Lapptentive/com/android/feedback/payload/PayloadData;", "", "nonce", "", "tag", "token", "conversationId", "isEncrypted", "", "type", "Lapptentive/com/android/feedback/payload/PayloadType;", "path", "method", "Lapptentive/com/android/network/HttpMethod;", "mediaType", "Lapptentive/com/android/feedback/payload/MediaType;", "data", "", "sidecarData", "Lapptentive/com/android/feedback/payload/SidecarData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLapptentive/com/android/feedback/payload/PayloadType;Ljava/lang/String;Lapptentive/com/android/network/HttpMethod;Lapptentive/com/android/feedback/payload/MediaType;[BLapptentive/com/android/feedback/payload/SidecarData;)V", "getConversationId", "()Ljava/lang/String;", "setConversationId", "(Ljava/lang/String;)V", "getData", "()[B", "setData", "([B)V", "()Z", "setEncrypted", "(Z)V", "getMediaType", "()Lapptentive/com/android/feedback/payload/MediaType;", "getMethod", "()Lapptentive/com/android/network/HttpMethod;", "getNonce", "getPath", "getSidecarData", "()Lapptentive/com/android/feedback/payload/SidecarData;", "getTag", "getToken", "setToken", "getType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "resolvePath", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PayloadData {
    private String conversationId;
    private byte[] data;
    private boolean isEncrypted;
    private final MediaType mediaType;
    private final HttpMethod method;
    private final String nonce;
    private final String path;
    private final transient SidecarData sidecarData;
    private final String tag;
    private String token;
    private final PayloadType type;

    public static /* synthetic */ PayloadData copy$default(PayloadData payloadData, String str, String str2, String str3, String str4, boolean z, PayloadType payloadType, String str5, HttpMethod httpMethod, MediaType mediaType, byte[] bArr, SidecarData sidecarData, int i, Object obj) {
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
            httpMethod = payloadData.method;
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
        HttpMethod httpMethod2 = httpMethod;
        MediaType mediaType2 = mediaType;
        PayloadType payloadType2 = payloadType;
        String str6 = str5;
        boolean z2 = z;
        String str7 = str3;
        return payloadData.copy(str, str2, str7, str4, z2, payloadType2, str6, httpMethod2, mediaType2, bArr2, sidecarData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final SidecarData getSidecarData() {
        return this.sidecarData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEncrypted() {
        return this.isEncrypted;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PayloadType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final HttpMethod getMethod() {
        return this.method;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final PayloadData copy(String nonce, String tag, String token, String conversationId, boolean isEncrypted, PayloadType type, String path, HttpMethod method, MediaType mediaType, byte[] data, SidecarData sidecarData) {
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sidecarData, "sidecarData");
        return new PayloadData(nonce, tag, token, conversationId, isEncrypted, type, path, method, mediaType, data, sidecarData);
    }

    public PayloadData(String str, String str2, String str3, String str4, boolean z, PayloadType payloadType, String str5, HttpMethod httpMethod, MediaType mediaType, byte[] bArr, SidecarData sidecarData) {
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, "tag");
        Intrinsics.checkNotNullParameter(payloadType, "type");
        Intrinsics.checkNotNullParameter(str5, "path");
        Intrinsics.checkNotNullParameter(httpMethod, "method");
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(sidecarData, "sidecarData");
        this.nonce = str;
        this.tag = str2;
        this.token = str3;
        this.conversationId = str4;
        this.isEncrypted = z;
        this.type = payloadType;
        this.path = str5;
        this.method = httpMethod;
        this.mediaType = mediaType;
        this.data = bArr;
        this.sidecarData = sidecarData;
    }

    public /* synthetic */ PayloadData(String str, String str2, String str3, String str4, boolean z, PayloadType payloadType, String str5, HttpMethod httpMethod, MediaType mediaType, byte[] bArr, SidecarData sidecarData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUIDUtils.generateUUID() : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? false : z, payloadType, str5, httpMethod, mediaType, bArr, (i & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? new SidecarData(null, null, 3, null) : sidecarData);
    }

    public final String getNonce() {
        return this.nonce;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final boolean isEncrypted() {
        return this.isEncrypted;
    }

    public final void setEncrypted(boolean z) {
        this.isEncrypted = z;
    }

    public final PayloadType getType() {
        return this.type;
    }

    public final String getPath() {
        return this.path;
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final void setData(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.data = bArr;
    }

    public final SidecarData getSidecarData() {
        return this.sidecarData;
    }

    public final String resolvePath(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return StringsKt.replace$default(this.path, ":conversation_id", conversationId, false, 4, (Object) null);
    }

    public String toString() {
        return PayloadData.class.getSimpleName() + "(nonce=" + this.nonce + ", type=" + this.type + ", tag=" + this.tag + ", token=" + this.token + ", conversationId = " + this.conversationId + ", isEncrypted=" + this.isEncrypted + ", mediaType=" + this.mediaType + ", dataFilePath=" + this.sidecarData.getDataFilePath() + ", data=" + this.data.length + " bytes)";
    }

    public boolean equals(Object other) {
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

    public int hashCode() {
        int iHashCode = ((((this.nonce.hashCode() * 31) + this.type.hashCode()) * 31) + this.tag.hashCode()) * 31;
        String str = this.token;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.conversationId;
        int iHashCode3 = (((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isEncrypted)) * 31) + this.path.hashCode()) * 31) + this.method.hashCode()) * 31;
        MediaType mediaType = this.mediaType;
        return ((((iHashCode3 + (mediaType != null ? mediaType.hashCode() : 0)) * 31) + this.sidecarData.hashCode()) * 31) + Arrays.hashCode(this.data);
    }
}
