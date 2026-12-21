package com.disney.id.android.localdata;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.crypto.BasicCrypto;
import com.disney.id.android.crypto.Crypto;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import java.io.UnsupportedEncodingException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 @2\u00020\u0001:\u0002@AB\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\t\u0010\u000fJ!\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d2\u0006\u0010\u0017\u001a\u00020\u00072\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020)2\u0006\u0010\u0017\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0002032\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b6\u00105R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00107R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00108R\"\u0010:\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, d2 = {"Lcom/disney/id/android/localdata/EncryptedSharedPreferences;", "Landroid/content/SharedPreferences;", "wrappedPrefs", "Lcom/disney/id/android/crypto/Crypto;", "crypto", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/id/android/crypto/Crypto;)V", "", "value", "encrypt", "(Ljava/lang/String;)Ljava/lang/String;", "", "type", "", "plainBytes", "(B[B)Ljava/lang/String;", "Any", "cipher", "decrypt", "(Ljava/lang/String;)Ljava/lang/Object;", "", "getAll", "()Ljava/util/Map;", "key", "defValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "defValues", "", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;F)F", "", "getBoolean", "(Ljava/lang/String;Z)Z", "contains", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences$Editor;", "edit", "()Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "listener", "", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "Landroid/content/SharedPreferences;", "Lcom/disney/id/android/crypto/Crypto;", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Companion", "EncryptedEditor", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class EncryptedSharedPreferences implements SharedPreferences {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = EncryptedSharedPreferences.class.getSimpleName();
    private final Crypto crypto;

    @Inject
    public Logger logger;
    private final SharedPreferences wrappedPrefs;

    public EncryptedSharedPreferences(SharedPreferences sharedPreferences, Crypto crypto) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "wrappedPrefs");
        this.wrappedPrefs = sharedPreferences;
        this.crypto = crypto;
        OneIDDagger.getComponent().inject(this);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J%\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \b*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/localdata/EncryptedSharedPreferences$Companion;", "", "()V", "STORAGE_VERSION_CURRENT", "", "STORAGE_VERSION_KEY", "", "TAG", "kotlin.jvm.PlatformType", "TYPE_BOOL", "", "TYPE_FLOAT", "TYPE_INT", "TYPE_LONG", "TYPE_STRING", "getSharedPreferences", "Landroid/content/SharedPreferences;", "context", "Landroid/content/Context;", "name", "upgradeStorage", "", "unencryptedName", "esp", "upgradeStorage$OneID_release", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SharedPreferences getSharedPreferences(Context context, String name) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (name == null) {
                throw new IllegalArgumentException("Shared preferences name cannot be null.");
            }
            BasicCrypto basicCrypto = new BasicCrypto(context, name);
            boolean zIsAvailable = basicCrypto.isAvailable();
            if (!zIsAvailable) {
                if (zIsAvailable) {
                    throw new NoWhenBranchMatchedException();
                }
                basicCrypto = null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(name + "_enc", 0);
            Intrinsics.checkNotNull(sharedPreferences);
            EncryptedSharedPreferences encryptedSharedPreferences = new EncryptedSharedPreferences(sharedPreferences, basicCrypto);
            upgradeStorage$OneID_release(context, name, encryptedSharedPreferences);
            return encryptedSharedPreferences;
        }

        public final void upgradeStorage$OneID_release(Context context, String unencryptedName, SharedPreferences esp) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(unencryptedName, "unencryptedName");
            Intrinsics.checkNotNullParameter(esp, "esp");
            SharedPreferences sharedPreferences = context.getSharedPreferences(unencryptedName, 0);
            Map<String, ?> all = sharedPreferences.getAll();
            Intrinsics.checkNotNull(all);
            if (!all.isEmpty()) {
                SharedPreferences.Editor editorEdit = esp.edit();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        editorEdit.putString(key, (String) value);
                    } else if (value instanceof Set) {
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                        editorEdit.putStringSet(key, (Set) value);
                    } else if (value instanceof Integer) {
                        editorEdit.putInt(key, ((Number) value).intValue());
                    } else if (value instanceof Boolean) {
                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Long) {
                        editorEdit.putLong(key, ((Number) value).longValue());
                    } else if (value instanceof Float) {
                        editorEdit.putFloat(key, ((Number) value).floatValue());
                    }
                }
                editorEdit.putInt("version", 1);
                editorEdit.apply();
                sharedPreferences.edit().clear().apply();
                return;
            }
            if (esp.contains("version")) {
                return;
            }
            SharedPreferences.Editor editorEdit2 = esp.edit();
            editorEdit2.putInt("version", 1);
            editorEdit2.apply();
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        Map<String, ?> all = this.wrappedPrefs.getAll();
        HashMap map = new HashMap();
        if (all != null && !all.isEmpty()) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    Object objDecrypt = decrypt((String) value);
                    if (objDecrypt != null) {
                        Intrinsics.checkNotNull(key);
                        map.put(key, objDecrypt);
                    } else {
                        Logger logger$OneID_release = getLogger$OneID_release();
                        String str = TAG;
                        Intrinsics.checkNotNullExpressionValue(str, "TAG");
                        Logger.DefaultImpls.wtf$default(logger$OneID_release, str, "Impossible to decrypt value: " + value, null, 4, null);
                    }
                } else {
                    Logger logger$OneID_release2 = getLogger$OneID_release();
                    String str2 = TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                    Logger.DefaultImpls.wtf$default(logger$OneID_release2, str2, "Non-string entry found for key: " + key, null, 4, null);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public String getString(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) decrypt(this.wrappedPrefs.getString(key, null));
        return str == null ? defValue : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String key, Set<String> defValues) {
        Intrinsics.checkNotNullParameter(key, "key");
        Set<String> stringSet = this.wrappedPrefs.getStringSet(key, null);
        if (stringSet != null) {
            defValues = new HashSet<>(stringSet.size());
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                Object objDecrypt = decrypt(it.next());
                Intrinsics.checkNotNull(objDecrypt, "null cannot be cast to non-null type kotlin.String");
                defValues.add((String) objDecrypt);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) decrypt(this.wrappedPrefs.getString(key, null));
        return num != null ? num.intValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = (Long) decrypt(this.wrappedPrefs.getString(key, null));
        return l != null ? l.longValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Float f = (Float) decrypt(this.wrappedPrefs.getString(key, null));
        return f != null ? f.floatValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = (Boolean) decrypt(this.wrappedPrefs.getString(key, null));
        return bool != null ? bool.booleanValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.wrappedPrefs.contains(key);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new EncryptedEditor();
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.wrappedPrefs.registerOnSharedPreferenceChangeListener(listener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.wrappedPrefs.unregisterOnSharedPreferenceChangeListener(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String encrypt(String value) {
        byte[] bArr = null;
        if (value != null) {
            try {
                Charset charsetForName = Charset.forName("UTF8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = value.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                bArr = bytes;
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return encrypt((byte) 0, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String encrypt(byte type, byte[] plainBytes) {
        byte[] bArrEncrypt;
        if (plainBytes == null) {
            return null;
        }
        byte[] bArr = new byte[plainBytes.length + 1];
        bArr[0] = type;
        System.arraycopy(plainBytes, 0, bArr, 1, plainBytes.length);
        Crypto crypto = this.crypto;
        if (crypto != null) {
            try {
                bArrEncrypt = crypto.encrypt(bArr);
            } catch (GeneralSecurityException e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger$OneID_release.e(str, "CryptoProvider error during encryption", e);
                bArrEncrypt = null;
            }
            if (bArrEncrypt != null) {
                return Base64.encodeToString(bArrEncrypt, 0);
            }
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }

    private final <Any> Any decrypt(String cipher) {
        byte[] bArrDecode;
        if (cipher != null) {
            try {
                Charset charsetForName = Charset.forName("UTF8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = cipher.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                bArrDecode = Base64.decode(bytes, 0);
            } catch (UnsupportedEncodingException unused) {
                bArrDecode = null;
            } catch (IllegalArgumentException e) {
                Logger logger$OneID_release = getLogger$OneID_release();
                String str = TAG;
                Intrinsics.checkNotNullExpressionValue(str, "TAG");
                logger$OneID_release.e(str, "Failed to decode bytes", e);
                bArrDecode = null;
            }
        } else {
            bArrDecode = null;
        }
        Crypto crypto = this.crypto;
        if (crypto != null && bArrDecode != null) {
            try {
                bArrDecode = crypto.decrypt(bArrDecode);
            } catch (GeneralSecurityException e2) {
                Logger logger$OneID_release2 = getLogger$OneID_release();
                String str2 = TAG;
                Intrinsics.checkNotNullExpressionValue(str2, "TAG");
                logger$OneID_release2.e(str2, "CryptoProvider error during decryption", e2);
                bArrDecode = null;
            }
        }
        if (bArrDecode == null) {
            return null;
        }
        byte b = bArrDecode[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 1, bArrDecode.length);
        if (b == 1) {
            try {
                return (Any) Integer.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getInt());
            } catch (BufferUnderflowException e3) {
                Logger logger$OneID_release3 = getLogger$OneID_release();
                String str3 = TAG;
                Intrinsics.checkNotNullExpressionValue(str3, "TAG");
                logger$OneID_release3.e(str3, "Failed to get int value", e3);
                return null;
            }
        }
        if (b == 2) {
            try {
                return (Any) Long.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getLong());
            } catch (BufferUnderflowException e4) {
                Logger logger$OneID_release4 = getLogger$OneID_release();
                String str4 = TAG;
                Intrinsics.checkNotNullExpressionValue(str4, "TAG");
                logger$OneID_release4.e(str4, "Failed to get long value", e4);
                return null;
            }
        }
        if (b == 3) {
            try {
                return (Any) Float.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getFloat());
            } catch (BufferUnderflowException e5) {
                Logger logger$OneID_release5 = getLogger$OneID_release();
                String str5 = TAG;
                Intrinsics.checkNotNullExpressionValue(str5, "TAG");
                logger$OneID_release5.e(str5, "Failed to get float value", e5);
                return null;
            }
        }
        if (b == 4) {
            return (Any) Boolean.valueOf(bArrCopyOfRange[0] == 1);
        }
        if (b == 0) {
            try {
                Intrinsics.checkNotNull(bArrCopyOfRange);
                Charset charsetForName2 = Charset.forName("UTF8");
                Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
                return (Any) new String(bArrCopyOfRange, charsetForName2);
            } catch (UnsupportedEncodingException e6) {
                Logger logger$OneID_release6 = getLogger$OneID_release();
                String str6 = TAG;
                Intrinsics.checkNotNullExpressionValue(str6, "TAG");
                logger$OneID_release6.wtf(str6, "Failed to convert bytes", e6);
                return null;
            }
        }
        Logger logger$OneID_release7 = getLogger$OneID_release();
        String str7 = TAG;
        Intrinsics.checkNotNullExpressionValue(str7, "TAG");
        Logger.DefaultImpls.e$default(logger$OneID_release7, str7, "Decryption returned data of an unknown type. " + Byte.toString(b), null, 4, null);
        return null;
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007\b\u0001¢\u0006\u0002\u0010\u0002J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0001H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0016J\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J \u0010\u0014\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/localdata/EncryptedSharedPreferences$EncryptedEditor;", "Landroid/content/SharedPreferences$Editor;", "(Lcom/disney/id/android/localdata/EncryptedSharedPreferences;)V", "editor", "apply", "", "clear", "commit", "", "putBoolean", "key", "", "value", "putFloat", "", "putInt", "", "putLong", "", "putString", "putStringSet", "values", "", "remove", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class EncryptedEditor implements SharedPreferences.Editor {
        private final SharedPreferences.Editor editor;

        @SuppressLint({"CommitPrefEdits"})
        public EncryptedEditor() {
            SharedPreferences.Editor editorEdit = EncryptedSharedPreferences.this.wrappedPrefs.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            this.editor = editorEdit;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, EncryptedSharedPreferences.this.encrypt(value));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String key, Set<String> values) {
            HashSet hashSet;
            Intrinsics.checkNotNullParameter(key, "key");
            if (values != null) {
                hashSet = new HashSet(values.size());
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(String.valueOf(EncryptedSharedPreferences.this.encrypt(it.next())));
                }
            } else {
                hashSet = null;
            }
            this.editor.putStringSet(key, hashSet);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String key, int value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, EncryptedSharedPreferences.this.encrypt((byte) 1, ByteBuffer.allocate(4).putInt(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String key, long value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, EncryptedSharedPreferences.this.encrypt((byte) 2, ByteBuffer.allocate(8).putLong(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String key, float value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, EncryptedSharedPreferences.this.encrypt((byte) 3, ByteBuffer.allocate(4).putFloat(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, EncryptedSharedPreferences.this.encrypt((byte) 4, new byte[]{value ? (byte) 1 : (byte) 0}));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.remove(key);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.editor.apply();
        }
    }
}
