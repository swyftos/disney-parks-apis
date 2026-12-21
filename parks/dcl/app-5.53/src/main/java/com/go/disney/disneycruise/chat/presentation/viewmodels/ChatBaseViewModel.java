package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.MinorPermissionContent;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionBaseViewModel;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.model.minorpermission.ChildPermissionsRequest;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\fJ\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005J\u0014\u0010\u0010\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0010\u0010\u0012\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\fJ\u0012\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u001c\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatBaseViewModel;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/viewmodel/ChildPermissionBaseViewModel;", "<init>", "()V", "chatContactListLiveData", "Landroidx/lifecycle/LiveData;", "", "Lcom/go/disney/disneycruise/chat/model/ChatContact;", "baseContactRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactList", "setBaseContactRepository", "", "contactRepository", "getMinorContactList", "getChatContactListLiveData", "setContactList", "chatContactList", "deactivateGuest", "contactId", "", "checkDeactivateGuest", "makeGuestInActivated", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChatBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatBaseViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatBaseViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1863#2:84\n1863#2:85\n1864#2:87\n1864#2:88\n1#3:86\n*S KotlinDebug\n*F\n+ 1 ChatBaseViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatBaseViewModel\n*L\n49#1:84\n50#1:85\n50#1:87\n49#1:88\n*E\n"})
public class ChatBaseViewModel extends ChildPermissionBaseViewModel {
    private ContactRepository baseContactRepository;
    private LiveData<List<ChatContact>> chatContactListLiveData;
    private List<? extends ChatContact> contactList;

    public final void setBaseContactRepository(ContactRepository contactRepository) {
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        this.baseContactRepository = contactRepository;
    }

    public final void getMinorContactList() {
        ContactRepository contactRepository = this.baseContactRepository;
        this.chatContactListLiveData = contactRepository != null ? contactRepository.getStateroomMinors() : null;
    }

    public final LiveData<List<ChatContact>> getChatContactListLiveData() {
        return this.chatContactListLiveData;
    }

    public final void setContactList(List<? extends ChatContact> chatContactList) {
        Intrinsics.checkNotNullParameter(chatContactList, "chatContactList");
        this.contactList = chatContactList;
    }

    public final void deactivateGuest(final String contactId) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatBaseViewModel$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ChatBaseViewModel.deactivateGuest$lambda$0(this.f$0, contactId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void deactivateGuest$lambda$0(ChatBaseViewModel chatBaseViewModel, String str) {
        ContactLocalDataSource contactLocalDataSource;
        ContactRepository contactRepository = chatBaseViewModel.baseContactRepository;
        if (contactRepository == null || (contactLocalDataSource = contactRepository.getContactLocalDataSource()) == null) {
            return;
        }
        contactLocalDataSource.updateContactStatusAndPin(str, AccountStatus.DEACTIVATED, null);
    }

    public final void checkDeactivateGuest() {
        List<ChildPermissionsRequest.Apps> apps;
        List<ChildPermissionsRequest.Apps.Guests> guests;
        ChatContact chatContact;
        Object next;
        MinorPermissionContent minorPermissionContent = MinorPermissionContent.INSTANCE;
        if (minorPermissionContent.getChildPermissionsRequest() != null) {
            ChildPermissionsRequest childPermissionsRequest = minorPermissionContent.getChildPermissionsRequest();
            if (childPermissionsRequest != null && (apps = childPermissionsRequest.getApps()) != null) {
                for (ChildPermissionsRequest.Apps apps2 : apps) {
                    if (apps2 != null && (guests = apps2.getGuests()) != null) {
                        for (ChildPermissionsRequest.Apps.Guests guests2 : guests) {
                            List<? extends ChatContact> list = this.contactList;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (((ChatContact) next).getGuestId() != guests2.getGuest().getPersonId());
                                chatContact = (ChatContact) next;
                            } else {
                                chatContact = null;
                            }
                            if (guests2.getCapabilities().getCanAccessApp()) {
                                if (chatContact != null && AccountStatus.DEACTIVATED == AccountStatus.findByStatus(chatContact.getStatus())) {
                                    makeGuestInActivated(chatContact.getContactId());
                                }
                            } else if (chatContact != null && (AccountStatus.ACTIVE == AccountStatus.findByStatus(chatContact.getStatus()) || AccountStatus.INACTIVE == AccountStatus.findByStatus(chatContact.getStatus()))) {
                                deactivateGuest(chatContact.getContactId());
                            }
                        }
                    }
                }
            }
            MinorPermissionContent.INSTANCE.setChildPermissionsRequest(null);
        }
    }

    private final void makeGuestInActivated(final String contactId) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatBaseViewModel$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ChatBaseViewModel.makeGuestInActivated$lambda$7(this.f$0, contactId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void makeGuestInActivated$lambda$7(ChatBaseViewModel chatBaseViewModel, String str) {
        ContactLocalDataSource contactLocalDataSource;
        ContactRepository contactRepository = chatBaseViewModel.baseContactRepository;
        if (contactRepository == null || (contactLocalDataSource = contactRepository.getContactLocalDataSource()) == null) {
            return;
        }
        contactLocalDataSource.updateContactStatus(str, AccountStatus.INACTIVE);
    }
}
