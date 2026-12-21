package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CharSequence f17865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f17866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f17867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f17868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f17869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f17870f;

    /* JADX INFO: compiled from: Person.java */
    static class a {
        static Person a(q qVar) {
            return new Person.Builder().setName(qVar.c()).setIcon(qVar.a() != null ? qVar.a().m() : null).setUri(qVar.d()).setKey(qVar.b()).setBot(qVar.e()).setImportant(qVar.f()).build();
        }
    }

    /* JADX INFO: compiled from: Person.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        CharSequence f17871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f17872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f17873c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        String f17874d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f17875e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f17876f;

        public q a() {
            return new q(this);
        }

        public b b(boolean z10) {
            this.f17875e = z10;
            return this;
        }

        public b c(boolean z10) {
            this.f17876f = z10;
            return this;
        }

        public b d(String str) {
            this.f17874d = str;
            return this;
        }

        public b e(CharSequence charSequence) {
            this.f17871a = charSequence;
            return this;
        }

        public b f(String str) {
            this.f17873c = str;
            return this;
        }
    }

    q(b bVar) {
        this.f17865a = bVar.f17871a;
        this.f17866b = bVar.f17872b;
        this.f17867c = bVar.f17873c;
        this.f17868d = bVar.f17874d;
        this.f17869e = bVar.f17875e;
        this.f17870f = bVar.f17876f;
    }

    public IconCompat a() {
        return this.f17866b;
    }

    public String b() {
        return this.f17868d;
    }

    public CharSequence c() {
        return this.f17865a;
    }

    public String d() {
        return this.f17867c;
    }

    public boolean e() {
        return this.f17869e;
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
        return this.f17870f;
    }

    public Person g() {
        return a.a(this);
    }

    public Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f17865a);
        IconCompat iconCompat = this.f17866b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.l() : null);
        bundle.putString("uri", this.f17867c);
        bundle.putString("key", this.f17868d);
        bundle.putBoolean("isBot", this.f17869e);
        bundle.putBoolean("isImportant", this.f17870f);
        return bundle;
    }

    public int hashCode() {
        String strB = b();
        return strB != null ? strB.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }
}
