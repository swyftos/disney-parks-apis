package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0.b f9109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f9110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f9111c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f9112d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f9113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f9114b;

        private a() {
            this(1);
        }

        a a(int i5) {
            SparseArray<a> sparseArray = this.f9113a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i5);
        }

        final g b() {
            return this.f9114b;
        }

        void c(g gVar, int i5, int i6) {
            a aVarA = a(gVar.b(i5));
            if (aVarA == null) {
                aVarA = new a();
                this.f9113a.put(gVar.b(i5), aVarA);
            }
            if (i6 > i5) {
                aVarA.c(gVar, i5 + 1, i6);
            } else {
                aVarA.f9114b = gVar;
            }
        }

        a(int i5) {
            this.f9113a = new SparseArray<>(i5);
        }
    }

    private m(Typeface typeface, C0.b bVar) {
        this.f9112d = typeface;
        this.f9109a = bVar;
        this.f9110b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(C0.b bVar) {
        int iK = bVar.k();
        for (int i5 = 0; i5 < iK; i5++) {
            g gVar = new g(this, i5);
            Character.toChars(gVar.f(), this.f9110b, i5 * 2);
            h(gVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            p047j0.k.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            p047j0.k.b();
        }
    }

    public char[] c() {
        return this.f9110b;
    }

    public C0.b d() {
        return this.f9109a;
    }

    int e() {
        return this.f9109a.l();
    }

    a f() {
        return this.f9111c;
    }

    Typeface g() {
        return this.f9112d;
    }

    void h(g gVar) {
        p062m0.h.h(gVar, "emoji metadata cannot be null");
        p062m0.h.b(gVar.c() > 0, "invalid metadata codepoint length");
        this.f9111c.c(gVar, 0, gVar.c() - 1);
    }
}
