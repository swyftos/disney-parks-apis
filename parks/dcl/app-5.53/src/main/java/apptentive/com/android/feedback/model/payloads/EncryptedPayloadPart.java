package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.encryption.AESEncryption23;
import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.feedback.payload.MediaType;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: EncryptedPayloadPart.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/EncryptedPayloadPart;", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "payloadPart", "encryptionKey", "Lapptentive/com/android/encryption/EncryptionKey;", "includeHeaders", "", "(Lapptentive/com/android/feedback/model/payloads/PayloadPart;Lapptentive/com/android/encryption/EncryptionKey;Z)V", MessagingConstants.ContentCard.UIKeys.CONTENT, "", "getContent", "()[B", "getEncryptionKey", "()Lapptentive/com/android/encryption/EncryptionKey;", "filename", "", "getFilename", "()Ljava/lang/String;", "parameterName", "getParameterName", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptedPayloadPart implements PayloadPart {
    private final EncryptionKey encryptionKey;
    private final String filename;
    private final boolean includeHeaders;
    private final String parameterName;
    private final PayloadPart payloadPart;

    public EncryptedPayloadPart(PayloadPart payloadPart, EncryptionKey encryptionKey, boolean z) {
        Intrinsics.checkNotNullParameter(payloadPart, "payloadPart");
        Intrinsics.checkNotNullParameter(encryptionKey, "encryptionKey");
        this.payloadPart = payloadPart;
        this.encryptionKey = encryptionKey;
        this.includeHeaders = z;
        this.filename = payloadPart.getFilename();
        this.parameterName = payloadPart.getParameterName();
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getContentDisposition() {
        return PayloadPart.DefaultImpls.getContentDisposition(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public MediaType getContentType() {
        return PayloadPart.DefaultImpls.getContentType(this);
    }

    public final EncryptionKey getEncryptionKey() {
        return this.encryptionKey;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getMultipartHeaders() {
        return PayloadPart.DefaultImpls.getMultipartHeaders(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getFilename() {
        return this.filename;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public String getParameterName() {
        return this.parameterName;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public byte[] getContent() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        if (this.includeHeaders) {
            String multipartHeaders = this.payloadPart.getMultipartHeaders();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = multipartHeaders.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byteArrayOutputStream.write(bytes);
            byte[] bytes2 = Payload.LINE_END.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            byteArrayOutputStream.write(bytes2);
            byteArrayOutputStream.write(this.payloadPart.getContent());
        } else {
            byteArrayOutputStream.write(this.payloadPart.getContent());
        }
        AESEncryption23 aESEncryption23 = new AESEncryption23(this.encryptionKey);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "plaintextData.toByteArray()");
        byteArrayOutputStream2.write(aESEncryption23.encryptPayloadData(byteArray));
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "encryptedData.toByteArray()");
        return byteArray2;
    }
}
