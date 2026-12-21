package com.go.disney.disneycruise.chat.di.modules;

import androidx.fragment.app.Fragment;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeskSelectionModule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/chat/di/modules/DeskSelectionModule;", "", "fragment", "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "provideDeskSelectionCategory", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "actionsListener", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/delegates/DeskSelectionCategoryDelegate$OnItemListener;", "provideSelectionCategoryDelegateActionsListener", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Module
public final class DeskSelectionModule {
    private final Fragment fragment;

    public DeskSelectionModule(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Provides
    @Named("DESK_SELECTION_ADAPTER_NAME")
    public final DelegateAdapter<?, ?> provideDeskSelectionCategory(DeskSelectionCategoryDelegate.OnItemListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        return new DeskSelectionCategoryDelegate(actionsListener);
    }

    @Provides
    public final DeskSelectionCategoryDelegate.OnItemListener provideSelectionCategoryDelegateActionsListener() {
        DeskSelectionCategoryDelegate.OnItemListener onItemListener = this.fragment;
        Intrinsics.checkNotNull(onItemListener, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.presentation.ui.adapters.delegates.DeskSelectionCategoryDelegate.OnItemListener");
        return onItemListener;
    }
}
