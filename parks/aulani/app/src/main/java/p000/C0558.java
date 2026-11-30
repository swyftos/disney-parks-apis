package p000;

import android.content.Context;
import com.assaabloy.mobilekeys.api.ApplicationProperty;
import com.assaabloy.mobilekeys.api.MobileKeysCallback;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ϖχχϖχχχ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0558 implements InterfaceC0296 {

    /* JADX INFO: renamed from: щ0449щщщщщ, reason: contains not printable characters */
    private final Context f26030449;

    /* JADX INFO: renamed from: щщ0449щщщщ, reason: contains not printable characters */
    private final InterfaceC0305 f26040449;

    public C0558(Context context, InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(context, C0441.m1559040F040F040F("V\nzh1\u0012\u001a", (char) (C0418.m1516046D046D046D() ^ 1672317681), (char) (C0418.m1516046D046D046D() ^ 1672317500)));
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1559040F040F040F("n\\W~+6$\u0010S_]\u000b", (char) (C0420.m1522046D046D() ^ 831682825), (char) (C0420.m1522046D046D() ^ 831682821)));
        this.f26030449 = context;
        this.f26040449 = interfaceC0305;
    }

    @Override // p000.InterfaceC0296
    /* JADX INFO: renamed from: Ѭ046C046CѬ046CѬѬ */
    public C0534 mo1194046C046C046C(MobileKeysCallback mobileKeysCallback, InterfaceC0605 interfaceC0605, C0074 c0074, InterfaceC0583 interfaceC0583, Queue<C0582> queue, List<? extends ApplicationProperty> list) {
        Intrinsics.checkParameterIsNotNull(mobileKeysCallback, C0441.m1559040F040F040F("('34++.7", (char) (C0419.m1520046D046D046D() ^ 402053400), (char) (C0418.m1516046D046D046D() ^ 1672317494)));
        Intrinsics.checkParameterIsNotNull(interfaceC0605, C0441.m1557040F040F040F040F("\b\u0015\u0016\u0013f\u0011\u000f\f\u0016\u001d", (char) (C0420.m1522046D046D() ^ 831682863), (char) (C0418.m1516046D046D046D() ^ 1672317627), (char) (C0419.m1520046D046D046D() ^ 402053599)));
        Intrinsics.checkParameterIsNotNull(c0074, C0441.m1557040F040F040F040F("jZ\u0014S+I\u0005Rj$k\u00028\u0017\u001e\u0005\n\u0014", (char) (C0418.m1516046D046D046D() ^ 1672317578), (char) (C0418.m1516046D046D046D() ^ 1672317545), (char) (C0418.m1516046D046D046D() ^ 1672317489)));
        Intrinsics.checkParameterIsNotNull(interfaceC0583, C0441.m1557040F040F040F040F(";^|?K\u001b\r{\u0011TZ7", (char) (C0421.m1523046D046D046D046D() ^ (-2116079731)), (char) (C0419.m1520046D046D046D() ^ 402053492), (char) (C0420.m1522046D046D() ^ 831682822)));
        Intrinsics.checkParameterIsNotNull(queue, C0441.m1559040F040F040F("$\u0015\u001e!\u0001\u001f\u0018y\u000e\u001a\u001a\u000f\u0018\u0018\b\u0010\u0004\u0005o\u0013\u0002\u0011\u007f", (char) (C0420.m1522046D046D() ^ 831683046), (char) (C0418.m1516046D046D046D() ^ 1672317495)));
        Intrinsics.checkParameterIsNotNull(list, C0441.m1559040F040F040F("~3g\u0006\rc?\u001dl\u0001\u007f\u0002r{\u0003\u0018I_\u000f%m", (char) (C0418.m1516046D046D046D() ^ 1672317445), (char) (C0421.m1523046D046D046D046D() ^ (-2116079827))));
        return new C0534(CollectionsKt.listOf(new InterfaceC0255[]{new C0551(interfaceC0583), new C0550(this.f26030449, c0074, list)}), this.f26040449, mobileKeysCallback);
    }

    @Override // p000.InterfaceC0296
    /* JADX INFO: renamed from: ѬѬ046CѬ046CѬѬ */
    public C0534 mo1195046C046C() {
        return new C0534(CollectionsKt.listOf(new InterfaceC0255[]{new C0548(this.f26030449), new C0536(this.f26030449), new C0541(this.f26030449), new C0565(this.f26030449, this.f26040449), new C0518(this.f26030449, this.f26040449), new C0510(this.f26030449, this.f26040449)}), this.f26040449, null, 4, null);
    }
}
