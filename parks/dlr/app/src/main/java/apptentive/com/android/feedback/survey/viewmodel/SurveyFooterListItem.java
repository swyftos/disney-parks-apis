package apptentive.com.android.feedback.survey.viewmodel;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Toast;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.ui.g;
import apptentive.com.android.ui.m;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyListItem;", "", "buttonTitle", "disclaimerText", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "messageState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;)V", "Lapptentive/com/android/ui/m;", "oldItem", "", "getChangePayloadMask", "(Lapptentive/com/android/ui/m;)I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getButtonTitle", "getDisclaimerText", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "getMessageState", "()Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "Companion", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveyFooterListItem extends SurveyListItem {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MASK_MESSAGE_STATE = 1;

    @Nullable
    private final String buttonTitle;

    @Nullable
    private final String disclaimerText;

    @Nullable
    private final SurveySubmitMessageState messageState;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem$Companion;", "", "()V", "MASK_MESSAGE_STATE", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u001c\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\n \u0018*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\n \u0018*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem$ViewHolder;", "Lapptentive/com/android/ui/g;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;", "Landroid/view/View;", "itemView", "Lkotlin/Function0;", "", "submitCallback", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;", "messageState", "updateMessageState", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveySubmitMessageState;)V", "item", "", "position", "bindView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;I)V", "changeMask", "updateView", "(Lapptentive/com/android/feedback/survey/viewmodel/SurveyFooterListItem;II)V", "Lkotlin/jvm/functions/Function0;", "Lcom/google/android/material/button/MaterialButton;", "kotlin.jvm.PlatformType", "submitButton", "Lcom/google/android/material/button/MaterialButton;", "Lcom/google/android/material/textview/MaterialTextView;", "errorMessageView", "Lcom/google/android/material/textview/MaterialTextView;", "disclaimerTextView", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends g<SurveyFooterListItem> {
        private final MaterialTextView disclaimerTextView;
        private final MaterialTextView errorMessageView;
        private final MaterialButton submitButton;

        @NotNull
        private final Function0<Unit> submitCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view, @NotNull Function0<Unit> function0) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(function0, "submitCallback");
            this.submitCallback = function0;
            MaterialButton materialButtonFindViewById = view.findViewById(R.id.apptentive_submit_button);
            this.submitButton = materialButtonFindViewById;
            this.errorMessageView = view.findViewById(R.id.apptentive_submit_error_message);
            this.disclaimerTextView = view.findViewById(R.id.apptentive_disclaimer_text);
            materialButtonFindViewById.setOnClickListener(new View.OnClickListener() { // from class: apptentive.com.android.feedback.survey.viewmodel.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SurveyFooterListItem.ViewHolder._init_$lambda$0(this.a, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ViewHolder viewHolder, View view) {
            Intrinsics.checkNotNullParameter(viewHolder, "this$0");
            viewHolder.submitCallback.invoke();
        }

        private final void updateMessageState(SurveySubmitMessageState messageState) {
            if (messageState == null) {
                this.errorMessageView.setVisibility(8);
            } else if (messageState.isValid()) {
                Toast.makeText(this.errorMessageView.getContext(), HtmlWrapper.INSTANCE.linkifiedHTMLString(messageState.getMessage()), 0).show();
            } else {
                this.errorMessageView.setText(messageState.getMessage());
                this.errorMessageView.setVisibility(0);
            }
        }

        @Override // apptentive.com.android.ui.g
        public void bindView(@NotNull SurveyFooterListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getButtonTitle() != null) {
                this.submitButton.setText(item.getButtonTitle());
            }
            if (item.getDisclaimerText() != null) {
                this.disclaimerTextView.setText(HtmlWrapper.INSTANCE.linkifiedHTMLString(item.getDisclaimerText()));
                this.disclaimerTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            updateMessageState(item.getMessageState());
        }

        @Override // apptentive.com.android.ui.g
        public void updateView(@NotNull SurveyFooterListItem item, int position, int changeMask) {
            Intrinsics.checkNotNullParameter(item, "item");
            if ((changeMask & 1) != 0) {
                updateMessageState(item.getMessageState());
            }
        }
    }

    public /* synthetic */ SurveyFooterListItem(String str, String str2, SurveySubmitMessageState surveySubmitMessageState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : surveySubmitMessageState);
    }

    @Override // apptentive.com.android.ui.m
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyFooterListItem) || !super.equals(other)) {
            return false;
        }
        SurveyFooterListItem surveyFooterListItem = (SurveyFooterListItem) other;
        return Intrinsics.areEqual(this.buttonTitle, surveyFooterListItem.buttonTitle) && Intrinsics.areEqual(this.messageState, surveyFooterListItem.messageState);
    }

    @Nullable
    public final String getButtonTitle() {
        return this.buttonTitle;
    }

    @Override // apptentive.com.android.ui.m
    public int getChangePayloadMask(@NotNull m oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return !Intrinsics.areEqual(this.messageState, ((SurveyFooterListItem) oldItem).messageState) ? 1 : 0;
    }

    @Nullable
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    @Nullable
    public final SurveySubmitMessageState getMessageState() {
        return this.messageState;
    }

    @Override // apptentive.com.android.ui.m
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.buttonTitle;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        SurveySubmitMessageState surveySubmitMessageState = this.messageState;
        return iHashCode2 + (surveySubmitMessageState != null ? surveySubmitMessageState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return SurveyFooterListItem.class.getSimpleName() + "(buttonTitle=" + this.buttonTitle + ", messageState=" + this.messageState + ')';
    }

    public SurveyFooterListItem(@Nullable String str, @Nullable String str2, @Nullable SurveySubmitMessageState surveySubmitMessageState) {
        super("footer", SurveyListItem.Type.Footer);
        this.buttonTitle = str;
        this.disclaimerText = str2;
        this.messageState = surveySubmitMessageState;
    }
}
