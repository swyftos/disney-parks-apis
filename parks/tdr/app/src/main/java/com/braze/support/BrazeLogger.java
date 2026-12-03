package com.braze.support;

import android.util.Log;
import com.braze.support.BrazeLogger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.t;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\r2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u00020\r*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u0017\u001a\u00020\r*\u00020\r¢\u0006\u0004\b\u0017\u0010\u001cJ?\u0010!\u001a\u00020\u0006*\u00020\u00012\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\u0004\b!\u0010\"JC\u0010!\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u001f\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\u0004\b!\u0010#J\u0011\u0010$\u001a\u00020\r*\u00020\u0001¢\u0006\u0004\b$\u0010%R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'RD\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u0010+\u0012\u0004\b0\u0010\u0003\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/RD\u00102\u001a$\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R0\u00108\u001a\u00020\t2\u0006\u00108\u001a\u00020\t8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00109\u0012\u0004\b=\u0010\u0003\u001a\u0004\b:\u0010;\"\u0004\b<\u0010\f¨\u0006?"}, d2 = {"Lcom/braze/support/BrazeLogger;", "", "<init>", "()V", "", "returnOnDebug", "Lza/G;", "checkForSystemLogLevelProperty", "(Z)V", "", "initialLogLevel", "setInitialLogLevelFromConfiguration", "(I)V", "", "tag", "msg", "", "tr", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "e", "Ljava/lang/Class;", "classForTag", "getBrazeLogTag", "(Ljava/lang/Class;)Ljava/lang/String;", "Lkotlin/Function0;", "toStringSafe", "(LKa/a;)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/braze/support/BrazeLogger$Priority;", "priority", "skipSdkDebug", "message", "brazelog", "(Ljava/lang/Object;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/Throwable;ZLKa/a;)V", "(Ljava/lang/String;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/Throwable;ZLKa/a;)V", "brazeLogTag", "(Ljava/lang/Object;)Ljava/lang/String;", "isSystemPropLogLevelSet", "Z", "hasLogLevelBeenSetForAppRun", "Lkotlin/Function3;", "onLoggedCallback", "LKa/q;", "getOnLoggedCallback", "()LKa/q;", "setOnLoggedCallback", "(LKa/q;)V", "getOnLoggedCallback$annotations", "Lkotlin/Function4;", "sdkDebuggerCallback", "LKa/r;", "getSdkDebuggerCallback$android_sdk_base_release", "()LKa/r;", "setSdkDebuggerCallback$android_sdk_base_release", "(LKa/r;)V", "logLevel", "I", "getLogLevel", "()I", "setLogLevel", "getLogLevel$annotations", "Priority", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BrazeLogger {
    private static boolean hasLogLevelBeenSetForAppRun;
    private static boolean isSystemPropLogLevelSet;
    private static Ka.q<? super Priority, ? super String, ? super Throwable, G> onLoggedCallback;
    private static Ka.r<? super String, ? super Priority, ? super String, ? super Throwable, G> sdkDebuggerCallback;
    public static final BrazeLogger INSTANCE = new BrazeLogger();
    private static int logLevel = 4;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/braze/support/BrazeLogger$Priority;", "", "logLevel", "", "<init>", "(Ljava/lang/String;II)V", "getLogLevel", "()I", "D", "I", "E", "V", "W", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum Priority {
        D(3),
        I(4),
        E(6),
        V(2),
        W(5);

        private static final /* synthetic */ Ea.a $ENTRIES = Ea.b.a(values());
        private final int logLevel;

        Priority(int i5) {
            this.logLevel = i5;
        }

        public final int getLogLevel() {
            return this.logLevel;
        }
    }

    private BrazeLogger() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _set_logLevel_$lambda$0(int i5) {
        return "Log level already set via system property. BrazeLogger.setLogLevel() ignored for level: " + i5;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, Object obj, Priority priority, Throwable th, boolean z4, Ka.a aVar, int i5, Object obj2) throws NoWhenBranchMatchedException {
        if ((i5 & 1) != 0) {
            priority = Priority.D;
        }
        Priority priority2 = priority;
        if ((i5 & 2) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i5 & 4) != 0) {
            z4 = false;
        }
        brazeLogger.brazelog(obj, priority2, th2, z4, (Ka.a<String>) aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String brazelog$lambda$7(Ka.a aVar) {
        return INSTANCE.toStringSafe(aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void checkForSystemLogLevelProperty(boolean returnOnDebug) throws NoWhenBranchMatchedException {
        String strA = x.a("log.tag.BRAZE");
        if (Ua.s.z("verbose", Ua.s.d1(x.a("log.tag.APPBOY")).toString(), true) || Ua.s.z("verbose", Ua.s.d1(strA).toString(), true)) {
            setLogLevel(2);
            isSystemPropLogLevelSet = true;
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.I, (Throwable) null, false, new Ka.a() { // from class: c3.K
                public final Object invoke() {
                    return BrazeLogger.checkForSystemLogLevelProperty$lambda$1();
                }
            }, 6, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void checkForSystemLogLevelProperty$default(boolean z4, int i5, Object obj) throws NoWhenBranchMatchedException {
        if ((i5 & 1) != 0) {
            z4 = true;
        }
        checkForSystemLogLevelProperty(z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String checkForSystemLogLevelProperty$lambda$1() {
        return "BrazeLogger log level set to VERBOSE via device system property for BRAZE/APPBOY. Note that subsequent calls to BrazeLogger.setLogLevel() will have no effect.";
    }

    public static final String getBrazeLogTag(Class<?> classForTag) {
        t.f(classForTag, "classForTag");
        String name = classForTag.getName();
        int length = name.length();
        if (length <= 65) {
            t.c(name);
        } else {
            t.c(name);
            name = name.substring(length - 65);
            t.e(name, "substring(...)");
        }
        return "Braze v41.0.0 ." + name;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setInitialLogLevelFromConfiguration(int initialLogLevel) throws NoWhenBranchMatchedException {
        if (hasLogLevelBeenSetForAppRun) {
            return;
        }
        setLogLevel(initialLogLevel);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void setLogLevel(final int i5) throws NoWhenBranchMatchedException {
        if (isSystemPropLogLevelSet) {
            BrazeLogger brazeLogger = INSTANCE;
            brazelog$default(brazeLogger, (Object) brazeLogger, Priority.W, (Throwable) null, false, new Ka.a() { // from class: c3.H
                public final Object invoke() {
                    return BrazeLogger._set_logLevel_$lambda$0(i5);
                }
            }, 6, (Object) null);
        } else {
            hasLogLevelBeenSetForAppRun = true;
            logLevel = i5;
        }
    }

    private final String toStringSafe(Ka.a<? extends Object> aVar) {
        try {
            return String.valueOf(aVar.invoke());
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void w(String str, String str2) throws NoWhenBranchMatchedException {
        t.f(str, "tag");
        t.f(str2, "msg");
        w$default(str, str2, null, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void w$default(String str, String str2, Throwable th, int i5, Object obj) throws NoWhenBranchMatchedException {
        if ((i5 & 4) != 0) {
            th = null;
        }
        w(str, str2, th);
    }

    public final String brazeLogTag(Object obj) {
        t.f(obj, "<this>");
        String name = obj.getClass().getName();
        t.c(name);
        String strV0 = Ua.s.V0(Ua.s.Z0(name, '$', (String) null, 2, (Object) null), '.', (String) null, 2, (Object) null);
        return strV0.length() == 0 ? getBrazeLogTag(name) : getBrazeLogTag(strV0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void brazelog(Object obj, Priority priority, Throwable th, boolean z4, Ka.a<String> aVar) throws NoWhenBranchMatchedException {
        t.f(obj, "<this>");
        t.f(priority, "priority");
        t.f(aVar, "message");
        if (logLevel <= priority.getLogLevel() || sdkDebuggerCallback != null) {
            brazelog(brazeLogTag(obj), priority, th, z4, aVar);
        }
    }

    public final void setSdkDebuggerCallback$android_sdk_base_release(Ka.r<? super String, ? super Priority, ? super String, ? super Throwable, G> rVar) {
        sdkDebuggerCallback = rVar;
    }

    public static final void e(String tag, final String msg, Throwable tr) {
        t.f(tag, "tag");
        t.f(msg, "msg");
        t.f(tr, "tr");
        brazelog$default(INSTANCE, tag, Priority.D, tr, false, new Ka.a() { // from class: c3.I
            public final Object invoke() {
                return BrazeLogger.e$lambda$6(msg);
            }
        }, 8, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void w(String tag, final String msg, Throwable tr) throws NoWhenBranchMatchedException {
        t.f(tag, "tag");
        t.f(msg, "msg");
        brazelog$default(INSTANCE, tag, Priority.W, tr, false, new Ka.a() { // from class: c3.J
            public final Object invoke() {
                return BrazeLogger.w$lambda$5(msg);
            }
        }, 8, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void brazelog$default(BrazeLogger brazeLogger, String str, Priority priority, Throwable th, boolean z4, Ka.a aVar, int i5, Object obj) throws NoWhenBranchMatchedException {
        if ((i5 & 2) != 0) {
            priority = Priority.D;
        }
        Priority priority2 = priority;
        if ((i5 & 4) != 0) {
            th = null;
        }
        Throwable th2 = th;
        if ((i5 & 8) != 0) {
            z4 = false;
        }
        brazeLogger.brazelog(str, priority2, th2, z4, (Ka.a<String>) aVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void brazelog(String tag, Priority priority, Throwable tr, boolean skipSdkDebug, final Ka.a<String> message) throws NoWhenBranchMatchedException {
        Ka.r<? super String, ? super Priority, ? super String, ? super Throwable, G> rVar;
        t.f(tag, "tag");
        t.f(priority, "priority");
        t.f(message, "message");
        za.k kVarA = za.l.a(new Ka.a() { // from class: c3.G
            public final Object invoke() {
                return BrazeLogger.brazelog$lambda$7(message);
            }
        });
        Ka.q<? super Priority, ? super String, ? super Throwable, G> qVar = onLoggedCallback;
        if (qVar != null) {
            qVar.invoke(priority, kVarA.getValue(), tr);
        }
        if (!skipSdkDebug && (rVar = sdkDebuggerCallback) != null) {
            rVar.invoke(tag, priority, kVarA.getValue(), tr);
        }
        if (logLevel <= priority.getLogLevel()) {
            int i5 = b.f15360a[priority.ordinal()];
            if (i5 == 1) {
                if (tr == null) {
                    Log.d(tag, (String) kVarA.getValue());
                    return;
                } else {
                    Log.d(tag, (String) kVarA.getValue(), tr);
                    return;
                }
            }
            if (i5 == 2) {
                if (tr == null) {
                    Log.i(tag, (String) kVarA.getValue());
                    return;
                } else {
                    Log.i(tag, (String) kVarA.getValue(), tr);
                    return;
                }
            }
            if (i5 == 3) {
                if (tr == null) {
                    Log.w(tag, (String) kVarA.getValue());
                    return;
                } else {
                    Log.e(tag, (String) kVarA.getValue(), tr);
                    return;
                }
            }
            if (i5 == 4) {
                if (tr == null) {
                    Log.w(tag, (String) kVarA.getValue());
                    return;
                } else {
                    Log.w(tag, (String) kVarA.getValue(), tr);
                    return;
                }
            }
            if (i5 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            if (tr == null) {
                Log.v(tag, (String) kVarA.getValue());
            } else {
                Log.v(tag, (String) kVarA.getValue(), tr);
            }
        }
    }

    public final String getBrazeLogTag(String str) {
        t.f(str, "<this>");
        return "Braze v41.0.0 ." + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e$lambda$6(String str) {
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String w$lambda$5(String str) {
        return str;
    }
}
