package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.support.dashboard.CardItem;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CardViewItem.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u0010*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u0010B\u0007\b\u0004¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u0006H\u0016J\u0014\u0010\u000b\u001a\u00020\u00062\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0005\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "()V", "animationPlayed", "", "cardItem", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/CardItem;", "isAnimationPlayed", "isContentTheSame", "oldItem", "setAnimationPlayed", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Companion", "Lcom/disney/wdpro/support/dashboard/ImpressionTrackCardViewItem;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class CardViewItem<T extends CardItem> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean animationPlayed;

    public /* synthetic */ CardViewItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract T getCardItem();

    /* JADX INFO: compiled from: CardViewItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J-\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\"\b\b\u0001\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\tJ!\u0010\n\u001a\u0002H\u0005\"\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardViewItem$Companion;", "", "()V", "copyInstance", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "item", "previous", "(Lcom/disney/wdpro/support/dashboard/CardItem;Lcom/disney/wdpro/support/dashboard/CardViewItem;)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "newInstance", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Incorrect return type in method signature: <T:Lcom/disney/wdpro/support/dashboard/CardViewItem<*>;>(Lcom/disney/wdpro/support/dashboard/CardItem;)TT; */
        /* JADX WARN: Multi-variable type inference failed */
        public final CardViewItem newInstance(CardItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i = 2;
            int i2 = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            if (item instanceof TodaysInfoCardItem) {
                return new TodaysInfoCardViewItem((TodaysInfoCardItem) item, i2, i, defaultConstructorMarker);
            }
            if (item instanceof ShowcaseLargeNCardItem) {
                return new ShowcaseLargeNCardViewItem((ShowcaseLargeNCardItem) item, objArr4 == true ? 1 : 0, i, defaultConstructorMarker);
            }
            if (item instanceof OnboardingCardItem) {
                return new OnboardingCardViewItem((OnboardingCardItem) item, null, false, 6, null);
            }
            if (CardItem.Module.OFFER_LOB_1 == item.getModuleId()) {
                return new ImpressionTrackCardViewItem(item, objArr3 == true ? 1 : 0, i, defaultConstructorMarker);
            }
            if (CardItem.Module.OFFER_LOB_2 == item.getModuleId()) {
                return new ImpressionTrackCardViewItem(item, objArr2 == true ? 1 : 0, i, defaultConstructorMarker);
            }
            if (CardItem.Module.RESORT_RESERVATION == item.getModuleId()) {
                return new ImpressionTrackCardViewItem(item, objArr == true ? 1 : 0, i, defaultConstructorMarker);
            }
            return new StatelessCardViewItem(item);
        }

        public final <T extends CardItem> CardViewItem<?> copyInstance(T item, CardViewItem<?> previous) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(previous, "previous");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i = 2;
            boolean z = false;
            if (CardItem.Module.OFFER_LOB_1 != item.getModuleId() && CardItem.Module.OFFER_LOB_2 != item.getModuleId() && CardItem.Module.RESORT_RESERVATION != item.getModuleId()) {
                if (Intrinsics.areEqual(item, previous.getCardItem())) {
                    return previous;
                }
                if (item instanceof TodaysInfoCardItem) {
                    return TodaysInfoCardViewItem.copy$default((TodaysInfoCardViewItem) previous, (TodaysInfoCardItem) item, 0, 2, null);
                }
                if (item instanceof ShowcaseLargeNCardItem) {
                    return ShowcaseLargeNCardViewItem.copy$default((ShowcaseLargeNCardViewItem) previous, (ShowcaseLargeNCardItem) item, 0, 2, null);
                }
                return item instanceof OnboardingCardItem ? OnboardingCardViewItem.copy$default((OnboardingCardViewItem) previous, (OnboardingCardItem) item, null, false, 6, null) : new StatelessCardViewItem(item);
            }
            return new ImpressionTrackCardViewItem(item, z, i, defaultConstructorMarker);
        }
    }

    private CardViewItem() {
    }

    public boolean isContentTheSame(CardViewItem<?> oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return Intrinsics.areEqual(getCardItem(), oldItem.getCardItem());
    }

    /* JADX INFO: renamed from: isAnimationPlayed, reason: from getter */
    public boolean getAnimationPlayed() {
        return this.animationPlayed;
    }

    public void setAnimationPlayed(boolean value) {
        this.animationPlayed = value;
    }
}
