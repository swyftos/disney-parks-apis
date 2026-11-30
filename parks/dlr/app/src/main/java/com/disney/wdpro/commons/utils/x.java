package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010 \u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J+\u0010#\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b'\u0010(J#\u0010)\u001a\u00020\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b)\u0010*J+\u0010+\u001a\u00020\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u001cH\u0007¢\u0006\u0004\b+\u0010,J+\u0010-\u001a\u00020\u001f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\u001fH\u0007¢\u0006\u0004\b-\u0010.J+\u0010/\u001a\u00020\"2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020\"H\u0007¢\u0006\u0004\b/\u00100J5\u00101\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b1\u0010\u0013J=\u00102\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b2\u0010\u0018J-\u0010\u0016\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0016\u0010\u001bJ/\u00103\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b3\u0010(R\u0014\u00104\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/commons/utils/x;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "k", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "f", "(Landroid/content/Context;)Landroid/content/SharedPreferences$Editor;", "", "key", "obj", "Ljava/lang/reflect/Type;", DineCrashHelper.DINE_RESERVATION_TYPE, "", "q", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)V", "T", "def", "t", "j", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "value", "s", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "n", "(Landroid/content/Context;Ljava/lang/String;Z)V", "", "o", "(Landroid/content/Context;Ljava/lang/String;I)V", "", "p", "(Landroid/content/Context;Ljava/lang/String;J)V", "u", "(Landroid/content/Context;Ljava/lang/String;)V", "l", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "(Landroid/content/Context;Ljava/lang/String;)Z", "c", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "h", "(Landroid/content/Context;Ljava/lang/String;I)I", "i", "(Landroid/content/Context;Ljava/lang/String;J)J", "r", "d", "e", "DEFAULT_PREFS_FILE_NAME", "Ljava/lang/String;", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "g", "()Lcom/google/gson/Gson;", "gson", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSharedPreferenceUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/wdpro/commons/utils/SharedPreferenceUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n139#1,11:163\n139#1,11:174\n152#1,7:185\n139#1,11:192\n139#1,11:203\n139#1,11:214\n139#1,11:225\n139#1,11:236\n152#1,7:247\n152#1,7:254\n152#1,7:261\n152#1,7:268\n152#1,7:275\n152#1,7:282\n1#2:162\n*S KotlinDebug\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/wdpro/commons/utils/SharedPreferenceUtility\n*L\n46#1:163,11\n50#1:174,11\n56#1:185,7\n61#1:192,11\n65#1:203,11\n68#1:214,11\n71#1:225,11\n74#1:236,11\n77#1:247,7\n80#1:254,7\n82#1:261,7\n85#1:268,7\n88#1:275,7\n91#1:282,7\n*E\n"})
public final class x {

    @NotNull
    private static final String DEFAULT_PREFS_FILE_NAME = "default";

