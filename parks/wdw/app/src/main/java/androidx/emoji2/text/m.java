package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o5.b f7776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f7777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f7778c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f7779d;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f7780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o f7781b;

        private a() {
            this(1);
        }

        a a(int i6) {
            SparseArray<a> sparseArray = this.f7780a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i6);
        }

        final o b() {
            return this.f7781b;
        }

        void c(o oVar, int i6, int i7) {
            a aVarA = a(oVar.b(i6));
            if (aVarA == null) {
                aVarA = new a();
                this.f7780a.put(oVar.b(i6), aVarA);
            }
            if (i7 > i6) {
                aVarA.c(oVar, i6 + 1, i7);
            } else {
                aVarA.f7781b = oVar;
            }
        }

        a(int i6) {
            this.f7780a = new SparseArray<>(i6);
        }
    }

    private m(Typeface typeface, o5.b bVar) {
        this.f7779d = typeface;
        this.f7776a = bVar;
        this.f7777b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(o5.b bVar) {
        int iK = bVar.k();
        for (int i6 = 0; i6 < iK; i6++) {
            o oVar = new o(this, i6);
            Character.toChars(oVar.f(), this.f7777b, i6 * 2);
            h(oVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            t4.o.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            t4.o.b();
        }
    }

    public char[] c() {
        return this.f7777b;
    }

    public o5.b d() {
        return this.f7776a;
    }

    int e() {
        return this.f7776a.l();
    }

    a f() {
        return this.f7778c;
    }

    Typeface g() {
        return this.f7779d;
    }

    void h(o oVar) {
        x4.j.k(oVar, "emoji metadata cannot be null");
        x4.j.b(oVar.c() > 0, "invalid metadata codepoint length");
        this.f7778c.c(oVar, 0, oVar.c() - 1);
    }
}
