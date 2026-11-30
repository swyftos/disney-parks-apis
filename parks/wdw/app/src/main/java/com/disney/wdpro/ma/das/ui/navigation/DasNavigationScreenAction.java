package com.disney.wdpro.ma.das.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.das.ui.booking.jam.config.DasJamNavData;
import com.disney.wdpro.ma.das.ui.booking.party_selection.navigation.DasBookingPartyNavData;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.navigation.DasPrimarySelectionNavData;
import com.disney.wdpro.ma.das.ui.booking.review_confirm.config.DasReviewAndConfirmNavData;
import com.disney.wdpro.ma.support.navigation.ScreenAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u00012\u00020\u0002:\u0005\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "Lcom/disney/wdpro/ma/support/navigation/ScreenAction;", "Landroid/os/Parcelable;", "<init>", "()V", "SelectPrimaryGuestAction", "CreatePartyAction", "JamAction", "ReviewAndConfirmAction", "ImportantDetailsAction", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$CreatePartyAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$ImportantDetailsAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$JamAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$ReviewAndConfirmAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$SelectPrimaryGuestAction;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class DasNavigationScreenAction implements ScreenAction, Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$CreatePartyAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "withAnimation", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;Z)V", "getNavData", "()Lcom/disney/wdpro/ma/das/ui/booking/party_selection/navigation/DasBookingPartyNavData;", "getWithAnimation", "()Z", "component1", "component2", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CreatePartyAction extends DasNavigationScreenAction {

        @NotNull
        private final DasBookingPartyNavData navData;
        private final boolean withAnimation;

        @NotNull
        public static final Parcelable.Creator<CreatePartyAction> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<CreatePartyAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CreatePartyAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new CreatePartyAction(DasBookingPartyNavData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final CreatePartyAction[] newArray(int i) {
                return new CreatePartyAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreatePartyAction(@NotNull DasBookingPartyNavData dasBookingPartyNavData, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(dasBookingPartyNavData, "navData");
            this.navData = dasBookingPartyNavData;
            this.withAnimation = z;
        }

        public static /* synthetic */ CreatePartyAction copy$default(CreatePartyAction createPartyAction, DasBookingPartyNavData dasBookingPartyNavData, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                dasBookingPartyNavData = createPartyAction.navData;
            }
            if ((i & 2) != 0) {
                z = createPartyAction.withAnimation;
            }
            return createPartyAction.copy(dasBookingPartyNavData, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasBookingPartyNavData getNavData() {
            return this.navData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWithAnimation() {
            return this.withAnimation;
        }

        @NotNull
        public final CreatePartyAction copy(@NotNull DasBookingPartyNavData navData, boolean withAnimation) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            return new CreatePartyAction(navData, withAnimation);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreatePartyAction)) {
                return false;
            }
            CreatePartyAction createPartyAction = (CreatePartyAction) other;
            return Intrinsics.areEqual(this.navData, createPartyAction.navData) && this.withAnimation == createPartyAction.withAnimation;
        }

        @NotNull
        public final DasBookingPartyNavData getNavData() {
            return this.navData;
        }

        public final boolean getWithAnimation() {
            return this.withAnimation;
        }

        public int hashCode() {
            return (this.navData.hashCode() * 31) + Boolean.hashCode(this.withAnimation);
        }

        @NotNull
        public String toString() {
            return "CreatePartyAction(navData=" + this.navData + ", withAnimation=" + this.withAnimation + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.navData.writeToParcel(dest, flags);
            dest.writeInt(this.withAnimation ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$ImportantDetailsAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "<init>", "()V", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ImportantDetailsAction extends DasNavigationScreenAction {

        @NotNull
        public static final ImportantDetailsAction INSTANCE = new ImportantDetailsAction();

        @NotNull
        public static final Parcelable.Creator<ImportantDetailsAction> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ImportantDetailsAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImportantDetailsAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return ImportantDetailsAction.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ImportantDetailsAction[] newArray(int i) {
                return new ImportantDetailsAction[i];
            }
        }

        private ImportantDetailsAction() {
            super(null);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$JamAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;)V", "getNavData", "()Lcom/disney/wdpro/ma/das/ui/booking/jam/config/DasJamNavData;", "component1", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class JamAction extends DasNavigationScreenAction {

        @NotNull
        private final DasJamNavData navData;

        @NotNull
        public static final Parcelable.Creator<JamAction> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<JamAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final JamAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new JamAction(DasJamNavData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final JamAction[] newArray(int i) {
                return new JamAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JamAction(@NotNull DasJamNavData dasJamNavData) {
            super(null);
            Intrinsics.checkNotNullParameter(dasJamNavData, "navData");
            this.navData = dasJamNavData;
        }

        public static /* synthetic */ JamAction copy$default(JamAction jamAction, DasJamNavData dasJamNavData, int i, Object obj) {
            if ((i & 1) != 0) {
                dasJamNavData = jamAction.navData;
            }
            return jamAction.copy(dasJamNavData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasJamNavData getNavData() {
            return this.navData;
        }

        @NotNull
        public final JamAction copy(@NotNull DasJamNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            return new JamAction(navData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof JamAction) && Intrinsics.areEqual(this.navData, ((JamAction) other).navData);
        }

        @NotNull
        public final DasJamNavData getNavData() {
            return this.navData;
        }

        public int hashCode() {
            return this.navData.hashCode();
        }

        @NotNull
        public String toString() {
            return "JamAction(navData=" + this.navData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.navData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$ReviewAndConfirmAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;)V", "getNavData", "()Lcom/disney/wdpro/ma/das/ui/booking/review_confirm/config/DasReviewAndConfirmNavData;", "component1", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewAndConfirmAction extends DasNavigationScreenAction {

        @NotNull
        private final DasReviewAndConfirmNavData navData;

        @NotNull
        public static final Parcelable.Creator<ReviewAndConfirmAction> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ReviewAndConfirmAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewAndConfirmAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ReviewAndConfirmAction(DasReviewAndConfirmNavData.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final ReviewAndConfirmAction[] newArray(int i) {
                return new ReviewAndConfirmAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReviewAndConfirmAction(@NotNull DasReviewAndConfirmNavData dasReviewAndConfirmNavData) {
            super(null);
            Intrinsics.checkNotNullParameter(dasReviewAndConfirmNavData, "navData");
            this.navData = dasReviewAndConfirmNavData;
        }

        public static /* synthetic */ ReviewAndConfirmAction copy$default(ReviewAndConfirmAction reviewAndConfirmAction, DasReviewAndConfirmNavData dasReviewAndConfirmNavData, int i, Object obj) {
            if ((i & 1) != 0) {
                dasReviewAndConfirmNavData = reviewAndConfirmAction.navData;
            }
            return reviewAndConfirmAction.copy(dasReviewAndConfirmNavData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasReviewAndConfirmNavData getNavData() {
            return this.navData;
        }

        @NotNull
        public final ReviewAndConfirmAction copy(@NotNull DasReviewAndConfirmNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            return new ReviewAndConfirmAction(navData);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReviewAndConfirmAction) && Intrinsics.areEqual(this.navData, ((ReviewAndConfirmAction) other).navData);
        }

        @NotNull
        public final DasReviewAndConfirmNavData getNavData() {
            return this.navData;
        }

        public int hashCode() {
            return this.navData.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewAndConfirmAction(navData=" + this.navData + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.navData.writeToParcel(dest, flags);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction$SelectPrimaryGuestAction;", "Lcom/disney/wdpro/ma/das/ui/navigation/DasNavigationScreenAction;", "navData", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "withAnimation", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;Z)V", "getNavData", "()Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/navigation/DasPrimarySelectionNavData;", "getWithAnimation", "()Z", "component1", "component2", "copy", "describeContents", _UrlKt.FRAGMENT_ENCODE_SET, "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "writeToParcel", _UrlKt.FRAGMENT_ENCODE_SET, "dest", "Landroid/os/Parcel;", "flags", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectPrimaryGuestAction extends DasNavigationScreenAction {

        @NotNull
        private final DasPrimarySelectionNavData navData;
        private final boolean withAnimation;

        @NotNull
        public static final Parcelable.Creator<SelectPrimaryGuestAction> CREATOR = new Creator();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SelectPrimaryGuestAction> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SelectPrimaryGuestAction createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SelectPrimaryGuestAction(DasPrimarySelectionNavData.CREATOR.createFromParcel(parcel), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SelectPrimaryGuestAction[] newArray(int i) {
                return new SelectPrimaryGuestAction[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectPrimaryGuestAction(@NotNull DasPrimarySelectionNavData dasPrimarySelectionNavData, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(dasPrimarySelectionNavData, "navData");
            this.navData = dasPrimarySelectionNavData;
            this.withAnimation = z;
        }

        public static /* synthetic */ SelectPrimaryGuestAction copy$default(SelectPrimaryGuestAction selectPrimaryGuestAction, DasPrimarySelectionNavData dasPrimarySelectionNavData, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                dasPrimarySelectionNavData = selectPrimaryGuestAction.navData;
            }
            if ((i & 2) != 0) {
                z = selectPrimaryGuestAction.withAnimation;
            }
            return selectPrimaryGuestAction.copy(dasPrimarySelectionNavData, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasPrimarySelectionNavData getNavData() {
            return this.navData;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getWithAnimation() {
            return this.withAnimation;
        }

        @NotNull
        public final SelectPrimaryGuestAction copy(@NotNull DasPrimarySelectionNavData navData, boolean withAnimation) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            return new SelectPrimaryGuestAction(navData, withAnimation);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SelectPrimaryGuestAction)) {
                return false;
            }
            SelectPrimaryGuestAction selectPrimaryGuestAction = (SelectPrimaryGuestAction) other;
            return Intrinsics.areEqual(this.navData, selectPrimaryGuestAction.navData) && this.withAnimation == selectPrimaryGuestAction.withAnimation;
        }

        @NotNull
        public final DasPrimarySelectionNavData getNavData() {
            return this.navData;
        }

        public final boolean getWithAnimation() {
            return this.withAnimation;
        }

        public int hashCode() {
            return (this.navData.hashCode() * 31) + Boolean.hashCode(this.withAnimation);
        }

        @NotNull
        public String toString() {
            return "SelectPrimaryGuestAction(navData=" + this.navData + ", withAnimation=" + this.withAnimation + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.navData.writeToParcel(dest, flags);
            dest.writeInt(this.withAnimation ? 1 : 0);
        }
    }

    public /* synthetic */ DasNavigationScreenAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DasNavigationScreenAction() {
    }
}
