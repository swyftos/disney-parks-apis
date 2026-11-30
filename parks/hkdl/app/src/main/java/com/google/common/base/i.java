package com.google.common.base;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class i {
    private final String a;

    class a extends i {
        final /* synthetic */ String b;
        final /* synthetic */ i c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i iVar, i iVar2, String str) {
            super(iVar2, null);
            this.b = str;
            this.c = iVar;
        }

        @Override // com.google.common.base.i
        public i j() {
            throw new UnsupportedOperationException("already specified useForNull");
        }

        @Override // com.google.common.base.i
        CharSequence k(Object obj) {
            return obj == null ? this.b : this.c.k(obj);
        }

        @Override // com.google.common.base.i
        public i l(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    class b extends i {
        b(i iVar) {
            super(iVar, null);
        }

        @Override // com.google.common.base.i
        public <A extends Appendable> A b(A a, Iterator<? extends Object> it) throws IOException {
            p.t(a, "appendable");
            p.t(it, "parts");
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    a.append(i.this.k(next));
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    a.append(i.this.a);
                    a.append(i.this.k(next2));
                }
            }
            return a;
        }

        @Override // com.google.common.base.i
        public i l(String str) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.i
        public c m(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    public static final class c {
        private final i a;
        private final String b;

        /* synthetic */ c(i iVar, String str, a aVar) {
            this(iVar, str);
        }

        public <A extends Appendable> A a(A a, Iterator<? extends Map.Entry<?, ?>> it) throws IOException {
            p.s(a);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                a.append(this.a.k(next.getKey()));
                a.append(this.b);
                a.append(this.a.k(next.getValue()));
                while (it.hasNext()) {
                    a.append(this.a.a);
                    Map.Entry<?, ?> next2 = it.next();
                    a.append(this.a.k(next2.getKey()));
                    a.append(this.b);
                    a.append(this.a.k(next2.getValue()));
                }
            }
            return a;
        }

        public StringBuilder b(StringBuilder sb, Iterable<? extends Map.Entry<?, ?>> iterable) {
            return c(sb, iterable.iterator());
        }

        public StringBuilder c(StringBuilder sb, Iterator<? extends Map.Entry<?, ?>> it) {
            try {
                a(sb, it);
                return sb;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }

        private c(i iVar, String str) {
            this.a = iVar;
            this.b = (String) p.s(str);
        }
    }

    /* synthetic */ i(i iVar, a aVar) {
        this(iVar);
    }

    public static i h(char c2) {
        return new i(String.valueOf(c2));
    }

    public static i i(String str) {
        return new i(str);
    }

    public <A extends Appendable> A b(A a2, Iterator<? extends Object> it) throws IOException {
        p.s(a2);
        if (it.hasNext()) {
            a2.append(k(it.next()));
            while (it.hasNext()) {
                a2.append(this.a);
                a2.append(k(it.next()));
            }
        }
        return a2;
    }

    public final StringBuilder c(StringBuilder sb, Iterable<? extends Object> iterable) {
        return d(sb, iterable.iterator());
    }

    public final StringBuilder d(StringBuilder sb, Iterator<? extends Object> it) {
        try {
            b(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String e(Iterable<? extends Object> iterable) {
        return f(iterable.iterator());
    }

    public final String f(Iterator<? extends Object> it) {
        return d(new StringBuilder(), it).toString();
    }

    public final String g(Object[] objArr) {
        return e(Arrays.asList(objArr));
    }

    public i j() {
        return new b(this);
    }

    CharSequence k(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public i l(String str) {
        p.s(str);
        return new a(this, this, str);
    }

    public c m(String str) {
        return new c(this, str, null);
    }

    private i(String str) {
        this.a = (String) p.s(str);
    }

    private i(i iVar) {
        this.a = iVar.a;
    }
}
