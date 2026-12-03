package p035lb;

import Ka.a;
import java.lang.Enum;
import java.util.Arrays;
import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p028jb.f;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;
import p079za.l;

/* JADX INFO: compiled from: Enums.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Llb/I;", "", "T", "Lhb/b;", "", "serialName", "", "values", "<init>", "(Ljava/lang/String;[Ljava/lang/Enum;)V", "Ljb/f;", "c", "(Ljava/lang/String;)Ljb/f;", "Lkb/f;", "encoder", "value", "Lza/G;", "f", "(Lkb/f;Ljava/lang/Enum;)V", "Lkb/e;", "decoder", "e", "(Lkb/e;)Ljava/lang/Enum;", "toString", "()Ljava/lang/String;", "a", "[Ljava/lang/Enum;", "b", "Ljb/f;", "overriddenDescriptor", "Lza/k;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I<T extends Enum<T>> implements b<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final T[] values;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private f overriddenDescriptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k descriptor;

    public I(final String serialName, T[] values) {
        C1346t.f(serialName, "serialName");
        C1346t.f(values, "values");
        this.values = values;
        this.descriptor = l.a(new a() { // from class: lb.H
            @Override // Ka.a
            public final Object invoke() {
                return I.d(this.a, serialName);
            }
        });
    }

    private final f c(String serialName) {
        G g = new G(serialName, this.values.length);
        for (T t : this.values) {
            H0.p(g, t.name(), false, 2, null);
        }
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f d(I i, String str) {
        f fVar = i.overriddenDescriptor;
        return fVar == null ? i.c(str) : fVar;
    }

    @Override // p022hb.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        int iF = decoder.f(getDescriptor());
        if (iF >= 0) {
            T[] tArr = this.values;
            if (iF < tArr.length) {
                return tArr[iF];
            }
        }
        throw new SerializationException(iF + " is not among valid " + getDescriptor().getSerialName() + " enum values, values size is " + this.values.length);
    }

    @Override // p022hb.j
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void serialize(p031kb.f encoder, T value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        int iN = C1314j.N(this.values, value);
        if (iN != -1) {
            encoder.q(getDescriptor(), iN);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().getSerialName());
        sb2.append(", must be one of ");
        String string = Arrays.toString(this.values);
        C1346t.e(string, "toString(...)");
        sb2.append(string);
        throw new SerializationException(sb2.toString());
    }

    @Override // p022hb.b, p022hb.j, p022hb.a
    public f getDescriptor() {
        return (f) this.descriptor.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + '>';
    }
}
