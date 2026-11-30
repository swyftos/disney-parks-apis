package com.disney.wdpro.facility.flex;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a7\u0010\n\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Landroid/content/Context;", "Landroid/app/Activity;", "a", "(Landroid/content/Context;)Landroid/app/Activity;", "Landroidx/lifecycle/e0;", "lifecycleOwner", "context", "", "excludeClass", "fallback", "c", "(Landroidx/lifecycle/e0;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackingUtil.kt\ncom/disney/wdpro/support/util/TrackingUtilKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,122:1\n1400#2,2:123\n1400#2,2:125\n*S KotlinDebug\n*F\n+ 1 TrackingUtil.kt\ncom/disney/wdpro/support/util/TrackingUtilKt\n*L\n66#1:123,2\n110#1:125,2\n*E\n"})
public final class c0 {
    @Nullable
    public static final Activity a(@Nullable Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:9:0x0017, B:39:0x0098, B:12:0x0024, B:14:0x0028, B:16:0x0032, B:17:0x003b, B:19:0x0041, B:21:0x004b, B:22:0x0054, B:25:0x0067, B:27:0x0079, B:30:0x0083, B:33:0x008b, B:35:0x0090), top: B:47:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0041 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:9:0x0017, B:39:0x0098, B:12:0x0024, B:14:0x0028, B:16:0x0032, B:17:0x003b, B:19:0x0041, B:21:0x004b, B:22:0x0054, B:25:0x0067, B:27:0x0079, B:30:0x0083, B:33:0x008b, B:35:0x0090), top: B:47:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x004b A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:9:0x0017, B:39:0x0098, B:12:0x0024, B:14:0x0028, B:16:0x0032, B:17:0x003b, B:19:0x0041, B:21:0x004b, B:22:0x0054, B:25:0x0067, B:27:0x0079, B:30:0x0083, B:33:0x008b, B:35:0x0090), top: B:47:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0054 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:9:0x0017, B:39:0x0098, B:12:0x0024, B:14:0x0028, B:16:0x0032, B:17:0x003b, B:19:0x0041, B:21:0x004b, B:22:0x0054, B:25:0x0067, B:27:0x0079, B:30:0x0083, B:33:0x008b, B:35:0x0090), top: B:47:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0067 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0005, B:5:0x0009, B:7:0x000d, B:9:0x0017, B:39:0x0098, B:12:0x0024, B:14:0x0028, B:16:0x0032, B:17:0x003b, B:19:0x0041, B:21:0x004b, B:22:0x0054, B:25:0x0067, B:27:0x0079, B:30:0x0083, B:33:0x008b, B:35:0x0090), top: B:47:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x008e A[EDGE_INSN: B:49:0x008e->B:34:0x008e BREAK  A[LOOP:0: B:23:0x0064->B:33:0x008b], SYNTHETIC] */
    @NotNull
    public static final String b(@Nullable e0 e0Var, @Nullable Context context, @Nullable String str, @NotNull String str2) {
        Object obj;
        Activity activityA;
        StackTraceElement[] stackTrace;
        int length;
        int i;
        StackTraceElement stackTraceElement;
        String simpleName;
        String className;
        String className2;
        String canonicalName;
        String canonicalName2;
        String canonicalName3;
        Intrinsics.checkNotNullParameter(str2, "fallback");
        try {
            Result.Companion companion = Result.Companion;
            if (e0Var == null) {
                activityA = a(context);
                if (activityA != null) {
                    canonicalName = activityA.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        simpleName = canonicalName;
                        simpleName = activityA.getClass().getSimpleName();
                    }
                } else {
                    stackTrace = Thread.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    length = stackTrace.length;
                    i = 0;
                    while (true) {
                        stackTraceElement = null;
                        if (i < length) {
                            break;
                        }
                        StackTraceElement stackTraceElement2 = stackTrace[i];
                        className2 = stackTraceElement2.getClassName();
                        Intrinsics.checkNotNull(className2);
                        if (StringsKt.contains$default(className2, "java.lang.Thread", false, 2, (Object) null) && !StringsKt.contains$default(className2, "dalvik.system.VMStack", false, 2, (Object) null) && (str == null || !StringsKt.contains$default(className2, str, false, 2, (Object) null))) {
                            stackTraceElement = stackTraceElement2;
                            break;
                        }
                        i++;
                    }
                    if (stackTraceElement != null || (className = stackTraceElement.getClassName()) == null) {
                        simpleName = str2;
                    } else {
                        simpleName = className;
                    }
                }
            } else if (e0Var instanceof Fragment) {
                canonicalName3 = e0Var.getClass().getCanonicalName();
                if (canonicalName3 == null) {
                    simpleName = canonicalName3;
                    simpleName = e0Var.getClass().getSimpleName();
                }
            } else if (e0Var instanceof Activity) {
                canonicalName2 = e0Var.getClass().getCanonicalName();
                if (canonicalName2 == null) {
                    simpleName = canonicalName2;
                    simpleName = e0Var.getClass().getSimpleName();
                }
            } else {
                activityA = a(context);
                if (activityA != null) {
                    canonicalName = activityA.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        simpleName = canonicalName;
                        simpleName = activityA.getClass().getSimpleName();
                    }
                } else {
                    stackTrace = Thread.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    length = stackTrace.length;
                    i = 0;
                    while (true) {
                        stackTraceElement = null;
                        if (i < length) {
                            break;
                            break;
                        }
                        StackTraceElement stackTraceElement3 = stackTrace[i];
                        className2 = stackTraceElement3.getClassName();
                        Intrinsics.checkNotNull(className2);
                        if (StringsKt.contains$default(className2, "java.lang.Thread", false, 2, (Object) null)) {
                        }
                        i++;
                    }
                    if (stackTraceElement != null) {
                        simpleName = str2;
                    } else {
                        simpleName = str2;
                    }
                }
            }
            simpleName = canonicalName;
            simpleName = canonicalName2;
            simpleName = canonicalName3;
            obj = Result.constructor-impl(simpleName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = str2;
        if (Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0084  */
    @NotNull
    public static final String c(@Nullable e0 e0Var, @Nullable Context context, @Nullable String str, @NotNull String str2) {
        Object obj;
        StackTraceElement stackTraceElement;
        String simpleName;
        Intrinsics.checkNotNullParameter(str2, "fallback");
        try {
            Result.Companion companion = Result.Companion;
            if (e0Var == null || !((e0Var instanceof Fragment) || (e0Var instanceof Activity))) {
                Activity activityA = a(context);
                if (activityA != null) {
                    simpleName = activityA.getClass().getSimpleName();
                } else {
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    int length = stackTrace.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            stackTraceElement = null;
                            break;
                        }
                        stackTraceElement = stackTrace[i];
                        String className = stackTraceElement.getClassName();
                        Intrinsics.checkNotNull(className);
                        if (!StringsKt.contains$default(className, "java.lang.Thread", false, 2, (Object) null) && !StringsKt.contains$default(className, "dalvik.system.VMStack", false, 2, (Object) null) && (str == null || !StringsKt.contains$default(className, str, false, 2, (Object) null))) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (stackTraceElement != null) {
                        String className2 = stackTraceElement.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(className2, '.', (String) null, 2, (Object) null);
                        if (strSubstringAfterLast$default != null) {
                            simpleName = strSubstringAfterLast$default;
                        } else {
                            simpleName = str2;
                        }
                    } else {
                        simpleName = str2;
                    }
                }
            } else {
                simpleName = e0Var.getClass().getSimpleName();
            }
            obj = Result.constructor-impl(simpleName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = str2;
        if (Result.exceptionOrNull-impl(obj) == null) {
            obj2 = obj;
        }
        return (String) obj2;
    }
}
