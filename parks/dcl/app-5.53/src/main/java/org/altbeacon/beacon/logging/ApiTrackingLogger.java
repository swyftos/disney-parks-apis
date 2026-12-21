package org.altbeacon.beacon.logging;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.MissingFormatArgumentException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: ApiTrackingLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0004¢\u0006\u0004\b\f\u0010\rJ;\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J;\u0010\u0011\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J;\u0010\u0012\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0010JE\u0010\u0012\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0015J;\u0010\u0016\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0010JE\u0010\u0016\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u000b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\n0\t\"\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0015R&\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0017j\b\u0012\u0004\u0012\u00020\u0004`\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lorg/altbeacon/beacon/logging/ApiTrackingLogger;", "Lorg/altbeacon/beacon/logging/Logger;", "<init>", "()V", HttpUrl.FRAGMENT_ENCODE_SET, Message.ELEMENT, HttpUrl.FRAGMENT_ENCODE_SET, "trackApiLogs", "(Ljava/lang/String;)V", HttpUrl.FRAGMENT_ENCODE_SET, HttpUrl.FRAGMENT_ENCODE_SET, "args", "formatString", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "tag", "d", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "i", "w", HttpUrl.FRAGMENT_ENCODE_SET, "t", "(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "e", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "apiCalls", "Ljava/util/ArrayList;", "Ljava/text/SimpleDateFormat;", "dateformat", "Ljava/text/SimpleDateFormat;", "android-beacon-library_release"}, k = 1, mv = {1, 4, 2})
@Instrumented
public final class ApiTrackingLogger implements Logger {
    private ArrayList<String> apiCalls = new ArrayList<>();
    private final SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

    protected final String formatString(String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            if (args.length != 0 && message != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                String str = String.format(message, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
                return str;
            }
            Intrinsics.checkNotNull(message);
            return message;
        } catch (MissingFormatArgumentException unused) {
            Intrinsics.checkNotNull(message);
            return message;
        }
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void d(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.d(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void i(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.i(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void w(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.w(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void w(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.w(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void e(String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.e(tag, formatString(message, Arrays.copyOf(args, args.length)));
    }

    @Override // org.altbeacon.beacon.logging.Logger
    public void e(Throwable t, String tag, String message, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        trackApiLogs(message);
        LogInstrumentation.e(tag, formatString(message, Arrays.copyOf(args, args.length)), t);
    }

    private final void trackApiLogs(String message) {
        if (message == null || StringsKt.indexOf$default((CharSequence) message, "API", 0, false, 6, (Object) null) != 0) {
            return;
        }
        this.apiCalls.add(this.dateformat.format(new Date()) + " " + message);
    }
}
