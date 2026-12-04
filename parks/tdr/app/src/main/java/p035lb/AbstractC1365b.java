package p035lb;

import Qa.d;
import kotlinx.serialization.SerializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p022hb.a;
import p022hb.b;
import p022hb.g;
import p022hb.j;
import p028jb.f;
import p031kb.c;
import p031kb.e;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.N;

/* JADX INFO: renamed from: lb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llb/b;", "", "T", "Lhb/b;", "<init>", "()V", "Lkb/c;", "compositeDecoder", "c", "(Lkb/c;)Ljava/lang/Object;", "Lkb/f;", "encoder", "value", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "", "klassName", "Lhb/a;", "d", "(Lkb/c;Ljava/lang/String;)Lhb/a;", "Lhb/j;", "e", "(Lkb/f;Ljava/lang/Object;)Lhb/j;", "LQa/d;", "f", "()LQa/d;", "baseClass", "kotlinx-serialization-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC1365b<T> implements b<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T c(c compositeDecoder) {
        return (T) c.t(compositeDecoder, getDescriptor(), 1, g.a(this, compositeDecoder, compositeDecoder.x(getDescriptor(), 0)), null, 8, null);
    }

    public a<T> d(c decoder, String klassName) {
        C1346t.f(decoder, "decoder");
        return decoder.getSerializersModule().d(f(), klassName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p022hb.a
    public final T deserialize(e decoder) {
        T t;
        C1346t.f(decoder, "decoder");
        f descriptor = getDescriptor();
        c cVarA = decoder.a(descriptor);
        N n = new N();
        if (cVarA.q()) {
            t = (T) c(cVarA);
        } else {
            Object objT = null;
            while (true) {
                int iU = cVarA.u(getDescriptor());
                if (iU == -1) {
                    if (objT != null) {
                        C1346t.d(objT, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                        t = (T) objT;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) n.a)).toString());
                }
                if (iU == 0) {
                    n.a = (T) cVarA.x(getDescriptor(), iU);
                } else {
                    if (iU != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) n.a;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iU);
                        throw new SerializationException(sb2.toString());
                    }
                    T t2 = n.a;
                    if (t2 == 0) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    n.a = t2;
                    objT = c.t(cVarA, getDescriptor(), iU, g.a(this, cVarA, (String) t2), null, 8, null);
                }
            }
        }
        cVarA.d(descriptor);
        return t;
    }

    public j<T> e(p031kb.f encoder, T value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        return encoder.b().e(f(), value);
    }

    public abstract d<T> f();

    @Override // p022hb.j
    public final void serialize(p031kb.f encoder, T value) {
        C1346t.f(encoder, "encoder");
        C1346t.f(value, "value");
        j<? super T> jVarB = g.b(this, encoder, value);
        f descriptor = getDescriptor();
        p031kb.d dVarA = encoder.a(descriptor);
        dVarA.k(getDescriptor(), 0, jVarB.getDescriptor().getSerialName());
        f descriptor2 = getDescriptor();
        C1346t.d(jVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        dVarA.w(descriptor2, 1, jVarB, value);
        dVarA.d(descriptor);
    }
}
