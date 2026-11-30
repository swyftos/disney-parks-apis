package com.go.disney.disneycruise.chat.data.managers;

import com.go.disney.disneycruise.athome.profile.di.DCLProfileModule;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactLocalDataSource;
import com.go.disney.disneycruise.chat.data.repository.Sources.ContactRemoteDataSource;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import org.bouncycastle.asn1.eac.EACTags;
import retrofit2.Response;

/* JADX INFO: compiled from: GetGuestsManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001(B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/managers/GetGuestsManager;", "", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactLocalDataSource;", "contactLocalDataSource", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactRemoteDataSource;", "contactRemoteDataSource", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactLocalDataSource;Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactRemoteDataSource;Lcom/go/disney/disneycruise/cache/GuestData;Lkotlinx/coroutines/CoroutineDispatcher;)V", "", "isGuestAuthenticated", "()Z", "Lcom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$Callback;", "callback", "", "getGuestData", "(Lcom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$Callback;)V", "successful", "onExecutionFinished", "(ZLcom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$Callback;)V", "execute", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactLocalDataSource;", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/ContactRemoteDataSource;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "executionInProgress", "Z", "getExecutionInProgress", "setExecutionInProgress", "(Z)V", "Callback", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetGuestsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetGuestsManager.kt\ncom/go/disney/disneycruise/chat/data/managers/GetGuestsManager\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,93:1\n47#2,4:94\n*S KotlinDebug\n*F\n+ 1 GetGuestsManager.kt\ncom/go/disney/disneycruise/chat/data/managers/GetGuestsManager\n*L\n30#1:94,4\n*E\n"})
public final class GetGuestsManager {
    private final ContactLocalDataSource contactLocalDataSource;
    private final ContactRemoteDataSource contactRemoteDataSource;
    private final CoroutineScope coroutineScope;
    private final CoroutineExceptionHandler exceptionHandler;
    private boolean executionInProgress;
    private final GuestData guestData;

    /* JADX INFO: compiled from: GetGuestsManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$Callback;", "", "onExecutionSuccessful", "", "onExecutionFailure", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void onExecutionFailure();

        void onExecutionSuccessful();
    }

    @Inject
    public GetGuestsManager(ContactLocalDataSource contactLocalDataSource, ContactRemoteDataSource contactRemoteDataSource, GuestData guestData, @Named(DCLProfileModule.IO_DISPATCHER) CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(contactLocalDataSource, "contactLocalDataSource");
        Intrinsics.checkNotNullParameter(contactRemoteDataSource, "contactRemoteDataSource");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.contactLocalDataSource = contactLocalDataSource;
        this.contactRemoteDataSource = contactRemoteDataSource;
        this.guestData = guestData;
        GetGuestsManager$special$$inlined$CoroutineExceptionHandler$1 getGuestsManager$special$$inlined$CoroutineExceptionHandler$1 = new GetGuestsManager$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.INSTANCE);
        this.exceptionHandler = getGuestsManager$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(dispatcher.plus(SupervisorKt.SupervisorJob$default(null, 1, null)).plus(getGuestsManager$special$$inlined$CoroutineExceptionHandler$1));
    }

    public final void execute(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isGuestAuthenticated() || this.executionInProgress) {
            return;
        }
        this.executionInProgress = true;
        getGuestData(callback);
    }

    private final boolean isGuestAuthenticated() {
        return this.guestData.isAuthenticated();
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1, reason: invalid class name */
    /* JADX INFO: compiled from: GetGuestsManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1", f = "GetGuestsManager.kt", i = {}, l = {59, 63, EACTags.DISPLAY_IMAGE}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGetGuestsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetGuestsManager.kt\ncom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$getGuestData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n774#2:94\n865#2,2:95\n*S KotlinDebug\n*F\n+ 1 GetGuestsManager.kt\ncom/go/disney/disneycruise/chat/data/managers/GetGuestsManager$getGuestData$1\n*L\n56#1:94\n56#1:95,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Callback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Callback callback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = callback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GetGuestsManager.this.new AnonymousClass1(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00aa, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c3, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10) == r0) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Contact> stateroomContacts = GetGuestsManager.this.contactLocalDataSource.getStateroomContacts();
                    Response<List<Contact>> stateroomGuests = GetGuestsManager.this.contactRemoteDataSource.getStateroomGuests();
                    if (stateroomGuests.isSuccessful()) {
                        List<Contact> listBody = stateroomGuests.body();
                        if (listBody != null) {
                            GetGuestsManager getGuestsManager = GetGuestsManager.this;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : listBody) {
                                Intrinsics.checkNotNull(stateroomContacts);
                                if (!CollectionsKt.toSet(stateroomContacts).contains((Contact) obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            getGuestsManager.contactLocalDataSource.saveStateRoomContact(arrayList);
                        }
                        MainCoroutineDispatcher main = Dispatchers.getMain();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(GetGuestsManager.this, this.$callback, null);
                        this.label = 1;
                        if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        MainCoroutineDispatcher main2 = Dispatchers.getMain();
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(GetGuestsManager.this, this.$callback, null);
                        this.label = 2;
                    }
                } else {
                    if (i != 1 && i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                e.printStackTrace();
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(GetGuestsManager.this, this.$callback, null);
                this.label = 3;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: GetGuestsManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$2", f = "GetGuestsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Callback $callback;
            int label;
            final /* synthetic */ GetGuestsManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(GetGuestsManager getGuestsManager, Callback callback, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = getGuestsManager;
                this.$callback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.onExecutionFinished(true, this.$callback);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: GetGuestsManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$3", f = "GetGuestsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Callback $callback;
            int label;
            final /* synthetic */ GetGuestsManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(GetGuestsManager getGuestsManager, Callback callback, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = getGuestsManager;
                this.$callback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.onExecutionFinished(false, this.$callback);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: GetGuestsManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.managers.GetGuestsManager$getGuestData$1$4", f = "GetGuestsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Callback $callback;
            int label;
            final /* synthetic */ GetGuestsManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(GetGuestsManager getGuestsManager, Callback callback, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = getGuestsManager;
                this.$callback = callback;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, this.$callback, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.onExecutionFinished(false, this.$callback);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void getGuestData(Callback callback) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass1(callback, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onExecutionFinished(boolean successful, Callback callback) {
        this.executionInProgress = false;
        if (successful) {
            callback.onExecutionSuccessful();
        } else {
            callback.onExecutionFailure();
        }
    }
}
