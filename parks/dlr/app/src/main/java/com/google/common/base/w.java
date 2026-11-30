package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class w {
    private final com.google.common.base.e a;
    private final boolean b;
    private final e c;
    private final int d;

    class a implements e {
        final /* synthetic */ com.google.common.base.e a;

        /* JADX INFO: renamed from: com.google.common.base.w$a$a, reason: collision with other inner class name */
        class C0004a extends d {
            C0004a(w wVar, CharSequence charSequence) {
                super(wVar, charSequence);
            }

            @Override // com.google.common.base.w.d
            int e(int i) {
                return i + 1;
            }

            @Override // com.google.common.base.w.d
            int f(int i) {
                return a.this.a.i(this.c, i);
            }
        }

        a(com.google.common.base.e eVar) {
            this.a = eVar;
        }

        @Override // com.google.common.base.w.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(w wVar, CharSequence charSequence) {
            return new C0004a(wVar, charSequence);
        }
    }

    class b implements e {
        final /* synthetic */ String a;

        class a extends d {
            a(w wVar, CharSequence charSequence) {
                super(wVar, charSequence);
            }

            @Override // com.google.common.base.w.d
            public int e(int i) {
                return i + b.this.a.length();
            }

            @Override // com.google.common.base.w.d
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

        @Override // com.google.common.base.w.e
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d a(w wVar, CharSequence charSequence) {
            return new a(wVar, charSequence);
        }
    }

    class c implements Iterable<String> {
        final /* synthetic */ CharSequence a;
        final /* synthetic */ w b;

        c(w wVar, CharSequence charSequence) {
            this.a = charSequence;
            this.b = wVar;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.b.j(this.a);
        }

        public String toString() {
            l lVarK = l.k(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            StringBuilder sbC = lVarK.c(sb, this);
            sbC.append(']');
            return sbC.toString();
        }
    }

    private static abstract class d extends com.google.common.base.b<String> {
        final CharSequence c;
        final com.google.common.base.e d;
        final boolean e;
        int f = 0;
        int g;

        protected d(w wVar, CharSequence charSequence) {
            this.d = wVar.a;
            this.e = wVar.b;
            this.g = wVar.d;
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
                    while (i < iF && this.d.n(this.c.charAt(i))) {
                        i++;
                    }
                    while (iF > i && this.d.n(this.c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.e || i != iF) {
                        int i5 = this.g;
                        if (i5 == 1) {
                            iF = this.c.length();
                            this.f = -1;
                            while (iF > i && this.d.n(this.c.charAt(iF - 1))) {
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
        Iterator<String> a(w wVar, CharSequence charSequence);
    }

    private w(e eVar) {
        this(eVar, false, com.google.common.base.e.r(), Integer.MAX_VALUE);
    }

    public static w e(char c2) {
        return f(com.google.common.base.e.j(c2));
    }

    public static w f(com.google.common.base.e eVar) {
        s.s(eVar);
        return new w(new a(eVar));
    }

    public static w g(String str) {
        s.e(str.length() != 0, "The separator may not be the empty string.");
        return str.length() == 1 ? e(str.charAt(0)) : new w(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Iterator<String> j(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public Iterable<String> h(CharSequence charSequence) {
        s.s(charSequence);
        return new c(this, charSequence);
    }

    public List<String> i(CharSequence charSequence) {
        s.s(charSequence);
        Iterator<String> itJ = j(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itJ.hasNext()) {
            arrayList.add(itJ.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public w k() {
        return l(com.google.common.base.e.v());
    }

    public w l(com.google.common.base.e eVar) {
        s.s(eVar);
        return new w(this.c, this.b, eVar, this.d);
    }

    private w(e eVar, boolean z, com.google.common.base.e eVar2, int i) {
        this.c = eVar;
        this.b = z;
        this.a = eVar2;
        this.d = i;
    }
}
