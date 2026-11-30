package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f7358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f7359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f7360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f7361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f7362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f7363f;

    static class a {
        static Person a(u uVar) {
            return new Person.Builder().setName(uVar.c()).setIcon(uVar.a() != null ? uVar.a().n() : null).setUri(uVar.d()).setKey(uVar.b()).setBot(uVar.e()).setImportant(uVar.f()).build();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f7364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f7365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f7366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f7367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f7368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f7369f;

        public u a() {
            return new u(this);
        }

        public b b(boolean z6) {
            this.f7368e = z6;
            return this;
        }

        public b c(boolean z6) {
            this.f7369f = z6;
            return this;
        }

        public b d(String str) {
            this.f7367d = str;
            return this;
        }

        public b e(CharSequence charSequence) {
            this.f7364a = charSequence;
            return this;
        }

        public b f(String str) {
            this.f7366c = str;
            return this;
        }
    }

    u(b bVar) {
        this.f7358a = bVar.f7364a;
        this.f7359b = bVar.f7365b;
        this.f7360c = bVar.f7366c;
        this.f7361d = bVar.f7367d;
        this.f7362e = bVar.f7368e;
        this.f7363f = bVar.f7369f;
    }

    public IconCompat a() {
        return this.f7359b;
    }

    public String b() {
        return this.f7361d;
    }

    public CharSequence c() {
        return this.f7358a;
    }

    public String d() {
        return this.f7360c;
    }

    public boolean e() {
        return this.f7362e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        String strB = b();
        String strB2 = uVar.b();
        if (strB == null && strB2 == null) {
            return Objects.equals(Objects.toString(c()), Objects.toString(uVar.c())) && Objects.equals(d(), uVar.d()) && Boolean.valueOf(e()).equals(Boolean.valueOf(uVar.e())) && Boolean.valueOf(f()).equals(Boolean.valueOf(uVar.f()));
        }
        return Objects.equals(strB, strB2);
    }

    public boolean f() {
        return this.f7363f;
    }

    public Person g() {
        return a.a(this);
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f7358a);
        IconCompat iconCompat = this.f7359b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m() : null);
        bundle.putString("uri", this.f7360c);
        bundle.putString("key", this.f7361d);
        bundle.putBoolean("isBot", this.f7362e);
        bundle.putBoolean("isImportant", this.f7363f);
        return bundle;
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }
}
