package com.disney.wdpro.dinecheckin.partymix.sections;

import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "", "onNextButtonClicked", "", "sectionId", "", "action", "Lcom/disney/wdpro/dinecheckin/analytics/QuestionnaireSectionAction;", "onMultiSelectionOptionClicked", "onSectionFooterLinkClicked", "url", "onDropDownOptionSelected", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SectionUpdatesListener {
    void onDropDownOptionSelected(@NotNull String sectionId);

    void onMultiSelectionOptionClicked(@NotNull String sectionId);

    void onNextButtonClicked(@NotNull String sectionId, @NotNull QuestionnaireSectionAction action);

    void onSectionFooterLinkClicked(@NotNull String url);
}
