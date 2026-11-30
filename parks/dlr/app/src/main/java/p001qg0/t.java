package p001qg0;

import j3.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a^\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002E\b\u0002\u0010\f\u001a?\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lqg0/r;", "config", "Lkotlin/Function3;", "Lj3/e$b;", "", "Lkotlin/ParameterName;", "name", "content", "Lro0/a;", "child", "", "Lkotlin/ExtensionFunctionType;", "annotate", "Lqg0/q;", "a", "(Lqg0/r;Lkotlin/jvm/functions/Function3;)Lqg0/q;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    @NotNull
    public static final q a(@NotNull r rVar, @Nullable Function3<? super e.b, ? super String, ? super a, Boolean> function3) {
        Intrinsics.checkNotNullParameter(rVar, "config");
        return new c(function3, rVar);
    }

    public static /* synthetic */ q b(r rVar, Function3 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            rVar = s.b(false, 1, null);
        }
        if ((i & 2) != 0) {
            function3 = null;
        }
        return a(rVar, function3);
    }
}
