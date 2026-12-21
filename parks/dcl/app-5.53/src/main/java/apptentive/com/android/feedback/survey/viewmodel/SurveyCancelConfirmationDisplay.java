package apptentive.com.android.feedback.survey.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyCancelConfirmationDisplay;", "", "title", "", "message", "positiveButtonMessage", "negativeButtonMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getNegativeButtonMessage", "getPositiveButtonMessage", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SurveyCancelConfirmationDisplay {
    private final String message;
    private final String negativeButtonMessage;
    private final String positiveButtonMessage;
    private final String title;

    public static /* synthetic */ SurveyCancelConfirmationDisplay copy$default(SurveyCancelConfirmationDisplay surveyCancelConfirmationDisplay, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = surveyCancelConfirmationDisplay.title;
        }
        if ((i & 2) != 0) {
            str2 = surveyCancelConfirmationDisplay.message;
        }
        if ((i & 4) != 0) {
            str3 = surveyCancelConfirmationDisplay.positiveButtonMessage;
        }
        if ((i & 8) != 0) {
            str4 = surveyCancelConfirmationDisplay.negativeButtonMessage;
        }
        return surveyCancelConfirmationDisplay.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPositiveButtonMessage() {
        return this.positiveButtonMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNegativeButtonMessage() {
        return this.negativeButtonMessage;
    }

    public final SurveyCancelConfirmationDisplay copy(String title, String message, String positiveButtonMessage, String negativeButtonMessage) {
        return new SurveyCancelConfirmationDisplay(title, message, positiveButtonMessage, negativeButtonMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyCancelConfirmationDisplay)) {
            return false;
        }
        SurveyCancelConfirmationDisplay surveyCancelConfirmationDisplay = (SurveyCancelConfirmationDisplay) other;
        return Intrinsics.areEqual(this.title, surveyCancelConfirmationDisplay.title) && Intrinsics.areEqual(this.message, surveyCancelConfirmationDisplay.message) && Intrinsics.areEqual(this.positiveButtonMessage, surveyCancelConfirmationDisplay.positiveButtonMessage) && Intrinsics.areEqual(this.negativeButtonMessage, surveyCancelConfirmationDisplay.negativeButtonMessage);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.positiveButtonMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.negativeButtonMessage;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "SurveyCancelConfirmationDisplay(title=" + this.title + ", message=" + this.message + ", positiveButtonMessage=" + this.positiveButtonMessage + ", negativeButtonMessage=" + this.negativeButtonMessage + ')';
    }

    public SurveyCancelConfirmationDisplay(String str, String str2, String str3, String str4) {
        this.title = str;
        this.message = str2;
        this.positiveButtonMessage = str3;
        this.negativeButtonMessage = str4;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getPositiveButtonMessage() {
        return this.positiveButtonMessage;
    }

    public final String getNegativeButtonMessage() {
        return this.negativeButtonMessage;
    }
}
