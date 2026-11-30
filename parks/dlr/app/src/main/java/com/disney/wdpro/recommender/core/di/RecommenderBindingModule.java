package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderStackActivity;
import com.disney.wdpro.recommender.core.fragments.MustDoFragment;
import com.disney.wdpro.recommender.core.fragments.OpeningFragment;
import com.disney.wdpro.recommender.core.fragments.PlaceholderFragment;
import com.disney.wdpro.recommender.core.fragments.PrePlanningFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderBindingModule;", "", "<init>", "()V", "contributeRecommenderStackActivity", "Lcom/disney/wdpro/recommender/core/RecommenderStackActivity;", "contributeRecommenderBaseFragment", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "contributePlaceholderFragment", "Lcom/disney/wdpro/recommender/core/fragments/PlaceholderFragment;", "contributePrePlanningFragment", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "contributeOpeningFragment", "Lcom/disney/wdpro/recommender/core/fragments/OpeningFragment;", "contributeMustDoFragment", "Lcom/disney/wdpro/recommender/core/fragments/MustDoFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderBindingModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MustDoFragment contributeMustDoFragment();

    @NotNull
    public abstract OpeningFragment contributeOpeningFragment();

    @NotNull
    public abstract PlaceholderFragment contributePlaceholderFragment();

    @NotNull
    public abstract PrePlanningFragment contributePrePlanningFragment();

    @NotNull
    public abstract RecommenderBaseFragment contributeRecommenderBaseFragment();

    @NotNull
    public abstract RecommenderStackActivity contributeRecommenderStackActivity();
}
