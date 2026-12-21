package com.go.disney.disneycruise.onboard.folio.di;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclOnBoardFolioComponentProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioComponentProvider;", "Lcom/go/disney/disneycruise/onboard/di/DclOnBoardCommonsComponentProvider;", "dclOnBoardFolioComponent", "Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioComponent;", "getDclOnBoardFolioComponent", "()Lcom/go/disney/disneycruise/onboard/folio/di/DclOnBoardFolioComponent;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DclOnBoardFolioComponentProvider extends DclOnBoardCommonsComponentProvider {
    @Override // com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider, com.go.disney.disneycruise.di.DclCommonsComponentProvider
    /* synthetic */ DclCommonsComponent getDclCommonsComponent();

    DclOnBoardFolioComponent getDclOnBoardFolioComponent();
}
