package bb;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lbb/r;", "", "Ljava/io/OutputStream;", "stream", "", "a", "(Ljava/io/OutputStream;)V", "", "b", "()Ljava/lang/String;", "getContentType", "contentType", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface r {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        @NotNull
        public static String a(@NotNull r rVar) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            rVar.a(byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "stream.toByteArray()");
            return new String(byteArray, Charsets.UTF_8);
        }
    }

    void a(@NotNull OutputStream stream);

    @NotNull
    String b();

    @NotNull
    String getContentType();
}
