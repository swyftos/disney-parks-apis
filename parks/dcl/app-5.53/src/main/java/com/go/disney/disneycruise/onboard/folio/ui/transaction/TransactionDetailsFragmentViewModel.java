package com.go.disney.disneycruise.onboard.folio.ui.transaction;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.NewRelicAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.FixedTipAreaViewRM;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.common.model.ConfirmedCustomTipData;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.common.model.CustomAmountIndex;
import com.go.disney.disneycruise.common.model.CustomTipActionData;
import com.go.disney.disneycruise.common.model.FixedTipActionData;
import com.go.disney.disneycruise.common.model.GratuitySubmitActionModel;
import com.go.disney.disneycruise.common.model.TipSelectorActionModel;
import com.go.disney.disneycruise.common.model.TipSelectorViewState;
import com.go.disney.disneycruise.common.model.TipValue;
import com.go.disney.disneycruise.common.model.ValidTip;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.data.FolioRepository;
import com.go.disney.disneycruise.onboard.folio.data.analytics.FolioAnalytics;
import com.go.disney.disneycruise.onboard.folio.data.model.AddGratuityResponseState;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentData;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackContentState;
import com.go.disney.disneycruise.onboard.folio.data.model.GratuityHalfStackHeaderData;
import com.go.disney.disneycruise.onboard.folio.ui.model.FolioAlertData;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.HalfStackFooterViewState;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitAndCloseDisabled;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitAndCloseEnabled;
import com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.SubmitDisabled;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.folio.utils.FolioUtils;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.AutoGratuity;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.Labels;
import com.go.disney.disneycruise.onboard.model.folio.Modals;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.PinScreen;
import com.go.disney.disneycruise.onboard.model.folio.PinScreenAccessibility;
import com.go.disney.disneycruise.onboard.model.folio.PinScreenButtons;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: TransactionDetailsFragmentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ³\u00012\u00020\u0001:\u0002³\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010Z\u001a\u00020\u001bJ\u0006\u0010[\u001a\u00020\\J\u0006\u0010]\u001a\u00020\\J\u000e\u0010^\u001a\u00020\\2\u0006\u0010_\u001a\u00020\u000eJ\u0006\u0010`\u001a\u00020\\J\u0006\u0010a\u001a\u00020\\J\u000e\u0010b\u001a\u00020\\2\u0006\u0010c\u001a\u00020+J\u000e\u0010d\u001a\u00020\\2\u0006\u0010e\u001a\u00020)J\u000e\u0010f\u001a\u00020\\2\u0006\u0010g\u001a\u00020+J\b\u0010h\u001a\u0004\u0018\u00010+J\u000e\u0010i\u001a\u00020\\2\u0006\u0010c\u001a\u00020+J\u000e\u0010j\u001a\u00020\\2\u0006\u0010k\u001a\u00020%J\b\u0010E\u001a\u00020'H\u0002J\n\u0010H\u001a\u0004\u0018\u00010/H\u0002J\b\u00103\u001a\u0004\u0018\u00010\u0019J-\u0010l\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010\u00102\b\u0010n\u001a\u0004\u0018\u00010o2\u000e\u0010p\u001a\n\u0012\u0004\u0012\u00020m\u0018\u00010\u0010¢\u0006\u0002\u0010qJ\u0014\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010s\u001a\u00020'J,\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010u\u001a\u00020\u001b2\b\b\u0002\u0010v\u001a\u00020\u001b2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010\u0014J\u0006\u0010x\u001a\u00020\\J\u000e\u0010y\u001a\u00020\\2\u0006\u0010z\u001a\u00020\u000eJ\u000e\u0010{\u001a\u00020\\2\u0006\u0010z\u001a\u00020\u000eJ\u0006\u0010|\u001a\u00020\\J\u0016\u0010}\u001a\u00020\\2\b\u0010~\u001a\u0004\u0018\u00010\u007f¢\u0006\u0003\u0010\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020\\2\u0006\u0010z\u001a\u00020\u000eJ%\u0010\u0082\u0001\u001a\u00020\\2\u0007\u0010\u0083\u0001\u001a\u00020\u000e2\b\u0010~\u001a\u0004\u0018\u00010\u007fH\u0000¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u0011\u0010\u0086\u0001\u001a\u00020\\2\b\u0010\u0087\u0001\u001a\u00030\u0088\u0001J\u0007\u0010\u0089\u0001\u001a\u00020\\J\u0007\u0010\u008a\u0001\u001a\u00020\\J\u0007\u0010\u008b\u0001\u001a\u00020\\J\b\u0010\u008c\u0001\u001a\u00030\u008d\u0001J%\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u00102\f\u0010p\u001a\b\u0012\u0004\u0012\u00020m0\u00102\u0007\u0010\u0090\u0001\u001a\u00020\u001bJ\u0016\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0007\u0010\u0092\u0001\u001a\u00020)J\u001b\u0010N\u001a\u00020)2\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001J#\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\t\b\u0002\u0010\u0097\u0001\u001a\u00020\u001b2\t\b\u0002\u0010\u0098\u0001\u001a\u00020\u001bJ:\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000e2\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000e2\u000b\b\u0002\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u001b¢\u0006\u0003\u0010\u009d\u0001J\u0007\u0010\u009e\u0001\u001a\u00020\u001bJ\u0012\u0010\u009f\u0001\u001a\u00020\\2\t\u0010 \u0001\u001a\u0004\u0018\u00010\u000eJ\u0007\u0010¡\u0001\u001a\u00020\\J\u0010\u0010¢\u0001\u001a\u00020\\2\u0007\u0010£\u0001\u001a\u00020%J\u0007\u0010¤\u0001\u001a\u00020\\J\b\u0010¥\u0001\u001a\u00030¦\u0001J\b\u0010§\u0001\u001a\u00030¦\u0001J\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u000eJ\"\u0010©\u0001\u001a\u00020\\2\t\u0010ª\u0001\u001a\u0004\u0018\u00010\u001b2\b\u0010Q\u001a\u0004\u0018\u00010\u000e¢\u0006\u0003\u0010«\u0001J\u0007\u0010¬\u0001\u001a\u00020\\J\u0007\u0010\u00ad\u0001\u001a\u00020\\J\u0007\u0010®\u0001\u001a\u00020\\J\u0016\u0010¯\u0001\u001a\u00020\\2\r\u0010°\u0001\u001a\b0±\u0001j\u0003`²\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020%0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0010\u00105\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020#0\u0016¢\u0006\b\n\u0000\u001a\u0004\b?\u00104R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016¢\u0006\b\n\u0000\u001a\u0004\bA\u00104R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020%0\u0016¢\u0006\b\n\u0000\u001a\u0004\bC\u00104R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020'0\u0016¢\u0006\b\n\u0000\u001a\u0004\bE\u00104R\u0014\u0010F\u001a\b\u0012\u0004\u0012\u00020/0\rX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010G\u001a\b\u0012\u0004\u0012\u00020/0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00104\"\u0004\bI\u0010JR\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020%0\u0016¢\u0006\b\n\u0000\u001a\u0004\bL\u00104R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020)0\u0016¢\u0006\b\n\u0000\u001a\u0004\bN\u00104R\u001d\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0016¢\u0006\b\n\u0000\u001a\u0004\bP\u00104R\u0019\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0016¢\u0006\b\n\u0000\u001a\u0004\bR\u00104R\u001a\u0010S\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u00101\"\u0004\bU\u0010VR\u001a\u0010W\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00101\"\u0004\bY\u0010V¨\u0006´\u0001"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragmentViewModel;", "Landroidx/lifecycle/ViewModel;", "resourceProvider", "Lcom/go/disney/disneycruise/util/ResourceProvider;", "folioRepository", "Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;", "folioAnalytics", "Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "newRelicAnalyticsHelper", "Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/util/ResourceProvider;Lcom/go/disney/disneycruise/onboard/folio/data/FolioRepository;Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;Lcom/go/disney/disneycruise/analytics/NewRelicAnalyticsHelper;)V", "mOrderId", "Landroidx/lifecycle/MutableLiveData;", "", "mRecyclerViewTypes", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "folioMediatorLiveData", "Landroidx/lifecycle/MediatorLiveData;", "", "folioContent", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "orderLiveData", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "isConfirmButtonEnabled", "", "isSubmit", "isTipButtonFocusedForAccessibility", "isConfirmButtonFocusedForAccessibility", "isAccessibilityFocusNeededForTipAreaButtons", "contentLiveData", "_showHalfStackLoader", "_confirmPinErrorStates", "Lcom/go/disney/disneycruise/onboard/folio/data/model/AddGratuityResponseState;", "_confirmPinFooterViewState", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/HalfStackFooterViewState;", "_gratuityHalfStackHeaderData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackHeaderData;", "_gratuityContentState", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentState;", "lastValidTipSelectorActionData", "Lcom/go/disney/disneycruise/common/model/TipSelectorActionModel;", "_gratuityHalfSTackFooterViewState", "isUserInteractedWithGratuityHalfStack", "gratuityHalfStackConfirmedContentData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GratuityHalfStackContentData;", "isConfirmTipSubmitEnabled", "()Z", "folioOrder", "getFolioOrder", "()Landroidx/lifecycle/LiveData;", "pageVariant", "gratuityOptionLabel", "selectedTipWithoutDollarOrPercentage", "selectedTipLabel", "getSelectedTipLabel$dcl_onboard_folio_release", "()Ljava/lang/String;", "setSelectedTipLabel$dcl_onboard_folio_release", "(Ljava/lang/String;)V", "pinEntered", "confirmPinErrorStates", "getConfirmPinErrorStates", "showHalfStackLoader", "getShowHalfStackLoader", "confirmPinFooterViewState", "getConfirmPinFooterViewState", "gratuityHalfStackHeaderData", "getGratuityHalfStackHeaderData", "_gratuityHalfStackContentData", "gratuityHalfStackContentData", "getGratuityHalfStackContentData", "setGratuityHalfStackContentData", "(Landroidx/lifecycle/LiveData;)V", "gratuityHalfSTackFooterViewState", "getGratuityHalfSTackFooterViewState", "gratuityContentState", "getGratuityContentState", "recyclerViewTypes", "getRecyclerViewTypes", "pageTitle", "getPageTitle", "showGratuityHalfStackImplicitly", "getShowGratuityHalfStackImplicitly", "setShowGratuityHalfStackImplicitly", "(Z)V", "showCloseCta", "getShowCloseCta", "setShowCloseCta", "getGratuityHalfStackInteractionStatus", "confirmGratuityHalfStackUserInteraction", "", "resetGratuityHalfStackUserInteraction", "setOrderId", "orderId", "initGratuityHalfStackHeaderData", "initGratuityHalfStackContentData", "updateGratuityHalfStackContentData", "actionData", "updateGratuityHafStackContentState", "gratuityHalfStackContentState", "saveValidTipSelectorActionData", "tipSelectorActionModel", "getLastValidTipSelectorActionData", "updateSelectedTipAnalyticsData", "updateGratuityHalfStackFooterState", "gratuityHalfStackFooterViewState", "getSelectionUpdatedGratuityOptions", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityOption;", "tipPosition", "", "gratuityOptions", "(Ljava/lang/Integer;Ljava/util/List;)Ljava/util/List;", "getGratuityHalfStackHeaderRMs", "headerData", "getGratuityHalfStackFooterRMs", "isButtonsVisible", "isPrimaryButtonEnabled", "primaryButtonActionData", "saveGratuityHalfStackConfirmedData", "trackActionCTACommon", OnBoardMetricsAnalyticsConstants.ACTION, "trackActionCTA", "trackActionCTAClose", "trackActionDoneCTA", "nonCommerceRevenue", "", "(Ljava/lang/Double;)V", "trackActionCTASubmit", "trackActionCTASubmitSuccess", "assetTime", "trackActionCTASubmitSuccess$dcl_onboard_folio_release", "(Ljava/lang/String;Ljava/lang/Double;)V", "updateAdditionalGratuityInDetails", "gratuitySubmitActionModel", "Lcom/go/disney/disneycruise/common/model/GratuitySubmitActionModel;", "refreshTipAreaButtonsAccessibilityFocus", "setConfirmButtonFocusedForAccessibility", "setTipButtonFocusedForAccessibility", "getConfirmPinHalfStackDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "getFixedTipRMs", "Lcom/go/disney/disneycruise/common/adapter/FixedTipAreaViewRM;", "enabledAccessibilityFocusForFixedTipAmount", "getGratuityHalfStackContentRMs", "contentState", "contentData", "tipSelectorViewState", "Lcom/go/disney/disneycruise/common/model/TipSelectorViewState;", "getConfirmTipHalfStackFooterRMs", "isCloseCTAEnabled", "isSubmitCTAEnabled", "getConfirmTipHalfStackContentRMs", "pinText", "errorText", "isLocalError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/util/List;", "isInvalidPinEntered", "updatePinEntered", "pin", "addGratuity", "updateConfirmPinFooterViewState", "halfStackFooterViewState", "setConfirmPinFooterViewStateDefault", "getConfirmTipHelpAlertMessage", "Lcom/go/disney/disneycruise/onboard/folio/ui/model/FolioAlertData;", "getAddGratuityLockedAlertMessage", "getConfirmTipGuestServiceAction", "trackState", "gratuityEligible", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "trackAddTipCtaAnalytics", "trackConfirmTipCtaAnalytics", "trackBackActionAnalytics", "sendErrorLogToNewRelic", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nTransactionDetailsFragmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransactionDetailsFragmentViewModel.kt\ncom/go/disney/disneycruise/onboard/folio/ui/transaction/TransactionDetailsFragmentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,578:1\n1#2:579\n*E\n"})
public final class TransactionDetailsFragmentViewModel extends ViewModel {
    private static final String DOLLAR_CHAR = "$";
    private static final String PERCENT_CHAR = "%";
    private static final String ZERO_AMOUNT = "0.0";
    private final MutableLiveData<AddGratuityResponseState> _confirmPinErrorStates;
    private final MutableLiveData<HalfStackFooterViewState> _confirmPinFooterViewState;
    private final MutableLiveData<GratuityHalfStackContentState> _gratuityContentState;
    private final MutableLiveData<HalfStackFooterViewState> _gratuityHalfSTackFooterViewState;
    private MutableLiveData<GratuityHalfStackContentData> _gratuityHalfStackContentData;
    private final MutableLiveData<GratuityHalfStackHeaderData> _gratuityHalfStackHeaderData;
    private final MutableLiveData<Boolean> _showHalfStackLoader;
    private final LiveData<AddGratuityResponseState> confirmPinErrorStates;
    private final LiveData<HalfStackFooterViewState> confirmPinFooterViewState;
    private final MutableLiveData<FolioContent> contentLiveData;
    private final FolioAnalytics folioAnalytics;
    private final LiveData<FolioContent> folioContent;
    private final MediatorLiveData<Object> folioMediatorLiveData;
    private final LiveData<Order> folioOrder;
    private final FolioRepository folioRepository;
    private final LiveData<GratuityHalfStackContentState> gratuityContentState;
    private final LiveData<HalfStackFooterViewState> gratuityHalfSTackFooterViewState;
    private GratuityHalfStackContentData gratuityHalfStackConfirmedContentData;
    private LiveData<GratuityHalfStackContentData> gratuityHalfStackContentData;
    private final LiveData<GratuityHalfStackHeaderData> gratuityHalfStackHeaderData;
    private String gratuityOptionLabel;
    private boolean isAccessibilityFocusNeededForTipAreaButtons;
    private boolean isConfirmButtonEnabled;
    private boolean isConfirmButtonFocusedForAccessibility;
    private boolean isSubmit;
    private boolean isTipButtonFocusedForAccessibility;
    private boolean isUserInteractedWithGratuityHalfStack;
    private TipSelectorActionModel lastValidTipSelectorActionData;
    private final MutableLiveData<String> mOrderId;
    private final MutableLiveData<List<RecyclerViewType>> mRecyclerViewTypes;
    private final NewRelicAnalyticsHelper newRelicAnalyticsHelper;
    private final MutableLiveData<Order> orderLiveData;
    private final LiveData<String> pageTitle;
    private String pageVariant;
    private String pinEntered;
    private final LiveData<List<RecyclerViewType>> recyclerViewTypes;
    private final ResourceProvider resourceProvider;
    private String selectedTipLabel;
    private String selectedTipWithoutDollarOrPercentage;
    private boolean showCloseCta;
    private boolean showGratuityHalfStackImplicitly;
    private final LiveData<Boolean> showHalfStackLoader;

