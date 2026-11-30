package p008n1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\bg\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00038W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Ln1/z1;", "Ln1/h1;", "Ln1/b2;", "", "value", "getValue", "()Ljava/lang/Integer;", "i", "(I)V", "c", "()I", "f", "intValue", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface z1 extends h1, b2<Integer> {
    @Override // p008n1.h1
    int c();

    void f(int i6);

    default void i(int i6) {
        f(i6);
    }

    @Override // p008n1.b2
    /* bridge */ /* synthetic */ default void setValue(Integer num) {
        i(num.intValue());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p008n1.v4
    @NotNull
    default Integer getValue() {
        return Integer.valueOf(c());
    }
}
