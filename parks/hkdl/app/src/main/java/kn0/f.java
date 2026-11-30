package kn0;

import android.content.Context;
import bp.a;
import bp.l;
import com.squareup.otto.Bus;
import dl0.e;
import dl0.j;
import js.k;
import kotlinx.coroutines.l0;
import qt.m;
import us.n;
import vs.c;
import vs.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements e<e> {
    private final j<a> appVersionUtilsProvider;
    private final j<l0> backgroundDispatcherProvider;
    private final j<Bus> busProvider;
    private final j<c> characterMapperProvider;
    private final j<Context> contextProvider;
    private final j<k> extendedCategoriesRepositoryProvider;
    private final j<m> facilityUIManagerProvider;
    private final j<vs.f> finderListItemMapperProvider;
    private final j<i> finderMapPinItemMapperProvider;
    private final j<l> glueTextUtilProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<us.l> schedulesFetcherProvider;
    private final j<wt.m> travelTimeProvider;
    private final j<n> waitTimesFetcherProvider;
    private final j<String> waitTimesSortOrderRegexProvider;

    private f(j<Context> jVar, j<n> jVar2, j<us.l> jVar3, j<vs.f> jVar4, j<i> jVar5, j<c> jVar6, j<String> jVar7, j<wt.m> jVar8, j<k> jVar9, j<m> jVar10, j<Bus> jVar11, j<l> jVar12, j<a> jVar13, j<l0> jVar14, j<l0> jVar15) {
        this.contextProvider = jVar;
        this.waitTimesFetcherProvider = jVar2;
        this.schedulesFetcherProvider = jVar3;
        this.finderListItemMapperProvider = jVar4;
        this.finderMapPinItemMapperProvider = jVar5;
        this.characterMapperProvider = jVar6;
        this.waitTimesSortOrderRegexProvider = jVar7;
        this.travelTimeProvider = jVar8;
        this.extendedCategoriesRepositoryProvider = jVar9;
        this.facilityUIManagerProvider = jVar10;
        this.busProvider = jVar11;
        this.glueTextUtilProvider = jVar12;
        this.appVersionUtilsProvider = jVar13;
        this.backgroundDispatcherProvider = jVar14;
        this.mainDispatcherProvider = jVar15;
    }

    public static f a(j<Context> jVar, j<n> jVar2, j<us.l> jVar3, j<vs.f> jVar4, j<i> jVar5, j<c> jVar6, j<String> jVar7, j<wt.m> jVar8, j<k> jVar9, j<m> jVar10, j<Bus> jVar11, j<l> jVar12, j<a> jVar13, j<l0> jVar14, j<l0> jVar15) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static e c(Context context, n nVar, us.l lVar, vs.f fVar, i iVar, c cVar, String str, wt.m mVar, k kVar, m mVar2, Bus bus, l lVar2, a aVar, l0 l0Var, l0 l0Var2) {
        return new e(context, nVar, lVar, fVar, iVar, cVar, str, mVar, kVar, mVar2, bus, lVar2, aVar, l0Var, l0Var2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((Context) this.contextProvider.get(), (n) this.waitTimesFetcherProvider.get(), (us.l) this.schedulesFetcherProvider.get(), (vs.f) this.finderListItemMapperProvider.get(), (i) this.finderMapPinItemMapperProvider.get(), (c) this.characterMapperProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (wt.m) this.travelTimeProvider.get(), (k) this.extendedCategoriesRepositoryProvider.get(), (m) this.facilityUIManagerProvider.get(), (Bus) this.busProvider.get(), (l) this.glueTextUtilProvider.get(), (a) this.appVersionUtilsProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get());
    }
}
