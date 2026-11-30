package com.disney.id.android.storage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vb0.k;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\b\u0005\b\u0001\u0018\u0000 R2\u00020\u0001:\u0001RB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0019\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001aJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020&2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020+¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010#\u001a\u00020+¢\u0006\u0004\b.\u0010/J\u001d\u00101\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u000200¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010#\u001a\u000200¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u000205¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0002052\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010#\u001a\u000205¢\u0006\u0004\b8\u00109J%\u0010<\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00042\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J-\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010:2\u0006\u0010\u0018\u001a\u00020\u00042\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010:¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0011¢\u0006\u0004\bB\u0010\u0013J\u0015\u0010C\u001a\u0002052\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010G\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010H\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001f\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010N8F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/id/android/storage/TinkEncryptedStorage;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, C4Constants.LogDomain.DEFAULT, "prefsName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Lkotlin/Pair;", "Lvb0/e;", "Lvb0/a;", "initializeCrypto", "()Lkotlin/Pair;", "createDaeadKeyset", "()Lvb0/e;", "createAeadKeyset", "()Lvb0/a;", C4Constants.LogDomain.DEFAULT, "resetTinkKeyMaterial", "()V", "migrateLegacyData", "Landroid/content/SharedPreferences;", "getLegacyPrefs", "()Landroid/content/SharedPreferences;", "key", "encryptKey", "(Ljava/lang/String;)Ljava/lang/String;", "encryptedKey", "decryptKey", "value", "encryptValue", "encryptedBase64", "decryptValue", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "defaultValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "putInt", "(Ljava/lang/String;I)V", "getInt", "(Ljava/lang/String;I)I", C4Constants.LogDomain.DEFAULT, "putLong", "(Ljava/lang/String;J)V", "getLong", "(Ljava/lang/String;J)J", C4Constants.LogDomain.DEFAULT, "putFloat", "(Ljava/lang/String;F)V", "getFloat", "(Ljava/lang/String;F)F", C4Constants.LogDomain.DEFAULT, "putBoolean", "(Ljava/lang/String;Z)V", "getBoolean", "(Ljava/lang/String;Z)Z", C4Constants.LogDomain.DEFAULT, "values", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "remove", "(Ljava/lang/String;)V", "clear", "contains", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "Ljava/lang/String;", "tinkPrefsName", "prefs", "Landroid/content/SharedPreferences;", "daead", "Lvb0/e;", "aead", "Lvb0/a;", C4Constants.LogDomain.DEFAULT, "getAll", "()Ljava/util/Map;", "all", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nTinkEncryptedStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TinkEncryptedStorage.kt\ncom/disney/id/android/storage/TinkEncryptedStorage\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n45#2,8:269\n45#2,8:297\n40#2,13:305\n40#2,13:318\n40#2,13:332\n40#2,13:345\n40#2,13:358\n40#2,13:371\n40#2,13:384\n40#2,13:397\n40#2,13:410\n40#2,13:423\n488#3,7:277\n561#3:436\n546#3,6:437\n216#4:284\n217#4:296\n136#4,9:443\n216#4:452\n217#4:454\n145#4:455\n808#5,11:285\n1#6:331\n1#6:453\n*S KotlinDebug\n*F\n+ 1 TinkEncryptedStorage.kt\ncom/disney/id/android/storage/TinkEncryptedStorage\n*L\n114#1:269,8\n145#1:297,8\n166#1:305,13\n169#1:318,13\n175#1:332,13\n185#1:345,13\n195#1:358,13\n205#1:371,13\n212#1:384,13\n215#1:397,13\n223#1:410,13\n227#1:423,13\n131#1:277,7\n237#1:436\n237#1:437,6\n134#1:284\n134#1:296\n238#1:443,9\n238#1:452\n238#1:454\n238#1:455\n141#1:285,11\n238#1:453\n*E\n"})
public final class TinkEncryptedStorage {

    @NotNull
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";

    @NotNull
    private static final String MASTER_KEY_ALIAS = "master_key";

    @NotNull
    private static final String MASTER_KEY_URI = "android-keystore://master_key";
    private static final int MAX_CRYPTO_INIT_ATTEMPTS = 2;

    @NotNull
    private static final String RESERVED_KEY_KEYSET = "__androidx_security_crypto_encrypted_prefs_key_keyset__";

    @NotNull
    private static final String RESERVED_VALUE_KEYSET = "__androidx_security_crypto_encrypted_prefs_value_keyset__";

    @NotNull
    private static final String TAG = "TinkEncryptedStorage";

    @NotNull
    private static final String TINK_KEYSET_PREFS = "tink_keyset";

    @NotNull
    private static final String TINK_PREFS_SUFFIX = "_tink";

