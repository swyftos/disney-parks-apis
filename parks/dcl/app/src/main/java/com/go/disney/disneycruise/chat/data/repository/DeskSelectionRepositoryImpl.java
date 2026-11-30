package com.go.disney.disneycruise.chat.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.onboard.model.GuestServicesContacts;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesManager;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import org.jivesoftware.smackx.workgroup.packet.WorkgroupInformation;

/* JADX INFO: compiled from: DeskSelectionRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0017J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0016H\u0017J\u0010\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepositoryImpl;", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "localDataSource", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/VirtualGuestServicesLocalDataSource;", "virtualGuestServicesManager", "Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesManager;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/Sources/VirtualGuestServicesLocalDataSource;Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesManager;)V", "_refreshInProgress", "Landroidx/lifecycle/MutableLiveData;", "", "refreshInProgress", "Landroidx/lifecycle/LiveData;", "getRefreshInProgress", "()Landroidx/lifecycle/LiveData;", "repositoryScope", "Lkotlinx/coroutines/CoroutineScope;", "getGuestServicesContacts", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeskContacts", "getWorkGroupName", "", "workgroupId", "getContacts", "isWorkgroup", WorkgroupInformation.ELEMENT_NAME, "getWorkGroupId", "workgroupChatId", "refreshGuestServicesContacts", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeskSelectionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeskSelectionRepository.kt\ncom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
public final class DeskSelectionRepositoryImpl implements DeskSelectionRepository {
    private final MutableLiveData<Boolean> _refreshInProgress;
    private final VirtualGuestServicesLocalDataSource localDataSource;
    private final LiveData<Boolean> refreshInProgress;
    private final CoroutineScope repositoryScope;
    private final VirtualGuestServicesManager virtualGuestServicesManager;

    @Inject
    public DeskSelectionRepositoryImpl(VirtualGuestServicesLocalDataSource localDataSource, VirtualGuestServicesManager virtualGuestServicesManager) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(virtualGuestServicesManager, "virtualGuestServicesManager");
        this.localDataSource = localDataSource;
        this.virtualGuestServicesManager = virtualGuestServicesManager;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._refreshInProgress = mutableLiveData;
        this.refreshInProgress = mutableLiveData;
        this.repositoryScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public LiveData<Boolean> getRefreshInProgress() {
        return this.refreshInProgress;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl$getGuestServicesContacts$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeskSelectionRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/model/GuestServicesContacts;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl$getGuestServicesContacts$2", f = "DeskSelectionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GuestServicesContacts>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskSelectionRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GuestServicesContacts> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return DeskSelectionRepositoryImpl.this.getContacts();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public Object getGuestServicesContacts(Continuation<? super GuestServicesContacts> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public GuestServicesContacts getDeskContacts() {
        return getContacts();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl$getWorkGroupName$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeskSelectionRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl$getWorkGroupName$1", f = "DeskSelectionRepository.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $workgroupId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$workgroupId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DeskSelectionRepositoryImpl.this.new AnonymousClass1(this.$workgroupId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<GuestServicesContacts.Section> sections;
            Object next;
            String title;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeskSelectionRepositoryImpl deskSelectionRepositoryImpl = DeskSelectionRepositoryImpl.this;
                this.label = 1;
                obj = deskSelectionRepositoryImpl.getGuestServicesContacts(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GuestServicesContacts guestServicesContacts = (GuestServicesContacts) obj;
            if (guestServicesContacts == null || (sections = guestServicesContacts.getSections()) == null) {
                return "Guest Services";
            }
            String str = this.$workgroupId;
            Iterator<T> it = sections.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((GuestServicesContacts.Section) next).getWorkgroupId(), str));
            GuestServicesContacts.Section section = (GuestServicesContacts.Section) next;
            return (section == null || (title = section.getTitle()) == null) ? "Guest Services" : title;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public String getWorkGroupName(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        return (String) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(workgroupId, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GuestServicesContacts getContacts() {
        VirtualGuestServicesInfo virtualGuestServicesInfo = this.localDataSource.getVirtualGuestServicesInfo();
        if (virtualGuestServicesInfo != null) {
            return virtualGuestServicesInfo.getGuestServicesContacts();
        }
        return null;
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public boolean isWorkgroup(String workgroup) {
        List<GuestServicesContacts.Section> sections;
        Object next;
        Intrinsics.checkNotNullParameter(workgroup, "workgroup");
        GuestServicesContacts deskContacts = getDeskContacts();
        if (deskContacts == null || (sections = deskContacts.getSections()) == null) {
            return false;
        }
        Iterator<T> it = sections.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals(((GuestServicesContacts.Section) next).getId(), workgroup, true));
        return ((GuestServicesContacts.Section) next) != null;
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public String getWorkGroupId(String workgroupChatId) {
        List<GuestServicesContacts.Section> sections;
        Object next;
        String workgroupId;
        String lowerCase;
        Intrinsics.checkNotNullParameter(workgroupChatId, "workgroupChatId");
        String workgroup = ChatUtils.getWorkgroup(workgroupChatId);
        Intrinsics.checkNotNullExpressionValue(workgroup, "getWorkgroup(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase2 = workgroup.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        GuestServicesContacts deskContacts = getDeskContacts();
        if (deskContacts == null || (sections = deskContacts.getSections()) == null) {
            return "";
        }
        Iterator<T> it = sections.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String id = ((GuestServicesContacts.Section) next).getId();
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            lowerCase = id.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } while (!Intrinsics.areEqual(lowerCase, lowerCase2));
        GuestServicesContacts.Section section = (GuestServicesContacts.Section) next;
        return (section == null || (workgroupId = section.getWorkgroupId()) == null) ? "" : workgroupId;
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository
    public void refreshGuestServicesContacts() {
        this._refreshInProgress.setValue(Boolean.TRUE);
        this.virtualGuestServicesManager.getDeskContacts(new OnVirtualGuestServicesListener() { // from class: com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepositoryImpl.refreshGuestServicesContacts.1
            @Override // com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener
            public void onSuccess(VirtualGuestServicesInfo virtualGuestServicesInfo) {
                BuildersKt__Builders_commonKt.launch$default(DeskSelectionRepositoryImpl.this.repositoryScope, null, null, new DeskSelectionRepositoryImpl$refreshGuestServicesContacts$1$onSuccess$1(virtualGuestServicesInfo, DeskSelectionRepositoryImpl.this, null), 3, null);
            }

            @Override // com.go.disney.disneycruise.onboard.settings.OnVirtualGuestServicesListener
            public void onFailed() {
                DeskSelectionRepositoryImpl.this._refreshInProgress.setValue(Boolean.FALSE);
            }
        });
    }
}
