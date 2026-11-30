package com.go.disney.disneycruise.chat.domain;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.smack.SmackUtils;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: ConversationUseCasesImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002@?B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017¢\u0006\u0004\b\u001b\u0010\u000fJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0\u0014H\u0016¢\u0006\u0004\b\"\u0010\u0016J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0016¢\u0006\u0004\b#\u0010\u0016J\u0017\u0010$\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0019J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0018\u0010,\u001a\u00060+R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\n0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\"\u00103\u001a\u0002028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0011098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R:\u0010=\u001a&\u0012\f\u0012\n <*\u0004\u0018\u00010\u00110\u0011 <*\u0012\u0012\f\u0012\n <*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\u00140\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lcom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl;", "", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "Lcom/go/disney/disneycruise/chat/data/remote/smack/SmackUtils;", "smackUtils", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatMetricsAnalytics", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/chat/data/remote/smack/SmackUtils;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "", "Lcom/go/disney/disneycruise/chat/data/database/entities/Contact;", "contacts", "", "mapSelectedContactsNicknames", "(Ljava/util/List;)V", "selectedContactList", "", "retrieveConversationId", "(Ljava/util/List;)Ljava/lang/String;", "Landroidx/lifecycle/LiveData;", "getConversationType", "()Landroidx/lifecycle/LiveData;", "value", "setConversationType", "(Ljava/lang/String;)V", "getSelectedContacts", "setSelectedContacts", "contact", "selectContact", "(Lcom/go/disney/disneycruise/chat/data/database/entities/Contact;)V", "deselectContact", "clearSelectedContacts", "()V", "getSelectedContactsNickname", "getConversationId", "setConversationId", "", "isTheGivenConversationIdTheActiveOne", "(Ljava/lang/String;)Z", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/SmackUtils;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "Lcom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$SelectedContacts;", "selectedContacts", "Lcom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$SelectedContacts;", "Landroidx/lifecycle/MutableLiveData;", "selectedContactsNicknames", "Landroidx/lifecycle/MutableLiveData;", "conversationId", "Lcom/go/disney/disneycruise/chat/domain/ConversationState;", "conversationState", "Lcom/go/disney/disneycruise/chat/domain/ConversationState;", "getConversationState", "()Lcom/go/disney/disneycruise/chat/domain/ConversationState;", "setConversationState", "(Lcom/go/disney/disneycruise/chat/domain/ConversationState;)V", "Landroidx/lifecycle/MediatorLiveData;", "conversationType", "Landroidx/lifecycle/MediatorLiveData;", "kotlin.jvm.PlatformType", "conversationTypeLiveDataSource", "Landroidx/lifecycle/LiveData;", "Companion", "SelectedContacts", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nConversationUseCasesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationUseCasesImpl.kt\ncom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n1557#2:284\n1628#2,3:285\n1557#2:288\n1628#2,3:289\n*S KotlinDebug\n*F\n+ 1 ConversationUseCasesImpl.kt\ncom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl\n*L\n269#1:284\n269#1:285,3\n259#1:288\n259#1:289,3\n*E\n"})
public final class ConversationUseCasesImpl {
    private static final String DEBUG_TAG = "smack-" + ConversationUseCasesImpl.class.getSimpleName();
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ContactRepository contactRepository;
    private final MutableLiveData<String> conversationId;
    private ConversationState conversationState;
    private final MediatorLiveData<String> conversationType;
    private LiveData<String> conversationTypeLiveDataSource;
    private final SelectedContacts selectedContacts;
    private final MutableLiveData<List<String>> selectedContactsNicknames;
    private final SmackUtils smackUtils;

