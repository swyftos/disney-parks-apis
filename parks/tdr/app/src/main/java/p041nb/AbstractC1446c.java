package p041nb;

import Ua.s;
import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p028jb.d;
import p028jb.f;
import p028jb.m;
import p028jb.n;
import p031kb.c;
import p031kb.e;
import p032kotlin.KotlinNothingValueException;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.AbstractC1365b;
import p035lb.AbstractC1392o0;
import p038mb.A;
import p038mb.AbstractC1415b;
import p038mb.C;
import p038mb.C1416c;
import p038mb.JsonConfiguration;
import p038mb.g;
import p038mb.h;
import p038mb.i;
import p038mb.t;
import p038mb.x;

/* JADX INFO: renamed from: nb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J#\u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0007H$¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010.\u001a\u00020!H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u0002042\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u0002072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020/2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020?2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020B2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020E2\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010H\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0014¢\u0006\u0004\bH\u0010\u0016J\u001f\u0010K\u001a\u00020J2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010I\u001a\u00020!H\u0014¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020J2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010O\u001a\u0004\bP\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0004X\u0085\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_\u0082\u0001\u0003abc¨\u0006d"}, d2 = {"Lnb/c;", "Llb/o0;", "Lmb/g;", "Lmb/b;", "json", "Lmb/h;", "value", "", "polymorphicDiscriminator", "<init>", "(Lmb/b;Lmb/h;Ljava/lang/String;)V", "Lmb/C;", "literal", "primitive", "tag", "", "C0", "(Lmb/C;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "n0", "()Lmb/h;", "currentTag", "B0", "(Ljava/lang/String;)Ljava/lang/String;", "l", "T", "Lhb/a;", "deserializer", "r", "(Lhb/a;)Ljava/lang/Object;", "parentName", "childName", "f0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljb/f;", "descriptor", "Lkb/c;", "a", "(Ljb/f;)Lkb/c;", "Lza/G;", "d", "(Ljb/f;)V", "", "G", "()Z", "m0", "(Ljava/lang/String;)Lmb/h;", "enumDescriptor", "", "s0", "(Ljava/lang/String;Ljb/f;)I", "o0", "(Ljava/lang/String;)Z", "", "p0", "(Ljava/lang/String;)B", "", "x0", "(Ljava/lang/String;)S", "v0", "(Ljava/lang/String;)I", "", "w0", "(Ljava/lang/String;)J", "", "t0", "(Ljava/lang/String;)F", "", "r0", "(Ljava/lang/String;)D", "", "q0", "(Ljava/lang/String;)C", "y0", "inlineDescriptor", "Lkb/e;", "u0", "(Ljava/lang/String;Ljb/f;)Lkb/e;", "A", "(Ljb/f;)Lkb/e;", "Lmb/b;", "c", "()Lmb/b;", "e", "Lmb/h;", "A0", "f", "Ljava/lang/String;", "z0", "()Ljava/lang/String;", "Lmb/f;", "g", "Lmb/f;", "configuration", "Lob/c;", "b", "()Lob/c;", "serializersModule", "Lnb/v;", "Lnb/y;", "Lnb/z;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
abstract class AbstractC1446c extends AbstractC1392o0 implements g {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AbstractC1415b json;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final h value;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String polymorphicDiscriminator;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    protected final JsonConfiguration configuration;

    public /* synthetic */ AbstractC1446c(AbstractC1415b abstractC1415b, h hVar, String str, C1338k c1338k) {
        this(abstractC1415b, hVar, str);
    }

    private final Void C0(C literal, String primitive, String tag) {
        StringBuilder sb2;
        String str;
        if (s.N(primitive, "i", false, 2, null)) {
            sb2 = new StringBuilder();
            str = "an ";
        } else {
            sb2 = new StringBuilder();
            str = "a ";
        }
        sb2.append(str);
        sb2.append(primitive);
        throw r.e(-1, "Failed to parse literal '" + literal + "' as " + sb2.toString() + " value at element: " + B0(tag), n0().toString());
    }

    @Override // p035lb.Z0, p031kb.e
    public e A(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return Z() != null ? super.A(descriptor) : new v(getJson(), A0(), this.polymorphicDiscriminator).A(descriptor);
    }

    public abstract h A0();

    public final String B0(String currentTag) {
        C1346t.f(currentTag, "currentTag");
        return j0() + '.' + currentTag;
    }

    @Override // p031kb.e
    public boolean G() {
        return !(n0() instanceof x);
    }

    @Override // p031kb.e
    public c a(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        h hVarN0 = n0();
        m kind = descriptor.getKind();
        if (C1346t.a(kind, n.b.a) || (kind instanceof d)) {
            AbstractC1415b json = getJson();
            String serialName = descriptor.getSerialName();
            if (hVarN0 instanceof C1416c) {
                return new z(json, (C1416c) hVarN0);
            }
            throw r.e(-1, "Expected " + O.b(C1416c.class).getSimpleName() + ", but had " + O.b(hVarN0.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + j0(), hVarN0.toString());
        }
        if (!C1346t.a(kind, n.c.a)) {
            AbstractC1415b json2 = getJson();
            String serialName2 = descriptor.getSerialName();
            if (hVarN0 instanceof A) {
                return new y(json2, (A) hVarN0, this.polymorphicDiscriminator, null, 8, null);
            }
            throw r.e(-1, "Expected " + O.b(A.class).getSimpleName() + ", but had " + O.b(hVarN0.getClass()).getSimpleName() + " as the serialized body of " + serialName2 + " at element: " + j0(), hVarN0.toString());
        }
        AbstractC1415b json3 = getJson();
        f fVarA = M.a(descriptor.g(0), json3.getSerializersModule());
        m kind2 = fVarA.getKind();
        if ((kind2 instanceof p028jb.e) || C1346t.a(kind2, m.b.a)) {
            AbstractC1415b json4 = getJson();
            String serialName3 = descriptor.getSerialName();
            if (hVarN0 instanceof A) {
                return new A(json4, (A) hVarN0);
            }
            throw r.e(-1, "Expected " + O.b(A.class).getSimpleName() + ", but had " + O.b(hVarN0.getClass()).getSimpleName() + " as the serialized body of " + serialName3 + " at element: " + j0(), hVarN0.toString());
        }
        if (!json3.getConfiguration().getAllowStructuredMapKeys()) {
            throw r.c(fVarA);
        }
        AbstractC1415b json5 = getJson();
        String serialName4 = descriptor.getSerialName();
        if (hVarN0 instanceof C1416c) {
            return new z(json5, (C1416c) hVarN0);
        }
        throw r.e(-1, "Expected " + O.b(C1416c.class).getSimpleName() + ", but had " + O.b(hVarN0.getClass()).getSimpleName() + " as the serialized body of " + serialName4 + " at element: " + j0(), hVarN0.toString());
    }

    @Override // p031kb.c
    /* JADX INFO: renamed from: b */
    public p044ob.c getSerializersModule() {
        return getJson().getSerializersModule();
    }

    @Override // p038mb.g
    /* JADX INFO: renamed from: c, reason: from getter */
    public AbstractC1415b getJson() {
        return this.json;
    }

    public void d(f descriptor) {
        C1346t.f(descriptor, "descriptor");
    }

    @Override // p035lb.AbstractC1392o0
    protected String f0(String parentName, String childName) {
        C1346t.f(parentName, "parentName");
        C1346t.f(childName, "childName");
        return childName;
    }

    @Override // p038mb.g
    public h l() {
        return n0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract h m0(String tag);

    protected final h n0() {
        h hVarM0;
        String strZ = Z();
        return (strZ == null || (hVarM0 = m0(strZ)) == null) ? A0() : hVarM0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public boolean O(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                Boolean boolC = i.c(c);
                if (boolC != null) {
                    return boolC.booleanValue();
                }
                C0(c, "boolean", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(c, "boolean", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of boolean at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public byte P(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                long jI = i.i(c);
                Byte bValueOf = (-128 > jI || jI > 127) ? null : Byte.valueOf((byte) jI);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                C0(c, "byte", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(c, "byte", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of byte at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public char Q(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                return s.g1(c.getContent());
            } catch (IllegalArgumentException unused) {
                C0(c, "char", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of char at element: " + B0(tag), hVarM0.toString());
    }

    @Override // p031kb.e
    public <T> T r(a<? extends T> deserializer) {
        C cG;
        C1346t.f(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC1365b) || getJson().getConfiguration().getUseArrayPolymorphism()) {
            return deserializer.deserialize(this);
        }
        AbstractC1365b abstractC1365b = (AbstractC1365b) deserializer;
        String strC = C.c(abstractC1365b.getDescriptor(), getJson());
        h hVarL = l();
        String serialName = abstractC1365b.getDescriptor().getSerialName();
        if (hVarL instanceof A) {
            A a = (A) hVarL;
            h hVar = (h) a.get(strC);
            try {
                a aVarA = p022hb.g.a((AbstractC1365b) deserializer, this, (hVar == null || (cG = i.g(hVar)) == null) ? null : i.d(cG));
                C1346t.d(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return (T) K.a(getJson(), strC, a, aVarA);
            } catch (SerializationException e) {
                String message = e.getMessage();
                C1346t.c(message);
                throw r.e(-1, message, a.toString());
            }
        }
        throw r.e(-1, "Expected " + O.b(A.class).getSimpleName() + ", but had " + O.b(hVarL.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + j0(), hVarL.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public double R(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                double dE = i.e(c);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues()) {
                    return dE;
                }
                if (Double.isInfinite(dE) || Double.isNaN(dE)) {
                    throw r.a(Double.valueOf(dE), tag, n0().toString());
                }
                return dE;
            } catch (IllegalArgumentException unused) {
                C0(c, "double", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of double at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public int S(String tag, f enumDescriptor) {
        C1346t.f(tag, "tag");
        C1346t.f(enumDescriptor, "enumDescriptor");
        AbstractC1415b json = getJson();
        h hVarM0 = m0(tag);
        String serialName = enumDescriptor.getSerialName();
        if (hVarM0 instanceof C) {
            return t.k(enumDescriptor, json, ((C) hVarM0).getContent(), null, 4, null);
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public float T(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                float f = i.f(c);
                if (getJson().getConfiguration().getAllowSpecialFloatingPointValues()) {
                    return f;
                }
                if (Float.isInfinite(f) || Float.isNaN(f)) {
                    throw r.a(Float.valueOf(f), tag, n0().toString());
                }
                return f;
            } catch (IllegalArgumentException unused) {
                C0(c, "float", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of float at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public e U(String tag, f inlineDescriptor) {
        C1346t.f(tag, "tag");
        C1346t.f(inlineDescriptor, "inlineDescriptor");
        if (!F.b(inlineDescriptor)) {
            return super.U(tag, inlineDescriptor);
        }
        AbstractC1415b json = getJson();
        h hVarM0 = m0(tag);
        String serialName = inlineDescriptor.getSerialName();
        if (hVarM0 instanceof C) {
            return new p(H.a(json, ((C) hVarM0).getContent()), getJson());
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public int V(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                long jI = i.i(c);
                Integer numValueOf = (-2147483648L > jI || jI > 2147483647L) ? null : Integer.valueOf((int) jI);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                C0(c, "int", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(c, "int", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of int at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public long W(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                return i.i(c);
            } catch (IllegalArgumentException unused) {
                C0(c, "long", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of long at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public short X(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (hVarM0 instanceof C) {
            C c = (C) hVarM0;
            try {
                long jI = i.i(c);
                Short shValueOf = (-32768 > jI || jI > 32767) ? null : Short.valueOf((short) jI);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                C0(c, "short", tag);
                throw new KotlinNothingValueException();
            } catch (IllegalArgumentException unused) {
                C0(c, "short", tag);
                throw new KotlinNothingValueException();
            }
        }
        throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of short at element: " + B0(tag), hVarM0.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p035lb.Z0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public String Y(String tag) {
        C1346t.f(tag, "tag");
        h hVarM0 = m0(tag);
        if (!(hVarM0 instanceof C)) {
            throw r.e(-1, "Expected " + O.b(C.class).getSimpleName() + ", but had " + O.b(hVarM0.getClass()).getSimpleName() + " as the serialized body of string at element: " + B0(tag), hVarM0.toString());
        }
        C c = (C) hVarM0;
        if (!(c instanceof t)) {
            throw r.e(-1, "Expected string value for a non-null key '" + tag + "', got null literal instead at element: " + B0(tag), n0().toString());
        }
        t tVar = (t) c;
        if (tVar.getIsString() || getJson().getConfiguration().getIsLenient()) {
            return tVar.getContent();
        }
        throw r.e(-1, "String literal for key '" + tag + "' should be quoted at element: " + B0(tag) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", n0().toString());
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    protected final String getPolymorphicDiscriminator() {
        return this.polymorphicDiscriminator;
    }

    public /* synthetic */ AbstractC1446c(AbstractC1415b abstractC1415b, h hVar, String str, int i, C1338k c1338k) {
        this(abstractC1415b, hVar, (i & 4) != 0 ? null : str, null);
    }

    private AbstractC1446c(AbstractC1415b abstractC1415b, h hVar, String str) {
        this.json = abstractC1415b;
        this.value = hVar;
        this.polymorphicDiscriminator = str;
        this.configuration = getJson().getConfiguration();
    }
}
