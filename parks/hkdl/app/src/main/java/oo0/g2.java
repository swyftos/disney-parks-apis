package oo0;

import com.coroutines.InMobileRootLogCallback;
import fh0.e;
import fh0.f;
import k1.b0;
import k1.l3;
import kotlin.C0085h;
import kotlin.Metadata;
import kotlin.a;
import kotlin.c;
import kotlin.c0;
import kotlin.collections.MapsKt;
import kotlin.d;
import kotlin.e0;
import kotlin.g;
import kotlin.i0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.l0;
import kotlin.n;
import kotlin.q;
import kotlin.u;
import kotlin.v;
import kotlin.x;

/* JADX INFO: renamed from: eh0.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\u0005\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\u0005\"\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u0005\"\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0005\"\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\u0005\"\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001c\u0010\u0005\"\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00008\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0003\u001a\u0004\b \u0010\u0005\"\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0\u00008\u0006¢\u0006\f\n\u0004\b#\u0010\u0003\u001a\u0004\b$\u0010\u0005\"\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0003\u001a\u0004\b(\u0010\u0005\"\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0\u00008\u0006¢\u0006\f\n\u0004\b+\u0010\u0003\u001a\u0004\b,\u0010\u0005\"\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020.0\u00008\u0006¢\u0006\f\n\u0004\b/\u0010\u0003\u001a\u0004\b0\u0010\u0005\"\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002020\u00008\u0006¢\u0006\f\n\u0004\b3\u0010\u0003\u001a\u0004\b4\u0010\u0005¨\u00066"}, d2 = {"Lk1/g2;", "Lkh0/a;", "a", "Lk1/g2;", "E", "()Lk1/g2;", "LocalBulletListHandler", "b", "P", "LocalOrderedListHandler", "Lkh0/l0;", "c", "Q", "LocalReferenceLinkHandler", "Lkh0/u;", "d", "I", "LocalMarkdownColors", "Lkh0/i0;", "e", "O", "LocalMarkdownTypography", "Lkh0/e0;", "f", "N", "LocalMarkdownPadding", "Lkh0/v;", "g", "K", "LocalMarkdownDimens", "Lkh0/l;", "h", "F", "LocalImageTransformer", "Lkh0/c0;", "i", "M", "LocalMarkdownInlineContent", "Lkh0/q;", "j", "H", "LocalMarkdownAnnotator", "Lkh0/x;", "k", "L", "LocalMarkdownExtendedSpans", "Lfh0/e;", "l", "J", "LocalMarkdownComponents", "Lkh0/n;", "m", "G", "LocalMarkdownAnimations", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class g2 {
    private static final k1.g2<a> a = b0.j(new Function0() { // from class: eh0.b
        public final Object invoke() {
            return g2.p();
        }
    });
    private static final k1.g2<a> b = b0.j(new Function0() { // from class: eh0.k
        public final Object invoke() {
            return g2.B();
        }
    });
    private static final k1.g2<l0> c = b0.j(new Function0() { // from class: eh0.l
        public final Object invoke() {
            return g2.D();
        }
    });
    private static final k1.g2<u> d = b0.h((l3) null, new Function0() { // from class: eh0.m
        public final Object invoke() {
            return g2.u();
        }
    }, 1, (Object) null);
    private static final k1.g2<i0> e = b0.h((l3) null, new Function0() { // from class: eh0.n
        public final Object invoke() {
            return g2.A();
        }
    }, 1, (Object) null);
    private static final k1.g2<e0> f = b0.j(new Function0() { // from class: eh0.o
        public final Object invoke() {
            return g2.z();
        }
    });
    private static final k1.g2<v> g = b0.h((l3) null, new Function0() { // from class: eh0.p
        public final Object invoke() {
            return g2.w();
        }
    }, 1, (Object) null);
    private static final k1.g2<l> h = b0.j(new Function0() { // from class: eh0.c
        public final Object invoke() {
            return g2.r();
        }
    });
    private static final k1.g2<c0> i = b0.j(new Function0() { // from class: eh0.d
        public final Object invoke() {
            return g2.y();
        }
    });
    private static final k1.g2<q> j = b0.h((l3) null, new Function0() { // from class: eh0.e
        public final Object invoke() {
            return g2.t();
        }
    }, 1, (Object) null);
    private static final k1.g2<x> k = b0.h((l3) null, new Function0() { // from class: eh0.h
        public final Object invoke() {
            return g2.x();
        }
    }, 1, (Object) null);
    private static final k1.g2<e> l = b0.h((l3) null, new Function0() { // from class: eh0.i
        public final Object invoke() {
            return g2.v();
        }
    }, 1, (Object) null);
    private static final k1.g2<n> m = b0.h((l3) null, new Function0() { // from class: eh0.j
        public final Object invoke() {
            return g2.s();
        }
    }, 1, (Object) null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final i0 A() {
        throw new IllegalStateException("No local MarkdownTypography");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a B() {
        return new a() { // from class: eh0.g
            @Override // kotlin.a
            public final String a(no0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
                return g2.C(aVar, charSequence, i2, i3, i4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String C(no0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return (i3 + i2) + ". ";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l0 D() {
        throw new IllegalStateException("CompositionLocal ReferenceLinkHandler not present");
    }

    public static final k1.g2<a> E() {
        return a;
    }

    public static final k1.g2<l> F() {
        return h;
    }

    public static final k1.g2<n> G() {
        return m;
    }

    public static final k1.g2<q> H() {
        return j;
    }

    public static final k1.g2<u> I() {
        return d;
    }

    public static final k1.g2<e> J() {
        return l;
    }

    public static final k1.g2<v> K() {
        return g;
    }

    public static final k1.g2<x> L() {
        return k;
    }

    public static final k1.g2<c0> M() {
        return i;
    }

    public static final k1.g2<e0> N() {
        return f;
    }

    public static final k1.g2<i0> O() {
        return e;
    }

    public static final k1.g2<a> P() {
        return b;
    }

    public static final k1.g2<l0> Q() {
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a p() {
        return new a() { // from class: eh0.f
            @Override // kotlin.a
            public final String a(no0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
                return g2.q(aVar, charSequence, i2, i3, i4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(no0.a aVar, CharSequence charSequence, int i2, int i3, int i4) {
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
        return new C0085h(MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 z() {
        throw new IllegalStateException("No local Padding");
    }
}
