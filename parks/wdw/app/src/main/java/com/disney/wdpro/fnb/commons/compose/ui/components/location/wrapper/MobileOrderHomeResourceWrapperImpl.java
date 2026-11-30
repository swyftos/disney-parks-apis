package com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.ui.graphics.k0;
import androidx.core.content.a;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b8\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001b\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ/\u0010#\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u0014\u0010.\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001dR\u0014\u00100\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001dR\u0014\u00102\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001dR\u0014\u00104\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u001dR\u0014\u00106\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u001dR\u0014\u00108\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u001dR\u0014\u0010:\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u001dR\u0014\u0010<\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u001dR\u0014\u0010>\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u001dR\u0014\u0010A\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001dR\u0014\u0010E\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u001dR\u0014\u0010G\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010\u001dR\u0014\u0010I\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u001dR\u0014\u0010K\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010\u001dR\u0014\u0010M\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u001dR\u0014\u0010O\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010@¨\u0006P"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapperImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "numberOfFiltersApplied", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCountFiltersParenthesis", "(I)Ljava/lang/String;", "startTime", "endTime", "unitTime", "nextArrivalTimeWindowText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "arrivalTimeWindowInterval", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "count", "getLocationsCount", "locationId", "getHeadingIcon", "(Ljava/lang/String;)Ljava/lang/Integer;", "hexColor", "Landroidx/compose/ui/graphics/i0;", "getHeadingColor-vNxB06k", "(Ljava/lang/String;)J", "getHeadingColor", "getUnavailableText", "()Ljava/lang/String;", "getArrivalWindowNowText", "nameSection", "number", "position", "totalOnList", "getAccessibilityNumbersOfRestaurants", "(Ljava/lang/String;III)Ljava/lang/String;", "name", "getAccessibilityImageMediaStory", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getAsSoonAsPossibleToggle", "asSoonAsPossibleToggle", "getScheduleForLaterToggle", "scheduleForLaterToggle", "getQuickFiltersText", "quickFiltersText", "getQuickFilterAsapNow", "quickFilterAsapNow", "getQuickFilterAsapNearby", "quickFilterAsapNearby", "getQuickFilterSflResorts", "quickFilterSflResorts", "getQuickFilterSflThemeParks", "quickFilterSflThemeParks", "getViewFiltersText", "viewFiltersText", "getHideFiltersText", "hideFiltersText", "getShowListText", "showListText", "getLocationCardImagePlaceHolder", "()I", "locationCardImagePlaceHolder", "getArrivalWindowsNotAvailableAlertIcon", "arrivalWindowsNotAvailableAlertIcon", "getEmptySectionMessage", "emptySectionMessage", "getFreezeArrivalTimeWindowErrorMessage", "freezeArrivalTimeWindowErrorMessage", "getFreezeArrivalWindowErrorCtaText", "freezeArrivalWindowErrorCtaText", "getFreezeArrivalWindowErrorIcon", "freezeArrivalWindowErrorIcon", "getAvailabilityErrorIcon", "availabilityErrorIcon", "getProximityFeetRoundUpMultiple", "proximityFeetRoundUpMultiple", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MobileOrderHomeResourceWrapperImpl implements MobileOrderHomeResourceWrapper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Inject
    public MobileOrderHomeResourceWrapperImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String arrivalTimeWindowInterval(@NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        String string = this.context.getString(R.string.mo_arrival_arrival_window_interval, startTime, endTime);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getAccessibilityImageMediaStory(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String string = this.context.getResources().getString(R.string.mobile_order_home_map_image_media_story, name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getAccessibilityNumbersOfRestaurants(@NotNull String nameSection, int number, int position, int totalOnList) {
        Intrinsics.checkNotNullParameter(nameSection, "nameSection");
        String quantityString = this.context.getResources().getQuantityString(R.plurals.mobile_order_home_section_number_of_restaurants, number, nameSection, Integer.valueOf(number), Integer.valueOf(position + 1), Integer.valueOf(totalOnList));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getArrivalWindowNowText() {
        String string = this.context.getString(R.string.arrival_window_now);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getArrivalWindowsNotAvailableAlertIcon() {
        return "E33A";
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getAsSoonAsPossibleToggle() {
        String string = this.context.getString(R.string.mo_as_soon_as_possible);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getAvailabilityErrorIcon() {
        String string = this.context.getString(R.string.media_story_default_error_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getCountFiltersParenthesis(int numberOfFiltersApplied) {
        String string = this.context.getString(R.string.mo_count_filters_parenthesis, Integer.valueOf(numberOfFiltersApplied));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getEmptySectionMessage() {
        String string = this.context.getString(R.string.mo_list_locations_empty_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getFreezeArrivalTimeWindowErrorMessage() {
        String string = this.context.getString(R.string.opp_dine_arrival_window_error_not_available_time);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getFreezeArrivalWindowErrorCtaText() {
        String string = this.context.getString(R.string.opp_dine_arrival_window_try_again_button_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getFreezeArrivalWindowErrorIcon() {
        String string = this.context.getString(R.string.media_story_default_error_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    /* JADX INFO: renamed from: getHeadingColor-vNxB06k */
    public long mo159getHeadingColorvNxB06k(@Nullable String hexColor) {
        return k0.b(hexColor != null ? Color.parseColor(hexColor) : a.getColor(this.context, R.color.locations_list_header_default));
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @Nullable
    public Integer getHeadingIcon(@NotNull String locationId) {
        Intrinsics.checkNotNullParameter(locationId, "locationId");
        if (Intrinsics.areEqual(locationId, "80007944;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_mk);
        }
        if (Intrinsics.areEqual(locationId, "80007838;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_ep);
        }
        if (Intrinsics.areEqual(locationId, "80007998;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dhs);
        }
        if (Intrinsics.areEqual(locationId, "80007823;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dak);
        }
        if (Intrinsics.areEqual(locationId, "10460;entityType=Entertainment-Venue")) {
            return Integer.valueOf(R.drawable.restaurant_list_ds);
        }
        if (Intrinsics.areEqual(locationId, "330339;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dl);
        }
        if (Intrinsics.areEqual(locationId, "336894;entityType=theme-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dca);
        }
        if (Intrinsics.areEqual(locationId, "336978;entityType=Entertainment-Venue")) {
            return Integer.valueOf(R.drawable.restaurant_list_dtd);
        }
        if (Intrinsics.areEqual(locationId, "80007834;entityType=water-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dbb);
        }
        if (Intrinsics.areEqual(locationId, "80007981;entityType=water-park")) {
            return Integer.valueOf(R.drawable.restaurant_list_dtl);
        }
        if (Intrinsics.areEqual(locationId, FetchHomeLocationsUseCaseImpl.LocalListSection.UNAVAILABLE.getId()) || Intrinsics.areEqual(locationId, FetchHomeLocationsUseCaseImpl.LocalListSection.OTHER_LOCATIONS.getId())) {
            return null;
        }
        return Integer.valueOf(R.drawable.restaurant_list_resort);
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getHideFiltersText() {
        String string = this.context.getString(R.string.mo_quick_filters_hide_filters);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    public int getLocationCardImagePlaceHolder() {
        return R.drawable.ic_opp_restaurant_list_facility_placeholder;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getLocationsCount(int count) {
        String quantityString = this.context.getResources().getQuantityString(R.plurals.header_locations_count, count, Integer.valueOf(count));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    public int getProximityFeetRoundUpMultiple() {
        return this.context.getResources().getInteger(R.integer.proximity_feet_unit_round_up_multiple_default);
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getQuickFilterAsapNearby() {
        String string = this.context.getString(R.string.mo_quick_filter_asap_nearby);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getQuickFilterAsapNow() {
        String string = this.context.getString(R.string.mo_quick_filter_asap_now);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getQuickFilterSflResorts() {
        String string = this.context.getString(R.string.mo_quick_filter_sfl_resorts);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getQuickFilterSflThemeParks() {
        String string = this.context.getString(R.string.mo_quick_filter_slf_theme_parks);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getQuickFiltersText() {
        String string = this.context.getString(R.string.mo_quick_filters_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getScheduleForLaterToggle() {
        String string = this.context.getString(R.string.mo_schedule_for_later);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getShowListText() {
        String string = this.context.getString(R.string.mo_quick_filters_show_list);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getUnavailableText() {
        String string = this.context.getString(R.string.location_unavailable);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String getViewFiltersText() {
        String string = this.context.getString(R.string.mo_quick_filters_view_filters);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper
    @NotNull
    public String nextArrivalTimeWindowText(@NotNull String startTime, @NotNull String endTime, @NotNull String unitTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(unitTime, "unitTime");
        String string = this.context.getString(R.string.mo_next_arrival_arrival_window_in_minutes, startTime, endTime, unitTime);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
