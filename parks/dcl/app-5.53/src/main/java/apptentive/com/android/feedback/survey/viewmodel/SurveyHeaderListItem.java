package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.ApptentiveViewHolder;
import apptentive.com.android.ui.ListViewItem;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyHeaderListItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "instructions", "", "(Ljava/lang/String;)V", "getInstructions", "()Ljava/lang/String;", "equals", "", "other", "", "getChangePayloadMask", "", "oldItem", "Lapptentive/com/android/ui/ListViewItem;", "hashCode", "toString", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyHeaderListItem extends SurveyListItem {
    private final String instructions;

    @Override // apptentive.com.android.ui.ListViewItem
    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return 0;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyHeaderListItem(String str) {
        super("header", SurveyListItem.Type.Header);
        Intrinsics.checkNotNullParameter(str, "instructions");
        this.instructions = str;
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SurveyHeaderListItem) && super.equals(other) && Intrinsics.areEqual(this.instructions, ((SurveyHeaderListItem) other).instructions);
    }

    @Override // apptentive.com.android.ui.ListViewItem
    public int hashCode() {
        return (super.hashCode() * 31) + this.instructions.hashCode();
    }

    public String toString() {
        return SurveyHeaderListItem.class.getSimpleName() + "(instructions=" + this.instructions + ')';
    }

    /* JADX INFO: compiled from: SurveyHeaderListItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0016R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem$ViewHolder;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "introductionView", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "bindView", "", "item", "position", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends ApptentiveViewHolder<SurveyHeaderListItem> {
        private final MaterialTextView introductionView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.introductionView = view.findViewById(R.id.apptentive_survey_introduction);
        }

        @Override // apptentive.com.android.ui.ApptentiveViewHolder
        public void bindView(SurveyHeaderListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.introductionView.setText(HtmlWrapper.INSTANCE.linkifiedHTMLString(item.getInstructions()));
            try {
                this.introductionView.setMovementMethod(LinkMovementMethod.getInstance());
            } catch (Exception e) {
                Log.e(LogTags.INSTANCE.getSURVEY(), "Couldn't add linkify to survey introduction text", e);
            }
        }
    }
}
