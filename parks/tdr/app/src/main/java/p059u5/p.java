package p059u5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class p {
    private final p059u5.c a;
    private final boolean b;
    private final c c;
    private final int d;

    /* JADX INFO: compiled from: Splitter.java */
    class a implements c {
        final /* synthetic */ p059u5.c a;

        /* JADX INFO: renamed from: u5.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0108a extends b {
            C0108a(p pVar, CharSequence charSequence) {
                super(pVar, charSequence);
            }

            @Override // u5.p.b
            int e(int i) {
                return i + 1;
            }

            @Override // u5.p.b
            int f(int i) {
                return a.this.a.c(this.c, i);
            }
        }

        a(p059u5.c cVar) {
            this.a = cVar;
        }

        @Override // u5.p.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(p pVar, CharSequence charSequence) {
            return new C0108a(pVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class b extends p059u5.a<String> {
        final CharSequence c;
        final p059u5.c d;
        final boolean e;
        int f = 0;
        int g;

        protected b(p pVar, CharSequence charSequence) {
            this.d = pVar.a;
            this.e = pVar.b;
            this.g = pVar.d;
            this.c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p059u5.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int i = this.f;
            while (true) {
                int i2 = this.f;
                if (i2 == -1) {
                    return b();
                }
                int iF = f(i2);
                if (iF == -1) {
                    iF = this.c.length();
                    this.f = -1;
                } else {
                    this.f = e(iF);
                }
                int i3 = this.f;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f = i4;
                    if (i4 > this.c.length()) {
                        this.f = -1;
                    }
                } else {
                    while (i < iF && this.d.e(this.c.charAt(i))) {
                        i++;
                    }
                    while (iF > i && this.d.e(this.c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.e || i != iF) {
                        int i9 = this.g;
                        if (i9 == 1) {
                            iF = this.c.length();
                            this.f = -1;
                            while (iF > i && this.d.e(this.c.charAt(iF - 1))) {
                                iF--;
                            }
                        } else {
                            this.g = i9 - 1;
                        }
                        return this.c.subSequence(i, iF).toString();
                    }
                    i = this.f;
                }
            }
        }

        abstract int e(int i);

        abstract int f(int i);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface c {
        Iterator<String> a(p pVar, CharSequence charSequence);
    }

    private p(c cVar) {
        this(cVar, false, p059u5.c.f(), Integer.MAX_VALUE);
    }

    public static p d(char c2) {
        return e(p059u5.c.d(c2));
    }

    public static p e(p059u5.c cVar) {
        m.j(cVar);
        return new p(new a(cVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public List<String> f(CharSequence charSequence) {
        m.j(charSequence);
        Iterator<String> itG = g(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private p(c cVar, boolean z, p059u5.c cVar2, int i) {
        this.c = cVar;
        this.b = z;
        this.a = cVar2;
        this.d = i;
    }
}
