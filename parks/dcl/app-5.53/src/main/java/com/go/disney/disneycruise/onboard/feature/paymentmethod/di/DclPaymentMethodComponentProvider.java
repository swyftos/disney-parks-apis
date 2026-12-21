package com.go.disney.disneycruise.onboard.feature.paymentmethod.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclPaymentMethodComponentProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/di/DclPaymentMethodComponentProvider;", "Lcom/go/disney/disneycruise/onboard/feature/di/DclOnBoardComponentProvider;", "provideDclPaymentMethodComponent", "Lcom/go/disney/disneycruise/onboard/feature/paymentmethod/di/DclPaymentMethodComponent;", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclPaymentMethodComponentProvider extends DclOnBoardComponentProvider {
    @Override // com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider, com.go.disney.disneycruise.chat.di.ChatComponentProvider
    /* synthetic */ ChatComponent getChatComponent();

    @Override // com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider, com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider, com.go.disney.disneycruise.di.DclCommonsComponentProvider
    /* synthetic */ DclCommonsComponent getDclCommonsComponent();

    @Override // com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentProvider, com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider
    /* synthetic */ DclOnBoardGuestMessagingComponent getDclOnBoardGuestMessagingComponent();

    DclPaymentMethodComponent provideDclPaymentMethodComponent();
}
