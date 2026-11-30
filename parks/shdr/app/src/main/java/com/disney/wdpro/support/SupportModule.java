package com.disney.wdpro.support;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import androidx.room.Room;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.badging.BadgeCounterDao;
import com.disney.wdpro.support.badging.BadgeCounterDatabase;
import com.disney.wdpro.support.badging.BadgeCounterRepository;
import com.disney.wdpro.support.badging.BadgeCounterRepositoryImpl;
import com.disney.wdpro.support.badging.BadgeCounterViewModel;
import com.disney.wdpro.support.bottombar.BottomBarViewModel;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SupportModule {
    public static Provider<NavigationEntry> entryForTab(final Context context, final Class<? extends Activity> cls, final int i) {
        return new Provider<NavigationEntry>() { // from class: com.disney.wdpro.support.SupportModule.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // javax.inject.Provider
            public NavigationEntry get() {
                return new IntentNavigationEntry.Builder(new Intent(context, (Class<?>) cls).putExtra("TAB_POSITION", i)).clearTop().singleTop().build();
            }
        };
    }

    @Singleton
    BadgeCounterDao provideBadgeCounterDao(BadgeCounterDatabase badgeCounterDatabase) {
        return badgeCounterDatabase.badgeCounterDao();
    }

    @Singleton
    BadgeCounterDatabase provideBadgeCounterDatabase(Context context) {
        return (BadgeCounterDatabase) Room.databaseBuilder(context, BadgeCounterDatabase.class, BadgeCounterDatabase.NEW_MESSAGES).fallbackToDestructiveMigration().build();
    }

    BadgeCounterRepository provideBadgeCounterManager(ProxyFactory proxyFactory, BadgeCounterRepositoryImpl badgeCounterRepositoryImpl) {
        return (BadgeCounterRepository) proxyFactory.createProxy(badgeCounterRepositoryImpl);
    }

    @ViewModelKey(BottomBarViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    protected ViewModel provideBottomBarViewModel(AnalyticsHelper analyticsHelper, ACPUtils aCPUtils, BadgeCounterViewModel badgeCounterViewModel) {
        return new BottomBarViewModel(analyticsHelper, aCPUtils, badgeCounterViewModel);
    }
}
