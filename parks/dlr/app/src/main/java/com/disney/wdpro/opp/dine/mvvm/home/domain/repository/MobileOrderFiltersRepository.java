package com.disney.wdpro.opp.dine.mvvm.home.domain.repository;

import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 #2\u00020\u0001:\u0001#J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u0007H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u000f\u001a\u00020\u0007H&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0011\u001a\u00020\u0007H&J\u001a\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u0016\u001a\u00020\u0000H&J\b\u0010\u0017\u001a\u00020\u0018H&J\b\u0010\u0019\u001a\u00020\u0015H&J\"\u0010\u001a\u001a\u00020\u00152\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0013H&J\u001a\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0013H&J\u0016\u0010\u001d\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0003H&J\b\u0010 \u001a\u00020\u0007H&J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getHeaderToggles", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "getHeaderToggleEnabled", "isFilterEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idFilter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isScheduleForLaterToggleEnabled", "getQuickFilters", "getQuickFiltersEnabled", "getPopularFilters", "getThemeParksFilters", "areAllThemeParksFiltersEnabled", "getResortsFilters", "areAllResortsFiltersEnabled", "getFilterSheet", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toggleFilter", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "clone", "countFiltersApplied", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "reset", "update", "filterSheetMap", "getFilterMap", "createLocationsAndResortsFilters", "allLocations", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "isFilterSheetCompleted", "getLocationsAndResortsFiltersEnabled", "getFilter", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderFiltersRepository {
    public static final int AVAILABLE_NOW_DEFAULT_ORDER = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int NEARBY_DEFAULT_ORDER = 2;
    public static final double NEARBY_DEFAULT_VALUE = 152.4d;
    public static final int RESORTS_DEFAULT_ORDER = 2;
    public static final int THEME_PARK_DEFAULT_ORDER = 1;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "THEME_PARK_DEFAULT_ORDER", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "RESORTS_DEFAULT_ORDER", "AVAILABLE_NOW_DEFAULT_ORDER", "NEARBY_DEFAULT_ORDER", "NEARBY_DEFAULT_VALUE", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int AVAILABLE_NOW_DEFAULT_ORDER = 1;
        public static final int NEARBY_DEFAULT_ORDER = 2;
        public static final double NEARBY_DEFAULT_VALUE = 152.4d;
        public static final int RESORTS_DEFAULT_ORDER = 2;
        public static final int THEME_PARK_DEFAULT_ORDER = 1;

        private Companion() {
        }
    }

    boolean areAllResortsFiltersEnabled();

    boolean areAllThemeParksFiltersEnabled();

    @NotNull
    MobileOrderFiltersRepository clone();

    int countFiltersApplied();

    void createLocationsAndResortsFilters(@NotNull List<MobileOrderLocation> allLocations);

    @Nullable
    MobileOrderFilter getFilter(@NotNull String idFilter);

    @NotNull
    Map<String, List<MobileOrderFilter>> getFilterMap();

    @NotNull
    Map<String, List<MobileOrderFilter>> getFilterSheet();

    @NotNull
    MobileOrderFilter getHeaderToggleEnabled();

    @NotNull
    List<MobileOrderFilter> getHeaderToggles();

    @NotNull
    List<MobileOrderFilter> getLocationsAndResortsFiltersEnabled();

    @NotNull
    List<MobileOrderFilter> getPopularFilters();

    @NotNull
    List<MobileOrderFilter> getQuickFilters();

    @NotNull
    List<MobileOrderFilter> getQuickFiltersEnabled();

    @NotNull
    List<MobileOrderFilter> getResortsFilters();

    @NotNull
    List<MobileOrderFilter> getThemeParksFilters();

    boolean isFilterEnabled(@NotNull String idFilter);

    boolean isFilterSheetCompleted();

    boolean isScheduleForLaterToggleEnabled();

    void reset();

    void toggleFilter(@NotNull String idFilter);

    void update(@NotNull Map<String, ? extends List<MobileOrderFilter>> filterSheetMap);
}
