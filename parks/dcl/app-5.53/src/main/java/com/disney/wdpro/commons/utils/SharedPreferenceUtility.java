package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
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

/* JADX INFO: compiled from: SharedPreferenceUtility.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001f\u0010 J-\u0010!\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u00020#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u00020#2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0015\u001a\u00020#H\u0007¢\u0006\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/commons/utils/SharedPreferenceUtility;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/SharedPreferences;", "getSharedPreferences", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "getEditor", "(Landroid/content/Context;)Landroid/content/SharedPreferences$Editor;", "", "key", "obj", "Ljava/lang/reflect/Type;", "type", "", "putObject", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;)V", "T", "def", Constants.BRAZE_PUSH_TITLE_KEY, "getObject", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "value", "putString", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "", "putLong", "(Landroid/content/Context;Ljava/lang/String;J)V", "remove", "(Landroid/content/Context;Ljava/lang/String;)V", "getString", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "contains", "(Landroid/content/Context;Ljava/lang/String;)Z", "getBoolean", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()Lcom/google/gson/Gson;", "gson", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nSharedPreferenceUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/wdpro/commons/utils/SharedPreferenceUtility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n139#1,11:163\n139#1,11:174\n152#1,7:185\n139#1,11:192\n139#1,11:203\n139#1,11:214\n139#1,11:225\n139#1,11:236\n152#1,7:247\n152#1,7:254\n152#1,7:261\n152#1,7:268\n152#1,7:275\n152#1,7:282\n1#2:162\n*S KotlinDebug\n*F\n+ 1 SharedPreferenceUtility.kt\ncom/disney/wdpro/commons/utils/SharedPreferenceUtility\n*L\n46#1:163,11\n50#1:174,11\n56#1:185,7\n61#1:192,11\n65#1:203,11\n68#1:214,11\n71#1:225,11\n74#1:236,11\n77#1:247,7\n80#1:254,7\n82#1:261,7\n85#1:268,7\n88#1:275,7\n91#1:282,7\n*E\n"})
public final class SharedPreferenceUtility {
    public static final SharedPreferenceUtility INSTANCE = new SharedPreferenceUtility();

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private static final Lazy gson = LazyKt.lazy(new Function0<Gson>() { // from class: com.disney.wdpro.commons.utils.SharedPreferenceUtility$gson$2
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Gson m1101invoke() {
            return new Gson();
        }
    });

    private SharedPreferenceUtility() {
    }

    private final Gson getGson() {
        return (Gson) gson.getValue();
    }

    @JvmStatic
    public static final SharedPreferences getSharedPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("default", 0);
        SharedPreferenceMigrationManager sharedPreferenceMigrationManager = SharedPreferenceMigrationManager.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        sharedPreferenceMigrationManager.migrate(sharedPreferences);
        return sharedPreferences;
    }

    private final SharedPreferences.Editor getEditor(Context context) {
        SharedPreferences.Editor editorEdit = getSharedPreferences(context).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "getSharedPreferences(context).edit()");
        return editorEdit;
    }

    @JvmStatic
    public static final void putObject(Context context, String key, Object obj, Type type) {
        Object objM1381constructorimpl;
        String json;
        Intrinsics.checkNotNullParameter(type, "type");
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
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
            objM1381constructorimpl = Result.m1381constructorimpl(Unit.INSTANCE);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.putObject() failed", new Object[0]);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    @JvmStatic
    public static final <T> T getObject(Context context, String key, String def, Type t) {
        Object objM1381constructorimpl;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(t, Constants.BRAZE_PUSH_TITLE_KEY);
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String string = getSharedPreferences(context).getString(key, def);
            if (string != null) {
                Intrinsics.checkNotNullExpressionValue(string, "it");
                if (string.length() == 0) {
                    string = null;
                }
                if (string != null) {
                    Gson gson2 = sharedPreferenceUtility.getGson();
                    objFromJson = gson2 == null ? gson2.fromJson(string, t) : GsonInstrumentation.fromJson(gson2, string, t);
                } else {
                    objFromJson = null;
                }
            } else {
                objFromJson = null;
            }
            objM1381constructorimpl = Result.m1381constructorimpl(objFromJson);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.getObject() failed", new Object[0]);
            }
            if (Result.m1387isFailureimpl(objM1381constructorimpl)) {
                return null;
            }
            return (T) objM1381constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putString(Context context, String key, String value) {
        Object objM1381constructorimpl;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putString(key, value);
            editor.commit();
            objM1381constructorimpl = Result.m1381constructorimpl(editor);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.putString() failed", new Object[0]);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void putLong(Context context, String key, long value) {
        Object objM1381constructorimpl;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.putLong(key, value);
            editor.commit();
            objM1381constructorimpl = Result.m1381constructorimpl(editor);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.putLong() failed", new Object[0]);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void remove(Context context, String key) {
        Object objM1381constructorimpl;
        SharedPreferenceUtility sharedPreferenceUtility = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            SharedPreferences.Editor editor = sharedPreferenceUtility.getEditor(context);
            editor.remove(key);
            editor.commit();
            objM1381constructorimpl = Result.m1381constructorimpl(editor);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.remove() failed", new Object[0]);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final String getString(Context context, String key, String def) {
        Object objM1381constructorimpl;
        String str = "";
        Object obj = def == null ? "" : def;
        try {
            Result.Companion companion = Result.INSTANCE;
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
            Intrinsics.checkNotNullExpressionValue(str, "getString(key, def) ?: \"\"");
            objM1381constructorimpl = Result.m1381constructorimpl(str);
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.getString() failed", new Object[0]);
            }
            if (!Result.m1387isFailureimpl(objM1381constructorimpl)) {
                obj = objM1381constructorimpl;
            }
            return (String) obj;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final boolean contains(Context context, String key) {
        Object objM1381constructorimpl;
        Object obj = Boolean.FALSE;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            objM1381constructorimpl = Result.m1381constructorimpl(Boolean.valueOf(getSharedPreferences(context).contains(key)));
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.contains() failed", new Object[0]);
            }
            if (!Result.m1387isFailureimpl(objM1381constructorimpl)) {
                obj = objM1381constructorimpl;
            }
            return ((Boolean) obj).booleanValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final boolean getBoolean(Context context, String key, boolean def) {
        Object objM1381constructorimpl;
        Object objValueOf = Boolean.valueOf(def);
        try {
            Result.Companion companion = Result.INSTANCE;
            if (context == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (key == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            objM1381constructorimpl = Result.m1381constructorimpl(Boolean.valueOf(getSharedPreferences(context).getBoolean(key, def)));
            Throwable thM1384exceptionOrNullimpl = Result.m1384exceptionOrNullimpl(objM1381constructorimpl);
            if (thM1384exceptionOrNullimpl != null) {
                DLog.e(1, thM1384exceptionOrNullimpl, "SharedPreferenceUtility.getBoolean() failed", new Object[0]);
            }
            if (!Result.m1387isFailureimpl(objM1381constructorimpl)) {
                objValueOf = objM1381constructorimpl;
            }
            return ((Boolean) objValueOf).booleanValue();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1381constructorimpl = Result.m1381constructorimpl(ResultKt.createFailure(th));
        }
    }
}
