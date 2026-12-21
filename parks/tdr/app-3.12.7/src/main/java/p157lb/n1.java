package p157lb;

import p104hb.b;
import p117ib.a;
import p143kb.c;
import p143kb.d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.E;
import p337za.F;

/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llb/n1;", "Lhb/b;", "Lza/F;", "Llb/M0;", "Lza/E;", "Llb/m1;", "<init>", "()V", "", "w", "([S)I", "z", "([S)Llb/m1;", "x", "()[S", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/m1;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[SI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n1 extends M0<E, F, m1> implements b<F> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n1 f47616c = new n1();

    private n1() {
        super(a.I(E.INSTANCE));
    }

    protected void A(d encoder, short[] content, int size) {
        C4448t.f(encoder, "encoder");
        C4448t.f(content, "content");
        for (int i10 = 0; i10 < size; i10++) {
            encoder.p(getDescriptor(), i10).x(F.r(content, i10));
        }
    }

    @Override // p157lb.AbstractC4455a
    public /* bridge */ /* synthetic */ int f(Object obj) {
        return w(((F) obj).getStorage());
    }

    @Override // p157lb.AbstractC4455a
    public /* bridge */ /* synthetic */ Object l(Object obj) {
        return z(((F) obj).getStorage());
    }

    @Override // p157lb.M0
    public /* bridge */ /* synthetic */ F s() {
        return F.a(x());
    }

    @Override // p157lb.M0
    public /* bridge */ /* synthetic */ void v(d dVar, F f10, int i10) {
        A(dVar, f10.getStorage(), i10);
    }

    protected int w(short[] collectionSize) {
        C4448t.f(collectionSize, "$this$collectionSize");
        return F.t(collectionSize);
    }

    protected short[] x() {
        return F.d(0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.AbstractC4498w, p157lb.AbstractC4455a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, m1 builder, boolean checkIndex) {
        C4448t.f(decoder, "decoder");
        C4448t.f(builder, "builder");
        builder.e(E.b(decoder.g(getDescriptor(), index).v()));
    }

    protected m1 z(short[] toBuilder) {
        C4448t.f(toBuilder, "$this$toBuilder");
        return new m1(toBuilder, null);
    }
}
