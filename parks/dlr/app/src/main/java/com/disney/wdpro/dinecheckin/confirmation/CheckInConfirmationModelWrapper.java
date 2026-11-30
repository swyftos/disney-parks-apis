package com.disney.wdpro.dinecheckin.confirmation;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationModelWrapper;", "", "header", "", "subHeader", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "walkUpTimeChange", "dynamicSectionsSummaries", "", "Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "contactNameSummary", "notificationWarning", "doneButtonText", "walkUpCancelButtonText", "viewMenuCtaAccessibility", "waitTimeModel", "Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;)V", "getHeader", "()Ljava/lang/String;", "getSubHeader", "getFacilityId", "getWalkUpTimeChange", "getDynamicSectionsSummaries", "()Ljava/util/List;", "getContactNameSummary", "()Lcom/disney/wdpro/dinecheckin/confirmation/CheckInConfirmationSummaryView$SummaryModel;", "getNotificationWarning", "getDoneButtonText", "getWalkUpCancelButtonText", "getViewMenuCtaAccessibility", "getWaitTimeModel", "()Lcom/disney/wdpro/dinecheckin/confirmation/ConfirmationWaitTimeModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInConfirmationModelWrapper {
    public static final int $stable = 8;

    @Nullable
    private final CheckInConfirmationSummaryView.SummaryModel contactNameSummary;

    @NotNull
    private final String doneButtonText;

    @NotNull
    private final List<CheckInConfirmationSummaryView.SummaryModel> dynamicSectionsSummaries;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String header;

    @NotNull
    private final String notificationWarning;

    @NotNull
    private final String subHeader;

    @NotNull
    private final String viewMenuCtaAccessibility;

    @NotNull
    private final ConfirmationWaitTimeModel waitTimeModel;

    @Nullable
    private final String walkUpCancelButtonText;

    @Nullable
    private final String walkUpTimeChange;

    public CheckInConfirmationModelWrapper(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull List<CheckInConfirmationSummaryView.SummaryModel> list, @Nullable CheckInConfirmationSummaryView.SummaryModel summaryModel, @NotNull String str5, @NotNull String str6, @Nullable String str7, @NotNull String str8, @NotNull ConfirmationWaitTimeModel confirmationWaitTimeModel) {
        Intrinsics.checkNotNullParameter(str, "header");
        Intrinsics.checkNotNullParameter(str2, "subHeader");
        Intrinsics.checkNotNullParameter(str3, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        Intrinsics.checkNotNullParameter(list, "dynamicSectionsSummaries");
        Intrinsics.checkNotNullParameter(str5, "notificationWarning");
        Intrinsics.checkNotNullParameter(str6, "doneButtonText");
        Intrinsics.checkNotNullParameter(str8, "viewMenuCtaAccessibility");
        Intrinsics.checkNotNullParameter(confirmationWaitTimeModel, "waitTimeModel");
        this.header = str;
        this.subHeader = str2;
        this.facilityId = str3;
        this.walkUpTimeChange = str4;
        this.dynamicSectionsSummaries = list;
        this.contactNameSummary = summaryModel;
        this.notificationWarning = str5;
        this.doneButtonText = str6;
        this.walkUpCancelButtonText = str7;
        this.viewMenuCtaAccessibility = str8;
        this.waitTimeModel = confirmationWaitTimeModel;
    }

    @Nullable
    public final CheckInConfirmationSummaryView.SummaryModel getContactNameSummary() {
        return this.contactNameSummary;
    }

    @NotNull
    public final String getDoneButtonText() {
        return this.doneButtonText;
    }

    @NotNull
    public final List<CheckInConfirmationSummaryView.SummaryModel> getDynamicSectionsSummaries() {
        return this.dynamicSectionsSummaries;
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getNotificationWarning() {
        return this.notificationWarning;
    }

    @NotNull
    public final String getSubHeader() {
        return this.subHeader;
    }

    @NotNull
    public final String getViewMenuCtaAccessibility() {
        return this.viewMenuCtaAccessibility;
    }

    @NotNull
    public final ConfirmationWaitTimeModel getWaitTimeModel() {
        return this.waitTimeModel;
    }

    @Nullable
    public final String getWalkUpCancelButtonText() {
        return this.walkUpCancelButtonText;
    }

    @Nullable
    public final String getWalkUpTimeChange() {
        return this.walkUpTimeChange;
    }
}
