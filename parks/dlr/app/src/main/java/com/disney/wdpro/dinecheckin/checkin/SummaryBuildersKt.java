package com.disney.wdpro.dinecheckin.checkin;

import com.disney.wdpro.commons.monitor.StringExtKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.model.SingleSelectionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.services.checkin.model.Option;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u0016\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u001e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001\u001a\u0016\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001\u001a\u000e\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f\u001a\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u000f"}, d2 = {"buildParentStepperSectionSummary", "", "checkInSession", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "sectionId", "buildSingleStepperSummary", "buildMultiSelectSummary", "noPrefix", "buildDropDownSummary", "buildContactSummarySubtitle", "getGratuityLimit", "copyProvider", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "showGratuityWarning", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSummaryBuilders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SummaryBuilders.kt\ncom/disney/wdpro/dinecheckin/checkin/SummaryBuildersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n774#2:72\n865#2,2:73\n1869#2,2:75\n808#2,11:77\n774#2:88\n865#2,2:89\n1869#2:91\n774#2:92\n865#2,2:93\n1869#2,2:95\n1870#2:97\n774#2:98\n865#2,2:99\n1869#2,2:101\n774#2:104\n865#2,2:105\n1056#2:107\n1869#2,2:108\n1#3:103\n*S KotlinDebug\n*F\n+ 1 SummaryBuilders.kt\ncom/disney/wdpro/dinecheckin/checkin/SummaryBuildersKt\n*L\n14#1:72\n14#1:73,2\n15#1:75,2\n17#1:77,11\n18#1:88\n18#1:89,2\n20#1:91\n21#1:92\n21#1:93,2\n22#1:95,2\n20#1:97\n27#1:98\n27#1:99,2\n28#1:101,2\n32#1:104\n32#1:105,2\n33#1:107\n34#1:108,2\n*E\n"})
public final class SummaryBuildersKt {
    @NotNull
    public static final String buildContactSummarySubtitle(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        return checkInSession.getFirstName() + " " + checkInSession.getLastName();
    }

