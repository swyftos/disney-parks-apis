package com.disney.id.android.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ob0.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\u0005\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001MB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020'2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020'¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u001d\u0010/\u001a\u00020,2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020,¢\u0006\u0004\b/\u00100J\u001d\u00102\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u000201¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u000201¢\u0006\u0004\b4\u00105J%\u00108\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00042\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J-\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001062\u0006\u0010\u0014\u001a\u00020\u00042\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u000106¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u000e¢\u0006\u0004\b>\u0010\u0010J\u0015\u0010?\u001a\u0002012\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010C\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001f\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Lcom/disney/id/android/storage/TinkEncryptedStorage;", "", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "prefsName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lob0/e;", "createDaead", "()Lob0/e;", "Lob0/a;", "createAead", "()Lob0/a;", "", "migrateLegacyData", "()V", "Landroid/content/SharedPreferences;", "getLegacyPrefs", "()Landroid/content/SharedPreferences;", "key", "encryptKey", "(Ljava/lang/String;)Ljava/lang/String;", "encryptedKey", "decryptKey", "value", "encryptValue", "encryptedBase64", "decryptValue", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "defaultValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "putInt", "(Ljava/lang/String;I)V", "getInt", "(Ljava/lang/String;I)I", "", "putLong", "(Ljava/lang/String;J)V", "getLong", "(Ljava/lang/String;J)J", "", "putFloat", "(Ljava/lang/String;F)V", "getFloat", "(Ljava/lang/String;F)F", "", "putBoolean", "(Ljava/lang/String;Z)V", "getBoolean", "(Ljava/lang/String;Z)Z", "", "values", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "remove", "(Ljava/lang/String;)V", "clear", "contains", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "Ljava/lang/String;", "aead", "Lob0/a;", "daead", "Lob0/e;", "prefs", "Landroid/content/SharedPreferences;", "", "getAll", "()Ljava/util/Map;", "all", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTinkEncryptedStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TinkEncryptedStorage.kt\ncom/disney/id/android/storage/TinkEncryptedStorage\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n488#2,7:216\n561#2:375\n546#2,6:376\n216#3:223\n217#3:235\n136#3,9:382\n216#3:391\n217#3:393\n145#3:394\n808#4,11:224\n45#5,8:236\n40#5,13:244\n40#5,13:257\n40#5,13:271\n40#5,13:284\n40#5,13:297\n40#5,13:310\n40#5,13:323\n40#5,13:336\n40#5,13:349\n40#5,13:362\n1#6:270\n1#6:392\n*S KotlinDebug\n*F\n+ 1 TinkEncryptedStorage.kt\ncom/disney/id/android/storage/TinkEncryptedStorage\n*L\n78#1:216,7\n184#1:375\n184#1:376,6\n81#1:223\n81#1:235\n185#1:382,9\n185#1:391\n185#1:393\n185#1:394\n88#1:224,11\n92#1:236,8\n113#1:244,13\n116#1:257,13\n122#1:271,13\n132#1:284,13\n142#1:297,13\n152#1:310,13\n159#1:323,13\n162#1:336,13\n170#1:349,13\n174#1:362,13\n185#1:392\n*E\n"})
public final class TinkEncryptedStorage {
    private static final String MASTER_KEY_URI = "android-keystore://master_key";
    private static final String RESERVED_KEY_KEYSET = "__androidx_security_crypto_encrypted_prefs_key_keyset__";
    private static final String RESERVED_VALUE_KEYSET = "__androidx_security_crypto_encrypted_prefs_value_keyset__";
    private static final String TINK_KEYSET_PREFS = "tink_keyset";
    private final ob0.a aead;
    private final Context context;
    private final ob0.e daead;
    private final SharedPreferences prefs;
    private final String prefsName;
    public static final int $stable = 8;

    static {
        pb0.a.c();
        tb0.f.b();
    }

