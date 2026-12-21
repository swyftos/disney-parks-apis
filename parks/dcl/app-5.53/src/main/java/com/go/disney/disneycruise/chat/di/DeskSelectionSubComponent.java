package com.go.disney.disneycruise.chat.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.di.modules.DeskSelectionModule;
import com.go.disney.disneycruise.chat.presentation.fragments.DeskSelectionFragment;
import dagger.Subcomponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeskSelectionSubComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Subcomponent(modules = {DeskSelectionModule.class})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/di/DeskSelectionSubComponent;", "", "inject", "", "deskSelectionFragment", "Lcom/go/disney/disneycruise/chat/presentation/fragments/DeskSelectionFragment;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DeskSelectionSubComponent {
    void inject(DeskSelectionFragment deskSelectionFragment);
}
