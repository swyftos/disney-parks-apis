package com.disney.wdpro.dinecheckin.partymix;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireBackgroundGradientType;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010`\u0011\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013\u0012.\u0010\u0015\u001a*\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017`\u00180\u0013\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001a0\u0013\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R-\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R9\u0010\u0015\u001a*\u0012\u0004\u0012\u00020\u0003\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00170\u0016j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017`\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b2\u00101R\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001a0\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00101R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010#R\u0011\u0010\u001d\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0011\u0010\u001f\u001a\u00020\u001e¢\u0006\b\n\u0000\u001a\u0004\b8\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/QuestionnaireModelWrapper;", "", "facilityName", "", "facilityLocation", "questionnaireType", "Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "time", "subtitle", "questionnaireBackgroundGradientType", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "activeSectionId", "contactSummary", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "dynamicSections", "Ljava/util/LinkedHashMap;", "Lcom/disney/wdpro/dinecheckin/partymix/SectionModel;", "Lkotlin/collections/LinkedHashMap;", "stepperOptions", "", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "selectableDynamicSectionOptions", "Ljava/util/HashMap;", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "Lkotlin/collections/HashMap;", "dropDownSelections", "Lcom/disney/wdpro/dinecheckin/model/SingleSelectionWrapper;", "additionalGuestsText", "gratuityWarning", "gratuityWarningInitialVisibility", "", "waitTimesInformationEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Ljava/util/LinkedHashMap;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getFacilityName", "()Ljava/lang/String;", "getFacilityLocation", "getQuestionnaireType", "()Lcom/disney/wdpro/dinecheckin/model/QuestionnaireType;", "getTime", "getSubtitle", "getQuestionnaireBackgroundGradientType", "()Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireBackgroundGradientType;", "getActiveSectionId", "getContactSummary", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "getDynamicSections", "()Ljava/util/LinkedHashMap;", "getStepperOptions", "()Ljava/util/Map;", "getSelectableDynamicSectionOptions", "getDropDownSelections", "getAdditionalGuestsText", "getGratuityWarning", "getGratuityWarningInitialVisibility", "()Z", "getWaitTimesInformationEnabled", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QuestionnaireModelWrapper {
    public static final int $stable = 8;

    @Nullable
    private final String activeSectionId;

    @NotNull
    private final String additionalGuestsText;

    @NotNull
    private final CheckInCollapsibleSectionHeader.SummaryModel contactSummary;

    @NotNull
    private final Map<String, SingleSelectionWrapper> dropDownSelections;

    @NotNull
    private final LinkedHashMap<String, SectionModel> dynamicSections;

    @NotNull
    private final String facilityLocation;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String gratuityWarning;
    private final boolean gratuityWarningInitialVisibility;

    @NotNull
    private final QuestionnaireBackgroundGradientType questionnaireBackgroundGradientType;

    @NotNull
    private final QuestionnaireType questionnaireType;

    @NotNull
    private final Map<String, HashMap<String, SelectableOptionWrapper>> selectableDynamicSectionOptions;

    @NotNull
    private final Map<String, StepperOptionsWrapper> stepperOptions;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String time;
    private final boolean waitTimesInformationEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public QuestionnaireModelWrapper(@NotNull String str, @NotNull String str2, @NotNull QuestionnaireType questionnaireType, @NotNull String str3, @NotNull String str4, @NotNull QuestionnaireBackgroundGradientType questionnaireBackgroundGradientType, @Nullable String str5, @NotNull CheckInCollapsibleSectionHeader.SummaryModel summaryModel, @NotNull LinkedHashMap<String, SectionModel> linkedHashMap, @NotNull Map<String, StepperOptionsWrapper> map, @NotNull Map<String, ? extends HashMap<String, SelectableOptionWrapper>> map2, @NotNull Map<String, SingleSelectionWrapper> map3, @NotNull String str6, @NotNull String str7, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "facilityName");
        Intrinsics.checkNotNullParameter(str2, "facilityLocation");
        Intrinsics.checkNotNullParameter(questionnaireType, "questionnaireType");
        Intrinsics.checkNotNullParameter(str3, "time");
        Intrinsics.checkNotNullParameter(str4, "subtitle");
        Intrinsics.checkNotNullParameter(questionnaireBackgroundGradientType, "questionnaireBackgroundGradientType");
        Intrinsics.checkNotNullParameter(summaryModel, "contactSummary");
        Intrinsics.checkNotNullParameter(linkedHashMap, "dynamicSections");
        Intrinsics.checkNotNullParameter(map, "stepperOptions");
        Intrinsics.checkNotNullParameter(map2, "selectableDynamicSectionOptions");
        Intrinsics.checkNotNullParameter(map3, "dropDownSelections");
        Intrinsics.checkNotNullParameter(str6, "additionalGuestsText");
        Intrinsics.checkNotNullParameter(str7, "gratuityWarning");
        this.facilityName = str;
        this.facilityLocation = str2;
        this.questionnaireType = questionnaireType;
        this.time = str3;
        this.subtitle = str4;
        this.questionnaireBackgroundGradientType = questionnaireBackgroundGradientType;
        this.activeSectionId = str5;
        this.contactSummary = summaryModel;
        this.dynamicSections = linkedHashMap;
        this.stepperOptions = map;
        this.selectableDynamicSectionOptions = map2;
        this.dropDownSelections = map3;
        this.additionalGuestsText = str6;
        this.gratuityWarning = str7;
        this.gratuityWarningInitialVisibility = z;
        this.waitTimesInformationEnabled = z2;
    }

    @Nullable
    public final String getActiveSectionId() {
        return this.activeSectionId;
    }

    @NotNull
    public final String getAdditionalGuestsText() {
        return this.additionalGuestsText;
    }

    @NotNull
    public final CheckInCollapsibleSectionHeader.SummaryModel getContactSummary() {
        return this.contactSummary;
    }

    @NotNull
    public final Map<String, SingleSelectionWrapper> getDropDownSelections() {
        return this.dropDownSelections;
    }

    @NotNull
    public final LinkedHashMap<String, SectionModel> getDynamicSections() {
        return this.dynamicSections;
    }

    @NotNull
    public final String getFacilityLocation() {
        return this.facilityLocation;
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getGratuityWarning() {
        return this.gratuityWarning;
    }

    public final boolean getGratuityWarningInitialVisibility() {
        return this.gratuityWarningInitialVisibility;
    }

    @NotNull
    public final QuestionnaireBackgroundGradientType getQuestionnaireBackgroundGradientType() {
        return this.questionnaireBackgroundGradientType;
    }

    @NotNull
    public final QuestionnaireType getQuestionnaireType() {
        return this.questionnaireType;
    }

    @NotNull
    public final Map<String, HashMap<String, SelectableOptionWrapper>> getSelectableDynamicSectionOptions() {
        return this.selectableDynamicSectionOptions;
    }

    @NotNull
    public final Map<String, StepperOptionsWrapper> getStepperOptions() {
        return this.stepperOptions;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public final boolean getWaitTimesInformationEnabled() {
        return this.waitTimesInformationEnabled;
    }
}
