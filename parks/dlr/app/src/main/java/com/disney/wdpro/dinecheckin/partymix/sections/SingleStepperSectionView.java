package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.monitor.LayoutTransitionExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.QuestionnaireSectionAction;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.SingleStepperSection;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 F2\u00020\u00012\u00020\u0002:\u0001FB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ6\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J&\u00103\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001e052\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00106\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0006\u00107\u001a\u00020&J\u000e\u00108\u001a\b\u0012\u0004\u0012\u00020\u001905H\u0016J\u0018\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020;2\u0006\u0010+\u001a\u00020<H\u0016J\b\u0010=\u001a\u00020\u0019H\u0016J\b\u0010>\u001a\u00020\u0019H\u0016J\b\u0010?\u001a\u00020\u000eH\u0016J\u0010\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u000202H\u0016J\u0010\u0010B\u001a\u00020&2\u0006\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020&H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "optionsSectionLayout", "header", "Landroid/widget/TextView;", "optionsHeader", "showOptionsButton", "nextButtonLayout", "nextButton", "Landroid/widget/Button;", "bottomDivider", "Landroid/view/View;", "steppers", "", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "stepperOptionWrappers", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "dividerLayout", "headerDivider", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "optionsShown", "", "initialize", "", CheckInServiceConstantsKt.PROPERTY_SECTION, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/SingleStepperSection;", "optionsWrapper", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "stepperListener", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$Listener;", "zLayer", "", "nextCta", "", "initializeSteppers", "options", "", "showOptions", "updateValues", "getViews", "initializeCollapsibleHeader", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "getBottomDividerView", "getRootLayout", "getCollapsibleSectionHeader", "updateSubtitle", "subtitle", "updateNextButton", "state", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "showHeaderDividerView", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleStepperSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1869#2,2:198\n1869#2,2:200\n1878#2,3:202\n*S KotlinDebug\n*F\n+ 1 SingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView\n*L\n115#1:198,2\n127#1:200,2\n166#1:202,3\n*E\n"})
public final class SingleStepperSectionView extends ConstraintLayout implements SectionView {
    private static final long OPTIONS_ANIMATION_DURATION = 300;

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
    private final TextView optionsHeader;

    @NotNull
    private final ConstraintLayout optionsSectionLayout;
    private boolean optionsShown;

    @NotNull
    private final TextView showOptionsButton;

    @NotNull
    private final List<StepperOptionWrapper> stepperOptionWrappers;

