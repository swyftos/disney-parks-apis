package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.ui.ApptentiveViewHolder;
import apptentive.com.android.ui.ListViewItem;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SurveyIntroductionPageItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0013B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0014"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "introduction", "", "disclaimer", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisclaimer", "()Ljava/lang/String;", "getIntroduction", "equals", "", "other", "", "getChangePayloadMask", "", "oldItem", "Lapptentive/com/android/ui/ListViewItem;", "hashCode", "toString", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyIntroductionPageItem extends SurveyListItem {
    private final String disclaimer;
    private final String introduction;

    @Override // apptentive.com.android.ui.ListViewItem
    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return 0;
    }

    public final String getDisclaimer() {
        return this.disclaimer;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyIntroductionPageItem(String str, String str2) {
        super("introduction", SurveyListItem.Type.Introduction);
        Intrinsics.checkNotNullParameter(str, "introduction");
        Intrinsics.checkNotNullParameter(str2, "disclaimer");
        this.introduction = str;
        this.disclaimer = str2;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyIntroductionPageItem) || !super.equals(other)) {
            return false;
        }
        SurveyIntroductionPageItem surveyIntroductionPageItem = (SurveyIntroductionPageItem) other;
        return Intrinsics.areEqual(this.introduction, surveyIntroductionPageItem.introduction) && Intrinsics.areEqual(this.disclaimer, surveyIntroductionPageItem.disclaimer);
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        return (((super.hashCode() * 31) + this.introduction.hashCode()) * 31) + this.disclaimer.hashCode();
    }

    public String toString() {
        return SurveyIntroductionPageItem.class.getSimpleName() + "(introduction=" + this.introduction + ", disclaimer=" + this.disclaimer + ')';
    }

    /* JADX INFO: compiled from: SurveyIntroductionPageItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem$ViewHolder;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "disclaimerView", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "introductionView", "bindView", "", "item", "position", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends ApptentiveViewHolder<SurveyIntroductionPageItem> {
        private final MaterialTextView disclaimerView;
        private final MaterialTextView introductionView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.introductionView = view.findViewById(R.id.apptentive_survey_introduction);
            this.disclaimerView = view.findViewById(R.id.apptentive_survey_disclaimer);
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(SurveyIntroductionPageItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            MaterialTextView materialTextView = this.introductionView;
            HtmlWrapper htmlWrapper = HtmlWrapper.INSTANCE;
            materialTextView.setText(htmlWrapper.linkifiedHTMLString(item.getIntroduction()));
            this.disclaimerView.setText(htmlWrapper.linkifiedHTMLString(item.getDisclaimer()));
            if (StringsKt.isBlank(item.getIntroduction())) {
                this.introductionView.setImportantForAccessibility(2);
            }
            if (StringsKt.isBlank(item.getDisclaimer())) {
                this.disclaimerView.setImportantForAccessibility(2);
            }
            try {
                if (StringUtilsKt.containsLinks(this.introductionView.getText().toString())) {
                    this.introductionView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                if (StringUtilsKt.containsLinks(this.disclaimerView.getText().toString())) {
                    this.disclaimerView.setMovementMethod(LinkMovementMethod.getInstance());
                }
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getSURVEY(), "Couldn't add linkify to survey introduction or disclaimer text", e);
            }
        }
    }
}
