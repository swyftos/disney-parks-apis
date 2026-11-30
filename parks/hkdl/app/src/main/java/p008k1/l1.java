package p008k1;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lk1/l1;", "Lk1/r0;", "Lk1/o1;", "", "value", "getValue", "()Ljava/lang/Float;", "l", "(F)V", "a", "()F", "o", "floatValue", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l1 extends r0, o1<Float> {
    @Override // p008k1.r0
    float a();

    default void l(float f6) {
        o(f6);
    }

    void o(float f6);

    @Override // p008k1.o1
    /* bridge */ /* synthetic */ default void setValue(Float f6) {
        l(f6.floatValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p008k1.n3
    default Float getValue() {
        return Float.valueOf(a());
    }
}
