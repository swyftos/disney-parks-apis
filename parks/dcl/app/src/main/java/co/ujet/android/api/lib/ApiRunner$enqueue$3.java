package co.ujet.android.api.lib;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "Lco/ujet/android/api/lib/HttpRequest;", "<anonymous parameter 1>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nApiRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiRunner.kt\nco/ujet/android/api/lib/ApiRunner$enqueue$3\n*L\n1#1,367:1\n*E\n"})
public final class ApiRunner$enqueue$3 extends Lambda implements Function2<HttpRequest, Throwable, Unit> {
    static {
        new ApiRunner$enqueue$3();
    }

    public ApiRunner$enqueue$3() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(HttpRequest httpRequest, Throwable th) {
        Intrinsics.checkNotNullParameter(httpRequest, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(th, "<anonymous parameter 1>");
        return Unit.INSTANCE;
    }
}
