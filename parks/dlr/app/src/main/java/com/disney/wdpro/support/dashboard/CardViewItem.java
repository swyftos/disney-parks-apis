package com.disney.wdpro.support.dashboard;

import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.dashboard.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u0011*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u0011B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0016J\b\u0010\r\u001a\u00020\nH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nH\u0016R\u0012\u0010\u0006\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardViewItem;", "T", "Lcom/disney/wdpro/support/dashboard/CardItem;", "", "<init>", "()V", "cardItem", "getCardItem", "()Lcom/disney/wdpro/support/dashboard/CardItem;", "isContentTheSame", "", "oldItem", "animationPlayed", "isAnimationPlayed", "setAnimationPlayed", "", Constants.VALUE, "Companion", "Lcom/disney/wdpro/support/dashboard/ImpressionTrackCardViewItem;", "Lcom/disney/wdpro/support/dashboard/OnboardingCardViewItem;", "Lcom/disney/wdpro/support/dashboard/ShowcaseLargeNCardViewItem;", "Lcom/disney/wdpro/support/dashboard/StatelessCardViewItem;", "Lcom/disney/wdpro/support/dashboard/TodaysInfoCardViewItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CardViewItem<T extends CardItem> {
    private boolean animationPlayed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0004\u001a\u0002H\u0005\"\f\b\u0001\u0010\u0005*\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ-\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0006\"\b\b\u0001\u0010\u0005*\u00020\b2\u0006\u0010\u0007\u001a\u0002H\u00052\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/support/dashboard/CardViewItem$Companion;", "", "<init>", "()V", "newInstance", "T", "Lcom/disney/wdpro/support/dashboard/CardViewItem;", "item", "Lcom/disney/wdpro/support/dashboard/CardItem;", "(Lcom/disney/wdpro/support/dashboard/CardItem;)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "copyInstance", "previous", "(Lcom/disney/wdpro/support/dashboard/CardItem;Lcom/disney/wdpro/support/dashboard/CardViewItem;)Lcom/disney/wdpro/support/dashboard/CardViewItem;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T extends CardItem> CardViewItem<?> copyInstance(@NotNull T item, @NotNull CardViewItem<?> previous) {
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

        /* JADX WARN: Incorrect return type in method signature: <T:Lcom/disney/wdpro/support/dashboard/CardViewItem<*>;>(Lcom/disney/wdpro/support/dashboard/CardItem;)TT; */
        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final CardViewItem newInstance(@NotNull CardItem item) {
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
            return CardItem.Module.RESORT_RESERVATION == item.getModuleId() ? new ImpressionTrackCardViewItem(item, objArr == true ? 1 : 0, i, defaultConstructorMarker) : new StatelessCardViewItem(item);
        }

        private Companion() {
        }
    }

    public /* synthetic */ CardViewItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract T getCardItem();

    /* JADX INFO: renamed from: isAnimationPlayed, reason: from getter */
    public boolean getAnimationPlayed() {
        return this.animationPlayed;
    }

    public boolean isContentTheSame(@NotNull CardViewItem<?> oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return Intrinsics.areEqual(getCardItem(), oldItem.getCardItem());
    }

    public void setAnimationPlayed(boolean value) {
        this.animationPlayed = value;
    }

    private CardViewItem() {
    }
}
