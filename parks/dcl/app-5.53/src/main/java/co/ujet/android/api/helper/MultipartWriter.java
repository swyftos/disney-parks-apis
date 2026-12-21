package co.ujet.android.api.helper;

import apptentive.com.android.feedback.model.payloads.Payload;
import co.ujet.android.api.lib.MultipartContent;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/helper/MultipartWriter;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class MultipartWriter {
    public final String a;
    public final OutputStream b;
    public final PrintWriter c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/helper/MultipartWriter$Companion;", "", "", "LINE_FEED", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public MultipartWriter(HttpURLConnection httpURLConnection, String str) throws IOException {
        Intrinsics.checkNotNullParameter(httpURLConnection, "connection");
        Intrinsics.checkNotNullParameter(str, "charset");
        String str2 = "===" + System.currentTimeMillis() + "===";
        this.a = str2;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str2);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "connection.outputStream");
        this.b = outputStream;
        this.c = new PrintWriter((Writer) new OutputStreamWriter(outputStream, str), true);
    }

    public final void a() {
        this.c.append((CharSequence) (Payload.TWO_HYPHENS + this.a + Payload.TWO_HYPHENS)).append((CharSequence) Payload.LINE_END).close();
    }

    public final void a(MultipartContent multipartContent) throws IOException {
        Intrinsics.checkNotNullParameter(multipartContent, MessagingConstants.ContentCard.UIKeys.CONTENT);
        if (multipartContent.g) {
            a(multipartContent.e, multipartContent.d, multipartContent.f, multipartContent.c);
        } else {
            a(multipartContent.a, multipartContent.b);
        }
    }

    public final void a(String str, String str2, String str3, File file) throws IOException {
        PrintWriter printWriterAppend = this.c.append((CharSequence) (Payload.TWO_HYPHENS + this.a)).append((CharSequence) Payload.LINE_END).append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"")).append((CharSequence) Payload.LINE_END);
        StringBuilder sb = new StringBuilder();
        sb.append("Content-Type: ");
        sb.append(str3);
        printWriterAppend.append((CharSequence) sb.toString()).append((CharSequence) Payload.LINE_END).append((CharSequence) "Content-Transfer-Encoding: binary").append((CharSequence) Payload.LINE_END).append((CharSequence) Payload.LINE_END).flush();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ByteStreamsKt.copyTo(fileInputStream, this.b, 4096);
            CloseableKt.closeFinally(fileInputStream, (Throwable) null);
            this.b.flush();
            this.c.append((CharSequence) Payload.LINE_END).flush();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final void a(String str, String str2) {
        this.c.append((CharSequence) (Payload.TWO_HYPHENS + this.a)).append((CharSequence) Payload.LINE_END).append((CharSequence) ("Content-Disposition: form-data; name=\"" + str + "\"")).append((CharSequence) Payload.LINE_END).append((CharSequence) Payload.LINE_END).append((CharSequence) str2).append((CharSequence) Payload.LINE_END).flush();
    }
}
