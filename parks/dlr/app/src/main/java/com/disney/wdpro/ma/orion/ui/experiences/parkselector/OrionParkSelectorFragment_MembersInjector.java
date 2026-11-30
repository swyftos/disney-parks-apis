package com.disney.wdpro.ma.orion.ui.experiences.parkselector;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionParkSelectionPreferenceHelper;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionParkSelectorFragment_MembersInjector implements b<OrionParkSelectorFragment> {
    private final j<o> crashHelperProvider;
    private final j<MAImageLoader> imageLoaderProvider;
    private final j<OrionParkSelectionPreferenceHelper> parkPreferenceHelperProvider;
    private final j<x> timeProvider;

    private OrionParkSelectorFragment_MembersInjector(j<MAImageLoader> jVar, j<x> jVar2, j<OrionParkSelectionPreferenceHelper> jVar3, j<o> jVar4) {
        this.imageLoaderProvider = jVar;
        this.timeProvider = jVar2;
        this.parkPreferenceHelperProvider = jVar3;
        this.crashHelperProvider = jVar4;
    }

    public static b<OrionParkSelectorFragment> create(j<MAImageLoader> jVar, j<x> jVar2, j<OrionParkSelectionPreferenceHelper> jVar3, j<o> jVar4) {
        return new OrionParkSelectorFragment_MembersInjector(jVar, jVar2, jVar3, jVar4);
    }

    public static void injectCrashHelper(OrionParkSelectorFragment orionParkSelectorFragment, o oVar) {
        orionParkSelectorFragment.crashHelper = oVar;
    }

    public static void injectImageLoader(OrionParkSelectorFragment orionParkSelectorFragment, MAImageLoader mAImageLoader) {
        orionParkSelectorFragment.imageLoader = mAImageLoader;
    }

    public static void injectParkPreferenceHelper(OrionParkSelectorFragment orionParkSelectorFragment, OrionParkSelectionPreferenceHelper orionParkSelectionPreferenceHelper) {
        orionParkSelectorFragment.parkPreferenceHelper = orionParkSelectionPreferenceHelper;
    }

    public static void injectTime(OrionParkSelectorFragment orionParkSelectorFragment, x xVar) {
        orionParkSelectorFragment.time = xVar;
    }

    public void injectMembers(OrionParkSelectorFragment orionParkSelectorFragment) {
        injectImageLoader(orionParkSelectorFragment, (MAImageLoader) this.imageLoaderProvider.get());
        injectTime(orionParkSelectorFragment, (x) this.timeProvider.get());
        injectParkPreferenceHelper(orionParkSelectorFragment, (OrionParkSelectionPreferenceHelper) this.parkPreferenceHelperProvider.get());
        injectCrashHelper(orionParkSelectorFragment, (o) this.crashHelperProvider.get());
    }
}