    @NotNull
    public static final String buildDropDownSummary(@NotNull CheckInSession checkInSession, @NotNull String str) {
        String selectedId;
        SingleSelectionWrapper singleSelectionWrapper;
        List<Option> options;
        Object next;
        String text;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        SingleSelectionWrapper singleSelectionWrapper2 = checkInSession.getDropDownSelections().get(str);
        if (singleSelectionWrapper2 != null && (selectedId = singleSelectionWrapper2.getSelectedId()) != null && (singleSelectionWrapper = checkInSession.getDropDownSelections().get(str)) != null && (options = singleSelectionWrapper.getOptions()) != null) {
            Iterator<T> it = options.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Option) next).getValue(), selectedId));
            Option option = (Option) next;
            if (option != null && (text = option.getText()) != null) {
                return text;
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    @NotNull
    public static final String buildMultiSelectSummary(@NotNull CheckInSession checkInSession, @NotNull String str, @NotNull String str2) {
        Collection<SelectableOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        Intrinsics.checkNotNullParameter(str2, "noPrefix");
        StringBuilder sb = new StringBuilder();
        HashMap<String, SelectableOptionWrapper> map = checkInSession.getMultipleSelectionOptions().get(str);
        if (map != null && (collectionValues = map.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((SelectableOptionWrapper) obj).getIsSelected()) {
                    arrayList.add(obj);
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.dinecheckin.checkin.SummaryBuildersKt$buildMultiSelectSummary$lambda$0$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((SelectableOptionWrapper) t).getOption().getOrder(), ((SelectableOptionWrapper) t2).getOption().getOrder());
                }
            });
            if (listSortedWith != null) {
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    StringExtKt.appendCommaSeparated$default(sb, ((SelectableOptionWrapper) it.next()).getOption().getText(), false, 2, null);
                }
            }
        }
        if (Intrinsics.areEqual(str, CheckInSession.ALLERGY_SECTION_ID) && !StringsKt.equals(sb.toString(), "other", true) && sb.length() > 0) {
            sb.insert(0, str2 + " ");
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            Section section = checkInSession.getDynamicSections().get(str);
            if (section == null) {
                string = "";
            } else {
                String summaryNoOptionsSelected = section instanceof MultipleSelectionSection ? ((MultipleSelectionSection) section).getSummaryNoOptionsSelected() : section instanceof MultipleSelectionWithFooterSection ? ((MultipleSelectionWithFooterSection) section).getSummaryNoOptionsSelected() : "";
                if (summaryNoOptionsSelected == null) {
                    string = "";
                } else {
                    string = summaryNoOptionsSelected;
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
        return string;
    }

    @NotNull
    public static final String buildParentStepperSectionSummary(@NotNull CheckInSession checkInSession, @NotNull String str) {
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        LinkedHashMap<String, StepperOptionWrapper> options2;
        Collection<StepperOptionWrapper> collectionValues2;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        StringBuilder sb = new StringBuilder();
        StepperOptionsWrapper stepperOptionsWrapper = checkInSession.getStepperSelections().get(str);
        if (stepperOptionsWrapper != null && (options2 = stepperOptionsWrapper.getOptions()) != null && (collectionValues2 = options2.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues2) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StringExtKt.appendCommaSeparated$default(sb, ((StepperOptionWrapper) it.next()).getQuantityString(), false, 2, null);
            }
        }
        Collection<Section> collectionValues3 = checkInSession.getDynamicSections().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues3) {
            if (obj2 instanceof NestedSingleStepperSection) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (Intrinsics.areEqual(((NestedSingleStepperSection) obj3).getParentStepperSectionId(), str)) {
                arrayList3.add(obj3);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            StepperOptionsWrapper stepperOptionsWrapper2 = checkInSession.getStepperSelections().get(((NestedSingleStepperSection) it2.next()).getId());
            if (stepperOptionsWrapper2 != null && (options = stepperOptionsWrapper2.getOptions()) != null && (collectionValues = options.values()) != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : collectionValues) {
                    if (((StepperOptionWrapper) obj4).getQuantity() > 0) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    StringExtKt.appendCommaSeparated$default(sb, ((StepperOptionWrapper) it3.next()).getQuantityString(), false, 2, null);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String buildSingleStepperSummary(@NotNull CheckInSession checkInSession, @NotNull String str) {
        String summaryNoOptionsSelected;
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(str, "sectionId");
        StringBuilder sb = new StringBuilder();
        StepperOptionsWrapper stepperOptionsWrapper = checkInSession.getStepperSelections().get(str);
        if (stepperOptionsWrapper != null && (options = stepperOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionValues) {
                if (((StepperOptionWrapper) obj).getQuantity() > 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StringExtKt.appendCommaSeparated$default(sb, ((StepperOptionWrapper) it.next()).getQuantityString(), false, 2, null);
            }
        }
        String string = sb.toString();
        if (StringsKt.isBlank(string)) {
            Section section = checkInSession.getDynamicSections().get(str);
            SingleStepperSection singleStepperSection = section instanceof SingleStepperSection ? (SingleStepperSection) section : null;
            if (singleStepperSection == null || (summaryNoOptionsSelected = singleStepperSection.getSummaryNoOptionsSelected()) == null) {
                summaryNoOptionsSelected = "";
            }
            string = summaryNoOptionsSelected;
        }
        Intrinsics.checkNotNullExpressionValue(string, "ifBlank(...)");
        return string;
    }

    @NotNull
    public static final String getGratuityLimit(@NotNull CheckInSession checkInSession, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        return checkInSession.gratuityLimitDependsOnPartySize() ? dineCheckInCopyProvider.getGratuityWarning(checkInSession.getQuestionnaireSettings().getGratuityLimit()) : dineCheckInCopyProvider.getDefaultGratuityWarning();
    }

    public static final boolean showGratuityWarning(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        return !checkInSession.gratuityLimitDependsOnPartySize() || checkInSession.getCurrentPartySize() >= checkInSession.getQuestionnaireSettings().getGratuityLimit();
    }
}
