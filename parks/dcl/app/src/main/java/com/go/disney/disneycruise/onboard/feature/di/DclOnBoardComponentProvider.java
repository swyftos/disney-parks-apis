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

/* JADX INFO: loaded from: classes5.dex */
public interface DclOnBoardComponentProvider extends DclOnBoardCommonsComponentProvider, DclOnBoardContentComponentProvider, DclOnBoardFolioComponentProvider, DclOnBoardPinComponentProvider, DclOnboardEServicesComponentProvider, DclOnBoardDashboardComponentProvider, DclOnBoardVirtualQueueComponentProvider, ChatComponentProvider, DclOnBoardGuestMessagingComponentProvider, DclOnBoardLegacyFolioComponentProvider {
    /* synthetic */ ChatComponent getChatComponent();

    @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider, com.go.disney.disneycruise.di.DclCommonsComponentProvider, com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider, com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider, com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider, com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider, com.go.disney.disneycruise.onboard.feature.dashboard.di.DclOnBoardDashboardComponentProvider, com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider, com.go.disney.disneycruise.onboard.legacyfolio.di.DclOnBoardLegacyFolioComponentProvider, com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider, com.go.disney.disneycruise.onboard.childpermission.di.ChildPermissionsComponentProvider
    /* synthetic */ DclCommonsComponent getDclCommonsComponent();

    DclOnBoardComponent getDclOnBoardComponent();

    /* synthetic */ DclOnBoardGuestMessagingComponent getDclOnBoardGuestMessagingComponent();
}