    @NotNull
    public static final x INSTANCE = new x();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy gson = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.commons.utils.w
        public final Object invoke() {
            return x.m();
        }
    });

    private x() {
    }

    @JvmStatic
    public static final boolean b(@Nullable Context context, @Nullable String key) {
        Object obj;
        Object obj2 = Boolean.FALSE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Boolean.valueOf(k(context).contains(key)));
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            return ((Boolean) obj2).booleanValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final boolean c(@Nullable Context context, @Nullable String key, boolean def) {
        Object obj;
        Object objValueOf = Boolean.valueOf(def);
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Boolean.valueOf(k(context).getBoolean(key, def)));
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                objValueOf = obj;
            }
            return ((Boolean) objValueOf).booleanValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    @Nullable
    public static final <T> T d(@Nullable Context context, @Nullable String key, @Nullable String def, @NotNull Type t) {
        T t2;
        Intrinsics.checkNotNullParameter(t, "t");
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = k(context).getString(key, def);
            if (string != null && !Intrinsics.areEqual(string, def)) {
                string = a0.a(string);
            }
            Gson gsonG = xVar.g();
            t2 = (T) Result.constructor-impl(gsonG == null ? gsonG.fromJson(string, t) : GsonInstrumentation.fromJson(gsonG, string, t));
            Result.exceptionOrNull-impl(t2);
            if (Result.isFailure-impl(t2)) {
                return null;
            }
            return t2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t2 = (T) Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    @Nullable
    public static final String e(@Nullable Context context, @Nullable String key, @Nullable String def) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = k(context).getString(key, def);
            if (string != null && !Intrinsics.areEqual(string, def)) {
                string = a0.a(string);
            }
            obj = Result.constructor-impl(string);
            Result.exceptionOrNull-impl(obj);
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            return str == null ? def : str;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final SharedPreferences.Editor f(Context context) {
        SharedPreferences.Editor editorEdit = k(context).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return editorEdit;
    }

    private final Gson g() {
        return (Gson) gson.getValue();
    }

    @JvmStatic
    public static final int h(@Nullable Context context, @Nullable String key, int def) {
        Object obj;
        Object objValueOf = Integer.valueOf(def);
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Integer.valueOf(k(context).getInt(key, def)));
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                objValueOf = obj;
            }
            return ((Number) objValueOf).intValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final long i(@Nullable Context context, @Nullable String key, long def) {
        Object obj;
        Object objValueOf = Long.valueOf(def);
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Long.valueOf(k(context).getLong(key, def)));
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                objValueOf = obj;
            }
            return ((Number) objValueOf).longValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    @JvmStatic
    @Nullable
    public static final <T> T j(@Nullable Context context, @Nullable String key, @Nullable String def, @NotNull Type t) {
        Object obj;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(t, "t");
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = k(context).getString(key, def);
            if (string == null) {
                objFromJson = null;
            } else {
                if (string.length() == 0) {
                    string = null;
                }
                if (string != null) {
                    Gson gsonG = xVar.g();
                    objFromJson = gsonG == null ? gsonG.fromJson(string, t) : GsonInstrumentation.fromJson(gsonG, string, t);
                } else {
                    objFromJson = null;
                }
            }
            obj = Result.constructor-impl(objFromJson);
            Result.exceptionOrNull-impl(obj);
            if (Result.isFailure-impl(obj)) {
                return null;
            }
            return (T) obj;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    @NotNull
    public static final SharedPreferences k(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences(DEFAULT_PREFS_FILE_NAME, 0);
        v vVar = v.INSTANCE;
        Intrinsics.checkNotNull(sharedPreferences);
        vVar.a(sharedPreferences);
        return sharedPreferences;
    }

    @JvmStatic
    @NotNull
    public static final String l(@Nullable Context context, @Nullable String key, @Nullable String def) {
        Object obj;
        String str = "";
        Object obj2 = def == null ? "" : def;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = k(context).getString(key, def);
            if (string != null) {
                str = string;
            }
            obj = Result.constructor-impl(str);
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            return (String) obj2;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson m() {
        return new Gson();
    }

    @JvmStatic
    public static final void n(@Nullable Context context, @Nullable String key, boolean value) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            editorF.putBoolean(key, value);
            editorF.commit();
            obj = Result.constructor-impl(editorF);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void o(@Nullable Context context, @Nullable String key, int value) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            editorF.putInt(key, value);
            editorF.commit();
            obj = Result.constructor-impl(editorF);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void p(@Nullable Context context, @Nullable String key, long value) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            editorF.putLong(key, value);
            editorF.commit();
            obj = Result.constructor-impl(editorF);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void q(@Nullable Context context, @Nullable String key, @Nullable Object obj, @NotNull Type type) {
        Object obj2;
        String json;
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            if (obj != null) {
                Gson gsonG = xVar.g();
                json = gsonG == null ? gsonG.toJson(obj, type) : GsonInstrumentation.toJson(gsonG, obj, type);
            } else {
                json = null;
            }
            editorF.putString(key, json).apply();
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            Result.exceptionOrNull-impl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void r(@Nullable Context context, @Nullable String key, @Nullable Object obj, @NotNull Type type) {
        Object obj2;
        String strB;
        Intrinsics.checkNotNullParameter(type, DineCrashHelper.DINE_RESERVATION_TYPE);
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            if (obj != null) {
                Gson gsonG = xVar.g();
                String json = gsonG == null ? gsonG.toJson(obj, type) : GsonInstrumentation.toJson(gsonG, obj, type);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                strB = a0.b(json);
            } else {
                strB = null;
            }
            editorF.putString(key, strB).apply();
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            Result.exceptionOrNull-impl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void s(@Nullable Context context, @Nullable String key, @Nullable String value) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            editorF.putString(key, value);
            editorF.commit();
            obj = Result.constructor-impl(editorF);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void t(@Nullable Context context, @Nullable String key, @Nullable String value) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Boolean.valueOf(xVar.f(context).putString(key, value != null ? a0.b(value) : null).commit()));
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void u(@Nullable Context context, @Nullable String key) {
        Object obj;
        x xVar = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editorF = xVar.f(context);
            editorF.remove(key);
            editorF.commit();
            obj = Result.constructor-impl(editorF);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
