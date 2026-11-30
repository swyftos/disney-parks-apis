package com.disney.id.android.storage;

import android.content.SharedPreferences;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.telemetry.TelemetryHolder;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0002J=\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u0001H\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010\u001eJ;\u0010\u001f\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010 \u001a\u0002H\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010!J?\u0010\"\u001a\u0004\u0018\u0001H\u0017\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010 \u001a\u0004\u0018\u0001H\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010!J\u001a\u0010#\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010&\u001a\f\u0012\u0004\u0012\u00020\u0013\u0012\u0002\b\u00030'H\u0016J\b\u0010(\u001a\u00020%H\u0016J\b\u0010)\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006,"}, d2 = {"Lcom/disney/id/android/storage/SharedPreferencesStorage;", "Lcom/disney/id/android/storage/LocalStorage;", "prefs", "Landroid/content/SharedPreferences;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetryHolder", "Lcom/disney/id/android/telemetry/TelemetryHolder;", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/TelemetryHolder;)V", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry", "()Lcom/disney/id/android/telemetry/Telemetry;", "prefix", C4Constants.LogDomain.DEFAULT, "removePrefix", "put", C4Constants.LogDomain.DEFAULT, "T", "key", "value", "type", "Ljava/lang/Class;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Z", "get", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/disney/id/android/telemetry/TelemetryEventKey;)Ljava/lang/Object;", "getOptional", "contains", "remove", C4Constants.LogDomain.DEFAULT, "getAll", C4Constants.LogDomain.DEFAULT, "removeAll", "logCategory", "Lcom/disney/id/android/core/logging/LogCategory;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSharedPreferencesStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferencesStorage.kt\ncom/disney/id/android/storage/SharedPreferencesStorage\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,247:1\n40#2,13:248\n40#2,13:261\n40#2,13:274\n40#2,13:287\n40#2,13:300\n40#2,13:313\n40#2,13:326\n40#2,13:341\n216#3,2:339\n*S KotlinDebug\n*F\n+ 1 SharedPreferencesStorage.kt\ncom/disney/id/android/storage/SharedPreferencesStorage\n*L\n44#1:248,13\n47#1:261,13\n50#1:274,13\n53#1:287,13\n55#1:300,13\n57#1:313,13\n219#1:326,13\n240#1:341,13\n234#1:339,2\n*E\n"})
public final class SharedPreferencesStorage implements LocalStorage {

    @NotNull
    private static final String TAG = "SharedPreferencesStorage";

    @NotNull
    private final Gson gson;

    @NotNull
    private final SharedPreferences prefs;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final TelemetryHolder telemetryHolder;
    public static final int $stable = 8;

