package com.disney.wdpro.recommender.core.fragments;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.databinding.TimeSliderFragmentBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.ui.common.AdjustableTimeSlider;
import com.disney.wdpro.recommender.ui.interfaces.DatePickerActions;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 `2\u00020\u0001:\u0002a`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010A\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>\"\u0004\bC\u0010@R*\u0010E\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010S\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u0011\u0010\\\u001a\u00020Y8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0011\u0010^\u001a\u00020]8F¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "<init>", "()V", "", "setupUI", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onViewStateRestored", "(Landroid/os/Bundle;)V", "", "minStartTime", "maxEndTime", "selectionStartTime", "selectionEndTime", "initializeTimeSlider", "(JJLjava/lang/Long;Ljava/lang/Long;)V", "Lcom/disney/wdpro/recommender/databinding/TimeSliderFragmentBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/TimeSliderFragmentBinding;", "binding", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ljava/util/Date;", RecommenderConstants.SELECTED_DATE, "Ljava/util/Date;", "getSelectedDate", "()Ljava/util/Date;", "setSelectedDate", "(Ljava/util/Date;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "actions", "Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;", "setActions", "(Lcom/disney/wdpro/recommender/ui/interfaces/DatePickerActions;)V", "Ljava/util/Calendar;", "startDate", "Ljava/util/Calendar;", "getStartDate", "()Ljava/util/Calendar;", "setStartDate", "(Ljava/util/Calendar;)V", RecommenderConstants.END_DATE, "getEndDate", "setEndDate", "", "dateCalendars", "Ljava/util/List;", "getDateCalendars", "()Ljava/util/List;", "setDateCalendars", "(Ljava/util/List;)V", "", "totalEntitlementDays", "I", "getTotalEntitlementDays", "()I", "setTotalEntitlementDays", "(I)V", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;", "timeSliderInterface", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;", "getTimeSliderInterface", "()Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;", "setTimeSliderInterface", "(Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;)V", "Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "getTimeSlider", "()Lcom/disney/wdpro/recommender/ui/common/AdjustableTimeSlider;", "timeSlider", "", "isToggleSelected", "()Z", "Companion", "TimeSliderInterface", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimeSliderFragment extends RecommenderBaseFragment {

    @Nullable
    private DatePickerActions actions;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, TimeSliderFragment$binding$2.INSTANCE);

    @Nullable
    private List<Calendar> dateCalendars;

    @Nullable
    private Calendar endDate;

    @Nullable
    private Date selectedDate;

    @Nullable
    private Calendar startDate;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private TimeSliderInterface timeSliderInterface;
    private int totalEntitlementDays;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(TimeSliderFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/TimeSliderFragmentBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TimeSliderFragment newInstance() {
            return new TimeSliderFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/TimeSliderFragment$TimeSliderInterface;", "", "onToggleChange", "", "isToggleSelected", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TimeSliderInterface {
        void onToggleChange(boolean isToggleSelected);
    }

    private final TimeSliderFragmentBinding getBinding() {
        return (TimeSliderFragmentBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setupUI() throws NoWhenBranchMatchedException {
        TimeSliderFragmentBinding binding = getBinding();
        binding.timeSliderComponentTitle.setText(getRecommenderThemer().getString(MerlinStringType.DateParkTimeSliderTitle));
        binding.timeSliderComponentDetails.setText(getRecommenderThemer().getString(MerlinStringType.DateParkTimeSliderDescription));
        binding.timeSliderComponentDisclaimer.setText(getRecommenderThemer().getString(MerlinStringType.DateParkTimeSliderDisclaimer));
        binding.disclaimerIcon.setText(getRecommenderThemer().getPeptasiaIcon(MerlinIconType.DateParkTimeSliderDisclaimerIcon));
        String string = getRecommenderThemer().getString(MerlinStringType.DateParkTimeSliderIconColor);
        if (!StringsKt.isBlank(string)) {
            binding.disclaimerIcon.setTextColor(Color.parseColor(string));
        }
        String string2 = getRecommenderThemer().getString(MerlinStringType.DateParkTimeSliderBackgroundColor);
        if (!StringsKt.isBlank(string2)) {
            binding.disclaimerIcon.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor(string2)));
        }
        binding.timeSliderContainer.setVisibility(8);
    }

    @Nullable
    public final DatePickerActions getActions() {
        return this.actions;
    }

    @Nullable
    public final List<Calendar> getDateCalendars() {
        return this.dateCalendars;
    }

    @Nullable
    public final Calendar getEndDate() {
        return this.endDate;
    }

    @Nullable
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    @Nullable
    public final Calendar getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final AdjustableTimeSlider getTimeSlider() {
        AdjustableTimeSlider adjustableTimeSlider = getBinding().adjustableTimeSlider;
        Intrinsics.checkNotNullExpressionValue(adjustableTimeSlider, "adjustableTimeSlider");
        return adjustableTimeSlider;
    }

    @Nullable
    public final TimeSliderInterface getTimeSliderInterface() {
        return this.timeSliderInterface;
    }

    public final int getTotalEntitlementDays() {
        return this.totalEntitlementDays;
    }

    public final void initializeTimeSlider(long minStartTime, long maxEndTime, @Nullable Long selectionStartTime, @Nullable Long selectionEndTime) {
        getTimeSlider().initializeTimes(minStartTime, maxEndTime, selectionStartTime, selectionEndTime);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public final boolean isToggleSelected() {
        return true;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.time_slider_fragment, container, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupUI();
    }

    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onViewStateRestored(savedInstanceState);
    }

    public final void setActions(@Nullable DatePickerActions datePickerActions) {
        this.actions = datePickerActions;
    }

    public final void setDateCalendars(@Nullable List<Calendar> list) {
        this.dateCalendars = list;
    }

    public final void setEndDate(@Nullable Calendar calendar) {
        this.endDate = calendar;
    }

    public final void setSelectedDate(@Nullable Date date) {
        this.selectedDate = date;
    }

    public final void setStartDate(@Nullable Calendar calendar) {
        this.startDate = calendar;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setTimeSliderInterface(@Nullable TimeSliderInterface timeSliderInterface) {
        this.timeSliderInterface = timeSliderInterface;
    }

    public final void setTotalEntitlementDays(int i) {
        this.totalEntitlementDays = i;
    }
}
