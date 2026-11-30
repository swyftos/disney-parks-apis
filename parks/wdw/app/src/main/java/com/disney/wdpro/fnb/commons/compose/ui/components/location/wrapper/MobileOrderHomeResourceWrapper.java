package com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b5\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0006J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0017\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u0019J/\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0019R\u0014\u0010'\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0019R\u0014\u0010)\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0019R\u0014\u0010+\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0019R\u0014\u0010-\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0014\u0010/\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0019R\u0014\u00101\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0019R\u0014\u00103\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0019R\u0014\u00105\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0019R\u0014\u00107\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u0019R\u0014\u0010:\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010<\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0019R\u0014\u0010>\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0019R\u0014\u0010@\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0019R\u0014\u0010B\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0019R\u0014\u0010D\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0019R\u0014\u0010F\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0019R\u0014\u0010H\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u00109ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006IÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "numberOfFiltersApplied", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getCountFiltersParenthesis", "(I)Ljava/lang/String;", "startTime", "endTime", "unitTime", "nextArrivalTimeWindowText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "arrivalTimeWindowInterval", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "count", "getLocationsCount", "locationId", "getHeadingIcon", "(Ljava/lang/String;)Ljava/lang/Integer;", "hexColor", "Landroidx/compose/ui/graphics/i0;", "getHeadingColor-vNxB06k", "(Ljava/lang/String;)J", "getHeadingColor", "getUnavailableText", "()Ljava/lang/String;", "getArrivalWindowNowText", "nameSection", "number", "position", "totalOnList", "getAccessibilityNumbersOfRestaurants", "(Ljava/lang/String;III)Ljava/lang/String;", "name", "getAccessibilityImageMediaStory", "(Ljava/lang/String;)Ljava/lang/String;", "getAsSoonAsPossibleToggle", "asSoonAsPossibleToggle", "getScheduleForLaterToggle", "scheduleForLaterToggle", "getViewFiltersText", "viewFiltersText", "getHideFiltersText", "hideFiltersText", "getShowListText", "showListText", "getQuickFiltersText", "quickFiltersText", "getQuickFilterAsapNow", "quickFilterAsapNow", "getQuickFilterAsapNearby", "quickFilterAsapNearby", "getQuickFilterSflResorts", "quickFilterSflResorts", "getQuickFilterSflThemeParks", "quickFilterSflThemeParks", "getLocationCardImagePlaceHolder", "()I", "locationCardImagePlaceHolder", "getArrivalWindowsNotAvailableAlertIcon", "arrivalWindowsNotAvailableAlertIcon", "getEmptySectionMessage", "emptySectionMessage", "getFreezeArrivalTimeWindowErrorMessage", "freezeArrivalTimeWindowErrorMessage", "getFreezeArrivalWindowErrorCtaText", "freezeArrivalWindowErrorCtaText", "getFreezeArrivalWindowErrorIcon", "freezeArrivalWindowErrorIcon", "getAvailabilityErrorIcon", "availabilityErrorIcon", "getProximityFeetRoundUpMultiple", "proximityFeetRoundUpMultiple", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderHomeResourceWrapper {
    @NotNull
    String arrivalTimeWindowInterval(@NotNull String startTime, @NotNull String endTime);

    @NotNull
    String getAccessibilityImageMediaStory(@NotNull String name);

    @NotNull
    String getAccessibilityNumbersOfRestaurants(@NotNull String nameSection, int number, int position, int totalOnList);

    @NotNull
    String getArrivalWindowNowText();

    @NotNull
    String getArrivalWindowsNotAvailableAlertIcon();

    @NotNull
    String getAsSoonAsPossibleToggle();

    @NotNull
    String getAvailabilityErrorIcon();

    @NotNull
    String getCountFiltersParenthesis(int numberOfFiltersApplied);

    @NotNull
    String getEmptySectionMessage();

    @NotNull
    String getFreezeArrivalTimeWindowErrorMessage();

    @NotNull
    String getFreezeArrivalWindowErrorCtaText();

    @NotNull
    String getFreezeArrivalWindowErrorIcon();

    /* JADX INFO: renamed from: getHeadingColor-vNxB06k, reason: not valid java name */
    long mo159getHeadingColorvNxB06k(@Nullable String hexColor);

    @Nullable
    Integer getHeadingIcon(@NotNull String locationId);

    @NotNull
    String getHideFiltersText();

    int getLocationCardImagePlaceHolder();

    @NotNull
    String getLocationsCount(int count);

    int getProximityFeetRoundUpMultiple();

    @NotNull
    String getQuickFilterAsapNearby();

    @NotNull
    String getQuickFilterAsapNow();

    @NotNull
    String getQuickFilterSflResorts();

    @NotNull
    String getQuickFilterSflThemeParks();

    @NotNull
    String getQuickFiltersText();

    @NotNull
    String getScheduleForLaterToggle();

    @NotNull
    String getShowListText();

    @NotNull
    String getUnavailableText();

    @NotNull
    String getViewFiltersText();

    @NotNull
    String nextArrivalTimeWindowText(@NotNull String startTime, @NotNull String endTime, @NotNull String unitTime);
}
