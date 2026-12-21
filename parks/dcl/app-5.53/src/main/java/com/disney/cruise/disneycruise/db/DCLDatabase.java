package com.disney.cruise.disneycruise.db;

import androidx.room.RoomDatabase;
import com.disney.cruise.disneycruise.db.dao.ActivityDao;
import com.disney.cruise.disneycruise.db.dao.ArticleDao;
import com.disney.cruise.disneycruise.db.dao.FavoriteDao;
import com.disney.cruise.disneycruise.db.dao.FilterCategoryDao;
import com.disney.cruise.disneycruise.db.dao.FilterDao;
import com.disney.cruise.disneycruise.db.dao.FinderDao;
import com.disney.cruise.disneycruise.db.dao.FinderDetailsInfoDao;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.dao.ItineraryItemDao;
import com.disney.cruise.disneycruise.db.dao.MenuDao;
import com.disney.cruise.disneycruise.db.dao.MenuGroupDao;
import com.disney.cruise.disneycruise.db.dao.MenuGroupItemDao;
import com.disney.cruise.disneycruise.db.dao.MenuItemDao;
import com.disney.cruise.disneycruise.db.dao.MenuItemImageDao;
import com.disney.cruise.disneycruise.db.dao.PortDao;
import com.disney.cruise.disneycruise.db.dao.ProductDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleElementDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleMenuDao;
import com.disney.cruise.disneycruise.db.dao.ScheduleTimeDao;
import com.disney.cruise.disneycruise.db.dao.ShowtimeDao;
import com.disney.cruise.disneycruise.db.dao.SubFilterDao;
import com.disney.cruise.disneycruise.db.dao.VenueCategoryDao;
import com.disney.cruise.disneycruise.db.dao.VenueDao;
import com.disney.cruise.disneycruise.db.dao.VenueLocationDao;
import com.disney.cruise.disneycruise.db.dao.VenueSpecialOfferDao;
import com.disney.cruise.disneycruise.db.dao.VoyageDayDao;
import com.disney.cruise.disneycruise.db.dao.VoyageDaySpotlightDao;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class DCLDatabase extends RoomDatabase {
    public abstract ScheduleElementDao ScheduleElementDao();

    public abstract ActivityDao activityDao();

    public abstract ArticleDao articleDao();

    public abstract FavoriteDao favoriteDao();

    public abstract FilterCategoryDao filterCategoryDao();

    public abstract FilterDao filterDao();

    public abstract FinderDao finderDao();

    public abstract FinderDetailsInfoDao finderDetailsInfoDao();

    public abstract HomeScreenContentDao homeScreenContentDao();

    public abstract ItineraryItemDao itineraryDao();

    public abstract MenuDao menuDao();

    public abstract MenuGroupDao menuGroupDao();

    public abstract MenuGroupItemDao menuGroupItemDao();

    public abstract MenuItemDao menuItemDao();

    public abstract MenuItemImageDao menuItemImageDao();

    public abstract PortDao portDao();

    public abstract ProductDao productDao();

    public abstract ScheduleMenuDao scheduleMenuDao();

    public abstract ScheduleTimeDao scheduleTimeDao();

    public abstract SubFilterDao subFilterDao();

    public abstract VenueCategoryDao venueCategoryDao();

    public abstract VenueDao venueDao();

    public abstract VenueLocationDao venueLocationDao();

    public abstract ShowtimeDao venueShowtimeDao();

    public abstract VenueSpecialOfferDao venueSpecialOfferDao();

    public abstract VoyageDayDao voyageDayDao();

    public abstract VoyageDaySpotlightDao voyageDaySpotlightDao();
}
