package d0;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x1.h;
import x1.z;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "initialPage", "Lz90/f;", "a", "(ILn1/m;II)Lz90/f;", "pager_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class g {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends Lambda implements Function0<PagerState> {
        final /* synthetic */ int l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i) {
            super(0);
            this.l = i;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final PagerState invoke() {
            return new PagerState(this.l);
        }
    }

    @NotNull
    public static final PagerState a(int i, @Nullable m mVar, int i2, int i3) {
        mVar.L(1352421093);
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if (w.P()) {
            w.Y(1352421093, i2, -1, "com.google.accompanist.pager.rememberPagerState (PagerState.kt:56)");
        }
        Object[] objArr = new Object[0];
        z<PagerState, ?> zVarA = PagerState.INSTANCE.a();
        Integer numValueOf = Integer.valueOf(i);
        mVar.L(1157296644);
        boolean zChanged = mVar.changed(numValueOf);
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            objN = new a(i);
            mVar.G(objN);
        }
        mVar.X();
        PagerState pagerState = (PagerState) h.h(objArr, zVarA, (String) null, (Function0) objN, mVar, 72, 4);
        if (w.P()) {
            w.X();
        }
        mVar.X();
        return pagerState;
    }
}
