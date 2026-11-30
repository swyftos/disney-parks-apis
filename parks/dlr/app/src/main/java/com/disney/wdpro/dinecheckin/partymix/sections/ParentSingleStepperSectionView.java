package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.CheckInStepperKeysKt;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.NestedSingleStepperSection;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.Section;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J6\u00102\u001a\u00020-2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00012\f\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0006\u0010;\u001a\u00020-J\u0006\u0010<\u001a\u00020-J\u0006\u0010=\u001a\u00020-J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00160?H\u0016J\u0018\u0010@\u001a\u00020-2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020\u0016H\u0016J\b\u0010F\u001a\u00020\u0016H\u0016J\b\u0010G\u001a\u00020\u000fH\u0016J\u0010\u0010H\u001a\u00020-2\u0006\u0010\u0012\u001a\u000201H\u0016J\u0010\u0010I\u001a\u00020-2\u0006\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020-H\u0016R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "contentLayout", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", CheckInServiceConstantsKt.PROPERTY_TITLE, "Landroid/widget/TextView;", "subtitle", "warning", "nestedTitle", "headerDivider", "Landroid/view/View;", "bottomDivider", "nextButtonLayout", "nextButton", "Landroid/widget/Button;", "parentSteppersLayout", "nestedSteppersLayout", "nestedSectionLayout", "parentSteppers", "", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "parentStepperOptionWrappers", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "nestedSteppers", "nestedStepperOptionWrappers", "nestedSectionShown", "", "warningShown", "dividerLayout", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "showNestedOptionsOnParentChange", "initialize", "", "sectionData", "Lcom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionData;", "nextCta", "", "initializeSteppers", CheckInServiceConstantsKt.PROPERTY_SECTION, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/Section;", "optionsWrapper", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "stepperListener", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "stepperLayout", "stepperList", "updateValues", "showWarning", "hideWarning", "getViews", "", "initializeCollapsibleHeader", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "getBottomDividerView", "getRootLayout", "getCollapsibleSectionHeader", "updateSubtitle", "updateNextButton", "state", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "showHeaderDividerView", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParentSingleStepperSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParentSingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1869#2,2:241\n1869#2,2:243\n1878#2,3:245\n1878#2,3:248\n1761#2,3:251\n*S KotlinDebug\n*F\n+ 1 ParentSingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView\n*L\n136#1:241,2\n149#1:243,2\n170#1:245,3\n175#1:248,3\n181#1:251,3\n*E\n"})
public final class ParentSingleStepperSectionView extends ConstraintLayout implements SectionView {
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
    private final View headerDivider;

    @NotNull
    private final SectionInlineMessage inlineMessage;

    @NotNull
    private final ConstraintLayout nestedSectionLayout;
    private boolean nestedSectionShown;

    @NotNull
    private final List<StepperOptionWrapper> nestedStepperOptionWrappers;

    @NotNull
    private final List<QuestionnaireStepperNumberPicker> nestedSteppers;

    @NotNull
    private final ConstraintLayout nestedSteppersLayout;

    @NotNull
    private final TextView nestedTitle;

    @NotNull
    private final Button nextButton;

    @NotNull
    private final ConstraintLayout nextButtonLayout;

    @NotNull
    private final List<StepperOptionWrapper> parentStepperOptionWrappers;

    @NotNull
    private final List<QuestionnaireStepperNumberPicker> parentSteppers;

    @NotNull
    private final ConstraintLayout parentSteppersLayout;
    private boolean showNestedOptionsOnParentChange;

    @NotNull
    private final TextView subtitle;

    @NotNull
    private final TextView title;

