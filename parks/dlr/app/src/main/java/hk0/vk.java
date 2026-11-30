package hk0;

import com.snap.tracing.annotation.TraceMethod;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class vk {
    @TraceMethod
    public static final g a(g gVar, String tag) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        d5 d5VarA = b6.b(new zh(tag)).a(new vj(gVar, tag));
        Intrinsics.checkNotNullExpressionValue(d5VarA, "Completable.asyncTraceUp…syncTraceEnd(tag, it) } }");
        return d5VarA;
    }
}
