package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker;
import com.disney.wdpro.dinecheckin.model.StepperOptionWrapper;
import com.disney.wdpro.dinecheckin.model.StepperOptionsWrapper;
import com.disney.wdpro.dinecheckin.partymix.sections.SingleStepperSectionView;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import gq.h;
import java.util.ArrayList;
import java.util.Collection;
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
import pq.l;
import pq.m;
import xq.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u0002:\u0001.B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\tH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0019H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u000e2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u001eR\u0014\u00105\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00107\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010<R\u0014\u0010>\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010?\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00108R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010C\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\n0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010HR\u0014\u0010J\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u00108R\u0014\u0010K\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010DR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpq/m;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lxq/g;", "section", "", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionWrapper;", "options", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;", "stepperListener", "", "q", "(Lxq/g;Ljava/util/List;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;)V", "r", "(Lxq/g;)V", "Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;", "optionsWrapper", "Lpq/l;", "listener", "", "zLayer", "", "nextCta", "g", "(Lxq/g;Lcom/disney/wdpro/dinecheckin/model/StepperOptionsWrapper;Lpq/l;Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker$a;FLjava/lang/String;)V", "s", "()V", "Landroid/view/View;", "getViews", "()Ljava/util/List;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "n", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "getBottomDividerView", "()Landroid/view/View;", "getRootLayout", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getCollapsibleSectionHeader", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "subtitle", "a", "(Ljava/lang/String;)V", "Loq/a;", "state", "b", "(Loq/a;)V", "d", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "optionsSectionLayout", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "optionsHeader", "showOptionsButton", "nextButtonLayout", "Landroid/widget/Button;", "nextButton", "Landroid/widget/Button;", "bottomDivider", "Landroid/view/View;", "", "Lcom/disney/wdpro/dinecheckin/checkin/view/QuestionnaireStepperNumberPicker;", "steppers", "Ljava/util/List;", "stepperOptionWrappers", "dividerLayout", "headerDivider", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "", "optionsShown", "Z", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleStepperSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,197:1\n1869#2,2:198\n1869#2,2:200\n1878#2,3:202\n*S KotlinDebug\n*F\n+ 1 SingleStepperSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/SingleStepperSectionView\n*L\n115#1:198,2\n127#1:200,2\n166#1:202,3\n*E\n"})
public final class SingleStepperSectionView extends ConstraintLayout implements m {
    private final View bottomDivider;
    private final CheckInCollapsibleSectionHeader collapsibleHeader;
    private final ConstraintLayout contentLayout;
    private final ConstraintLayout dividerLayout;
    private final TextView header;
    private final View headerDivider;
    private final SectionInlineMessage inlineMessage;
    private final Button nextButton;
    private final ConstraintLayout nextButtonLayout;
    private final TextView optionsHeader;
    private final ConstraintLayout optionsSectionLayout;
    private boolean optionsShown;
    private final TextView showOptionsButton;
    private final List<StepperOptionWrapper> stepperOptionWrappers;
    private final List<QuestionnaireStepperNumberPicker> steppers;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SingleStepperSectionView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.steppers = new ArrayList();
        this.stepperOptionWrappers = new ArrayList();
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_single_stepper_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(d.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(d.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(d.optionsSectionLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.optionsSectionLayout = constraintLayoutFindViewById2;
        View viewFindViewById2 = findViewById(d.header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(d.optionsHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsHeader = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(d.showOptionsButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.showOptionsButton = (TextView) viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(d.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById3;
        View viewFindViewById5 = findViewById(d.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(d.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById4 = findViewById(d.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById4, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById4;
        View viewFindViewById7 = findViewById(d.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById = findViewById(d.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(l lVar, g gVar, SingleStepperSectionView singleStepperSectionView, View view) {
        String id = gVar.getId();
        b.Companion companion = b.INSTANCE;
        CharSequence text = singleStepperSectionView.nextButton.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        lVar.t(id, companion.a(text));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(StepperOptionsWrapper stepperOptionsWrapper, SingleStepperSectionView singleStepperSectionView, g gVar, View view) {
        stepperOptionsWrapper.c(true);
        singleStepperSectionView.optionsShown = true;
        singleStepperSectionView.r(gVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker, java.lang.Object] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void q(g section, List<StepperOptionWrapper> options, QuestionnaireStepperNumberPicker.a stepperListener) {
        for (StepperOptionWrapper stepperOptionWrapper : options) {
            Object objInflate = LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_stepper_view, (ViewGroup) this.optionsSectionLayout, false);
            Intrinsics.checkNotNull(objInflate, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.view.QuestionnaireStepperNumberPicker");
            ?? r1 = (QuestionnaireStepperNumberPicker) objInflate;
            r1.v(section, stepperOptionWrapper, stepperListener);
            r1.setId(View.generateViewId());
            this.steppers.add((QuestionnaireStepperNumberPicker) r1);
            this.optionsSectionLayout.addView(r1);
        }
        c cVar = new c();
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
    private final void r(g section) {
        this.optionsHeader.setText(section.getRevealedText());
        LayoutTransition layoutTransition = getLayoutTransition();
        layoutTransition.setDuration(300L);
        layoutTransition.setInterpolator(2, new AccelerateDecelerateInterpolator());
        layoutTransition.setInterpolator(0, new AccelerateDecelerateInterpolator());
        Intrinsics.checkNotNull(layoutTransition);
        h.d(layoutTransition, this, null, null, 6, null);
        gq.m.p(this.showOptionsButton);
        TextView textView = this.optionsHeader;
        gq.m.r(textView);
        gq.m.m(textView, 0L, 1, null);
        gq.m.r(this.optionsSectionLayout);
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

    public final void g(final g section, final StepperOptionsWrapper optionsWrapper, final l listener, QuestionnaireStepperNumberPicker.a stepperListener, float zLayer, String nextCta) {
        Intrinsics.checkNotNullParameter(section, "section");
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
        Collection<StepperOptionWrapper> collectionValues = optionsWrapper.a().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        list.addAll(CollectionsKt.toList(collectionValues));
        this.header.setText(section.getTitle());
        Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: pq.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SingleStepperSectionView.k(listener, section, this, view);
            }
        });
        zq.a.a(this.inlineMessage, section.getInlineMessage());
        q(section, this.stepperOptionWrappers, stepperListener);
        if (!optionsWrapper.getOptionsShown()) {
            this.showOptionsButton.setText(section.getRevealedCallToActionText());
            this.showOptionsButton.setOnClickListener(new View.OnClickListener() { // from class: pq.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SingleStepperSectionView.m(optionsWrapper, this, section, view);
                }
            });
        } else {
            this.optionsShown = true;
            gq.m.p(this.showOptionsButton);
            this.optionsHeader.setText(section.getRevealedText());
            gq.m.r(this.optionsHeader);
        }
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
        List<View> listMutableListOf = CollectionsKt.mutableListOf(new ConstraintLayout[]{this.contentLayout, this.nextButtonLayout});
        if (this.optionsShown) {
            listMutableListOf.add(this.optionsSectionLayout);
        }
        return listMutableListOf;
    }

    public void n(CheckInCollapsibleSectionHeader.SummaryModel model, CheckInCollapsibleSectionHeader.b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.n(model, listener);
    }

    public final void s() {
        int i = 0;
        for (Object obj : this.stepperOptionWrappers) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            this.steppers.get(i).y((StepperOptionWrapper) obj);
            i = i2;
        }
    }
}
