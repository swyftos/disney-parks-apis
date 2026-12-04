package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.g;
import p022hb.j;
import p028jb.f;
import p028jb.m;
import p028jb.n;
import p031kb.b;
import p031kb.d;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p035lb.AbstractC1365b;
import p038mb.AbstractC1415b;
import p038mb.EnumC1414a;
import p038mb.JsonConfiguration;
import p038mb.r;
import p044ob.c;

/* JADX INFO: compiled from: StreamingJsonEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010!\u001a\u00020\u0013\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010\u001cJA\u0010*\u001a\u00020\u0013\"\b\b\u0000\u0010\u001d*\u00020)2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\u0010 \u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0013H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00132\u0006\u0010 \u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00132\u0006\u0010 \u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010 \u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010 \u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00132\u0006\u0010 \u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00132\u0006\u0010 \u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010J\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010LR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010QR\u001e\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010RR\u001a\u0010W\u001a\u00020S8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bM\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010^R\u0018\u0010a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010^¨\u0006b"}, d2 = {"Lnb/E;", "Lmb/r;", "Lkb/b;", "Lnb/h;", "composer", "Lmb/b;", "json", "Lnb/L;", "mode", "", "modeReuseCache", "<init>", "(Lnb/h;Lmb/b;Lnb/L;[Lmb/r;)V", "Lnb/o;", "output", "(Lnb/o;Lmb/b;Lnb/L;[Lmb/r;)V", "", "discriminator", "serialName", "Lza/G;", "I", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljb/f;", "descriptor", "", "index", "", "m", "(Ljb/f;I)Z", "T", "Lhb/j;", "serializer", "value", "z", "(Lhb/j;Ljava/lang/Object;)V", "Lkb/d;", "a", "(Ljb/f;)Lkb/d;", "d", "(Ljb/f;)V", "H", "", "u", "(Ljb/f;ILhb/j;Ljava/lang/Object;)V", "Lkb/f;", "t", "(Ljb/f;)Lkb/f;", "v", "()V", "y", "(Z)V", "", "h", "(B)V", "", "x", "(S)V", "E", "(I)V", "", "r", "(J)V", "", "A", "(F)V", "", "g", "(D)V", "", "B", "(C)V", "G", "(Ljava/lang/String;)V", "enumDescriptor", "q", "(Ljb/f;I)V", "Lnb/h;", "b", "Lmb/b;", "c", "()Lmb/b;", "Lnb/L;", "[Lmb/r;", "Lob/c;", "e", "Lob/c;", "()Lob/c;", "serializersModule", "Lmb/f;", "f", "Lmb/f;", "configuration", "Z", "forceQuoting", "Ljava/lang/String;", "polymorphicDiscriminator", "i", "polymorphicSerialName", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class E extends b implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C1451h composer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AbstractC1415b json;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final L mode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final r[] modeReuseCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final c serializersModule;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final JsonConfiguration configuration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean forceQuoting;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String polymorphicDiscriminator;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private String polymorphicSerialName;

    /* JADX INFO: compiled from: StreamingJsonEncoder.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[L.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public E(C1451h composer, AbstractC1415b json, L mode, r[] rVarArr) {
        C1346t.f(composer, "composer");
        C1346t.f(json, "json");
        C1346t.f(mode, "mode");
        this.composer = composer;
        this.json = json;
        this.mode = mode;
        this.modeReuseCache = rVarArr;
        this.serializersModule = getJson().getSerializersModule();
        this.configuration = getJson().getConfiguration();
        int iOrdinal = mode.ordinal();
        if (rVarArr != null) {
            r rVar = rVarArr[iOrdinal];
            if (rVar == null && rVar == this) {
                return;
            }
            rVarArr[iOrdinal] = this;
        }
    }

    private final void I(String discriminator, String serialName) {
        this.composer.c();
        G(discriminator);
        this.composer.f(':');
        this.composer.p();
        G(serialName);
    }

    @Override // p031kb.b, p031kb.f
    public void A(float value) {
        if (this.forceQuoting) {
            G(String.valueOf(value));
        } else {
            this.composer.h(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Float.isInfinite(value) || Float.isNaN(value)) {
            throw r.b(Float.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // p031kb.b, p031kb.f
    public void B(char value) {
        G(String.valueOf(value));
    }

    @Override // p031kb.b, p031kb.f
    public void E(int value) {
        if (this.forceQuoting) {
            G(String.valueOf(value));
        } else {
            this.composer.i(value);
        }
    }

    @Override // p031kb.b, p031kb.f
    public void G(String value) {
        C1346t.f(value, "value");
        this.composer.n(value);
    }

    @Override // p031kb.b
    public boolean H(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        int i = a.a[this.mode.ordinal()];
        if (i != 1) {
            boolean z = false;
            if (i != 2) {
                if (i != 3) {
                    if (!this.composer.getWritingFirst()) {
                        this.composer.f(',');
                    }
                    this.composer.c();
                    G(t.h(descriptor, getJson(), index));
                    this.composer.f(':');
                    this.composer.p();
                } else {
                    if (index == 0) {
                        this.forceQuoting = true;
                    }
                    if (index == 1) {
                        this.composer.f(',');
                        this.composer.p();
                        this.forceQuoting = false;
                    }
                }
            } else if (this.composer.getWritingFirst()) {
                this.forceQuoting = true;
                this.composer.c();
            } else {
                if (index % 2 == 0) {
                    this.composer.f(',');
                    this.composer.c();
                    z = true;
                } else {
                    this.composer.f(':');
                    this.composer.p();
                }
                this.forceQuoting = z;
            }
        } else {
            if (!this.composer.getWritingFirst()) {
                this.composer.f(',');
            }
            this.composer.c();
        }
        return true;
    }

    @Override // p031kb.b, p031kb.f
    public d a(f descriptor) {
        r rVar;
        C1346t.f(descriptor, "descriptor");
        L lB = M.b(getJson(), descriptor);
        char c = lB.begin;
        if (c != 0) {
            this.composer.f(c);
            this.composer.b();
        }
        String str = this.polymorphicDiscriminator;
        if (str != null) {
            String serialName = this.polymorphicSerialName;
            if (serialName == null) {
                serialName = descriptor.getSerialName();
            }
            I(str, serialName);
            this.polymorphicDiscriminator = null;
            this.polymorphicSerialName = null;
        }
        if (this.mode == lB) {
            return this;
        }
        r[] rVarArr = this.modeReuseCache;
        return (rVarArr == null || (rVar = rVarArr[lB.ordinal()]) == null) ? new E(this.composer, getJson(), lB, this.modeReuseCache) : rVar;
    }

    @Override // p031kb.f
    /* JADX INFO: renamed from: b, reason: from getter */
    public c getSerializersModule() {
        return this.serializersModule;
    }

    @Override // p038mb.r
    /* JADX INFO: renamed from: c, reason: from getter */
    public AbstractC1415b getJson() {
        return this.json;
    }

    @Override // p031kb.b, p031kb.d
    public void d(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        if (this.mode.end != 0) {
            this.composer.q();
            this.composer.d();
            this.composer.f(this.mode.end);
        }
    }

    @Override // p031kb.b, p031kb.f
    public void g(double value) {
        if (this.forceQuoting) {
            G(String.valueOf(value));
        } else {
            this.composer.g(value);
        }
        if (this.configuration.getAllowSpecialFloatingPointValues()) {
            return;
        }
        if (Double.isInfinite(value) || Double.isNaN(value)) {
            throw r.b(Double.valueOf(value), this.composer.writer.toString());
        }
    }

    @Override // p031kb.b, p031kb.f
    public void h(byte value) {
        if (this.forceQuoting) {
            G(String.valueOf((int) value));
        } else {
            this.composer.e(value);
        }
    }

    @Override // p031kb.d
    public boolean m(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return this.configuration.getEncodeDefaults();
    }

    @Override // p031kb.f
    public void q(f enumDescriptor, int index) {
        C1346t.f(enumDescriptor, "enumDescriptor");
        G(enumDescriptor.e(index));
    }

    @Override // p031kb.b, p031kb.f
    public void r(long value) {
        if (this.forceQuoting) {
            G(String.valueOf(value));
        } else {
            this.composer.j(value);
        }
    }

    @Override // p031kb.b, p031kb.f
    public p031kb.f t(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        if (F.b(descriptor)) {
            C1451h c1453j = this.composer;
            if (!(c1453j instanceof C1453j)) {
                c1453j = new C1453j(c1453j.writer, this.forceQuoting);
            }
            return new E(c1453j, getJson(), this.mode, (r[]) null);
        }
        if (F.a(descriptor)) {
            C1451h c1452i = this.composer;
            if (!(c1452i instanceof C1452i)) {
                c1452i = new C1452i(c1452i.writer, this.forceQuoting);
            }
            return new E(c1452i, getJson(), this.mode, (r[]) null);
        }
        if (this.polymorphicDiscriminator == null) {
            return super.t(descriptor);
        }
        this.polymorphicSerialName = descriptor.getSerialName();
        return this;
    }

    @Override // p031kb.b, p031kb.d
    public <T> void u(f descriptor, int index, j<? super T> serializer, T value) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(serializer, "serializer");
        if (value != null || this.configuration.getExplicitNulls()) {
            super.u(descriptor, index, serializer, value);
        }
    }

    @Override // p031kb.f
    public void v() {
        this.composer.k("null");
    }

    @Override // p031kb.b, p031kb.f
    public void x(short value) {
        if (this.forceQuoting) {
            G(String.valueOf((int) value));
        } else {
            this.composer.l(value);
        }
    }

    @Override // p031kb.b, p031kb.f
    public void y(boolean value) {
        if (this.forceQuoting) {
            G(String.valueOf(value));
        } else {
            this.composer.m(value);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p031kb.f
    public <T> void z(j<? super T> serializer, T value) {
        String strC;
        C1346t.f(serializer, "serializer");
        if (getJson().getConfiguration().getUseArrayPolymorphism()) {
            serializer.serialize(this, value);
            return;
        }
        boolean z = serializer instanceof AbstractC1365b;
        if (!z) {
            int i = C.a.a[getJson().getConfiguration().getClassDiscriminatorMode().ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                m kind = serializer.getDescriptor().getKind();
                strC = (C1346t.a(kind, n.a.a) || C1346t.a(kind, n.d.a)) ? C.c(serializer.getDescriptor(), getJson()) : null;
            }
        } else if (getJson().getConfiguration().getClassDiscriminatorMode() != EnumC1414a.NONE) {
        }
        if (z) {
            AbstractC1365b abstractC1365b = (AbstractC1365b) serializer;
            if (value == 0) {
                throw new IllegalArgumentException(("Value for serializer " + abstractC1365b.getDescriptor() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            j<? super T> jVarB = g.b(abstractC1365b, this, value);
            if (strC != null) {
                C.d(serializer, jVarB, strC);
                C.b(jVarB.getDescriptor().getKind());
            }
            C1346t.d(jVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            serializer = jVarB;
        }
        if (strC != null) {
            String serialName = serializer.getDescriptor().getSerialName();
            this.polymorphicDiscriminator = strC;
            this.polymorphicSerialName = serialName;
        }
        serializer.serialize(this, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public E(o output, AbstractC1415b json, L mode, r[] modeReuseCache) {
        this(C1455l.a(output, json), json, mode, modeReuseCache);
        C1346t.f(output, "output");
        C1346t.f(json, "json");
        C1346t.f(mode, "mode");
        C1346t.f(modeReuseCache, "modeReuseCache");
    }
}