    @Inject
    public ConversationUseCasesImpl(ContactRepository contactRepository, SmackUtils smackUtils, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(smackUtils, "smackUtils");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        this.contactRepository = contactRepository;
        this.smackUtils = smackUtils;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.selectedContacts = new SelectedContacts();
        this.selectedContactsNicknames = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.conversationId = mutableLiveData;
        this.conversationState = ConversationState.BACKGROUNDED;
        MediatorLiveData<String> mediatorLiveData = new MediatorLiveData<>();
        this.conversationType = mediatorLiveData;
        this.conversationTypeLiveDataSource = contactRepository.getConversationTypeLiveData(null);
        mediatorLiveData.addSource(mutableLiveData, new ConversationUseCasesImpl$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationUseCasesImpl._init_$lambda$1(this.f$0, (String) obj);
            }
        }));
    }

    public ConversationState getConversationState() {
        return this.conversationState;
    }

    public void setConversationState(ConversationState conversationState) {
        Intrinsics.checkNotNullParameter(conversationState, "<set-?>");
        this.conversationState = conversationState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(final ConversationUseCasesImpl conversationUseCasesImpl, String str) {
        conversationUseCasesImpl.conversationType.removeSource(conversationUseCasesImpl.conversationTypeLiveDataSource);
        if (str == null || str.length() == 0) {
            conversationUseCasesImpl.conversationType.setValue(null);
            return Unit.INSTANCE;
        }
        LiveData<String> conversationTypeLiveData = conversationUseCasesImpl.contactRepository.getConversationTypeLiveData(str);
        conversationUseCasesImpl.conversationTypeLiveDataSource = conversationTypeLiveData;
        conversationUseCasesImpl.conversationType.addSource(conversationTypeLiveData, new ConversationUseCasesImpl$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationUseCasesImpl.$r8$lambda$EicH6s7eVUCDg8qyo3TCDYF2sVM(this.f$0, (String) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$EicH6s7eVUCDg8qyo3TCDYF2sVM(ConversationUseCasesImpl conversationUseCasesImpl, String str) {
        conversationUseCasesImpl.conversationType.setValue(str);
        return Unit.INSTANCE;
    }

    public LiveData<String> getConversationType() {
        return this.conversationType;
    }

    public void setConversationType(String value) {
        this.conversationType.setValue(value);
    }

    public LiveData<List<Contact>> getSelectedContacts() {
        return this.selectedContacts;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$setSelectedContacts$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationUseCasesImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$setSelectedContacts$1", f = "ConversationUseCasesImpl.kt", i = {0}, l = {129}, m = "invokeSuspend", n = {"chatId"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Contact> $contacts;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends Contact> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$contacts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConversationUseCasesImpl.this.new AnonymousClass1(this.$contacts, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRetrieveConversationId = ConversationUseCasesImpl.this.retrieveConversationId(this.$contacts);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C01551 c01551 = new C01551(this.$contacts, ConversationUseCasesImpl.this, strRetrieveConversationId, null);
                this.L$0 = strRetrieveConversationId;
                this.label = 1;
                if (BuildersKt.withContext(io2, c01551, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = strRetrieveConversationId;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ConversationUseCasesImpl.this.setConversationId(str);
            ConversationUseCasesImpl.this.setConversationState(ConversationState.ACTIVE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$setSelectedContacts$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ConversationUseCasesImpl.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$setSelectedContacts$1$1", f = "ConversationUseCasesImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nConversationUseCasesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationUseCasesImpl.kt\ncom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$setSelectedContacts$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n1557#2:284\n1628#2,3:285\n*S KotlinDebug\n*F\n+ 1 ConversationUseCasesImpl.kt\ncom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$setSelectedContacts$1$1\n*L\n134#1:284\n134#1:285,3\n*E\n"})
        static final class C01551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $chatId;
            final /* synthetic */ List<Contact> $contacts;
            int label;
            final /* synthetic */ ConversationUseCasesImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01551(List<? extends Contact> list, ConversationUseCasesImpl conversationUseCasesImpl, String str, Continuation<? super C01551> continuation) {
                super(2, continuation);
                this.$contacts = list;
                this.this$0 = conversationUseCasesImpl;
                this.$chatId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01551(this.$contacts, this.this$0, this.$chatId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C01551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$contacts.size() == 1) {
                    if (this.this$0.contactRepository.isConversationNotCreated(this.$contacts.get(0).getId())) {
                        this.this$0.contactRepository.saveConversation(this.$contacts.get(0));
                    }
                } else if (this.this$0.contactRepository.isGroupChatConversationNotCreated(this.$chatId)) {
                    ContactRepository contactRepository = this.this$0.contactRepository;
                    List<Contact> list = this.$contacts;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Contact) it.next()).getId());
                    }
                    contactRepository.saveGroupChatConversation(arrayList, this.$chatId, false);
                }
                return Unit.INSTANCE;
            }
        }
    }

    public void setSelectedContacts(List<? extends Contact> contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(contacts, null), 2, null);
    }

    public void selectContact(Contact contact) {
        List<? extends Contact> arrayList;
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<? extends Contact> value = this.selectedContacts.getValue();
        if (value == null || (arrayList = CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(contact);
        if (arrayList.size() > 1) {
            setSelectedContacts(arrayList);
        } else {
            setConversationId(retrieveConversationId(arrayList));
        }
    }

    public void deselectContact(Contact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        List<? extends Contact> value = this.selectedContacts.getValue();
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.util.ArrayList<com.go.disney.disneycruise.chat.data.database.entities.Contact>");
        ArrayList arrayList = (ArrayList) value;
        arrayList.remove(contact);
        if (arrayList.size() > 1) {
            setSelectedContacts(arrayList);
        } else {
            setConversationId(retrieveConversationId(arrayList));
        }
    }

    public void clearSelectedContacts() {
        List<? extends Contact> value = this.selectedContacts.getValue();
        if (value == null || value.isEmpty()) {
            return;
        }
        this.selectedContacts.postValue(new ArrayList());
    }

    public LiveData<List<String>> getSelectedContactsNickname() {
        return this.selectedContactsNicknames;
    }

    public LiveData<String> getConversationId() {
        return this.conversationId;
    }

    public void setConversationId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.conversationId.setValue(value);
        SelectedContacts selectedContacts = this.selectedContacts;
        LiveData<List<Contact>> contactList = this.contactRepository.getContactList(value);
        Intrinsics.checkNotNullExpressionValue(contactList, "getContactList(...)");
        selectedContacts.addSource(contactList, new ConversationUseCasesImpl$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationUseCasesImpl.setConversationId$lambda$4(this.f$0, (List) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setConversationId$lambda$4(ConversationUseCasesImpl conversationUseCasesImpl, List list) {
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            conversationUseCasesImpl.selectedContacts.setValue((List<? extends Contact>) list);
        } else {
            conversationUseCasesImpl.clearSelectedContacts();
        }
        return Unit.INSTANCE;
    }

    public boolean isTheGivenConversationIdTheActiveOne(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (getConversationState() == ConversationState.ACTIVE) {
            String value2 = this.conversationId.getValue();
            if (StringsKt.equals$default(value2 != null ? value2.toString() : null, value, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: ConversationUseCasesImpl.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ2\u0010\u000b\u001a\u00020\t\"\n\b\u0000\u0010\f*\u0004\u0018\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\f0\u0010H\u0016J\u0016\u0010\u0011\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u001c\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$SelectedContacts;", "Landroidx/lifecycle/MediatorLiveData;", "", "Lcom/go/disney/disneycruise/chat/data/database/entities/Contact;", "<init>", "(Lcom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl;)V", "currentSource", "Landroidx/lifecycle/LiveData;", "removeCurrentSource", "", "removeCurrentSource$dcl_onboard_chat_release", "addSource", "S", "", "source", "onChanged", "Landroidx/lifecycle/Observer;", "setValue", "value", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConversationUseCasesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationUseCasesImpl.kt\ncom/go/disney/disneycruise/chat/domain/ConversationUseCasesImpl$SelectedContacts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
    private final class SelectedContacts extends MediatorLiveData<List<? extends Contact>> {
        private LiveData<List<Contact>> currentSource;

        public SelectedContacts() {
        }

        public final void removeCurrentSource$dcl_onboard_chat_release() {
            LiveData<List<Contact>> liveData = this.currentSource;
            if (liveData != null) {
                super.removeSource(liveData);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.MediatorLiveData
        public <S> void addSource(LiveData<S> source, Observer<? super S> onChanged) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(onChanged, "onChanged");
            removeCurrentSource$dcl_onboard_chat_release();
            super.addSource(source, onChanged);
            this.currentSource = source;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        public void setValue(List<? extends Contact> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            super.setValue(value);
            ConversationUseCasesImpl.this.mapSelectedContactsNicknames(value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mapSelectedContactsNicknames(final List<? extends Contact> contacts) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ConversationUseCasesImpl.mapSelectedContactsNicknames$lambda$7(contacts, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mapSelectedContactsNicknames$lambda$7(List list, ConversationUseCasesImpl conversationUseCasesImpl) {
        List<String> value;
        List list2 = list;
        if ((list2 == null || list2.isEmpty()) && (value = conversationUseCasesImpl.selectedContactsNicknames.getValue()) != null && !value.isEmpty()) {
            conversationUseCasesImpl.selectedContactsNicknames.postValue(new ArrayList());
            return;
        }
        List list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(((Contact) it.next()).getNickname());
        }
        conversationUseCasesImpl.selectedContactsNicknames.postValue(CollectionsKt.toList(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String retrieveConversationId(List<? extends Contact> selectedContactList) {
        if (selectedContactList.isEmpty()) {
            return "";
        }
        if (selectedContactList.size() <= 1) {
            return selectedContactList.size() == 1 ? selectedContactList.get(0).getId() : "";
        }
        try {
            SmackUtils smackUtils = this.smackUtils;
            List<? extends Contact> list = selectedContactList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Contact) it.next()).getId());
            }
            return smackUtils.createGroupId(arrayList);
        } catch (NoSuchAlgorithmException e) {
            LogInstrumentation.e(DEBUG_TAG, "something went wrong: couldn't create a group chatId for the given selectedContactList.");
            this.chatMetricsAnalytics.recordHandledException(e);
            return "";
        }
    }
}