    @NotNull
    private final List<QuestionnaireStepperNumberPicker> steppers;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleStepperSectionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.steppers = new ArrayList();
        this.stepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_single_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.optionsSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.optionsSectionLayout = constraintLayoutFindViewById2;
        View viewFindViewById2 = findViewById(R.id.header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsHeader = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.showOptionsButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.showOptionsButton = (TextView) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById3;
        View viewFindViewById5 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById4;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0$0(SectionUpdatesListener sectionUpdatesListener, SingleStepperSection singleStepperSection, SingleStepperSectionView singleStepperSectionView, View view) {
        String id = singleStepperSection.getId();
        QuestionnaireSectionAction.Companion companion = QuestionnaireSectionAction.INSTANCE;
        CharSequence text = singleStepperSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        sectionUpdatesListener.onNextButtonClicked(id, companion.fromCharSequence(text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1(StepperOptionsWrapper stepperOptionsWrapper, SingleStepperSectionView singleStepperSectionView, SingleStepperSection singleStepperSection, View view) {
        stepperOptionsWrapper.setOptionsShown(true);
        singleStepperSectionView.optionsShown = true;
        singleStepperSectionView.showOptions(singleStepperSection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void initializeSteppers(SingleStepperSection section, List<StepperOptionWrapper> options, QuestionnaireStepperNumberPicker.Listener stepperListener) {
        for (StepperOptionWrapper stepperOptionWrapper : options) {
            Object objInflate = LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_stepper_view, (ViewGroup) this.optionsSectionLayout, false);
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker");
            ?? r1 = (QuestionnaireStepperNumberPicker) objInflate;
            r1.initialize(section, stepperOptionWrapper, stepperListener);
            r1.setId(View.generateViewId());
            this.steppers.add((QuestionnaireStepperNumberPicker) r1);
            this.optionsSectionLayout.addView(r1);
        }
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.optionsSectionLayout);
        StepperNumberPicker stepperNumberPicker = null;
        for (StepperNumberPicker stepperNumberPicker2 : this.steppers) {
            if (stepperNumberPicker != null) {
                cVar.s(stepperNumberPicker2.getId(), 3, stepperNumberPicker.getId(), 4);
            } else {
                cVar.s(stepperNumberPicker2.getId(), 3, 0, 3);
            }
            cVar.s(stepperNumberPicker2.getId(), 6, 0, 6);
            cVar.s(stepperNumberPicker2.getId(), 7, 0, 7);
            stepperNumberPicker = stepperNumberPicker2;
        }
        cVar.i(this.optionsSectionLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showOptions(SingleStepperSection section) {
        this.optionsHeader.setText(section.getRevealedText());
        LayoutTransition layoutTransition = getLayoutTransition();
        layoutTransition.setDuration(300L);
        layoutTransition.setInterpolator(2, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(0, new AccelerateDecelerateInterpolator());
        Intrinsics.checkNotNull(layoutTransition);
        LayoutTransitionExtKt.addResettingTransitionListener$default(layoutTransition, this, null, null, 6, null);
        ViewExtKt.setAsGone(this.showOptionsButton);
        TextView textView = this.optionsHeader;
        ViewExtKt.setAsVisible(textView);
        ViewExtKt.sendAccessibilityFocusDelayed$default(textView, 0L, 1, null);
        ViewExtKt.setAsVisible(this.optionsSectionLayout);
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
        List<View> listMutableListOf = CollectionsKt.mutableListOf(new ConstraintLayout[]{this.contentLayout, this.nextButtonLayout});
        if (this.optionsShown) {
            listMutableListOf.add(this.optionsSectionLayout);
        }
        return listMutableListOf;
    }

    public final void initialize(@NotNull final SingleStepperSection section, @NotNull final StepperOptionsWrapper optionsWrapper, @NotNull final SectionUpdatesListener listener, @NotNull QuestionnaireStepperNumberPicker.Listener stepperListener, float zLayer, @NotNull String nextCta) {
        Intrinsics.checkNotNullParameter(section, CheckInServiceConstantsKt.PROPERTY_SECTION);
        Intrinsics.checkNotNullParameter(optionsWrapper, "optionsWrapper");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(stepperListener, "stepperListener");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.collapsibleHeader.setElevation(zLayer);
        this.contentLayout.setElevation(zLayer);
        this.optionsSectionLayout.setElevation(zLayer);
        this.nextButtonLayout.setElevation(zLayer);
        this.dividerLayout.setElevation(zLayer + 1);
        List<StepperOptionWrapper> list = this.stepperOptionWrappers;
        Collection<StepperOptionWrapper> collectionValues = optionsWrapper.getOptions().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        list.addAll(CollectionsKt.toList(collectionValues));
        this.header.setText(section.getTitle());
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleStepperSectionView.initialize$lambda$0$0(listener, section, this, view);
            }
        });
        SectionInlineMessageKt.setUpViews(this.inlineMessage, section.getInlineMessage());
        initializeSteppers(section, this.stepperOptionWrappers, stepperListener);
        if (!optionsWrapper.getOptionsShown()) {
            this.showOptionsButton.setText(section.getRevealedCallToActionText());
            this.showOptionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleStepperSectionView.initialize$lambda$1(optionsWrapper, this, section, view);
                }
            });
        } else {
            this.optionsShown = true;
            ViewExtKt.setAsGone(this.showOptionsButton);
            this.optionsHeader.setText(section.getRevealedText());
            ViewExtKt.setAsVisible(this.optionsHeader);
        }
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

    public final void updateValues() {
        int i = 0;
        for (Object obj : this.stepperOptionWrappers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.steppers.get(i).updateValues((StepperOptionWrapper) obj);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleStepperSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.steppers = new ArrayList();
        this.stepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_single_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.optionsSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.optionsSectionLayout = constraintLayoutFindViewById2;
        View viewFindViewById2 = findViewById(R.id.header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsHeader = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.showOptionsButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.showOptionsButton = (TextView) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById3;
        View viewFindViewById5 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById4;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleStepperSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.steppers = new ArrayList();
        this.stepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_single_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.optionsSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.optionsSectionLayout = constraintLayoutFindViewById2;
        View viewFindViewById2 = findViewById(R.id.header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsHeader = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.showOptionsButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.showOptionsButton = (TextView) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById3;
        View viewFindViewById5 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById4;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }
}
