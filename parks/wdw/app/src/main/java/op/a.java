package op;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lop/a;", "", "<init>", "()V", "", "route", "b", "(Ljava/lang/String;)Ljava/lang/String;", "logMessage", "c", "path", "a", a.DART_ENTRY_POINT, "Ljava/lang/String;", a.INITIAL_ROUTE, "flutter-ref-commons-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    public static final String DART_ENTRY_POINT = "DART_ENTRY_POINT";

    @NotNull
    public static final String INITIAL_ROUTE = "INITIAL_ROUTE";

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    @Nullable
    public final String a(@Nullable String path) {
        if (path == null) {
            return null;
        }
        if (StringsKt.startsWith$default(path, "/", false, 2, (Object) null)) {
            return path;
        }
        return "/" + path;
    }

    @NotNull
    public final String b(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        if (StringsKt.startsWith$default(route, "/", false, 2, (Object) null)) {
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) StringsKt.drop(route, 1), new String[]{"/"}, false, 0, 6, (Object) null));
            return str == null ? "" : str;
        }
        String str2 = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) route, new String[]{"/"}, false, 0, 6, (Object) null));
        return str2 == null ? "" : str2;
    }

    @NotNull
    public final String c(@NotNull String logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        return "flutter-ref-commons - " + logMessage;
    }
}
