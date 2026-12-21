package p157lb;

import kotlinx.serialization.SerializationException;
import p104hb.b;
import p130jb.f;
import p143kb.e;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BuiltInSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Llb/r0;", "Lhb/b;", "", "<init>", "()V", "Lkb/f;", "encoder", "value", "Lza/G;", "c", "(Lkb/f;Ljava/lang/Void;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)Ljava/lang/Void;", "Ljb/f;", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4489r0 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4489r0 f47634a = new C4489r0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final f descriptor = C4488q0.f47627a;

    private C4489r0() {
    }

    @Override // p104hb.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void deserialize(e decoder) {
        C4448t.f(decoder, "decoder");
        throw new SerializationException("'kotlin.Nothing' does not have instances");
    }

    @Override // p104hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(p143kb.f encoder, Void value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        throw new SerializationException("'kotlin.Nothing' cannot be serialized");
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public f getDescriptor() {
        return descriptor;
    }
}
