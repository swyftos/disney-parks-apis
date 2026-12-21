package apptentive.com.android.feedback.survey.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveySegmentedProgressBar.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/feedback/survey/view/SurveySegmentedProgressBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "currentIcon", "Landroid/graphics/drawable/Drawable;", "nextIcon", "previousIcon", "progressBar", "setSegmentCount", "", "count", "", "updateProgress", "currentQuestion", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SurveySegmentedProgressBar extends LinearLayout {
    private Drawable currentIcon;
    private Drawable nextIcon;
    private Drawable previousIcon;
    private final LinearLayout progressBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveySegmentedProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.apptentive_survey_segmented_progress_bar, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.apptentive_progress_bar_pill_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.appten…progress_bar_pill_layout)");
        this.progressBar = (LinearLayout) viewFindViewById;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.apptentiveProgressBarPreviousIcon, R.attr.apptentiveProgressBarCurrentIcon, R.attr.apptentiveProgressBarNextIcon});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…n\n            )\n        )");
        try {
            this.previousIcon = typedArrayObtainStyledAttributes.getDrawable(0);
            this.currentIcon = typedArrayObtainStyledAttributes.getDrawable(1);
            this.nextIcon = typedArrayObtainStyledAttributes.getDrawable(2);
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error loading progress bar icons. Reverting to default", e);
            this.previousIcon = AppCompatResources.getDrawable(context, R.drawable.apptentive_pill_previous);
            this.currentIcon = AppCompatResources.getDrawable(context, R.drawable.apptentive_pill_current);
            this.nextIcon = AppCompatResources.getDrawable(context, R.drawable.apptentive_pill_next);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ SurveySegmentedProgressBar(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void setSegmentCount(int count) {
        ViewGroup.LayoutParams layoutParams = this.progressBar.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = 350 / count;
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.setMarginEnd(i);
        this.progressBar.setLayoutParams(marginLayoutParams);
        for (int i2 = 0; i2 < count; i2++) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.apptentive_survey_segmented_progress_bar_item, (ViewGroup) this.progressBar, false);
            viewInflate.setBackground(this.nextIcon);
            this.progressBar.addView(viewInflate);
        }
    }

    public final void updateProgress(int currentQuestion) {
        if (currentQuestion < 0) {
            return;
        }
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(300L);
        TransitionManager.beginDelayedTransition(this.progressBar, changeBounds);
        if (currentQuestion > 0) {
            for (int i = 0; i < currentQuestion; i++) {
                this.progressBar.getChildAt(i).setBackground(this.previousIcon);
            }
        }
        this.progressBar.getChildAt(currentQuestion).setBackground(this.currentIcon);
    }
}
