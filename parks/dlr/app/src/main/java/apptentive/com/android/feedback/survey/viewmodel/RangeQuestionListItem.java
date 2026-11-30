package apptentive.com.android.feedback.survey.viewmodel;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import apptentive.com.android.feedback.survey.R;
import apptentive.com.android.feedback.survey.view.SurveyQuestionContainerView;
import com.google.android.material.slider.Slider;
import com.google.android.material.textview.MaterialTextView;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cBa\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\rJ\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001d"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/RangeQuestionListItem;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem;", "id", "", NotificationUtils.TITLE_DEFAULT, "min", "", "max", "instructions", "validationError", "minLabel", "maxLabel", "selectedIndex", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getMax", "()I", "getMaxLabel", "()Ljava/lang/String;", "getMin", "getMinLabel", "getSelectedIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "equals", "", "other", "", "hashCode", "ViewHolder", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RangeQuestionListItem extends SurveyQuestionListItem {
    private final int max;

    @Nullable
    private final String maxLabel;
    private final int min;

    @Nullable
    private final String minLabel;

    @Nullable
    private final Integer selectedIndex;

    public /* synthetic */ RangeQuestionListItem(String str, String str2, int i, int i2, String str3, String str4, String str5, String str6, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : num);
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.m
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RangeQuestionListItem) || !super.equals(other)) {
            return false;
        }
        RangeQuestionListItem rangeQuestionListItem = (RangeQuestionListItem) other;
        return this.min == rangeQuestionListItem.min && this.max == rangeQuestionListItem.max && Intrinsics.areEqual(this.minLabel, rangeQuestionListItem.minLabel) && Intrinsics.areEqual(this.maxLabel, rangeQuestionListItem.maxLabel) && Intrinsics.areEqual(this.selectedIndex, rangeQuestionListItem.selectedIndex);
    }

    public final int getMax() {
        return this.max;
    }

    @Nullable
    public final String getMaxLabel() {
        return this.maxLabel;
    }

    public final int getMin() {
        return this.min;
    }

    @Nullable
    public final String getMinLabel() {
        return this.minLabel;
    }

    @Nullable
    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem, apptentive.com.android.ui.m
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.min) * 31) + this.max) * 31;
        String str = this.minLabel;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.maxLabel;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.selectedIndex;
        return iHashCode3 + (num != null ? num.intValue() : 0);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0011*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lapptentive/com/android/feedback/survey/viewmodel/RangeQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/SurveyQuestionListItem$ViewHolder;", "Lapptentive/com/android/feedback/survey/viewmodel/RangeQuestionListItem;", "itemView", "Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;", "onSelectionChanged", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "", "selectedIndex", "", "(Lapptentive/com/android/feedback/survey/view/SurveyQuestionContainerView;Lkotlin/jvm/functions/Function2;)V", "maxLabel", "Lcom/google/android/material/textview/MaterialTextView;", "kotlin.jvm.PlatformType", "minLabel", "rangeSlider", "Lcom/google/android/material/slider/Slider;", "bindView", "item", "position", "getSliderContentDescription", "shortVersion", "", "apptentive-survey_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class ViewHolder extends SurveyQuestionListItem.ViewHolder<RangeQuestionListItem> {
        private final MaterialTextView maxLabel;
        private final MaterialTextView minLabel;
        private final Slider rangeSlider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull SurveyQuestionContainerView surveyQuestionContainerView, @NotNull final Function2<? super String, ? super Integer, Unit> function2) {
            super(surveyQuestionContainerView);
            Intrinsics.checkNotNullParameter(surveyQuestionContainerView, "itemView");
            Intrinsics.checkNotNullParameter(function2, "onSelectionChanged");
            Slider sliderFindViewById = surveyQuestionContainerView.findViewById(R.id.apptentive_range_slider);
            this.rangeSlider = sliderFindViewById;
            this.minLabel = surveyQuestionContainerView.findViewById(R.id.apptentive_min_label);
            this.maxLabel = surveyQuestionContainerView.findViewById(R.id.apptentive_max_label);
            sliderFindViewById.m(new com.google.android.material.slider.a() { // from class: apptentive.com.android.feedback.survey.viewmodel.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final void a(Slider slider, float f, boolean z) {
                    RangeQuestionListItem.ViewHolder._init_$lambda$0(function2, this, slider, f, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(Function2 function2, ViewHolder viewHolder, Slider slider, float f, boolean z) {
            Intrinsics.checkNotNullParameter(function2, "$onSelectionChanged");
            Intrinsics.checkNotNullParameter(viewHolder, "this$0");
            Intrinsics.checkNotNullParameter(slider, "slider");
            if (z) {
                function2.invoke(viewHolder.getQuestionId(), Integer.valueOf((int) f));
                slider.setContentDescription(viewHolder.getSliderContentDescription(true));
            }
        }

        private final String getSliderContentDescription(boolean shortVersion) {
            if (shortVersion) {
                String string = ((RecyclerView.g0) this).itemView.getResources().getString(R.string.slider_description_short, String.valueOf((int) this.rangeSlider.getValue()));
                Intrinsics.checkNotNullExpressionValue(string, "itemView.resources.getSt….toString()\n            )");
                return string;
            }
            String string2 = ((RecyclerView.g0) this).itemView.getResources().getString(R.string.slider_description, this.minLabel.getText(), this.maxLabel.getText());
            Intrinsics.checkNotNullExpressionValue(string2, "itemView.resources.getSt…xLabel.text\n            )");
            return string2;
        }

        @Override // apptentive.com.android.feedback.survey.viewmodel.SurveyQuestionListItem.ViewHolder, apptentive.com.android.ui.g
        public void bindView(@NotNull RangeQuestionListItem item, int position) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bindView(item, position);
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "itemView.resources");
            MaterialTextView materialTextView = this.minLabel;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = resources.getString(R.string.range_min_label);
            Intrinsics.checkNotNullExpressionValue(string, "res.getString(R.string.range_min_label)");
            Integer numValueOf = Integer.valueOf(item.getMin());
            String minLabel = item.getMinLabel();
            if (minLabel == null) {
                minLabel = resources.getString(R.string.min_range_label_default);
                Intrinsics.checkNotNullExpressionValue(minLabel, "res.getString(R.string.min_range_label_default)");
            }
            String str = String.format(string, Arrays.copyOf(new Object[]{numValueOf, minLabel}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            materialTextView.setText(str);
            MaterialTextView materialTextView2 = this.maxLabel;
            String string2 = resources.getString(R.string.range_max_label);
            Intrinsics.checkNotNullExpressionValue(string2, "res.getString(R.string.range_max_label)");
            Integer numValueOf2 = Integer.valueOf(item.getMax());
            String maxLabel = item.getMaxLabel();
            if (maxLabel == null) {
                maxLabel = resources.getString(R.string.max_range_label_default);
                Intrinsics.checkNotNullExpressionValue(maxLabel, "res.getString(R.string.max_range_label_default)");
            }
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{numValueOf2, maxLabel}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
            materialTextView2.setText(str2);
            this.rangeSlider.setValueFrom(item.getMin());
            this.rangeSlider.setValueTo(item.getMax());
            this.rangeSlider.setStepSize(1.0f);
            if (item.getSelectedIndex() != null) {
                this.rangeSlider.setValue(item.getSelectedIndex().intValue());
            } else {
                this.rangeSlider.setValue(item.getMin());
            }
            this.rangeSlider.setContentDescription(getSliderContentDescription(false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeQuestionListItem(@NotNull String str, @NotNull String str2, int i, int i2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num) {
        super(str, SurveyListItem.Type.RangeQuestion, str2, str3, str4);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, NotificationUtils.TITLE_DEFAULT);
        this.min = i;
        this.max = i2;
        this.minLabel = str5;
        this.maxLabel = str6;
        this.selectedIndex = num;
    }
}
