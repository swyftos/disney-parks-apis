package com.disney.wdpro.dinecheckin.devtools.checkinwul.di;

import android.content.Context;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsStore;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInWulSettingsViewModel;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.facilityui.manager.n;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import z5.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/di/CheckInWulSettingsActivityModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity;", "activity", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "provideCheckInAndWulSettingsStore", "(Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity;)Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "Lcom/disney/wdpro/facilityui/manager/n;", "syncFacilityManager", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Landroidx/lifecycle/u1$c;", "provideCheckInWulSettingsViewModelFactory", "(Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;)Landroidx/lifecycle/u1$c;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInWulSettingsActivityModule {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final CheckInAndWulSettingsStore provideCheckInAndWulSettingsStore(@NotNull CheckInAndWulSettingsActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new CheckInAndWulSettingsStore(applicationContext);
    }

    @Named(CheckInWulSettingsActivityModuleKt.CHECK_IN_WUL_SETTINGS_VIEW_MODEL_FACTORY)
    @NotNull
    public final u1.c provideCheckInWulSettingsViewModelFactory(@NotNull final CheckInAndWulSettingsActivity activity, @Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull final n syncFacilityManager, @NotNull final DiningReservationWalkUpManager diningReservationWalkUpManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(syncFacilityManager, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        return new u1.c() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.di.CheckInWulSettingsActivityModule.provideCheckInWulSettingsViewModelFactory.1
            @NotNull
            public /* bridge */ /* synthetic */ r1 create(@NotNull Class cls, @NotNull a aVar) {
                return super.create(cls, aVar);
            }

            @NotNull
            public /* bridge */ /* synthetic */ r1 create(@NotNull KClass kClass, @NotNull a aVar) {
                return super.create(kClass, aVar);
            }

            public <T extends r1> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (CheckInWulSettingsViewModel.class.isAssignableFrom(modelClass)) {
                    return new CheckInWulSettingsViewModel(syncFacilityManager, diningReservationWalkUpManager, null, activity.getIntent().getStringExtra(CheckInAndWulSettingsActivity.EXTRA_DESTINATION_CODE), 4, null);
                }
                throw new IllegalArgumentException(("This factory only supports CheckInWulSettingsViewModel, but received " + modelClass.getSimpleName()).toString());
            }
        };
    }
}
