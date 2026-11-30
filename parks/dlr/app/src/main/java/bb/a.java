package bb;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lbb/a;", "Lbb/r;", "", "data", "", "contentType", "<init>", "([BLjava/lang/String;)V", "Ljava/io/OutputStream;", "stream", "", "a", "(Ljava/io/OutputStream;)V", "b", "()Ljava/lang/String;", "[B", "Ljava/lang/String;", "getContentType", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class a implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final String contentType;

    public a(@NotNull byte[] bArr, @NotNull String str) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(str, "contentType");
        this.data = bArr;
        this.contentType = str;
    }

    @Override // bb.r
    public void a(@NotNull OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.write(this.data);
    }

    @Override // bb.r
    @NotNull
    public String b() {
        try {
            if (this.data.length > 5000) {
                return "Request body too large to print.";
            }
            if (StringsKt.startsWith$default(getContentType(), "application/json", false, 2, (Object) null)) {
                return new String(this.data, Charsets.UTF_8);
            }
            return "Binary data: " + Base64.getEncoder().encodeToString(this.data);
        } catch (Exception e) {
            return "Error while printing request body: " + e.getMessage();
        }
    }

    @Override // bb.r
    @NotNull
    public String getContentType() {
        return this.contentType;
    }
}
