package apptentive.com.android.feedback.survey.viewmodel;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import apptentive.com.android.ui.SetInvalidKt;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SingleLineQuestionListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0017BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SingleLineQuestionListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "id", "", "title", "instructions", "validationError", MessagingConstants.ContentCard.UIKeys.TEXT, "freeFormHint", "multiline", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getFreeFormHint", "()Ljava/lang/String;", "getMultiline", "()Z", "getText", "equals", "other", "", "hashCode", "", "toString", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SingleLineQuestionListItem extends SurveyQuestionListItem {

    /* JADX INFO: renamed from: freeFormHint, reason: from kotlin metadata and from toString */
    private final String freeformHint;
    private final boolean multiline;
    private final String text;

    public /* synthetic */ SingleLineQuestionListItem(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? false : z);
    }

    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: getFreeFormHint, reason: from getter */
    public final String getFreeformHint() {
        return this.freeformHint;
    }

    public final boolean getMultiline() {
        return this.multiline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleLineQuestionListItem(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        super(str, SurveyListItem.Type.SingleLineQuestion, str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str5, MessagingConstants.ContentCard.UIKeys.TEXT);
        this.text = str5;
        this.freeformHint = str6;
        this.multiline = z;
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SingleLineQuestionListItem) || !super.equals(other)) {
            return false;
        }
        SingleLineQuestionListItem singleLineQuestionListItem = (SingleLineQuestionListItem) other;
        return Intrinsics.areEqual(this.text, singleLineQuestionListItem.text) && Intrinsics.areEqual(this.freeformHint, singleLineQuestionListItem.freeformHint) && this.multiline == singleLineQuestionListItem.multiline;
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.text.hashCode()) * 31;
        String str = this.freeformHint;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.multiline);
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem
    public String toString() {
        return "SingleLineQuestionListItem(title='" + getTitle() + "', instructions=" + getInstructions() + ", validationError=" + getValidationError() + " text='" + this.text + "', freeformHint=" + this.freeformHint + ", multiline=" + this.multiline + ')';
    }

    /* JADX INFO: compiled from: SingleLineQuestionListItem.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u00126\u0010\u0007\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0014R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\u0007\u001a2\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SingleLineQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SingleLineQuestionListItem;", "itemView", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "isPaged", "", "onTextChanged", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", MessagingConstants.ContentCard.UIKeys.TEXT, "", "(Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;ZLkotlin/jvm/functions/Function2;)V", "answerEditText", "Lcom/google/android/material/textfield/TextInputEditText;", "answerTextInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "getOnTextChanged", "()Lkotlin/jvm/functions/Function2;", "bindView", "item", "position", "", "updateValidationError", "errorMessage", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends SurveyQuestionListItem.ViewHolder<SingleLineQuestionListItem> {
        private final TextInputEditText answerEditText;
        private final TextInputLayout answerTextInputLayout;
        private final boolean isPaged;
        private final Function2<String, String, Unit> onTextChanged;

        public /* synthetic */ ViewHolder(SurveyQuestionContainerView surveyQuestionContainerView, boolean z, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(surveyQuestionContainerView, (i & 2) != 0 ? false : z, function2);
        }

        public final Function2<String, String, Unit> getOnTextChanged() {
            return this.onTextChanged;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(SurveyQuestionContainerView surveyQuestionContainerView, boolean z, Function2<? super String, ? super String, Unit> function2) {
            super(surveyQuestionContainerView);
            Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "itemView");
            Intrinsics.checkNotNullParameter(function2, "onTextChanged");
            this.isPaged = z;
            this.onTextChanged = function2;
            TextInputLayout textInputLayoutFindViewById = surveyQuestionContainerView.findViewById(R.id.apptentive_answer_text_input_layout);
            Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById, "itemView.findViewById(R.…answer_text_input_layout)");
            this.answerTextInputLayout = textInputLayoutFindViewById;
            TextInputEditText textInputEditTextFindViewById = surveyQuestionContainerView.findViewById(R.id.apptentive_answer_text);
            Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById, "itemView.findViewById(R.id.apptentive_answer_text)");
            this.answerEditText = textInputEditTextFindViewById;
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder, apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(SingleLineQuestionListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bindView(item, position);
            this.answerTextInputLayout.setHint(item.getFreeformHint());
            if (item.getMultiline()) {
                this.answerTextInputLayout.setGravity(8388659);
                this.answerEditText.setGravity(8388659);
                this.answerEditText.setInputType(147457);
                this.answerEditText.setMinLines(4);
                this.answerEditText.setMaxLines(8);
            } else {
                this.answerTextInputLayout.setGravity(8388627);
                this.answerEditText.setGravity(8388627);
                this.answerEditText.setInputType(16385);
                this.answerEditText.setMinLines(1);
                this.answerEditText.setMaxLines(5);
            }
            this.answerEditText.setText(item.getText());
            this.answerEditText.addTextChangedListener(new TextWatcher() { // from class: apptentive.com.android.feedback.survey.viewmodel.SingleLineQuestionListItem$ViewHolder$bindView$$inlined$doAfterTextChanged$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                    Function2<String, String, Unit> onTextChanged = this.this$0.getOnTextChanged();
                    String questionId = this.this$0.getQuestionId();
                    String string = s != null ? s.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    onTextChanged.invoke(questionId, StringsKt.trim(string).toString());
                }
            });
            if (this.isPaged) {
                this.answerEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: apptentive.com.android.feedback.survey.viewmodel.SingleLineQuestionListItem$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        SingleLineQuestionListItem.ViewHolder.bindView$lambda$1(this.f$0, view, z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindView$lambda$1(ViewHolder viewHolder, View view, boolean z) {
            Intrinsics.checkNotNullParameter(viewHolder, "this$0");
            if (z) {
                viewHolder.updateValidationError(null);
            }
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder
        protected void updateValidationError(String errorMessage) {
            super.updateValidationError(errorMessage);
            SetInvalidKt.setInvalid(this.answerTextInputLayout, errorMessage != null);
        }
    }
}
