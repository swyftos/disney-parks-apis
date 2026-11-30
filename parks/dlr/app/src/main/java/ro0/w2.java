package ro0;

import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg0.e;
import lg0.f;
import n1.h0;
import n1.i4;
import org.jetbrains.annotations.NotNull;
import p001qg0.C0104h;
import p001qg0.a;
import p001qg0.c;
import p001qg0.c0;
import p001qg0.d;
import p001qg0.e0;
import p001qg0.g;
import p001qg0.i0;
import p001qg0.l;
import p001qg0.l0;
import p001qg0.n;
import p001qg0.q;
import p001qg0.u;
import p001qg0.v;
import p001qg0.x;

/* JADX INFO: renamed from: kg0.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\u0005\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0005\"\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0005\"\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0005\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001c\u0010\u0005\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010\u0005\"\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00008\u0006¢\u0006\f\n\u0004\b#\u0010\u0003\u001a\u0004\b$\u0010\u0005\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0003\u001a\u0004\b(\u0010\u0005\"\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00008\u0006¢\u0006\f\n\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010\u0005\"\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020.0\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0003\u001a\u0004\b0\u0010\u0005\"\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00008\u0006¢\u0006\f\n\u0004\b3\u0010\u0003\u001a\u0004\b4\u0010\u0005¨\u00066"}, d2 = {"Ln1/w2;", "Lqg0/a;", "a", "Ln1/w2;", "E", "()Ln1/w2;", "LocalBulletListHandler", "b", "P", "LocalOrderedListHandler", "Lqg0/l0;", "c", "Q", "LocalReferenceLinkHandler", "Lqg0/u;", "d", "I", "LocalMarkdownColors", "Lqg0/i0;", "e", "O", "LocalMarkdownTypography", "Lqg0/e0;", "f", "N", "LocalMarkdownPadding", "Lqg0/v;", "g", "K", "LocalMarkdownDimens", "Lqg0/l;", "h", "F", "LocalImageTransformer", "Lqg0/c0;", "i", "M", "LocalMarkdownInlineContent", "Lqg0/q;", "j", "H", "LocalMarkdownAnnotator", "Lqg0/x;", "k", "L", "LocalMarkdownExtendedSpans", "Llg0/e;", "l", "J", "LocalMarkdownComponents", "Lqg0/n;", "m", "G", "LocalMarkdownAnimations", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class w2 {

    @NotNull
    private static final n1.w2<a> a = h0.j(new Function0() { // from class: kg0.b
        public final Object invoke() {
            return w2.p();
        }
    });

    @NotNull
    private static final n1.w2<a> b = h0.j(new Function0() { // from class: kg0.k
        public final Object invoke() {
            return w2.B();
        }
    });

    @NotNull
    private static final n1.w2<l0> c = h0.j(new Function0() { // from class: kg0.l
        public final Object invoke() {
            return w2.D();
        }
    });

    @NotNull
    private static final n1.w2<u> d = h0.h((i4) null, new Function0() { // from class: kg0.m
        public final Object invoke() {
            return w2.u();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<i0> e = h0.h((i4) null, new Function0() { // from class: kg0.n
        public final Object invoke() {
            return w2.A();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<e0> f = h0.j(new Function0() { // from class: kg0.o
        public final Object invoke() {
            return w2.z();
        }
    });

    @NotNull
    private static final n1.w2<v> g = h0.h((i4) null, new Function0() { // from class: kg0.p
        public final Object invoke() {
            return w2.w();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<l> h = h0.j(new Function0() { // from class: kg0.c
        public final Object invoke() {
            return w2.r();
        }
    });

    @NotNull
    private static final n1.w2<c0> i = h0.j(new Function0() { // from class: kg0.d
        public final Object invoke() {
            return w2.y();
        }
    });

    @NotNull
    private static final n1.w2<q> j = h0.h((i4) null, new Function0() { // from class: kg0.e
        public final Object invoke() {
            return w2.t();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<x> k = h0.h((i4) null, new Function0() { // from class: kg0.h
        public final Object invoke() {
            return w2.x();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<e> l = h0.h((i4) null, new Function0() { // from class: kg0.i
        public final Object invoke() {
            return w2.v();
        }
    }, 1, (Object) null);

    @NotNull
    private static final n1.w2<n> m = h0.h((i4) null, new Function0() { // from class: kg0.j
        public final Object invoke() {
            return w2.s();
        }
    }, 1, (Object) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 A() {
        throw new IllegalStateException("No local MarkdownTypography");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a B() {
        return new a() { // from class: kg0.g
            @Override // p001qg0.a
            public final String a(qo0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
                return w2.C(aVar, charSequence, i2, i3, i4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String C(qo0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return (i3 + i2) + ". ";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l0 D() {
        throw new IllegalStateException("CompositionLocal ReferenceLinkHandler not present");
    }

    @NotNull
    public static final n1.w2<a> E() {
        return a;
    }

    @NotNull
    public static final n1.w2<l> F() {
        return h;
    }

    @NotNull
    public static final n1.w2<n> G() {
        return m;
    }

    @NotNull
    public static final n1.w2<q> H() {
        return j;
    }

    @NotNull
    public static final n1.w2<u> I() {
        return d;
    }

    @NotNull
    public static final n1.w2<e> J() {
        return l;
    }

    @NotNull
    public static final n1.w2<v> K() {
        return g;
    }

    @NotNull
    public static final n1.w2<x> L() {
        return k;
    }

    @NotNull
    public static final n1.w2<c0> M() {
        return i;
    }

    @NotNull
    public static final n1.w2<e0> N() {
        return f;
    }

    @NotNull
    public static final n1.w2<i0> O() {
        return e;
    }

    @NotNull
    public static final n1.w2<a> P() {
        return b;
    }

    @NotNull
    public static final n1.w2<l0> Q() {
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a p() {
        return new a() { // from class: kg0.f
            @Override // p001qg0.a
            public final String a(qo0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
                return w2.q(aVar, charSequence, i2, i3, i4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(qo0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return "• ";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l r() {
        throw new IllegalStateException("No local ImageTransformer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n s() {
        throw new IllegalStateException("No local MarkdownAnimations");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q t() {
        return new c(null, new d(false, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u u() {
        throw new IllegalStateException("No local MarkdownColors");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e v() {
        return f.d(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v w() {
        throw new IllegalStateException("No local MarkdownDimens");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x x() {
        return new g(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c0 y() {
        return new C0104h(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 z() {
        throw new IllegalStateException("No local Padding");
    }
}
