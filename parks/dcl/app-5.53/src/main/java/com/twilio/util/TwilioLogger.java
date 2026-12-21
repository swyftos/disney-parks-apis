package com.twilio.util;

import com.inmobile.MMEConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;

/* JADX INFO: compiled from: TwilioLogger.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0086\bø\u0001\u0000J\u001c\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J&\u0010\u0013\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0086\bø\u0001\u0000J\u001c\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0086\bø\u0001\u0000J\u001c\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u001c\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\u0016\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0086\bø\u0001\u0000J\u001c\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\u0017\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u0086\bø\u0001\u0000R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019"}, d2 = {"Lcom/twilio/util/TwilioLogger;", "", "name", "", "(Ljava/lang/String;)V", "isDebugEnabled", "", "()Z", "isErrorEnabled", "isInfoEnabled", "isVerboseEnabled", "isWarnEnabled", "d", "", "msg", "t", "", "buildMsg", "Lkotlin/Function0;", "e", "i", "info", "v", "w", "Companion", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TwilioLogger {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int INHERIT = 9;
    public static final int SILENT = 8;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;
    private final String name;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicInt globalLogLevel$delegate = AtomicFU.atomic(8);
    private static final AtomicRef<Map<KClass<?>, TwilioLogger>> loggers = AtomicFU.atomic(MapsKt.emptyMap());

    public /* synthetic */ TwilioLogger(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @JvmStatic
    public static final int getLogLevel() {
        return INSTANCE.getLogLevel();
    }

    @JvmStatic
    public static final TwilioLogger getLogger(String str) {
        return INSTANCE.getLogger(str);
    }

    @JvmStatic
    public static final TwilioLogger getLogger(KClass<?> kClass) {
        return INSTANCE.getLogger(kClass);
    }

    @JvmStatic
    public static final void setLogLevel(int i) {
        INSTANCE.setLogLevel(i);
    }

    @JvmOverloads
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        d$default(this, str, (Throwable) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void e(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        e$default(this, str, (Throwable) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void i(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        i$default(this, str, (Throwable) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void info(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        info$default(this, str, null, 2, null);
    }

    @JvmOverloads
    public final void v(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        v$default(this, str, (Throwable) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void w(String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        w$default(this, str, (Throwable) null, 2, (Object) null);
    }

    private TwilioLogger(String str) {
        this.name = str;
    }

    public final boolean isVerboseEnabled() {
        return INSTANCE.getGlobalLogLevel() <= 2;
    }

    public final boolean isDebugEnabled() {
        return INSTANCE.getGlobalLogLevel() <= 3;
    }

    public final boolean isInfoEnabled() {
        return INSTANCE.getGlobalLogLevel() <= 4;
    }

    public final boolean isWarnEnabled() {
        return INSTANCE.getGlobalLogLevel() <= 5;
    }

    public final boolean isErrorEnabled() {
        return INSTANCE.getGlobalLogLevel() <= 6;
    }

    public static /* synthetic */ void v$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.v(str, th);
    }

    @JvmOverloads
    public final void v(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isVerboseEnabled()) {
            TwilioLoggerKt.getLogWriter().v(this.name, msg, t);
        }
    }

    public static /* synthetic */ void d$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.d(str, th);
    }

    @JvmOverloads
    public final void d(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isDebugEnabled()) {
            TwilioLoggerKt.getLogWriter().d(this.name, msg, t);
        }
    }

    public static /* synthetic */ void i$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.i(str, th);
    }

    @JvmOverloads
    public final void i(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isInfoEnabled()) {
            TwilioLoggerKt.getLogWriter().i(this.name, msg, t);
        }
    }

    public static /* synthetic */ void info$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.info(str, th);
    }

    @JvmOverloads
    public final void info(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TwilioLoggerKt.getLogWriter().i(this.name, msg, t);
    }

    public static /* synthetic */ void w$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.w(str, th);
    }

    @JvmOverloads
    public final void w(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isWarnEnabled()) {
            TwilioLoggerKt.getLogWriter().w(this.name, msg, t);
        }
    }

    public static /* synthetic */ void e$default(TwilioLogger twilioLogger, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        twilioLogger.e(str, th);
    }

    @JvmOverloads
    public final void e(String msg, Throwable t) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isErrorEnabled()) {
            TwilioLoggerKt.getLogWriter().e(this.name, msg, t);
        }
    }

    public final void e(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        if (isErrorEnabled()) {
            LogWriter.DefaultImpls.e$default(TwilioLoggerKt.getLogWriter(), this.name, null, t, 2, null);
        }
    }

    public static /* synthetic */ void v$default(TwilioLogger twilioLogger, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function0, "buildMsg");
        if (twilioLogger.isVerboseEnabled()) {
            twilioLogger.v((String) function0.invoke(), th);
        }
    }

    public final void v(Throwable t, Function0<String> buildMsg) {
        Intrinsics.checkNotNullParameter(buildMsg, "buildMsg");
        if (isVerboseEnabled()) {
            v((String) buildMsg.invoke(), t);
        }
    }

    public static /* synthetic */ void d$default(TwilioLogger twilioLogger, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function0, "buildMsg");
        if (twilioLogger.isDebugEnabled()) {
            twilioLogger.d((String) function0.invoke(), th);
        }
    }

    public final void d(Throwable t, Function0<String> buildMsg) {
        Intrinsics.checkNotNullParameter(buildMsg, "buildMsg");
        if (isDebugEnabled()) {
            d((String) buildMsg.invoke(), t);
        }
    }

    public static /* synthetic */ void i$default(TwilioLogger twilioLogger, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function0, "buildMsg");
        if (twilioLogger.isInfoEnabled()) {
            twilioLogger.i((String) function0.invoke(), th);
        }
    }

    public final void i(Throwable t, Function0<String> buildMsg) {
        Intrinsics.checkNotNullParameter(buildMsg, "buildMsg");
        if (isInfoEnabled()) {
            i((String) buildMsg.invoke(), t);
        }
    }

    public static /* synthetic */ void w$default(TwilioLogger twilioLogger, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function0, "buildMsg");
        if (twilioLogger.isWarnEnabled()) {
            twilioLogger.w((String) function0.invoke(), th);
        }
    }

    public final void w(Throwable t, Function0<String> buildMsg) {
        Intrinsics.checkNotNullParameter(buildMsg, "buildMsg");
        if (isWarnEnabled()) {
            w((String) buildMsg.invoke(), t);
        }
    }

    public static /* synthetic */ void e$default(TwilioLogger twilioLogger, Throwable th, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(function0, "buildMsg");
        if (twilioLogger.isErrorEnabled()) {
            twilioLogger.e((String) function0.invoke(), th);
        }
    }

    public final void e(Throwable t, Function0<String> buildMsg) {
        Intrinsics.checkNotNullParameter(buildMsg, "buildMsg");
        if (isErrorEnabled()) {
            e((String) buildMsg.invoke(), t);
        }
    }

    /* JADX INFO: compiled from: TwilioLogger.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0014\u0010\u001a\u001a\u00020\u00182\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R+\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0017\u0012\u0004\u0012\u00020\u00180\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/twilio/util/TwilioLogger$Companion;", "", "()V", "ASSERT", "", "DEBUG", MMEConstants.ERROR, "INFO", "INHERIT", "SILENT", "VERBOSE", "WARN", "<set-?>", "globalLogLevel", "getGlobalLogLevel", "()I", "setGlobalLogLevel", "(I)V", "globalLogLevel$delegate", "Lkotlinx/atomicfu/AtomicInt;", "loggers", "Lkotlinx/atomicfu/AtomicRef;", "", "Lkotlin/reflect/KClass;", "Lcom/twilio/util/TwilioLogger;", "getLogLevel", "getLogger", "name", "", "cls", "setLogLevel", "", "level", "shared-internal_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTwilioLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilioLogger.kt\ncom/twilio/util/TwilioLogger$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AtomicFU.common.kt\nkotlinx/atomicfu/AtomicFU_commonKt\n*L\n1#1,201:1\n1#2:202\n164#3,4:203\n*S KotlinDebug\n*F\n+ 1 TwilioLogger.kt\ncom/twilio/util/TwilioLogger$Companion\n*L\n191#1:203,4\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int getGlobalLogLevel() {
            return TwilioLogger.globalLogLevel$delegate.getValue();
        }

        private final void setGlobalLogLevel(int i) {
            TwilioLogger.globalLogLevel$delegate.setValue(i);
        }

        @JvmStatic
        public final void setLogLevel(int level) {
            setGlobalLogLevel(level);
        }

        @JvmStatic
        public final int getLogLevel() {
            return getGlobalLogLevel();
        }

        @JvmStatic
        public final TwilioLogger getLogger(KClass<?> cls) {
            Object value;
            Intrinsics.checkNotNullParameter(cls, "cls");
            TwilioLogger twilioLogger = (TwilioLogger) ((Map) TwilioLogger.loggers.getValue()).get(cls);
            if (twilioLogger != null) {
                return twilioLogger;
            }
            String simpleName = cls.getSimpleName();
            if (simpleName == null) {
                simpleName = "Unknown";
            }
            TwilioLogger twilioLogger2 = new TwilioLogger(simpleName, null);
            AtomicRef atomicRef = TwilioLogger.loggers;
            do {
                value = atomicRef.getValue();
            } while (!atomicRef.compareAndSet(value, MapsKt.plus((Map) value, TuplesKt.to(cls, twilioLogger2))));
            return twilioLogger2;
        }

        @JvmStatic
        public final TwilioLogger getLogger(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TwilioLogger(name, null);
        }
    }
}
