package com.disney.cruise.disneycruise.feature.disneyunchartedadventure.di;

import android.app.Application;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDao;
import com.disney.cruise.disneycruise.feature.disneyunchartedadventure.data.db.DisneyUnchartedAdventureLearnMoreDatabase;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DisneyUnchartedAdventureLearnMoreModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/di/DisneyUnchartedAdventureLearnMoreModule;", "", "<init>", "()V", "provideDisneyUnchartedAdventureLearnMoreDatabase", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDatabase;", "application", "Landroid/app/Application;", "provideDisneyUnchartedAdventureLearnMoreDao", "Lcom/disney/cruise/disneycruise/feature/disneyunchartedadventure/data/db/DisneyUnchartedAdventureLearnMoreDao;", "disneyUnchartedAdventureLearnMoreDatabase", "provideIoDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class DisneyUnchartedAdventureLearnMoreModule {
    @Provides
    public final DisneyUnchartedAdventureLearnMoreDatabase provideDisneyUnchartedAdventureLearnMoreDatabase(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        return DisneyUnchartedAdventureLearnMoreDatabase.INSTANCE.newInstance(application);
    }

    @Provides
    public final DisneyUnchartedAdventureLearnMoreDao provideDisneyUnchartedAdventureLearnMoreDao(DisneyUnchartedAdventureLearnMoreDatabase disneyUnchartedAdventureLearnMoreDatabase) {
        Intrinsics.checkNotNullParameter(disneyUnchartedAdventureLearnMoreDatabase, "disneyUnchartedAdventureLearnMoreDatabase");
        return disneyUnchartedAdventureLearnMoreDatabase.disneyUnchartedAdventureLearnMoreDao();
    }

    @Provides
    @Named("IoDispatcher")
    public final CoroutineDispatcher provideIoDispatcher() {
        return Dispatchers.getIO();
    }
}
