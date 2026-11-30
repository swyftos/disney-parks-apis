package em0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.data.storage.StorageUtil;
import com.venuenext.vncoredata.utils.Utils;
import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.heap.core.common.proto.EnvironmentStateProtos$EnvironmentState;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\b\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00060\u0000j\u0002`\u0001*\u00060\u0000j\u0002`\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", Utils.Str.EMPTY_STRING, "string", "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;)Ljava/lang/StringBuilder;", "key", "value", "c", "(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;", "Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;", StorageUtil.StorageKeyNames.ENVIRONMENT, "a", "(Ljava/lang/StringBuilder;Lio/heap/core/common/proto/EnvironmentStateProtos$EnvironmentState;)Ljava/lang/StringBuilder;", "webview-heapjs_release"}, k = 2, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class a {
    @NotNull
    public static final StringBuilder a(@NotNull StringBuilder sb, @NotNull EnvironmentStateProtos$EnvironmentState environment) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(environment, "environment");
        sb.append(Constants.URL_TOKEN_CHARACTER_START);
        Intrinsics.checkNotNullExpressionValue(sb, "this.append(\"{\")");
        StringBuilder sbC = c(sb, "sessionId", environment.b().getId());
        sbC.append("%2C");
        Intrinsics.checkNotNullExpressionValue(sbC, "this.append(\"{\")\n       …d)\n        .append(\"%2C\")");
        c(sbC, "userId", environment.getUserId());
        if (environment.f()) {
            sb.append("%2C");
            Intrinsics.checkNotNullExpressionValue(sb, "this.append(\"%2C\")");
            c(sb, "identity", environment.d());
        } else {
            sb.append("%2C");
            Intrinsics.checkNotNullExpressionValue(sb, "this.append(\"%2C\")");
            c(sb, "identity", null);
        }
        sb.append(Constants.URL_TOKEN_CHARACTER_END);
        return sb;
    }

    @NotNull
    public static final StringBuilder b(@NotNull StringBuilder sb, @NotNull String string) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        String strEncode = URLEncoder.encode(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string, "\\", "\\\\", false, 4, (Object) null), "\t", "\\t", false, 4, (Object) null), "\b", "\\b", false, 4, (Object) null), "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null), "'", "\\'", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null), Constants.UTF_8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(escaped, \"UTF-8\")");
        sb.append(StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(sb, "this.append(encoded)");
        return sb;
    }

    @NotNull
    public static final StringBuilder c(@NotNull StringBuilder sb, @NotNull String key, @Nullable String str) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            sb.append("%22" + key + "%22:null");
            Intrinsics.checkNotNullExpressionValue(sb, "{\n        this.append(\"%22$key%22:null\")\n    }");
            return sb;
        }
        sb.append("%22" + key + "%22:%22");
        Intrinsics.checkNotNullExpressionValue(sb, "this.append(\"%22$key%22:%22\")");
        StringBuilder sbB = b(sb, str);
        sbB.append("%22");
        Intrinsics.checkNotNullExpressionValue(sbB, "{\n        this.append(\"%…alue).append(\"%22\")\n    }");
        return sbB;
    }
}
