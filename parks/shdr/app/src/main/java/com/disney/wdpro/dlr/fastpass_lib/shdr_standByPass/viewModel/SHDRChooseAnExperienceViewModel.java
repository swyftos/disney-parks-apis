package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.livedata.SingleLiveEvent;
import com.disney.wdpro.dlr.fastpass_lib.R;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceConflictDialog;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRErrorBanner;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRExperienceDetailArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRGuestInfo;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmArguments;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRReviewAndConfirmOfferState;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDSPExtensUtilsKt;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.util.SHDRDspExpansionAcpUtils;
import com.disney.wdpro.facility.model.DSPSchedule;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.OperationSchedule;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.fastpassui.business.tranformer.ExperienceTransformer;
import com.disney.wdpro.fastpassui.model.Experience;
import com.disney.wdpro.fastpassui.model.ExperienceOfferSets;
import com.disney.wdpro.fastpassui.model.GuestConflicts;
import com.disney.wdpro.fastpassui.model.LockOffer;
import com.disney.wdpro.fastpassui.model.OfferTime;
import com.disney.wdpro.httpclient.UnSuccessStatusException;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.sorter.SimplifiedChineseSorter;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010F\u001a\u00020\u00182\u0006\u00108\u001a\u000209J\b\u0010G\u001a\u00020HH\u0002J\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@¢\u0006\u0002\u0010JJ\u0018\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J(\u0010L\u001a\u000e\u0012\u0004\u0012\u00020N\u0012\u0004\u0012\u00020N0M2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u0010H\u0082@¢\u0006\u0002\u0010QJ\u0006\u0010R\u001a\u00020HJ*\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020N2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020W2\b\u0010Y\u001a\u0004\u0018\u00010NH\u0002J2\u0010Z\u001a\u00020[2\u0006\u0010U\u001a\u00020N2\u0006\u0010\\\u001a\u00020]2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020W2\b\u0010Y\u001a\u0004\u0018\u00010NH\u0002J\"\u0010^\u001a\u00020H2\u0006\u0010U\u001a\u00020N2\u0006\u0010_\u001a\u00020N2\b\u0010`\u001a\u0004\u0018\u00010NH\u0002J \u0010a\u001a\u00020H2\u0006\u0010U\u001a\u00020N2\u0006\u0010V\u001a\u00020W2\u0006\u0010`\u001a\u00020NH\u0002J \u0010b\u001a\u00020\u00182\u0006\u0010U\u001a\u00020N2\u0006\u0010c\u001a\u00020W2\u0006\u0010d\u001a\u00020[H\u0002J0\u0010e\u001a\u00020H2\u0006\u0010U\u001a\u00020N2\u0006\u0010_\u001a\u00020N2\u0006\u0010`\u001a\u00020N2\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010\u0010H\u0002J0\u0010&\u001a\u00020\u00182\u0006\u0010U\u001a\u00020N2\u0006\u0010_\u001a\u00020N2\u000e\u0010f\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010\u00102\u0006\u0010h\u001a\u00020iH\u0002J\u0010\u0010&\u001a\u00020\u00182\u0006\u00108\u001a\u00020%H\u0002J\b\u0010j\u001a\u00020\u0018H\u0002J\b\u0010k\u001a\u00020\u0018H\u0002J\b\u0010l\u001a\u00020\u0018H\u0002J\b\u0010m\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0015R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0015R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0015R\u0014\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0013¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0015R\u000e\u00108\u001a\u000209X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/viewModel/SHDRChooseAnExperienceViewModel;", "Landroidx/lifecycle/ViewModel;", "context", "Landroid/app/Application;", "time", "Lcom/disney/wdpro/commons/Time;", "standbyPassManager", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "trackingHelper", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;", "<init>", "(Landroid/app/Application;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/manager/SHDRStandByPassManager;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/tracking/SHDRSBPTrackingHelper;)V", "_items", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", FacilityTypeSelectorFragment.ITEMS_ARGS, "Landroidx/lifecycle/LiveData;", "getItems", "()Landroidx/lifecycle/LiveData;", "_editGroup", "Lcom/disney/wdpro/commons/livedata/SingleLiveEvent;", "", "editGroup", "getEditGroup", "_changeCategory", "changeCategory", "getChangeCategory", "_endPullRefresh", "endPullRefresh", "getEndPullRefresh", "_navigateToDpa", "navigateToDpa", "getNavigateToDpa", "_navigateToPreviewAndConfirm", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmArguments;", "navigateToPreviewAndConfirm", "getNavigateToPreviewAndConfirm", "_showConflictDialog", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceConflictDialog;", "showConflictDialog", "getShowConflictDialog", "_showErrorBanner", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRErrorBanner;", "showErrorBanner", "getShowErrorBanner", "_showMulanDialog", "", "showMulanDialog", "getShowMulanDialog", "_navigateToExperienceDetail", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRExperienceDetailArguments;", "navigateToExperienceDetail", "getNavigateToExperienceDetail", "arguments", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceArguments;", "chooseAnExperienceAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$ChooseAnExperience;", "commonAcp", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/util/SHDRDspExpansionAcpUtils$Common;", "editGroupAndChangeCategoryItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$EditGroupAndChangeCategory;", "goDpaItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$GoToDpa;", "loadingItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$Loading;", "coroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "init", "initRefresh", "Lkotlinx/coroutines/Job;", "loadCardItems", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sortedWithSequence", "getMappingIds", "", "", "experienceList", "Lcom/disney/wdpro/fastpassui/model/Experience;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pullRefresh", "createNotAvailableCardItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NotAvailableCard;", "originalExperienceId", "dspFacility", "Lcom/disney/wdpro/facility/model/Facility;", "dpaFacility", UIProperty.height, "createNormalCardItem", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem$NormalCard;", "offerSets", "Lcom/disney/wdpro/fastpassui/model/ExperienceOfferSets;", "onClickItem", "dspFacilityDbId", "offerId", "onClickLockOffer", "trackChooseAnExperienceGetClick", "facility", MapController.ITEM_LAYER_TAG, "lockOffer", "conflicts", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRGuestInfo;", "offerState", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRReviewAndConfirmOfferState;", "onClickGoDpa", "clearUI", "onClickEditGroup", "onClickChangeCategory", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRChooseAnExperienceViewModel extends ViewModel {
    private final SingleLiveEvent<Unit> _changeCategory;
    private final SingleLiveEvent<Unit> _editGroup;
    private final SingleLiveEvent<Unit> _endPullRefresh;
    private final MutableLiveData _items;
    private final SingleLiveEvent<Unit> _navigateToDpa;
    private final SingleLiveEvent<SHDRExperienceDetailArguments> _navigateToExperienceDetail;
    private final SingleLiveEvent<SHDRReviewAndConfirmArguments> _navigateToPreviewAndConfirm;
    private final SingleLiveEvent<SHDRChooseAnExperienceConflictDialog> _showConflictDialog;
    private final SingleLiveEvent<SHDRErrorBanner> _showErrorBanner;
    private final SingleLiveEvent<Boolean> _showMulanDialog;
    private final ACPUtils acpUtils;
    private SHDRChooseAnExperienceArguments arguments;
    private final LiveData changeCategory;
    private final SHDRDspExpansionAcpUtils.ChooseAnExperience chooseAnExperienceAcp;
    private final SHDRDspExpansionAcpUtils.Common commonAcp;
    private final Application context;
    private final CoroutineExceptionHandler coroutineExceptionHandler;
    private final LiveData editGroup;
    private SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategoryItem;
    private final LiveData endPullRefresh;
    private final SHDRChooseAnExperienceItem.GoToDpa goDpaItem;
    private final LiveData items;
    private final SHDRChooseAnExperienceItem.Loading loadingItem;
    private final LiveData navigateToDpa;
    private final LiveData navigateToExperienceDetail;
    private final LiveData navigateToPreviewAndConfirm;
    private final LiveData showConflictDialog;
    private final LiveData showErrorBanner;
    private final LiveData showMulanDialog;
    private final SHDRStandByPassManager standbyPassManager;
    private final Time time;
    private final SHDRSBPTrackingHelper trackingHelper;

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$getMappingIds$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$getMappingIds$2", f = "SHDRChooseAnExperienceViewModel.kt", l = {195}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Experience> $experienceList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Experience> list, Continuation continuation) {
            super(2, continuation);
            this.$experienceList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new AnonymousClass2(this.$experienceList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<OperationSchedule> listEmptyList;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRStandByPassManager sHDRStandByPassManager = SHDRChooseAnExperienceViewModel.this.standbyPassManager;
                this.label = 1;
                obj = sHDRStandByPassManager.getDSPSchedule(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DSPSchedule dSPSchedule = (DSPSchedule) obj;
            if (dSPSchedule == null || (listEmptyList = dSPSchedule.getOperationSchedules()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Experience experience : this.$experienceList) {
                Iterator<T> it = listEmptyList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((OperationSchedule) next).getFacilityId(), experience.getFacilityId()));
                OperationSchedule operationSchedule = (OperationSchedule) next;
                linkedHashMap.put(experience.getFacilityDbId(), operationSchedule == null ? experience.getFacilityDbId() : ExperienceTransformer.createDbId(operationSchedule.getMappingId(), experience.getFacilityType()));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$initRefresh$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$initRefresh$1", f = "SHDRChooseAnExperienceViewModel.kt", l = {135}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableLiveData mutableLiveData = SHDRChooseAnExperienceViewModel.this._items;
                SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory2 = SHDRChooseAnExperienceViewModel.this.editGroupAndChangeCategoryItem;
                if (editGroupAndChangeCategory2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editGroupAndChangeCategoryItem");
                    editGroupAndChangeCategory2 = null;
                }
                mutableLiveData.setValue(CollectionsKt.listOf((Object[]) new SHDRChooseAnExperienceItem[]{editGroupAndChangeCategory2, SHDRChooseAnExperienceViewModel.this.loadingItem}));
                SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = SHDRChooseAnExperienceViewModel.this;
                this.label = 1;
                obj = sHDRChooseAnExperienceViewModel.loadCardItems(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            MutableLiveData mutableLiveData2 = SHDRChooseAnExperienceViewModel.this._items;
            SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory3 = SHDRChooseAnExperienceViewModel.this.editGroupAndChangeCategoryItem;
            if (editGroupAndChangeCategory3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupAndChangeCategoryItem");
            } else {
                editGroupAndChangeCategory = editGroupAndChangeCategory3;
            }
            mutableLiveData2.setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(editGroupAndChangeCategory), (Iterable) list), (Object) SHDRChooseAnExperienceViewModel.this.goDpaItem));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$loadCardItems$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel", f = "SHDRChooseAnExperienceViewModel.kt", l = {141, 146, 148, 149, 156}, m = "loadCardItems")
    static final class C03331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03331(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SHDRChooseAnExperienceViewModel.this.loadCardItems(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$lockOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$lockOffer$1", f = "SHDRChooseAnExperienceViewModel.kt", l = {338}, m = "invokeSuspend")
    static final class C03341 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<SHDRGuestInfo> $conflicts;
        final /* synthetic */ String $dspFacilityDbId;
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $originalExperienceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03341(String str, String str2, String str3, List<SHDRGuestInfo> list, Continuation continuation) {
            super(2, continuation);
            this.$offerId = str;
            this.$originalExperienceId = str2;
            this.$dspFacilityDbId = str3;
            this.$conflicts = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
            sHDRChooseAnExperienceViewModel.pullRefresh();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new C03341(this.$offerId, this.$originalExperienceId, this.$dspFacilityDbId, this.$conflicts, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SHDRReviewAndConfirmOfferState normal;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SHDRChooseAnExperienceViewModel.this._showMulanDialog.setValue(Boxing.boxBoolean(true));
                    SHDRStandByPassManager sHDRStandByPassManager = SHDRChooseAnExperienceViewModel.this.standbyPassManager;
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
                SHDRChooseAnExperienceViewModel.this.navigateToPreviewAndConfirm(this.$originalExperienceId, this.$dspFacilityDbId, this.$conflicts, normal);
            } catch (UnSuccessStatusException e) {
                if (e.getStatusCode() == 409) {
                    SingleLiveEvent singleLiveEvent = SHDRChooseAnExperienceViewModel.this._showErrorBanner;
                    String string = SHDRChooseAnExperienceViewModel.this.context.getString(R.string.dlr_fp_session_expired_title);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = SHDRChooseAnExperienceViewModel.this.context.getString(R.string.dlr_fp_session_expired_description);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    final SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = SHDRChooseAnExperienceViewModel.this;
                    singleLiveEvent.setValue(new SHDRErrorBanner(string, string2, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$lockOffer$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: invoke */
                        public final Object mo3339invoke() {
                            return SHDRChooseAnExperienceViewModel.C03341.invokeSuspend$lambda$0(sHDRChooseAnExperienceViewModel);
                        }
                    }));
                } else {
                    SHDRChooseAnExperienceViewModel.this.navigateToPreviewAndConfirm(this.$originalExperienceId, this.$dspFacilityDbId, this.$conflicts, SHDRReviewAndConfirmOfferState.NotAvailable.INSTANCE);
                }
            } finally {
                SHDRChooseAnExperienceViewModel.this._showMulanDialog.setValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickItem$1", f = "SHDRChooseAnExperienceViewModel.kt", l = {272, 273}, m = "invokeSuspend")
    static final class C03351 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $dspFacilityDbId;
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $originalExperienceId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03351(String str, String str2, String str3, Continuation continuation) {
            super(2, continuation);
            this.$dspFacilityDbId = str;
            this.$originalExperienceId = str2;
            this.$offerId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new C03351(this.$dspFacilityDbId, this.$originalExperienceId, this.$offerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x0102  */
        /* JADX WARN: Code duplicated, block: B:42:0x0108  */
        /* JADX WARN: Code duplicated, block: B:44:0x010b  */
        /* JADX WARN: Code duplicated, block: B:45:0x0111  */
        /* JADX WARN: Code duplicated, block: B:48:0x011a  */
        /* JADX WARN: Code duplicated, block: B:51:0x012a  */
        /* JADX WARN: Code duplicated, block: B:54:0x0134  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem;
            SHDRChooseAnExperienceItem.NormalCard normalCard;
            Object eligibleDate;
            Object next;
            Object finderItem;
            Date date;
            SHDRChooseAnExperienceItem.NormalCard normalCard2;
            Date startDateTime;
            Date endDateTime;
            SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments;
            SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List list = (List) SHDRChooseAnExperienceViewModel.this._items.getValue();
                if (list != null) {
                    String str = this.$originalExperienceId;
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((SHDRChooseAnExperienceItem) next).getId(), str));
                    sHDRChooseAnExperienceItem = (SHDRChooseAnExperienceItem) next;
                } else {
                    sHDRChooseAnExperienceItem = null;
                }
                normalCard = sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.NormalCard ? (SHDRChooseAnExperienceItem.NormalCard) sHDRChooseAnExperienceItem : null;
                SHDRStandByPassManager sHDRStandByPassManager = SHDRChooseAnExperienceViewModel.this.standbyPassManager;
                SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments3 = SHDRChooseAnExperienceViewModel.this.arguments;
                if (sHDRChooseAnExperienceArguments3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRChooseAnExperienceArguments3 = null;
                }
                ArrayList<SHDRGuestInfo> guests = sHDRChooseAnExperienceArguments3.getGuests();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(guests, 10));
                Iterator<T> it2 = guests.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((SHDRGuestInfo) it2.next()).getId());
                }
                this.L$0 = normalCard;
                this.label = 1;
                eligibleDate = sHDRStandByPassManager.getEligibleDate(arrayList, this);
                if (eligibleDate != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                SHDRChooseAnExperienceItem.NormalCard normalCard3 = (SHDRChooseAnExperienceItem.NormalCard) this.L$0;
                ResultKt.throwOnFailure(obj);
                normalCard = normalCard3;
                eligibleDate = obj;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Date date2 = (Date) this.L$1;
                normalCard2 = (SHDRChooseAnExperienceItem.NormalCard) this.L$0;
                ResultKt.throwOnFailure(obj);
                finderItem = obj;
                date = date2;
            }
            FinderItem finderItem2 = (FinderItem) finderItem;
            SHDRSBPTrackingHelper sHDRSBPTrackingHelper = SHDRChooseAnExperienceViewModel.this.trackingHelper;
            String type = finderItem2.getFacility().getType().getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sHDRSBPTrackingHelper.trackChooseAnExperienceDetailPageClick(type, this.$originalExperienceId);
            SingleLiveEvent singleLiveEvent = SHDRChooseAnExperienceViewModel.this._navigateToExperienceDetail;
            String str2 = this.$originalExperienceId;
            String str3 = this.$offerId;
            if (normalCard2 != null) {
                startDateTime = normalCard2.getStartDateTime();
            } else {
                startDateTime = null;
            }
            if (normalCard2 != null) {
                endDateTime = normalCard2.getEndDateTime();
            } else {
                endDateTime = null;
            }
            sHDRChooseAnExperienceArguments = SHDRChooseAnExperienceViewModel.this.arguments;
            if (sHDRChooseAnExperienceArguments == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRChooseAnExperienceArguments = null;
            }
            String categoryCode = sHDRChooseAnExperienceArguments.getCategoryCode();
            sHDRChooseAnExperienceArguments2 = SHDRChooseAnExperienceViewModel.this.arguments;
            if (sHDRChooseAnExperienceArguments2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRChooseAnExperienceArguments2 = null;
            }
            singleLiveEvent.setValue(new SHDRExperienceDetailArguments(str2, finderItem2, str3, startDateTime, endDateTime, categoryCode, date, sHDRChooseAnExperienceArguments2.getGuests(), (ArrayList) (normalCard2 != null ? normalCard2.getConflicts() : null)));
            return Unit.INSTANCE;
            Date date3 = (Date) eligibleDate;
            SHDRStandByPassManager sHDRStandByPassManager2 = SHDRChooseAnExperienceViewModel.this.standbyPassManager;
            String str4 = this.$dspFacilityDbId;
            this.L$0 = normalCard;
            this.L$1 = date3;
            this.label = 2;
            finderItem = sHDRStandByPassManager2.getFinderItem(str4, this);
            if (finderItem != coroutine_suspended) {
                date = date3;
                normalCard2 = normalCard;
                FinderItem finderItem3 = (FinderItem) finderItem;
                SHDRSBPTrackingHelper sHDRSBPTrackingHelper2 = SHDRChooseAnExperienceViewModel.this.trackingHelper;
                String type2 = finderItem3.getFacility().getType().getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                sHDRSBPTrackingHelper2.trackChooseAnExperienceDetailPageClick(type2, this.$originalExperienceId);
                SingleLiveEvent singleLiveEvent2 = SHDRChooseAnExperienceViewModel.this._navigateToExperienceDetail;
                String str5 = this.$originalExperienceId;
                String str6 = this.$offerId;
                if (normalCard2 != null) {
                    startDateTime = normalCard2.getStartDateTime();
                } else {
                    startDateTime = null;
                }
                if (normalCard2 != null) {
                    endDateTime = normalCard2.getEndDateTime();
                } else {
                    endDateTime = null;
                }
                sHDRChooseAnExperienceArguments = SHDRChooseAnExperienceViewModel.this.arguments;
                if (sHDRChooseAnExperienceArguments == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRChooseAnExperienceArguments = null;
                }
                String categoryCode2 = sHDRChooseAnExperienceArguments.getCategoryCode();
                sHDRChooseAnExperienceArguments2 = SHDRChooseAnExperienceViewModel.this.arguments;
                if (sHDRChooseAnExperienceArguments2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arguments");
                    sHDRChooseAnExperienceArguments2 = null;
                }
                singleLiveEvent2.setValue(new SHDRExperienceDetailArguments(str5, finderItem3, str6, startDateTime, endDateTime, categoryCode2, date, sHDRChooseAnExperienceArguments2.getGuests(), (ArrayList) (normalCard2 != null ? normalCard2.getConflicts() : null)));
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickLockOffer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickLockOffer$1", f = "SHDRChooseAnExperienceViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C03361 extends SuspendLambda implements Function2 {
        final /* synthetic */ Facility $dspFacility;
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $originalExperienceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03361(String str, Facility facility, String str2, Continuation continuation) {
            super(2, continuation);
            this.$originalExperienceId = str;
            this.$dspFacility = facility;
            this.$offerId = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel, String str, Facility facility, String str2, SHDRChooseAnExperienceItem.NormalCard normalCard) {
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            sHDRChooseAnExperienceViewModel.lockOffer(str, id, str2, normalCard.getConflicts());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
            sHDRChooseAnExperienceViewModel.pullRefresh();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new C03361(this.$originalExperienceId, this.$dspFacility, this.$offerId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments;
            Object next;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List list = (List) SHDRChooseAnExperienceViewModel.this._items.getValue();
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof SHDRChooseAnExperienceItem.NormalCard) {
                        arrayList.add(obj2);
                    }
                }
                String str = this.$offerId;
                Iterator it = arrayList.iterator();
                do {
                    sHDRChooseAnExperienceArguments = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((SHDRChooseAnExperienceItem.NormalCard) next).getOfferId(), str));
                final SHDRChooseAnExperienceItem.NormalCard normalCard = (SHDRChooseAnExperienceItem.NormalCard) next;
                if (normalCard != null) {
                    SHDRChooseAnExperienceViewModel.this.trackChooseAnExperienceGetClick(this.$originalExperienceId, this.$dspFacility, normalCard);
                    if (normalCard.getConflicts() != null) {
                        SingleLiveEvent singleLiveEvent = SHDRChooseAnExperienceViewModel.this._showConflictDialog;
                        List<SHDRGuestInfo> conflicts = normalCard.getConflicts();
                        SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = SHDRChooseAnExperienceViewModel.this;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(conflicts, 10));
                        for (SHDRGuestInfo sHDRGuestInfo : conflicts) {
                            arrayList2.add(SHDRDSPExtensUtilsKt.getDspDisplayName(sHDRChooseAnExperienceViewModel.context, sHDRGuestInfo.getName(), sHDRGuestInfo.getId()));
                        }
                        String conflictDialogTitle = SHDRChooseAnExperienceViewModel.this.chooseAnExperienceAcp.getConflictDialogTitle();
                        String conflictDialogMessage = SHDRChooseAnExperienceViewModel.this.chooseAnExperienceAcp.getConflictDialogMessage();
                        String conflictDialogActiveButton = SHDRChooseAnExperienceViewModel.this.chooseAnExperienceAcp.getConflictDialogActiveButton();
                        String conflictDialogInactiveButton = SHDRChooseAnExperienceViewModel.this.chooseAnExperienceAcp.getConflictDialogInactiveButton();
                        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments2 = SHDRChooseAnExperienceViewModel.this.arguments;
                        if (sHDRChooseAnExperienceArguments2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("arguments");
                        } else {
                            sHDRChooseAnExperienceArguments = sHDRChooseAnExperienceArguments2;
                        }
                        boolean z = sHDRChooseAnExperienceArguments.getGuests().size() != normalCard.getConflicts().size();
                        final SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel2 = SHDRChooseAnExperienceViewModel.this;
                        final String str2 = this.$originalExperienceId;
                        final Facility facility = this.$dspFacility;
                        final String str3 = this.$offerId;
                        Function0 function0 = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickLockOffer$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: invoke */
                            public final Object mo3339invoke() {
                                return SHDRChooseAnExperienceViewModel.C03361.invokeSuspend$lambda$2(sHDRChooseAnExperienceViewModel2, str2, facility, str3, normalCard);
                            }
                        };
                        final SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel3 = SHDRChooseAnExperienceViewModel.this;
                        singleLiveEvent.setValue(new SHDRChooseAnExperienceConflictDialog(arrayList2, conflictDialogTitle, conflictDialogMessage, conflictDialogActiveButton, conflictDialogInactiveButton, z, function0, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$onClickLockOffer$1$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: invoke */
                            public final Object mo3339invoke() {
                                return SHDRChooseAnExperienceViewModel.C03361.invokeSuspend$lambda$3(sHDRChooseAnExperienceViewModel3);
                            }
                        }));
                    } else {
                        SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel4 = SHDRChooseAnExperienceViewModel.this;
                        String str4 = this.$originalExperienceId;
                        String id = this.$dspFacility.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        sHDRChooseAnExperienceViewModel4.lockOffer(str4, id, this.$offerId, null);
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$pullRefresh$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$pullRefresh$1", f = "SHDRChooseAnExperienceViewModel.kt", l = {215}, m = "invokeSuspend")
    static final class C03371 extends SuspendLambda implements Function2 {
        int label;

        C03371(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SHDRChooseAnExperienceViewModel.this.new C03371(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03371) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel = SHDRChooseAnExperienceViewModel.this;
                this.label = 1;
                obj = sHDRChooseAnExperienceViewModel.loadCardItems(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            MutableLiveData mutableLiveData = SHDRChooseAnExperienceViewModel.this._items;
            SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory = SHDRChooseAnExperienceViewModel.this.editGroupAndChangeCategoryItem;
            if (editGroupAndChangeCategory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editGroupAndChangeCategoryItem");
                editGroupAndChangeCategory = null;
            }
            mutableLiveData.setValue(CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(editGroupAndChangeCategory), (Iterable) list), (Object) SHDRChooseAnExperienceViewModel.this.goDpaItem));
            SingleLiveEvent singleLiveEvent = SHDRChooseAnExperienceViewModel.this._endPullRefresh;
            Unit unit = Unit.INSTANCE;
            singleLiveEvent.setValue(unit);
            return unit;
        }
    }

    @Inject
    public SHDRChooseAnExperienceViewModel(Application context, Time time, SHDRStandByPassManager standbyPassManager, ACPUtils acpUtils, SHDRSBPTrackingHelper trackingHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(standbyPassManager, "standbyPassManager");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(trackingHelper, "trackingHelper");
        this.context = context;
        this.time = time;
        this.standbyPassManager = standbyPassManager;
        this.acpUtils = acpUtils;
        this.trackingHelper = trackingHelper;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._items = mutableLiveData;
        this.items = mutableLiveData;
        SingleLiveEvent<Unit> singleLiveEvent = new SingleLiveEvent<>();
        this._editGroup = singleLiveEvent;
        this.editGroup = singleLiveEvent;
        SingleLiveEvent<Unit> singleLiveEvent2 = new SingleLiveEvent<>();
        this._changeCategory = singleLiveEvent2;
        this.changeCategory = singleLiveEvent2;
        SingleLiveEvent<Unit> singleLiveEvent3 = new SingleLiveEvent<>();
        this._endPullRefresh = singleLiveEvent3;
        this.endPullRefresh = singleLiveEvent3;
        SingleLiveEvent<Unit> singleLiveEvent4 = new SingleLiveEvent<>();
        this._navigateToDpa = singleLiveEvent4;
        this.navigateToDpa = singleLiveEvent4;
        SingleLiveEvent<SHDRReviewAndConfirmArguments> singleLiveEvent5 = new SingleLiveEvent<>();
        this._navigateToPreviewAndConfirm = singleLiveEvent5;
        this.navigateToPreviewAndConfirm = singleLiveEvent5;
        SingleLiveEvent<SHDRChooseAnExperienceConflictDialog> singleLiveEvent6 = new SingleLiveEvent<>();
        this._showConflictDialog = singleLiveEvent6;
        this.showConflictDialog = singleLiveEvent6;
        SingleLiveEvent<SHDRErrorBanner> singleLiveEvent7 = new SingleLiveEvent<>();
        this._showErrorBanner = singleLiveEvent7;
        this.showErrorBanner = singleLiveEvent7;
        SingleLiveEvent<Boolean> singleLiveEvent8 = new SingleLiveEvent<>();
        this._showMulanDialog = singleLiveEvent8;
        this.showMulanDialog = singleLiveEvent8;
        SingleLiveEvent<SHDRExperienceDetailArguments> singleLiveEvent9 = new SingleLiveEvent<>();
        this._navigateToExperienceDetail = singleLiveEvent9;
        this.navigateToExperienceDetail = singleLiveEvent9;
        SHDRDspExpansionAcpUtils.ChooseAnExperience chooseAnExperience = new SHDRDspExpansionAcpUtils.ChooseAnExperience(acpUtils);
        this.chooseAnExperienceAcp = chooseAnExperience;
        this.commonAcp = new SHDRDspExpansionAcpUtils.Common(acpUtils);
        this.goDpaItem = new SHDRChooseAnExperienceItem.GoToDpa(String.valueOf(UUID.randomUUID().getMostSignificantBits()), new SHDRChooseAnExperienceViewModel$goDpaItem$1(this), chooseAnExperience.getDpaTitle(), chooseAnExperience.getDpaContent());
        this.loadingItem = new SHDRChooseAnExperienceItem.Loading(String.valueOf(UUID.randomUUID().getMostSignificantBits()));
        this.coroutineExceptionHandler = new SHDRChooseAnExperienceViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this);
    }

    private final void clearUI() {
        MutableLiveData mutableLiveData = this._items;
        SHDRChooseAnExperienceItem.EditGroupAndChangeCategory editGroupAndChangeCategory = this.editGroupAndChangeCategoryItem;
        if (editGroupAndChangeCategory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editGroupAndChangeCategoryItem");
            editGroupAndChangeCategory = null;
        }
        mutableLiveData.setValue(CollectionsKt.listOf(editGroupAndChangeCategory));
    }

    private final SHDRChooseAnExperienceItem.NormalCard createNormalCardItem(final String originalExperienceId, ExperienceOfferSets offerSets, final Facility dspFacility, Facility dpaFacility, String height) {
        final OfferTime offerTime = offerSets.getOfferTimes().get(0);
        List<GuestConflicts> guestConflicts = offerTime.getGuestConflicts();
        Intrinsics.checkNotNullExpressionValue(guestConflicts, "getGuestConflicts(...)");
        List<GuestConflicts> list = guestConflicts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            GuestConflicts guestConflicts2 = (GuestConflicts) it.next();
            SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = this.arguments;
            if (sHDRChooseAnExperienceArguments == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arguments");
                sHDRChooseAnExperienceArguments = null;
            }
            for (Object obj2 : sHDRChooseAnExperienceArguments.getGuests()) {
                if (Intrinsics.areEqual(((SHDRGuestInfo) obj2).getId(), guestConflicts2.getGuestXid())) {
                    obj = obj2;
                    break;
                }
            }
            Intrinsics.checkNotNull(obj);
            arrayList.add((SHDRGuestInfo) obj);
        }
        Date startDateTime = offerTime.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        String formattedString = SHDRDSPExtensUtilsKt.toFormattedString(startDateTime, this.context, this.time);
        Date endDateTime = offerTime.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime, "getEndDateTime(...)");
        String formattedString2 = SHDRDSPExtensUtilsKt.toFormattedString(endDateTime, this.context, this.time);
        String id = offerTime.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String detailImageUrl = dspFacility.getDetailImageUrl();
        String name = dpaFacility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String str = formattedString + " - " + formattedString2;
        ArrayList arrayList2 = arrayList.isEmpty() ? null : arrayList;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRChooseAnExperienceViewModel.createNormalCardItem$lambda$15(this.f$0, originalExperienceId, dspFacility, offerTime);
            }
        };
        Function0 function1 = new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRChooseAnExperienceViewModel.createNormalCardItem$lambda$16(this.f$0, originalExperienceId, dspFacility, offerTime);
            }
        };
        Date startDateTime2 = offerTime.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime2, "getStartDateTime(...)");
        Date endDateTime2 = offerTime.getEndDateTime();
        Intrinsics.checkNotNullExpressionValue(endDateTime2, "getEndDateTime(...)");
        return new SHDRChooseAnExperienceItem.NormalCard(originalExperienceId, id, detailImageUrl, name, height, str, arrayList2, function0, function1, startDateTime2, endDateTime2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createNormalCardItem$lambda$15(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel, String str, Facility facility, OfferTime offerTime) {
        String id = offerTime.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        sHDRChooseAnExperienceViewModel.onClickLockOffer(str, facility, id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createNormalCardItem$lambda$16(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel, String str, Facility facility, OfferTime offerTime) {
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        sHDRChooseAnExperienceViewModel.onClickItem(str, id, offerTime.getId());
        return Unit.INSTANCE;
    }

    private final SHDRChooseAnExperienceItem.NotAvailableCard createNotAvailableCardItem(final String originalExperienceId, final Facility dspFacility, Facility dpaFacility, String height) {
        String listImageUrl = dspFacility.getListImageUrl();
        String name = dpaFacility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new SHDRChooseAnExperienceItem.NotAvailableCard(originalExperienceId, listImageUrl, name, height, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return SHDRChooseAnExperienceViewModel.createNotAvailableCardItem$lambda$11(this.f$0, originalExperienceId, dspFacility);
            }
        }, this.chooseAnExperienceAcp.getNotAvailableNotice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createNotAvailableCardItem$lambda$11(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel, String str, Facility facility) {
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        sHDRChooseAnExperienceViewModel.onClickItem(str, id, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMappingIds(List<? extends Experience> list, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$1(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
        sHDRChooseAnExperienceViewModel.onClickEditGroup();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit init$lambda$2(SHDRChooseAnExperienceViewModel sHDRChooseAnExperienceViewModel) {
        sHDRChooseAnExperienceViewModel.onClickChangeCategory();
        return Unit.INSTANCE;
    }

    private final Job initRefresh() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x015b A[PHI: r4 r5 r6 r7 r10 r11
  0x015b: PHI (r4v9 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>) = 
  (r4v4 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>)
  (r4v10 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>)
 binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r5v9 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>) = 
  (r5v2 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
  (r5v10 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
 binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r6v15 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>) = 
  (r6v10 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
  (r6v16 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
 binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r7v6 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel) = 
  (r7v1 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel)
  (r7v7 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel)
 binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r10v3 int) = (r10v0 int), (r10v4 int) binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]
  0x015b: PHI (r11v3 java.lang.Object) = (r11v0 java.lang.Object), (r11v4 java.lang.Object) binds: [B:35:0x013a, B:59:0x024a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0161  */
    /* JADX WARN: Code duplicated, block: B:41:0x0186 A[LOOP:0: B:39:0x0180->B:41:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x01bb A[PHI: r0 r1 r4 r5 r6 r7 r10 r11
  0x01bb: PHI (r0v5 java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>) = 
  (r0v14 java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>)
  (r0v20 java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>)
 binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r1v18 java.lang.Object) = (r1v27 java.lang.Object), (r1v1 java.lang.Object) binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r4v7 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>) = 
  (r4v9 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>)
  (r4v13 java.util.Iterator<java.util.Map$Entry<java.lang.String, java.util.List<com.disney.wdpro.fastpassui.model.ExperienceOfferSets>>>)
 binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r5v7 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>) = 
  (r5v9 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
  (r5v13 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
 binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r6v13 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>) = 
  (r6v15 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
  (r6v19 java.util.List<? extends com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem>)
 binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r7v4 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel) = 
  (r7v6 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel)
  (r7v13 com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel)
 binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r10v2 int) = (r10v3 int), (r10v0 int) binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r11v2 java.lang.Object) = (r11v3 java.lang.Object), (r11v0 java.lang.Object) binds: [B:43:0x01b7, B:20:0x00cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x01d6 A[LOOP:1: B:46:0x01d0->B:48:0x01d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x022c  */
    /* JADX WARN: Code duplicated, block: B:60:0x024c  */
    /* JADX WARN: Code duplicated, block: B:63:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x02a9 -> B:64:0x02b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadCardItems(kotlin.coroutines.Continuation r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel.loadCardItems(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Job lockOffer(String originalExperienceId, String dspFacilityDbId, String offerId, List<SHDRGuestInfo> conflicts) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03341(offerId, originalExperienceId, dspFacilityDbId, conflicts, null), 2, null);
    }

    private final void navigateToPreviewAndConfirm(SHDRReviewAndConfirmArguments arguments) {
        this._navigateToPreviewAndConfirm.setValue(arguments);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToPreviewAndConfirm(String originalExperienceId, String dspFacilityDbId, List<SHDRGuestInfo> conflicts, SHDRReviewAndConfirmOfferState offerState) {
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = this.arguments;
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments2 = null;
        if (sHDRChooseAnExperienceArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRChooseAnExperienceArguments = null;
        }
        String categoryCode = sHDRChooseAnExperienceArguments.getCategoryCode();
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments3 = this.arguments;
        if (sHDRChooseAnExperienceArguments3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
        } else {
            sHDRChooseAnExperienceArguments2 = sHDRChooseAnExperienceArguments3;
        }
        navigateToPreviewAndConfirm(new SHDRReviewAndConfirmArguments(originalExperienceId, dspFacilityDbId, categoryCode, offerState, sHDRChooseAnExperienceArguments2.getGuests(), conflicts));
    }

    private final void onClickChangeCategory() {
        this.trackingHelper.trackChooseAnExperienceChangeCategoryClick();
        this._changeCategory.setValue(Unit.INSTANCE);
    }

    private final void onClickEditGroup() {
        this.trackingHelper.trackChooseAnExperienceEditGroupClick();
        this._editGroup.setValue(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClickGoDpa() {
        this.trackingHelper.trackChooseAnExperienceGetDpaClick();
        this._navigateToDpa.setValue(Unit.INSTANCE);
    }

    private final Job onClickItem(String originalExperienceId, String dspFacilityDbId, String offerId) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03351(dspFacilityDbId, originalExperienceId, offerId, null), 2, null);
    }

    private final Job onClickLockOffer(String originalExperienceId, Facility dspFacility, String offerId) {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03361(originalExperienceId, dspFacility, offerId, null), 2, null);
    }

    private final List<SHDRChooseAnExperienceItem> sortedWithSequence(List<? extends SHDRChooseAnExperienceItem> list) {
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = this.arguments;
        if (sHDRChooseAnExperienceArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRChooseAnExperienceArguments = null;
        }
        final List<String> sbpFacilitySequence = sHDRChooseAnExperienceArguments.getSbpFacilitySequence();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Boolean boolValueOf = Boolean.valueOf(sbpFacilitySequence.contains(((SHDRChooseAnExperienceItem) obj).getId()));
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        List listEmptyList = (List) linkedHashMap.get(Boolean.TRUE);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List listEmptyList2 = (List) linkedHashMap.get(Boolean.FALSE);
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List listSortedWith = CollectionsKt.sortedWith(listEmptyList, new Comparator() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$sortedWithSequence$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(sbpFacilitySequence.indexOf(((SHDRChooseAnExperienceItem) t).getId())), Integer.valueOf(sbpFacilitySequence.indexOf(((SHDRChooseAnExperienceItem) t2).getId())));
            }
        });
        List listSortByProvider = SimplifiedChineseSorter.sortByProvider(listEmptyList2, new SimplifiedChineseSorter.SortStringProvider() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda3
            @Override // com.disney.wdpro.support.sorter.SimplifiedChineseSorter.SortStringProvider
            public final String getSortString(Object obj2) {
                return SHDRChooseAnExperienceViewModel.sortedWithSequence$lambda$10((SHDRChooseAnExperienceItem) obj2);
            }
        }, false);
        Intrinsics.checkNotNull(listSortByProvider);
        return CollectionsKt.plus((Collection) listSortedWith, (Iterable) listSortByProvider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String sortedWithSequence$lambda$10(SHDRChooseAnExperienceItem sHDRChooseAnExperienceItem) {
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.NormalCard) {
            return ((SHDRChooseAnExperienceItem.NormalCard) sHDRChooseAnExperienceItem).getName();
        }
        if (sHDRChooseAnExperienceItem instanceof SHDRChooseAnExperienceItem.NotAvailableCard) {
            return ((SHDRChooseAnExperienceItem.NotAvailableCard) sHDRChooseAnExperienceItem).getName();
        }
        throw new IllegalStateException("we can only sort NormalCard or NotAvailableCard");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackChooseAnExperienceGetClick(String originalExperienceId, Facility facility, SHDRChooseAnExperienceItem.NormalCard item) {
        Date startDateTime = item.getStartDateTime();
        Date endDateTime = item.getEndDateTime();
        String date24Hour = DateTimeUtil.formatDate24Hour(this.context, this.time, startDateTime.getTime());
        String date24Hour2 = DateTimeUtil.formatDate24Hour(this.context, this.time, endDateTime.getTime());
        SHDRSBPTrackingHelper sHDRSBPTrackingHelper = this.trackingHelper;
        SHDRChooseAnExperienceArguments sHDRChooseAnExperienceArguments = this.arguments;
        if (sHDRChooseAnExperienceArguments == null) {
            Intrinsics.throwUninitializedPropertyAccessException("arguments");
            sHDRChooseAnExperienceArguments = null;
        }
        String strValueOf = String.valueOf(sHDRChooseAnExperienceArguments.getGuests().size());
        String name = facility.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String type = facility.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sHDRSBPTrackingHelper.trackChooseAnExperienceGetClick(strValueOf, name, originalExperienceId, type, date24Hour + Constants.STRIP_LINE + date24Hour2);
    }

    public final LiveData getChangeCategory() {
        return this.changeCategory;
    }

    public final LiveData getEditGroup() {
        return this.editGroup;
    }

    public final LiveData getEndPullRefresh() {
        return this.endPullRefresh;
    }

    public final LiveData getItems() {
        return this.items;
    }

    public final LiveData getNavigateToDpa() {
        return this.navigateToDpa;
    }

    public final LiveData getNavigateToExperienceDetail() {
        return this.navigateToExperienceDetail;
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

    public final void init(SHDRChooseAnExperienceArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (this.arguments == null) {
            this.arguments = arguments;
            this.editGroupAndChangeCategoryItem = new SHDRChooseAnExperienceItem.EditGroupAndChangeCategory(String.valueOf(UUID.randomUUID().getMostSignificantBits()), arguments.getGuests(), new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRChooseAnExperienceViewModel.init$lambda$1(this.f$0);
                }
            }, new Function0() { // from class: com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel.SHDRChooseAnExperienceViewModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return SHDRChooseAnExperienceViewModel.init$lambda$2(this.f$0);
                }
            }, this.chooseAnExperienceAcp.getGuestNumber(), this.chooseAnExperienceAcp.getExchangeCategory(), this.chooseAnExperienceAcp.getEditParty());
            initRefresh();
        }
    }

    public final Job pullRefresh() {
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.coroutineExceptionHandler, null, new C03371(null), 2, null);
    }
}
