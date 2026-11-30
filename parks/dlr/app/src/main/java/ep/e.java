package ep;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, StringUtils.EMPTY, "a", "(Ljava/lang/Throwable;)Ljava/util/Map;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "BreadcrumbsUtils")
public final class e {
    @NotNull
    public static final Map<String, Object> a(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String message = th.getMessage();
        String str = StringUtils.EMPTY;
        if (message == null) {
            message = StringUtils.EMPTY;
        }
        Pair pair = TuplesKt.to(fp.a.ERROR_DESCRIPTION_KEY, message);
        StackTraceElement stackTraceElement = th.getStackTrace()[0];
        String fileName = stackTraceElement != null ? stackTraceElement.getFileName() : null;
        if (fileName == null) {
            fileName = StringUtils.EMPTY;
        }
        Pair pair2 = TuplesKt.to(fp.a.FILE_KEY, fileName);
        StackTraceElement stackTraceElement2 = th.getStackTrace()[0];
        String methodName = stackTraceElement2 != null ? stackTraceElement2.getMethodName() : null;
        if (methodName == null) {
            methodName = StringUtils.EMPTY;
        }
        Pair pair3 = TuplesKt.to(fp.a.FUNCTION_KEY, methodName);
        StackTraceElement stackTraceElement3 = th.getStackTrace()[0];
        String strValueOf = stackTraceElement3 != null ? String.valueOf(stackTraceElement3.getLineNumber()) : null;
        if (strValueOf != null) {
            str = strValueOf;
        }
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to(fp.a.LINE_KEY, str)});
    }
}
