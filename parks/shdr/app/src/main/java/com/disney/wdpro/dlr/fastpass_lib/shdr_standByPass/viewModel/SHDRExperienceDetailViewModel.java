package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassExperienceGroup;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassExperiencesOffers;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassOfferResponse;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffers;
import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassTimeAndExperienceOffersWithConflicts;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailUiState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmOfferState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.fastpassui.model.LockOffer;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u00100\u001a\u0002012\u0006\u0010.\u001a\u00020/J\b\u00102\u001a\u000201H\u0002J\u0006\u00103\u001a\u000204J\b\u00105\u001a\u000204H\u0002J(\u00106\u001a\u0002042\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0002J(\u0010$\u001a\u0002012\u0006\u00107\u001a\u0002082\u000e\u0010:\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;2\u0006\u0010=\u001a\u00020>H\u0002J\u0006\u0010?\u001a\u000201J\u0006\u0010@\u001a\u000201J\u0006\u0010A\u001a\u000201R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRExperienceDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/app/Application;", "time", "Lcom/disney/wdpro/commons/Time;", "standbyPassManager", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;Lcom/disney/wdpro/support/acp/ACPUtils;)V", "_experienceDetailUiState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailUiState;", "experienceDetailUiState", "Landroidx/lifecycle/LiveData;", "getExperienceDetailUiState", "()Landroidx/lifecycle/LiveData;", "_showErrorBanner", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "showErrorBanner", "getShowErrorBanner", "_showMulanDialog", "", "showMulanDialog", "getShowMulanDialog", "_showConflictDialog", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceConflictDialog;", "showConflictDialog", "getShowConflictDialog", "_navigateToPreviewAndConfirm", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "navigateToPreviewAndConfirm", "getNavigateToPreviewAndConfirm", "chooseAnExperienceAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "commonAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "experienceDetailCopy", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$DSPExperienceDetailCopy;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "init", "", "updateUiStateByArgument", "onClickConfirmButton", "Lkotlinx/coroutines/Job;", "refreshExperience", "lockOffer", "facilityDbId", "", "offerId", "conflicts", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "trackExperienceDetailGetClick", "trackExperienceDetailGalleryClick", "trackExperienceDetailPageView", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRExperienceDetailViewModel extends ViewModel {
    private final MutableLiveData _experienceDetailUiState;
    private final SingleLiveEvent<SHDRReviewAndConfirmArguments> _navigateToPreviewAndConfirm;
    private final SingleLiveEvent<SHDRChooseAnExperienceConflictDialog> _showConflictDialog;
    private final SingleLiveEvent<SHDRErrorBanner> _showErrorBanner;
    private final SingleLiveEvent<Boolean> _showMulanDialog;
    private final ACPUtils acpUtils;
    private SHDRExperienceDetailArguments arguments;
    private final SHDRDspExpansionAcpUtils.ChooseAnExperience chooseAnExperienceAcp;
    private final SHDRDspExpansionAcpUtils.Common commonAcp;
    private final Application context;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy experienceDetailCopy;
    private final LiveData experienceDetailUiState;
    private final LiveData navigateToPreviewAndConfirm;
    private final LiveData showConflictDialog;
    private final LiveData showErrorBanner;
    private final LiveData showMulanDialog;
    private final SHDRStandByPassManager standbyPassManager;
    private final Time time;
    private final SHDRSBPTrackingHelper trackingHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$lockOffer$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$lockOffer$1", f = "SHDRExperienceDetailViewModel.kt", l = {157}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<SHDRGuestInfo> $conflicts;
        final /* synthetic */ String $facilityDbId;
        final /* synthetic */ String $offerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, List<SHDRGuestInfo> list, Continuation continuation) {
            super(2, continuation);
            this.$offerId = str;
            this.$facilityDbId = str2;
            this.$conflicts = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel) {
            sHDRExperienceDetailViewModel.refreshExperience();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRExperienceDetailViewModel.this.new AnonymousClass1(this.$offerId, this.$facilityDbId, this.$conflicts, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SHDRReviewAndConfirmOfferState normal;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SHDRExperienceDetailViewModel.this._showMulanDialog.setValue(Boxing.boxBoolean(true));
                    SHDRStandByPassManager sHDRStandByPassManager = SHDRExperienceDetailViewModel.this.standbyPassManager;
                    String str = this.$offerId;
                    this.label = 1;
                    obj = sHDRStandByPassManager.lockOffer(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LockOffer lockOffer = (LockOffer) obj;
                if (lockOffer.hasOfferChanged()) {
                    String id = lockOffer.getOffer().getOfferTime().getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    Date startDateTime = lockOffer.getOffer().getOfferTime().getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
                    Date endDateTime = lockOffer.getOffer().getOfferTime().getEndDateTime();
                    Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
                    normal = new SHDRReviewAndConfirmOfferState.NextSelection(id, startDateTime, endDateTime);
                } else {
                    String id2 = lockOffer.getOffer().getOfferTime().getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    Date startDateTime2 = lockOffer.getOffer().getOfferTime().getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
                    Date endDateTime2 = lockOffer.getOffer().getOfferTime().getEndDateTime();
                    Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
                    normal = new SHDRReviewAndConfirmOfferState.Normal(id2, startDateTime2, endDateTime2);
                }
                SHDRExperienceDetailViewModel.this.navigateToPreviewAndConfirm(this.$facilityDbId, this.$conflicts, normal);
            } catch (UnSuccessStatusException e) {
                if (e.getStatusCode() == 409) {
                    SingleLiveEvent singleLiveEvent = SHDRExperienceDetailViewModel.this._showErrorBanner;
                    String title = SHDRExperienceDetailViewModel.this.experienceDetailCopy.getTitle();
                    String message = SHDRExperienceDetailViewModel.this.experienceDetailCopy.getMessage();
                    final SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = SHDRExperienceDetailViewModel.this;
                    singleLiveEvent.setValue(new SHDRErrorBanner(title, message, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$lockOffer$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRExperienceDetailViewModel.AnonymousClass1.invokeSuspend$lambda$0(sHDRExperienceDetailViewModel);
                        }
                    }));
                } else {
                    SHDRExperienceDetailViewModel.this.navigateToPreviewAndConfirm(this.$facilityDbId, this.$conflicts, SHDRReviewAndConfirmOfferState.NotAvailable.INSTANCE);
                }
            } finally {
                SHDRExperienceDetailViewModel.this._showMulanDialog.setValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$onClickConfirmButton$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$onClickConfirmButton$1", f = "SHDRExperienceDetailViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C03411 extends SuspendLambda implements Function2 {
        int label;

        C03411(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel, SHDRExperienceDetailArguments sHDRExperienceDetailArguments) {
            String id = sHDRExperienceDetailArguments.getFinderItem().getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            sHDRExperienceDetailViewModel.lockOffer(id, sHDRExperienceDetailArguments.getOfferId(), sHDRExperienceDetailArguments.getGuestsWithConflicts());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel) {
            sHDRExperienceDetailViewModel.refreshExperience();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRExperienceDetailViewModel.this.new C03411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final SHDRExperienceDetailArguments sHDRExperienceDetailArguments = SHDRExperienceDetailViewModel.this.arguments;
            if (sHDRExperienceDetailArguments == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRExperienceDetailArguments = null;
            }
            if (sHDRExperienceDetailArguments.getOfferId() == null) {
                return Unit.INSTANCE;
            }
            if (sHDRExperienceDetailArguments.getGuestsWithConflicts() != null) {
                SingleLiveEvent singleLiveEvent = SHDRExperienceDetailViewModel.this._showConflictDialog;
                ArrayList<SHDRGuestInfo> guestsWithConflicts = sHDRExperienceDetailArguments.getGuestsWithConflicts();
                SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = SHDRExperienceDetailViewModel.this;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guestsWithConflicts, 10));
                for (SHDRGuestInfo sHDRGuestInfo : guestsWithConflicts) {
                    arrayList.add(SHDRDSPExtensUtilsKt.getDspDisplayName(sHDRExperienceDetailViewModel.context, sHDRGuestInfo.getName(), sHDRGuestInfo.getId()));
                }
                String conflictDialogTitle = SHDRExperienceDetailViewModel.this.chooseAnExperienceAcp.getConflictDialogTitle();
                String conflictDialogMessage = SHDRExperienceDetailViewModel.this.chooseAnExperienceAcp.getConflictDialogMessage();
                String conflictDialogActiveButton = SHDRExperienceDetailViewModel.this.chooseAnExperienceAcp.getConflictDialogActiveButton();
                String conflictDialogInactiveButton = SHDRExperienceDetailViewModel.this.chooseAnExperienceAcp.getConflictDialogInactiveButton();
                boolean z = sHDRExperienceDetailArguments.getGuests().size() != sHDRExperienceDetailArguments.getGuestsWithConflicts().size();
                final SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel2 = SHDRExperienceDetailViewModel.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$onClickConfirmButton$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return SHDRExperienceDetailViewModel.C03411.invokeSuspend$lambda$1(sHDRExperienceDetailViewModel2, sHDRExperienceDetailArguments);
                    }
                };
                final SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel3 = SHDRExperienceDetailViewModel.this;
                singleLiveEvent.setValue(new SHDRChooseAnExperienceConflictDialog(arrayList, conflictDialogTitle, conflictDialogMessage, conflictDialogActiveButton, conflictDialogInactiveButton, z, function0, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$onClickConfirmButton$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: invoke */
                    public final Object mo3339invoke() {
                        return SHDRExperienceDetailViewModel.C03411.invokeSuspend$lambda$2(sHDRExperienceDetailViewModel3);
                    }
                }));
            } else {
                SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel4 = SHDRExperienceDetailViewModel.this;
                String id = sHDRExperienceDetailArguments.getFinderItem().getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                sHDRExperienceDetailViewModel4.lockOffer(id, sHDRExperienceDetailArguments.getOfferId(), null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$refreshExperience$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRExperienceDetailViewModel$refreshExperience$1", f = "SHDRExperienceDetailViewModel.kt", l = {122}, m = "invokeSuspend")
    static final class C03421 extends SuspendLambda implements Function2 {
        int label;

        C03421(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRExperienceDetailViewModel.this.new C03421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SHDRExperienceDetailArguments sHDRExperienceDetailArguments;
            Object objRefreshExperienceOffer;
            SHDRExperienceDetailArguments sHDRExperienceDetailArguments2;
            List<DLRFastPassExperienceGroup> experienceGroups;
            DLRFastPassExperienceGroup dLRFastPassExperienceGroup;
            List<DLRFastPassExperiencesOffers> experiences;
            DLRFastPassExperiencesOffers dLRFastPassExperiencesOffers;
            List<DLRFastPassOfferResponse> offers;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = SHDRExperienceDetailViewModel.this.arguments;
                    if (sHDRExperienceDetailArguments3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        sHDRExperienceDetailArguments3 = null;
                    }
                    ArrayList<SHDRGuestInfo> guests = sHDRExperienceDetailArguments3.getGuests();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
                    Iterator<T> it = guests.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SHDRGuestInfo) it.next()).getId());
                    }
                    SHDRStandByPassManager sHDRStandByPassManager = SHDRExperienceDetailViewModel.this.standbyPassManager;
                    SHDRExperienceDetailArguments sHDRExperienceDetailArguments4 = SHDRExperienceDetailViewModel.this.arguments;
                    if (sHDRExperienceDetailArguments4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        sHDRExperienceDetailArguments4 = null;
                    }
                    Date startDate = sHDRExperienceDetailArguments4.getStartDate();
                    SHDRExperienceDetailArguments sHDRExperienceDetailArguments5 = SHDRExperienceDetailViewModel.this.arguments;
                    if (sHDRExperienceDetailArguments5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        sHDRExperienceDetailArguments5 = null;
                    }
                    String originalExperienceId = sHDRExperienceDetailArguments5.getOriginalExperienceId();
                    SHDRExperienceDetailArguments sHDRExperienceDetailArguments6 = SHDRExperienceDetailViewModel.this.arguments;
                    if (sHDRExperienceDetailArguments6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        sHDRExperienceDetailArguments6 = null;
                    }
                    String categoryCode = sHDRExperienceDetailArguments6.getCategoryCode();
                    this.label = 1;
                    objRefreshExperienceOffer = sHDRStandByPassManager.refreshExperienceOffer(arrayList, startDate, originalExperienceId, categoryCode, this);
                    if (objRefreshExperienceOffer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objRefreshExperienceOffer = obj;
                }
                DLRFastPassTimeAndExperienceOffers originalData = ((DLRFastPassTimeAndExperienceOffersWithConflicts) objRefreshExperienceOffer).getOriginalData();
                DLRFastPassOfferResponse dLRFastPassOfferResponse = (originalData == null || (experienceGroups = originalData.getExperienceGroups()) == null || (dLRFastPassExperienceGroup = experienceGroups.get(0)) == null || (experiences = dLRFastPassExperienceGroup.getExperiences()) == null || (dLRFastPassExperiencesOffers = experiences.get(0)) == null || (offers = dLRFastPassExperiencesOffers.getOffers()) == null) ? null : offers.get(0);
                if (dLRFastPassOfferResponse != null) {
                    SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel = SHDRExperienceDetailViewModel.this;
                    SHDRExperienceDetailArguments sHDRExperienceDetailArguments7 = sHDRExperienceDetailViewModel.arguments;
                    if (sHDRExperienceDetailArguments7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        sHDRExperienceDetailArguments2 = null;
                    } else {
                        sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments7;
                    }
                    sHDRExperienceDetailViewModel.arguments = SHDRExperienceDetailArguments.copy$default(sHDRExperienceDetailArguments2, null, null, dLRFastPassOfferResponse.getId(), dLRFastPassOfferResponse.getStartDateTime(), dLRFastPassOfferResponse.getEndDateTime(), null, null, null, null, 483, null);
                }
                SHDRExperienceDetailViewModel.this.updateUiStateByArgument();
            } catch (UnSuccessStatusException e) {
                if (e.getStatusCode() != 410) {
                    throw e;
                }
                SHDRExperienceDetailViewModel sHDRExperienceDetailViewModel2 = SHDRExperienceDetailViewModel.this;
                SHDRExperienceDetailArguments sHDRExperienceDetailArguments8 = sHDRExperienceDetailViewModel2.arguments;
                if (sHDRExperienceDetailArguments8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRExperienceDetailArguments = null;
                } else {
                    sHDRExperienceDetailArguments = sHDRExperienceDetailArguments8;
                }
                sHDRExperienceDetailViewModel2.arguments = SHDRExperienceDetailArguments.copy$default(sHDRExperienceDetailArguments, null, null, null, null, null, null, null, null, null, 507, null);
                SHDRExperienceDetailViewModel.this.updateUiStateByArgument();
            }
            return Unit.INSTANCE;
        }
    }

    @Inject
    public SHDRExperienceDetailViewModel(Application context, Time time, SHDRStandByPassManager standbyPassManager, SHDRSBPTrackingHelper trackingHelper, ACPUtils acpUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(standbyPassManager, "standbyPassManager");
        Intrinsics.checkNotNullParameter(trackingHelper, "trackingHelper");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        this.context = context;
        this.time = time;
        this.standbyPassManager = standbyPassManager;
        this.trackingHelper = trackingHelper;
        this.acpUtils = acpUtils;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._experienceDetailUiState = mutableLiveData;
        this.experienceDetailUiState = mutableLiveData;
        SingleLiveEvent<SHDRErrorBanner> singleLiveEvent = new SingleLiveEvent<>();
        this._showErrorBanner = singleLiveEvent;
        this.showErrorBanner = singleLiveEvent;
        SingleLiveEvent<Boolean> singleLiveEvent2 = new SingleLiveEvent<>();
        this._showMulanDialog = singleLiveEvent2;
        this.showMulanDialog = singleLiveEvent2;
        SingleLiveEvent<SHDRChooseAnExperienceConflictDialog> singleLiveEvent3 = new SingleLiveEvent<>();
        this._showConflictDialog = singleLiveEvent3;
        this.showConflictDialog = singleLiveEvent3;
        SingleLiveEvent<SHDRReviewAndConfirmArguments> singleLiveEvent4 = new SingleLiveEvent<>();
        this._navigateToPreviewAndConfirm = singleLiveEvent4;
        this.navigateToPreviewAndConfirm = singleLiveEvent4;
        this.chooseAnExperienceAcp = new SHDRDspExpansionAcpUtils.ChooseAnExperience(acpUtils);
        this.commonAcp = new SHDRDspExpansionAcpUtils.Common(acpUtils);
        this.experienceDetailCopy = new SHDRDspExpansionAcpUtils.DSPExperienceDetailCopy(acpUtils);
        this.coroutineExceptionHandler = new SHDRExperienceDetailViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job lockOffer(String facilityDbId, String offerId, List<SHDRGuestInfo> conflicts) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new AnonymousClass1(offerId, facilityDbId, conflicts, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToPreviewAndConfirm(String facilityDbId, List<SHDRGuestInfo> conflicts, SHDRReviewAndConfirmOfferState offerState) {
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = this.arguments;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = null;
        if (sHDRExperienceDetailArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments = null;
        }
        String originalExperienceId = sHDRExperienceDetailArguments.getOriginalExperienceId();
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = this.arguments;
        if (sHDRExperienceDetailArguments3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments3 = null;
        }
        String categoryCode = sHDRExperienceDetailArguments3.getCategoryCode();
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments4 = this.arguments;
        if (sHDRExperienceDetailArguments4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
        } else {
            sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments4;
        }
        this._navigateToPreviewAndConfirm.setValue(new SHDRReviewAndConfirmArguments(originalExperienceId, facilityDbId, categoryCode, offerState, sHDRExperienceDetailArguments2.getGuests(), conflicts));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job refreshExperience() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03421(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateUiStateByArgument() {
        Object notAvailable;
        String formattedString;
        String formattedString2;
        MutableLiveData mutableLiveData = this._experienceDetailUiState;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = this.arguments;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = null;
        if (sHDRExperienceDetailArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments = null;
        }
        if (sHDRExperienceDetailArguments.getOfferId() != null) {
            SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = this.arguments;
            if (sHDRExperienceDetailArguments3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRExperienceDetailArguments3 = null;
            }
            Date startTime = sHDRExperienceDetailArguments3.getStartTime();
            String str = "";
            if (startTime == null || (formattedString = SHDRDSPExtensUtilsKt.toFormattedString(startTime, this.context, this.time)) == null) {
                formattedString = "";
            }
            SHDRExperienceDetailArguments sHDRExperienceDetailArguments4 = this.arguments;
            if (sHDRExperienceDetailArguments4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
            } else {
                sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments4;
            }
            Date endTime = sHDRExperienceDetailArguments2.getEndTime();
            if (endTime != null && (formattedString2 = SHDRDSPExtensUtilsKt.toFormattedString(endTime, this.context, this.time)) != null) {
                str = formattedString2;
            }
            String string = this.context.getString(R.string.play_time);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this.context.getString(com.disney.wdpro.facilityui.R.string.finder_detail_dsp_receive_wait_card_text);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            notAvailable = new SHDRExperienceDetailUiState.Available(string, formattedString + " - " + str, string2);
        } else {
            String notAvailableNotice = this.experienceDetailCopy.getNotAvailableNotice();
            String string3 = this.context.getString(com.disney.wdpro.facilityui.R.string.finder_detail_dsp_finished_wait_card_text);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            notAvailable = new SHDRExperienceDetailUiState.NotAvailable(notAvailableNotice, string3);
        }
        mutableLiveData.setValue(notAvailable);
    }

    public final LiveData getExperienceDetailUiState() {
        return this.experienceDetailUiState;
    }

    public final LiveData getNavigateToPreviewAndConfirm() {
        return this.navigateToPreviewAndConfirm;
    }

    public final LiveData getShowConflictDialog() {
        return this.showConflictDialog;
    }

    public final LiveData getShowErrorBanner() {
        return this.showErrorBanner;
    }

    public final LiveData getShowMulanDialog() {
        return this.showMulanDialog;
    }

    public final void init(SHDRExperienceDetailArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (this.arguments == null) {
            this.arguments = arguments;
        }
        updateUiStateByArgument();
    }

    public final Job onClickConfirmButton() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03411(null), 2, null);
    }

    public final void trackExperienceDetailGalleryClick() {
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = this.arguments;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = null;
        if (sHDRExperienceDetailArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments = null;
        }
        String type = sHDRExperienceDetailArguments.getFinderItem().getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = this.arguments;
        if (sHDRExperienceDetailArguments3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
        } else {
            sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments3;
        }
        sHDRSBPTrackingHelper.trackExperienceDetailGalleryClick(type, sHDRExperienceDetailArguments2.getOriginalExperienceId());
    }

    public final void trackExperienceDetailGetClick() {
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = this.arguments;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = null;
        if (sHDRExperienceDetailArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments = null;
        }
        int size = sHDRExperienceDetailArguments.getGuests().size();
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = this.arguments;
        if (sHDRExperienceDetailArguments3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments3 = null;
        }
        ArrayList<SHDRGuestInfo> guestsWithConflicts = sHDRExperienceDetailArguments3.getGuestsWithConflicts();
        int size2 = size - (guestsWithConflicts != null ? guestsWithConflicts.size() : 0);
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments4 = this.arguments;
        if (sHDRExperienceDetailArguments4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments4 = null;
        }
        Date startTime = sHDRExperienceDetailArguments4.getStartTime();
        if (startTime != null) {
            long time = startTime.getTime();
            SHDRExperienceDetailArguments sHDRExperienceDetailArguments5 = this.arguments;
            if (sHDRExperienceDetailArguments5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRExperienceDetailArguments5 = null;
            }
            Date endTime = sHDRExperienceDetailArguments5.getEndTime();
            if (endTime != null) {
                long time2 = endTime.getTime();
                String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, time);
                String date24Hour2 = DateTimeUtil.formatDate24Hour(this.context, this.time, time2);
                SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
                SHDRExperienceDetailArguments sHDRExperienceDetailArguments6 = this.arguments;
                if (sHDRExperienceDetailArguments6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRExperienceDetailArguments6 = null;
                }
                String type = sHDRExperienceDetailArguments6.getFinderItem().getType().getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                SHDRExperienceDetailArguments sHDRExperienceDetailArguments7 = this.arguments;
                if (sHDRExperienceDetailArguments7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRExperienceDetailArguments7 = null;
                }
                String originalExperienceId = sHDRExperienceDetailArguments7.getOriginalExperienceId();
                String strValueOf = String.valueOf(size2);
                SHDRExperienceDetailArguments sHDRExperienceDetailArguments8 = this.arguments;
                if (sHDRExperienceDetailArguments8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                } else {
                    sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments8;
                }
                String name = sHDRExperienceDetailArguments2.getFinderItem().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                sHDRSBPTrackingHelper.trackExperienceDetailGetClick(type, originalExperienceId, strValueOf, name, date24Hour + Constants.STRIP_LINE + date24Hour2);
            }
        }
    }

    public final void trackExperienceDetailPageView() {
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments = this.arguments;
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments2 = null;
        if (sHDRExperienceDetailArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRExperienceDetailArguments = null;
        }
        String type = sHDRExperienceDetailArguments.getFinderItem().getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        SHDRExperienceDetailArguments sHDRExperienceDetailArguments3 = this.arguments;
        if (sHDRExperienceDetailArguments3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
        } else {
            sHDRExperienceDetailArguments2 = sHDRExperienceDetailArguments3;
        }
        sHDRSBPTrackingHelper.trackExperienceDetailPageView(type, sHDRExperienceDetailArguments2.getOriginalExperienceId());
    }
}
