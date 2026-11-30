package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.feedback.payload.MediaType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/JSONPayloadPart;", "Lapptentive/com/android/feedback/model/payloads/PayloadPart;", "json", "", "containerKey", "(Ljava/lang/String;Ljava/lang/String;)V", "content", "", "getContent", "()[B", "contentType", "Lapptentive/com/android/feedback/payload/MediaType;", "getContentType", "()Lapptentive/com/android/feedback/payload/MediaType;", "filename", "", "getFilename", "()Ljava/lang/Void;", "getJson", "()Ljava/lang/String;", "parameterName", "getParameterName", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class JSONPayloadPart implements PayloadPart {

    @Nullable
    private final String containerKey;

    @NotNull
    private final byte[] content;

    @NotNull
    private final MediaType contentType;

    @Nullable
    private final Void filename;

    @NotNull
    private final String json;

    @Nullable
    private final String parameterName;

    public JSONPayloadPart(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "json");
        this.json = str;
        this.containerKey = str2;
        this.contentType = MediaType.INSTANCE.getApplicationJson();
        this.parameterName = str2;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        this.content = bytes;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    @NotNull
    public byte[] getContent() {
        return this.content;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    @NotNull
    public String getContentDisposition() {
        return PayloadPart.DefaultImpls.getContentDisposition(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    @NotNull
    public MediaType getContentType() {
        return this.contentType;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    public /* bridge */ /* synthetic */ String getFilename() {
        return (String) getFilename();
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    @NotNull
    public String getMultipartHeaders() {
        return PayloadPart.DefaultImpls.getMultipartHeaders(this);
    }

    @Override // apptentive.com.android.feedback.model.payloads.PayloadPart
    @Nullable
    public String getParameterName() {
        return this.parameterName;
    }

    @Nullable
    public Void getFilename() {
        return this.filename;
    }
}
