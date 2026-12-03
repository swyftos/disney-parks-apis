package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f8513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f8514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f8515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f8516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f8517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f8518f;

    /* JADX INFO: compiled from: Person.java */
    static class a {
        static Person a(q qVar) {
            return new Person.Builder().setName(qVar.c()).setIcon(qVar.a() != null ? qVar.a().m() : null).setUri(qVar.d()).setKey(qVar.b()).setBot(qVar.e()).setImportant(qVar.f()).build();
        }
    }

    /* JADX INFO: compiled from: Person.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f8519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f8520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f8521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f8522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f8523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f8524f;

        public q a() {
            return new q(this);
        }

        public b b(boolean z4) {
            this.f8523e = z4;
            return this;
        }

        public b c(boolean z4) {
            this.f8524f = z4;
            return this;
        }

        public b d(String str) {
            this.f8522d = str;
            return this;
        }

        public b e(CharSequence charSequence) {
            this.f8519a = charSequence;
            return this;
        }

        public b f(String str) {
            this.f8521c = str;
            return this;
        }
    }

    q(b bVar) {
        this.f8513a = bVar.f8519a;
        this.f8514b = bVar.f8520b;
        this.f8515c = bVar.f8521c;
        this.f8516d = bVar.f8522d;
        this.f8517e = bVar.f8523e;
        this.f8518f = bVar.f8524f;
    }

    public IconCompat a() {
        return this.f8514b;
    }

    public String b() {
        return this.f8516d;
    }

    public CharSequence c() {
        return this.f8513a;
    }

    public String d() {
        return this.f8515c;
    }

    public boolean e() {
        return this.f8517e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        String strB = b();
        String strB2 = qVar.b();
        if (strB == null && strB2 == null) {
            return Objects.equals(Objects.toString(c()), Objects.toString(qVar.c())) && Objects.equals(d(), qVar.d()) && Boolean.valueOf(e()).equals(Boolean.valueOf(qVar.e())) && Boolean.valueOf(f()).equals(Boolean.valueOf(qVar.f()));
        }
        return Objects.equals(strB, strB2);
    }

    public boolean f() {
        return this.f8518f;
    }

    public Person g() {
        return a.a(this);
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f8513a);
        IconCompat iconCompat = this.f8514b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.l() : null);
        bundle.putString("uri", this.f8515c);
        bundle.putString("key", this.f8516d);
        bundle.putBoolean("isBot", this.f8517e);
        bundle.putBoolean("isImportant", this.f8518f);
        return bundle;
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }
}
