package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.payload.MediaType;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PayloadPart.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "", MessagingConstants.ContentCard.UIKeys.CONTENT, "", "getContent", "()[B", "contentDisposition", "", "getContentDisposition", "()Ljava/lang/String;", "contentType", "Lapptentive/com/android/feedback/payload/MediaType;", "getContentType", "()Lapptentive/com/android/feedback/payload/MediaType;", "filename", "getFilename", "multipartHeaders", "getMultipartHeaders", "parameterName", "getParameterName", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface PayloadPart {
    byte[] getContent();

    String getContentDisposition();

    MediaType getContentType();

    String getFilename();

    String getMultipartHeaders();

    String getParameterName();

    /* JADX INFO: compiled from: PayloadPart.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static byte[] getContent(PayloadPart payloadPart) {
            return new byte[0];
        }

        public static String getFilename(PayloadPart payloadPart) {
            return null;
        }

        public static String getParameterName(PayloadPart payloadPart) {
            return null;
        }

        public static MediaType getContentType(PayloadPart payloadPart) {
            return MediaType.INSTANCE.getApplicationOctetStream();
        }

        public static String getContentDisposition(PayloadPart payloadPart) {
            StringBuilder sb = new StringBuilder();
            sb.append("name=\"");
            String parameterName = payloadPart.getParameterName();
            if (parameterName == null) {
                parameterName = "data";
            }
            sb.append(parameterName);
            sb.append('\"');
            String[] strArr = {"form-data", sb.toString(), payloadPart.getFilename() != null ? "filename=\"" + payloadPart.getFilename() + '\"' : null};
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 3; i++) {
                String str = strArr[i];
                if (str != null) {
                    arrayList.add(str);
                }
            }
            return CollectionsKt.joinToString$default(arrayList, ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }

        public static String getMultipartHeaders(PayloadPart payloadPart) {
            return "Content-Disposition: " + payloadPart.getContentDisposition() + "\r\nContent-Type: " + payloadPart.getContentType() + Payload.LINE_END;
        }
    }
}
