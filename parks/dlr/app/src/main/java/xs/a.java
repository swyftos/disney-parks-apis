package xs;

import android.util.Base64;
import com.google.protobuf.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lxs/a;", StringUtils.EMPTY, StringUtils.EMPTY, "Lcom/google/protobuf/j;", "a", "([B)Lcom/google/protobuf/j;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @NotNull
    default j a(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        j jVarQ = j.q(StringsKt.trimIndent("{\"data\":" + Base64.encodeToString(bArr, 0) + "}"));
        Intrinsics.checkNotNullExpressionValue(jVarQ, "copyFromUtf8(...)");
        return jVarQ;
    }
}
