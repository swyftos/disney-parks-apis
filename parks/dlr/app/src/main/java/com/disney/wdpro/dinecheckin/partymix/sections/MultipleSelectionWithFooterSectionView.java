package com.disney.wdpro.dinecheckin.partymix.sections;

import android.animation.LayoutTransition;
import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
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
import com.disney.wdpro.dinecheckin.checkin.view.MultipleSelectionWithFooterSectionOptionView;
import com.disney.wdpro.dinecheckin.model.SelectableOptionWrapper;
import com.disney.wdpro.dinecheckin.partymix.model.QuestionnaireButtonState;
import com.disney.wdpro.dinecheckin.services.checkin.model.Link;
import com.disney.wdpro.dinecheckin.services.checkin.model.components.MultipleSelectionWithFooterSection;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessage;
import com.disney.wdpro.dinecheckin.views.SectionInlineMessageKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ4\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020 J\u0006\u0010-\u001a\u00020 J\b\u0010.\u001a\u00020 H\u0002J\b\u0010/\u001a\u00020 H\u0002J\u0018\u00100\u001a\u00020 2\u0006\u0010!\u001a\u0002012\u0006\u0010&\u001a\u000202H\u0016J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u001a0$H\u0016J\b\u00104\u001a\u00020\u001aH\u0016J\b\u00105\u001a\u00020\u001aH\u0016J\b\u00106\u001a\u00020\u000eH\u0016J\u0010\u00107\u001a\u00020 2\u0006\u00108\u001a\u00020+H\u0016J\u0010\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020 H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionWithFooterSectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "collapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "contentLayout", "header", "Landroid/widget/TextView;", "optionsView", "Lcom/disney/wdpro/dinecheckin/checkin/view/MultipleSelectionWithFooterSectionOptionView;", "footer", "footerLink", "nextButtonLayout", "nextButton", "Landroid/widget/Button;", "bottomDivider", "Landroid/view/View;", "dividerLayout", "headerDivider", "inlineMessage", "Lcom/disney/wdpro/dinecheckin/views/SectionInlineMessage;", "initialize", "", "model", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/components/MultipleSelectionWithFooterSection;", "selectableOptions", "", "Lcom/disney/wdpro/dinecheckin/model/SelectableOptionWrapper;", "listener", "Lcom/disney/wdpro/dinecheckin/partymix/sections/SectionUpdatesListener;", "zLayer", "", "nextCta", "", "showFooter", "hideFooter", "showFooterLink", "hideFooterLink", "initializeCollapsibleHeader", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "getViews", "getBottomDividerView", "getRootLayout", "getCollapsibleSectionHeader", "updateSubtitle", "subtitle", "updateNextButton", "state", "Lcom/disney/wdpro/dinecheckin/partymix/model/QuestionnaireButtonState;", "showHeaderDividerView", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipleSelectionWithFooterSectionView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipleSelectionWithFooterSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionWithFooterSectionView\n+ 2 StringExt.kt\ncom/disney/wdpro/dinecheckin/ext/StringExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n36#2,12:162\n1761#3,3:174\n*S KotlinDebug\n*F\n+ 1 MultipleSelectionWithFooterSectionView.kt\ncom/disney/wdpro/dinecheckin/partymix/sections/MultipleSelectionWithFooterSectionView\n*L\n87#1:162,12\n92#1:174,3\n*E\n"})
public final class MultipleSelectionWithFooterSectionView extends ConstraintLayout implements SectionView {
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
    private final TextView footer;

