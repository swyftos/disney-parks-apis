package com.go.disney.disneycruise.onboard.model.paymentmethod;

import androidx.annotation.Keep;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.common.model.ListItemModel;
import com.go.disney.disneycruise.common.model.PinScreenModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaymentMethodScreenModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0017\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u0017\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0003J±\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000fHÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$¨\u0006<"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentMethodScreenModel;", "", "pageTitle", "", "pageTitleAccessibility", "paymentInformation", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentInformationModel;", "questionTextField", "questionTextFieldAccessibility", "paymentCoverage", "Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentCoverageModel;", "pinScreen", "Lcom/go/disney/disneycruise/common/model/PinScreenModel;", "pinScreenAccessibility", "feedback", "", "Lcom/go/disney/disneycruise/common/model/ListItemModel;", "stateAnalytics", "Lcom/go/disney/disneycruise/common/model/Analytics;", "dismissAnalytics", "functionalAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentInformationModel;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentCoverageModel;Lcom/go/disney/disneycruise/common/model/PinScreenModel;Lcom/go/disney/disneycruise/common/model/PinScreenModel;Ljava/util/Map;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/util/Map;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getPaymentInformation", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentInformationModel;", "getQuestionTextField", "getQuestionTextFieldAccessibility", "getPaymentCoverage", "()Lcom/go/disney/disneycruise/onboard/model/paymentmethod/PaymentCoverageModel;", "getPinScreen", "()Lcom/go/disney/disneycruise/common/model/PinScreenModel;", "getPinScreenAccessibility", "getFeedback", "()Ljava/util/Map;", "getStateAnalytics", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getDismissAnalytics", "getFunctionalAnalytics", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PaymentMethodScreenModel {
    private final Analytics dismissAnalytics;
    private final Map<String, ListItemModel> feedback;
    private final Map<String, Analytics> functionalAnalytics;
    private final String pageTitle;
    private final String pageTitleAccessibility;
    private final PaymentCoverageModel paymentCoverage;
    private final PaymentInformationModel paymentInformation;
    private final PinScreenModel pinScreen;
    private final PinScreenModel pinScreenAccessibility;
    private final String questionTextField;
    private final String questionTextFieldAccessibility;
    private final Analytics stateAnalytics;

    public PaymentMethodScreenModel() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PaymentMethodScreenModel copy$default(PaymentMethodScreenModel paymentMethodScreenModel, String str, String str2, PaymentInformationModel paymentInformationModel, String str3, String str4, PaymentCoverageModel paymentCoverageModel, PinScreenModel pinScreenModel, PinScreenModel pinScreenModel2, Map map, Analytics analytics, Analytics analytics2, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = paymentMethodScreenModel.pageTitle;
        }
        if ((i & 2) != 0) {
            str2 = paymentMethodScreenModel.pageTitleAccessibility;
        }
        if ((i & 4) != 0) {
            paymentInformationModel = paymentMethodScreenModel.paymentInformation;
        }
        if ((i & 8) != 0) {
            str3 = paymentMethodScreenModel.questionTextField;
        }
        if ((i & 16) != 0) {
            str4 = paymentMethodScreenModel.questionTextFieldAccessibility;
        }
        if ((i & 32) != 0) {
            paymentCoverageModel = paymentMethodScreenModel.paymentCoverage;
        }
        if ((i & 64) != 0) {
            pinScreenModel = paymentMethodScreenModel.pinScreen;
        }
        if ((i & 128) != 0) {
            pinScreenModel2 = paymentMethodScreenModel.pinScreenAccessibility;
        }
        if ((i & 256) != 0) {
            map = paymentMethodScreenModel.feedback;
        }
        if ((i & 512) != 0) {
            analytics = paymentMethodScreenModel.stateAnalytics;
        }
        if ((i & 1024) != 0) {
            analytics2 = paymentMethodScreenModel.dismissAnalytics;
        }
        if ((i & 2048) != 0) {
            map2 = paymentMethodScreenModel.functionalAnalytics;
        }
        Analytics analytics3 = analytics2;
        Map map3 = map2;
        Map map4 = map;
        Analytics analytics4 = analytics;
        PinScreenModel pinScreenModel3 = pinScreenModel;
        PinScreenModel pinScreenModel4 = pinScreenModel2;
        String str5 = str4;
        PaymentCoverageModel paymentCoverageModel2 = paymentCoverageModel;
        return paymentMethodScreenModel.copy(str, str2, paymentInformationModel, str3, str5, paymentCoverageModel2, pinScreenModel3, pinScreenModel4, map4, analytics4, analytics3, map3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> component12() {
        return this.functionalAnalytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaymentInformationModel getPaymentInformation() {
        return this.paymentInformation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuestionTextField() {
        return this.questionTextField;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQuestionTextFieldAccessibility() {
        return this.questionTextFieldAccessibility;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final PaymentCoverageModel getPaymentCoverage() {
        return this.paymentCoverage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PinScreenModel getPinScreen() {
        return this.pinScreen;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PinScreenModel getPinScreenAccessibility() {
        return this.pinScreenAccessibility;
    }

    public final Map<String, ListItemModel> component9() {
        return this.feedback;
    }

    public final PaymentMethodScreenModel copy(String pageTitle, String pageTitleAccessibility, PaymentInformationModel paymentInformation, String questionTextField, String questionTextFieldAccessibility, PaymentCoverageModel paymentCoverage, PinScreenModel pinScreen, PinScreenModel pinScreenAccessibility, Map<String, ListItemModel> feedback, Analytics stateAnalytics, Analytics dismissAnalytics, Map<String, Analytics> functionalAnalytics) {
        return new PaymentMethodScreenModel(pageTitle, pageTitleAccessibility, paymentInformation, questionTextField, questionTextFieldAccessibility, paymentCoverage, pinScreen, pinScreenAccessibility, feedback, stateAnalytics, dismissAnalytics, functionalAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentMethodScreenModel)) {
            return false;
        }
        PaymentMethodScreenModel paymentMethodScreenModel = (PaymentMethodScreenModel) other;
        return Intrinsics.areEqual(this.pageTitle, paymentMethodScreenModel.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, paymentMethodScreenModel.pageTitleAccessibility) && Intrinsics.areEqual(this.paymentInformation, paymentMethodScreenModel.paymentInformation) && Intrinsics.areEqual(this.questionTextField, paymentMethodScreenModel.questionTextField) && Intrinsics.areEqual(this.questionTextFieldAccessibility, paymentMethodScreenModel.questionTextFieldAccessibility) && Intrinsics.areEqual(this.paymentCoverage, paymentMethodScreenModel.paymentCoverage) && Intrinsics.areEqual(this.pinScreen, paymentMethodScreenModel.pinScreen) && Intrinsics.areEqual(this.pinScreenAccessibility, paymentMethodScreenModel.pinScreenAccessibility) && Intrinsics.areEqual(this.feedback, paymentMethodScreenModel.feedback) && Intrinsics.areEqual(this.stateAnalytics, paymentMethodScreenModel.stateAnalytics) && Intrinsics.areEqual(this.dismissAnalytics, paymentMethodScreenModel.dismissAnalytics) && Intrinsics.areEqual(this.functionalAnalytics, paymentMethodScreenModel.functionalAnalytics);
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PaymentInformationModel paymentInformationModel = this.paymentInformation;
        int iHashCode3 = (iHashCode2 + (paymentInformationModel == null ? 0 : paymentInformationModel.hashCode())) * 31;
        String str3 = this.questionTextField;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.questionTextFieldAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PaymentCoverageModel paymentCoverageModel = this.paymentCoverage;
        int iHashCode6 = (iHashCode5 + (paymentCoverageModel == null ? 0 : paymentCoverageModel.hashCode())) * 31;
        PinScreenModel pinScreenModel = this.pinScreen;
        int iHashCode7 = (iHashCode6 + (pinScreenModel == null ? 0 : pinScreenModel.hashCode())) * 31;
        PinScreenModel pinScreenModel2 = this.pinScreenAccessibility;
        int iHashCode8 = (iHashCode7 + (pinScreenModel2 == null ? 0 : pinScreenModel2.hashCode())) * 31;
        Map<String, ListItemModel> map = this.feedback;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Analytics analytics = this.stateAnalytics;
        int iHashCode10 = (iHashCode9 + (analytics == null ? 0 : analytics.hashCode())) * 31;
        Analytics analytics2 = this.dismissAnalytics;
        int iHashCode11 = (iHashCode10 + (analytics2 == null ? 0 : analytics2.hashCode())) * 31;
        Map<String, Analytics> map2 = this.functionalAnalytics;
        return iHashCode11 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "PaymentMethodScreenModel(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", paymentInformation=" + this.paymentInformation + ", questionTextField=" + this.questionTextField + ", questionTextFieldAccessibility=" + this.questionTextFieldAccessibility + ", paymentCoverage=" + this.paymentCoverage + ", pinScreen=" + this.pinScreen + ", pinScreenAccessibility=" + this.pinScreenAccessibility + ", feedback=" + this.feedback + ", stateAnalytics=" + this.stateAnalytics + ", dismissAnalytics=" + this.dismissAnalytics + ", functionalAnalytics=" + this.functionalAnalytics + ")";
    }

    public PaymentMethodScreenModel(String str, String str2, PaymentInformationModel paymentInformationModel, String str3, String str4, PaymentCoverageModel paymentCoverageModel, PinScreenModel pinScreenModel, PinScreenModel pinScreenModel2, Map<String, ListItemModel> map, Analytics analytics, Analytics analytics2, Map<String, Analytics> map2) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.paymentInformation = paymentInformationModel;
        this.questionTextField = str3;
        this.questionTextFieldAccessibility = str4;
        this.paymentCoverage = paymentCoverageModel;
        this.pinScreen = pinScreenModel;
        this.pinScreenAccessibility = pinScreenModel2;
        this.feedback = map;
        this.stateAnalytics = analytics;
        this.dismissAnalytics = analytics2;
        this.functionalAnalytics = map2;
    }

    public /* synthetic */ PaymentMethodScreenModel(String str, String str2, PaymentInformationModel paymentInformationModel, String str3, String str4, PaymentCoverageModel paymentCoverageModel, PinScreenModel pinScreenModel, PinScreenModel pinScreenModel2, Map map, Analytics analytics, Analytics analytics2, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : paymentInformationModel, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : paymentCoverageModel, (i & 64) != 0 ? null : pinScreenModel, (i & 128) != 0 ? null : pinScreenModel2, (i & 256) != 0 ? null : map, (i & 512) != 0 ? null : analytics, (i & 1024) != 0 ? null : analytics2, (i & 2048) != 0 ? null : map2);
    }

    public final String getPageTitle() {
        return this.pageTitle;
    }

    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    public final PaymentInformationModel getPaymentInformation() {
        return this.paymentInformation;
    }

    public final String getQuestionTextField() {
        return this.questionTextField;
    }

    public final String getQuestionTextFieldAccessibility() {
        return this.questionTextFieldAccessibility;
    }

    public final PaymentCoverageModel getPaymentCoverage() {
        return this.paymentCoverage;
    }

    public final PinScreenModel getPinScreen() {
        return this.pinScreen;
    }

    public final PinScreenModel getPinScreenAccessibility() {
        return this.pinScreenAccessibility;
    }

    public final Map<String, ListItemModel> getFeedback() {
        return this.feedback;
    }

    public final Analytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public final Analytics getDismissAnalytics() {
        return this.dismissAnalytics;
    }

    public final Map<String, Analytics> getFunctionalAnalytics() {
        return this.functionalAnalytics;
    }
}
