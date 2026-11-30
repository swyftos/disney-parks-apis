package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.partymix.sections.ContactSection;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import op.d;
import op.e;
import oq.a;
import pp.b;
import pq.l;
import pq.m;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00104\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001bR\u0014\u00107\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00103R\u0017\u00108\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b8\u00105\u001a\u0004\b9\u0010\u001bR\u0014\u0010:\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010-R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00105R\u0014\u0010?\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010-R\u0014\u0010@\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00105R\u0014\u0010B\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpq/m;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Landroid/content/Context;)V", "Lxp/a;", "modelWrapper", "Lpq/l;", "sectionListener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;", "textListener", "", "f", "(Lxp/a;Lpq/l;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$a;)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "listener", "k", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "", "Landroid/view/View;", "getViews", "()Ljava/util/List;", "getBottomDividerView", "()Landroid/view/View;", "getRootLayout", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "getCollapsibleSectionHeader", "()Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "", "subtitle", "a", "(Ljava/lang/String;)V", "Loq/a;", "state", "b", "(Loq/a;)V", "d", "()V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField;", "firstNameTextField", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField;", "firstNameActiveLine", "Landroid/view/View;", "getFirstNameActiveLine", "lastNameTextField", "lastNameActiveLine", "getLastNameActiveLine", "nextButtonLayout", "Landroid/widget/Button;", "nextButton", "Landroid/widget/Button;", "bottomDivider", "dividerLayout", "headerDivider", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactSection extends ConstraintLayout implements m {
    private final View bottomDivider;
    private final CheckInCollapsibleSectionHeader collapsibleHeader;
    private final ConstraintLayout contentLayout;
    private final ConstraintLayout dividerLayout;
    private final View firstNameActiveLine;
    private final CheckInNameFloatLabelTextField firstNameTextField;
    private final TextView header;
    private final View headerDivider;
    private final SectionInlineMessage inlineMessage;
    private final View lastNameActiveLine;
    private final CheckInNameFloatLabelTextField lastNameTextField;
    private final Button nextButton;
    private final ConstraintLayout nextButtonLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactSection(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        LayoutInflater.from(getContext()).inflate(e.dine_check_in_questionnaire_contact_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(d.contactCollapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(d.contactContentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(d.contactHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        Object objFindViewById = findViewById(d.contactFirstNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.firstNameTextField = (CheckInNameFloatLabelTextField) objFindViewById;
        View viewFindViewById3 = findViewById(d.contactFirstNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.firstNameActiveLine = viewFindViewById3;
        Object objFindViewById2 = findViewById(d.contactLastNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        this.lastNameTextField = (CheckInNameFloatLabelTextField) objFindViewById2;
        View viewFindViewById4 = findViewById(d.contactLastNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.lastNameActiveLine = viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(d.contactNextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(d.contactNextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(d.contactDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(d.contactDividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById7 = findViewById(d.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById3 = findViewById(d.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(l lVar, View view) {
        lVar.t("contact", b.Review);
    }

    @Override // pq.m
    public void a(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.collapsibleHeader.H(subtitle);
    }

    @Override // pq.m
    public void b(a state) {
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

    public final void f(xp.a modelWrapper, final l sectionListener, CheckInNameFloatLabelTextField.a textListener) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        Intrinsics.checkNotNullParameter(sectionListener, "sectionListener");
        Intrinsics.checkNotNullParameter(textListener, "textListener");
        this.collapsibleHeader.setTranslationZ(modelWrapper.getZLayer());
        this.contentLayout.setTranslationZ(modelWrapper.getZLayer());
        this.nextButtonLayout.setTranslationZ(modelWrapper.getZLayer());
        this.dividerLayout.setTranslationZ(modelWrapper.getZLayer() + 1);
        this.header.setText(modelWrapper.getHeader());
        this.firstNameTextField.setText(modelWrapper.getFirstNameValue());
        this.lastNameTextField.setText(modelWrapper.getLastNameValue());
        this.firstNameTextField.setLabel(modelWrapper.getFirstNameText());
        this.lastNameTextField.setLabel(modelWrapper.getLastNameText());
        this.nextButton.setOnClickListener(new View.OnClickListener() { // from class: pq.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSection.g(sectionListener, view);
            }
        });
        this.firstNameTextField.q(textListener, CheckInNameFloatLabelTextField.b.FIRST);
        this.lastNameTextField.q(textListener, CheckInNameFloatLabelTextField.b.LAST);
        zq.a.a(this.inlineMessage, modelWrapper.getInlineMessage());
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

    public final View getFirstNameActiveLine() {
        return this.firstNameActiveLine;
    }

    public final View getLastNameActiveLine() {
        return this.lastNameActiveLine;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pq.m
    public View getRootLayout() {
        return this;
    }

    @Override // pq.m
    public List<View> getViews() {
        return CollectionsKt.listOf(new ConstraintLayout[]{this.contentLayout, this.nextButtonLayout});
    }

    public void k(CheckInCollapsibleSectionHeader.SummaryModel model, CheckInCollapsibleSectionHeader.b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.n(model, listener);
    }
}
