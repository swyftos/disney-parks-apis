package p031kb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.j;
import p028jb.f;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p035lb.C1394p0;

/* JADX INFO: compiled from: AbstractEncoder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J%\u00101\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0017¢\u0006\u0004\b1\u00102J%\u00103\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b3\u00104J%\u00105\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u001c¢\u0006\u0004\b5\u00106J%\u00107\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u001f¢\u0006\u0004\b7\u00108J%\u00109\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\"¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020%¢\u0006\u0004\b;\u0010<J%\u0010=\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020(¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b?\u0010@JA\u0010E\u001a\u00020\t\"\n\b\u0000\u0010B*\u0004\u0018\u00010A2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\bE\u0010FJA\u0010G\u001a\u00020\t\"\b\b\u0000\u0010B*\u00020A2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bG\u0010F¨\u0006H"}, d2 = {"Lkb/b;", "Lkb/f;", "Lkb/d;", "<init>", "()V", "Ljb/f;", "descriptor", "a", "(Ljb/f;)Lkb/d;", "Lza/G;", "d", "(Ljb/f;)V", "", "index", "", "H", "(Ljb/f;I)Z", "value", "y", "(Z)V", "", "h", "(B)V", "", "x", "(S)V", "E", "(I)V", "", "r", "(J)V", "", "A", "(F)V", "", "g", "(D)V", "", "B", "(C)V", "", "G", "(Ljava/lang/String;)V", "t", "(Ljb/f;)Lkb/f;", "l", "(Ljb/f;IZ)V", "i", "(Ljb/f;IB)V", "s", "(Ljb/f;IS)V", "j", "(Ljb/f;II)V", "o", "(Ljb/f;IJ)V", "e", "(Ljb/f;IF)V", "n", "(Ljb/f;ID)V", "F", "(Ljb/f;IC)V", "k", "(Ljb/f;ILjava/lang/String;)V", "p", "(Ljb/f;I)Lkb/f;", "", "T", "Lhb/j;", "serializer", "w", "(Ljb/f;ILhb/j;Ljava/lang/Object;)V", "u", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class b implements f, d {
    @Override // p031kb.f
    public abstract void A(float value);

    @Override // p031kb.f
    public abstract void B(char value);

    @Override // p031kb.f
    public abstract void E(int value);

    @Override // p031kb.d
    public final void F(f descriptor, int index, char value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            B(value);
        }
    }

    @Override // p031kb.f
    public abstract void G(String value);

    public boolean H(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return true;
    }

    @Override // p031kb.f
    public d a(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return this;
    }

    @Override // p031kb.d
    public void d(f descriptor) {
        C1346t.f(descriptor, "descriptor");
    }

    @Override // p031kb.d
    public final void e(f descriptor, int index, float value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            A(value);
        }
    }

    @Override // p031kb.f
    public abstract void g(double value);

    @Override // p031kb.f
    public abstract void h(byte value);

    @Override // p031kb.d
    public final void i(f descriptor, int index, byte value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            h(value);
        }
    }

    @Override // p031kb.d
    public final void j(f descriptor, int index, int value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            E(value);
        }
    }

    @Override // p031kb.d
    public final void k(f descriptor, int index, String value) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(value, "value");
        if (H(descriptor, index)) {
            G(value);
        }
    }

    @Override // p031kb.d
    public final void l(f descriptor, int index, boolean value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            y(value);
        }
    }

    @Override // p031kb.d
    public final void n(f descriptor, int index, double value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            g(value);
        }
    }

    @Override // p031kb.d
    public final void o(f descriptor, int index, long value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            r(value);
        }
    }

    @Override // p031kb.d
    public final f p(f descriptor, int index) {
        C1346t.f(descriptor, "descriptor");
        return H(descriptor, index) ? t(descriptor.g(index)) : C1394p0.a;
    }

    @Override // p031kb.f
    public abstract void r(long value);

    @Override // p031kb.d
    public final void s(f descriptor, int index, short value) {
        C1346t.f(descriptor, "descriptor");
        if (H(descriptor, index)) {
            x(value);
        }
    }

    @Override // p031kb.f
    public f t(f descriptor) {
        C1346t.f(descriptor, "descriptor");
        return this;
    }

    @Override // p031kb.d
    public <T> void u(f descriptor, int index, j<? super T> serializer, T value) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(serializer, "serializer");
        if (H(descriptor, index)) {
            D(serializer, value);
        }
    }

    @Override // p031kb.d
    public <T> void w(f descriptor, int index, j<? super T> serializer, T value) {
        C1346t.f(descriptor, "descriptor");
        C1346t.f(serializer, "serializer");
        if (H(descriptor, index)) {
            z(serializer, value);
        }
    }

    @Override // p031kb.f
    public abstract void x(short value);

    @Override // p031kb.f
    public abstract void y(boolean value);
}
