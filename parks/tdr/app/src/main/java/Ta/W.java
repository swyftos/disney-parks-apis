package Ta;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001f\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0003\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000e\u0010\r\u001a)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u000f*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0012\u0010\r\u001a?\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010\u0015\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u0013j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0002*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0019\u001a\u00028\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b \u0010\u001e\u001aC\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010 *\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010!\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\t¢\u0006\u0004\b\"\u0010\r\u001a=\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010 *\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b#\u0010\r\u001aC\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010 *\u00020\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\t¢\u0006\u0004\b$\u0010\r\u001a=\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010%*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0004\b'\u0010\r\u001a\u001d\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b(\u0010)\u001a.\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010*\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b+\u0010,\u001a4\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0086\u0002¢\u0006\u0004\b/\u00100\u001a4\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b%\u00101\u001a}\u0010;\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010\u0010*\u000602j\u0002`3*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00104\u001a\u00028\u00012\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u0002052\b\b\u0002\u00108\u001a\u0002052\b\b\u0002\u00109\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u0002052\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000205\u0018\u00010\t¢\u0006\u0004\b;\u0010<\u001ag\u0010>\u001a\u00020=\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u00106\u001a\u0002052\b\b\u0002\u00107\u001a\u0002052\b\b\u0002\u00108\u001a\u0002052\b\b\u0002\u00109\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u0002052\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000205\u0018\u00010\t¢\u0006\u0004\b>\u0010?\u001a#\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"T", "LTa/j;", "C", "(LTa/j;)Ljava/lang/Object;", "H", "", "n", "x", "(LTa/j;I)LTa/j;", "Lkotlin/Function1;", "", "predicate", "y", "(LTa/j;LKa/l;)LTa/j;", "z", "", "A", "(LTa/j;)LTa/j;", "O", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "N", "(LTa/j;Ljava/util/Comparator;)LTa/j;", "", "destination", "P", "(LTa/j;Ljava/util/Collection;)Ljava/util/Collection;", "", "Q", "(LTa/j;)Ljava/util/List;", "", "R", "transform", "D", "I", "J", "K", "selector", "w", "v", "(LTa/j;)I", "element", "M", "(LTa/j;Ljava/lang/Object;)LTa/j;", "", "elements", "L", "(LTa/j;Ljava/lang/Iterable;)LTa/j;", "(LTa/j;LTa/j;)LTa/j;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "E", "(LTa/j;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/Appendable;", "", "F", "(LTa/j;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;LKa/l;)Ljava/lang/String;", "u", "(LTa/j;)Ljava/lang/Iterable;", "kotlin-stdlib"}, k = 5, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 49, xs = "kotlin/sequences/SequencesKt")
public class w extends u {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ta/w$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Iterable<T>, La.a {
        final /* synthetic */ j a;

