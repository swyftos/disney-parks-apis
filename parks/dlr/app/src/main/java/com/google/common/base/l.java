package com.google.common.base;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class l {
    private final String a;

    class a extends l {
        final /* synthetic */ String b;
        final /* synthetic */ l c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, l lVar2, String str) {
            super(lVar2, null);
            this.b = str;
            this.c = lVar;
        }

        @Override // com.google.common.base.l
        public l l() {
            throw new UnsupportedOperationException("already specified useForNull");
        }

        @Override // com.google.common.base.l
        CharSequence m(Object obj) {
            return obj == null ? this.b : this.c.m(obj);
        }

        @Override // com.google.common.base.l
        public l n(String str) {
            throw new UnsupportedOperationException("already specified useForNull");
        }
    }

    class b extends l {
        b(l lVar) {
            super(lVar, null);
        }

        @Override // com.google.common.base.l
        public <A extends Appendable> A b(A a, Iterator<? extends Object> it) throws IOException {
            s.t(a, "appendable");
            s.t(it, "parts");
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    a.append(l.this.m(next));
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    a.append(l.this.a);
                    a.append(l.this.m(next2));
                }
            }
            return a;
        }

        @Override // com.google.common.base.l
        public l n(String str) {
            throw new UnsupportedOperationException("already specified skipNulls");
        }

        @Override // com.google.common.base.l
        public d o(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    class c extends AbstractList<Object> {
        final /* synthetic */ Object[] a;
        final /* synthetic */ Object b;
        final /* synthetic */ Object c;

        c(Object[] objArr, Object obj, Object obj2) {
            this.a = objArr;
            this.b = obj;
            this.c = obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i) {
            if (i != 0) {
                return i != 1 ? this.a[i - 2] : this.c;
            }
            return this.b;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.a.length + 2;
        }
    }

    public static final class d {
        private final l a;
        private final String b;

        /* synthetic */ d(l lVar, String str, a aVar) {
            this(lVar, str);
        }

        public <A extends Appendable> A a(A a, Iterator<? extends Map.Entry<?, ?>> it) throws IOException {
            s.s(a);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                a.append(this.a.m(next.getKey()));
                a.append(this.b);
                a.append(this.a.m(next.getValue()));
                while (it.hasNext()) {
                    a.append(this.a.a);
                    Map.Entry<?, ?> next2 = it.next();
                    a.append(this.a.m(next2.getKey()));
                    a.append(this.b);
                    a.append(this.a.m(next2.getValue()));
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

        private d(l lVar, String str) {
            this.a = lVar;
            this.b = (String) s.s(str);
        }
    }

    /* synthetic */ l(l lVar, a aVar) {
        this(lVar);
    }

    private static Iterable<Object> e(Object obj, Object obj2, Object[] objArr) {
        s.s(objArr);
        return new c(objArr, obj, obj2);
    }

    public static l j(char c2) {
        return new l(String.valueOf(c2));
    }

    public static l k(String str) {
        return new l(str);
    }

    public <A extends Appendable> A b(A a2, Iterator<? extends Object> it) throws IOException {
        s.s(a2);
        if (it.hasNext()) {
            a2.append(m(it.next()));
            while (it.hasNext()) {
                a2.append(this.a);
                a2.append(m(it.next()));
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

    public final String f(Iterable<? extends Object> iterable) {
        return h(iterable.iterator());
    }

    public final String g(Object obj, Object obj2, Object... objArr) {
        return f(e(obj, obj2, objArr));
    }

    public final String h(Iterator<? extends Object> it) {
        return d(new StringBuilder(), it).toString();
    }

    public final String i(Object[] objArr) {
        return f(Arrays.asList(objArr));
    }

    public l l() {
        return new b(this);
    }

    CharSequence m(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public l n(String str) {
        s.s(str);
        return new a(this, this, str);
    }

    public d o(String str) {
        return new d(this, str, null);
    }

    private l(String str) {
        this.a = (String) s.s(str);
    }

    private l(l lVar) {
        this.a = lVar.a;
    }
}
