package com.disney.cruise.disneycruise.repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.data.menu.local.MenuLearnMoreDao;
import com.go.disney.disneycruise.onboard.model.LearnMore;
import com.go.disney.disneycruise.onboard.model.LearnMoreResponse;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: MenuLearnMoreRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/repositories/MenuLearnMoreRepository;", "", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/menu/local/MenuLearnMoreDao;", "menuLearnMoreDao", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/data/menu/local/MenuLearnMoreDao;)V", "Lcom/go/disney/disneycruise/onboard/model/LearnMore;", "learnMore", "", "saveLearnMoreData", "(Lcom/go/disney/disneycruise/onboard/model/LearnMore;)V", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/onboard/model/LearnMoreResponse;", "getRotationalDiningLearnMore", "()Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "Lcom/go/disney/disneycruise/onboard/data/menu/local/MenuLearnMoreDao;", "Lkotlinx/coroutines/CoroutineScope;", "repoScope", "Lkotlinx/coroutines/CoroutineScope;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MenuLearnMoreRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final MenuLearnMoreDao menuLearnMoreDao;
    private final CoroutineScope repoScope;

    public MenuLearnMoreRepository(AssemblyServiceApiClient assemblyServiceApiClient, MenuLearnMoreDao menuLearnMoreDao) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(menuLearnMoreDao, "menuLearnMoreDao");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.menuLearnMoreDao = menuLearnMoreDao;
        this.repoScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    }

    public final LiveData<LearnMoreResponse> getRotationalDiningLearnMore() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.assemblyServiceApiClient.getRotationalDiningLearnMore(new DclApiCallback<LearnMoreResponse>() { // from class: com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository.getRotationalDiningLearnMore.1
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                mutableLiveData.postValue(new LearnMoreResponse(null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                mutableLiveData.postValue(new LearnMoreResponse(null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseSuccess(LearnMoreResponse response, boolean fromCache) {
                if (response != null) {
                    MutableLiveData<LearnMoreResponse> mutableLiveData2 = mutableLiveData;
                    MenuLearnMoreRepository menuLearnMoreRepository = this;
                    mutableLiveData2.postValue(response);
                    LearnMore learnMore = response.getLearnMore();
                    if (learnMore != null) {
                        menuLearnMoreRepository.saveLearnMoreData(learnMore);
                    }
                }
            }
        });
        return mutableLiveData;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository$saveLearnMoreData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MenuLearnMoreRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.repositories.MenuLearnMoreRepository$saveLearnMoreData$1", f = "MenuLearnMoreRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C11881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ LearnMore $learnMore;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11881(LearnMore learnMore, Continuation<? super C11881> continuation) {
            super(2, continuation);
            this.$learnMore = learnMore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MenuLearnMoreRepository.this.new C11881(this.$learnMore, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                MenuLearnMoreRepository.this.menuLearnMoreDao.insert(this.$learnMore);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveLearnMoreData(LearnMore learnMore) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C11881(learnMore, null), 3, null);
    }
}
