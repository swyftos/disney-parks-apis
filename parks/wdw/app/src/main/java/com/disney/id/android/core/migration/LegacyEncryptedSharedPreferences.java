package com.disney.id.android.core.migration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.crypto.BasicCrypto;
import com.disney.id.android.core.migration.crypto.Crypto;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.tracker.OneIDTrackerEvent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0001\u0018\u0000 12\u00020\u0001:\u000212B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\r\u001a\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000eH\u0016J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016J(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u001eH\u0016J\u0011\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u000fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0014\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u000fH\u0002J\u001c\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0002J\u001f\u0010-\u001a\u0004\u0018\u0001H.\"\u0004\b\u0000\u0010.2\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u00063"}, d2 = {"Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences;", "Landroid/content/SharedPreferences;", "wrappedPrefs", "crypto", "Lcom/disney/id/android/core/migration/crypto/Crypto;", "<init>", "(Landroid/content/SharedPreferences;Lcom/disney/id/android/core/migration/crypto/Crypto;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "getAll", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getString", "key", "defValue", "getStringSet", C4Constants.LogDomain.DEFAULT, "defValues", C4Constants.LogDomain.DEFAULT, "getInt", C4Constants.LogDomain.DEFAULT, "getLong", C4Constants.LogDomain.DEFAULT, "getFloat", C4Constants.LogDomain.DEFAULT, "getBoolean", C4Constants.LogDomain.DEFAULT, "contains", "edit", "Landroid/content/SharedPreferences$Editor;", "registerOnSharedPreferenceChangeListener", C4Constants.LogDomain.DEFAULT, "listener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "unregisterOnSharedPreferenceChangeListener", "encrypt", "value", "type", C4Constants.LogDomain.DEFAULT, "plainBytes", C4Constants.LogDomain.DEFAULT, "decrypt", "Any", "cipher", "(Ljava/lang/String;)Ljava/lang/Object;", "Companion", "EncryptedEditor", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LegacyEncryptedSharedPreferences implements SharedPreferences {
    private static final int STORAGE_VERSION_CURRENT = 1;

    @NotNull
    private static final String STORAGE_VERSION_KEY = "version";
    private static final byte TYPE_BOOL = 4;
    private static final byte TYPE_FLOAT = 3;
    private static final byte TYPE_INT = 1;
    private static final byte TYPE_LONG = 2;
    private static final byte TYPE_STRING = 0;

    @Nullable
    private final Crypto crypto;

    @Inject
    public Stumper stumper;

    @NotNull
    private final SharedPreferences wrappedPrefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String TAG = "LegacyEncryptedSharedPreferences";

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "STORAGE_VERSION_KEY", "STORAGE_VERSION_CURRENT", C4Constants.LogDomain.DEFAULT, "TYPE_STRING", C4Constants.LogDomain.DEFAULT, "TYPE_INT", "TYPE_LONG", "TYPE_FLOAT", "TYPE_BOOL", "getSharedPreferences", "Landroid/content/SharedPreferences;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "name", "upgradeStorage", C4Constants.LogDomain.DEFAULT, "unencryptedName", "esp", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void upgradeStorage(Context context, String unencryptedName, SharedPreferences esp) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(unencryptedName, 0);
            Map<String, ?> all = sharedPreferences.getAll();
            Intrinsics.checkNotNull(all);
            if (all.isEmpty()) {
                if (esp.contains("version")) {
                    return;
                }
                SharedPreferences.Editor editorEdit = esp.edit();
                editorEdit.putInt("version", 1);
                editorEdit.apply();
                return;
            }
            SharedPreferences.Editor editorEdit2 = esp.edit();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    editorEdit2.putString(key, (String) value);
                } else if (value instanceof Set) {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    editorEdit2.putStringSet(key, (Set) value);
                } else if (value instanceof Integer) {
                    editorEdit2.putInt(key, ((Number) value).intValue());
                } else if (value instanceof Boolean) {
                    editorEdit2.putBoolean(key, ((Boolean) value).booleanValue());
                } else if (value instanceof Long) {
                    editorEdit2.putLong(key, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    editorEdit2.putFloat(key, ((Number) value).floatValue());
                }
            }
            editorEdit2.putInt("version", 1);
            editorEdit2.apply();
            sharedPreferences.edit().clear().apply();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final SharedPreferences getSharedPreferences(@NotNull Context context, @NotNull String name) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(name, "name");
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
            LegacyEncryptedSharedPreferences legacyEncryptedSharedPreferences = new LegacyEncryptedSharedPreferences(sharedPreferences, basicCrypto);
            upgradeStorage(context, name, legacyEncryptedSharedPreferences);
            return legacyEncryptedSharedPreferences;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J \u0010\t\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\u0015\u001a\u00020\u0001H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences$EncryptedEditor;", "Landroid/content/SharedPreferences$Editor;", "<init>", "(Lcom/disney/id/android/core/migration/LegacyEncryptedSharedPreferences;)V", "editor", "putString", "key", C4Constants.LogDomain.DEFAULT, "value", "putStringSet", "values", C4Constants.LogDomain.DEFAULT, "putInt", C4Constants.LogDomain.DEFAULT, "putLong", C4Constants.LogDomain.DEFAULT, "putFloat", C4Constants.LogDomain.DEFAULT, "putBoolean", C4Constants.LogDomain.DEFAULT, "remove", "clear", "commit", "apply", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class EncryptedEditor implements SharedPreferences.Editor {

        @NotNull
        private final SharedPreferences.Editor editor;

        @SuppressLint({"CommitPrefEdits"})
        public EncryptedEditor() {
            SharedPreferences.Editor editorEdit = LegacyEncryptedSharedPreferences.this.wrappedPrefs.edit();
            Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
            this.editor = editorEdit;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.editor.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor clear() {
            this.editor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.editor.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putBoolean(@NotNull String key, boolean value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, LegacyEncryptedSharedPreferences.this.encrypt(LegacyEncryptedSharedPreferences.TYPE_BOOL, new byte[]{value ? (byte) 1 : (byte) 0}));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putFloat(@NotNull String key, float value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, LegacyEncryptedSharedPreferences.this.encrypt(LegacyEncryptedSharedPreferences.TYPE_FLOAT, ByteBuffer.allocate(4).putFloat(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putInt(@NotNull String key, int value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, LegacyEncryptedSharedPreferences.this.encrypt(LegacyEncryptedSharedPreferences.TYPE_INT, ByteBuffer.allocate(4).putInt(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putLong(@NotNull String key, long value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, LegacyEncryptedSharedPreferences.this.encrypt(LegacyEncryptedSharedPreferences.TYPE_LONG, ByteBuffer.allocate(8).putLong(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putString(@NotNull String key, @Nullable String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.putString(key, LegacyEncryptedSharedPreferences.this.encrypt(value));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor putStringSet(@NotNull String key, @Nullable Set<String> values) {
            HashSet hashSet;
            Intrinsics.checkNotNullParameter(key, "key");
            if (values != null) {
                hashSet = new HashSet(values.size());
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(String.valueOf(LegacyEncryptedSharedPreferences.this.encrypt(it.next())));
                }
            } else {
                hashSet = null;
            }
            this.editor.putStringSet(key, hashSet);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NotNull
        public SharedPreferences.Editor remove(@NotNull String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.editor.remove(key);
            return this;
        }
    }

    public LegacyEncryptedSharedPreferences(@NotNull SharedPreferences sharedPreferences, @Nullable Crypto crypto) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "wrappedPrefs");
        this.wrappedPrefs = sharedPreferences;
        this.crypto = crypto;
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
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
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to decode bytes", null, e, 4, null);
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
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "CryptoProvider error during decryption", null, e2, 4, null);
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
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to get int value", null, e3, 4, null);
                return null;
            }
        }
        if (b == 2) {
            try {
                return (Any) Long.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getLong());
            } catch (BufferUnderflowException e4) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to get long value", null, e4, 4, null);
                return null;
            }
        }
        if (b == 3) {
            try {
                return (Any) Float.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getFloat());
            } catch (BufferUnderflowException e5) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to get float value", null, e5, 4, null);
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
                Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Failed to convert bytes", null, e6, 4, null);
                return null;
            }
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Decryption returned data of an unknown type. " + ((int) b), null, null, 12, null);
        return null;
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

    @Override // android.content.SharedPreferences
    public boolean contains(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.wrappedPrefs.contains(key);
    }

    @Override // android.content.SharedPreferences
    @NotNull
    public SharedPreferences.Editor edit() {
        return new EncryptedEditor();
    }

    @Override // android.content.SharedPreferences
    @NotNull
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
                        map.put(key, objDecrypt);
                    } else {
                        Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Impossible to decrypt value: " + value, null, null, 12, null);
                    }
                } else {
                    Stumper.w$default(getStumper$IdentitySDK_release(), TAG, "Non-string entry found for key: " + key, null, null, 12, null);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean bool = (Boolean) decrypt(this.wrappedPrefs.getString(key, null));
        return bool != null ? bool.booleanValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(@NotNull String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Float f = (Float) decrypt(this.wrappedPrefs.getString(key, null));
        return f != null ? f.floatValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public int getInt(@NotNull String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Integer num = (Integer) decrypt(this.wrappedPrefs.getString(key, null));
        return num != null ? num.intValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(@NotNull String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l = (Long) decrypt(this.wrappedPrefs.getString(key, null));
        return l != null ? l.longValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    @Nullable
    public String getString(@NotNull String key, @Nullable String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = (String) decrypt(this.wrappedPrefs.getString(key, null));
        return str == null ? defValue : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    @Override // android.content.SharedPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValues) {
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

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.wrappedPrefs.registerOnSharedPreferenceChangeListener(listener);
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(@NotNull SharedPreferences.OnSharedPreferenceChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.wrappedPrefs.unregisterOnSharedPreferenceChangeListener(listener);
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
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "CryptoProvider error during encryption", null, e, 4, null);
                bArrEncrypt = null;
            }
            if (bArrEncrypt != null) {
                return Base64.encodeToString(bArrEncrypt, 0);
            }
            return null;
        }
        return Base64.encodeToString(bArr, 0);
    }
}
