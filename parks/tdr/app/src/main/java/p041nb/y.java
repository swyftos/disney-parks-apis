package p041nb;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p028jb.d;
import p028jb.f;
import p028jb.m;
import p031kb.c;
import p032kotlin.Metadata;
import p032kotlin.collections.M;
import p032kotlin.collections.U;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.O;
import p035lb.X;
import p038mb.A;
import p038mb.AbstractC1415b;
import p038mb.C;
import p038mb.E;
import p038mb.h;
import p038mb.i;
import p038mb.x;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lnb/y;", "Lnb/c;", "Lmb/b;", "json", "Lmb/A;", "value", "", "polymorphicDiscriminator", "Ljb/f;", "polyDescriptor", "<init>", "(Lmb/b;Lmb/A;Ljava/lang/String;Ljb/f;)V", "descriptor", "", "index", "tag", "", "E0", "(Ljb/f;ILjava/lang/String;)Z", "D0", "(Ljb/f;I)Z", "u", "(Ljb/f;)I", "G", "()Z", "g0", "(Ljb/f;I)Ljava/lang/String;", "Lmb/h;", "m0", "(Ljava/lang/String;)Lmb/h;", "Lkb/c;", "a", "(Ljb/f;)Lkb/c;", "Lza/G;", "d", "(Ljb/f;)V", "h", "Lmb/A;", "F0", "()Lmb/A;", "i", "Ljb/f;", "j", "I", "position", "k", "Z", "forceNull", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
class y extends AbstractC1446c {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final A value;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final f polyDescriptor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean forceNull;

    public /* synthetic */ y(AbstractC1415b abstractC1415b, A a, String str, f fVar, int i, C1338k c1338k) {
        this(abstractC1415b, a, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : fVar);
    }

    private final boolean D0(f descriptor, int index) {
        boolean z = (getJson().getConfiguration().getExplicitNulls() || descriptor.i(index) || !descriptor.g(index).b()) ? false : true;
        this.forceNull = z;
        return z;
    }

    private final boolean E0(f descriptor, int index, String tag) {
        AbstractC1415b json = getJson();
        boolean zI = descriptor.i(index);
        f fVarG = descriptor.g(index);
        if (zI && !fVarG.b() && (m0(tag) instanceof x)) {
            return true;
        }
        if (!C1346t.a(fVarG.getKind(), m.b.a) || (fVarG.b() && (m0(tag) instanceof x))) {
            return false;
        }
        h hVarM0 = m0(tag);
        C c = hVarM0 instanceof C ? (C) hVarM0 : null;
        String strD = c != null ? i.d(c) : null;
        if (strD == null) {
            return false;
        }
        return t.i(fVarG, json, strD) == -3 && (zI || (!json.getConfiguration().getExplicitNulls() && fVarG.b()));
    }

    @Override // p041nb.AbstractC1446c
    /* JADX INFO: renamed from: F0, reason: from getter and merged with bridge method [inline-methods] */
    public A getValue() {
        return this.value;
    }

    @Override // p041nb.AbstractC1446c, p031kb.e
    public boolean G() {
        return !this.forceNull && super.G();
    }

    @Override // p041nb.AbstractC1446c, p031kb.e
    public c a(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        if (descriptor != this.polyDescriptor) {
            return super.a(descriptor);
        }
        AbstractC1415b json = getJson();
        h hVarN0 = n0();
        String serialName = this.polyDescriptor.getSerialName();
        if (hVarN0 instanceof A) {
            return new y(json, (A) hVarN0, getPolymorphicDiscriminator(), this.polyDescriptor);
        }
        throw r.e(-1, "Expected " + O.b(A.class).getSimpleName() + ", but had " + O.b(hVarN0.getClass()).getSimpleName() + " as the serialized body of " + serialName + " at element: " + j0(), hVarN0.toString());
    }

    @Override // p041nb.AbstractC1446c, p031kb.c
    public void d(f descriptor) {
        Set<String> setJ;
        C1346t.f(descriptor, "descriptor");
        if (t.m(descriptor, getJson()) || (descriptor.getKind() instanceof d)) {
            return;
        }
        t.n(descriptor, getJson());
        if (this.configuration.getUseAlternativeNames()) {
            Set<String> setA = X.a(descriptor);
            Map map = (Map) E.a(getJson()).a(descriptor, t.g());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = U.d();
            }
            setJ = U.j(setA, setKeySet);
        } else {
            setJ = X.a(descriptor);
        }
        for (String str : A0().keySet()) {
            if (!setJ.contains(str) && !C1346t.a(str, getPolymorphicDiscriminator())) {
                throw r.d(-1, "Encountered an unknown key '" + str + "' at element: " + j0() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) r.i(A0().toString(), 0, 1, null)));
            }
        }
    }

    @Override // p035lb.AbstractC1392o0
    protected String g0(f descriptor, int index) {
        Object next;
        C1346t.f(descriptor, "descriptor");
        t.n(descriptor, getJson());
        String strE = descriptor.e(index);
        if (!this.configuration.getUseAlternativeNames() || A0().keySet().contains(strE)) {
            return strE;
        }
        Map<String, Integer> mapE = t.e(getJson(), descriptor);
        Iterator<T> it = A0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = mapE.get((String) next);
            if (num != null && num.intValue() == index) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p041nb.AbstractC1446c
    public h m0(String tag) {
        C1346t.f(tag, "tag");
        return (h) M.i(A0(), tag);
    }

    public int u(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            int i = this.position;
            this.position = i + 1;
            String strA0 = a0(descriptor, i);
            int i2 = this.position - 1;
            this.forceNull = false;
            if (A0().containsKey(strA0) || D0(descriptor, i2)) {
                if (!this.configuration.getCoerceInputValues() || !E0(descriptor, i2, strA0)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AbstractC1415b json, A value, String str, f fVar) {
        super(json, value, str, null);
        C1346t.f(json, "json");
        C1346t.f(value, "value");
        this.value = value;
        this.polyDescriptor = fVar;
    }
}
