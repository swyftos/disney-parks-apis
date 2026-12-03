package U3;

import Ua.p;
import V3.C0717d;
import android.content.Context;
import android.content.SharedPreferences;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: BasicCrypto.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, d2 = {"LU3/b;", "LU3/d;", "Landroid/content/Context;", "context", "", "entity", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "d", "()Z", "", "plainBytes", "a", "([B)[B", "cipherBytes", "b", "LY3/a;", "LY3/a;", "c", "()LY3/a;", "setLogger$OneID_release", "(LY3/a;)V", "logger", "LU3/a$c;", "LU3/a$c;", "keys", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f4502d = b.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @o7.a
    public Y3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a.c keys;

    public b(Context context, String str) {
        t.f(context, "context");
        t.f(str, "entity");
        C0717d.a().e(this);
        if (str.length() == 0) {
            throw new IllegalArgumentException("Entity must be a non-blank value");
        }
        if (str.length() > 100 || !new p("^[a-zA-Z0-9_.\\-]+$").i(str)) {
            throw new IllegalArgumentException("Entity must be 100 characters or less and contain only letters, numbers, underscore, hyphen, or period.");
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("bc_keys_" + str, 0);
        if (sharedPreferences.contains("key")) {
            try {
                this.keys = a.i(sharedPreferences.getString("key", ""));
            } catch (IllegalArgumentException e5) {
                Y3.a aVarC = c();
                String str2 = f4502d;
                t.e(str2, "TAG");
                aVarC.c(str2, "Unable to recreate keys.  Generating new keys.", e5);
            }
        }
        if (this.keys == null) {
            try {
                this.keys = a.f();
                sharedPreferences.edit().putString("key", a.h(this.keys)).apply();
            } catch (GeneralSecurityException unused) {
                Y3.a aVarC2 = c();
                String str3 = f4502d;
                t.e(str3, "TAG");
                Y3.a.C0062a.b(aVarC2, str3, "Unable to generate keys.  Disable crypto.", null, 4, null);
            }
        }
    }

    @Override // U3.d
    public byte[] a(byte[] plainBytes) throws GeneralSecurityException {
        t.f(plainBytes, "plainBytes");
        a.c cVar = this.keys;
        if (cVar == null) {
            return null;
        }
        String string = a.c(plainBytes, cVar).toString();
        t.e(string, "cipher.toString()");
        Charset charsetForName = Charset.forName("UTF8");
        t.e(charsetForName, "forName(charsetName)");
        byte[] bytes = string.getBytes(charsetForName);
        t.e(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    @Override // U3.d
    public byte[] b(byte[] cipherBytes) throws GeneralSecurityException {
        t.f(cipherBytes, "cipherBytes");
        if (this.keys == null) {
            return null;
        }
        Charset charsetForName = Charset.forName("UTF8");
        t.e(charsetForName, "forName(charsetName)");
        return a.b(new a.C0053a(new String(cipherBytes, charsetForName)), this.keys);
    }

    public final Y3.a c() {
        Y3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        t.w("logger");
        return null;
    }

    public boolean d() {
        return this.keys != null;
    }
}
