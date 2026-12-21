package p254t5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p254t5.c f51863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f51864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f51865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f51866d;

    /* JADX INFO: compiled from: Splitter.java */
    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p254t5.c f51867a;

        /* JADX INFO: renamed from: t5.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0499a extends b {
            C0499a(p pVar, CharSequence charSequence) {
                super(pVar, charSequence);
            }

            @Override // t5.p.b
            int e(int i10) {
                return i10 + 1;
            }

            @Override // t5.p.b
            int f(int i10) {
                return a.this.f51867a.c(this.f51869c, i10);
            }
        }

        a(p254t5.c cVar) {
            this.f51867a = cVar;
        }

        @Override // t5.p.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(p pVar, CharSequence charSequence) {
            return new C0499a(pVar, charSequence);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class b extends p254t5.a<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f51869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final p254t5.c f51870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f51871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f51872f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f51873g;

        protected b(p pVar, CharSequence charSequence) {
            this.f51870d = pVar.f51863a;
            this.f51871e = pVar.f51864b;
            this.f51873g = pVar.f51866d;
            this.f51869c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p254t5.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int i10 = this.f51872f;
            while (true) {
                int i11 = this.f51872f;
                if (i11 == -1) {
                    return b();
                }
                int iF = f(i11);
                if (iF == -1) {
                    iF = this.f51869c.length();
                    this.f51872f = -1;
                } else {
                    this.f51872f = e(iF);
                }
                int i12 = this.f51872f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f51872f = i13;
                    if (i13 > this.f51869c.length()) {
                        this.f51872f = -1;
                    }
                } else {
                    while (i10 < iF && this.f51870d.e(this.f51869c.charAt(i10))) {
                        i10++;
                    }
                    while (iF > i10 && this.f51870d.e(this.f51869c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.f51871e || i10 != iF) {
                        int i14 = this.f51873g;
                        if (i14 == 1) {
                            iF = this.f51869c.length();
                            this.f51872f = -1;
                            while (iF > i10 && this.f51870d.e(this.f51869c.charAt(iF - 1))) {
                                iF--;
                            }
                        } else {
                            this.f51873g = i14 - 1;
                        }
                        return this.f51869c.subSequence(i10, iF).toString();
                    }
                    i10 = this.f51872f;
                }
            }
        }

        abstract int e(int i10);

        abstract int f(int i10);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface c {
        Iterator<String> a(p pVar, CharSequence charSequence);
    }

    private p(c cVar) {
        this(cVar, false, p254t5.c.f(), Integer.MAX_VALUE);
    }

    public static p d(char c10) {
        return e(p254t5.c.d(c10));
    }

    public static p e(p254t5.c cVar) {
        m.j(cVar);
        return new p(new a(cVar));
    }

    private Iterator<String> g(CharSequence charSequence) {
        return this.f51865c.a(this, charSequence);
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

    private p(c cVar, boolean z10, p254t5.c cVar2, int i10) {
        this.f51865c = cVar;
        this.f51864b = z10;
        this.f51863a = cVar2;
        this.f51866d = i10;
    }
}
