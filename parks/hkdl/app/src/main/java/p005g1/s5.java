package p005g1;

import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u3.d;
import u3.k;
import u3.t;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lg1/s5;", "Landroidx/compose/ui/graphics/x1;", "Lu3/k;", "caretSize", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Le2/k;", "size", "Lu3/t;", "layoutDirection", "Lu3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLu3/t;Lu3/d;)Landroidx/compose/ui/graphics/g1;", "J", "getCaretSize-MYxV2XQ", "()J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class s5 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long caretSize;

    public /* synthetic */ s5(long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6);
    }

    @Override // androidx.compose.ui.graphics.x1
    public g1 a(long size, t layoutDirection, d density) {
        k1 k1VarA = s.a();
        float fV1 = density.V1(k.h(this.caretSize));
        float fV2 = density.V1(k.g(this.caretSize));
        k1VarA.l(0.0f, 0.0f);
        float f6 = 2;
        k1VarA.n(fV1 / f6, 0.0f);
        k1VarA.n(0.0f, fV2);
        k1VarA.n((-fV1) / f6, 0.0f);
        k1VarA.close();
        return new g1.a(k1VarA);
    }

    private s5(long j6) {
        this.caretSize = j6;
    }
}
