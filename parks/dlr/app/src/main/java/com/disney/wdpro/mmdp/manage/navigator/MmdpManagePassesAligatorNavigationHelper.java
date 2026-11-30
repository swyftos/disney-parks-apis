package com.disney.wdpro.mmdp.manage.navigator;

import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.mmdp.learnmore.MmdpLearnMoreFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesAligatorNavigationHelper;", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;", "Lcom/disney/wdpro/aligator/c;", "navigator", "<init>", "(Lcom/disney/wdpro/aligator/c;)V", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination;", "destination", "", "navigateTo", "(Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination;)V", "Lcom/disney/wdpro/aligator/c;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePassesAligatorNavigationHelper implements MmdpManagePassesNavigationHelper {

    @NotNull
    private final c navigator;

    @Inject
    public MmdpManagePassesAligatorNavigationHelper(@NotNull c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "navigator");
        this.navigator = cVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesNavigationHelper
    public void navigateTo(@NotNull MmdpManagePassesDestination destination) throws NoWhenBranchMatchedException {
        DeepLinkNavigationEntry deepLinkNavigationEntryCreateNavigationEntry$default;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination instanceof MmdpManagePassesDestination.LearnMore) {
            MmdpLearnMoreCard.LearnMoreCardDestination typeOfDestination = ((MmdpManagePassesDestination.LearnMore) destination).getTypeOfDestination();
            if (typeOfDestination instanceof MmdpLearnMoreCard.LearnMoreCardDestination.Deeplink) {
                deepLinkNavigationEntryCreateNavigationEntry$default = new DeepLinkNavigationEntry.b(((MmdpLearnMoreCard.LearnMoreCardDestination.Deeplink) typeOfDestination).getValue()).k();
            } else {
                if (!Intrinsics.areEqual(typeOfDestination, MmdpLearnMoreCard.LearnMoreCardDestination.InternalLearnMore.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                deepLinkNavigationEntryCreateNavigationEntry$default = MmdpLearnMoreFragment.Companion.createNavigationEntry$default(MmdpLearnMoreFragment.INSTANCE, false, 1, null);
            }
            this.navigator.o(deepLinkNavigationEntryCreateNavigationEntry$default);
        }
    }
}
