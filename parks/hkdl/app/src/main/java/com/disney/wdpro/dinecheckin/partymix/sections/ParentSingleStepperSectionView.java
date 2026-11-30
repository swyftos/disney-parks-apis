package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.ParentSingleStepperSectionView;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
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
import op.d;
import op.e;
import oq.a;
import pp.b;
import pq.ParentSingleStepperSectionData;
import pq.l;
import pq.m;
import xq.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0011¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001fH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u001fH\u0016¢\u0006\u0004\b*\u0010)J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0016H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u0010\u001bR\u0014\u00106\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010.\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010<R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010?\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010@R\u0014\u0010B\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00107R\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u00107R\u0014\u0010G\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u00107R\u0014\u0010H\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00107R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020K0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010JR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0014\u0010S\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u00107R\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010Q¨\u0006X"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpq/m;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lxq/f;", "section", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "optionsWrapper", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;", "stepperListener", "stepperLayout", "", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "stepperList", "", "n", "(Lxq/f;Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;Landroidx/constraintlayout/widget/ConstraintLayout;Ljava/util/List;)V", "Lpq/g;", "sectionData", "", "nextCta", "g", "(Lpq/g;Ljava/lang/String;)V", "r", "()V", "q", "f", "", "Landroid/view/View;", "getViews", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "listener", "m", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "getBottomDividerView", "()Landroid/view/View;", "getRootLayout", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getCollapsibleSectionHeader", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "subtitle", "a", "(Ljava/lang/String;)V", "Loq/a;", "state", "b", "(Loq/a;)V", "d", "contentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "warning", "nestedTitle", "headerDivider", "Landroid/view/View;", "bottomDivider", "nextButtonLayout", "Landroid/widget/Button;", "nextButton", "Landroid/widget/Button;", "parentSteppersLayout", "nestedSteppersLayout", "nestedSectionLayout", "parentSteppers", "Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "parentStepperOptionWrappers", "nestedSteppers", "nestedStepperOptionWrappers", "", "nestedSectionShown", "Z", "warningShown", "dividerLayout", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "showNestedOptionsOnParentChange", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParentSingleStepperSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParentSingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,240:1\n1869#2,2:241\n1869#2,2:243\n1878#2,3:245\n1878#2,3:248\n1761#2,3:251\n*S KotlinDebug\n*F\n+ 1 ParentSingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/ParentSingleStepperSectionView\n*L\n136#1:241,2\n149#1:243,2\n170#1:245,3\n175#1:248,3\n181#1:251,3\n*E\n"})
public final class ParentSingleStepperSectionView extends ConstraintLayout implements m {
    private final View bottomDivider;
    private final CheckInCollapsibleSectionHeader collapsibleHeader;
    private final ConstraintLayout contentLayout;
    private final ConstraintLayout dividerLayout;
    private final View headerDivider;
    private final SectionInlineMessage inlineMessage;
    private final ConstraintLayout nestedSectionLayout;
    private boolean nestedSectionShown;
    private final List<StepperOptionWrapper> nestedStepperOptionWrappers;
    private final List<QuestionnaireStepperNumberPicker> nestedSteppers;
    private final ConstraintLayout nestedSteppersLayout;
    private final TextView nestedTitle;
    private final Button nextButton;
    private final ConstraintLayout nextButtonLayout;
    private final List<StepperOptionWrapper> parentStepperOptionWrappers;
    private final List<QuestionnaireStepperNumberPicker> parentSteppers;
    private final ConstraintLayout parentSteppersLayout;
    private boolean showNestedOptionsOnParentChange;
    private final TextView subtitle;
    private final TextView title;
    private final TextView warning;
    private boolean warningShown;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ParentSingleStepperSectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.parentSteppers = new ArrayList();
        this.parentStepperOptionWrappers = new ArrayList();
        this.nestedSteppers = new ArrayList();
        this.nestedStepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_parent_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        ConstraintLayout constraintLayoutFindViewById = findViewById(d.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById = findViewById(d.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        View viewFindViewById2 = findViewById(d.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.title = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.warning);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.warning = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(d.nestedTitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nestedTitle = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(d.upperDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.headerDivider = viewFindViewById6;
        View viewFindViewById7 = findViewById(d.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(d.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById8 = findViewById(d.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById8;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(d.parentSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.parentSteppersLayout = constraintLayoutFindViewById3;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(d.nestedSteppersLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.nestedSteppersLayout = constraintLayoutFindViewById4;
        ConstraintLayout constraintLayoutFindViewById5 = findViewById(d.nestedSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById5, "findViewById(...)");
        this.nestedSectionLayout = constraintLayoutFindViewById5;
        ConstraintLayout constraintLayoutFindViewById6 = findViewById(d.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById6, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById6;
        Object objFindViewById = findViewById(d.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(ParentSingleStepperSectionData parentSingleStepperSectionData, ParentSingleStepperSectionView parentSingleStepperSectionView, View view) {
        l listener = parentSingleStepperSectionData.getListener();
        String id = parentSingleStepperSectionData.getParentSection().getId();
        b.Companion companion = b.INSTANCE;
        CharSequence text = parentSingleStepperSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        listener.t(id, companion.a(text));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker, java.lang.Object] */
    private final void n(f section, StepperOptionsWrapper optionsWrapper, QuestionnaireStepperNumberPicker.a stepperListener, ConstraintLayout stepperLayout, List<QuestionnaireStepperNumberPicker> stepperList) {
        Collection<StepperOptionWrapper> collectionValues = optionsWrapper.a().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (StepperOptionWrapper stepperOptionWrapper : collectionValues) {
            Object objInflate = LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_stepper_view, (ViewGroup) stepperLayout, false);
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker");
            ?? r1 = (QuestionnaireStepperNumberPicker) objInflate;
            Intrinsics.checkNotNull(stepperOptionWrapper);
            r1.v(section, stepperOptionWrapper, stepperListener);
            r1.setId(View.generateViewId());
            stepperList.add(r1);
            stepperLayout.addView(r1);
        }
        c cVar = new c();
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

    @Override // pq.m
    public void a(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.collapsibleHeader.H(subtitle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // pq.m
    public void b(a state) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof a.b) {
            this.nextButton.setEnabled(true);
            this.nextButton.setText(((a.b) state).getText());
        } else {
            if (!(state instanceof a.C0108a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.nextButton.setEnabled(false);
            this.nextButton.setText(((a.C0108a) state).getText());
        }
    }

    @Override // pq.m
    public void d() {
        gq.m.r(this.headerDivider);
    }

    public final void f() {
        gq.m.p(this.warning);
        this.warningShown = false;
    }

    public final void g(final ParentSingleStepperSectionData sectionData, String nextCta) {
        String title;
        LinkedHashMap<String, StepperOptionWrapper> linkedHashMapA;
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
        xq.d nestedSection = sectionData.getNestedSection();
        if (nestedSection == null || (title = nestedSection.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        if (sectionData.getParentSectionSubtitle() != null) {
            this.subtitle.setText(sectionData.getParentSectionSubtitle());
        } else {
            gq.m.p(this.subtitle);
        }
        this.warning.setText(sectionData.getWarningText());
        if (sectionData.getWarningInitialVisibility()) {
            q();
        } else {
            f();
        }
        List<StepperOptionWrapper> list = this.parentStepperOptionWrappers;
        Collection<StepperOptionWrapper> collectionValues2 = sectionData.getOptionsWrapper().a().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        list.addAll(CollectionsKt.toList(collectionValues2));
        StepperOptionsWrapper nestedOptionsWrapper = sectionData.getNestedOptionsWrapper();
        if (nestedOptionsWrapper != null && (linkedHashMapA = nestedOptionsWrapper.a()) != null && (collectionValues = linkedHashMapA.values()) != null) {
            this.nestedStepperOptionWrappers.addAll(CollectionsKt.toList(collectionValues));
        }
        n(sectionData.getParentSection(), sectionData.getOptionsWrapper(), sectionData.getStepperListener(), this.parentSteppersLayout, this.parentSteppers);
        if (sectionData.getNestedSection() != null && sectionData.getNestedOptionsWrapper() != null) {
            n(sectionData.getNestedSection(), sectionData.getNestedOptionsWrapper(), sectionData.getStepperListener(), this.nestedSteppersLayout, this.nestedSteppers);
        }
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: pq.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParentSingleStepperSectionView.k(sectionData, this, view);
            }
        });
        zq.a.a(this.inlineMessage, sectionData.getParentSection().getInlineMessage());
    }

    @Override // pq.m
    /* JADX INFO: renamed from: getBottomDividerView, reason: from getter */
    public View getBottomDivider() {
        return this.bottomDivider;
    }

    @Override // pq.m
    /* JADX INFO: renamed from: getCollapsibleSectionHeader, reason: from getter */
    public CheckInCollapsibleSectionHeader getCollapsibleHeader() {
        return this.collapsibleHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pq.m
    public View getRootLayout() {
        return this;
    }

    @Override // pq.m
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

    public void m(CheckInCollapsibleSectionHeader.SummaryModel model, CheckInCollapsibleSectionHeader.b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.n(model, listener);
    }

    public final void q() {
        gq.m.r(this.warning);
        this.warningShown = true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092 A[DONT_INVERT] */
    public final void r() {
        boolean z;
        int i = 0;
        for (Object obj : this.parentStepperOptionWrappers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.parentSteppers.get(i).y((StepperOptionWrapper) obj);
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
            this.nestedSteppers.get(i3).y(stepperOptionWrapper);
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
                        if (Intrinsics.areEqual(((StepperOptionWrapper) it.next()).getOption().getValue(), "Guests")) {
                        }
                    } else if (maxQuantity > 0) {
                    }
                }
            }
        } else if (maxQuantity > 0) {
        }
        this.nestedSectionShown = z;
        gq.m.s(this.nestedSectionLayout, z);
    }
}
