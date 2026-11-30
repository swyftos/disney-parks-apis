package com.disney.wdpro.mmdp.manage.navigator;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination;", "", "<init>", "()V", "LearnMore", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination$LearnMore;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpManagePassesDestination {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination$LearnMore;", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesDestination;", "typeOfDestination", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;)V", "getTypeOfDestination", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LearnMore extends MmdpManagePassesDestination {

        @NotNull
        private final MmdpLearnMoreCard.LearnMoreCardDestination typeOfDestination;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LearnMore(@NotNull MmdpLearnMoreCard.LearnMoreCardDestination learnMoreCardDestination) {
            super(null);
            Intrinsics.checkNotNullParameter(learnMoreCardDestination, "typeOfDestination");
            this.typeOfDestination = learnMoreCardDestination;
        }

        public static /* synthetic */ LearnMore copy$default(LearnMore learnMore, MmdpLearnMoreCard.LearnMoreCardDestination learnMoreCardDestination, int i, Object obj) {
            if ((i & 1) != 0) {
                learnMoreCardDestination = learnMore.typeOfDestination;
            }
            return learnMore.copy(learnMoreCardDestination);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MmdpLearnMoreCard.LearnMoreCardDestination getTypeOfDestination() {
            return this.typeOfDestination;
        }

        @NotNull
        public final LearnMore copy(@NotNull MmdpLearnMoreCard.LearnMoreCardDestination typeOfDestination) {
            Intrinsics.checkNotNullParameter(typeOfDestination, "typeOfDestination");
            return new LearnMore(typeOfDestination);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LearnMore) && Intrinsics.areEqual(this.typeOfDestination, ((LearnMore) other).typeOfDestination);
        }

        @NotNull
        public final MmdpLearnMoreCard.LearnMoreCardDestination getTypeOfDestination() {
            return this.typeOfDestination;
        }

        public int hashCode() {
            return this.typeOfDestination.hashCode();
        }

        @NotNull
        public String toString() {
            return "LearnMore(typeOfDestination=" + this.typeOfDestination + ")";
        }
    }

    public /* synthetic */ MmdpManagePassesDestination(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MmdpManagePassesDestination() {
    }
}
