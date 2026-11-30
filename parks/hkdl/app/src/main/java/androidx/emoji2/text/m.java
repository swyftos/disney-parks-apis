package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i5.b f7997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f7998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f7999c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f8000d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f8001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f8002b;

        private a() {
            this(1);
        }

        a a(int i6) {
            SparseArray<a> sparseArray = this.f8001a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i6);
        }

        final o b() {
            return this.f8002b;
        }

        void c(o oVar, int i6, int i7) {
            a aVarA = a(oVar.b(i6));
            if (aVarA == null) {
                aVarA = new a();
                this.f8001a.put(oVar.b(i6), aVarA);
            }
            if (i7 > i6) {
                aVarA.c(oVar, i6 + 1, i7);
            } else {
                aVarA.f8002b = oVar;
            }
        }

        a(int i6) {
            this.f8001a = new SparseArray<>(i6);
        }
    }

    private m(Typeface typeface, i5.b bVar) {
        this.f8000d = typeface;
        this.f7997a = bVar;
        this.f7998b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(i5.b bVar) {
        int iK = bVar.k();
        for (int i6 = 0; i6 < iK; i6++) {
            o oVar = new o(this, i6);
            Character.toChars(oVar.f(), this.f7998b, i6 * 2);
            h(oVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            p4.n.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            p4.n.b();
        }
    }

    public char[] c() {
        return this.f7998b;
    }

    public i5.b d() {
        return this.f7997a;
    }

    int e() {
        return this.f7997a.l();
    }

    a f() {
        return this.f7999c;
    }

    Typeface g() {
        return this.f8000d;
    }

    void h(o oVar) {
        t4.j.k(oVar, "emoji metadata cannot be null");
        t4.j.b(oVar.c() > 0, "invalid metadata codepoint length");
        this.f7999c.c(oVar, 0, oVar.c() - 1);
    }
}
