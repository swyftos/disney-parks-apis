package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Toast;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.ApptentiveViewHolder;
import apptentive.com.android.ui.ListViewItem;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyFooterListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0002\u0017\u0018B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "buttonTitle", "", "disclaimerText", "messageState", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;)V", "getButtonTitle", "()Ljava/lang/String;", "getDisclaimerText", "getMessageState", "()Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "equals", "", "other", "", "getChangePayloadMask", "", "oldItem", "Lapptentive/com/android/ui/ListViewItem;", "hashCode", "toString", "Companion", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyFooterListItem extends SurveyListItem {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MASK_MESSAGE_STATE = 1;
    private final String buttonTitle;
    private final String disclaimerText;
    private final SurveySubmitMessageState messageState;

    public /* synthetic */ SurveyFooterListItem(String str, String str2, SurveySubmitMessageState surveySubmitMessageState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : surveySubmitMessageState);
    }

    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final SurveySubmitMessageState getMessageState() {
        return this.messageState;
    }

    public SurveyFooterListItem(String str, String str2, SurveySubmitMessageState surveySubmitMessageState) {
        super("footer", SurveyListItem.Type.Footer);
        this.buttonTitle = str;
        this.disclaimerText = str2;
        this.messageState = surveySubmitMessageState;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return !Intrinsics.areEqual(this.messageState, ((SurveyFooterListItem) oldItem).messageState) ? 1 : 0;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyFooterListItem) || !super.equals(other)) {
            return false;
        }
        SurveyFooterListItem surveyFooterListItem = (SurveyFooterListItem) other;
        return Intrinsics.areEqual(this.buttonTitle, surveyFooterListItem.buttonTitle) && Intrinsics.areEqual(this.messageState, surveyFooterListItem.messageState);
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.buttonTitle;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        SurveySubmitMessageState surveySubmitMessageState = this.messageState;
        return iHashCode2 + (surveySubmitMessageState != null ? surveySubmitMessageState.hashCode() : 0);
    }

    public String toString() {
        return SurveyFooterListItem.class.getSimpleName() + "(buttonTitle=" + this.buttonTitle + ", messageState=" + this.messageState + ')';
    }

    /* JADX INFO: compiled from: SurveyFooterListItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem$Companion;", "", "()V", "MASK_MESSAGE_STATE", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SurveyFooterListItem.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000b*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem$ViewHolder;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;", "itemView", "Landroid/view/View;", "submitCallback", "Lkotlin/Function0;", "", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "disclaimerTextView", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "errorMessageView", "submitButton", "Lcom/google/android/material/button/MaterialButton;", "bindView", "item", "position", "", "updateMessageState", "messageState", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "updateView", "changeMask", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends ApptentiveViewHolder<SurveyFooterListItem> {
        private final MaterialTextView disclaimerTextView;
        private final MaterialTextView errorMessageView;
        private final MaterialButton submitButton;
        private final Function0<Unit> submitCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view, Function0<Unit> function0) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(function0, "submitCallback");
            this.submitCallback = function0;
            MaterialButton materialButtonFindViewById = view.findViewById(R.id.apptentive_submit_button);
            this.submitButton = materialButtonFindViewById;
            this.errorMessageView = view.findViewById(R.id.apptentive_submit_error_message);
            this.disclaimerTextView = view.findViewById(R.id.apptentive_disclaimer_text);
            materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.viewmodel.SurveyFooterListItem$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SurveyFooterListItem.ViewHolder._init_$lambda$0(this.f$0, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ViewHolder viewHolder, View view) {
            Intrinsics.checkNotNullParameter(viewHolder, "this$0");
            viewHolder.submitCallback.invoke();
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(SurveyFooterListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getButtonTitle() != null) {
                this.submitButton.setText(item.getButtonTitle());
            }
            if (item.getDisclaimerText() != null) {
                this.disclaimerTextView.setText(HtmlWrapper.INSTANCE.linkifiedHTMLString(item.getDisclaimerText()));
                this.disclaimerTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            updateMessageState(item.getMessageState());
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void updateView(SurveyFooterListItem item, int position, int changeMask) {
            Intrinsics.checkNotNullParameter(item, "item");
            if ((changeMask & 1) != 0) {
                updateMessageState(item.getMessageState());
            }
        }

        private final void updateMessageState(SurveySubmitMessageState messageState) {
            if (messageState != null) {
                if (messageState.isValid()) {
                    Toast.makeText(this.errorMessageView.getContext(), HtmlWrapper.INSTANCE.linkifiedHTMLString(messageState.getMessage()), 0).show();
                    return;
                } else {
                    this.errorMessageView.setText(messageState.getMessage());
                    this.errorMessageView.setVisibility(0);
                    return;
                }
            }
            this.errorMessageView.setVisibility(8);
        }
    }
}
