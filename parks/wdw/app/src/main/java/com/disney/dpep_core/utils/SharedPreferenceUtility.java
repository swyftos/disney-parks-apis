package com.disney.dpep_core.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_core.utils.SharedPreferenceUtility;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commons.utils.a0;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J.\u0010\u0012\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J;\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u001cJ&\u0010\u001d\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007J$\u0010\u001f\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020 H\u0007J$\u0010!\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\"H\u0007J$\u0010#\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020$H\u0007J$\u0010%\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020&H\u0007J\u001c\u0010'\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0007J&\u0010(\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010)\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0007J$\u0010*\u001a\u00020 2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020 H\u0007J$\u0010+\u001a\u00020\"2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\"H\u0007J$\u0010,\u001a\u00020$2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020$H\u0007J$\u0010-\u001a\u00020&2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020&H\u0007J.\u0010.\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J;\u0010/\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u001cJ&\u00100\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007J(\u00101\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0007J>\u00102\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u00020\u00052\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001305¢\u0006\u0002\b6H\u0082\bJQ\u00107\u001a\u0002H\u0019\"\u0004\b\u0000\u0010\u00192\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u0002H\u00192\u0006\u00103\u001a\u00020\u00052\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u001905¢\u0006\u0002\b6H\u0082\b¢\u0006\u0002\u00108R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u00069"}, d2 = {"Lcom/disney/dpep_core/utils/SharedPreferenceUtility;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "DEFAULT_PREFS", C4Constants.LogDomain.DEFAULT, "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "getSharedPreferences", "Landroid/content/SharedPreferences;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "getEditor", "Landroid/content/SharedPreferences$Editor;", "putObject", C4Constants.LogDomain.DEFAULT, "key", "obj", "type", "Ljava/lang/reflect/Type;", "getObject", "T", "def", "t", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "putString", "value", "putBoolean", C4Constants.LogDomain.DEFAULT, "putFloat", C4Constants.LogDomain.DEFAULT, "putInt", C4Constants.LogDomain.DEFAULT, "putLong", C4Constants.LogDomain.DEFAULT, "remove", "getString", "contains", "getBoolean", "getFloat", "getInt", "getLong", "putObjectAsEncrypted", "getDecryptedObject", "putStringAsEncrypted", "getDecryptedString", "put", "errorMessage", "operation", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "get", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nSharedPreferenceUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/dpep_core/utils/SharedPreferenceUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,146:1\n124#1,11:148\n124#1,11:159\n124#1,11:170\n124#1,11:181\n124#1,11:192\n124#1,11:203\n137#1,7:214\n137#1,7:221\n137#1,7:228\n137#1,7:235\n137#1,7:242\n137#1,7:249\n1#2:147\n*S KotlinDebug\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/dpep_core/utils/SharedPreferenceUtility\n*L\n43#1:148,11\n46#1:159,11\n50#1:170,11\n53#1:181,11\n56#1:192,11\n59#1:203,11\n62#1:214,7\n65#1:221,7\n67#1:228,7\n70#1:235,7\n73#1:242,7\n76#1:249,7\n*E\n"})
public final class SharedPreferenceUtility {

    @NotNull
    private static final String DEFAULT_PREFS = "default";

    @NotNull
    public static final SharedPreferenceUtility INSTANCE = new SharedPreferenceUtility();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy gson = LazyKt.lazy(new Function0() { // from class: pk.a
        public final Object invoke() {
            return SharedPreferenceUtility.gson_delegate$lambda$0();
        }
    });

    private SharedPreferenceUtility() {
    }