    @Inject
    public TransactionDetailsFragmentViewModel(ResourceProvider resourceProvider, FolioRepository folioRepository, FolioAnalytics folioAnalytics, NewRelicAnalyticsHelper newRelicAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(folioRepository, "folioRepository");
        Intrinsics.checkNotNullParameter(folioAnalytics, "folioAnalytics");
        Intrinsics.checkNotNullParameter(newRelicAnalyticsHelper, "newRelicAnalyticsHelper");
        this.resourceProvider = resourceProvider;
        this.folioRepository = folioRepository;
        this.folioAnalytics = folioAnalytics;
        this.newRelicAnalyticsHelper = newRelicAnalyticsHelper;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.mOrderId = mutableLiveData;
        this.mRecyclerViewTypes = new MutableLiveData<>();
        MediatorLiveData<Object> mediatorLiveData = new MediatorLiveData<>();
        this.folioMediatorLiveData = mediatorLiveData;
        LiveData<FolioContent> content = folioRepository.getContent();
        this.folioContent = content;
        this.orderLiveData = new MutableLiveData<>();
        this.contentLiveData = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._showHalfStackLoader = mutableLiveData2;
        MutableLiveData<AddGratuityResponseState> mutableLiveData3 = new MutableLiveData<>();
        this._confirmPinErrorStates = mutableLiveData3;
        MutableLiveData<HalfStackFooterViewState> mutableLiveData4 = new MutableLiveData<>();
        this._confirmPinFooterViewState = mutableLiveData4;
        MutableLiveData<GratuityHalfStackHeaderData> mutableLiveData5 = new MutableLiveData<>();
        this._gratuityHalfStackHeaderData = mutableLiveData5;
        MutableLiveData<GratuityHalfStackContentState> mutableLiveData6 = new MutableLiveData<>();
        this._gratuityContentState = mutableLiveData6;
        MutableLiveData<HalfStackFooterViewState> mutableLiveData7 = new MutableLiveData<>();
        this._gratuityHalfSTackFooterViewState = mutableLiveData7;
        LiveData<Order> liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TransactionDetailsFragmentViewModel.folioOrder$lambda$0(this.f$0, (String) obj);
            }
        });
        this.folioOrder = liveDataSwitchMap;
        this.selectedTipLabel = "";
        this.confirmPinErrorStates = mutableLiveData3;
        this.showHalfStackLoader = mutableLiveData2;
        this.confirmPinFooterViewState = mutableLiveData4;
        this.gratuityHalfStackHeaderData = mutableLiveData5;
        MutableLiveData<GratuityHalfStackContentData> mutableLiveData8 = new MutableLiveData<>();
        this._gratuityHalfStackContentData = mutableLiveData8;
        this.gratuityHalfStackContentData = mutableLiveData8;
        this.gratuityHalfSTackFooterViewState = mutableLiveData7;
        this.gratuityContentState = mutableLiveData6;
        this.recyclerViewTypes = Transformations.switchMap(mediatorLiveData, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TransactionDetailsFragmentViewModel.recyclerViewTypes$lambda$1(this.f$0, obj);
            }
        });
        this.pageTitle = Transformations.map(liveDataSwitchMap, new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return TransactionDetailsFragmentViewModel.pageTitle$lambda$2(this.f$0, (Order) obj);
            }
        });
        mediatorLiveData.addSource(content, new TransactionDetailsFragmentViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return TransactionDetailsFragmentViewModel._init_$lambda$3(this.f$0, (FolioContent) obj);
            }
        }));
        mediatorLiveData.addSource(liveDataSwitchMap, new TransactionDetailsFragmentViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.TransactionDetailsFragmentViewModel$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return TransactionDetailsFragmentViewModel._init_$lambda$5(this.f$0, (Order) obj);
            }
        }));
    }

    private final boolean isConfirmTipSubmitEnabled() {
        AdditionalGratuity additionalGratuity;
        String str = this.pinEntered;
        if (str != null && str.length() != 0) {
            return true;
        }
        GratuityHalfStackContentData gratuityHalfStackContentData = this.gratuityHalfStackConfirmedContentData;
        return Intrinsics.areEqual((gratuityHalfStackContentData == null || (additionalGratuity = gratuityHalfStackContentData.getAdditionalGratuity()) == null) ? null : additionalGratuity.getAmount(), FolioConstants.AMOUNT_ZERO);
    }

    public final LiveData<Order> getFolioOrder() {
        return this.folioOrder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData folioOrder$lambda$0(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, String str) {
        FolioRepository folioRepository = transactionDetailsFragmentViewModel.folioRepository;
        Intrinsics.checkNotNull(str);
        return folioRepository.getSelectedOrder(str);
    }

    /* JADX INFO: renamed from: getSelectedTipLabel$dcl_onboard_folio_release, reason: from getter */
    public final String getSelectedTipLabel() {
        return this.selectedTipLabel;
    }

    public final void setSelectedTipLabel$dcl_onboard_folio_release(String str) {
        this.selectedTipLabel = str;
    }

    public final LiveData<AddGratuityResponseState> getConfirmPinErrorStates() {
        return this.confirmPinErrorStates;
    }

    public final LiveData<Boolean> getShowHalfStackLoader() {
        return this.showHalfStackLoader;
    }

    public final LiveData<HalfStackFooterViewState> getConfirmPinFooterViewState() {
        return this.confirmPinFooterViewState;
    }

    /* JADX INFO: renamed from: getGratuityHalfStackHeaderData, reason: collision with other method in class */
    public final LiveData<GratuityHalfStackHeaderData> m1570getGratuityHalfStackHeaderData() {
        return this.gratuityHalfStackHeaderData;
    }

    /* JADX INFO: renamed from: getGratuityHalfStackContentData, reason: collision with other method in class */
    public final LiveData<GratuityHalfStackContentData> m1569getGratuityHalfStackContentData() {
        return this.gratuityHalfStackContentData;
    }

    public final void setGratuityHalfStackContentData(LiveData<GratuityHalfStackContentData> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.gratuityHalfStackContentData = liveData;
    }

    public final LiveData<HalfStackFooterViewState> getGratuityHalfSTackFooterViewState() {
        return this.gratuityHalfSTackFooterViewState;
    }

    public final LiveData<GratuityHalfStackContentState> getGratuityContentState() {
        return this.gratuityContentState;
    }

    public final LiveData<List<RecyclerViewType>> getRecyclerViewTypes() {
        return this.recyclerViewTypes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LiveData recyclerViewTypes$lambda$1(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, Object obj) {
        MutableLiveData<List<RecyclerViewType>> mutableLiveData = transactionDetailsFragmentViewModel.mRecyclerViewTypes;
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        Order order = (Order) transactionDetailsFragmentViewModel.orderLiveData.getValue();
        FolioContent folioContent = (FolioContent) transactionDetailsFragmentViewModel.contentLiveData.getValue();
        ResourceProvider resourceProvider = transactionDetailsFragmentViewModel.resourceProvider;
        boolean z = transactionDetailsFragmentViewModel.isConfirmButtonEnabled;
        boolean z2 = transactionDetailsFragmentViewModel.isSubmit;
        boolean z3 = false;
        boolean z4 = transactionDetailsFragmentViewModel.isTipButtonFocusedForAccessibility && transactionDetailsFragmentViewModel.isAccessibilityFocusNeededForTipAreaButtons;
        if (transactionDetailsFragmentViewModel.isConfirmButtonFocusedForAccessibility && transactionDetailsFragmentViewModel.isAccessibilityFocusNeededForTipAreaButtons) {
            z3 = true;
        }
        mutableLiveData.setValue(folioUtils.buildTransactionDetailsRMs(order, folioContent, resourceProvider, z, z2, z4, z3));
        return transactionDetailsFragmentViewModel.mRecyclerViewTypes;
    }

    public final LiveData<String> getPageTitle() {
        return this.pageTitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String pageTitle$lambda$2(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, Order order) {
        Intrinsics.checkNotNullParameter(order, "it");
        PurchaseDetails purchaseDetails = order.getPurchaseDetails();
        transactionDetailsFragmentViewModel.pageVariant = purchaseDetails != null ? purchaseDetails.getDescription() : null;
        Boolean gratuityEligible = order.getGratuityEligible();
        PurchaseDetails purchaseDetails2 = order.getPurchaseDetails();
        transactionDetailsFragmentViewModel.trackState(gratuityEligible, purchaseDetails2 != null ? purchaseDetails2.getDescription() : null);
        PurchaseDetails purchaseDetails3 = order.getPurchaseDetails();
        if (purchaseDetails3 != null) {
            return purchaseDetails3.getDescription();
        }
        return null;
    }

    public final boolean getShowGratuityHalfStackImplicitly() {
        return this.showGratuityHalfStackImplicitly;
    }

    public final void setShowGratuityHalfStackImplicitly(boolean z) {
        this.showGratuityHalfStackImplicitly = z;
    }

    public final boolean getShowCloseCta() {
        return this.showCloseCta;
    }

    public final void setShowCloseCta(boolean z) {
        this.showCloseCta = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, FolioContent folioContent) {
        transactionDetailsFragmentViewModel.contentLiveData.setValue(folioContent);
        transactionDetailsFragmentViewModel.folioMediatorLiveData.setValue(folioContent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$5(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, Order order) {
        if (order != null) {
            transactionDetailsFragmentViewModel.orderLiveData.setValue(order);
            transactionDetailsFragmentViewModel.folioMediatorLiveData.setValue(order);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getGratuityHalfStackInteractionStatus, reason: from getter */
    public final boolean getIsUserInteractedWithGratuityHalfStack() {
        return this.isUserInteractedWithGratuityHalfStack;
    }

    public final void confirmGratuityHalfStackUserInteraction() {
        this.isUserInteractedWithGratuityHalfStack = true;
    }

    public final void resetGratuityHalfStackUserInteraction() {
        this.selectedTipLabel = "";
        this.isUserInteractedWithGratuityHalfStack = false;
    }

    public final void setOrderId(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        this.mOrderId.setValue(orderId);
    }

    public final void initGratuityHalfStackHeaderData() {
        this._gratuityHalfStackHeaderData.setValue(getGratuityHalfStackHeaderData());
    }

    public final void initGratuityHalfStackContentData() {
        this._gratuityHalfStackContentData.setValue(getGratuityHalfStackContentData());
    }

    public final void updateGratuityHalfStackContentData(TipSelectorActionModel actionData) {
        FinancialInfo financialInfo;
        Intrinsics.checkNotNullParameter(actionData, "actionData");
        Order orderM1568getFolioOrder = m1568getFolioOrder();
        GratuityHalfStackContentData gratuityHalfStackContentData = null;
        Double totalCharge = (orderM1568getFolioOrder == null || (financialInfo = orderM1568getFolioOrder.getFinancialInfo()) == null) ? null : financialInfo.getTotalCharge();
        MutableLiveData<GratuityHalfStackContentData> mutableLiveData = this._gratuityHalfStackContentData;
        GratuityHalfStackContentData gratuityHalfStackContentData2 = (GratuityHalfStackContentData) this.gratuityHalfStackContentData.getValue();
        if (gratuityHalfStackContentData2 != null) {
            if (actionData instanceof CustomTipActionData) {
                CustomTipActionData customTipActionData = (CustomTipActionData) actionData;
                gratuityHalfStackContentData2.setOtherAmountText(customTipActionData.getOtherAmountText());
                gratuityHalfStackContentData2.setOtherAmountFocused(customTipActionData.getIsOtherAmountFocused());
                gratuityHalfStackContentData2.setSelectedTipIndex(CustomAmountIndex.INSTANCE);
            } else if (actionData instanceof FixedTipActionData) {
                gratuityHalfStackContentData2.setOtherAmountText(null);
                gratuityHalfStackContentData2.setOtherAmountFocused(false);
                gratuityHalfStackContentData2.setSelectedTipIndex(((FixedTipActionData) actionData).getFixedAmountIndex());
            }
            gratuityHalfStackContentData2.setOtherAmountConfirmed((actionData instanceof ConfirmedCustomTipData) || (actionData instanceof FixedTipActionData));
            TipValue tip = actionData.getTip();
            if (tip instanceof ValidTip) {
                AdditionalGratuity additionalGratuity = gratuityHalfStackContentData2.getAdditionalGratuity();
                if (additionalGratuity != null) {
                    additionalGratuity.setAmount(Double.valueOf(((ValidTip) tip).getAmount()));
                }
                if (totalCharge != null) {
                    gratuityHalfStackContentData2.setTotalCharge(Double.valueOf(((ValidTip) tip).getAmount() + totalCharge.doubleValue()));
                }
            }
            gratuityHalfStackContentData = gratuityHalfStackContentData2;
        }
        mutableLiveData.setValue(gratuityHalfStackContentData);
    }

    public final void updateGratuityHafStackContentState(GratuityHalfStackContentState gratuityHalfStackContentState) {
        Intrinsics.checkNotNullParameter(gratuityHalfStackContentState, "gratuityHalfStackContentState");
        this._gratuityContentState.setValue(gratuityHalfStackContentState);
    }

    public final void saveValidTipSelectorActionData(TipSelectorActionModel tipSelectorActionModel) {
        Intrinsics.checkNotNullParameter(tipSelectorActionModel, "tipSelectorActionModel");
        this.lastValidTipSelectorActionData = tipSelectorActionModel;
    }

    public final TipSelectorActionModel getLastValidTipSelectorActionData() {
        return this.lastValidTipSelectorActionData;
    }

    public final void updateSelectedTipAnalyticsData(TipSelectorActionModel actionData) {
        String str;
        Intrinsics.checkNotNullParameter(actionData, "actionData");
        TipValue tip = actionData.getTip();
        String strValueOf = tip instanceof ValidTip ? String.valueOf(((ValidTip) tip).getAmount()) : "";
        String fixedTipText = actionData.getFixedTipText();
        String str2 = fixedTipText == null ? strValueOf : fixedTipText;
        if (StringsKt.contains$default(str2, DOLLAR_CHAR, false, 2, (Object) null)) {
            str = AnalyticsConstants.DOLLAR;
        } else if (StringsKt.contains$default(str2, PERCENT_CHAR, false, 2, (Object) null)) {
            str = AnalyticsConstants.PERCENT;
        } else {
            str = AnalyticsConstants.NONE;
            if (!StringsKt.contains$default(str2, AnalyticsConstants.NONE, false, 2, (Object) null)) {
                str = AnalyticsConstants.OTHER;
            }
        }
        this.selectedTipLabel = str;
        this.selectedTipWithoutDollarOrPercentage = StringsKt.replace$default(StringsKt.replace$default(str2, PERCENT_CHAR, "", false, 4, (Object) null), DOLLAR_CHAR, "", false, 4, (Object) null);
    }

    public final void updateGratuityHalfStackFooterState(HalfStackFooterViewState gratuityHalfStackFooterViewState) {
        Intrinsics.checkNotNullParameter(gratuityHalfStackFooterViewState, "gratuityHalfStackFooterViewState");
        this._gratuityHalfSTackFooterViewState.setValue(gratuityHalfStackFooterViewState);
    }

    private final GratuityHalfStackHeaderData getGratuityHalfStackHeaderData() {
        FinancialInfo financialInfo;
        Order order = (Order) this.orderLiveData.getValue();
        return new GratuityHalfStackHeaderData((order == null || (financialInfo = order.getFinancialInfo()) == null) ? null : financialInfo.getGratuityHeaderMedia());
    }

    private final GratuityHalfStackContentData getGratuityHalfStackContentData() {
        AdditionalGratuity additionalGratuity;
        AutoGratuity autoGratuity;
        FinancialInfo financialInfo;
        FinancialInfo financialInfo2;
        AdditionalGratuity additionalGratuity2;
        FinancialInfo financialInfo3;
        GratuityHalfStackContentData gratuityHalfStackContentData = this.gratuityHalfStackConfirmedContentData;
        AdditionalGratuity additionalGratuityCopy$default = null;
        totalCharge = null;
        Double totalCharge = null;
        additionalGratuityCopy$default = null;
        if (gratuityHalfStackContentData != null) {
            if (gratuityHalfStackContentData == null) {
                return null;
            }
            AutoGratuity autoGratuityCopy$default = (gratuityHalfStackContentData == null || (autoGratuity = gratuityHalfStackContentData.getAutoGratuity()) == null) ? null : AutoGratuity.copy$default(autoGratuity, null, null, 3, null);
            GratuityHalfStackContentData gratuityHalfStackContentData2 = this.gratuityHalfStackConfirmedContentData;
            if (gratuityHalfStackContentData2 != null && (additionalGratuity = gratuityHalfStackContentData2.getAdditionalGratuity()) != null) {
                additionalGratuityCopy$default = AdditionalGratuity.copy$default(additionalGratuity, null, null, 3, null);
            }
            return GratuityHalfStackContentData.copy$default(gratuityHalfStackContentData, autoGratuityCopy$default, additionalGratuityCopy$default, null, null, false, false, null, false, 124, null);
        }
        Order order = (Order) this.orderLiveData.getValue();
        AutoGratuity autoGratuity2 = (order == null || (financialInfo3 = order.getFinancialInfo()) == null) ? null : financialInfo3.getAutoGratuity();
        Order order2 = (Order) this.orderLiveData.getValue();
        AdditionalGratuity additionalGratuityCopy$default2 = (order2 == null || (financialInfo2 = order2.getFinancialInfo()) == null || (additionalGratuity2 = financialInfo2.getAdditionalGratuity()) == null) ? null : AdditionalGratuity.copy$default(additionalGratuity2, null, null, 3, null);
        Order order3 = (Order) this.orderLiveData.getValue();
        if (order3 != null && (financialInfo = order3.getFinancialInfo()) != null) {
            totalCharge = financialInfo.getTotalCharge();
        }
        return new GratuityHalfStackContentData(autoGratuity2, additionalGratuityCopy$default2, null, null, false, false, totalCharge, false, 188, null);
    }

    /* JADX INFO: renamed from: getFolioOrder, reason: collision with other method in class */
    public final Order m1568getFolioOrder() {
        return (Order) this.folioOrder.getValue();
    }

    public final List<GratuityOption> getSelectionUpdatedGratuityOptions(Integer tipPosition, List<GratuityOption> gratuityOptions) {
        return FolioUtils.INSTANCE.getSelectionUpdatedGratuityOptions(tipPosition, gratuityOptions, this.resourceProvider);
    }

    public final List<RecyclerViewType> getGratuityHalfStackHeaderRMs(GratuityHalfStackHeaderData headerData) {
        Intrinsics.checkNotNullParameter(headerData, "headerData");
        return FolioUtils.INSTANCE.getGratuityHalfStackHeaderRMs(this.resourceProvider, headerData);
    }

    public static /* synthetic */ List getGratuityHalfStackFooterRMs$default(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, boolean z, boolean z2, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return transactionDetailsFragmentViewModel.getGratuityHalfStackFooterRMs(z, z2, obj);
    }

    public final List<RecyclerViewType> getGratuityHalfStackFooterRMs(boolean isButtonsVisible, boolean isPrimaryButtonEnabled, Object primaryButtonActionData) {
        return FolioUtils.INSTANCE.getGratuityHalfStackFooterRMs(this.resourceProvider, isButtonsVisible, isPrimaryButtonEnabled, primaryButtonActionData);
    }

    public final void saveGratuityHalfStackConfirmedData() {
        this.gratuityHalfStackConfirmedContentData = (GratuityHalfStackContentData) this.gratuityHalfStackContentData.getValue();
    }

    public final void trackActionCTACommon(String action) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        this.folioAnalytics.trackActionCommon(action, String.valueOf(this.pageVariant));
    }

    public final void trackActionCTA(String action) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        this.folioAnalytics.trackActionCTA(action, this.selectedTipLabel, String.valueOf(this.pageVariant));
    }

    public final void trackActionCTAClose() {
        if (Intrinsics.areEqual(this.selectedTipLabel, AnalyticsConstants.NONE) || Intrinsics.areEqual(this.selectedTipWithoutDollarOrPercentage, ZERO_AMOUNT)) {
            this.folioAnalytics.trackActionCommon(AnalyticsConstants.CONFIRM_TIP_HALF_STACK_CLOSE, String.valueOf(this.pageVariant));
        } else {
            this.folioAnalytics.trackActionCommon(AnalyticsConstants.PIN_HALF_STACK_CLOSE, String.valueOf(this.pageVariant));
        }
    }

    public final void trackActionDoneCTA(Double nonCommerceRevenue) {
        this.folioAnalytics.trackActionDoneCTA(nonCommerceRevenue, this.selectedTipLabel, this.selectedTipWithoutDollarOrPercentage, String.valueOf(this.pageVariant));
    }

    public final void trackActionCTASubmit(String action) {
        Intrinsics.checkNotNullParameter(action, OnBoardMetricsAnalyticsConstants.ACTION);
        if (this.pinEntered != null) {
            this.folioAnalytics.trackActionCommon(AnalyticsConstants.PIN_HALF_STACK_SUBMIT + this.selectedTipLabel, String.valueOf(this.pageVariant));
            return;
        }
        this.folioAnalytics.trackActionCommon(action + this.selectedTipLabel, String.valueOf(this.pageVariant));
    }

    public final void trackActionCTASubmitSuccess$dcl_onboard_folio_release(String assetTime, Double nonCommerceRevenue) {
        Intrinsics.checkNotNullParameter(assetTime, "assetTime");
        this.folioAnalytics.trackActionCTASubmitSuccess(assetTime, nonCommerceRevenue, this.selectedTipLabel, this.gratuityOptionLabel, String.valueOf(this.pageVariant));
    }

    public final void updateAdditionalGratuityInDetails(GratuitySubmitActionModel gratuitySubmitActionModel) {
        GratuityOption gratuityOption;
        FinancialInfo financialInfo;
        FinancialInfo financialInfo2;
        AdditionalGratuity additionalGratuity;
        FinancialInfo financialInfo3;
        FinancialInfo financialInfo4;
        List<GratuityOption> gratuityOptions;
        Object next;
        Intrinsics.checkNotNullParameter(gratuitySubmitActionModel, "gratuitySubmitActionModel");
        Order order = (Order) this.folioOrder.getValue();
        if (order != null) {
            MutableLiveData<Order> mutableLiveData = this.orderLiveData;
            FinancialInfo financialInfo5 = order.getFinancialInfo();
            mutableLiveData.setValue(Order.copy$default(order, null, null, null, null, financialInfo5 != null ? FinancialInfo.copy$default(financialInfo5, null, null, null, null, null, null, null, null, 255, null) : null, null, null, null, null, null, 0, 2031, null));
        }
        Order order2 = (Order) this.orderLiveData.getValue();
        if (order2 == null || (financialInfo4 = order2.getFinancialInfo()) == null || (gratuityOptions = financialInfo4.getGratuityOptions()) == null) {
            gratuityOption = null;
        } else {
            Iterator<T> it = gratuityOptions.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((GratuityOption) next).getIsSelected());
            gratuityOption = (GratuityOption) next;
        }
        if (gratuityOption != null) {
            String label = gratuityOption.getLabel();
            this.gratuityOptionLabel = label != null ? StringsKt.replace$default(label, PERCENT_CHAR, "", false, 4, (Object) null) : null;
        }
        TipValue tip = gratuitySubmitActionModel.getTipSelectorAction().getTip();
        if (tip instanceof ValidTip) {
            Order order3 = (Order) this.orderLiveData.getValue();
            Double totalCharge = (order3 == null || (financialInfo3 = order3.getFinancialInfo()) == null) ? null : financialInfo3.getTotalCharge();
            Order order4 = (Order) this.orderLiveData.getValue();
            if (order4 != null && (financialInfo2 = order4.getFinancialInfo()) != null && (additionalGratuity = financialInfo2.getAdditionalGratuity()) != null) {
                additionalGratuity.setAmount(Double.valueOf(((ValidTip) tip).getAmount()));
            }
            Order order5 = (Order) this.orderLiveData.getValue();
            if (order5 != null && (financialInfo = order5.getFinancialInfo()) != null) {
                financialInfo.setTotalCharge(totalCharge != null ? Double.valueOf(totalCharge.doubleValue() + ((ValidTip) tip).getAmount()) : null);
            }
            this.isConfirmButtonEnabled = true;
            MediatorLiveData<Object> mediatorLiveData = this.folioMediatorLiveData;
            mediatorLiveData.setValue(mediatorLiveData.getValue());
        }
    }

    public final void refreshTipAreaButtonsAccessibilityFocus() {
        this.isAccessibilityFocusNeededForTipAreaButtons = true;
        MediatorLiveData<Object> mediatorLiveData = this.folioMediatorLiveData;
        mediatorLiveData.setValue(mediatorLiveData.getValue());
        this.isConfirmButtonFocusedForAccessibility = false;
        this.isTipButtonFocusedForAccessibility = false;
        this.isAccessibilityFocusNeededForTipAreaButtons = false;
    }

    public final void setConfirmButtonFocusedForAccessibility() {
        this.isConfirmButtonFocusedForAccessibility = true;
    }

    public final void setTipButtonFocusedForAccessibility() {
        this.isTipButtonFocusedForAccessibility = true;
    }

    public final HalfStackDto getConfirmPinHalfStackDto() {
        String title;
        PinScreenAccessibility pinScreenAccessibility;
        Labels labels;
        PinScreen pinScreen;
        setConfirmPinFooterViewStateDefault();
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        Labels labels2 = (folioContent == null || (pinScreen = folioContent.getPinScreen()) == null) ? null : pinScreen.getLabels();
        ResourceProvider resourceProvider = this.resourceProvider;
        int i = R$string.accessibility_label_comma_separate_heading;
        FolioContent folioContent2 = (FolioContent) this.contentLiveData.getValue();
        if (folioContent2 == null || (pinScreenAccessibility = folioContent2.getPinScreenAccessibility()) == null || (labels = pinScreenAccessibility.getLabels()) == null || (title = labels.getTitle()) == null) {
            title = "";
        }
        return new HalfStackDto(folioUtils.getConfirmTipHalfStackHeaderRM(labels2, resourceProvider.getString(i, title)), getConfirmTipHalfStackContentRMs$default(this, null, null, null, 7, null), getConfirmTipHalfStackFooterRMs$default(this, false, isConfirmTipSubmitEnabled(), 1, null));
    }

    public final List<FixedTipAreaViewRM> getFixedTipRMs(List<GratuityOption> gratuityOptions, boolean enabledAccessibilityFocusForFixedTipAmount) {
        Intrinsics.checkNotNullParameter(gratuityOptions, "gratuityOptions");
        return FolioUtils.INSTANCE.getFixedTipRMs(gratuityOptions, enabledAccessibilityFocusForFixedTipAmount, this.resourceProvider);
    }

    public final List<RecyclerViewType> getGratuityHalfStackContentRMs(GratuityHalfStackContentState contentState) {
        Intrinsics.checkNotNullParameter(contentState, "contentState");
        return FolioUtils.INSTANCE.getGratuityHalfStackContentRMs(contentState, this.resourceProvider);
    }

    public final GratuityHalfStackContentState getGratuityContentState(GratuityHalfStackContentData contentData, TipSelectorViewState tipSelectorViewState) {
        Intrinsics.checkNotNullParameter(tipSelectorViewState, "tipSelectorViewState");
        return FolioUtils.INSTANCE.getGratuityContentState(contentData, tipSelectorViewState, this.resourceProvider);
    }

    public static /* synthetic */ List getConfirmTipHalfStackFooterRMs$default(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return transactionDetailsFragmentViewModel.getConfirmTipHalfStackFooterRMs(z, z2);
    }

    public final List<RecyclerViewType> getConfirmTipHalfStackFooterRMs(boolean isCloseCTAEnabled, boolean isSubmitCTAEnabled) {
        PinScreen pinScreen;
        PinScreenButtons buttons;
        ContentCTA ctaConfirmButton;
        PinScreen pinScreen2;
        PinScreenButtons buttons2;
        ContentCTA ctaCancelButton;
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        ResourceProvider resourceProvider = this.resourceProvider;
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        String alt = null;
        String alt2 = (folioContent == null || (pinScreen2 = folioContent.getPinScreen()) == null || (buttons2 = pinScreen2.getButtons()) == null || (ctaCancelButton = buttons2.getCtaCancelButton()) == null) ? null : ctaCancelButton.getAlt();
        FolioContent folioContent2 = (FolioContent) this.contentLiveData.getValue();
        if (folioContent2 != null && (pinScreen = folioContent2.getPinScreen()) != null && (buttons = pinScreen.getButtons()) != null && (ctaConfirmButton = buttons.getCtaConfirmButton()) != null) {
            alt = ctaConfirmButton.getAlt();
        }
        return folioUtils.getConfirmTipHalfStackFooterRMs(resourceProvider, isSubmitCTAEnabled, isCloseCTAEnabled, alt2, alt);
    }

    public static /* synthetic */ List getConfirmTipHalfStackContentRMs$default(TransactionDetailsFragmentViewModel transactionDetailsFragmentViewModel, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        return transactionDetailsFragmentViewModel.getConfirmTipHalfStackContentRMs(str, str2, bool);
    }

    public final List<RecyclerViewType> getConfirmTipHalfStackContentRMs(String pinText, String errorText, Boolean isLocalError) {
        PinScreen pinScreen;
        PinScreenButtons buttons;
        ContentCTA ctaHelpButton;
        PinScreen pinScreen2;
        PinScreenButtons buttons2;
        ContentCTA ctaHelpButton2;
        Double totalCharge;
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        ResourceProvider resourceProvider = this.resourceProvider;
        GratuityHalfStackContentData gratuityHalfStackContentData = this.gratuityHalfStackConfirmedContentData;
        String action = null;
        AdditionalGratuity additionalGratuity = gratuityHalfStackContentData != null ? gratuityHalfStackContentData.getAdditionalGratuity() : null;
        GratuityHalfStackContentData gratuityHalfStackContentData2 = this.gratuityHalfStackConfirmedContentData;
        double dDoubleValue = (gratuityHalfStackContentData2 == null || (totalCharge = gratuityHalfStackContentData2.getTotalCharge()) == null) ? FolioConstants.AMOUNT_ZERO : totalCharge.doubleValue();
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        String label = (folioContent == null || (pinScreen2 = folioContent.getPinScreen()) == null || (buttons2 = pinScreen2.getButtons()) == null || (ctaHelpButton2 = buttons2.getCtaHelpButton()) == null) ? null : ctaHelpButton2.getLabel();
        FolioContent folioContent2 = (FolioContent) this.contentLiveData.getValue();
        if (folioContent2 != null && (pinScreen = folioContent2.getPinScreen()) != null && (buttons = pinScreen.getButtons()) != null && (ctaHelpButton = buttons.getCtaHelpButton()) != null) {
            action = ctaHelpButton.getAction();
        }
        return folioUtils.getConfirmTipHalfStackContentRMs(resourceProvider, additionalGratuity, dDoubleValue, label, action, pinText, errorText, isLocalError, (FolioContent) this.contentLiveData.getValue());
    }

    public final boolean isInvalidPinEntered() {
        int length;
        String str = this.pinEntered;
        return str != null && 1 <= (length = str.length()) && length < 4;
    }

    public final void updatePinEntered(String pin) {
        this.pinEntered = pin;
    }

    public final void addGratuity() {
        this._showHalfStackLoader.postValue(Boolean.TRUE);
        updateConfirmPinFooterViewState(SubmitAndCloseDisabled.INSTANCE);
        Order order = (Order) this.orderLiveData.getValue();
        if (order != null) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new TransactionDetailsFragmentViewModel$addGratuity$1$1(this, order, null), 3, (Object) null);
        }
    }

    public final void updateConfirmPinFooterViewState(HalfStackFooterViewState halfStackFooterViewState) {
        Intrinsics.checkNotNullParameter(halfStackFooterViewState, "halfStackFooterViewState");
        this._confirmPinFooterViewState.postValue(halfStackFooterViewState);
    }

    public final void setConfirmPinFooterViewStateDefault() {
        updateConfirmPinFooterViewState(isConfirmTipSubmitEnabled() ? SubmitAndCloseEnabled.INSTANCE : SubmitDisabled.INSTANCE);
    }

    public final FolioAlertData getConfirmTipHelpAlertMessage() {
        Modals modals;
        ContentAlert guestService;
        Modals modals2;
        ContentAlert guestService2;
        this.folioAnalytics.trackActionCommon(AnalyticsConstants.PIN_HALF_STACK_HELP, String.valueOf(this.pageVariant));
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        String message = null;
        String title = (folioContent == null || (modals2 = folioContent.getModals()) == null || (guestService2 = modals2.getGuestService()) == null) ? null : guestService2.getTitle();
        FolioContent folioContent2 = (FolioContent) this.contentLiveData.getValue();
        if (folioContent2 != null && (modals = folioContent2.getModals()) != null && (guestService = modals.getGuestService()) != null) {
            message = guestService.getMessage();
        }
        return new FolioAlertData(title, message);
    }

    public final FolioAlertData getAddGratuityLockedAlertMessage() {
        Modals modals;
        ContentAlert errorPin;
        Modals modals2;
        ContentAlert errorPin2;
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        String message = null;
        String title = (folioContent == null || (modals2 = folioContent.getModals()) == null || (errorPin2 = modals2.getErrorPin()) == null) ? null : errorPin2.getTitle();
        FolioContent folioContent2 = (FolioContent) this.contentLiveData.getValue();
        if (folioContent2 != null && (modals = folioContent2.getModals()) != null && (errorPin = modals.getErrorPin()) != null) {
            message = errorPin.getMessage();
        }
        return new FolioAlertData(title, message);
    }

    public final String getConfirmTipGuestServiceAction() {
        PinScreen pinScreen;
        PinScreenButtons buttons;
        ContentCTA ctaHelpButton;
        FolioContent folioContent = (FolioContent) this.contentLiveData.getValue();
        if (folioContent == null || (pinScreen = folioContent.getPinScreen()) == null || (buttons = pinScreen.getButtons()) == null || (ctaHelpButton = buttons.getCtaHelpButton()) == null) {
            return null;
        }
        return ctaHelpButton.getAction();
    }

    public final void trackState(Boolean gratuityEligible, String pageTitle) {
        String str;
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        String strRemoveNonAlphanumericWithSlashAndSpace = pageTitle != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(pageTitle) : null;
        if (Intrinsics.areEqual(gratuityEligible, Boolean.TRUE)) {
            str = AnalyticsConstants.OPEN_RECEIPT_STATE;
        } else {
            str = AnalyticsConstants.CLOSED_RECEIPT_STATE;
        }
        folioAnalytics.trackTransactionDetailsState(AnalyticsConstants.DRG_RECEIPT, strRemoveNonAlphanumericWithSlashAndSpace, str);
    }

    public final void trackAddTipCtaAnalytics() {
        PurchaseDetails purchaseDetails;
        String str = (String) this.pageTitle.getValue();
        Date serviceTime = null;
        String strRemoveNonAlphanumericWithSlashAndSpace = str != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(str) : null;
        if (this.isConfirmButtonEnabled) {
            FolioAnalytics.trackCtaAnalytics$default(this.folioAnalytics, AnalyticsConstants.DRG_RECEIPT, null, null, null, strRemoveNonAlphanumericWithSlashAndSpace, AnalyticsConstants.MODIFY_TIP, 14, null);
            return;
        }
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        FolioUtils folioUtils = FolioUtils.INSTANCE;
        Order order = (Order) this.orderLiveData.getValue();
        if (order != null && (purchaseDetails = order.getPurchaseDetails()) != null) {
            serviceTime = purchaseDetails.getServiceTime();
        }
        folioAnalytics.trackCtaAnalytics(AnalyticsConstants.DRG_RECEIPT, "1", AnalyticsConstants.ADD_GRATUITY, String.valueOf(folioUtils.getAnalyticsAssetTime(serviceTime)), strRemoveNonAlphanumericWithSlashAndSpace, AnalyticsConstants.ADD_TIP);
    }

    public final void trackConfirmTipCtaAnalytics() {
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        String str = (String) this.pageTitle.getValue();
        FolioAnalytics.trackCtaAnalytics$default(folioAnalytics, AnalyticsConstants.DRG_RECEIPT, null, null, null, str != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(str) : null, AnalyticsConstants.CONFIRM_TIP, 14, null);
    }

    public final void trackBackActionAnalytics() {
        FolioAnalytics folioAnalytics = this.folioAnalytics;
        String str = (String) this.pageTitle.getValue();
        folioAnalytics.trackBackActionAnalytics(AnalyticsConstants.DRG_RECEIPT, str != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(str) : null, "Back");
    }

    public final void sendErrorLogToNewRelic(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.newRelicAnalyticsHelper.recordHandledException(e);
    }
}
