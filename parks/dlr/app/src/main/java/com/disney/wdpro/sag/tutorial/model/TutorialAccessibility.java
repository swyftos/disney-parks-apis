package com.disney.wdpro.sag.tutorial.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0017HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006#"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/model/TutorialAccessibility;", "Landroid/os/Parcelable;", "dismissButton", "", "lottieAnimation", "step", "message", "nextButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDismissButton", "()Ljava/lang/String;", "getLottieAnimation", "getStep", "getMessage", "getNextButton", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TutorialAccessibility implements Parcelable {

    @NotNull
    private final String dismissButton;

    @NotNull
    private final String lottieAnimation;

    @NotNull
    private final String message;

    @NotNull
    private final String nextButton;

    @NotNull
    private final String step;

    @NotNull
    public static final Parcelable.Creator<TutorialAccessibility> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TutorialAccessibility> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialAccessibility createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TutorialAccessibility(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialAccessibility[] newArray(int i) {
            return new TutorialAccessibility[i];
        }
    }

    public TutorialAccessibility(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "dismissButton");
        Intrinsics.checkNotNullParameter(str2, "lottieAnimation");
        Intrinsics.checkNotNullParameter(str3, "step");
        Intrinsics.checkNotNullParameter(str4, "message");
        Intrinsics.checkNotNullParameter(str5, "nextButton");
        this.dismissButton = str;
        this.lottieAnimation = str2;
        this.step = str3;
        this.message = str4;
        this.nextButton = str5;
    }

    public static /* synthetic */ TutorialAccessibility copy$default(TutorialAccessibility tutorialAccessibility, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tutorialAccessibility.dismissButton;
        }
        if ((i & 2) != 0) {
            str2 = tutorialAccessibility.lottieAnimation;
        }
        if ((i & 4) != 0) {
            str3 = tutorialAccessibility.step;
        }
        if ((i & 8) != 0) {
            str4 = tutorialAccessibility.message;
        }
        if ((i & 16) != 0) {
            str5 = tutorialAccessibility.nextButton;
        }
        String str6 = str5;
        String str7 = str3;
        return tutorialAccessibility.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDismissButton() {
        return this.dismissButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLottieAnimation() {
        return this.lottieAnimation;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStep() {
        return this.step;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNextButton() {
        return this.nextButton;
    }

    @NotNull
    public final TutorialAccessibility copy(@NotNull String dismissButton, @NotNull String lottieAnimation, @NotNull String step, @NotNull String message, @NotNull String nextButton) {
        Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
        Intrinsics.checkNotNullParameter(lottieAnimation, "lottieAnimation");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(nextButton, "nextButton");
        return new TutorialAccessibility(dismissButton, lottieAnimation, step, message, nextButton);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TutorialAccessibility)) {
            return false;
        }
        TutorialAccessibility tutorialAccessibility = (TutorialAccessibility) other;
        return Intrinsics.areEqual(this.dismissButton, tutorialAccessibility.dismissButton) && Intrinsics.areEqual(this.lottieAnimation, tutorialAccessibility.lottieAnimation) && Intrinsics.areEqual(this.step, tutorialAccessibility.step) && Intrinsics.areEqual(this.message, tutorialAccessibility.message) && Intrinsics.areEqual(this.nextButton, tutorialAccessibility.nextButton);
    }

    @NotNull
    public final String getDismissButton() {
        return this.dismissButton;
    }

    @NotNull
    public final String getLottieAnimation() {
        return this.lottieAnimation;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getNextButton() {
        return this.nextButton;
    }

    @NotNull
    public final String getStep() {
        return this.step;
    }

    public int hashCode() {
        return (((((((this.dismissButton.hashCode() * 31) + this.lottieAnimation.hashCode()) * 31) + this.step.hashCode()) * 31) + this.message.hashCode()) * 31) + this.nextButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "TutorialAccessibility(dismissButton=" + this.dismissButton + ", lottieAnimation=" + this.lottieAnimation + ", step=" + this.step + ", message=" + this.message + ", nextButton=" + this.nextButton + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.dismissButton);
        dest.writeString(this.lottieAnimation);
        dest.writeString(this.step);
        dest.writeString(this.message);
        dest.writeString(this.nextButton);
    }
}