    @JvmStatic
    public static final boolean contains(@Nullable Context context, @Nullable String key) {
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
            obj = Result.constructor-impl(Boolean.valueOf(getSharedPreferences(context).contains(key)));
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

    private final <T> T get(Context context, String key, T def, String errorMessage, Function1<? super SharedPreferences, ? extends T> operation) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(operation.invoke(getSharedPreferences(context)));
            Result.exceptionOrNull-impl(obj);
            return Result.isFailure-impl(obj) ? def : (T) obj;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final boolean getBoolean(@Nullable Context context, @Nullable String key, boolean def) {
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
            obj = Result.constructor-impl(Boolean.valueOf(getSharedPreferences(context).getBoolean(key, def)));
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
    public static final <T> T getDecryptedObject(@Nullable Context context, @Nullable String key, @Nullable String def, @NotNull Type t) {
        T t2;
        Intrinsics.checkNotNullParameter(t, "t");
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = getSharedPreferences(context).getString(key, def);
            if (string != null && !Intrinsics.areEqual(string, def)) {
                string = a0.a(string);
            }
            Gson gson2 = sharedPreferenceUtility.getGson();
            t2 = (T) Result.constructor-impl(gson2 == null ? gson2.fromJson(string, t) : GsonInstrumentation.fromJson(gson2, string, t));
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
    public static final String getDecryptedString(@Nullable Context context, @Nullable String key, @Nullable String def) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = getSharedPreferences(context).getString(key, def);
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

    private final SharedPreferences.Editor getEditor(Context context) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return editorEdit;
    }

    @JvmStatic
    public static final float getFloat(@Nullable Context context, @Nullable String key, float def) {
        Object obj;
        Object objValueOf = Float.valueOf(def);
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Float.valueOf(getSharedPreferences(context).getFloat(key, def)));
            Result.exceptionOrNull-impl(obj);
            if (!Result.isFailure-impl(obj)) {
                objValueOf = obj;
            }
            return ((Number) objValueOf).floatValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final Gson getGson() {
        return (Gson) gson.getValue();
    }

    @JvmStatic
    public static final int getInt(@Nullable Context context, @Nullable String key, int def) {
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
            obj = Result.constructor-impl(Integer.valueOf(getSharedPreferences(context).getInt(key, def)));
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
    public static final long getLong(@Nullable Context context, @Nullable String key, long def) {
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
            obj = Result.constructor-impl(Long.valueOf(getSharedPreferences(context).getLong(key, def)));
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
    public static final <T> T getObject(@Nullable Context context, @Nullable String key, @Nullable String def, @NotNull Type t) {
        Object obj;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(t, "t");
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = getSharedPreferences(context).getString(key, def);
            if (string == null) {
                objFromJson = null;
            } else {
                if (string.length() == 0) {
                    string = null;
                }
                if (string != null) {
                    Gson gson2 = sharedPreferenceUtility.getGson();
                    objFromJson = gson2 == null ? gson2.fromJson(string, t) : GsonInstrumentation.fromJson(gson2, string, t);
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
    public static final SharedPreferences getSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        SharedPreferences sharedPreferences = context.getSharedPreferences("default", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @JvmStatic
    @NotNull
    public static final String getString(@Nullable Context context, @Nullable String key, @Nullable String def) {
        Object obj;
        String str = C4Constants.LogDomain.DEFAULT;
        Object obj2 = def == null ? C4Constants.LogDomain.DEFAULT : def;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = getSharedPreferences(context).getString(key, def);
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
    public static final Gson gson_delegate$lambda$0() {
        return new Gson();
    }

    private final void put(Context context, String key, String errorMessage, Function1<? super SharedPreferences.Editor, Unit> operation) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = getEditor(context);
            operation.invoke(editor);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putBoolean(@Nullable Context context, @Nullable String key, boolean value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putBoolean(key, value);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putFloat(@Nullable Context context, @Nullable String key, float value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putFloat(key, value);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putInt(@Nullable Context context, @Nullable String key, int value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putInt(key, value);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putLong(@Nullable Context context, @Nullable String key, long value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putLong(key, value);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putObject(@Nullable Context context, @Nullable String key, @Nullable Object obj, @NotNull Type type) {
        Object obj2;
        String json;
        Intrinsics.checkNotNullParameter(type, "type");
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            if (obj != null) {
                Gson gson2 = sharedPreferenceUtility.getGson();
                json = gson2 == null ? gson2.toJson(obj, type) : GsonInstrumentation.toJson(gson2, obj, type);
            } else {
                json = null;
            }
            editor.putString(key, json).apply();
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            Result.exceptionOrNull-impl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putObjectAsEncrypted(@Nullable Context context, @Nullable String key, @Nullable Object obj, @NotNull Type type) {
        Object obj2;
        String strB;
        Intrinsics.checkNotNullParameter(type, "type");
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            if (obj != null) {
                Gson gson2 = sharedPreferenceUtility.getGson();
                String json = gson2 == null ? gson2.toJson(obj, type) : GsonInstrumentation.toJson(gson2, obj, type);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                strB = a0.b(json);
            } else {
                strB = null;
            }
            editor.putString(key, strB).apply();
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            Result.exceptionOrNull-impl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putString(@Nullable Context context, @Nullable String key, @Nullable String value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putString(key, value);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putStringAsEncrypted(@Nullable Context context, @Nullable String key, @Nullable String value) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            obj = Result.constructor-impl(Boolean.valueOf(sharedPreferenceUtility.getEditor(context).putString(key, value != null ? a0.b(value) : null).commit()));
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void remove(@Nullable Context context, @Nullable String key) {
        Object obj;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.remove(key);
            editor.commit();
            obj = Result.constructor-impl(editor);
            Result.exceptionOrNull-impl(obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
