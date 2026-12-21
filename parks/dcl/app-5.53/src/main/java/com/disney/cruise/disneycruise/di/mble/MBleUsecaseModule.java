package com.disney.cruise.disneycruise.di.mble;

import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.mble.MBleNASRepository;
import com.disney.cruise.disneycruise.repositories.mble.usecase.GetMBleTemplate42Usecase;
import com.disney.wdpro.commons.viewmodels.ViewModelFactory;
import dagger.Module;
import dagger.Provides;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MBleUsecaseModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0007J,\u0010\b\u001a\u00020\t2\"\b\u0001\u0010\n\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u000e0\u000bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/di/mble/MBleUsecaseModule;", "", "repository", "Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;", "<init>", "(Lcom/disney/cruise/disneycruise/repositories/mble/MBleNASRepository;)V", "provideGetMBleTemplate42Usecase", "Lcom/disney/cruise/disneycruise/repositories/mble/usecase/GetMBleTemplate42Usecase;", "provideMBleViewModelFactory", "Lcom/disney/wdpro/commons/viewmodels/ViewModelFactory;", "providers", "", "Ljava/lang/Class;", "Landroidx/lifecycle/ViewModel;", "Ljavax/inject/Provider;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Module
public final class MBleUsecaseModule {
    private final MBleNASRepository repository;

    @Inject
    public MBleUsecaseModule(MBleNASRepository mBleNASRepository) {
        Intrinsics.checkNotNullParameter(mBleNASRepository, "repository");
        this.repository = mBleNASRepository;
    }

    @Provides
    public final GetMBleTemplate42Usecase provideGetMBleTemplate42Usecase() {
        return new GetMBleTemplate42Usecase(this.repository);
    }

    @Provides
    public final ViewModelFactory provideMBleViewModelFactory(@Named("view_models") Map<Class<? extends ViewModel>, ? extends Provider<ViewModel>> providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        return new ViewModelFactory(providers);
    }
}
