package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.payload.MediaType;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttachmentPayloadPart.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/AttachmentPayloadPart;", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", MessagingConstants.ContentCard.UIKeys.CONTENT, "", "contentType", "Lapptentive/com/android/feedback/payload/MediaType;", "filename", "", "([BLapptentive/com/android/feedback/payload/MediaType;Ljava/lang/String;)V", "getContent", "()[B", "getContentType", "()Lapptentive/com/android/feedback/payload/MediaType;", "getFilename", "()Ljava/lang/String;", "parameterName", "getParameterName", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AttachmentPayloadPart implements PayloadPart {
    private final byte[] content;
    private final MediaType contentType;
    private final String filename;
    private final String parameterName;

    public AttachmentPayloadPart(byte[] bArr, MediaType mediaType, String str) {
        Intrinsics.checkNotNullParameter(bArr, MessagingConstants.ContentCard.UIKeys.CONTENT);
        Intrinsics.checkNotNullParameter(mediaType, "contentType");
        this.content = bArr;
        this.contentType = mediaType;
        this.filename = str;
        this.parameterName = "file[]";
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public byte[] getContent() {
        return this.content;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getContentDisposition() {
        return PayloadPart.DefaultImpls.getContentDisposition(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public MediaType getContentType() {
        return this.contentType;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getFilename() {
        return this.filename;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getMultipartHeaders() {
        return PayloadPart.DefaultImpls.getMultipartHeaders(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getParameterName() {
        return this.parameterName;
    }
}
