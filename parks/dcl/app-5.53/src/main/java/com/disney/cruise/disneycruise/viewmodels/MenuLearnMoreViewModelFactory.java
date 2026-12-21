package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.util.ResourceProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuLearnMoreViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/DclRouter;", "repository", "Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/navigation/DclRouter;Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MenuLearnMoreViewModelFactory implements ViewModelProvider.Factory {
    private final DclRouter dclRouter;
    private final MenuLearnMoreRepository repository;
    private final ResourceProvider resourceProvider;

    public MenuLearnMoreViewModelFactory(ResourceProvider resourceProvider, DclRouter dclRouter, MenuLearnMoreRepository menuLearnMoreRepository) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(dclRouter, "dclRouter");
        Intrinsics.checkNotNullParameter(menuLearnMoreRepository, "repository");
        this.resourceProvider = resourceProvider;
        this.dclRouter = dclRouter;
        this.repository = menuLearnMoreRepository;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(MenuLearnMoreViewModel.class)) {
            return new MenuLearnMoreViewModel(this.resourceProvider, this.dclRouter, this.repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
