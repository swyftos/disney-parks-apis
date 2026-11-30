package bb;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lbb/k;", "Lbb/r;", "", "obj", "<init>", "(Ljava/lang/Object;)V", "Ljava/io/OutputStream;", "stream", "", "a", "(Ljava/io/OutputStream;)V", "Ljava/lang/Object;", "", "getContentType", "()Ljava/lang/String;", "contentType", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class k implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final Object obj;

    public k(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        this.obj = obj;
    }

    @Override // bb.r
    public void a(@NotNull OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        byte[] bytes = eb.a.a.c(this.obj).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        stream.write(bytes);
    }

    @Override // bb.r
    @NotNull
    public String b() {
        return r.a.a(this);
    }

    @Override // bb.r
    @NotNull
    public String getContentType() {
        return "application/json";
    }
}
