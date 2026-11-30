package com.disney.wdpro.dlr.di;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dlr.settings.DLREnvironment;
import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import com.disney.wdpro.my_plans_ui.model.UIEECItem;
import com.disney.wdpro.my_plans_ui.model.transformer.EECItemTransformer;
import com.disney.wdpro.my_plans_ui.ui.activity.MyPlansDetailsScreenActivity;
import com.disney.wdpro.recommender.core.RecommenderConfiguration;
import com.disney.wdpro.recommender.core.interfaces.RecommenderNavigationConfig;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.recommender.services.settings.RecommenderSecretConfig;
import com.disney.wdpro.service.model.non_bookable.PersonalScheduleItem;
import com.disney.wdpro.service.model.non_dine_reservable_experience.NDREItem;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dlr/di/v3;", "", "<init>", "()V", "Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;", "dlrSecretConfig", "Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "c", "(Lcom/disney/wdpro/dlr/settings/DLRSecretConfig;)Lcom/disney/wdpro/recommender/services/settings/RecommenderSecretConfig;", "Lcom/disney/wdpro/dlr/settings/DLREnvironment;", "dlrEnvironment", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "b", "(Lcom/disney/wdpro/dlr/settings/DLREnvironment;)Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "a", "(Landroid/content/Context;)Lcom/disney/wdpro/recommender/core/RecommenderConfiguration;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v3 {

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/disney/wdpro/dlr/di/v3$a", "Lcom/disney/wdpro/recommender/core/interfaces/RecommenderNavigationConfig;", "Lcom/disney/wdpro/service/model/non_bookable/PersonalScheduleItem;", "personalScheduleItem", "Landroid/content/Intent;", "getPersonalScheduleDetailsIntent", "(Lcom/disney/wdpro/service/model/non_bookable/PersonalScheduleItem;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getPersonalScheduleDetailsNavigationEntry", "(Lcom/disney/wdpro/service/model/non_bookable/PersonalScheduleItem;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "", "eecId", "getEECDetailsNavigationEntry", "(Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "Lcom/disney/wdpro/service/model/non_dine_reservable_experience/NDREItem;", "ndreItem", "getNdreDetailsNavigationEntry", "(Lcom/disney/wdpro/service/model/non_dine_reservable_experience/NDREItem;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RecommenderNavigationConfig {
        final /* synthetic */ Context $context;

        a(Context context) {
            this.$context = context;
        }

        public IntentNavigationEntry getEECDetailsNavigationEntry(String eecId) {
            Intrinsics.checkNotNullParameter(eecId, "eecId");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(MyPlansDetailsScreenActivity.Companion.createEECDetailIntent(this.$context, eecId)).v(100).x(com.disney.wdpro.dlr.s.tabContainer, this.$context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        public IntentNavigationEntry getNdreDetailsNavigationEntry(NDREItem ndreItem) {
            Intrinsics.checkNotNullParameter(ndreItem, "ndreItem");
            UIEECItem uIEECItemTransform = new EECItemTransformer(UIEECItem.class).transform(ndreItem, 0);
            MyPlansDetailsScreenActivity.Companion companion = MyPlansDetailsScreenActivity.Companion;
            Context context = this.$context;
            Intrinsics.checkNotNull(uIEECItemTransform);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(companion.createIntent(context, 0, uIEECItemTransform)).v(100).x(com.disney.wdpro.dlr.s.tabContainer, this.$context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        public Intent getPersonalScheduleDetailsIntent(PersonalScheduleItem personalScheduleItem) {
            Intrinsics.checkNotNullParameter(personalScheduleItem, "personalScheduleItem");
            return new Intent();
        }

        public IntentNavigationEntry getPersonalScheduleDetailsNavigationEntry(PersonalScheduleItem personalScheduleItem) {
            Intrinsics.checkNotNullParameter(personalScheduleItem, "personalScheduleItem");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(getPersonalScheduleDetailsIntent(personalScheduleItem)).x(com.disney.wdpro.dlr.s.tabContainer, this.$context.getString(com.disney.wdpro.dlr.t.foundationTransitionName)).q().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }
    }

    @Inject
    public v3() {
    }

    @Singleton
    @NotNull
    public final RecommenderConfiguration a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecommenderConfiguration.Builder().recommenderNavigationConfig(new a(context)).build();
    }

    @Singleton
    @NotNull
    public final RecommenderEnvironment b(@NotNull DLREnvironment dlrEnvironment) {
        Intrinsics.checkNotNullParameter(dlrEnvironment, "dlrEnvironment");
        return dlrEnvironment;
    }

    @NotNull
    public final RecommenderSecretConfig c(@NotNull DLRSecretConfig dlrSecretConfig) {
        Intrinsics.checkNotNullParameter(dlrSecretConfig, "dlrSecretConfig");
        return dlrSecretConfig;
    }
}
