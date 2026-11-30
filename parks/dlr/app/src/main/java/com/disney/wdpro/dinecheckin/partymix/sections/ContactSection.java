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
import com.disney.wdpro.dinecheckin.checkin.view.CheckInNameFloatLabelTextField;
import com.disney.wdpro.dinecheckin.contact.ContactModelWrapper;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u001e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u0018\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\u001501H\u0016J\b\u00102\u001a\u00020\u0015H\u0016J\b\u00103\u001a\u00020\u0015H\u0016J\b\u00104\u001a\u00020\u000eH\u0016J\u0010\u00105\u001a\u00020$2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020$H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u000e\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/ContactSection;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "header", "Landroid/widget/TextView;", "firstNameTextField", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField;", "firstNameActiveLine", "Landroid/view/View;", "getFirstNameActiveLine", "()Landroid/view/View;", "lastNameTextField", "lastNameActiveLine", "getLastNameActiveLine", "nextButtonLayout", "nextButton", "Landroid/widget/Button;", "bottomDivider", "dividerLayout", "headerDivider", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "initialize", "", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/contact/ContactModelWrapper;", "sectionListener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "textListener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInNameFloatLabelTextField$Listener;", "initializeCollapsibleHeader", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "getViews", "", "getBottomDividerView", "getRootLayout", "getCollapsibleSectionHeader", "updateSubtitle", "subtitle", "", "updateNextButton", "state", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "showHeaderDividerView", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactSection extends ConstraintLayout implements SectionView {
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
    private final View firstNameActiveLine;

    @NotNull
    private final CheckInNameFloatLabelTextField firstNameTextField;

    @NotNull
    private final TextView header;

    @NotNull
    private final View headerDivider;

    @NotNull
    private final SectionInlineMessage inlineMessage;

    @NotNull
    private final View lastNameActiveLine;

    @NotNull
    private final CheckInNameFloatLabelTextField lastNameTextField;

    @NotNull
    private final Button nextButton;

    @NotNull
    private final ConstraintLayout nextButtonLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactSection(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_contact_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.contactCollapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contactContentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.contactHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        Object objFindViewById = findViewById(R.id.contactFirstNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.firstNameTextField = (CheckInNameFloatLabelTextField) objFindViewById;
        View viewFindViewById3 = findViewById(R.id.contactFirstNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.firstNameActiveLine = viewFindViewById3;
        Object objFindViewById2 = findViewById(R.id.contactLastNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        this.lastNameTextField = (CheckInNameFloatLabelTextField) objFindViewById2;
        View viewFindViewById4 = findViewById(R.id.contactLastNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.lastNameActiveLine = viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.contactNextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.contactNextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.contactDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.contactDividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById3 = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(SectionUpdatesListener sectionUpdatesListener, View view) {
        sectionUpdatesListener.onNextButtonClicked(CheckInSession.CONTACT_SECTION_ID, QuestionnaireSectionAction.Review);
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

    @NotNull
    public final View getFirstNameActiveLine() {
        return this.firstNameActiveLine;
    }

    @NotNull
    public final View getLastNameActiveLine() {
        return this.lastNameActiveLine;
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

    public final void initialize(@NotNull ContactModelWrapper modelWrapper, @NotNull final SectionUpdatesListener sectionListener, @NotNull CheckInNameFloatLabelTextField.Listener textListener) {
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
        this.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContactSection.initialize$lambda$0(sectionListener, view);
            }
        });
        this.firstNameTextField.setup(textListener, CheckInNameFloatLabelTextField.NameType.FIRST);
        this.lastNameTextField.setup(textListener, CheckInNameFloatLabelTextField.NameType.LAST);
        SectionInlineMessageKt.setUpViews(this.inlineMessage, modelWrapper.getInlineMessage());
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
    public ContactSection(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_contact_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.contactCollapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contactContentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.contactHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        Object objFindViewById = findViewById(R.id.contactFirstNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.firstNameTextField = (CheckInNameFloatLabelTextField) objFindViewById;
        View viewFindViewById3 = findViewById(R.id.contactFirstNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.firstNameActiveLine = viewFindViewById3;
        Object objFindViewById2 = findViewById(R.id.contactLastNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        this.lastNameTextField = (CheckInNameFloatLabelTextField) objFindViewById2;
        View viewFindViewById4 = findViewById(R.id.contactLastNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.lastNameActiveLine = viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.contactNextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.contactNextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.contactDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.contactDividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById3 = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactSection(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_contact_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.contactCollapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contactContentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.contactHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        Object objFindViewById = findViewById(R.id.contactFirstNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.firstNameTextField = (CheckInNameFloatLabelTextField) objFindViewById;
        View viewFindViewById3 = findViewById(R.id.contactFirstNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.firstNameActiveLine = viewFindViewById3;
        Object objFindViewById2 = findViewById(R.id.contactLastNameTextField);
        Intrinsics.checkNotNullExpressionValue(objFindViewById2, "findViewById(...)");
        this.lastNameTextField = (CheckInNameFloatLabelTextField) objFindViewById2;
        View viewFindViewById4 = findViewById(R.id.contactLastNameActiveLine);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.lastNameActiveLine = viewFindViewById4;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.contactNextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById5 = findViewById(R.id.contactNextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.contactDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.bottomDivider = viewFindViewById6;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.contactDividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById7 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.headerDivider = viewFindViewById7;
        Object objFindViewById3 = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById3, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById3;
    }
}
