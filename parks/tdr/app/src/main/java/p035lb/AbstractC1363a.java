package p035lb;

import java.util.Iterator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.b;
import p031kb.c;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: lb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CollectionSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00028\u0001H$¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u0001H$¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\n*\u00028\u0002H$¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0015\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u0019*\u00028\u00022\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00022\b\b\u0002\u0010$\u001a\u00020#H$¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b(\u0010)\u0082\u0001\u0002*+¨\u0006,"}, d2 = {"Llb/a;", "Element", "Collection", "Builder", "Lhb/b;", "<init>", "()V", "Lkb/c;", "decoder", "builder", "", "k", "(Lkb/c;Ljava/lang/Object;)I", "f", "(Ljava/lang/Object;)I", "", "e", "(Ljava/lang/Object;)Ljava/util/Iterator;", "b", "()Ljava/lang/Object;", "c", "m", "(Ljava/lang/Object;)Ljava/lang/Object;", "l", "size", "Lza/G;", "d", "(Ljava/lang/Object;I)V", "Lkb/e;", "previous", "g", "(Lkb/e;Ljava/lang/Object;)Ljava/lang/Object;", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "index", "", "checkIndex", "i", "(Lkb/c;ILjava/lang/Object;Z)V", "startIndex", "h", "(Lkb/c;Ljava/lang/Object;II)V", "Llb/w;", "Llb/l0;", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1363a<Element, Collection, Builder> implements b<Collection> {
    public /* synthetic */ AbstractC1363a(C1338k c1338k) {
        this();
    }

    public static /* synthetic */ void j(AbstractC1363a abstractC1363a, c cVar, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        abstractC1363a.i(cVar, i, obj, z);
    }

    private final int k(c decoder, Builder builder) {
        int iH = decoder.h(getDescriptor());
        d(builder, iH);
        return iH;
    }

    protected abstract Builder b();

    protected abstract int c(Builder builder);

    protected abstract void d(Builder builder, int i);

    public Collection deserialize(e decoder) {
        C1346t.f(decoder, "decoder");
        return g(decoder, null);
    }

    protected abstract Iterator<Element> e(Collection collection);

    protected abstract int f(Collection collection);

    public final Collection g(e decoder, Collection previous) {
        Builder builderB;
        C1346t.f(decoder, "decoder");
        if (previous == null || (builderB = l(previous)) == null) {
            builderB = b();
        }
        Builder builder = builderB;
        int iC = c(builder);
        c cVarA = decoder.a(getDescriptor());
        if (!cVarA.q()) {
            while (true) {
                int iU = cVarA.u(getDescriptor());
                if (iU == -1) {
                    break;
                }
                j(this, cVarA, iC + iU, builder, false, 8, null);
            }
        } else {
            h(cVarA, builder, iC, k(cVarA, builder));
        }
        cVarA.d(getDescriptor());
        return m(builder);
    }

    protected abstract void h(c decoder, Builder builder, int startIndex, int size);

    protected abstract void i(c decoder, int index, Builder builder, boolean checkIndex);

    protected abstract Builder l(Collection collection);

    protected abstract Collection m(Builder builder);

    private AbstractC1363a() {
    }
}
