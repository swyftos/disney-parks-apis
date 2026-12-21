package co.ujet.android.api.lib;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u00012\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "T", "<anonymous parameter 0>", "Lco/ujet/android/api/lib/HttpRequest;", "<anonymous parameter 1>", "Lco/ujet/android/api/lib/ApiResponse;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nApiRunner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApiRunner.kt\nco/ujet/android/api/lib/ApiRunner$enqueue$2\n*L\n1#1,367:1\n*E\n"})
public final class ApiRunner$enqueue$2 extends Lambda implements Function2 {
    static {
        Intrinsics.needClassReification();
        new ApiRunner$enqueue$2();
    }

    public ApiRunner$enqueue$2() {
        super(2);
    }

    public final Object invoke(Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((HttpRequest) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter((ApiResponse) obj2, "<anonymous parameter 1>");
        return Unit.INSTANCE;
    }
}
