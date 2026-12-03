package p035lb;

import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p028jb.f;
import p031kb.c;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00028\u0000*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\rH\u0014¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J3\u00105\u001a\u00028\u0001\"\n\b\u0001\u0010!*\u0004\u0018\u00010\u00012\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00032\u0006\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0015¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0018¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000e¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u001d¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020 ¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020#¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020&¢\u0006\u0004\bK\u0010LJ\r\u0010\u0007\u001a\u00020)¢\u0006\u0004\b\u0007\u0010MJ\u0015\u0010N\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\r¢\u0006\u0004\bN\u0010OJ\u001d\u0010P\u001a\u00020\u00122\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\u00020\u00152\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bR\u0010SJ\u001d\u0010T\u001a\u00020\u00182\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bT\u0010UJ\u001d\u0010V\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bV\u0010WJ\u001d\u0010X\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020 2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J\u001d\u0010\\\u001a\u00020#2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\\\u0010]J\u001d\u0010^\u001a\u00020&2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b^\u0010_J\u001d\u0010`\u001a\u00020)2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b`\u0010aJ\u001d\u0010b\u001a\u00020\u00032\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bb\u0010cJA\u0010d\u001a\u00028\u0001\"\n\b\u0001\u0010!*\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bd\u0010eJC\u0010f\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010!*\u00020\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bf\u0010eJ\u0017\u0010i\u001a\u00020h2\u0006\u0010g\u001a\u00028\u0000H\u0004¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00028\u0000H\u0004¢\u0006\u0004\bk\u0010lR*\u0010s\u001a\u0012\u0012\u0004\u0012\u00028\u00000mj\b\u0012\u0004\u0012\u00028\u0000`n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u0016\u0010v\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010w\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bu\u0010l¨\u0006x"}, d2 = {"Llb/Z0;", "", "Tag", "Lkb/e;", "Lkb/c;", "<init>", "()V", "E", "tag", "Lkotlin/Function0;", "block", "e0", "(Ljava/lang/Object;LKa/a;)Ljava/lang/Object;", "Ljb/f;", "", "index", "a0", "(Ljb/f;I)Ljava/lang/Object;", "", "O", "(Ljava/lang/Object;)Z", "", "P", "(Ljava/lang/Object;)B", "", "X", "(Ljava/lang/Object;)S", "V", "(Ljava/lang/Object;)I", "", "W", "(Ljava/lang/Object;)J", "", "T", "(Ljava/lang/Object;)F", "", "R", "(Ljava/lang/Object;)D", "", "Q", "(Ljava/lang/Object;)C", "", "Y", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", "S", "(Ljava/lang/Object;Ljb/f;)I", "inlineDescriptor", "U", "(Ljava/lang/Object;Ljb/f;)Lkb/e;", "Lhb/a;", "deserializer", "previousValue", "N", "(Lhb/a;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", "A", "(Ljb/f;)Lkb/e;", "", "o", "()Ljava/lang/Void;", "B", "()Z", "H", "()B", "v", "()S", "m", "()I", "p", "()J", "w", "()F", "y", "()D", "C", "()C", "()Ljava/lang/String;", "f", "(Ljb/f;)I", "k", "(Ljb/f;I)Z", "e", "(Ljb/f;I)B", "F", "(Ljb/f;I)S", "I", "(Ljb/f;I)I", "i", "(Ljb/f;I)J", "n", "(Ljb/f;I)F", "z", "(Ljb/f;I)D", "j", "(Ljb/f;I)C", "x", "(Ljb/f;I)Ljava/lang/String;", "g", "(Ljb/f;I)Lkb/e;", "D", "(Ljb/f;ILhb/a;Ljava/lang/Object;)Ljava/lang/Object;", "s", "name", "Lza/G;", "d0", "(Ljava/lang/Object;)V", "c0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "b0", "()Ljava/util/ArrayList;", "tagStack", "c", "Z", "flag", "currentTagOrNull", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class Z0<Tag> implements e, c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList<Tag> tagStack = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean flag;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object L(Z0 z0, a aVar, Object obj) {
        return (aVar.getDescriptor().b() || z0.G()) ? z0.N(aVar, obj) : z0.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object M(Z0 z0, a aVar, Object obj) {
        return z0.N(aVar, obj);
    }

    private final <E> E e0(Tag tag, Ka.a<? extends E> block) {
        d0(tag);
        E eInvoke = block.invoke();
        if (!this.flag) {
            c0();
        }
        this.flag = false;
        return eInvoke;
    }

    @Override // p031kb.e
    public e A(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return U(c0(), descriptor);
    }

    @Override // p031kb.e
    public final boolean B() {
        return O(c0());
    }

    @Override // p031kb.e
    public final char C() {
        return Q(c0());
    }

    @Override // p031kb.c
    public final <T> T D(f descriptor, int index, final a<? extends T> deserializer, final T previousValue) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(deserializer, "deserializer");
        return (T) e0(a0(descriptor, index), new Ka.a() { // from class: lb.X0
            @Override // Ka.a
            public final Object invoke() {
                return Z0.M(this.a, deserializer, previousValue);
            }
        });
    }

    @Override // p031kb.e
    public final String E() {
        return Y(c0());
    }

    @Override // p031kb.c
    public final short F(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return X(a0(descriptor, index));
    }

    @Override // p031kb.e
    public final byte H() {
        return P(c0());
    }

    @Override // p031kb.c
    public final int I(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return V(a0(descriptor, index));
    }

    protected <T> T N(a<? extends T> deserializer, T previousValue) {
        C1346t.f(deserializer, "deserializer");
        return (T) r(deserializer);
    }

    protected abstract boolean O(Tag tag);

    protected abstract byte P(Tag tag);

    protected abstract char Q(Tag tag);

    protected abstract double R(Tag tag);

    protected abstract int S(Tag tag, f enumDescriptor);

    protected abstract float T(Tag tag);

    protected e U(Tag tag, f inlineDescriptor) {
        C1346t.f(inlineDescriptor, "inlineDescriptor");
        d0(tag);
        return this;
    }

    protected abstract int V(Tag tag);

    protected abstract long W(Tag tag);

    protected abstract short X(Tag tag);

    protected abstract String Y(Tag tag);

    protected final Tag Z() {
        return (Tag) C1321q.z0(this.tagStack);
    }

    protected abstract Tag a0(f fVar, int i);

    public final ArrayList<Tag> b0() {
        return this.tagStack;
    }

    protected final Tag c0() {
        ArrayList<Tag> arrayList = this.tagStack;
        Tag tagRemove = arrayList.remove(C1321q.m(arrayList));
        this.flag = true;
        return tagRemove;
    }

    protected final void d0(Tag name) {
        this.tagStack.add(name);
    }

    @Override // p031kb.c
    public final byte e(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return P(a0(descriptor, index));
    }

    @Override // p031kb.e
    public final int f(f enumDescriptor) {
        C1346t.f(enumDescriptor, "enumDescriptor");
        return S(c0(), enumDescriptor);
    }

    @Override // p031kb.c
    public final e g(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return U(a0(descriptor, index), descriptor.g(index));
    }

    @Override // p031kb.c
    public final long i(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return W(a0(descriptor, index));
    }

    @Override // p031kb.c
    public final char j(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return Q(a0(descriptor, index));
    }

    @Override // p031kb.c
    public final boolean k(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return O(a0(descriptor, index));
    }

    @Override // p031kb.e
    public final int m() {
        return V(c0());
    }

    @Override // p031kb.c
    public final float n(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return T(a0(descriptor, index));
    }

    @Override // p031kb.e
    public final Void o() {
        return null;
    }

    @Override // p031kb.e
    public final long p() {
        return W(c0());
    }

    @Override // p031kb.c
    public final <T> T s(f descriptor, int index, final a<? extends T> deserializer, final T previousValue) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(deserializer, "deserializer");
        return (T) e0(a0(descriptor, index), new Ka.a() { // from class: lb.Y0
            @Override // Ka.a
            public final Object invoke() {
                return Z0.L(this.a, deserializer, previousValue);
            }
        });
    }

    @Override // p031kb.e
    public final short v() {
        return X(c0());
    }

    @Override // p031kb.e
    public final float w() {
        return T(c0());
    }

    @Override // p031kb.c
    public final String x(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return Y(a0(descriptor, index));
    }

    @Override // p031kb.e
    public final double y() {
        return R(c0());
    }

    @Override // p031kb.c
    public final double z(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return R(a0(descriptor, index));
    }
}
