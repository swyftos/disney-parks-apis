package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.encryption.EncryptionKey;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.payload.MediaType;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.payload.PayloadType;
import apptentive.com.android.feedback.payload.SidecarData;
import bb.n;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import eb.a;
import fb.d;
import fb.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b'\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H$¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H$¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020\u000fH\u0010¢\u0006\u0004\b \u0010\u001fJ/\u0010(\u001a\u0004\u0018\u00010%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u000fH\u0010¢\u0006\u0004\b&\u0010'J%\u0010,\u001a\u00020)2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010#\u001a\u00020\u0002H\u0010¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\n¨\u00066"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/Payload;", "", "", "nonce", "<init>", "(Ljava/lang/String;)V", "Lapptentive/com/android/feedback/payload/PayloadType;", "getPayloadType", "()Lapptentive/com/android/feedback/payload/PayloadType;", "getJsonContainer", "()Ljava/lang/String;", "Lbb/n;", "getHttpMethod", "()Lbb/n;", "getHttpPath", "", "includeContainerKey", "embeddedToken", "toJson", "(ZLjava/lang/String;)Ljava/lang/String;", "Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;", "credentialProvider", "Lapptentive/com/android/feedback/payload/PayloadData;", "toPayloadData", "(Lapptentive/com/android/feedback/conversation/ConversationCredentialProvider;)Lapptentive/com/android/feedback/payload/PayloadData;", "", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "getParts$apptentive_feedback_release", "(Ljava/lang/String;)Ljava/util/List;", "getParts", "includeContainerKey$apptentive_feedback_release", "()Z", "forceMultipart$apptentive_feedback_release", "forceMultipart", "parts", "boundary", "isEncrypted", "Lapptentive/com/android/feedback/payload/MediaType;", "getContentType$apptentive_feedback_release", "(Ljava/util/List;Ljava/lang/String;Z)Lapptentive/com/android/feedback/payload/MediaType;", "getContentType", "", "getDataBytes$apptentive_feedback_release", "(Ljava/util/List;Ljava/lang/String;)[B", "getDataBytes", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getNonce", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public abstract class Payload {

    @NotNull
    public static final String BOUNDARY = "s16u0iwtqlokf4v9cpgne8a2amdrxz735hjby";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String LINE_END = "\r\n";
    public static final int SQL_SIZE_LIMIT = 10240;

    @NotNull
    public static final String TWO_HYPHENS = "--";

    @NotNull
    private final String nonce;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/Payload$Companion;", "", "()V", "BOUNDARY", "", "LINE_END", "SQL_SIZE_LIMIT", "", "TWO_HYPHENS", "assembleMultipart", "", "parts", "", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "boundary", "assembleMultipart$apptentive_feedback_release", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final byte[] assembleMultipart$apptentive_feedback_release(@NotNull List<? extends PayloadPart> parts, @NotNull String boundary) throws IOException {
            Intrinsics.checkNotNullParameter(parts, "parts");
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (PayloadPart payloadPart : parts) {
                String str = Payload.TWO_HYPHENS + boundary + Payload.LINE_END;
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes);
                byte[] bytes2 = payloadPart.getMultipartHeaders().getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
                byte[] bytes3 = Payload.LINE_END.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes3, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes3);
                byteArrayOutputStream.write(payloadPart.getContent());
                byte[] bytes4 = Payload.LINE_END.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes4, "this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes4);
            }
            byte[] bytes5 = (Payload.TWO_HYPHENS + boundary + Payload.TWO_HYPHENS).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes5, "this as java.lang.String).getBytes(charset)");
            byteArrayOutputStream.write(bytes5);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            d.c(g.a.s(), "Total payload body bytes: %d", Integer.valueOf(byteArray.length));
            Intrinsics.checkNotNullExpressionValue(byteArray, "result");
            return byteArray;
        }

        private Companion() {
        }
    }

    public Payload(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "nonce");
        this.nonce = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Payload) && Intrinsics.areEqual(this.nonce, ((Payload) other).nonce);
    }

    public boolean forceMultipart$apptentive_feedback_release() {
        return false;
    }

    @Nullable
    public MediaType getContentType$apptentive_feedback_release(@NotNull List<? extends PayloadPart> parts, @NotNull String boundary, boolean isEncrypted) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        if (parts.isEmpty()) {
            return null;
        }
        if (parts.size() != 1 || forceMultipart$apptentive_feedback_release()) {
            return isEncrypted ? MediaType.INSTANCE.multipartEncrypted(boundary) : MediaType.INSTANCE.multipartMixed(boundary);
        }
        return parts.get(0).getContentType();
    }

    @NotNull
    public byte[] getDataBytes$apptentive_feedback_release(@NotNull List<? extends PayloadPart> parts, @NotNull String boundary) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        if (parts.isEmpty()) {
            return new byte[0];
        }
        return (parts.size() != 1 || forceMultipart$apptentive_feedback_release()) ? INSTANCE.assembleMultipart$apptentive_feedback_release(parts, boundary) : parts.get(0).getContent();
    }

    @NotNull
    protected abstract n getHttpMethod();

    @NotNull
    protected abstract String getHttpPath();

    @NotNull
    protected abstract String getJsonContainer();

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public List<PayloadPart> getParts$apptentive_feedback_release(@Nullable String embeddedToken) {
        return CollectionsKt.listOf(new JSONPayloadPart(toJson(includeContainerKey$apptentive_feedback_release(), embeddedToken), getJsonContainer()));
    }

    @NotNull
    protected abstract PayloadType getPayloadType();

    public int hashCode() {
        return this.nonce.hashCode();
    }

    public boolean includeContainerKey$apptentive_feedback_release() {
        return true;
    }

    @NotNull
    public final String toJson(boolean includeContainerKey, @Nullable String embeddedToken) throws JSONException {
        if (includeContainerKey) {
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(getJsonContainer(), this)});
            if (embeddedToken != null) {
                mapMutableMapOf.put(NotificationUtils.KEY_TOKEN, embeddedToken);
            }
            return a.a.c(mapMutableMapOf);
        }
        JSONObject jSONObjectD = a.a.d(this);
        if (embeddedToken != null) {
            jSONObjectD.put(NotificationUtils.KEY_TOKEN, embeddedToken);
        }
        String string = jSONObjectD == null ? jSONObjectD.toString() : JSONObjectInstrumentation.toString(jSONObjectD);
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    @NotNull
    public final PayloadData toPayloadData(@NotNull ConversationCredentialProvider credentialProvider) {
        List<PayloadPart> parts$apptentive_feedback_release;
        String conversationToken;
        boolean z;
        Intrinsics.checkNotNullParameter(credentialProvider, "credentialProvider");
        EncryptionKey payloadEncryptionKey = credentialProvider.getPayloadEncryptionKey();
        if (payloadEncryptionKey != null) {
            List<PayloadPart> parts$apptentive_feedback_release2 = getParts$apptentive_feedback_release(credentialProvider.getConversationToken());
            parts$apptentive_feedback_release = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(parts$apptentive_feedback_release2, 10));
            Iterator<T> it = parts$apptentive_feedback_release2.iterator();
            while (it.hasNext()) {
                parts$apptentive_feedback_release.add(new EncryptedPayloadPart((PayloadPart) it.next(), payloadEncryptionKey, forceMultipart$apptentive_feedback_release()));
            }
            conversationToken = "embedded";
            z = true;
        } else {
            parts$apptentive_feedback_release = getParts$apptentive_feedback_release(null);
            conversationToken = credentialProvider.getConversationToken();
            z = false;
        }
        String str = conversationToken;
        byte[] dataBytes$apptentive_feedback_release = getDataBytes$apptentive_feedback_release(parts$apptentive_feedback_release, BOUNDARY);
        SidecarData sidecarData = new SidecarData(null, null, 3, null);
        if (dataBytes$apptentive_feedback_release.length > 10240) {
            sidecarData = new SidecarData(dataBytes$apptentive_feedback_release, null, 2, null);
            dataBytes$apptentive_feedback_release = new byte[0];
        }
        return new PayloadData(this.nonce, credentialProvider.getConversationPath(), str, credentialProvider.getConversationId(), z, getPayloadType(), getHttpPath(), getHttpMethod(), getContentType$apptentive_feedback_release(parts$apptentive_feedback_release, BOUNDARY, z), dataBytes$apptentive_feedback_release, sidecarData);
    }
}
