package lu;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Llu/a;", "", "<init>", "()V", "", "route", "b", "(Ljava/lang/String;)Ljava/lang/String;", "logMessage", "c", "path", "a", "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final a INSTANCE = new a();

    private a() {
    }

    public final String a(String path) {
        if (path == null) {
            return null;
        }
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            return path;
        }
        return "/" + path;
    }

    public final String b(String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (StringsKt.startsWith$default(route, "/", false, 2, (Object) null)) {
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(StringsKt.drop(route, 1), new String[]{"/"}, false, 0, 6, (Object) null));
            return str == null ? "" : str;
        }
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default(route, new String[]{"/"}, false, 0, 6, (Object) null));
        return str2 == null ? "" : str2;
    }

    public final String c(String logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        return "flutter-ref-commons - " + logMessage;
    }
}