    public TinkEncryptedStorage(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "prefsName");
        this.context = context;
        this.prefsName = str;
        this.daead = createDaead();
        this.aead = createAead();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str + "_tink", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        migrateLegacyData();
    }

    private final ob0.a createAead() {
        Object objT = new vb0.a.b().o(this.context, "tink_keyset_value", this.prefsName + "_tink").m(pb0.c.b).n(MASTER_KEY_URI).f().e().t(ob0.a.class);
        Intrinsics.checkNotNullExpressionValue(objT, "getPrimitive(...)");
        return (ob0.a) objT;
    }

    private final ob0.e createDaead() {
        Object objT = new vb0.a.b().o(this.context, "tink_keyset_key", this.prefsName + "_tink").l(k.a("AES256_SIV")).n(MASTER_KEY_URI).f().e().t(ob0.e.class);
        Intrinsics.checkNotNullExpressionValue(objT, "getPrimitive(...)");
        return (ob0.e) objT;
    }

    private final String decryptKey(String encryptedKey) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            byte[] bArrA = this.daead.a(Base64.decode(encryptedKey, 0), (byte[]) null);
            Intrinsics.checkNotNull(bArrA);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            obj = Result.constructor-impl(new String(bArrA, charset));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final String decryptValue(String encryptedBase64) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            byte[] bArrB = this.aead.b(Base64.decode(encryptedBase64, 0), (byte[]) null);
            Intrinsics.checkNotNull(bArrB);
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            obj = Result.constructor-impl(new String(bArrB, charset));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final String encryptKey(String key) {
        ob0.e eVar = this.daead;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = key.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(eVar.b(bytes, (byte[]) null), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final String encryptValue(String value) {
        ob0.a aVar = this.aead;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = value.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(aVar.a(bytes, (byte[]) null), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final SharedPreferences getLegacyPrefs() {
        MasterKey masterKeyBuild = new MasterKey.Builder(this.context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
        Intrinsics.checkNotNullExpressionValue(masterKeyBuild, "build(...)");
        SharedPreferences sharedPreferencesCreate = EncryptedSharedPreferences.create(this.context, this.prefsName, masterKeyBuild, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        Intrinsics.checkNotNullExpressionValue(sharedPreferencesCreate, "create(...)");
        return sharedPreferencesCreate;
    }

    private final void migrateLegacyData() {
        try {
            Result.Companion companion = Result.Companion;
            Map<String, ?> all = getLegacyPrefs().getAll();
            Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
            Map map = MapsKt.toMap(all);
            Set of = SetsKt.setOf(new String[]{RESERVED_KEY_KEYSET, RESERVED_VALUE_KEYSET});
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!of.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str = (String) entry2.getKey();
                    Object value = entry2.getValue();
                    if (value instanceof String) {
                        Intrinsics.checkNotNull(str);
                        putString(str, (String) value);
                    } else if (value instanceof Integer) {
                        Intrinsics.checkNotNull(str);
                        putInt(str, ((Number) value).intValue());
                    } else if (value instanceof Long) {
                        Intrinsics.checkNotNull(str);
                        putLong(str, ((Number) value).longValue());
                    } else if (value instanceof Float) {
                        Intrinsics.checkNotNull(str);
                        putFloat(str, ((Number) value).floatValue());
                    } else if (value instanceof Boolean) {
                        Intrinsics.checkNotNull(str);
                        putBoolean(str, ((Boolean) value).booleanValue());
                    } else if (value instanceof Set) {
                        Intrinsics.checkNotNull(str);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Iterable) value) {
                            if (obj instanceof String) {
                                arrayList.add(obj);
                            }
                        }
                        putStringSet(str, CollectionsKt.toSet(arrayList));
                    }
                }
                SharedPreferences sharedPreferences = this.context.getSharedPreferences(this.prefsName, 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.clear();
                editorEdit.commit();
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final void clear() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.contains(encryptKey(key));
    }

    public final Map<String, Object> getAll() {
        Set of = SetsKt.setOf(new String[]{RESERVED_KEY_KEYSET, RESERVED_VALUE_KEYSET, TINK_KEYSET_PREFS, "tink_keyset_key", "tink_keyset_value"});
        Map<String, ?> all = this.prefs.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (!of.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(str);
            String strDecryptKey = decryptKey(str);
            String str2 = null;
            if (strDecryptKey != null) {
                String str3 = value instanceof String ? (String) value : null;
                str2 = TuplesKt.to(strDecryptKey, str3 != null ? decryptValue(str3) : null);
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public final boolean getBoolean(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        if (string != null) {
            String strDecryptValue = decryptValue(string);
            Boolean booleanStrictOrNull = strDecryptValue != null ? StringsKt.toBooleanStrictOrNull(strDecryptValue) : null;
            if (booleanStrictOrNull != null) {
                return booleanStrictOrNull.booleanValue();
            }
        }
        return defaultValue;
    }

    public final float getFloat(String key, float defaultValue) {
        String strDecryptValue;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (floatOrNull = StringsKt.toFloatOrNull(strDecryptValue)) == null) ? defaultValue : floatOrNull.floatValue();
    }

    public final int getInt(String key, int defaultValue) {
        String strDecryptValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (intOrNull = StringsKt.toIntOrNull(strDecryptValue)) == null) ? defaultValue : intOrNull.intValue();
    }

    public final long getLong(String key, long defaultValue) {
        String strDecryptValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (longOrNull = StringsKt.toLongOrNull(strDecryptValue)) == null) ? defaultValue : longOrNull.longValue();
    }

    public final String getString(String key, String defaultValue) {
        String strDecryptValue;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null) ? defaultValue : strDecryptValue;
    }

    public final Set<String> getStringSet(String key, Set<String> defaultValue) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(key, "key");
        Set<String> set = null;
        String string = this.prefs.getString(encryptKey(key), null);
        if (string != null) {
            String strDecryptValue = decryptValue(string);
            if (strDecryptValue != null && (listSplit$default = StringsKt.split$default(strDecryptValue, new String[]{"\u0000"}, false, 0, 6, (Object) null)) != null) {
                set = CollectionsKt.toSet(listSplit$default);
            }
            if (set != null) {
                return set;
            }
        }
        return defaultValue;
    }

    public final void putBoolean(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putFloat(String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putInt(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putLong(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value == null) {
            SharedPreferences.Editor editorEdit = this.prefs.edit();
            editorEdit.remove(encryptKey(key));
            editorEdit.apply();
        } else {
            SharedPreferences.Editor editorEdit2 = this.prefs.edit();
            editorEdit2.putString(encryptKey(key), encryptValue(value));
            editorEdit2.apply();
        }
    }

    public final void putStringSet(String key, Set<String> values) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (values == null) {
            SharedPreferences.Editor editorEdit = this.prefs.edit();
            editorEdit.remove(encryptKey(key));
            editorEdit.apply();
        } else {
            SharedPreferences.Editor editorEdit2 = this.prefs.edit();
            editorEdit2.putString(encryptKey(key), encryptValue(CollectionsKt.joinToString$default(values, "\u0000", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
            editorEdit2.apply();
        }
    }

    public final void remove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(encryptKey(key));
        editorEdit.apply();
    }
}
