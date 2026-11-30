package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.g;
import apptentive.com.android.ui.m;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "", "instructions", "<init>", "(Ljava/lang/String;)V", "Lapptentive/com/android/ui/m;", "oldItem", "", "getChangePayloadMask", "(Lapptentive/com/android/ui/m;)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getInstructions", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyHeaderListItem extends SurveyListItem {

    @NotNull
    private final String instructions;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u000f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem$ViewHolder;", "Lapptentive/com/android/ui/g;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "item", "", "position", "", "bindView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyHeaderListItem;I)V", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "introductionView", "Lcom/google/android/material/textview/MaterialTextView;", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends g<SurveyHeaderListItem> {
        private final MaterialTextView introductionView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.introductionView = view.findViewById(R.id.apptentive_survey_introduction);
        }

        @Override // apptentive.com.android.ui.g
        public void bindView(@NotNull SurveyHeaderListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.introductionView.setText(HtmlWrapper.INSTANCE.linkifiedHTMLString(item.getInstructions()));
            try {
                this.introductionView.setMovementMethod(LinkMovementMethod.getInstance());
            } catch (Exception e) {
                fb.d.e(fb.g.a.B(), "Couldn't add linkify to survey introduction text", e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveyHeaderListItem(@NotNull String str) {
        super("header", SurveyListItem.Type.Header);
        Intrinsics.checkNotNullParameter(str, "instructions");
        this.instructions = str;
    }

    @Override // apptentive.com.android.ui.m
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SurveyHeaderListItem) && super.equals(other) && Intrinsics.areEqual(this.instructions, ((SurveyHeaderListItem) other).instructions);
    }

    @Override // apptentive.com.android.ui.m
    public int getChangePayloadMask(@NotNull m oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return 0;
    }

    @NotNull
    public final String getInstructions() {
        return this.instructions;
    }

    @Override // apptentive.com.android.ui.m
    public int hashCode() {
        return (super.hashCode() * 31) + this.instructions.hashCode();
    }

    @NotNull
    public String toString() {
        return SurveyHeaderListItem.class.getSimpleName() + "(instructions=" + this.instructions + ')';
    }
}
