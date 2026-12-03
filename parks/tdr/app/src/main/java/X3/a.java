package X3;

import V3.C0717d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u00028:B\u001b\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\u0007\u0012\u0002\b\u00030\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u00072\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0018\u0010-\u001a\u00020*2\u0006\u0010\u0018\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u0002042\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b7\u00106R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010C\u001a\u00020<8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006D"}, d2 = {"LX3/a;", "Landroid/content/SharedPreferences;", "wrappedPrefs", "LU3/d;", "crypto", "<init>", "(Landroid/content/SharedPreferences;LU3/d;)V", "", "value", "f", "(Ljava/lang/String;)Ljava/lang/String;", "", "type", "", "plainBytes", "e", "(B[B)Ljava/lang/String;", "Any", "cipher", "d", "(Ljava/lang/String;)Ljava/lang/Object;", "", "getAll", "()Ljava/util/Map;", "key", "defValue", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "defValues", "", "getStringSet", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "", "getInt", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;F)F", "", "getBoolean", "(Ljava/lang/String;Z)Z", "contains", "(Ljava/lang/String;)Z", "Landroid/content/SharedPreferences$Editor;", "edit", "()Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "listener", "Lza/G;", "registerOnSharedPreferenceChangeListener", "(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V", "unregisterOnSharedPreferenceChangeListener", "a", "Landroid/content/SharedPreferences;", "b", "LU3/d;", "LY3/a;", "c", "LY3/a;", "g", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class a implements SharedPreferences {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5149e = a.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SharedPreferences wrappedPrefs;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final U3.d crypto;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: X3.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"LX3/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "name", "Landroid/content/SharedPreferences;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;", "unencryptedName", "esp", "Lza/G;", "b", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/SharedPreferences;)V", "", "STORAGE_VERSION_CURRENT", "I", "STORAGE_VERSION_KEY", "Ljava/lang/String;", "kotlin.jvm.PlatformType", "TAG", "", "TYPE_BOOL", "B", "TYPE_FLOAT", "TYPE_INT", "TYPE_LONG", "TYPE_STRING", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final SharedPreferences a(Context context, String name) throws NoWhenBranchMatchedException {
            t.f(context, "context");
            if (name == null) {
                throw new IllegalArgumentException("Shared preferences name cannot be null.");
            }
            U3.b bVar = new U3.b(context, name);
            boolean zD = bVar.d();
            if (!zD) {
                if (zD) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar = null;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(name + "_enc", 0);
            t.e(sharedPreferences, "wrappedPrefs");
            a aVar = new a(sharedPreferences, bVar);
            b(context, name, aVar);
            return aVar;
        }

        public final void b(Context context, String unencryptedName, SharedPreferences esp) {
            t.f(context, "context");
            t.f(unencryptedName, "unencryptedName");
            t.f(esp, "esp");
            SharedPreferences sharedPreferences = context.getSharedPreferences(unencryptedName, 0);
            Map<String, ?> all = sharedPreferences.getAll();
            t.e(all, "plainPrefs");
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
                    t.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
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

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: EncryptedSharedPreferences.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\t\b\u0001¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"LX3/a$b;", "Landroid/content/SharedPreferences$Editor;", "<init>", "(LX3/a;)V", "", "key", "value", "putString", "(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "", "values", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;", "", "putInt", "(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;", "", "putLong", "(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;", "", "putFloat", "(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;", "", "putBoolean", "(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;", "remove", "(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;", "clear", "()Landroid/content/SharedPreferences$Editor;", "commit", "()Z", "Lza/G;", "apply", "()V", "a", "Landroid/content/SharedPreferences$Editor;", "editor", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class b implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final SharedPreferences.Editor editor;

        @SuppressLint({"CommitPrefEdits"})
        public b() {
            SharedPreferences.Editor editorEdit = a.this.wrappedPrefs.edit();
            t.e(editorEdit, "this@EncryptedSharedPref…ences.wrappedPrefs.edit()");
            this.editor = editorEdit;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.editor.apply();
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
        public SharedPreferences.Editor putBoolean(String key, boolean value) {
            t.f(key, "key");
            this.editor.putString(key, a.this.e((byte) 4, new byte[]{value ? (byte) 1 : (byte) 0}));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String key, float value) {
            t.f(key, "key");
            this.editor.putString(key, a.this.e((byte) 3, ByteBuffer.allocate(4).putFloat(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String key, int value) {
            t.f(key, "key");
            this.editor.putString(key, a.this.e((byte) 1, ByteBuffer.allocate(4).putInt(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String key, long value) {
            t.f(key, "key");
            this.editor.putString(key, a.this.e((byte) 2, ByteBuffer.allocate(8).putLong(value).array()));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String key, String value) {
            t.f(key, "key");
            this.editor.putString(key, a.this.f(value));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String key, Set<String> values) {
            HashSet hashSet;
            t.f(key, "key");
            if (values != null) {
                hashSet = new HashSet(values.size());
                Iterator<String> it = values.iterator();
                while (it.hasNext()) {
                    hashSet.add(String.valueOf(a.this.f(it.next())));
                }
            } else {
                hashSet = null;
            }
            this.editor.putStringSet(key, hashSet);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String key) {
            t.f(key, "key");
            this.editor.remove(key);
            return this;
        }
    }

    public a(SharedPreferences sharedPreferences, U3.d dVar) {
        t.f(sharedPreferences, "wrappedPrefs");
        this.wrappedPrefs = sharedPreferences;
        this.crypto = dVar;
        C0717d.a().f(this);
    }

    private final <Any> Any d(String cipher) {
        byte[] bArrDecode;
        if (cipher != null) {
            try {
                Charset charsetForName = Charset.forName("UTF8");
                t.e(charsetForName, "forName(charsetName)");
                byte[] bytes = cipher.getBytes(charsetForName);
                t.e(bytes, "this as java.lang.String).getBytes(charset)");
                bArrDecode = Base64.decode(bytes, 0);
            } catch (UnsupportedEncodingException unused) {
                bArrDecode = null;
            } catch (IllegalArgumentException e5) {
                Y3.a aVarG = g();
                String str = f5149e;
                t.e(str, "TAG");
                aVarG.c(str, "Failed to decode bytes", e5);
                bArrDecode = null;
            }
        } else {
            bArrDecode = null;
        }
        U3.d dVar = this.crypto;
        if (dVar != null && bArrDecode != null) {
            try {
                bArrDecode = dVar.b(bArrDecode);
            } catch (GeneralSecurityException e6) {
                Y3.a aVarG2 = g();
                String str2 = f5149e;
                t.e(str2, "TAG");
                aVarG2.c(str2, "CryptoProvider error during decryption", e6);
                bArrDecode = null;
            }
        }
        if (bArrDecode == null) {
            return null;
        }
        byte b5 = bArrDecode[0];
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 1, bArrDecode.length);
        if (b5 == 1) {
            try {
                return (Any) Integer.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getInt());
            } catch (BufferUnderflowException e7) {
                Y3.a aVarG3 = g();
                String str3 = f5149e;
                t.e(str3, "TAG");
                aVarG3.c(str3, "Failed to get int value", e7);
                return null;
            }
        }
        if (b5 == 2) {
            try {
                return (Any) Long.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getLong());
            } catch (BufferUnderflowException e8) {
                Y3.a aVarG4 = g();
                String str4 = f5149e;
                t.e(str4, "TAG");
                aVarG4.c(str4, "Failed to get long value", e8);
                return null;
            }
        }
        if (b5 == 3) {
            try {
                return (Any) Float.valueOf(ByteBuffer.wrap(bArrCopyOfRange).getFloat());
            } catch (BufferUnderflowException e9) {
                Y3.a aVarG5 = g();
                String str5 = f5149e;
                t.e(str5, "TAG");
                aVarG5.c(str5, "Failed to get float value", e9);
                return null;
            }
        }
        if (b5 == 4) {
            return (Any) Boolean.valueOf(bArrCopyOfRange[0] == 1);
        }
        if (b5 != 0) {
            Y3.a aVarG6 = g();
            String str6 = f5149e;
            t.e(str6, "TAG");
            Y3.a.C0062a.b(aVarG6, str6, "Decryption returned data of an unknown type. " + Byte.toString(b5), null, 4, null);
            return null;
        }
        try {
            t.e(bArrCopyOfRange, "plainBytes");
            Charset charsetForName2 = Charset.forName("UTF8");
            t.e(charsetForName2, "forName(charsetName)");
            return (Any) new String(bArrCopyOfRange, charsetForName2);
        } catch (UnsupportedEncodingException e10) {
            Y3.a aVarG7 = g();
            String str7 = f5149e;
            t.e(str7, "TAG");
            aVarG7.e(str7, "Failed to convert bytes", e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String e(byte type, byte[] plainBytes) {
        byte[] bArrA;
        if (plainBytes == null) {
            return null;
        }
        byte[] bArr = new byte[plainBytes.length + 1];
        bArr[0] = type;
        System.arraycopy(plainBytes, 0, bArr, 1, plainBytes.length);
        U3.d dVar = this.crypto;
        if (dVar == null) {
            return Base64.encodeToString(bArr, 0);
        }
        try {
            bArrA = dVar.a(bArr);
        } catch (GeneralSecurityException e5) {
            Y3.a aVarG = g();
            String str = f5149e;
            t.e(str, "TAG");
            aVarG.c(str, "CryptoProvider error during encryption", e5);
            bArrA = null;
        }
        if (bArrA != null) {
            return Base64.encodeToString(bArrA, 0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(String value) {
        byte[] bArr = null;
        if (value != null) {
            try {
                Charset charsetForName = Charset.forName("UTF8");
                t.e(charsetForName, "forName(charsetName)");
                byte[] bytes = value.getBytes(charsetForName);
                t.e(bytes, "this as java.lang.String).getBytes(charset)");
                bArr = bytes;
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return e((byte) 0, bArr);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        t.f(key, "key");
        return this.wrappedPrefs.contains(key);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new b();
    }

    public final Y3.a g() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        t.w("logger");
        return null;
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
                    Object objD = d((String) value);
                    if (objD != null) {
                        t.e(key, "key");
                        map.put(key, objD);
                    } else {
                        Y3.a aVarG = g();
                        String str = f5149e;
                        t.e(str, "TAG");
                        Y3.a.C0062a.e(aVarG, str, "Impossible to decrypt value: " + value, null, 4, null);
                    }
                } else {
                    Y3.a aVarG2 = g();
                    String str2 = f5149e;
                    t.e(str2, "TAG");
                    Y3.a.C0062a.e(aVarG2, str2, "Non-string entry found for key: " + key, null, 4, null);
                }
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        t.f(key, "key");
        Boolean bool = (Boolean) d(this.wrappedPrefs.getString(key, null));
        return bool != null ? bool.booleanValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        t.f(key, "key");
        Float f5 = (Float) d(this.wrappedPrefs.getString(key, null));
        return f5 != null ? f5.floatValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        t.f(key, "key");
        Integer num = (Integer) d(this.wrappedPrefs.getString(key, null));
        return num != null ? num.intValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        t.f(key, "key");
        Long l5 = (Long) d(this.wrappedPrefs.getString(key, null));
        return l5 != null ? l5.longValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public String getString(String key, String defValue) {
        t.f(key, "key");
        String str = (String) d(this.wrappedPrefs.getString(key, null));
        return str == null ? defValue : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String key, Set<String> defValues) {
        t.f(key, "key");
        Set<String> stringSet = this.wrappedPrefs.getStringSet(key, null);
        if (stringSet != null) {
            defValues = new HashSet<>(stringSet.size());
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                Object objD = d(it.next());
                t.d(objD, "null cannot be cast to non-null type kotlin.String");
                defValues.add((String) objD);
            }
        }
        return defValues;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        t.f(listener, "listener");
        this.wrappedPrefs.registerOnSharedPreferenceChangeListener(listener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        t.f(listener, "listener");
        this.wrappedPrefs.unregisterOnSharedPreferenceChangeListener(listener);
    }
}
