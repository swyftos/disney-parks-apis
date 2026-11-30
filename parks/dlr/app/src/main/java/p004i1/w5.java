package p004i1;

import androidx.compose.ui.graphics.g1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import x3.d;
import x3.k;
import x3.t;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Li1/w5;", "Landroidx/compose/ui/graphics/x1;", "Lx3/k;", "caretSize", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh2/k;", "size", "Lx3/t;", "layoutDirection", "Lx3/d;", "density", "Landroidx/compose/ui/graphics/g1;", "a", "(JLx3/t;Lx3/d;)Landroidx/compose/ui/graphics/g1;", "J", "getCaretSize-MYxV2XQ", "()J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class w5 implements x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long caretSize;

    public /* synthetic */ w5(long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6);
    }

    @Override // androidx.compose.ui.graphics.x1
    @NotNull
    public g1 a(long size, @NotNull t layoutDirection, @NotNull d density) {
        k1 k1VarA = s.a();
        float fT1 = density.T1(k.j(this.caretSize));
        float fT2 = density.T1(k.i(this.caretSize));
        k1VarA.m(0.0f, 0.0f);
        float f6 = 2;
        k1VarA.o(fT1 / f6, 0.0f);
        k1VarA.o(0.0f, fT2);
        k1VarA.o((-fT1) / f6, 0.0f);
        k1VarA.close();
        return new g1.a(k1VarA);
    }

    private w5(long j6) {
        this.caretSize = j6;
    }
}
