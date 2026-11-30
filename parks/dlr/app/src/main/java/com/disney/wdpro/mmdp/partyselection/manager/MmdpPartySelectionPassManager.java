package com.disney.wdpro.mmdp.partyselection.manager;

import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.changetheme.easter.MmdpEasterStateMachine;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.exceptions.MmdpNoPasses;
import com.disney.wdpro.mmdp.common.exceptions.MmdpUserNotLoggedIn;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.model.MmdpUiPass;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0018H\u0096@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010*R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010,R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPartySelectionPassManager;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "guestPassesInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;", "passInformationRepository", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "passUiModelMapper", "digitalPassInformationMapper", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "themesCache", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;", "easterStateMachine", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;Lcom/disney/wdpro/httpclient/authentication/f;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;)V", "", "selectedPrimaryGuest", "()V", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$InitializationResult;", "init", "(Lcom/disney/wdpro/mmdp/common/model/FlowType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getCompletePassList", "()Ljava/util/List;", "getSelectedPasses", "Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;", "passEvent", "onPassEvent", "(Lcom/disney/wdpro/mmdp/partyselection/manager/MmdpPassManager$PassEvent;)V", "", "saveAllPasses", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "Lcom/disney/wdpro/mmdp/changetheme/easter/MmdpEasterStateMachine;", "passes", "Ljava/util/List;", "passIdPendingForThemeChange", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpPartySelectionPassManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPartySelectionPassManager.kt\ncom/disney/wdpro/mmdp/partyselection/manager/MmdpPartySelectionPassManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1617#2,9:116\n1869#2:125\n1870#2:127\n1626#2:128\n295#2,2:129\n295#2,2:132\n774#2:134\n865#2,2:135\n774#2:137\n865#2,2:138\n1563#2:140\n1634#2,3:141\n1#3:126\n1#3:131\n*S KotlinDebug\n*F\n+ 1 MmdpPartySelectionPassManager.kt\ncom/disney/wdpro/mmdp/partyselection/manager/MmdpPartySelectionPassManager\n*L\n50#1:116,9\n50#1:125\n50#1:127\n50#1:128\n51#1:129,2\n68#1:132,2\n75#1:134\n75#1:135,2\n106#1:137\n106#1:138,2\n106#1:140\n106#1:141,3\n50#1:126\n*E\n"})
public final class MmdpPartySelectionPassManager implements MmdpPassManager {

    @NotNull
    public static final String PASS_MANAGER_NOT_INITIALIZED = "PassManager hasn't been initialized. Please call the init method before using this class";

    @NotNull
    private final com.disney.wdpro.httpclient.authentication.f authenticationManager;

    @NotNull
    private final ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> digitalPassInformationMapper;

    @NotNull
    private final MmdpEasterStateMachine easterStateMachine;

    @NotNull
    private final MmdpGuestPassesDetailRepository guestPassesInformationRepository;

    @Nullable
    private String passIdPendingForThemeChange;

    @NotNull
    private final MmdpGuestDigitalPassInformationRepository passInformationRepository;

    @NotNull
    private final ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> passUiModelMapper;

    @NotNull
    private List<MmdpUiPass> passes;

