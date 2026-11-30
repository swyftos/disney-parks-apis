package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionSectionOptionView;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionSection;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ4\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J&\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020)2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010,\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020-2\u0006\u0010$\u001a\u00020.H\u0016J\u000e\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0016J\b\u00100\u001a\u00020\u0018H\u0016J\b\u00101\u001a\u00020\u0018H\u0016J\b\u00102\u001a\u00020\u000eH\u0016J\u0010\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020)H\u0016J\u0010\u00105\u001a\u00020\u001e2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020\u001eH\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "tableLayout", "Landroid/widget/TableLayout;", "header", "Landroid/widget/TextView;", "nextButton", "Landroid/widget/Button;", "nextButtonLayout", "bottomDivider", "Landroid/view/View;", "dividerLayout", "headerDivider", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "initialize", "", "model", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionSection;", "selectableOptions", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "zLayer", "", "nextCta", "", "initializeOptions", "sectionId", "initializeCollapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "getViews", "getBottomDividerView", "getRootLayout", "getCollapsibleSectionHeader", "updateSubtitle", "subtitle", "updateNextButton", "state", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "showHeaderDividerView", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleSelectionSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleSelectionSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1573#2:142\n1604#2,4:143\n1869#2,2:147\n*S KotlinDebug\n*F\n+ 1 MultipleSelectionSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionSectionView\n*L\n97#1:142\n97#1:143,4\n105#1:147,2\n*E\n"})
public final class MultipleSelectionSectionView extends ConstraintLayout implements SectionView {
    public static final int $stable = 8;

    @NotNull
    private final View bottomDivider;

    @NotNull
    private final CheckInCollapsibleSectionHeader collapsibleHeader;

    @NotNull
    private final ConstraintLayout contentLayout;

    @NotNull
    private final ConstraintLayout dividerLayout;

    @NotNull
    private final TextView header;

    @NotNull
    private final View headerDivider;

    @NotNull
    private final SectionInlineMessage inlineMessage;

    @NotNull
    private final Button nextButton;

    @NotNull
    private final ConstraintLayout nextButtonLayout;

    @NotNull
    private final TableLayout tableLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionSectionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.tableLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tableLayout = (TableLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.header = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById6 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$0(SectionUpdatesListener sectionUpdatesListener, MultipleSelectionSection multipleSelectionSection, MultipleSelectionSectionView multipleSelectionSectionView, View view) {
        String id = multipleSelectionSection.getId();
        QuestionnaireSectionAction.Companion companion = QuestionnaireSectionAction.INSTANCE;
        CharSequence text = multipleSelectionSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        sectionUpdatesListener.onNextButtonClicked(id, companion.fromCharSequence(text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initializeOptions(String sectionId, List<SelectableOptionWrapper> selectableOptions, SectionUpdatesListener listener) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        TableRow tableRow = new TableRow(getContext());
        tableRow.setLayoutParams(new TableRow.LayoutParams(2));
        objectRef.element = tableRow;
        this.tableLayout.addView(tableRow);
        List<SelectableOptionWrapper> list = selectableOptions;
        ArrayList<MultipleSelectionSectionOptionView.Model> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new MultipleSelectionSectionOptionView.Model((SelectableOptionWrapper) obj, i2, selectableOptions.size()));
            i = i2;
        }
        while (true) {
            int i3 = 0;
            for (MultipleSelectionSectionOptionView.Model model : arrayList) {
                Context context = getContext();
                if (context != null) {
                    MultipleSelectionSectionOptionView multipleSelectionSectionOptionView = new MultipleSelectionSectionOptionView(context, null, 0, 6, null);
                    multipleSelectionSectionOptionView.setId(View.generateViewId());
                    multipleSelectionSectionOptionView.initialize(model, sectionId, listener);
                    ((TableRow) objectRef.element).addView(multipleSelectionSectionOptionView);
                    i3++;
                    if (i3 == 2) {
                        TableRow tableRow2 = new TableRow(getContext());
                        tableRow2.setLayoutParams(new TableRow.LayoutParams(2));
                        objectRef.element = tableRow2;
                        this.tableLayout.addView(tableRow2);
                    }
                }
            }
            return;
        }
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    @NotNull
    /* JADX INFO: renamed from: getBottomDividerView, reason: from getter */
    public View getBottomDivider() {
        return this.bottomDivider;
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    @NotNull
    /* JADX INFO: renamed from: getCollapsibleSectionHeader, reason: from getter */
    public CheckInCollapsibleSectionHeader getCollapsibleHeader() {
        return this.collapsibleHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    @NotNull
    public View getRootLayout() {
        return this;
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    @NotNull
    public List<View> getViews() {
        return CollectionsKt.listOf(new ConstraintLayout[]{this.contentLayout, this.nextButtonLayout});
    }

    public final void initialize(@NotNull final MultipleSelectionSection model, @NotNull List<SelectableOptionWrapper> selectableOptions, @NotNull final SectionUpdatesListener listener, float zLayer, @NotNull String nextCta) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(selectableOptions, "selectableOptions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.collapsibleHeader.setElevation(zLayer);
        this.contentLayout.setElevation(zLayer);
        this.nextButtonLayout.setElevation(zLayer);
        this.dividerLayout.setElevation(zLayer + 1);
        this.header.setText(model.getTitle());
        initializeOptions(model.getId(), selectableOptions, listener);
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleSelectionSectionView.initialize$lambda$0$0(listener, model, this, view);
            }
        });
        SectionInlineMessageKt.setUpViews(this.inlineMessage, model.getInlineMessage());
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    public void initializeCollapsibleHeader(@NotNull CheckInCollapsibleSectionHeader.SummaryModel model, @NotNull CheckInCollapsibleSectionHeader.Listener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.initialize(model, listener);
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    public void showHeaderDividerView() {
        ViewExtKt.setAsVisible(this.headerDivider);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    public void updateNextButton(@NotNull QuestionnaireButtonState state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof QuestionnaireButtonState.Enabled) {
            this.nextButton.setEnabled(true);
            this.nextButton.setText(((QuestionnaireButtonState.Enabled) state).getText());
        } else {
            if (!(state instanceof QuestionnaireButtonState.Disabled)) {
                throw new NoWhenBranchMatchedException();
            }
            this.nextButton.setEnabled(false);
            this.nextButton.setText(((QuestionnaireButtonState.Disabled) state).getText());
        }
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    public void updateSubtitle(@NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.collapsibleHeader.updateSubtitle(subtitle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.tableLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tableLayout = (TableLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.header = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById6 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.tableLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tableLayout = (TableLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.header = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.bottomDivider = viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById6 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }
}
