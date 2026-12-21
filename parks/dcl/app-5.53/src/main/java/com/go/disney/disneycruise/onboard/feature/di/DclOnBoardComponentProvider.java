package com.go.disney.disneycruise.onboard.feature.di;

import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider;
import com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponentProvider;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardLegacyFolioComponentProvider;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface DclOnBoardComponentProvider extends DclOnBoardCommonsComponentProvider, DclOnBoardContentComponentProvider, DclOnBoardFolioComponentProvider, DclOnBoardPinComponentProvider, DclOnboardEServicesComponentProvider, DclOnBoardDashboardComponentProvider, DclOnBoardVirtualQueueComponentProvider, ChatComponentProvider, DclOnBoardGuestMessagingComponentProvider, DclOnBoardLegacyFolioComponentProvider {
    @Override // com.go.disney.disneycruise.chat.di.ChatComponentProvider
    /* synthetic */ ChatComponent getChatComponent();

    @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider, com.go.disney.disneycruise.di.DclCommonsComponentProvider
    /* synthetic */ DclCommonsComponent getDclCommonsComponent();

    DclOnBoardComponent getDclOnBoardComponent();

    @Override // com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider
    /* synthetic */ DclOnBoardGuestMessagingComponent getDclOnBoardGuestMessagingComponent();
}