    public SharedPreferencesStorage(@NotNull SharedPreferences sharedPreferences, @NotNull Stumper stumper, @NotNull TelemetryHolder telemetryHolder) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "prefs");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetryHolder, "telemetryHolder");
        this.prefs = sharedPreferences;
        this.stumper = stumper;
        this.telemetryHolder = telemetryHolder;
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
    }

    private final Telemetry getTelemetry() {
        return this.telemetryHolder.get();
    }

    private final LogCategory logCategory() {
        return this.prefs instanceof TinkEncryptedStorageWrapper ? LogCategory.SECURE : LogCategory.UNSECURE;
    }

    private final String prefix(String str, String str2) {
        if (Intrinsics.areEqual(str, IdentityMigrationHandler.LAST_UPDATED_VERSION_KEY)) {
            return str;
        }
        return str2 + "." + str;
    }

    static /* synthetic */ String prefix$default(SharedPreferencesStorage sharedPreferencesStorage, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = Identity.MAJOR_VERSION;
        }
        return sharedPreferencesStorage.prefix(str, str2);
    }

    private final String removePrefix(String str, String str2) {
        return StringsKt.startsWith$default(str, str2, false, 2, (Object) null) ? StringsKt.removeRange(str, new IntRange(0, str2.length())).toString() : str;
    }

    static /* synthetic */ String removePrefix$default(SharedPreferencesStorage sharedPreferencesStorage, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = Identity.MAJOR_VERSION;
        }
        return sharedPreferencesStorage.removePrefix(str, str2);
    }

    @Override // com.disney.id.android.storage.LocalStorage
    public boolean contains(@NotNull String key, @Nullable TelemetryEventKey telemetryEventKey) {
        Telemetry telemetry;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.prefs.contains(prefix$default(this, key, null, 1, null));
        } catch (Exception e) {
            Stumper.e$default(this.stumper, TAG, "Exception " + e.getMessage(), logCategory(), null, 8, null);
            if (telemetryEventKey == null || (telemetry = getTelemetry()) == null) {
                return false;
            }
            Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.storage.LocalStorage
    public <T> T get(@NotNull String key, T defaultValue, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey) {
        Telemetry telemetry;
        Telemetry telemetry2;
        T t;
        Telemetry telemetry3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Stumper.i$default(this.stumper, TAG, "get key: " + key, logCategory(), null, 8, null);
        try {
            if (!Intrinsics.areEqual(type, Boolean.TYPE) && !Intrinsics.areEqual(type, Boolean.class)) {
                if (!Intrinsics.areEqual(type, Integer.TYPE) && !Intrinsics.areEqual(type, Integer.class)) {
                    if (!Intrinsics.areEqual(type, Long.TYPE) && !Intrinsics.areEqual(type, Long.class)) {
                        if (!Intrinsics.areEqual(type, Float.TYPE) && !Intrinsics.areEqual(type, Float.class)) {
                            if (Intrinsics.areEqual(type, String.class)) {
                                SharedPreferences sharedPreferences = this.prefs;
                                String strPrefix$default = prefix$default(this, key, null, 1, null);
                                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.String");
                                return (T) sharedPreferences.getString(strPrefix$default, (String) defaultValue);
                            }
                            String string = this.prefs.getString(prefix$default(this, key, null, 1, null), null);
                            if (string != null) {
                                try {
                                    t = (T) this.gson.getAdapter(type).fromJson(string);
                                } catch (JsonSyntaxException e) {
                                    Stumper.e$default(this.stumper, TAG, "JsonSyntaxException " + e.getMessage(), logCategory(), null, 8, null);
                                    if (telemetryEventKey != null && (telemetry3 = getTelemetry()) != null) {
                                        Telemetry.appendCodes$default(telemetry3, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
                                    }
                                    t = defaultValue;
                                }
                                if (t != null) {
                                    return t;
                                }
                            }
                            return defaultValue;
                        }
                        SharedPreferences sharedPreferences2 = this.prefs;
                        String strPrefix$default2 = prefix$default(this, key, null, 1, null);
                        Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Float");
                        return (T) Float.valueOf(sharedPreferences2.getFloat(strPrefix$default2, ((Float) defaultValue).floatValue()));
                    }
                    SharedPreferences sharedPreferences3 = this.prefs;
                    String strPrefix$default3 = prefix$default(this, key, null, 1, null);
                    Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Long");
                    return (T) Long.valueOf(sharedPreferences3.getLong(strPrefix$default3, ((Long) defaultValue).longValue()));
                }
                SharedPreferences sharedPreferences4 = this.prefs;
                String strPrefix$default4 = prefix$default(this, key, null, 1, null);
                Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Int");
                return (T) Integer.valueOf(sharedPreferences4.getInt(strPrefix$default4, ((Integer) defaultValue).intValue()));
            }
            SharedPreferences sharedPreferences5 = this.prefs;
            String strPrefix$default5 = prefix$default(this, key, null, 1, null);
            Intrinsics.checkNotNull(defaultValue, "null cannot be cast to non-null type kotlin.Boolean");
            return (T) Boolean.valueOf(sharedPreferences5.getBoolean(strPrefix$default5, ((Boolean) defaultValue).booleanValue()));
        } catch (ClassCastException e2) {
            Stumper.e$default(this.stumper, TAG, "ClassCastException  " + e2.getMessage(), logCategory(), null, 8, null);
            if (telemetryEventKey != null && (telemetry2 = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry2, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + e2.getMessage() + ")", null, null, 48, null);
            }
        } catch (Exception e3) {
            Stumper.e$default(this.stumper, TAG, "Exception " + e3.getMessage(), logCategory(), null, 8, null);
            if (telemetryEventKey != null && (telemetry = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e3.getMessage() + ")", null, null, 48, null);
            }
        }
    }

    @Override // com.disney.id.android.storage.LocalStorage
    @NotNull
    public Map<String, ?> getAll() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ?> all = this.prefs.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key);
            linkedHashMap.put(removePrefix$default(this, key, null, 1, null), value);
        }
        return MapsKt.toMap(linkedHashMap);
    }

    @NotNull
    /* JADX INFO: renamed from: getGson$IdentitySDK_release, reason: from getter */
    public final Gson getGson() {
        return this.gson;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0244  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.storage.LocalStorage
    @Nullable
    public <T> T getOptional(@NotNull String key, @Nullable T defaultValue, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey) {
        Telemetry telemetry;
        Telemetry telemetry2;
        Object objValueOf;
        Telemetry telemetry3;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Stumper.i$default(this.stumper, TAG, "getOptional key: " + key, logCategory(), null, 8, null);
        try {
            if (LocalStorage.contains$default(this, key, null, 2, null)) {
                if (Intrinsics.areEqual(type, Boolean.TYPE) || Intrinsics.areEqual(type, Boolean.class)) {
                    SharedPreferences sharedPreferences = this.prefs;
                    String strPrefix$default = prefix$default(this, key, null, 1, null);
                    Boolean bool = defaultValue instanceof Boolean ? (Boolean) defaultValue : null;
                    objValueOf = Boolean.valueOf(sharedPreferences.getBoolean(strPrefix$default, bool != null ? bool.booleanValue() : false));
                } else if (Intrinsics.areEqual(type, Integer.TYPE) || Intrinsics.areEqual(type, Integer.class)) {
                    SharedPreferences sharedPreferences2 = this.prefs;
                    String strPrefix$default2 = prefix$default(this, key, null, 1, null);
                    Integer num = defaultValue instanceof Integer ? (Integer) defaultValue : null;
                    objValueOf = Integer.valueOf(sharedPreferences2.getInt(strPrefix$default2, num != null ? num.intValue() : 0));
                } else if (Intrinsics.areEqual(type, Long.TYPE) || Intrinsics.areEqual(type, Long.class)) {
                    SharedPreferences sharedPreferences3 = this.prefs;
                    String strPrefix$default3 = prefix$default(this, key, null, 1, null);
                    Long l = defaultValue instanceof Long ? (Long) defaultValue : null;
                    objValueOf = Long.valueOf(sharedPreferences3.getLong(strPrefix$default3, l != null ? l.longValue() : 0L));
                } else if (Intrinsics.areEqual(type, Float.TYPE) || Intrinsics.areEqual(type, Float.class)) {
                    SharedPreferences sharedPreferences4 = this.prefs;
                    String strPrefix$default4 = prefix$default(this, key, null, 1, null);
                    Float f = defaultValue instanceof Float ? (Float) defaultValue : null;
                    objValueOf = Float.valueOf(sharedPreferences4.getFloat(strPrefix$default4, f != null ? f.floatValue() : 0.0f));
                } else if (Intrinsics.areEqual(type, String.class)) {
                    objValueOf = this.prefs.getString(prefix$default(this, key, null, 1, null), defaultValue instanceof String ? (String) defaultValue : null);
                } else {
                    String string = this.prefs.getString(prefix$default(this, key, null, 1, null), null);
                    if (string != null) {
                        try {
                            objValueOf = this.gson.getAdapter(type).fromJson(string);
                        } catch (JsonSyntaxException e) {
                            Stumper.e$default(this.stumper, TAG, "JsonSyntaxException " + e.getMessage(), logCategory(), null, 8, null);
                            if (telemetryEventKey != null && (telemetry3 = getTelemetry()) != null) {
                                Telemetry.appendCodes$default(telemetry3, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(" + e.getMessage() + ")", null, null, 48, null);
                            }
                            objValueOf = defaultValue;
                        }
                        if (objValueOf == null) {
                            objValueOf = defaultValue;
                        }
                    } else {
                        objValueOf = defaultValue;
                    }
                }
            } else {
                objValueOf = defaultValue;
            }
        } catch (ClassCastException e2) {
            Stumper.e$default(this.stumper, TAG, "ClassCastException  " + e2.getMessage(), logCategory(), null, 8, null);
            if (telemetryEventKey != null && (telemetry2 = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry2, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "error(" + e2.getMessage() + ")", null, null, 48, null);
            }
        } catch (Exception e3) {
            Stumper.e$default(this.stumper, TAG, "Exception " + e3.getMessage(), logCategory(), null, 8, null);
            if (telemetryEventKey != null && (telemetry = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e3.getMessage() + ")", null, null, 48, null);
            }
        }
        if (objValueOf == null) {
            return null;
        }
        return (T) objValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.id.android.storage.LocalStorage
    public <T> boolean put(@NotNull String key, @Nullable T value, @NotNull Class<T> type, @Nullable TelemetryEventKey telemetryEventKey) {
        Telemetry telemetry;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Stumper.i$default(this.stumper, TAG, "put key: " + key + " value: " + value, logCategory(), null, 8, null);
        try {
            if (value == 0) {
                LocalStorage.remove$default(this, key, null, 2, null);
            } else if (Intrinsics.areEqual(type, Boolean.TYPE) || Intrinsics.areEqual(type, Boolean.class)) {
                SharedPreferences.Editor editorEdit = this.prefs.edit();
                editorEdit.putBoolean(prefix$default(this, key, null, 1, null), ((Boolean) value).booleanValue());
                editorEdit.apply();
            } else if (Intrinsics.areEqual(type, Integer.TYPE) || Intrinsics.areEqual(type, Integer.class)) {
                SharedPreferences.Editor editorEdit2 = this.prefs.edit();
                editorEdit2.putInt(prefix$default(this, key, null, 1, null), ((Integer) value).intValue());
                editorEdit2.apply();
            } else if (Intrinsics.areEqual(type, Long.TYPE) || Intrinsics.areEqual(type, Long.class)) {
                SharedPreferences.Editor editorEdit3 = this.prefs.edit();
                editorEdit3.putLong(prefix$default(this, key, null, 1, null), ((Long) value).longValue());
                editorEdit3.apply();
            } else if (Intrinsics.areEqual(type, Float.TYPE) || Intrinsics.areEqual(type, Float.class)) {
                SharedPreferences.Editor editorEdit4 = this.prefs.edit();
                editorEdit4.putFloat(prefix$default(this, key, null, 1, null), ((Float) value).floatValue());
                editorEdit4.apply();
            } else if (Intrinsics.areEqual(type, String.class)) {
                SharedPreferences.Editor editorEdit5 = this.prefs.edit();
                editorEdit5.putString(prefix$default(this, key, null, 1, null), (String) value);
                editorEdit5.apply();
            } else {
                SharedPreferences.Editor editorEdit6 = this.prefs.edit();
                editorEdit6.putString(prefix$default(this, key, null, 1, null), this.gson.getAdapter(type).toJson(value));
                editorEdit6.apply();
            }
            return true;
        } catch (Exception e) {
            if (telemetryEventKey != null && (telemetry = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
            }
            Stumper.e$default(this.stumper, TAG, "Exception " + e.getMessage(), logCategory(), null, 8, null);
            return false;
        }
    }

    @Override // com.disney.id.android.storage.LocalStorage
    public void remove(@NotNull String key, @Nullable TelemetryEventKey telemetryEventKey) {
        Telemetry telemetry;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            SharedPreferences.Editor editorEdit = this.prefs.edit();
            editorEdit.remove(prefix$default(this, key, null, 1, null));
            editorEdit.apply();
        } catch (Exception e) {
            if (telemetryEventKey != null && (telemetry = getTelemetry()) != null) {
                Telemetry.appendCodes$default(telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + e.getMessage() + ")", null, null, 48, null);
            }
            Stumper.e$default(this.stumper, TAG, "Exception  " + e.getMessage(), null, null, 12, null);
        }
    }

    @Override // com.disney.id.android.storage.LocalStorage
    public void removeAll() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.clear();
        editorEdit.apply();
    }
}
