package kn0;

import android.content.Context;
import dl0.e;
import dl0.j;
import kotlinx.coroutines.l0;
import us.a;
import us.d;
import us.h;
import us.l;
import us.n;
import vs.c;
import vs.f;
import vs.i;
import wt.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class y implements e<x> {
    private final j<l0> backgroundDispatcherProvider;
    private final j<c> characterMapperProvider;
    private final j<a> charactersFetcherProvider;
    private final j<Context> contextProvider;
    private final j<d> facilityFetcherProvider;
    private final j<t> facilityFlowProvider;
    private final j<h> finderCategoryFetcherProvider;
    private final j<us.j> finderFiltersFetcherProvider;
    private final j<f> finderListItemMapperProvider;
    private final j<i> finderMapPinMapperProvider;
    private final j<l0> mainDispatcherProvider;
    private final j<l> schedulesFetcherProvider;
    private final j<m> travelTimeProvider;
    private final j<n> waitTimesFetcherProvider;
    private final j<String> waitTimesSortOrderRegexProvider;

    private y(j<Context> jVar, j<h> jVar2, j<us.j> jVar3, j<d> jVar4, j<a> jVar5, j<n> jVar6, j<l> jVar7, j<f> jVar8, j<i> jVar9, j<c> jVar10, j<String> jVar11, j<m> jVar12, j<l0> jVar13, j<l0> jVar14, j<t> jVar15) {
        this.contextProvider = jVar;
        this.finderCategoryFetcherProvider = jVar2;
        this.finderFiltersFetcherProvider = jVar3;
        this.facilityFetcherProvider = jVar4;
        this.charactersFetcherProvider = jVar5;
        this.waitTimesFetcherProvider = jVar6;
        this.schedulesFetcherProvider = jVar7;
        this.finderListItemMapperProvider = jVar8;
        this.finderMapPinMapperProvider = jVar9;
        this.characterMapperProvider = jVar10;
        this.waitTimesSortOrderRegexProvider = jVar11;
        this.travelTimeProvider = jVar12;
        this.backgroundDispatcherProvider = jVar13;
        this.mainDispatcherProvider = jVar14;
        this.facilityFlowProvider = jVar15;
    }

    public static y a(j<Context> jVar, j<h> jVar2, j<us.j> jVar3, j<d> jVar4, j<a> jVar5, j<n> jVar6, j<l> jVar7, j<f> jVar8, j<i> jVar9, j<c> jVar10, j<String> jVar11, j<m> jVar12, j<l0> jVar13, j<l0> jVar14, j<t> jVar15) {
        return new y(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static x c(Context context, h hVar, us.j jVar, d dVar, a aVar, n nVar, l lVar, f fVar, i iVar, c cVar, String str, m mVar, l0 l0Var, l0 l0Var2, t tVar) {
        return new x(context, hVar, jVar, dVar, aVar, nVar, lVar, fVar, iVar, cVar, str, mVar, l0Var, l0Var2, tVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.contextProvider.get(), (h) this.finderCategoryFetcherProvider.get(), (us.j) this.finderFiltersFetcherProvider.get(), (d) this.facilityFetcherProvider.get(), (a) this.charactersFetcherProvider.get(), (n) this.waitTimesFetcherProvider.get(), (l) this.schedulesFetcherProvider.get(), (f) this.finderListItemMapperProvider.get(), (i) this.finderMapPinMapperProvider.get(), (c) this.characterMapperProvider.get(), (String) this.waitTimesSortOrderRegexProvider.get(), (m) this.travelTimeProvider.get(), (l0) this.backgroundDispatcherProvider.get(), (l0) this.mainDispatcherProvider.get(), (t) this.facilityFlowProvider.get());
    }
}
