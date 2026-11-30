package com.disney.wdpro.dine.mvvm.modify.search.di;

import androidx.lifecycle.v1;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardAccessibilityDA;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredDelegateAdapter;
import com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.CenteredTextAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.CenteredTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.EmptyViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.LoaderWithTextAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.LoaderWithTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.SimpleTextViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.StepperNumberPickerViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.SubtitleViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.TimePickerViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.WarningMessageAccessibilityViewBinder;
import com.disney.wdpro.dine.mvvm.common.binder.WarningMessageViewBinder;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationFragment;
import com.disney.wdpro.dine.mvvm.modify.search.ModifyReservationViewModel;
import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyContextResources;
import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.view.TimeSliderAdapter;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.recyclerview.a;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2!\b\u0001\u0010\b\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006¢\u0006\u0002\b\u00070\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0018\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0012H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$0\u0012H\u0007¢\u0006\u0004\b%\u0010\u001dJ\u001f\u0010(\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u0012H\u0007¢\u0006\u0004\b,\u0010\u001dJ3\u00100\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.0\u00122\u0006\u0010\u0017\u001a\u00020/H\u0007¢\u0006\u0004\b0\u00101J'\u00104\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0006\u0010\u0015\u001a\u0002022\u0006\u0010\u0017\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J3\u00109\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002070\u00122\u0006\u0010\u0017\u001a\u000208H\u0007¢\u0006\u0004\b9\u0010:J+\u0010=\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0\u0012H\u0007¢\u0006\u0004\b=\u0010\u001dJ3\u0010A\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020?0\u00122\u0006\u0010\u0017\u001a\u00020@H\u0007¢\u0006\u0004\bA\u0010BJ+\u0010E\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020D0\u0012H\u0007¢\u0006\u0004\bE\u0010\u001d¨\u0006G"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/di/ModifyReservationModule;", "", "<init>", "()V", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "providesModifyReservationAdapter", "(Ljava/util/Map;)Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyContextResources;", "impl", "Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "providesModifyResources", "(Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyContextResources;)Lcom/disney/wdpro/dine/mvvm/modify/search/resources/ModifyResources;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$Model;", "delegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerAccessibilityViewBinder;", "accessibilityDelegateAdapter", "provideStepperDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Model;", "provideCalendarDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", "provideCalendarConfiguration", "(Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/dine/mvvm/common/binder/CalendarViewBinder$Configuration;", "Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/TimePickerViewBinder$Model;", "provideTimePickerDelegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;", "horizontalGrayLineDA", "provideGrayLineDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/SubtitleViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/SubtitleViewBinder$Model;", "provideSubtitleDelegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextAccessibilityViewBinder;", "provideLoaderWithTextDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/binder/LoaderWithTextAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardAccessibilityDA;", "provideSearchResultCardDA", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardAccessibilityDA;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CenteredTextViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CenteredTextViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/common/binder/CenteredTextAccessibilityViewBinder;", "provideCenteredTextDelegateAdapter", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/binder/CenteredTextAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/EmptyViewBinder$Model;", "provideEmptyDelegateAdapter", "Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageViewBinder$Model;", "Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageAccessibilityViewBinder;", "provideWarningMessageViewBinder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;Lcom/disney/wdpro/dine/mvvm/common/binder/WarningMessageAccessibilityViewBinder;)Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/binder/SimpleTextViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/binder/SimpleTextViewBinder$Model;", "provideSimpleTextViewDelegateAdapter", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyReservationModule {

    @NotNull
    public static final String ADAPTER = "MODIFY_RESERVATION_ADAPTER";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DELEGATE_ADAPTER_MAP = "MODIFY_RESERVATION_ADAPTER_MAP";

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00158\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/search/di/ModifyReservationModule$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;", "fragment", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationViewModel;", "factory", "Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "provideCalendarListener", "(Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/support/calendar/DisneyCalendarView$e;", "Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;", "provideStepperListener", "(Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/common/binder/StepperNumberPickerViewBinder$ClickListener;", "Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "provideTimePickerListener", "(Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/view/TimeSliderAdapter$OnTimeClickedListener;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "provideSearchResultCardListener", "(Lcom/disney/wdpro/dine/mvvm/modify/search/ModifyReservationFragment;Lcom/disney/wdpro/fnb/commons/k;)Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "", "DELEGATE_ADAPTER_MAP", "Ljava/lang/String;", "ADAPTER", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModifyReservationModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifyReservationModule.kt\ncom/disney/wdpro/dine/mvvm/modify/search/di/ModifyReservationModule$Companion\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,244:1\n13#2,3:245\n16#2:249\n13#2,3:250\n16#2:254\n13#2,3:255\n16#2:259\n13#2,3:260\n16#2:264\n13#3:248\n13#3:253\n13#3:258\n13#3:263\n*S KotlinDebug\n*F\n+ 1 ModifyReservationModule.kt\ncom/disney/wdpro/dine/mvvm/modify/search/di/ModifyReservationModule$Companion\n*L\n59#1:245,3\n59#1:249\n64#1:250,3\n64#1:254\n69#1:255,3\n69#1:259\n75#1:260,3\n75#1:264\n59#1:248\n64#1:253\n69#1:258\n75#1:263\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Named(CalendarViewBinder.NAMED_CALENDAR_LISTENER)
        @NotNull
        public final DisneyCalendarView.e provideCalendarListener(@NotNull ModifyReservationFragment fragment, @NotNull k<ModifyReservationViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyReservationViewModel.class);
        }

        @NotNull
        public final SearchResultCardDA.ActionListener provideSearchResultCardListener(@NotNull ModifyReservationFragment fragment, @NotNull k<ModifyReservationViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyReservationViewModel.class);
        }

        @NotNull
        public final StepperNumberPickerViewBinder.ClickListener provideStepperListener(@NotNull ModifyReservationFragment fragment, @NotNull k<ModifyReservationViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyReservationViewModel.class);
        }

        @NotNull
        public final TimeSliderAdapter.OnTimeClickedListener provideTimePickerListener(@NotNull ModifyReservationFragment fragment, @NotNull k<ModifyReservationViewModel> factory) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(factory, "factory");
            return v1.d(fragment, factory).a(ModifyReservationViewModel.class);
        }

        private Companion() {
        }
    }

    @NotNull
    public final CalendarViewBinder.Configuration provideCalendarConfiguration(@NotNull x time) {
        Intrinsics.checkNotNullParameter(time, DineCrashHelper.DINE_RESERVATION_TIME);
        return new CalendarViewBinder.Configuration(time) { // from class: com.disney.wdpro.dine.mvvm.modify.search.di.ModifyReservationModule.provideCalendarConfiguration.1
            private final boolean dayModeOn;
            private final TimeZone timeZone;

            {
                TimeZone timeZoneF = time.F();
                Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                this.timeZone = timeZoneF;
                this.dayModeOn = true;
            }

            @Override // com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder.Configuration
            public boolean getDayModeOn() {
                return this.dayModeOn;
            }

            @Override // com.disney.wdpro.dine.mvvm.common.binder.CalendarViewBinder.Configuration
            public TimeZone getTimeZone() {
                return this.timeZone;
            }
        };
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCalendarDelegateAdapter(@NotNull WiredDelegateAdapter<CalendarViewBinder, CalendarViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideCenteredTextDelegateAdapter(@NotNull WiredDelegateAdapter<CenteredTextViewBinder, CenteredTextViewBinder.Model> delegateAdapter, @NotNull CenteredTextAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideEmptyDelegateAdapter(@NotNull WiredDelegateAdapter<EmptyViewBinder, EmptyViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideGrayLineDelegateAdapter(@NotNull HorizontalGrayLineDA horizontalGrayLineDA) {
        Intrinsics.checkNotNullParameter(horizontalGrayLineDA, "horizontalGrayLineDA");
        return horizontalGrayLineDA;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideLoaderWithTextDelegateAdapter(@NotNull WiredDelegateAdapter<LoaderWithTextViewBinder, LoaderWithTextViewBinder.Model> delegateAdapter, @NotNull LoaderWithTextAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSearchResultCardDA(@NotNull SearchResultCardDA delegateAdapter, @NotNull SearchResultCardAccessibilityDA accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSimpleTextViewDelegateAdapter(@NotNull WiredDelegateAdapter<SimpleTextViewBinder, SimpleTextViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideStepperDelegateAdapter(@NotNull WiredDelegateAdapter<StepperNumberPickerViewBinder, StepperNumberPickerViewBinder.Model> delegateAdapter, @NotNull StepperNumberPickerAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideSubtitleDelegateAdapter(@NotNull WiredDelegateAdapter<SubtitleViewBinder, SubtitleViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideTimePickerDelegateAdapter(@NotNull WiredDelegateAdapter<TimePickerViewBinder, TimePickerViewBinder.Model> delegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        return delegateAdapter;
    }

    @Named(DELEGATE_ADAPTER_MAP)
    @NotNull
    public final c<?, ?> provideWarningMessageViewBinder(@NotNull WiredDelegateAdapter<WarningMessageViewBinder, WarningMessageViewBinder.Model> delegateAdapter, @NotNull WarningMessageAccessibilityViewBinder accessibilityDelegateAdapter) {
        Intrinsics.checkNotNullParameter(delegateAdapter, "delegateAdapter");
        Intrinsics.checkNotNullParameter(accessibilityDelegateAdapter, "accessibilityDelegateAdapter");
        return new a(delegateAdapter, accessibilityDelegateAdapter);
    }

    @Named(ADAPTER)
    @NotNull
    public final e<g> providesModifyReservationAdapter(@Named(DELEGATE_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        return new e<>(map);
    }

    @NotNull
    public final ModifyResources providesModifyResources(@NotNull ModifyContextResources impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }
}
