package p157lb;

import Qa.d;
import kotlinx.serialization.SerializationException;
import p104hb.a;
import p104hb.b;
import p104hb.g;
import p104hb.j;
import p130jb.f;
import p143kb.c;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;

/* JADX INFO: renamed from: lb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractPolymorphicSerializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\t\b\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H\u0017¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Llb/b;", "", "T", "Lhb/b;", "<init>", "()V", "Lkb/c;", "compositeDecoder", "c", "(Lkb/c;)Ljava/lang/Object;", "Lkb/f;", "encoder", "value", "Lza/G;", "serialize", "(Lkb/f;Ljava/lang/Object;)V", "Lkb/e;", "decoder", "deserialize", "(Lkb/e;)Ljava/lang/Object;", "", "klassName", "Lhb/a;", "d", "(Lkb/c;Ljava/lang/String;)Lhb/a;", "Lhb/j;", "e", "(Lkb/f;Ljava/lang/Object;)Lhb/j;", "LQa/d;", "f", "()LQa/d;", "baseClass", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC4457b<T> implements b<T> {
    /* JADX INFO: Access modifiers changed from: private */
    public final T c(c compositeDecoder) {
        return (T) c.t(compositeDecoder, getDescriptor(), 1, g.a(this, compositeDecoder, compositeDecoder.x(getDescriptor(), 0)), null, 8, null);
    }

    public a<T> d(c decoder, String klassName) {
        C4448t.f(decoder, "decoder");
        return decoder.getSerializersModule().d(f(), klassName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p104hb.a
    public final T deserialize(e decoder) {
        T t10;
        C4448t.f(decoder, "decoder");
        f descriptor = getDescriptor();
        c cVarA = decoder.a(descriptor);
        N n10 = new N();
        if (cVarA.q()) {
            t10 = (T) c(cVarA);
        } else {
            Object objT = null;
            while (true) {
                int iU = cVarA.u(getDescriptor());
                if (iU == -1) {
                    if (objT != null) {
                        C4448t.d(objT, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer");
                        t10 = (T) objT;
                        break;
                    }
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) n10.f47257a)).toString());
                }
                if (iU == 0) {
                    n10.f47257a = (T) cVarA.x(getDescriptor(), iU);
                } else {
                    if (iU != 1) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Invalid index in polymorphic deserialization of ");
                        String str = (String) n10.f47257a;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iU);
                        throw new SerializationException(sb2.toString());
                    }
                    T t11 = n10.f47257a;
                    if (t11 == 0) {
                        throw new IllegalArgumentException("Cannot read polymorphic value before its type token");
                    }
                    n10.f47257a = t11;
                    objT = c.t(cVarA, getDescriptor(), iU, g.a(this, cVarA, (String) t11), null, 8, null);
                }
            }
        }
        cVarA.d(descriptor);
        return t10;
    }

    public j<T> e(p143kb.f encoder, T value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        return encoder.b().e(f(), value);
    }

    public abstract d<T> f();

    @Override // p104hb.j
    public final void serialize(p143kb.f encoder, T value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        j<? super T> jVarB = g.b(this, encoder, value);
        f descriptor = getDescriptor();
        p143kb.d dVarA = encoder.a(descriptor);
        dVarA.k(getDescriptor(), 0, jVarB.getDescriptor().getSerialName());
        f descriptor2 = getDescriptor();
        C4448t.d(jVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        dVarA.w(descriptor2, 1, jVarB, value);
        dVarA.d(descriptor);
    }
}
