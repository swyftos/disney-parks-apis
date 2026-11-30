package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.OrionFlexModsNavigationScreenAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_and_confirm/OrionFlexModsReviewAndConfirmConfig;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.SHOW_CLOSE_ICON_KEY, "", "guestReadyToReviewAction", "Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$GuestReadyToReview;", "<init>", "(ZLcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$GuestReadyToReview;)V", "getShowCloseIcon", "()Z", "getGuestReadyToReviewAction", "()Lcom/disney/wdpro/ma/orion/ui/navigation/flex/mods/OrionFlexModsNavigationScreenAction$GuestReadyToReview;", "component1", "component2", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsReviewAndConfirmConfig implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<OrionFlexModsReviewAndConfirmConfig> CREATOR = new Creator();

    @NotNull
    private final OrionFlexModsNavigationScreenAction.GuestReadyToReview guestReadyToReviewAction;
    private final boolean showCloseIcon;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlexModsReviewAndConfirmConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsReviewAndConfirmConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlexModsReviewAndConfirmConfig(parcel.readInt() != 0, OrionFlexModsNavigationScreenAction.GuestReadyToReview.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlexModsReviewAndConfirmConfig[] newArray(int i) {
            return new OrionFlexModsReviewAndConfirmConfig[i];
        }
    }

    public OrionFlexModsReviewAndConfirmConfig(boolean z, @NotNull OrionFlexModsNavigationScreenAction.GuestReadyToReview guestReadyToReview) {
        Intrinsics.checkNotNullParameter(guestReadyToReview, "guestReadyToReviewAction");
        this.showCloseIcon = z;
        this.guestReadyToReviewAction = guestReadyToReview;
    }

    public static /* synthetic */ OrionFlexModsReviewAndConfirmConfig copy$default(OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig, boolean z, OrionFlexModsNavigationScreenAction.GuestReadyToReview guestReadyToReview, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionFlexModsReviewAndConfirmConfig.showCloseIcon;
        }
        if ((i & 2) != 0) {
            guestReadyToReview = orionFlexModsReviewAndConfirmConfig.guestReadyToReviewAction;
        }
        return orionFlexModsReviewAndConfirmConfig.copy(z, guestReadyToReview);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionFlexModsNavigationScreenAction.GuestReadyToReview getGuestReadyToReviewAction() {
        return this.guestReadyToReviewAction;
    }

    @NotNull
    public final OrionFlexModsReviewAndConfirmConfig copy(boolean showCloseIcon, @NotNull OrionFlexModsNavigationScreenAction.GuestReadyToReview guestReadyToReviewAction) {
        Intrinsics.checkNotNullParameter(guestReadyToReviewAction, "guestReadyToReviewAction");
        return new OrionFlexModsReviewAndConfirmConfig(showCloseIcon, guestReadyToReviewAction);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsReviewAndConfirmConfig)) {
            return false;
        }
        OrionFlexModsReviewAndConfirmConfig orionFlexModsReviewAndConfirmConfig = (OrionFlexModsReviewAndConfirmConfig) other;
        return this.showCloseIcon == orionFlexModsReviewAndConfirmConfig.showCloseIcon && Intrinsics.areEqual(this.guestReadyToReviewAction, orionFlexModsReviewAndConfirmConfig.guestReadyToReviewAction);
    }

    @NotNull
    public final OrionFlexModsNavigationScreenAction.GuestReadyToReview getGuestReadyToReviewAction() {
        return this.guestReadyToReviewAction;
    }

    public final boolean getShowCloseIcon() {
        return this.showCloseIcon;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.showCloseIcon) * 31) + this.guestReadyToReviewAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsReviewAndConfirmConfig(showCloseIcon=" + this.showCloseIcon + ", guestReadyToReviewAction=" + this.guestReadyToReviewAction + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showCloseIcon ? 1 : 0);
        this.guestReadyToReviewAction.writeToParcel(dest, flags);
    }

    public /* synthetic */ OrionFlexModsReviewAndConfirmConfig(boolean z, OrionFlexModsNavigationScreenAction.GuestReadyToReview guestReadyToReview, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, guestReadyToReview);
    }
}
