package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl_Factory implements e<RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl> {
    private final j<o> crashHelperProvider;

    private RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl_Factory create(j<o> jVar) {
        return new RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl_Factory(jVar);
    }

    public static RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl newInstance(o oVar) {
        return new RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl m78get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}
