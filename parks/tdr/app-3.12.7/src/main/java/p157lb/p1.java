package p157lb;

import p104hb.b;
import p143kb.e;
import p143kb.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: Primitives.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Llb/p1;", "Lhb/b;", "Lza/G;", "<init>", "()V", "Lkb/f;", "encoder", "value", "c", "(Lkb/f;Lza/G;)V", "Lkb/e;", "decoder", "b", "(Lkb/e;)V", "Ljb/f;", "getDescriptor", "()Ljb/f;", "descriptor", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p1 implements b<G> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p1 f47624b = new p1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ C4497v0<G> f47625a = new C4497v0<>("kotlin.Unit", G.f62060a);

    private p1() {
    }

    public void b(e decoder) {
        C4448t.f(decoder, "decoder");
        this.f47625a.deserialize(decoder);
    }

    @Override // p104hb.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(f encoder, G value) {
        C4448t.f(encoder, "encoder");
        C4448t.f(value, "value");
        this.f47625a.serialize(encoder, value);
    }

    @Override // p104hb.a
    public /* bridge */ /* synthetic */ Object deserialize(e eVar) {
        b(eVar);
        return G.f62060a;
    }

    @Override // p104hb.b, p104hb.j, p104hb.a
    public p130jb.f getDescriptor() {
        return this.f47625a.getDescriptor();
    }
}
