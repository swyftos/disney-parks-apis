package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B0.b f18461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f18462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f18463c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Typeface f18464d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray<a> f18465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g f18466b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray<a> sparseArray = this.f18465a;
            if (sparseArray == null) {
                return null;
            }
            return sparseArray.get(i10);
        }

        final g b() {
            return this.f18466b;
        }

        void c(g gVar, int i10, int i11) {
            a aVarA = a(gVar.b(i10));
            if (aVarA == null) {
                aVarA = new a();
                this.f18465a.put(gVar.b(i10), aVarA);
            }
            if (i11 > i10) {
                aVarA.c(gVar, i10 + 1, i11);
            } else {
                aVarA.f18466b = gVar;
            }
        }

        a(int i10) {
            this.f18465a = new SparseArray<>(i10);
        }
    }

    private m(Typeface typeface, B0.b bVar) {
        this.f18464d = typeface;
        this.f18461a = bVar;
        this.f18462b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(B0.b bVar) {
        int iK = bVar.k();
        for (int i10 = 0; i10 < iK; i10++) {
            g gVar = new g(this, i10);
            Character.toChars(gVar.f(), this.f18462b, i10 * 2);
            h(gVar);
        }
    }

    public static m b(Typeface typeface, ByteBuffer byteBuffer) throws IOException {
        try {
            p106i0.k.a("EmojiCompat.MetadataRepo.create");
            return new m(typeface, l.b(byteBuffer));
        } finally {
            p106i0.k.b();
        }
    }

    public char[] c() {
        return this.f18462b;
    }

    public B0.b d() {
        return this.f18461a;
    }

    int e() {
        return this.f18461a.l();
    }

    a f() {
        return this.f18463c;
    }

    Typeface g() {
        return this.f18464d;
    }

    void h(g gVar) {
        p146l0.h.h(gVar, "emoji metadata cannot be null");
        p146l0.h.b(gVar.c() > 0, "invalid metadata codepoint length");
        this.f18463c.c(gVar, 0, gVar.c() - 1);
    }
}
