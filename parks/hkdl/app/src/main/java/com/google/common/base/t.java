package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class t {
    private final com.google.common.base.d a;
    private final boolean b;
    private final e c;
    private final int d;

    class a implements e {
        final /* synthetic */ com.google.common.base.d a;

        /* JADX INFO: renamed from: com.google.common.base.t$a$a, reason: collision with other inner class name */
        class C0004a extends d {
            C0004a(t tVar, CharSequence charSequence) {
                super(tVar, charSequence);
            }

            @Override // com.google.common.base.t.d
            int e(int i) {
                return i + 1;
            }

            @Override // com.google.common.base.t.d
            int f(int i) {
                return a.this.a.h(this.c, i);
            }
        }

        a(com.google.common.base.d dVar) {
            this.a = dVar;
        }

        @Override // com.google.common.base.t.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(t tVar, CharSequence charSequence) {
            return new C0004a(tVar, charSequence);
        }
    }

    class b implements e {
        final /* synthetic */ String a;

        class a extends d {
            a(t tVar, CharSequence charSequence) {
                super(tVar, charSequence);
            }

            @Override // com.google.common.base.t.d
            public int e(int i) {
                return i + b.this.a.length();
            }

            @Override // com.google.common.base.t.d
            public int f(int i) {
                int length = b.this.a.length();
                int length2 = this.c.length() - length;
                while (i <= length2) {
                    for (int i2 = 0; i2 < length; i2++) {
                        if (this.c.charAt(i2 + i) != b.this.a.charAt(i2)) {
                            i++;
                        }
                    }
                    return i;
                }
                return -1;
            }
        }

        b(String str) {
            this.a = str;
        }

        @Override // com.google.common.base.t.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(t tVar, CharSequence charSequence) {
            return new a(tVar, charSequence);
        }
    }

    class c implements Iterable<String> {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ t b;

        c(t tVar, CharSequence charSequence) {
            this.a = charSequence;
            this.b = tVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.b.j(this.a);
        }

        public String toString() {
            i iVarI = i.i(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            StringBuilder sbC = iVarI.c(sb, this);
            sbC.append(']');
            return sbC.toString();
        }
    }

    private static abstract class d extends com.google.common.base.b<String> {
        final CharSequence c;
        final com.google.common.base.d d;
        final boolean e;
        int f = 0;
        int g;

        protected d(t tVar, CharSequence charSequence) {
            this.d = tVar.a;
            this.e = tVar.b;
            this.g = tVar.d;
            this.c = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.b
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
                    while (i < iF && this.d.m(this.c.charAt(i))) {
                        i++;
                    }
                    while (iF > i && this.d.m(this.c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.e || i != iF) {
                        int i5 = this.g;
                        if (i5 == 1) {
                            iF = this.c.length();
                            this.f = -1;
                            while (iF > i && this.d.m(this.c.charAt(iF - 1))) {
                                iF--;
                            }
                        } else {
                            this.g = i5 - 1;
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

    private interface e {
        Iterator<String> a(t tVar, CharSequence charSequence);
    }

    private t(e eVar) {
        this(eVar, false, com.google.common.base.d.q(), Integer.MAX_VALUE);
    }

    public static t e(char c2) {
        return f(com.google.common.base.d.i(c2));
    }

    public static t f(com.google.common.base.d dVar) {
        p.s(dVar);
        return new t(new a(dVar));
    }

    public static t g(String str) {
        p.e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? e(str.charAt(0)) : new t(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<String> j(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public Iterable<String> h(CharSequence charSequence) {
        p.s(charSequence);
        return new c(this, charSequence);
    }

    public List<String> i(CharSequence charSequence) {
        p.s(charSequence);
        Iterator<String> itJ = j(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itJ.hasNext()) {
            arrayList.add(itJ.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public t k() {
        return l(com.google.common.base.d.w());
    }

    public t l(com.google.common.base.d dVar) {
        p.s(dVar);
        return new t(this.c, this.b, dVar, this.d);
    }

    private t(e eVar, boolean z, com.google.common.base.d dVar, int i) {
        this.c = eVar;
        this.b = z;
        this.a = dVar;
        this.d = i;
    }
}