    @NotNull
    private final vb0.a aead;

    @NotNull
    private final Context context;

    @NotNull
    private final vb0.e daead;

    @NotNull
    private final SharedPreferences prefs;

    @NotNull
    private final String prefsName;

    @NotNull
    private final String tinkPrefsName;
    public static final int $stable = 8;

    static {
        wb0.a.c();
        ac0.f.b();
    }

    public TinkEncryptedStorage(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(str, "prefsName");
        this.context = context;
        this.prefsName = str;
        String str2 = str + TINK_PREFS_SUFFIX;
        this.tinkPrefsName = str2;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str2, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        Pair<vb0.e, vb0.a> pairInitializeCrypto = initializeCrypto();
        this.daead = (vb0.e) pairInitializeCrypto.getFirst();
        this.aead = (vb0.a) pairInitializeCrypto.getSecond();
        migrateLegacyData();
    }

    private final vb0.a createAeadKeyset() {
        Object objT = new cc0.a.b().o(this.context, "tink_keyset_value", this.tinkPrefsName).l(wb0.c.b).n(MASTER_KEY_URI).f().e().t(vb0.a.class);
        Intrinsics.checkNotNullExpressionValue(objT, "getPrimitive(...)");
        return (vb0.a) objT;
    }

    private final vb0.e createDaeadKeyset() {
        Object objT = new cc0.a.b().o(this.context, "tink_keyset_key", this.tinkPrefsName).m(k.a("AES256_SIV")).n(MASTER_KEY_URI).f().e().t(vb0.e.class);
        Intrinsics.checkNotNullExpressionValue(objT, "getPrimitive(...)");
        return (vb0.e) objT;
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
        vb0.e eVar = this.daead;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = key.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(eVar.b(bytes, (byte[]) null), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final String encryptValue(String value) {
        vb0.a aVar = this.aead;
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

    private final Pair<vb0.e, vb0.a> initializeCrypto() {
        for (int i = 0; i < 2; i++) {
            try {
                return new Pair<>(createDaeadKeyset(), createAeadKeyset());
            } catch (IOException e) {
                Stumper.INSTANCE.e(TAG, "initializeCrypto: unreadable Tink keyset (attempt " + (i + 1) + ")", LogCategory.SECURE, e);
            } catch (GeneralSecurityException e2) {
                Stumper.INSTANCE.e(TAG, "initializeCrypto: unusable Tink key material (attempt " + (i + 1) + ")", LogCategory.SECURE, e2);
            }
        }
        resetTinkKeyMaterial();
        return new Pair<>(createDaeadKeyset(), createAeadKeyset());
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

    private final void resetTinkKeyMaterial() {
        Object obj;
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.clear();
        editorEdit.commit();
        try {
            Result.Companion companion = Result.Companion;
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(MASTER_KEY_ALIAS)) {
                keyStore.deleteEntry(MASTER_KEY_ALIAS);
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            Stumper.INSTANCE.e(TAG, "resetTinkKeyMaterial: failed to delete keystore master key", LogCategory.SECURE, th2);
        }
    }

    public final void clear() {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public final boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.prefs.contains(encryptKey(key));
    }

    @NotNull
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

    public final boolean getBoolean(@NotNull String key, boolean defaultValue) {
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

    public final float getFloat(@NotNull String key, float defaultValue) {
        String strDecryptValue;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (floatOrNull = StringsKt.toFloatOrNull(strDecryptValue)) == null) ? defaultValue : floatOrNull.floatValue();
    }

    public final int getInt(@NotNull String key, int defaultValue) {
        String strDecryptValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (intOrNull = StringsKt.toIntOrNull(strDecryptValue)) == null) ? defaultValue : intOrNull.intValue();
    }

    public final long getLong(@NotNull String key, long defaultValue) {
        String strDecryptValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null || (longOrNull = StringsKt.toLongOrNull(strDecryptValue)) == null) ? defaultValue : longOrNull.longValue();
    }

    @Nullable
    public final String getString(@NotNull String key, @Nullable String defaultValue) {
        String strDecryptValue;
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.prefs.getString(encryptKey(key), null);
        return (string == null || (strDecryptValue = decryptValue(string)) == null) ? defaultValue : strDecryptValue;
    }

    @Nullable
    public final Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defaultValue) {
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

    public final void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putFloat(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putLong(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putString(encryptKey(key), encryptValue(String.valueOf(value)));
        editorEdit.apply();
    }

    public final void putString(@NotNull String key, @Nullable String value) {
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

    public final void putStringSet(@NotNull String key, @Nullable Set<String> values) {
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

    public final void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.remove(encryptKey(key));
        editorEdit.apply();
    }
}
