package cm0;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000bJ-\u0010\r\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000e\u0010\u000bR\"\u0010\u0016\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcm0/b;", Utils.Str.EMPTY_STRING, "<init>", "()V", Utils.Str.EMPTY_STRING, "message", "source", Utils.Str.EMPTY_STRING, "throwable", Utils.Str.EMPTY_STRING, "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "g", "e", "a", "Lcm0/d;", "b", "Lcm0/d;", "getLogLevel$core_release", "()Lcm0/d;", "setLogLevel$core_release", "(Lcm0/d;)V", "logLevel", "Lcm0/c;", "Lcm0/c;", "getLogChannel$core_release", "()Lcm0/c;", "setLogChannel$core_release", "(Lcm0/c;)V", "logChannel", "core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static d logLevel = d.INFO;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static c logChannel = new a(null, 1, null);

    private b() {
    }

    public static /* synthetic */ void b(b bVar, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        bVar.a(str, str2, th);
    }

    public static /* synthetic */ void d(b bVar, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        bVar.c(str, str2, th);
    }

    public static /* synthetic */ void f(b bVar, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        bVar.e(str, str2, th);
    }

    public static /* synthetic */ void h(b bVar, String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            th = null;
        }
        bVar.g(str, str2, th);
    }

    public final void a(@NotNull String message, @Nullable String source, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        d dVar = logLevel;
        d dVar2 = d.DEBUG;
        if (dVar.compareTo(dVar2) >= 0) {
            logChannel.a(dVar2, message, source, throwable);
        }
    }

    public final void c(@NotNull String message, @Nullable String source, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        d dVar = logLevel;
        d dVar2 = d.ERROR;
        if (dVar.compareTo(dVar2) >= 0) {
            logChannel.a(dVar2, message, source, throwable);
        }
    }

    public final void e(@NotNull String message, @Nullable String source, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        d dVar = logLevel;
        d dVar2 = d.INFO;
        if (dVar.compareTo(dVar2) >= 0) {
            logChannel.a(dVar2, message, source, throwable);
        }
    }

    public final void g(@NotNull String message, @Nullable String source, @Nullable Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        d dVar = logLevel;
        d dVar2 = d.WARN;
        if (dVar.compareTo(dVar2) >= 0) {
            logChannel.a(dVar2, message, source, throwable);
        }
    }
}