    @NotNull
    private final TextView warning;
    private boolean warningShown;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParentSingleStepperSectionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.parentSteppers = new ArrayList();
        this.parentStepperOptionWrappers = new ArrayList();
        this.nestedSteppers = new ArrayList();
        this.nestedStepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_parent_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.warning = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.nestedTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nestedTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.upperDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById8 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById8;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.parentSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.parentSteppersLayout = constraintLayoutFindViewById3;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.nestedSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.nestedSteppersLayout = constraintLayoutFindViewById4;
        ConstraintLayout constraintLayoutFindViewById5 = findViewById(R.id.nestedSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById5, "findViewById(...)");
        this.nestedSectionLayout = constraintLayoutFindViewById5;
        ConstraintLayout constraintLayoutFindViewById6 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById6, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$1$0(ParentSingleStepperSectionData parentSingleStepperSectionData, ParentSingleStepperSectionView parentSingleStepperSectionView, View view) {
        SectionUpdatesListener listener = parentSingleStepperSectionData.getListener();
        String id = parentSingleStepperSectionData.getParentSection().getId();
        QuestionnaireSectionAction.Companion companion = QuestionnaireSectionAction.INSTANCE;
        CharSequence text = parentSingleStepperSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        listener.onNextButtonClicked(id, companion.fromCharSequence(text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker, java.lang.Object] */
    private final void initializeSteppers(Section section, StepperOptionsWrapper optionsWrapper, QuestionnaireStepperNumberPicker.Listener stepperListener, ConstraintLayout stepperLayout, List<QuestionnaireStepperNumberPicker> stepperList) {
        Collection<StepperOptionWrapper> collectionValues = optionsWrapper.getOptions().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
            Object objInflate = LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_stepper_view, (ViewGroup) stepperLayout, false);
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker");
            ?? r1 = (QuestionnaireStepperNumberPicker) objInflate;
            Intrinsics.checkNotNull(stepperOptionWrapper);
            r1.initialize(section, stepperOptionWrapper, stepperListener);
            r1.setId(View.generateViewId());
            stepperList.add(r1);
            stepperLayout.addView(r1);
        }
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(stepperLayout);
        StepperNumberPicker stepperNumberPicker = null;
        for (StepperNumberPicker stepperNumberPicker2 : stepperList) {
            if (stepperNumberPicker != null) {
                cVar.s(stepperNumberPicker2.getId(), 3, stepperNumberPicker.getId(), 4);
            } else {
                cVar.s(stepperNumberPicker2.getId(), 3, 0, 3);
            }
            cVar.s(stepperNumberPicker2.getId(), 6, 0, 6);
            cVar.s(stepperNumberPicker2.getId(), 7, 0, 7);
            stepperNumberPicker = stepperNumberPicker2;
        }
        cVar.i(stepperLayout);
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
        List<View> listMutableListOf = CollectionsKt.mutableListOf(new View[]{this.contentLayout, this.nextButtonLayout});
        if (this.nestedSectionShown) {
            listMutableListOf.add(this.nestedSectionLayout);
        }
        if (this.warningShown) {
            listMutableListOf.add(this.warning);
        }
        return listMutableListOf;
    }

    public final void hideWarning() {
        ViewExtKt.setAsGone(this.warning);
        this.warningShown = false;
    }

    public final void initialize(@NotNull final ParentSingleStepperSectionData sectionData, @NotNull String nextCta) {
        String title;
        LinkedHashMap<String, StepperOptionWrapper> options;
        Collection<StepperOptionWrapper> collectionValues;
        Intrinsics.checkNotNullParameter(sectionData, "sectionData");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.showNestedOptionsOnParentChange = sectionData.getShowNestedOptionsOnParentChange();
        this.collapsibleHeader.setElevation(sectionData.getZLayer());
        this.contentLayout.setElevation(sectionData.getZLayer());
        this.nestedSectionLayout.setElevation(sectionData.getZLayer());
        this.nextButtonLayout.setElevation(sectionData.getZLayer());
        this.dividerLayout.setElevation(sectionData.getZLayer() + 1);
        this.title.setText(sectionData.getParentSection().getTitle());
        TextView textView = this.nestedTitle;
        NestedSingleStepperSection nestedSection = sectionData.getNestedSection();
        if (nestedSection == null || (title = nestedSection.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        if (sectionData.getParentSectionSubtitle() != null) {
            this.subtitle.setText(sectionData.getParentSectionSubtitle());
        } else {
            ViewExtKt.setAsGone(this.subtitle);
        }
        this.warning.setText(sectionData.getWarningText());
        if (sectionData.getWarningInitialVisibility()) {
            showWarning();
        } else {
            hideWarning();
        }
        List<StepperOptionWrapper> list = this.parentStepperOptionWrappers;
        Collection<StepperOptionWrapper> collectionValues2 = sectionData.getOptionsWrapper().getOptions().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        list.addAll(CollectionsKt.toList(collectionValues2));
        StepperOptionsWrapper nestedOptionsWrapper = sectionData.getNestedOptionsWrapper();
        if (nestedOptionsWrapper != null && (options = nestedOptionsWrapper.getOptions()) != null && (collectionValues = options.values()) != null) {
            this.nestedStepperOptionWrappers.addAll(CollectionsKt.toList(collectionValues));
        }
        initializeSteppers(sectionData.getParentSection(), sectionData.getOptionsWrapper(), sectionData.getStepperListener(), this.parentSteppersLayout, this.parentSteppers);
        if (sectionData.getNestedSection() != null && sectionData.getNestedOptionsWrapper() != null) {
            initializeSteppers(sectionData.getNestedSection(), sectionData.getNestedOptionsWrapper(), sectionData.getStepperListener(), this.nestedSteppersLayout, this.nestedSteppers);
        }
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParentSingleStepperSectionView.initialize$lambda$0$1$0(sectionData, this, view);
            }
        });
        SectionInlineMessageKt.setUpViews(this.inlineMessage, sectionData.getParentSection().getInlineMessage());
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

