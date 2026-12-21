package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.ApptentiveViewHolder;
import apptentive.com.android.ui.ListViewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SurveyQuestionListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "id", "", "type", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "title", "instructions", "validationError", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "getTitle", "getValidationError", "equals", "", "other", "", "getChangePayloadMask", "", "oldItem", "Lapptentive/com/android/ui/ListViewItem;", "hashCode", "toString", "Companion", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyQuestionListItem extends SurveyListItem {
    protected static final Companion Companion = new Companion(null);
    public static final int MASK_CUSTOM = 2;
    public static final int MASK_VALIDATION_ERROR = 1;
    private final String instructions;
    private final String title;
    private final String validationError;

    public final String getTitle() {
        return this.title;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final String getValidationError() {
        return this.validationError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyQuestionListItem(String str, SurveyListItem.Type type, String str2, String str3, String str4) {
        super(str, type);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(str2, "title");
        this.title = str2;
        this.instructions = str3;
        this.validationError = str4;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return !Intrinsics.areEqual(this.validationError, ((SurveyQuestionListItem) oldItem).validationError) ? 1 : 0;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestionListItem) || !super.equals(other)) {
            return false;
        }
        SurveyQuestionListItem surveyQuestionListItem = (SurveyQuestionListItem) other;
        return Intrinsics.areEqual(this.title, surveyQuestionListItem.title) && Intrinsics.areEqual(this.instructions, surveyQuestionListItem.instructions) && Intrinsics.areEqual(this.validationError, surveyQuestionListItem.validationError);
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.instructions;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.validationError;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SurveyQuestionListItem(title='" + this.title + "', instructions=" + this.instructions + ", validationError=" + this.validationError + ')';
    }

    /* JADX INFO: compiled from: SurveyQuestionListItem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0084\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$Companion;", "", "()V", "MASK_CUSTOM", "", "MASK_VALIDATION_ERROR", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    protected static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: SurveyQuestionListItem.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0017¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0015J%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0017¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\b8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "T", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "itemView", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "(Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;)V", "_questionId", "", "containerView", "questionId", "getQuestionId", "()Ljava/lang/String;", "bindView", "", "item", "position", "", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;I)V", "updateValidationError", "errorMessage", "updateView", "changeMask", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;II)V", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class ViewHolder<T extends SurveyQuestionListItem> extends ApptentiveViewHolder<T> {
        private String _questionId;
        private final SurveyQuestionContainerView containerView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SurveyQuestionContainerView surveyQuestionContainerView) {
            super(surveyQuestionContainerView);
            Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "itemView");
            this.containerView = surveyQuestionContainerView;
        }

        protected final String getQuestionId() {
            String str = this._questionId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("_questionId");
            return null;
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(T item, int position) {
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            this._questionId = item.getId();
            SurveyQuestionContainerView surveyQuestionContainerView = this.containerView;
            HtmlWrapper htmlWrapper = HtmlWrapper.INSTANCE;
            surveyQuestionContainerView.setTitle(htmlWrapper.linkifiedHTMLString(item.getTitle()));
            this.containerView.setInstructions(htmlWrapper.linkifiedHTMLString(item.getInstructions()));
            String instructions = item.getInstructions();
            if (instructions == null || StringsKt.isBlank(instructions)) {
                str = "";
            } else {
                str = item.getInstructions() + '.';
            }
            this.containerView.setAccessibilityDescription(item.getTitle() + ". " + str);
            SurveyQuestionContainerView surveyQuestionContainerView2 = this.containerView;
            surveyQuestionContainerView2.setQuestionContentDescription(surveyQuestionContainerView2.getAccessibilityDescription());
            updateValidationError(item.getValidationError());
            if (item.getValidationError() != null) {
                this.containerView.performAccessibilityAction(64, null);
                this.containerView.sendAccessibilityEvent(4);
            }
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void updateView(T item, int position, int changeMask) {
            Intrinsics.checkNotNullParameter(item, "item");
            if ((changeMask & 1) != 0) {
                updateValidationError(item.getValidationError());
            }
        }

        protected void updateValidationError(String errorMessage) {
            this.containerView.setErrorMessage(errorMessage);
        }
    }
}
