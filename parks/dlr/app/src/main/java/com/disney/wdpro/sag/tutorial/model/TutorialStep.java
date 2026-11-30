package com.disney.wdpro.sag.tutorial.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jg\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0006\u0010+\u001a\u00020\u0005J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00067"}, d2 = {"Lcom/disney/wdpro/sag/tutorial/model/TutorialStep;", "Landroid/os/Parcelable;", "text", "", "lottieAsset", "", "dismissButtonText", "nextButtonText", "stepNumberText", "totalSteps", "currentStep", "analytics", "Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;", "accessibility", "Lcom/disney/wdpro/sag/tutorial/model/TutorialAccessibility;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;Lcom/disney/wdpro/sag/tutorial/model/TutorialAccessibility;)V", "getText", "()Ljava/lang/String;", "getLottieAsset", "()I", "setLottieAsset", "(I)V", "getDismissButtonText", "getNextButtonText", "getStepNumberText", "getTotalSteps", "getCurrentStep", "setCurrentStep", "getAnalytics", "()Lcom/disney/wdpro/sag/tutorial/model/TutorialAnalytics;", "getAccessibility", "()Lcom/disney/wdpro/sag/tutorial/model/TutorialAccessibility;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class TutorialStep implements Parcelable {

    @Nullable
    private final TutorialAccessibility accessibility;

    @Nullable
    private final TutorialAnalytics analytics;
    private int currentStep;

    @NotNull
    private final String dismissButtonText;
    private int lottieAsset;

    @NotNull
    private final String nextButtonText;

    @NotNull
    private final String stepNumberText;

    @NotNull
    private final String text;
    private final int totalSteps;

    @NotNull
    public static final Parcelable.Creator<TutorialStep> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TutorialStep> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialStep createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TutorialStep(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : TutorialAnalytics.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? TutorialAccessibility.CREATOR.createFromParcel(parcel) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final TutorialStep[] newArray(int i) {
            return new TutorialStep[i];
        }
    }

    public TutorialStep(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, int i3, @Nullable TutorialAnalytics tutorialAnalytics, @Nullable TutorialAccessibility tutorialAccessibility) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "dismissButtonText");
        Intrinsics.checkNotNullParameter(str3, "nextButtonText");
        Intrinsics.checkNotNullParameter(str4, "stepNumberText");
        this.text = str;
        this.lottieAsset = i;
        this.dismissButtonText = str2;
        this.nextButtonText = str3;
        this.stepNumberText = str4;
        this.totalSteps = i2;
        this.currentStep = i3;
        this.analytics = tutorialAnalytics;
        this.accessibility = tutorialAccessibility;
    }

    public static /* synthetic */ TutorialStep copy$default(TutorialStep tutorialStep, String str, int i, String str2, String str3, String str4, int i2, int i3, TutorialAnalytics tutorialAnalytics, TutorialAccessibility tutorialAccessibility, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = tutorialStep.text;
        }
        if ((i4 & 2) != 0) {
            i = tutorialStep.lottieAsset;
        }
        if ((i4 & 4) != 0) {
            str2 = tutorialStep.dismissButtonText;
        }
        if ((i4 & 8) != 0) {
            str3 = tutorialStep.nextButtonText;
        }
        if ((i4 & 16) != 0) {
            str4 = tutorialStep.stepNumberText;
        }
        if ((i4 & 32) != 0) {
            i2 = tutorialStep.totalSteps;
        }
        if ((i4 & 64) != 0) {
            i3 = tutorialStep.currentStep;
        }
        if ((i4 & 128) != 0) {
            tutorialAnalytics = tutorialStep.analytics;
        }
        if ((i4 & 256) != 0) {
            tutorialAccessibility = tutorialStep.accessibility;
        }
        TutorialAnalytics tutorialAnalytics2 = tutorialAnalytics;
        TutorialAccessibility tutorialAccessibility2 = tutorialAccessibility;
        int i5 = i2;
        int i6 = i3;
        String str5 = str4;
        String str6 = str2;
        return tutorialStep.copy(str, i, str6, str3, str5, i5, i6, tutorialAnalytics2, tutorialAccessibility2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLottieAsset() {
        return this.lottieAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDismissButtonText() {
        return this.dismissButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStepNumberText() {
        return this.stepNumberText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalSteps() {
        return this.totalSteps;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentStep() {
        return this.currentStep;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TutorialAnalytics getAnalytics() {
        return this.analytics;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TutorialAccessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final TutorialStep copy(@NotNull String text, int lottieAsset, @NotNull String dismissButtonText, @NotNull String nextButtonText, @NotNull String stepNumberText, int totalSteps, int currentStep, @Nullable TutorialAnalytics analytics, @Nullable TutorialAccessibility accessibility) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(dismissButtonText, "dismissButtonText");
        Intrinsics.checkNotNullParameter(nextButtonText, "nextButtonText");
        Intrinsics.checkNotNullParameter(stepNumberText, "stepNumberText");
        return new TutorialStep(text, lottieAsset, dismissButtonText, nextButtonText, stepNumberText, totalSteps, currentStep, analytics, accessibility);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TutorialStep)) {
            return false;
        }
        TutorialStep tutorialStep = (TutorialStep) other;
        return Intrinsics.areEqual(this.text, tutorialStep.text) && this.lottieAsset == tutorialStep.lottieAsset && Intrinsics.areEqual(this.dismissButtonText, tutorialStep.dismissButtonText) && Intrinsics.areEqual(this.nextButtonText, tutorialStep.nextButtonText) && Intrinsics.areEqual(this.stepNumberText, tutorialStep.stepNumberText) && this.totalSteps == tutorialStep.totalSteps && this.currentStep == tutorialStep.currentStep && Intrinsics.areEqual(this.analytics, tutorialStep.analytics) && Intrinsics.areEqual(this.accessibility, tutorialStep.accessibility);
    }

    @Nullable
    public final TutorialAccessibility getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final TutorialAnalytics getAnalytics() {
        return this.analytics;
    }

    public final int getCurrentStep() {
        return this.currentStep;
    }

    @NotNull
    public final String getDismissButtonText() {
        return this.dismissButtonText;
    }

    public final int getLottieAsset() {
        return this.lottieAsset;
    }

    @NotNull
    public final String getNextButtonText() {
        return this.nextButtonText;
    }

    @NotNull
    public final String getStepNumberText() {
        return this.stepNumberText;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTotalSteps() {
        return this.totalSteps;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.text.hashCode() * 31) + Integer.hashCode(this.lottieAsset)) * 31) + this.dismissButtonText.hashCode()) * 31) + this.nextButtonText.hashCode()) * 31) + this.stepNumberText.hashCode()) * 31) + Integer.hashCode(this.totalSteps)) * 31) + Integer.hashCode(this.currentStep)) * 31;
        TutorialAnalytics tutorialAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (tutorialAnalytics == null ? 0 : tutorialAnalytics.hashCode())) * 31;
        TutorialAccessibility tutorialAccessibility = this.accessibility;
        return iHashCode2 + (tutorialAccessibility != null ? tutorialAccessibility.hashCode() : 0);
    }

    public final void setCurrentStep(int i) {
        this.currentStep = i;
    }

    public final void setLottieAsset(int i) {
        this.lottieAsset = i;
    }

    @NotNull
    public String toString() {
        return "TutorialStep(text=" + this.text + ", lottieAsset=" + this.lottieAsset + ", dismissButtonText=" + this.dismissButtonText + ", nextButtonText=" + this.nextButtonText + ", stepNumberText=" + this.stepNumberText + ", totalSteps=" + this.totalSteps + ", currentStep=" + this.currentStep + ", analytics=" + this.analytics + ", accessibility=" + this.accessibility + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeInt(this.lottieAsset);
        dest.writeString(this.dismissButtonText);
        dest.writeString(this.nextButtonText);
        dest.writeString(this.stepNumberText);
        dest.writeInt(this.totalSteps);
        dest.writeInt(this.currentStep);
        TutorialAnalytics tutorialAnalytics = this.analytics;
        if (tutorialAnalytics == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tutorialAnalytics.writeToParcel(dest, flags);
        }
        TutorialAccessibility tutorialAccessibility = this.accessibility;
        if (tutorialAccessibility == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            tutorialAccessibility.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ TutorialStep(String str, int i, String str2, String str3, String str4, int i2, int i3, TutorialAnalytics tutorialAnalytics, TutorialAccessibility tutorialAccessibility, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? -1 : i, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "" : str3, (i4 & 16) != 0 ? "" : str4, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, tutorialAnalytics, tutorialAccessibility);
    }
}