    public final void showWarning() {
        ViewExtKt.setAsVisible(this.warning);
        this.warningShown = true;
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

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092 A[DONT_INVERT] */
    public final void updateValues() {
        boolean z;
        int i = 0;
        for (Object obj : this.parentStepperOptionWrappers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.parentSteppers.get(i).updateValues((StepperOptionWrapper) obj);
            i = i2;
        }
        int i3 = 0;
        int maxQuantity = 0;
        for (Object obj2 : this.nestedStepperOptionWrappers) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StepperOptionWrapper stepperOptionWrapper = (StepperOptionWrapper) obj2;
            this.nestedSteppers.get(i3).updateValues(stepperOptionWrapper);
            maxQuantity += stepperOptionWrapper.getMaxQuantity();
            i3 = i4;
        }
        if (this.showNestedOptionsOnParentChange) {
            List<StepperOptionWrapper> list = this.parentStepperOptionWrappers;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = maxQuantity > 0;
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((StepperOptionWrapper) it.next()).getOption().getValue(), CheckInStepperKeysKt.GUESTS)) {
                        }
                    } else if (maxQuantity > 0) {
                    }
                }
            }
        } else if (maxQuantity > 0) {
        }
        this.nestedSectionShown = z;
        ViewExtKt.setAsVisibleOrGone(this.nestedSectionLayout, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParentSingleStepperSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.parentSteppers = new ArrayList();
        this.parentStepperOptionWrappers = new ArrayList();
        this.nestedSteppers = new ArrayList();
        this.nestedStepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_parent_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.warning = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.nestedTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nestedTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.upperDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById8 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById8;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.parentSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.parentSteppersLayout = constraintLayoutFindViewById3;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.nestedSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.nestedSteppersLayout = constraintLayoutFindViewById4;
        ConstraintLayout constraintLayoutFindViewById5 = findViewById(R.id.nestedSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById5, "findViewById(...)");
        this.nestedSectionLayout = constraintLayoutFindViewById5;
        ConstraintLayout constraintLayoutFindViewById6 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById6, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParentSingleStepperSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.parentSteppers = new ArrayList();
        this.parentStepperOptionWrappers = new ArrayList();
        this.nestedSteppers = new ArrayList();
        this.nestedStepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_parent_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.warning = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.nestedTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nestedTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.upperDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById8 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById8;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.parentSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.parentSteppersLayout = constraintLayoutFindViewById3;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.nestedSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.nestedSteppersLayout = constraintLayoutFindViewById4;
        ConstraintLayout constraintLayoutFindViewById5 = findViewById(R.id.nestedSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById5, "findViewById(...)");
        this.nestedSectionLayout = constraintLayoutFindViewById5;
        ConstraintLayout constraintLayoutFindViewById6 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById6, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById6;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }
}
