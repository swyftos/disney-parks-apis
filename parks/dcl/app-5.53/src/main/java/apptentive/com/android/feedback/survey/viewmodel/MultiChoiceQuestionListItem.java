package apptentive.com.android.feedback.survey.viewmodel;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.survey.model.MultiChoiceQuestion;
import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.ListViewItem;
import apptentive.com.android.ui.SetInvalidKt;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MultiChoiceQuestionListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0004\u0019\u001a\u001b\u001cBC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u0013\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "id", "", "title", "answerChoices", "", "Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$Answer;", "allowMultipleAnswers", "", "instructions", "validationError", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V", "getAllowMultipleAnswers", "()Z", "getAnswerChoices", "()Ljava/util/List;", "equals", "other", "", "getChangePayloadMask", "", "oldItem", "Lapptentive/com/android/ui/ListViewItem;", "hashCode", "Answer", "CachedViews", "Companion", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MultiChoiceQuestionListItem extends SurveyQuestionListItem {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MASK_SELECTED_ITEMS = 4;
    private final boolean allowMultipleAnswers;
    private final List<Answer> answerChoices;

    public /* synthetic */ MultiChoiceQuestionListItem(String str, String str2, List list, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, z, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
    }

    public final List<Answer> getAnswerChoices() {
        return this.answerChoices;
    }

    public final boolean getAllowMultipleAnswers() {
        return this.allowMultipleAnswers;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiChoiceQuestionListItem(String str, String str2, List<Answer> list, boolean z, String str3, String str4) {
        super(str, SurveyListItem.Type.MultiChoiceQuestion, str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(list, "answerChoices");
        this.answerChoices = list;
        this.allowMultipleAnswers = z;
    }

    /* JADX INFO: compiled from: MultiChoiceQuestionListItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$Answer;", "", "type", "Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "id", "", "title", "isChecked", "", MessagingConstants.ContentCard.UIKeys.TEXT, "hint", "(Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getHint", "()Ljava/lang/String;", "getId", "()Z", "isTextInputVisible", "getText", "getTitle", "getType", "()Lapptentive/com/android/feedback/survey/model/MultiChoiceQuestion$ChoiceType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class Answer {
        private final String hint;
        private final String id;
        private final boolean isChecked;
        private final String text;
        private final String title;
        private final MultiChoiceQuestion.ChoiceType type;

        public static /* synthetic */ Answer copy$default(Answer answer, MultiChoiceQuestion.ChoiceType choiceType, String str, String str2, boolean z, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                choiceType = answer.type;
            }
            if ((i & 2) != 0) {
                str = answer.id;
            }
            if ((i & 4) != 0) {
                str2 = answer.title;
            }
            if ((i & 8) != 0) {
                z = answer.isChecked;
            }
            if ((i & 16) != 0) {
                str3 = answer.text;
            }
            if ((i & 32) != 0) {
                str4 = answer.hint;
            }
            String str5 = str3;
            String str6 = str4;
            return answer.copy(choiceType, str, str2, z, str5, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MultiChoiceQuestion.ChoiceType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getHint() {
            return this.hint;
        }

        public final Answer copy(MultiChoiceQuestion.ChoiceType type, String id, String title, boolean isChecked, String text, String hint) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new Answer(type, id, title, isChecked, text, hint);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) other;
            return this.type == answer.type && Intrinsics.areEqual(this.id, answer.id) && Intrinsics.areEqual(this.title, answer.title) && this.isChecked == answer.isChecked && Intrinsics.areEqual(this.text, answer.text) && Intrinsics.areEqual(this.hint, answer.hint);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        public int hashCode() {
            int iHashCode = ((((this.type.hashCode() * 31) + this.id.hashCode()) * 31) + this.title.hashCode()) * 31;
            boolean z = this.isChecked;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            String str = this.text;
            int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.hint;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Answer(type=" + this.type + ", id=" + this.id + ", title=" + this.title + ", isChecked=" + this.isChecked + ", text=" + this.text + ", hint=" + this.hint + ')';
        }

        public Answer(MultiChoiceQuestion.ChoiceType choiceType, String str, String str2, boolean z, String str3, String str4) {
            Intrinsics.checkNotNullParameter(choiceType, "type");
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "title");
            this.type = choiceType;
            this.id = str;
            this.title = str2;
            this.isChecked = z;
            this.text = str3;
            this.hint = str4;
        }

        public /* synthetic */ Answer(MultiChoiceQuestion.ChoiceType choiceType, String str, String str2, boolean z, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(choiceType, str, str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4);
        }

        public final MultiChoiceQuestion.ChoiceType getType() {
            return this.type;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean isChecked() {
            return this.isChecked;
        }

        public final String getText() {
            return this.text;
        }

        public final String getHint() {
            return this.hint;
        }

        public final boolean isTextInputVisible() {
            return this.type == MultiChoiceQuestion.ChoiceType.select_other && this.isChecked;
        }
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.ListViewItem
    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        MultiChoiceQuestionListItem multiChoiceQuestionListItem = (MultiChoiceQuestionListItem) oldItem;
        int changePayloadMask = super.getChangePayloadMask(oldItem);
        return !Intrinsics.areEqual(multiChoiceQuestionListItem.answerChoices, this.answerChoices) ? changePayloadMask | 4 : changePayloadMask;
    }

    /* JADX INFO: compiled from: MultiChoiceQuestionListItem.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$Companion;", "", "()V", "MASK_SELECTED_ITEMS", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiChoiceQuestionListItem) || !super.equals(other)) {
            return false;
        }
        MultiChoiceQuestionListItem multiChoiceQuestionListItem = (MultiChoiceQuestionListItem) other;
        return Intrinsics.areEqual(this.answerChoices, multiChoiceQuestionListItem.answerChoices) && this.allowMultipleAnswers == multiChoiceQuestionListItem.allowMultipleAnswers;
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        return (((super.hashCode() * 31) + this.answerChoices.hashCode()) * 31) + Boolean.hashCode(this.allowMultipleAnswers);
    }

    /* JADX INFO: compiled from: MultiChoiceQuestionListItem.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012b\u0010\u0005\u001a^\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0002H\u0002J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H\u0014J \u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001aH\u0016R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004¢\u0006\u0002\n\u0000Rj\u0010\u0005\u001a^\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem;", "itemView", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "onSelectionChanged", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "questionId", "choiceId", "", "selected", MessagingConstants.ContentCard.UIKeys.TEXT, "", "(Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;Lkotlin/jvm/functions/Function4;)V", "cachedViews", "", "Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$CachedViews;", "choiceContainer", "Landroid/widget/LinearLayout;", "kotlin.jvm.PlatformType", "bindView", "item", "position", "", "updateSelection", "updateValidationError", "errorMessage", "updateView", "changeMask", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends SurveyQuestionListItem.ViewHolder<MultiChoiceQuestionListItem> {
        private List<CachedViews> cachedViews;
        private final LinearLayout choiceContainer;
        private final Function4<String, String, Boolean, String, Unit> onSelectionChanged;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ViewHolder(SurveyQuestionContainerView surveyQuestionContainerView, Function4<? super String, ? super String, ? super Boolean, ? super String, Unit> function4) {
            super(surveyQuestionContainerView);
            Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "itemView");
            Intrinsics.checkNotNullParameter(function4, "onSelectionChanged");
            this.onSelectionChanged = function4;
            this.choiceContainer = (LinearLayout) surveyQuestionContainerView.findViewById(R.id.apptentive_choice_container);
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder, apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(MultiChoiceQuestionListItem item, int position) {
            int i;
            Intrinsics.checkNotNullParameter(item, "item");
            super.bindView(item, position);
            this.choiceContainer.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(((RecyclerView.ViewHolder) this).itemView.getContext());
            List<Answer> answerChoices = item.getAnswerChoices();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(answerChoices, 10));
            for (final Answer answer : answerChoices) {
                if (item.getAllowMultipleAnswers()) {
                    i = R.layout.apptentive_survey_question_multiselect_choice;
                } else {
                    i = R.layout.apptentive_survey_question_multichoice_choice;
                }
                View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) this.choiceContainer, false);
                View viewFindViewById = item.getAllowMultipleAnswers() ? viewInflate.findViewById(R.id.apptentive_checkbox) : viewInflate.findViewById(R.id.apptentive_radiobutton);
                CompoundButton compoundButton = (CompoundButton) viewFindViewById;
                compoundButton.setText(HtmlWrapper.INSTANCE.linkifiedHTMLString(answer.getTitle()));
                compoundButton.setChecked(answer.isChecked());
                compoundButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton2, boolean z) {
                        MultiChoiceQuestionListItem.ViewHolder.bindView$lambda$2$lambda$0(this.f$0, answer, compoundButton2, z);
                    }
                });
                TextInputLayout textInputLayoutFindViewById = viewInflate.findViewById(R.id.apptentive_other_text_input_layout);
                TextInputEditText textInputEditTextFindViewById = viewInflate.findViewById(R.id.apptentive_other_edit_text);
                if (answer.isTextInputVisible()) {
                    textInputEditTextFindViewById.requestFocusFromTouch();
                }
                Intrinsics.checkNotNullExpressionValue(textInputLayoutFindViewById, "textInputLayout");
                textInputLayoutFindViewById.setVisibility(answer.isTextInputVisible() ? 0 : 8);
                if (answer.isTextInputVisible()) {
                    textInputEditTextFindViewById.requestFocusFromTouch();
                }
                textInputLayoutFindViewById.setHint(answer.getHint());
                textInputEditTextFindViewById.setText(answer.getText());
                Intrinsics.checkNotNullExpressionValue(textInputEditTextFindViewById, "textInputEditText");
                textInputEditTextFindViewById.addTextChangedListener(new TextWatcher() { // from class: apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem$ViewHolder$bindView$lambda$2$$inlined$doAfterTextChanged$1
                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }

                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s) {
                        Function4 function4 = this.this$0.onSelectionChanged;
                        String questionId = this.this$0.getQuestionId();
                        String id = answer.getId();
                        Boolean bool = Boolean.TRUE;
                        String string = s != null ? s.toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        function4.invoke(questionId, id, bool, StringsKt.trim(string).toString());
                    }
                });
                this.choiceContainer.addView(viewInflate);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "compoundButton");
                arrayList.add(new CachedViews(compoundButton, textInputLayoutFindViewById));
            }
            this.cachedViews = arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindView$lambda$2$lambda$0(ViewHolder viewHolder, Answer answer, CompoundButton compoundButton, boolean z) {
            Intrinsics.checkNotNullParameter(viewHolder, "this$0");
            Intrinsics.checkNotNullParameter(answer, "$choice");
            viewHolder.onSelectionChanged.invoke(viewHolder.getQuestionId(), answer.getId(), Boolean.valueOf(z), (Object) null);
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder, apptentive.com.android.ui.ApptentiveViewHolder
        public void updateView(MultiChoiceQuestionListItem item, int position, int changeMask) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.updateView(item, position, changeMask);
            if ((changeMask & 4) != 0) {
                updateSelection(item);
            }
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder
        protected void updateValidationError(String errorMessage) {
            super.updateValidationError(errorMessage);
            List<CachedViews> list = this.cachedViews;
            if (list != null) {
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cachedViews");
                    list = null;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    SetInvalidKt.setInvalid(((CachedViews) it.next()).getTextInputLayout(), errorMessage != null);
                }
            }
        }

        private final void updateSelection(MultiChoiceQuestionListItem item) {
            int i = 0;
            for (Object obj : item.getAnswerChoices()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Answer answer = (Answer) obj;
                List<CachedViews> list = this.cachedViews;
                List<CachedViews> list2 = null;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cachedViews");
                    list = null;
                }
                list.get(i).getCompoundButton().setChecked(answer.isChecked());
                List<CachedViews> list3 = this.cachedViews;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cachedViews");
                    list3 = null;
                }
                list3.get(i).getTextInputLayout().setVisibility(answer.isTextInputVisible() ? 0 : 8);
                if (answer.isTextInputVisible()) {
                    List<CachedViews> list4 = this.cachedViews;
                    if (list4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cachedViews");
                    } else {
                        list2 = list4;
                    }
                    EditText editText = list2.get(i).getTextInputLayout().getEditText();
                    if (editText != null) {
                        editText.requestFocusFromTouch();
                    }
                }
                i = i2;
            }
        }
    }

    /* JADX INFO: compiled from: MultiChoiceQuestionListItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/MultiChoiceQuestionListItem$CachedViews;", "", "compoundButton", "Landroid/widget/CompoundButton;", "textInputLayout", "Lcom/google/android/material/textfield/TextInputLayout;", "(Landroid/widget/CompoundButton;Lcom/google/android/material/textfield/TextInputLayout;)V", "getCompoundButton", "()Landroid/widget/CompoundButton;", "getTextInputLayout", "()Lcom/google/android/material/textfield/TextInputLayout;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final /* data */ class CachedViews {
        private final CompoundButton compoundButton;
        private final TextInputLayout textInputLayout;

        public static /* synthetic */ CachedViews copy$default(CachedViews cachedViews, CompoundButton compoundButton, TextInputLayout textInputLayout, int i, Object obj) {
            if ((i & 1) != 0) {
                compoundButton = cachedViews.compoundButton;
            }
            if ((i & 2) != 0) {
                textInputLayout = cachedViews.textInputLayout;
            }
            return cachedViews.copy(compoundButton, textInputLayout);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CompoundButton getCompoundButton() {
            return this.compoundButton;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextInputLayout getTextInputLayout() {
            return this.textInputLayout;
        }

        public final CachedViews copy(CompoundButton compoundButton, TextInputLayout textInputLayout) {
            Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
            Intrinsics.checkNotNullParameter(textInputLayout, "textInputLayout");
            return new CachedViews(compoundButton, textInputLayout);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedViews)) {
                return false;
            }
            CachedViews cachedViews = (CachedViews) other;
            return Intrinsics.areEqual(this.compoundButton, cachedViews.compoundButton) && Intrinsics.areEqual(this.textInputLayout, cachedViews.textInputLayout);
        }

        public int hashCode() {
            return (this.compoundButton.hashCode() * 31) + this.textInputLayout.hashCode();
        }

        public String toString() {
            return "CachedViews(compoundButton=" + this.compoundButton + ", textInputLayout=" + this.textInputLayout + ')';
        }

        public CachedViews(CompoundButton compoundButton, TextInputLayout textInputLayout) {
            Intrinsics.checkNotNullParameter(compoundButton, "compoundButton");
            Intrinsics.checkNotNullParameter(textInputLayout, "textInputLayout");
            this.compoundButton = compoundButton;
            this.textInputLayout = textInputLayout;
        }

        public final CompoundButton getCompoundButton() {
            return this.compoundButton;
        }

        public final TextInputLayout getTextInputLayout() {
            return this.textInputLayout;
        }
    }
}
