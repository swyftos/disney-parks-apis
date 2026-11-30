package apptentive.com.android.feedback.survey.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem;
import apptentive.com.android.ui.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R$\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/survey/view/SurveyQuestionViewHolderFactory;", "Lapptentive/com/android/ui/p;", "", "layoutId", "", "isPaged", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "viewHolderCreator", "<init>", "(IZLkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "createItemView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "itemView", "createViewHolder", "(Landroid/view/View;)Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "I", "Z", "Lkotlin/jvm/functions/Function1;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyQuestionViewHolderFactory implements p {
    private final boolean isPaged;
    private final int layoutId;

    @NotNull
    private final Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>> viewHolderCreator;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyQuestionViewHolderFactory(int i, boolean z, @NotNull Function1<? super SurveyQuestionContainerView, ? extends SurveyQuestionListItem.ViewHolder<?>> function1) {
        Intrinsics.checkNotNullParameter(function1, "viewHolderCreator");
        this.layoutId = i;
        this.isPaged = z;
        this.viewHolderCreator = function1;
    }

    @Override // apptentive.com.android.ui.p
    @NotNull
    public View createItemView(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        SurveyQuestionContainerView surveyQuestionContainerView = new SurveyQuestionContainerView(context, null, 0, this.isPaged);
        surveyQuestionContainerView.setAnswerView(this.layoutId);
        return surveyQuestionContainerView;
    }

    @Override // apptentive.com.android.ui.p
    @NotNull
    public SurveyQuestionListItem.ViewHolder<?> createViewHolder(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (SurveyQuestionListItem.ViewHolder) this.viewHolderCreator.invoke((SurveyQuestionContainerView) itemView);
    }
}