        public a(j jVar) {
            this.a = jVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.a.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    /* synthetic */ class b<R> extends C1344q implements Ka.l<j<? extends R>, Iterator<? extends R>> {
        public static final b a = new b();

        b() {
            super(1, j.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> invoke(j<? extends R> p0) {
            C1346t.f(p0, "p0");
            return p0.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ta/w$c", "LTa/j;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements j<T> {
        final /* synthetic */ j<T> a;
        final /* synthetic */ Comparator<? super T> b;

        /* JADX WARN: Multi-variable type inference failed */
        c(j<? extends T> jVar, Comparator<? super T> comparator) {
            this.a = jVar;
            this.b = comparator;
        }

        @Override // Ta.j
        public Iterator<T> iterator() {
            List listR = w.R(this.a);
            C1321q.A(listR, this.b);
            return listR.iterator();
        }
    }

    public static <T> j<T> A(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        j<T> jVarZ = z(jVar, new Ka.l() { // from class: Ta.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(w.B(obj));
            }
        });
        C1346t.d(jVarZ, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return jVarZ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(Object obj) {
        return obj == null;
    }

    public static <T> T C(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        Iterator<? extends T> it = jVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static <T, R> j<R> D(j<? extends T> jVar, Ka.l<? super T, ? extends j<? extends R>> transform) {
        C1346t.f(jVar, "<this>");
        C1346t.f(transform, "transform");
        return new h(jVar, transform, b.a);
    }

    public static final <T, A extends Appendable> A E(j<? extends T> jVar, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, Ka.l<? super T, ? extends CharSequence> lVar) throws IOException {
        C1346t.f(jVar, "<this>");
        C1346t.f(buffer, "buffer");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (T t : jVar) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Ua.s.a(buffer, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static final <T> String F(j<? extends T> jVar, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence truncated, Ka.l<? super T, ? extends CharSequence> lVar) {
        C1346t.f(jVar, "<this>");
        C1346t.f(separator, "separator");
        C1346t.f(prefix, "prefix");
        C1346t.f(postfix, "postfix");
        C1346t.f(truncated, "truncated");
        return ((StringBuilder) E(jVar, new StringBuilder(), separator, prefix, postfix, i, truncated, lVar)).toString();
    }

    public static /* synthetic */ String G(j jVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Ka.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        Ka.l lVar2 = lVar;
        return F(jVar, charSequence, charSequence2, charSequence3, i, charSequence5, lVar2);
    }

    public static <T> T H(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        Iterator<? extends T> it = jVar.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static <T, R> j<R> I(j<? extends T> jVar, Ka.l<? super T, ? extends R> transform) {
        C1346t.f(jVar, "<this>");
        C1346t.f(transform, "transform");
        return new y(jVar, transform);
    }

    public static <T, R> j<R> J(j<? extends T> jVar, Ka.l<? super T, ? extends R> transform) {
        C1346t.f(jVar, "<this>");
        C1346t.f(transform, "transform");
        return A(new y(jVar, transform));
    }

    public static <T> j<T> K(j<? extends T> jVar, j<? extends T> elements) {
        C1346t.f(jVar, "<this>");
        C1346t.f(elements, "elements");
        return t.j(t.s(jVar, elements));
    }

    public static <T> j<T> L(j<? extends T> jVar, Iterable<? extends T> elements) {
        C1346t.f(jVar, "<this>");
        C1346t.f(elements, "elements");
        return t.j(t.s(jVar, C1321q.Y(elements)));
    }

    public static <T> j<T> M(j<? extends T> jVar, T t) {
        C1346t.f(jVar, "<this>");
        return t.j(t.s(jVar, t.s(t)));
    }

    public static <T> j<T> N(j<? extends T> jVar, Comparator<? super T> comparator) {
        C1346t.f(jVar, "<this>");
        C1346t.f(comparator, "comparator");
        return new c(jVar, comparator);
    }

    public static <T> j<T> O(j<? extends T> jVar, Ka.l<? super T, Boolean> predicate) {
        C1346t.f(jVar, "<this>");
        C1346t.f(predicate, "predicate");
        return new x(jVar, predicate);
    }

    public static final <T, C extends Collection<? super T>> C P(j<? extends T> jVar, C destination) {
        C1346t.f(jVar, "<this>");
        C1346t.f(destination, "destination");
        Iterator<? extends T> it = jVar.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static <T> List<T> Q(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        Iterator<? extends T> it = jVar.iterator();
        if (!it.hasNext()) {
            return C1321q.k();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return C1321q.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static <T> List<T> R(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        return (List) P(jVar, new ArrayList());
    }

    public static <T> Iterable<T> u(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        return new a(jVar);
    }

    public static <T> int v(j<? extends T> jVar) {
        C1346t.f(jVar, "<this>");
        Iterator<? extends T> it = jVar.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                C1321q.t();
            }
        }
        return i;
    }

    public static <T, K> j<T> w(j<? extends T> jVar, Ka.l<? super T, ? extends K> selector) {
        C1346t.f(jVar, "<this>");
        C1346t.f(selector, "selector");
        return new Ta.c(jVar, selector);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> j<T> x(j<? extends T> jVar, int i) {
        C1346t.f(jVar, "<this>");
        if (i >= 0) {
            if (i == 0) {
                return jVar;
            }
            return jVar instanceof e ? ((e) jVar).a(i) : new d(jVar, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static <T> j<T> y(j<? extends T> jVar, Ka.l<? super T, Boolean> predicate) {
        C1346t.f(jVar, "<this>");
        C1346t.f(predicate, "predicate");
        return new g(jVar, true, predicate);
    }

    public static <T> j<T> z(j<? extends T> jVar, Ka.l<? super T, Boolean> predicate) {
        C1346t.f(jVar, "<this>");
        C1346t.f(predicate, "predicate");
        return new g(jVar, false, predicate);
    }
}
