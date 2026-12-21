package T3;

import U3.C1869d;
import Ua.p;
import android.content.Context;
import android.content.SharedPreferences;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: BasicCrypto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"LT3/b;", "LT3/d;", "Landroid/content/Context;", "context", "", "entity", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "d", "()Z", "", "plainBytes", "a", "([B)[B", "cipherBytes", "b", "LX3/a;", "LX3/a;", "c", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "LT3/a$c;", "LT3/a$c;", "keys", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f11296d = b.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a.c keys;

    public b(Context context, String entity) {
        C4448t.f(context, "context");
        C4448t.f(entity, "entity");
        C1869d.a().a(this);
        if (entity.length() == 0) {
            throw new IllegalArgumentException("Entity must be a non-blank value");
        }
        if (entity.length() > 100 || !new p("^[a-zA-Z0-9_.\\-]+$").i(entity)) {
            throw new IllegalArgumentException("Entity must be 100 characters or less and contain only letters, numbers, underscore, hyphen, or period.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("bc_keys_" + entity, 0);
        if (sharedPreferences.contains("key")) {
            try {
                this.keys = a.i(sharedPreferences.getString("key", ""));
            } catch (IllegalArgumentException e10) {
                X3.a aVarC = c();
                String TAG = f11296d;
                C4448t.e(TAG, "TAG");
                aVarC.c(TAG, "Unable to recreate keys.  Generating new keys.", e10);
            }
        }
        if (this.keys == null) {
            try {
                this.keys = a.f();
                sharedPreferences.edit().putString("key", a.h(this.keys)).apply();
            } catch (GeneralSecurityException unused) {
                X3.a aVarC2 = c();
                String TAG2 = f11296d;
                C4448t.e(TAG2, "TAG");
                X3.a.C0149a.b(aVarC2, TAG2, "Unable to generate keys.  Disable crypto.", null, 4, null);
            }
        }
    }

    @Override // T3.d
    public byte[] a(byte[] plainBytes) throws GeneralSecurityException {
        C4448t.f(plainBytes, "plainBytes");
        a.c cVar = this.keys;
        if (cVar == null) {
            return null;
        }
        String string = a.c(plainBytes, cVar).toString();
        C4448t.e(string, "cipher.toString()");
        Charset charsetForName = Charset.forName("UTF8");
        C4448t.e(charsetForName, "forName(charsetName)");
        byte[] bytes = string.getBytes(charsetForName);
        C4448t.e(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // T3.d
    public byte[] b(byte[] cipherBytes) throws GeneralSecurityException {
        C4448t.f(cipherBytes, "cipherBytes");
        if (this.keys == null) {
            return null;
        }
        Charset charsetForName = Charset.forName("UTF8");
        C4448t.e(charsetForName, "forName(charsetName)");
        return a.b(new a.C0125a(new String(cipherBytes, charsetForName)), this.keys);
    }

    public final X3.a c() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public boolean d() {
        return this.keys != null;
    }
}
