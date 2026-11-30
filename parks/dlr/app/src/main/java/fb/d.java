package fb;

import apptentive.com.android.core.o;
import apptentive.com.android.core.p;
import apptentive.com.android.core.s;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\nJ)\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0013\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0013\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0017\u0010\u0016J7\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00062\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0013\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0018\u0010\u0016J?\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0013\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b$\u0010%R\"\u0010+\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010-¨\u0006/"}, d2 = {"Lfb/d;", "", "<init>", "()V", "Lfb/f;", "tag", "", "message", "", "l", "(Lfb/f;Ljava/lang/String;)V", "b", "h", "n", "d", "", "e", "(Lfb/f;Ljava/lang/String;Ljava/lang/Throwable;)V", "format", "", "args", "m", "(Lfb/f;Ljava/lang/String;[Ljava/lang/Object;)V", "c", "o", "f", "(Lfb/f;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "Lfb/e;", "level", "throwable", "i", "(Lfb/e;Lfb/f;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "a", "(Lfb/e;)Z", "", "g", "(Ljava/lang/String;Lfb/f;)Ljava/util/List;", "Lfb/e;", "getLogLevel", "()Lfb/e;", "k", "(Lfb/e;)V", "logLevel", "Lapptentive/com/android/core/o;", "Lapptentive/com/android/core/o;", "logger", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Instrumented
public final class d {

    @NotNull
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static e logLevel = e.Info;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final o logger;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    static {
        o oVarA;
        try {
            s sVar = (s) apptentive.com.android.core.l.a.b().get(o.class);
            if (sVar == null) {
                throw new p("Provider is not registered: " + o.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = sVar.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.core.Logger");
            }
            oVarA = (o) obj;
            logger = oVarA;
        } catch (Exception unused) {
            LogInstrumentation.w("Apptentive", "Failed to get logger from DependencyProvider. Registering and using fallback.");
            apptentive.com.android.core.e eVar = new apptentive.com.android.core.e("Apptentive");
            apptentive.com.android.core.l.a.b().put(o.class, eVar);
            oVarA = eVar.a();
        }
    }

    private d() {
    }

    @JvmStatic
    public static final boolean a(@NotNull e level) {
        Intrinsics.checkNotNullParameter(level, "level");
        return level.ordinal() >= logLevel.ordinal();
    }

    @JvmStatic
    public static final void b(@NotNull f tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        j(a, e.Debug, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void c(@NotNull f tag, @NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        j(a, e.Debug, tag, m.c(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @JvmStatic
    public static final void d(@NotNull f tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        j(a, e.Error, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void e(@NotNull f tag, @NotNull String message, @Nullable Throwable e) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        a.i(e.Error, tag, message, e);
    }

    @JvmStatic
    public static final void f(@NotNull f tag, @NotNull Throwable e, @NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        a.i(e.Error, tag, m.c(format, Arrays.copyOf(args, args.length)), e);
    }

    @JvmStatic
    public static final void h(@NotNull f tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        j(a, e.Info, tag, message, null, 8, null);
    }

    private final void i(e level, f tag, String message, Throwable throwable) {
        if (a(level)) {
            Iterator<T> it = g(message, tag).iterator();
            while (it.hasNext()) {
                logger.a(level, (String) it.next());
            }
            if (throwable != null) {
                logger.c(level, throwable);
            }
        }
    }

    static /* synthetic */ void j(d dVar, e eVar, f fVar, String str, Throwable th, int i, Object obj) {
        if ((i & 8) != 0) {
            th = null;
        }
        dVar.i(eVar, fVar, str, th);
    }

    @JvmStatic
    public static final void l(@NotNull f tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        j(a, e.Verbose, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void m(@NotNull f tag, @NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        j(a, e.Verbose, tag, m.c(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @JvmStatic
    public static final void n(@NotNull f tag, @NotNull String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        j(a, e.Warning, tag, message, null, 8, null);
    }

    @JvmStatic
    public static final void o(@NotNull f tag, @NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        j(a, e.Warning, tag, m.c(format, Arrays.copyOf(args, args.length)), null, 8, null);
    }

    @NotNull
    public final List<String> g(@NotNull String message, @NotNull f tag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(tag, "tag");
        List listChunked = StringsKt.chunked(message, 3900);
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        sb2.append(logger.b() ? "Main Queue" : Thread.currentThread().getName());
        sb2.append(']');
        String string = sb2.toString();
        String str = " [" + tag.getName() + ']';
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listChunked) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(str);
            if (listChunked.size() > 1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append('[');
                sb4.append(i2);
                sb4.append('/');
                sb4.append(listChunked.size());
                sb4.append(']');
                sb3.append(' ' + sb4.toString());
            }
            sb3.append(' ' + str2);
            String string2 = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
            arrayList.add(string2);
            i = i2;
        }
        return arrayList;
    }

    public final void k(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        logLevel = eVar;
    }
}
