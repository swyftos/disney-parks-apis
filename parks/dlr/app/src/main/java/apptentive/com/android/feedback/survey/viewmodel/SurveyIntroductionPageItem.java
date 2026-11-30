package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.feedback.utils.StringUtilsKt;
import apptentive.com.android.ui.g;
import apptentive.com.android.ui.m;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "", "introduction", "disclaimer", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lapptentive/com/android/ui/m;", "oldItem", "", "getChangePayloadMask", "(Lapptentive/com/android/ui/m;)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getIntroduction", "getDisclaimer", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyIntroductionPageItem extends SurveyListItem {

    @NotNull
    private final String disclaimer;

    @NotNull
    private final String introduction;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem$ViewHolder;", "Lapptentive/com/android/ui/g;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "item", "", "position", "", "bindView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyIntroductionPageItem;I)V", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "introductionView", "Lcom/google/android/material/textview/MaterialTextView;", "disclaimerView", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends g<SurveyIntroductionPageItem> {
        private final MaterialTextView disclaimerView;
        private final MaterialTextView introductionView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.introductionView = view.findViewById(R.id.apptentive_survey_introduction);
            this.disclaimerView = view.findViewById(R.id.apptentive_survey_disclaimer);
        }

        @Override // apptentive.com.android.ui.g
        public void bindView(@NotNull SurveyIntroductionPageItem item, int position) {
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
                fb.d.e(fb.g.a.B(), "Couldn't add linkify to survey introduction or disclaimer text", e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyIntroductionPageItem(@NotNull String str, @NotNull String str2) {
        super("introduction", SurveyListItem.Type.Introduction);
        Intrinsics.checkNotNullParameter(str, "introduction");
        Intrinsics.checkNotNullParameter(str2, "disclaimer");
        this.introduction = str;
        this.disclaimer = str2;
    }

    @Override // apptentive.com.android.ui.m
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyIntroductionPageItem) || !super.equals(other)) {
            return false;
        }
        SurveyIntroductionPageItem surveyIntroductionPageItem = (SurveyIntroductionPageItem) other;
        return Intrinsics.areEqual(this.introduction, surveyIntroductionPageItem.introduction) && Intrinsics.areEqual(this.disclaimer, surveyIntroductionPageItem.disclaimer);
    }

    @Override // apptentive.com.android.ui.m
    public int getChangePayloadMask(@NotNull m oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return 0;
    }

    @NotNull
    public final String getDisclaimer() {
        return this.disclaimer;
    }

    @NotNull
    public final String getIntroduction() {
        return this.introduction;
    }

    @Override // apptentive.com.android.ui.m
    public int hashCode() {
        return (((super.hashCode() * 31) + this.introduction.hashCode()) * 31) + this.disclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return SurveyIntroductionPageItem.class.getSimpleName() + "(introduction=" + this.introduction + ", disclaimer=" + this.disclaimer + ')';
    }
}
