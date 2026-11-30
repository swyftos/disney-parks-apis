package apptentive.com.android.feedback.survey.viewmodel;

import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.g;
import apptentive.com.android.ui.m;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b \u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "", "id", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;", "type", NotificationUtils.TITLE_DEFAULT, "instructions", "validationError", "<init>", "(Ljava/lang/String;Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lapptentive/com/android/ui/m;", "oldItem", "", "getChangePayloadMask", "(Lapptentive/com/android/ui/m;)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getTitle", "getInstructions", "getValidationError", "Companion", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class SurveyQuestionListItem extends SurveyListItem {

    @NotNull
    protected static final Companion Companion = new Companion(null);
    public static final int MASK_CUSTOM = 2;
    public static final int MASK_VALIDATION_ERROR = 1;

    @Nullable
    private final String instructions;

    @NotNull
    private final String title;

    @Nullable
    private final String validationError;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0084\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$Companion;", "", "()V", "MASK_CUSTOM", "", "MASK_VALIDATION_ERROR", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    protected static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0015¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "T", "Lapptentive/com/android/ui/g;", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "itemView", "<init>", "(Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;)V", "item", "", "position", "", "bindView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;I)V", "changeMask", "updateView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;II)V", "", "errorMessage", "updateValidationError", "(Ljava/lang/String;)V", "containerView", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "_questionId", "Ljava/lang/String;", "getQuestionId", "()Ljava/lang/String;", "questionId", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class ViewHolder<T extends SurveyQuestionListItem> extends g<T> {
        private String _questionId;

        @NotNull
        private final SurveyQuestionContainerView containerView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull SurveyQuestionContainerView surveyQuestionContainerView) {
            super(surveyQuestionContainerView);
            Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "itemView");
            this.containerView = surveyQuestionContainerView;
        }

        @NotNull
        protected final String getQuestionId() {
            String str = this._questionId;
            if (str != null) {
                return str;
            }
            Intrinsics.throwUninitializedPropertyAccessException("_questionId");
            return null;
        }

        protected void updateValidationError(@Nullable String errorMessage) {
            this.containerView.setErrorMessage(errorMessage);
        }

        @Override // apptentive.com.android.ui.g
        public void bindView(@NotNull T item, int position) {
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

        @Override // apptentive.com.android.ui.g
        public void updateView(@NotNull T item, int position, int changeMask) {
            Intrinsics.checkNotNullParameter(item, "item");
            if ((changeMask & 1) != 0) {
                updateValidationError(item.getValidationError());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyQuestionListItem(@NotNull String str, @NotNull SurveyListItem.Type type, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
        super(str, type);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
        this.title = str2;
        this.instructions = str3;
        this.validationError = str4;
    }

    @Override // apptentive.com.android.ui.m
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyQuestionListItem) || !super.equals(other)) {
            return false;
        }
        SurveyQuestionListItem surveyQuestionListItem = (SurveyQuestionListItem) other;
        return Intrinsics.areEqual(this.title, surveyQuestionListItem.title) && Intrinsics.areEqual(this.instructions, surveyQuestionListItem.instructions) && Intrinsics.areEqual(this.validationError, surveyQuestionListItem.validationError);
    }

    @Override // apptentive.com.android.ui.m
    public int getChangePayloadMask(@NotNull m oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return !Intrinsics.areEqual(this.validationError, ((SurveyQuestionListItem) oldItem).validationError) ? 1 : 0;
    }

    @Nullable
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getValidationError() {
        return this.validationError;
    }

    @Override // apptentive.com.android.ui.m
    public int hashCode() {
        int iHashCode = ((super.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.instructions;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.validationError;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SurveyQuestionListItem(title='" + this.title + "', instructions=" + this.instructions + ", validationError=" + this.validationError + ')';
    }
}