    @NotNull
    private final TextView footerLink;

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
    private final MultipleSelectionWithFooterSectionOptionView optionsView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionWithFooterSectionView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_with_footer_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsView = (MultipleSelectionWithFooterSectionOptionView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.footer = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.footerLink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.footerLink = (TextView) viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById6 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById8 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.headerDivider = viewFindViewById8;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    private final void hideFooterLink() {
        TextView textView = this.footerLink;
        CharSequence text = textView.getText();
        if (text == null || StringsKt.isBlank(text)) {
            return;
        }
        ViewExtKt.setAsGone(textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1$0$0(SectionUpdatesListener sectionUpdatesListener, Link link, View view) {
        sectionUpdatesListener.onSectionFooterLinkClicked(link.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$2$0(SectionUpdatesListener sectionUpdatesListener, MultipleSelectionWithFooterSection multipleSelectionWithFooterSection, Button button, View view) {
        String id = multipleSelectionWithFooterSection.getId();
        QuestionnaireSectionAction.Companion companion = QuestionnaireSectionAction.INSTANCE;
        CharSequence text = button.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        sectionUpdatesListener.onNextButtonClicked(id, companion.fromCharSequence(text));
    }

    private final void showFooterLink() {
        TextView textView = this.footerLink;
        CharSequence text = textView.getText();
        if (text == null || StringsKt.isBlank(text)) {
            return;
        }
        ViewExtKt.setAsVisible(textView);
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

    public final void hideFooter() {
        ViewExtKt.setAsGone(this.footer);
        hideFooterLink();
    }

    public final void initialize(@NotNull final MultipleSelectionWithFooterSection model, @NotNull List<SelectableOptionWrapper> selectableOptions, @NotNull final SectionUpdatesListener listener, float zLayer, @NotNull String nextCta) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(selectableOptions, "selectableOptions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(nextCta, "nextCta");
        this.collapsibleHeader.setElevation(zLayer);
        this.contentLayout.setElevation(zLayer);
        this.nextButtonLayout.setElevation(zLayer);
        this.dividerLayout.setElevation(zLayer + 1);
        this.header.setText(model.getTitle());
        this.optionsView.initialize(selectableOptions, model.getId(), listener);
        SectionInlineMessageKt.setUpViews(this.inlineMessage, model.getInlineMessage());
        TextView textView = this.footer;
        String str = model.getFooter() + " " + model.getFooterRevealCTA();
        String footerRevealCTA = model.getFooterRevealCTA();
        int iIndexOf$default = StringsKt.indexOf$default(str, footerRevealCTA, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            spannableString = new SpannableString(str);
        } else {
            SpannableString spannableString2 = new SpannableString(str);
            spannableString2.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.MultipleSelectionWithFooterSectionView$initialize$lambda$0$$inlined$makeSubstringClickable$1
                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.footer.setText(model.getFooter() + "\n\n" + model.getFullFooter());
                }
            }, iIndexOf$default, footerRevealCTA.length() + iIndexOf$default, 33);
            spannableString = spannableString2;
        }
        textView.setText(spannableString);
        List<SelectableOptionWrapper> list = selectableOptions;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((SelectableOptionWrapper) it.next()).getIsSelected()) {
                    ViewExtKt.setAsVisible(textView);
                    break;
                }
            }
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView2 = this.footerLink;
        List<Link> links = model.getLinks();
        if (links != null && !links.isEmpty()) {
            final Link link = links.get(0);
            textView2.setText(link.getText());
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MultipleSelectionWithFooterSectionView.initialize$lambda$1$0$0(listener, link, view);
                }
            });
        }
        final Button button = this.nextButton;
        button.setText(nextCta);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.partymix.sections.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultipleSelectionWithFooterSectionView.initialize$lambda$2$0(listener, model, button, view);
            }
        });
    }

    @Override // com.disney.wdpro.dinecheckin.partymix.sections.SectionView
    public void initializeCollapsibleHeader(@NotNull CheckInCollapsibleSectionHeader.SummaryModel model, @NotNull CheckInCollapsibleSectionHeader.Listener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.collapsibleHeader.initialize(model, listener);
    }

    public final void showFooter() {
        ViewExtKt.setAsVisible(this.footer);
        showFooterLink();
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
    public MultipleSelectionWithFooterSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_with_footer_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsView = (MultipleSelectionWithFooterSectionOptionView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.footer = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.footerLink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.footerLink = (TextView) viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById6 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById8 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.headerDivider = viewFindViewById8;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultipleSelectionWithFooterSectionView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(getContext()).inflate(R.layout.dine_check_in_questionnaire_multi_selection_with_footer_section, (ViewGroup) this, true);
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.enableTransitionType(4);
        setLayoutTransition(layoutTransition);
        View viewFindViewById = findViewById(R.id.collapsibleSectionHeader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.collapsibleHeader = (CheckInCollapsibleSectionHeader) viewFindViewById;
        ConstraintLayout constraintLayoutFindViewById = findViewById(R.id.contentLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.contentLayout = constraintLayoutFindViewById;
        View viewFindViewById2 = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.header = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.optionsView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.optionsView = (MultipleSelectionWithFooterSectionOptionView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.footer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.footer = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.footerLink);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.footerLink = (TextView) viewFindViewById5;
        ConstraintLayout constraintLayoutFindViewById2 = findViewById(R.id.nextButtonLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById2, "findViewById(...)");
        this.nextButtonLayout = constraintLayoutFindViewById2;
        View viewFindViewById6 = findViewById(R.id.nextButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.nextButton = (Button) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomDivider = viewFindViewById7;
        ConstraintLayout constraintLayoutFindViewById3 = findViewById(R.id.dividerLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById3, "findViewById(...)");
        this.dividerLayout = constraintLayoutFindViewById3;
        View viewFindViewById8 = findViewById(R.id.headerDivider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.headerDivider = viewFindViewById8;
        Object objFindViewById = findViewById(R.id.inlineMessage);
        Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
        this.inlineMessage = (SectionInlineMessage) objFindViewById;
    }
}
