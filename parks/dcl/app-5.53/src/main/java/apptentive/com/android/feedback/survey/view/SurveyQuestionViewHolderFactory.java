package apptentive.com.android.feedback.survey.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem;
import apptentive.com.android.ui.ViewHolderFactory;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyQuestionViewHolderFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/survey/view/SurveyQuestionViewHolderFactory;", "Lapptentive/com/android/ui/ViewHolderFactory;", "layoutId", "", "isPaged", "", "viewHolderCreator", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "(IZLkotlin/jvm/functions/Function1;)V", "createItemView", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "createViewHolder", "itemView", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyQuestionViewHolderFactory implements ViewHolderFactory {
    private final boolean isPaged;
    private final int layoutId;
    private final Function1<SurveyQuestionContainerView, SurveyQuestionListItem.ViewHolder<?>> viewHolderCreator;

    /* JADX WARN: Multi-variable type inference failed */
    public SurveyQuestionViewHolderFactory(int i, boolean z, Function1<? super SurveyQuestionContainerView, ? extends SurveyQuestionListItem.ViewHolder<?>> function1) {
        Intrinsics.checkNotNullParameter(function1, "viewHolderCreator");
        this.layoutId = i;
        this.isPaged = z;
        this.viewHolderCreator = function1;
    }

    @Override // apptentive.com.android.ui.ViewHolderFactory
    public View createItemView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "parent.context");
        SurveyQuestionContainerView surveyQuestionContainerView = new SurveyQuestionContainerView(context, null, 0, this.isPaged);
        surveyQuestionContainerView.setAnswerView(this.layoutId);
        return surveyQuestionContainerView;
    }

    @Override // apptentive.com.android.ui.ViewHolderFactory
    public SurveyQuestionListItem.ViewHolder<?> createViewHolder(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        return (SurveyQuestionListItem.ViewHolder) this.viewHolderCreator.invoke((SurveyQuestionContainerView) itemView);
    }
}
