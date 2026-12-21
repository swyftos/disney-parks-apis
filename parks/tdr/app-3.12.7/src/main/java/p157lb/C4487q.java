package p157lb;

import p104hb.b;
import p117ib.a;
import p143kb.c;
import p143kb.d;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4436g;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: lb.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PrimitiveArraysSerializers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0003B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\b*\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Llb/q;", "Lhb/b;", "", "Llb/M0;", "", "Llb/p;", "<init>", "()V", "", "w", "([C)I", "z", "([C)Llb/p;", "x", "()[C", "Lkb/c;", "decoder", "index", "builder", "", "checkIndex", "Lza/G;", "y", "(Lkb/c;ILlb/p;Z)V", "Lkb/d;", "encoder", "content", "size", "A", "(Lkb/d;[CI)V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C4487q extends M0<Character, char[], C4485p> implements b<char[]> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4487q f47626c = new C4487q();

    private C4487q() {
        super(a.y(C4436g.f47282a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.M0
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void v(d encoder, char[] content, int size) {
        C4448t.f(encoder, "encoder");
        C4448t.f(content, "content");
        for (int i10 = 0; i10 < size; i10++) {
            encoder.F(getDescriptor(), i10, content[i10]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.AbstractC4455a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int f(char[] cArr) {
        C4448t.f(cArr, "<this>");
        return cArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.M0
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public char[] s() {
        return new char[0];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.AbstractC4498w, p157lb.AbstractC4455a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void i(c decoder, int index, C4485p builder, boolean checkIndex) {
        C4448t.f(decoder, "decoder");
        C4448t.f(builder, "builder");
        builder.e(decoder.j(getDescriptor(), index));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p157lb.AbstractC4455a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public C4485p l(char[] cArr) {
        C4448t.f(cArr, "<this>");
        return new C4485p(cArr);
    }
}