    @NotNull
    private final MmdpThemesCache themesCache;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.partyselection.manager.MmdpPartySelectionPassManager$init$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.mmdp.partyselection.manager.MmdpPartySelectionPassManager", f = "MmdpPartySelectionPassManager.kt", i = {0, 0, 0}, l = {48}, m = "init", n = {"flowType", "swid", "$i$a$-let-MmdpPartySelectionPassManager$init$2"}, s = {"L$0", "L$1", "I$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MmdpPartySelectionPassManager.this.init(null, this);
        }
    }

    @Inject
    public MmdpPartySelectionPassManager(@NotNull MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository, @NotNull MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository, @NotNull com.disney.wdpro.httpclient.authentication.f fVar, @NotNull ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> modelMapper, @NotNull ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> modelMapper2, @NotNull MmdpThemesCache mmdpThemesCache, @NotNull MmdpEasterStateMachine mmdpEasterStateMachine) {
        Intrinsics.checkNotNullParameter(mmdpGuestPassesDetailRepository, "guestPassesInformationRepository");
        Intrinsics.checkNotNullParameter(mmdpGuestDigitalPassInformationRepository, "passInformationRepository");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(modelMapper, "passUiModelMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "digitalPassInformationMapper");
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        Intrinsics.checkNotNullParameter(mmdpEasterStateMachine, "easterStateMachine");
        this.guestPassesInformationRepository = mmdpGuestPassesDetailRepository;
        this.passInformationRepository = mmdpGuestDigitalPassInformationRepository;
        this.authenticationManager = fVar;
        this.passUiModelMapper = modelMapper;
        this.digitalPassInformationMapper = modelMapper2;
        this.themesCache = mmdpThemesCache;
        this.easterStateMachine = mmdpEasterStateMachine;
        this.passes = CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onPassEvent$lambda$0(MmdpPassManager.PassEvent passEvent, MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return Intrinsics.areEqual(mmdpUiPass.getId(), ((MmdpPassManager.PassEvent.PassSelected) passEvent).getPassId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpUiPass onPassEvent$lambda$1(MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return MmdpUiPass.copy$default(mmdpUiPass, null, null, null, false, true, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onPassEvent$lambda$2(MmdpPassManager.PassEvent passEvent, MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return Intrinsics.areEqual(mmdpUiPass.getId(), ((MmdpPassManager.PassEvent.PassUnselected) passEvent).getPassId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpUiPass onPassEvent$lambda$3(MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return MmdpUiPass.copy$default(mmdpUiPass, null, null, null, false, false, 15, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onPassEvent$lambda$4$2$0(String str, MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return Intrinsics.areEqual(mmdpUiPass.getId(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpUiPass onPassEvent$lambda$4$2$1(MmdpPassTheme mmdpPassTheme, MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return MmdpUiPass.copy$default(mmdpUiPass, null, null, mmdpPassTheme, false, false, 27, null);
    }

    private final void selectedPrimaryGuest() {
        Object next;
        Iterator<T> it = this.passes.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MmdpUiPass) next).getOwner().getAccountType() != MmdpDigitalPassInformation.DigitalPassAccountType.PRIMARY);
        final MmdpUiPass mmdpUiPass = (MmdpUiPass) next;
        if (mmdpUiPass != null) {
            this.passes = KotlinExtKt.update(this.passes, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.g
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MmdpPartySelectionPassManager.selectedPrimaryGuest$lambda$1$0(mmdpUiPass, (MmdpUiPass) obj));
                }
            }, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.h
                public final Object invoke(Object obj) {
                    return MmdpPartySelectionPassManager.selectedPrimaryGuest$lambda$1$1((MmdpUiPass) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectedPrimaryGuest$lambda$1$0(MmdpUiPass mmdpUiPass, MmdpUiPass mmdpUiPass2) {
        Intrinsics.checkNotNullParameter(mmdpUiPass2, "it");
        return Intrinsics.areEqual(mmdpUiPass2.getOwner().getId(), mmdpUiPass.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpUiPass selectedPrimaryGuest$lambda$1$1(MmdpUiPass mmdpUiPass) {
        Intrinsics.checkNotNullParameter(mmdpUiPass, "it");
        return MmdpUiPass.copy$default(mmdpUiPass, null, null, null, false, true, 15, null);
    }

    @Override // com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager
    @NotNull
    public List<MmdpUiPass> getCompletePassList() {
        return this.passes;
    }

    @Override // com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager
    @NotNull
    public List<MmdpUiPass> getSelectedPasses() {
        List<MmdpUiPass> list = this.passes;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MmdpUiPass) obj).getShouldBeProvisioned()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager
    @Nullable
    public Object init(@NotNull FlowType flowType, @NotNull Continuation<? super Result<? extends MmdpPassManager.InitializationResult>> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Object next;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object guestPassesDetail = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(guestPassesDetail);
            String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager);
            if (loggedInUserSwid == null) {
                return new Result.Failure(new MmdpUserNotLoggedIn());
            }
            MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository = this.guestPassesInformationRepository;
            List<String> listListOf = CollectionsKt.listOf(loggedInUserSwid);
            anonymousClass1.L$0 = flowType;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(loggedInUserSwid);
            anonymousClass1.I$0 = 0;
            anonymousClass1.label = 1;
            guestPassesDetail = mmdpGuestPassesDetailRepository.getGuestPassesDetail(listListOf, anonymousClass1);
            if (guestPassesDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowType = (FlowType) anonymousClass1.L$0;
            ResultKt.throwOnFailure(guestPassesDetail);
        }
        Result.Success success = (Result) guestPassesDetail;
        if (!(success instanceof Result.Success)) {
            if (success instanceof Result.Failure) {
                return success;
            }
            throw new NoWhenBranchMatchedException();
        }
        Result.Success success2 = success;
        List<MmdpDigitalPassInformation> guestPasses = ((MmdpGuestPassesDetail) success2.getData()).getGuestPasses();
        ModelMapper<MmdpDigitalPassInformation, MmdpUiPass> modelMapper = this.passUiModelMapper;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = guestPasses.iterator();
        while (it.hasNext()) {
            MmdpUiPass mmdpUiPass = (MmdpUiPass) modelMapper.map((MmdpDigitalPassInformation) it.next());
            if (mmdpUiPass != null) {
                arrayList.add(mmdpUiPass);
            }
        }
        this.passes = arrayList;
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((MmdpUiPass) next).getOwner().getAccountType() != MmdpDigitalPassInformation.DigitalPassAccountType.PRIMARY);
        MmdpUiPass mmdpUiPass2 = (MmdpUiPass) next;
        if (mmdpUiPass2 != null) {
            this.easterStateMachine.init$mmdp_lib_release(mmdpUiPass2.getTheme().getThemeId(), flowType);
        }
        if (flowType == FlowType.ENROLLMENT) {
            selectedPrimaryGuest();
        }
        if (this.passes.isEmpty()) {
            return new Result.Failure(new MmdpNoPasses());
        }
        return !((MmdpGuestPassesDetail) success2.getData()).getPassErrors().isEmpty() ? new Result.Success(MmdpPassManager.InitializationResult.SuccessfulWithWarnings.INSTANCE) : new Result.Success(MmdpPassManager.InitializationResult.Successful.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager
    public void onPassEvent(@NotNull final MmdpPassManager.PassEvent passEvent) throws NoWhenBranchMatchedException {
        Object next;
        Intrinsics.checkNotNullParameter(passEvent, "passEvent");
        if (passEvent instanceof MmdpPassManager.PassEvent.PassSelected) {
            this.passes = KotlinExtKt.update(this.passes, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.a
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MmdpPartySelectionPassManager.onPassEvent$lambda$0(passEvent, (MmdpUiPass) obj));
                }
            }, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.b
                public final Object invoke(Object obj) {
                    return MmdpPartySelectionPassManager.onPassEvent$lambda$1((MmdpUiPass) obj);
                }
            });
            return;
        }
        if (passEvent instanceof MmdpPassManager.PassEvent.PassUnselected) {
            this.passes = KotlinExtKt.update(this.passes, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.c
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(MmdpPartySelectionPassManager.onPassEvent$lambda$2(passEvent, (MmdpUiPass) obj));
                }
            }, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.d
                public final Object invoke(Object obj) {
                    return MmdpPartySelectionPassManager.onPassEvent$lambda$3((MmdpUiPass) obj);
                }
            });
            return;
        }
        if (passEvent instanceof MmdpPassManager.PassEvent.PassSelectedForThemeChange) {
            this.passIdPendingForThemeChange = ((MmdpPassManager.PassEvent.PassSelectedForThemeChange) passEvent).getPassId();
            return;
        }
        if (!(passEvent instanceof MmdpPassManager.PassEvent.PassThemeChanged)) {
            throw new NoWhenBranchMatchedException();
        }
        final String str = this.passIdPendingForThemeChange;
        if (str != null) {
            Iterator<T> it = this.passes.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                MmdpUiPass mmdpUiPass = (MmdpUiPass) next;
                if (Intrinsics.areEqual(mmdpUiPass.getId(), str) && mmdpUiPass.getOwner().getAccountType() == MmdpDigitalPassInformation.DigitalPassAccountType.PRIMARY) {
                    break;
                }
            }
            if (((MmdpUiPass) next) != null) {
                this.easterStateMachine.onNewThemeSelected$mmdp_lib_release(((MmdpPassManager.PassEvent.PassThemeChanged) passEvent).getThemeId());
            }
            final MmdpPassTheme themeById = this.themesCache.getThemeById(((MmdpPassManager.PassEvent.PassThemeChanged) passEvent).getThemeId());
            if (themeById != null) {
                this.passes = KotlinExtKt.update(this.passes, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.e
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(MmdpPartySelectionPassManager.onPassEvent$lambda$4$2$0(str, (MmdpUiPass) obj));
                    }
                }, new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.manager.f
                    public final Object invoke(Object obj) {
                        return MmdpPartySelectionPassManager.onPassEvent$lambda$4$2$1(themeById, (MmdpUiPass) obj);
                    }
                });
            }
        }
    }

    @Override // com.disney.wdpro.mmdp.partyselection.manager.MmdpPassManager
    @Nullable
    public Object saveAllPasses(@NotNull Continuation<? super Result<String>> continuation) {
        if (this.passes.isEmpty()) {
            return new Result.Failure(new IllegalStateException(PASS_MANAGER_NOT_INITIALIZED));
        }
        MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository = this.passInformationRepository;
        List<MmdpUiPass> list = this.passes;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((MmdpUiPass) obj).getShouldBeProvisioned()) {
                arrayList.add(obj);
            }
        }
        ModelMapper<MmdpUiPass, MmdpDigitalPassInformation> modelMapper = this.digitalPassInformationMapper;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((MmdpDigitalPassInformation) modelMapper.map((MmdpUiPass) it.next()));
        }
        return mmdpGuestDigitalPassInformationRepository.savePasses(arrayList2, continuation);
    }
}
