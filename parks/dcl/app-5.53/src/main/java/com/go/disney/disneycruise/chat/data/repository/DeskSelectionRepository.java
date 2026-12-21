package com.go.disney.disneycruise.chat.data.repository;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DeskSelectionRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u0004\u0018\u00010\nH¦@¢\u0006\u0002\u0010\u000bJ\n\u0010\f\u001a\u0004\u0018\u00010\nH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "", "refreshInProgress", "Landroidx/lifecycle/LiveData;", "", "getRefreshInProgress", "()Landroidx/lifecycle/LiveData;", "refreshGuestServicesContacts", "", "getGuestServicesContacts", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeskContacts", "getWorkGroupName", "", "workgroupId", "isWorkgroup", "getWorkGroupId", "workgroupChatId", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface DeskSelectionRepository {
    GuestServicesContacts getDeskContacts();

    Object getGuestServicesContacts(Continuation<? super GuestServicesContacts> continuation);

    LiveData<Boolean> getRefreshInProgress();

    String getWorkGroupId(String workgroupChatId);

    String getWorkGroupName(String workgroupId);

    boolean isWorkgroup(String workgroupId);

    void refreshGuestServicesContacts();
}
