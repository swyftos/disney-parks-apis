package com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail;

import android.app.Activity;
import android.net.Uri;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.olci.data.repository.CheckInRepositoryImpl;
import com.disney.wdpro.eservices_ui.resort.data.usecase.impl.MagicBandInfoUseCase;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.BandImage;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.EncodingDetails;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.InterstitialImageModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaDetails;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaIdentifier;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.MediaProductResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncode;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackRequestKt;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.TrackResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.receiver.LinkBandReceiver;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.ButtonAction;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.EligibilityTrack;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.EncodeStatus;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.ErrorType;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.Events;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeStates;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.service.model.resort.Accommodation;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.s0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 µ\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0006¶\u0001·\u0001µ\u0001BQ\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010!\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\b\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u00182\b\u0010 \u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b!\u0010\"J2\u0010)\u001a\u00020\u001a2!\u0010(\u001a\u001d\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\u001a0#H\u0002¢\u0006\u0004\b)\u0010*JK\u00103\u001a\"\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010100j\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u000101`2*\u00020+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b3\u00104J)\u0010:\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u00020\u00182\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J'\u0010<\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b<\u0010=J'\u0010>\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u00182\u0006\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b>\u0010=J\u0019\u0010A\u001a\u00020\u00182\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020C2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010I\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010$H\u0001¢\u0006\u0004\bG\u0010HJ\r\u0010J\u001a\u00020\u001a¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u001a¢\u0006\u0004\bL\u0010KJ\u001f\u0010P\u001a\u00020\u001a2\b\u0010M\u001a\u0004\u0018\u00010\u00182\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u001a2\b\u0010M\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\u001a¢\u0006\u0004\bT\u0010KJ%\u0010X\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020\u00182\u0006\u0010V\u001a\u00020N2\u0006\u0010W\u001a\u00020N¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u001a¢\u0006\u0004\bZ\u0010KJ\u0015\u0010]\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u0015\u0010_\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b_\u0010^J\u0015\u0010b\u001a\u00020\u001a2\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ#\u0010f\u001a\u00020\u001a2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u00182\b\u0010e\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020N¢\u0006\u0004\bh\u0010iJ\u0015\u0010l\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\u0015\u0010n\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bn\u0010mJ\r\u0010o\u001a\u00020\u001a¢\u0006\u0004\bo\u0010KJ!\u0010q\u001a\u00020\u001a2\b\u0010p\u001a\u0004\u0018\u00010\u00182\b\u0010\u001f\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bq\u0010gJ!\u0010t\u001a\u00020\u001a2\b\u0010r\u001a\u0004\u0018\u00010\u00182\b\u0010s\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bt\u0010gJ\u0015\u0010v\u001a\u00020\u001a2\u0006\u0010u\u001a\u00020\u0018¢\u0006\u0004\bv\u0010SJ\u0015\u0010y\u001a\u00020\u001a2\u0006\u0010x\u001a\u00020w¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020N¢\u0006\u0004\b{\u0010iJ\u0015\u0010~\u001a\u00020\u001a2\u0006\u0010}\u001a\u00020|¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0080\u0001\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u00020\u0018H\u0096@¢\u0006\u0005\b\u0080\u0001\u0010\u001cJ-\u0010\u0083\u0001\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u00182\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0006\u0010e\u001a\u00020\u0018H\u0096@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0085\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0086\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0087\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010\u0088\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010\u0089\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u008a\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010\u008b\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u008c\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010\u008d\u0001R\u001f\u0010\u0090\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001f\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0091\u0001R\u001e\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020?0\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001f\u0010\u0099\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001b\u0010\u009b\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0005\b \u0001\u0010SR,\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010¨\u0001\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¨\u0001\u0010\u009d\u0001\u001a\u0006\b©\u0001\u0010\u009f\u0001\"\u0005\bª\u0001\u0010SR\u0019\u0010«\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010\u009d\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u009d\u0001R\u001c\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010²\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b±\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030\u0098\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b³\u0001\u0010¯\u0001¨\u0006¸\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "La80/a;", "Lw70/a;", "nfcEncoder", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "selfEncodingRepository", "Lcom/disney/wdpro/eservices_ui/resort/data/usecase/impl/MagicBandInfoUseCase;", "magicBandInfoUseCase", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "resortUIManager", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "selfEncodeAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;", "selfEncodeNewRelicUtils", "<init>", "(Lw70/a;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;Lcom/disney/wdpro/eservices_ui/resort/data/usecase/impl/MagicBandInfoUseCase;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;)V", "", "facilityId", "", "showErrorModel", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mediaVisualId", "displayVisualId", "mediaProductId", "productCategory", "buildLinkUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "Lkotlin/ParameterName;", "name", "data", "onSuccess", "checkModel", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/disney/wdpro/self_encode_core/encode/i;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/EncodeStatus;", "encodeStatus", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ErrorType;", "errorType", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "addLogData", "(Lcom/disney/wdpro/self_encode_core/encode/i;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/EncodeStatus;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ErrorType;)Ljava/util/HashMap;", "muId", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;", "trackResponse", "Lcom/disney/wdpro/self_encode_core/encode/l;", "trackInfo", "manageRetrieveTrackInfoSuccess", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;Lcom/disney/wdpro/self_encode_core/encode/l;)Lcom/disney/wdpro/self_encode_core/encode/l;", "manageTrackResponseStatusNotEncoded", "(Ljava/lang/String;Lcom/disney/wdpro/self_encode_core/encode/l;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackResponse;)V", "manageTrackResponseStatusEncoded", "", "statusCode", "getErrorMessageFromStatusCode", "(Ljava/lang/Integer;)Ljava/lang/String;", "Lb80/a;", "getErrorCodeStatusCode", "(Ljava/lang/Integer;)Lb80/a;", MMEConstants.ML_MODEL, "setSelfEncodeModel$resort_ui_keyRelease", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "setSelfEncodeModel", "onResume", "()V", "onPause", "reservationNumber", "", "comesFromDeepLink", "validateReservationList", "(Ljava/lang/String;Z)V", "validateEligibility", "(Ljava/lang/String;)V", "onLoad", CallDialogFragment.PHONE_NUMBER_ARGS, "hasTelephony", "onError", "onPhoneNumberClicked", "(Ljava/lang/String;ZZ)V", "onOpenScanner", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ButtonAction;", "action", "trackButtonAction", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ButtonAction;)V", "onClose", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeStates;", "state", "trackState", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeStates;)V", "title", CallDialogFragment.MESSAGE_ARGS, "trackAlertAction", "(Ljava/lang/String;Ljava/lang/String;)V", "maxScanAttempts", "()Z", "Landroid/app/Activity;", "activity", "onStarScanner", "(Landroid/app/Activity;)V", "onDisabledScanner", "onSuccessScanner", "mediaId", "onUnlinkedBand", "avatarId", "guestName", "onLinkedBand", "errorMsg", "onDismissBandFlow", "Lcom/disney/wdpro/self_encode_core/encode/f$a;", "encodeState", "onErrorScanner", "(Lcom/disney/wdpro/self_encode_core/encode/f$a;)V", "checkNetworkConnection", "Lb80/b;", "errorModel", "trackNewRelicError", "(Lb80/b;)V", "retrieveTrackInfo", "La80/b;", "encodingStatus", "updateEncodingStatus", "(Ljava/lang/String;La80/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw70/a;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "Lcom/disney/wdpro/eservices_ui/resort/data/usecase/impl/MagicBandInfoUseCase;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeNewRelicUtils;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", "selfEncodeEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "selfEncodeStatesMutableLiveData", "Landroidx/lifecycle/r0;", "scanAttemptsMutableLiveData", "Landroidx/lifecycle/r0;", "Lpo0/d0;", "Lcom/disney/wdpro/self_encode_core/encode/f;", "_encodeState", "Lpo0/d0;", "selfEncodeModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "Ljava/lang/String;", "getFacilityId", "()Ljava/lang/String;", "setFacilityId", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "setResortItem", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "reservationId", "getReservationId", "setReservationId", "reservationGuestIds", "reservationIdByFacility", "Landroidx/lifecycle/m0;", "getSelfEncodeEventsLiveData", "()Landroidx/lifecycle/m0;", "selfEncodeEventsLiveData", "getSelfEncodeStatesLiveData", "selfEncodeStatesLiveData", "getEncodeStateLiveData", "encodeStateLiveData", "Companion", "State", "Event", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelfEncodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,668:1\n1#2:669\n230#3,2:670\n230#4,5:672\n230#4,5:677\n*S KotlinDebug\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel\n*L\n512#1:670,2\n541#1:672,5\n565#1:677,5\n*E\n"})
public final class SelfEncodeViewModel extends r1 implements androidx.lifecycle.d0, a80.a {

    @NotNull
    public static final String ACCOMMODATION_PAST_VISIT = "Past Visit";

    @NotNull
    public static final String BAD_REQUEST_CODE = "R400";
    public static final int DATA_LOAD_ERROR = 1;

    @NotNull
    private static final String ENCODE_PROCESS_FAILURE = "Unable to complete MB encode process";

    @NotNull
    public static final String ENCODE_STATUS = "status";

    @NotNull
    public static final String ERROR_CODE_KEY = "errorCode";

    @NotNull
    public static final String ERROR_TYPE = "errorType";

    @NotNull
    public static final String FACILITY_ID = "facilityId";

    @NotNull
    public static final String LINK_MB_GUEST_IDS = "guestIds";

    @NotNull
    public static final String LINK_MB_PATH = "magicaccess/media/assign";

    @NotNull
    public static final String LINK_MB_PROD_CAT = "productCategory";

    @NotNull
    public static final String LINK_MB_PROD_ID = "productId";

    @NotNull
    public static final String LINK_MB_VID = "visualId";

    @NotNull
    public static final String LINK_MB_V_VID = "displayVisualId";

    @NotNull
    public static final String MAGIC_BAND_2 = "BAND";
    public static final int MAX_SCAN_ATTEMPTS = 5;
    public static final int MEDIA_ERROR = 4;
    public static final int NETWORK_ERROR = 0;

    @NotNull
    public static final String RESERVATION_ID = "reservationId";
    public static final int SCAN_ERROR = 2;
    public static final int SCAN_SERVER_ERROR = 3;

    @NotNull
    private static final String STATUS_ENCODED = "ENCODED";

    @NotNull
    private static final String STATUS_FAILED = "FAILEDTOENCODE";

    @NotNull
    private static final String STATUS_TRACK_RETURNED = "TRACKRETURNED";

    @NotNull
    private static final String TO_MANY_REQUEST_MESSAGE = "This MagicBand is having trouble connecting";
    public static final int TO_MAY_REQUEST_STATUS_CODE = 429;

    @NotNull
    private final po0.d0<com.disney.wdpro.self_encode_core.encode.f> _encodeState;

    @NotNull
    private final AccessManager accessManager;

    @Nullable
    private String facilityId;

    @NotNull
    private final MagicBandInfoUseCase magicBandInfoUseCase;

    @NotNull
    private final w70.a nfcEncoder;

    @NotNull
    private final CommonPreferencesUtils preferencesUtils;

    @NotNull
    private final com.disney.wdpro.commons.monitor.v reachabilityMonitor;

    @NotNull
    private String reservationGuestIds;

    @Nullable
    private String reservationId;

    @Nullable
    private String reservationIdByFacility;

    @Nullable
    private ResortItem resortItem;

    @NotNull
    private final ResortUIManager resortUIManager;

    @NotNull
    private final r0<Integer> scanAttemptsMutableLiveData;

    @NotNull
    private final SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Event> selfEncodeEventsMutableLiveData;

    @Nullable
    private SelfEncode selfEncodeModel;

    @NotNull
    private final SelfEncodeNewRelicUtils selfEncodeNewRelicUtils;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<State> selfEncodeStatesMutableLiveData;

    @NotNull
    private final SelfEncodingRepository selfEncodingRepository;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$1", f = "SelfEncodeViewModel.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            SelfEncodeViewModel selfEncodeViewModel;
            SelfEncode selfEncode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SelfEncodeViewModel selfEncodeViewModel2 = SelfEncodeViewModel.this;
                SelfEncodingRepository selfEncodingRepository = selfEncodeViewModel2.selfEncodingRepository;
                this.L$0 = selfEncodeViewModel2;
                this.label = 1;
                Object selfEncodeModel = selfEncodingRepository.getSelfEncodeModel(this);
                if (selfEncodeModel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                selfEncodeViewModel = selfEncodeViewModel2;
                obj = selfEncodeModel;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                selfEncodeViewModel = (SelfEncodeViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                selfEncode = (SelfEncode) ((Result.Success) result).getData();
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                selfEncode = null;
            }
            selfEncodeViewModel.selfEncodeModel = selfEncode;
            SelfEncodeViewModel.this.selfEncodeStatesMutableLiveData.setValue(new State.Loading(SelfEncodeViewModel.this.selfEncodeModel));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", "", "<init>", "()V", "OnOpenScanner", "OnStartScanner", "OnClose", "OnPhoneNumberClicked", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnClose;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnOpenScanner;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnPhoneNumberClicked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnStartScanner;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Event {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnClose;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnClose extends Event {

            @NotNull
            public static final OnClose INSTANCE = new OnClose();

            private OnClose() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnOpenScanner;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnOpenScanner extends Event {

            @NotNull
            private final SelfEncode model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnOpenScanner(@NotNull SelfEncode selfEncode) {
                super(null);
                Intrinsics.checkNotNullParameter(selfEncode, MMEConstants.ML_MODEL);
                this.model = selfEncode;
            }

            @NotNull
            public final SelfEncode getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnPhoneNumberClicked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", "hasTelephony", "", CallDialogFragment.PHONE_NUMBER_ARGS, "", "<init>", "(ZLjava/lang/String;)V", "getHasTelephony", "()Z", "getPhoneNumber", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPhoneNumberClicked extends Event {
            private final boolean hasTelephony;

            @Nullable
            private final String phoneNumber;

            public OnPhoneNumberClicked(boolean z, @Nullable String str) {
                super(null);
                this.hasTelephony = z;
                this.phoneNumber = str;
            }

            public final boolean getHasTelephony() {
                return this.hasTelephony;
            }

            @Nullable
            public final String getPhoneNumber() {
                return this.phoneNumber;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event$OnStartScanner;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$Event;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnStartScanner extends Event {

            @NotNull
            public static final OnStartScanner INSTANCE = new OnStartScanner();

            private OnStartScanner() {
                super(null);
            }
        }

        public /* synthetic */ Event(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Event() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "", "<init>", "()V", "Loading", "NavigateToUri", "Loaded", "Unlinked", "DismissLinked", "Linked", "Success", "Error", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$DismissLinked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Error;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Linked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loaded;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$NavigateToUri;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Success;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Unlinked;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$DismissLinked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "errorMsg", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "getErrorMsg", "()Ljava/lang/String;", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DismissLinked extends State {

            @NotNull
            private final String errorMsg;

            @NotNull
            private final SelfEncode model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DismissLinked(@NotNull String str, @NotNull SelfEncode selfEncode) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorMsg");
                Intrinsics.checkNotNullParameter(selfEncode, MMEConstants.ML_MODEL);
                this.errorMsg = str;
                this.model = selfEncode;
            }

            @NotNull
            public final String getErrorMsg() {
                return this.errorMsg;
            }

            @NotNull
            public final SelfEncode getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Error;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "type", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;I)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "getType", "()I", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Error extends State {

            @Nullable
            private final SelfEncode model;
            private final int type;

            public Error(@Nullable SelfEncode selfEncode, int i) {
                super(null);
                this.model = selfEncode;
                this.type = i;
            }

            @Nullable
            public final SelfEncode getModel() {
                return this.model;
            }

            public final int getType() {
                return this.type;
            }

            public /* synthetic */ Error(SelfEncode selfEncode, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : selfEncode, i);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Linked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "avatarUrl", "", LinkBandReceiver.DISPLAY_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "getDisplayName", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Linked extends State {

            @Nullable
            private final String avatarUrl;

            @Nullable
            private final String displayName;

            /* JADX WARN: Illegal instructions before constructor call */
            public Linked() {
                String str = null;
                this(str, str, 3, str);
            }

            @Nullable
            public final String getAvatarUrl() {
                return this.avatarUrl;
            }

            @Nullable
            public final String getDisplayName() {
                return this.displayName;
            }

            public Linked(@Nullable String str, @Nullable String str2) {
                super(null);
                this.avatarUrl = str;
                this.displayName = str2;
            }

            public /* synthetic */ Linked(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends State {

            @Nullable
            private final SelfEncode model;

            public Loading(@Nullable SelfEncode selfEncode) {
                super(null);
                this.model = selfEncode;
            }

            @Nullable
            public final SelfEncode getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$NavigateToUri;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToUri extends State {

            @NotNull
            public static final NavigateToUri INSTANCE = new NavigateToUri();

            private NavigateToUri() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Success;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Success extends State {

            @NotNull
            private final SelfEncode model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull SelfEncode selfEncode) {
                super(null);
                Intrinsics.checkNotNullParameter(selfEncode, MMEConstants.ML_MODEL);
                this.model = selfEncode;
            }

            @NotNull
            public final SelfEncode getModel() {
                return this.model;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Unlinked;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "mediaImageUrl", "", "deepLinkUri", "type", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "getMediaImageUrl", "()Ljava/lang/String;", "getDeepLinkUri", "getType", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Unlinked extends State {

            @NotNull
            private final String deepLinkUri;

            @Nullable
            private final String mediaImageUrl;

            @NotNull
            private final SelfEncode model;

            @Nullable
            private final String type;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unlinked(@NotNull SelfEncode selfEncode, @Nullable String str, @NotNull String str2, @Nullable String str3) {
                super(null);
                Intrinsics.checkNotNullParameter(selfEncode, MMEConstants.ML_MODEL);
                Intrinsics.checkNotNullParameter(str2, "deepLinkUri");
                this.model = selfEncode;
                this.mediaImageUrl = str;
                this.deepLinkUri = str2;
                this.type = str3;
            }

            @NotNull
            public final String getDeepLinkUri() {
                return this.deepLinkUri;
            }

            @Nullable
            public final String getMediaImageUrl() {
                return this.mediaImageUrl;
            }

            @NotNull
            public final SelfEncode getModel() {
                return this.model;
            }

            @Nullable
            public final String getType() {
                return this.type;
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State$Loaded;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$State;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "facilityId", "", "eligible", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;Ljava/lang/String;Z)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncode;", "getFacilityId", "()Ljava/lang/String;", "getEligible", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loaded extends State {
            private final boolean eligible;

            @Nullable
            private final String facilityId;

            @NotNull
            private final SelfEncode model;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Loaded(@NotNull SelfEncode selfEncode, @Nullable String str, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(selfEncode, MMEConstants.ML_MODEL);
                this.model = selfEncode;
                this.facilityId = str;
                this.eligible = z;
            }

            public final boolean getEligible() {
                return this.eligible;
            }

            @Nullable
            public final String getFacilityId() {
                return this.facilityId;
            }

            @NotNull
            public final SelfEncode getModel() {
                return this.model;
            }

            public /* synthetic */ Loaded(SelfEncode selfEncode, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(selfEncode, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b80.a.values().length];
            try {
                iArr[b80.a.SERVER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b80.a.MEDIA_CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onLinkedBand$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onLinkedBand$1", f = "SelfEncodeViewModel.kt", i = {0, 0}, l = {350}, m = "invokeSuspend", n = {"it", "$i$a$-let-SelfEncodeViewModel$onLinkedBand$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C02541 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $avatarId;
        final /* synthetic */ String $guestName;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02541(String str, String str2, Continuation<? super C02541> continuation) {
            super(2, continuation);
            this.$avatarId = str;
            this.$guestName = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02541(this.$avatarId, this.$guestName, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            State.Linked linked;
            com.disney.wdpro.commons.livedata.b bVar2;
            String str;
            State.Linked linked2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            String str2 = null;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bVar = SelfEncodeViewModel.this.selfEncodeStatesMutableLiveData;
                String str3 = this.$avatarId;
                if (str3 != null) {
                    SelfEncodeViewModel selfEncodeViewModel = SelfEncodeViewModel.this;
                    String str4 = this.$guestName;
                    ResortUIManager resortUIManager = selfEncodeViewModel.resortUIManager;
                    this.L$0 = str4;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(str3);
                    this.L$2 = bVar;
                    this.I$0 = 0;
                    this.label = 1;
                    Object avatarById = resortUIManager.getAvatarById(str3, this);
                    if (avatarById == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar2 = bVar;
                    obj = avatarById;
                    str = str4;
                } else {
                    linked = new State.Linked(str2, this.$guestName, i2, str2);
                }
                bVar.setValue(linked);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (com.disney.wdpro.commons.livedata.b) this.L$2;
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.eservices_ui.commons.utils.Result.Success success = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
            if (success instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Failure) {
                linked2 = new State.Linked(str2, str, i2, str2);
            } else {
                if (!(success instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                linked2 = new State.Linked(((Avatar) success.getData()).getImageAvatar(), str);
            }
            com.disney.wdpro.commons.livedata.b bVar3 = bVar2;
            linked = linked2;
            bVar = bVar3;
            bVar.setValue(linked);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onLoad$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onLoad$1", f = "SelfEncodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02551 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02551(Continuation<? super C02551> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02551(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SelfEncodeViewModel.this.selfEncodeStatesMutableLiveData.setValue(new State.Loading(SelfEncodeViewModel.this.selfEncodeModel));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onStarScanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onStarScanner$1", f = "SelfEncodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSelfEncodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$onStarScanner$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,668:1\n230#2,5:669\n*S KotlinDebug\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$onStarScanner$1\n*L\n277#1:669,5\n*E\n"})
    static final class C02561 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02561(Continuation<? super C02561> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02561(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            po0.d0 d0Var = SelfEncodeViewModel.this._encodeState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.c(value, com.disney.wdpro.self_encode_core.encode.f.b.INSTANCE));
            r0 r0Var = SelfEncodeViewModel.this.scanAttemptsMutableLiveData;
            Integer num = (Integer) r0Var.getValue();
            r0Var.setValue(Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onSuccessScanner$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onSuccessScanner$1", f = "SelfEncodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSelfEncodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$onSuccessScanner$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,668:1\n1#2:669\n*E\n"})
    static final class C02571 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C02571(Continuation<? super C02571> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(SelfEncodeViewModel selfEncodeViewModel, SelfEncode selfEncode) {
            selfEncodeViewModel.selfEncodeStatesMutableLiveData.setValue(new State.Success(selfEncode));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02571(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SelfEncodeViewModel.this.scanAttemptsMutableLiveData.setValue(Boxing.boxInt(0));
            String str = SelfEncodeViewModel.this.reservationIdByFacility;
            if (str != null) {
                SelfEncodeViewModel.this.preferencesUtils.saveBannerValue(str, false);
            }
            final SelfEncodeViewModel selfEncodeViewModel = SelfEncodeViewModel.this;
            selfEncodeViewModel.checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.o0
                public final Object invoke(Object obj2) {
                    return SelfEncodeViewModel.C02571.invokeSuspend$lambda$2(selfEncodeViewModel, (SelfEncode) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onUnlinkedBand$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$onUnlinkedBand$1", f = "SelfEncodeViewModel.kt", i = {1}, l = {309, 328}, m = "invokeSuspend", n = {"magicBandInfo"}, s = {"L$0"}, v = 1)
    static final class C02581 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mediaId;
        final /* synthetic */ String $mediaProductId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02581(String str, String str2, Continuation<? super C02581> continuation) {
            super(2, continuation);
            this.$mediaId = str;
            this.$mediaProductId = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SelfEncodeViewModel selfEncodeViewModel, Result result, String str, String str2, SelfEncode selfEncode) {
            String url;
            com.disney.wdpro.commons.livedata.b bVar = selfEncodeViewModel.selfEncodeStatesMutableLiveData;
            Result.Success success = (Result.Success) result;
            BandImage image = ((MediaProductResponse) success.getData()).getImage();
            if (image == null || (url = image.getExternalUrl()) == null) {
                InterstitialImageModel magicBandDefaultImage = selfEncode.getInterstitial().getMagicBandDefaultImage();
                url = magicBandDefaultImage != null ? magicBandDefaultImage.getUrl() : null;
            }
            bVar.setValue(new State.Unlinked(selfEncode, url, selfEncodeViewModel.buildLinkUri(str, ((MediaProductResponse) success.getData()).getDisplayExternalNumber(), str2, ((MediaProductResponse) success.getData()).getCategory()), ((MediaProductResponse) success.getData()).getCategory()));
            selfEncodeViewModel.trackState(SelfEncodeStates.MB_LINKING_LANDING);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02581(this.$mediaId, this.$mediaProductId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
        
            if (r1.showErrorModel(r3, r4) == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            MagicBandInfoUseCase magicBandInfoUseCase = SelfEncodeViewModel.this.magicBandInfoUseCase;
            String str = this.$mediaId;
            if (str == null) {
                str = "";
            }
            this.label = 1;
            obj = magicBandInfoUseCase.call(str, (Continuation<? super Result<? extends MediaProductResponse>>) this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            final Result result = (Result) obj;
            if (result instanceof Result.Success) {
                final SelfEncodeViewModel selfEncodeViewModel = SelfEncodeViewModel.this;
                final String str2 = this.$mediaId;
                final String str3 = this.$mediaProductId;
                selfEncodeViewModel.checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.p0
                    public final Object invoke(Object obj2) {
                        return SelfEncodeViewModel.C02581.invokeSuspend$lambda$0(selfEncodeViewModel, result, str2, str3, (SelfEncode) obj2);
                    }
                });
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                SelfEncodeViewModel selfEncodeViewModel2 = SelfEncodeViewModel.this;
                String facilityId = selfEncodeViewModel2.getFacilityId();
                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$retrieveTrackInfo$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/self_encode_core/encode/l;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/self_encode_core/encode/l;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$retrieveTrackInfo$2", f = "SelfEncodeViewModel.kt", i = {}, l = {447}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSelfEncodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$retrieveTrackInfo$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,668:1\n230#2,5:669\n*S KotlinDebug\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$retrieveTrackInfo$2\n*L\n479#1:669,5\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super com.disney.wdpro.self_encode_core.encode.l>, Object> {
        final /* synthetic */ String $muId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$muId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new AnonymousClass2(this.$muId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objTrackAsync;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!SelfEncodeViewModel.this.checkNetworkConnection()) {
                    return null;
                }
                SelfEncodingRepository selfEncodingRepository = SelfEncodeViewModel.this.selfEncodingRepository;
                String facilityId = SelfEncodeViewModel.this.getFacilityId();
                int i2 = facilityId != null ? Integer.parseInt(facilityId) : 0;
                String reservationId = SelfEncodeViewModel.this.getReservationId();
                if (reservationId == null) {
                    reservationId = "";
                }
                String str = this.$muId;
                this.label = 1;
                objTrackAsync = selfEncodingRepository.trackAsync(i2, reservationId, str, this);
                if (objTrackAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objTrackAsync = obj;
            }
            Result result = (Result) objTrackAsync;
            if (result instanceof Result.Success) {
                TrackResponse trackResponse = (TrackResponse) ((Result.Success) result).getData();
                return SelfEncodeViewModel.this.manageRetrieveTrackInfoSuccess(this.$muId, trackResponse, new com.disney.wdpro.self_encode_core.encode.l(trackResponse.getDiversifiedKey(), trackResponse.getRfidData()));
            }
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Result.Failure failure = (Result.Failure) result;
            if (failure.getException() instanceof com.disney.wdpro.httpclient.i0) {
                Exception exception = failure.getException();
                com.disney.wdpro.httpclient.i0 i0Var = exception instanceof com.disney.wdpro.httpclient.i0 ? (com.disney.wdpro.httpclient.i0) exception : null;
                Integer numBoxInt = i0Var != null ? Boxing.boxInt(i0Var.getStatusCode()) : null;
                b80.b bVar = new b80.b(Events.INFO.getType(), (String) null, SelfEncodeViewModel.this.getErrorCodeStatusCode(numBoxInt), SelfEncodeViewModel.addLogData$default(SelfEncodeViewModel.this, new com.disney.wdpro.self_encode_core.encode.i(com.disney.wdpro.self_encode_core.encode.j.CUSTOM, com.disney.wdpro.self_encode_core.encode.h.RX, numBoxInt, (com.disney.wdpro.self_encode_core.encode.l) null, (String) null, this.$muId, (String) null, SelfEncodeViewModel.this.getErrorMessageFromStatusCode(numBoxInt), (String) null, 344, (DefaultConstructorMarker) null), null, ErrorType.TRACK, 1, null), 2, (DefaultConstructorMarker) null);
                po0.d0 d0Var = SelfEncodeViewModel.this._encodeState;
                do {
                    value = d0Var.getValue();
                } while (!d0Var.c(value, new com.disney.wdpro.self_encode_core.encode.f.a(bVar)));
            }
            return null;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super com.disney.wdpro.self_encode_core.encode.l> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$showErrorModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel", f = "SelfEncodeViewModel.kt", i = {0}, l = {120}, m = "showErrorModel", n = {"facilityId"}, s = {"L$0"}, v = 1)
    static final class C02591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02591(Continuation<? super C02591> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelfEncodeViewModel.this.showErrorModel(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$updateEncodingStatus$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$updateEncodingStatus$2", f = "SelfEncodeViewModel.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02602 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a80.b $encodingStatus;
        final /* synthetic */ String $message;
        final /* synthetic */ String $muId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02602(String str, a80.b bVar, String str2, Continuation<? super C02602> continuation) {
            super(2, continuation);
            this.$muId = str;
            this.$encodingStatus = bVar;
            this.$message = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02602(this.$muId, this.$encodingStatus, this.$message, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SelfEncodingRepository selfEncodingRepository = SelfEncodeViewModel.this.selfEncodingRepository;
                String str = this.$muId;
                a80.b bVar = this.$encodingStatus;
                String str2 = this.$message;
                this.label = 1;
                if (selfEncodingRepository.encodeStatusAsync(str, bVar, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateEligibility$1", f = "SelfEncodeViewModel.kt", i = {1, 2, 3, 3, 4, 4, 4, 5, 5, 6}, l = {156, 172, 174, 190, CheckInRepositoryImpl.CODE_UNCLAIMED_GUESTS, 211, 217}, m = "invokeSuspend", n = {"res", "res", "res", "eligibility", "res", "eligibility", "result", "res", "eligibility", "res"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0"}, v = 1)
    static final class C02611 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $reservationNumber;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02611(String str, Continuation<? super C02611> continuation) {
            super(2, continuation);
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelfEncodeViewModel.this.new C02611(this.$reservationNumber, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:17:0x0060  */
        /* JADX WARN: Code duplicated, block: B:24:0x009f  */
        /* JADX WARN: Code duplicated, block: B:32:0x00cc  */
        /* JADX WARN: Code duplicated, block: B:56:0x0154  */
        /* JADX WARN: Code duplicated, block: B:58:0x0163  */
        /* JADX WARN: Code duplicated, block: B:61:0x0172  */
        /* JADX WARN: Code duplicated, block: B:62:0x0192  */
        /* JADX WARN: Code duplicated, block: B:65:0x01ab A[PHI: r1 r2 r4 r14
  0x01ab: PHI (r1v19 com.disney.wdpro.eservices_ui.resort.utils.Result) = (r1v10 com.disney.wdpro.eservices_ui.resort.utils.Result), (r1v26 com.disney.wdpro.eservices_ui.resort.utils.Result) binds: [B:63:0x01a7, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x01ab: PHI (r2v31 com.disney.wdpro.eservices_ui.commons.utils.Result) = (r2v27 com.disney.wdpro.eservices_ui.commons.utils.Result), (r2v35 com.disney.wdpro.eservices_ui.commons.utils.Result) binds: [B:63:0x01a7, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x01ab: PHI (r4v5 com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateEligibility$1) = 
  (r4v3 com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateEligibility$1)
  (r4v6 com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateEligibility$1)
 binds: [B:63:0x01a7, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]
  0x01ab: PHI (r14v18 java.lang.Object) = (r14v14 java.lang.Object), (r14v0 java.lang.Object) binds: [B:63:0x01a7, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:67:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:68:0x01de  */
        /* JADX WARN: Code duplicated, block: B:70:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:73:0x0205  */
        /* JADX WARN: Code duplicated, block: B:75:0x020b  */
        /* JADX WARN: Code duplicated, block: B:77:0x020f  */
        /* JADX WARN: Code duplicated, block: B:80:0x0250  */
        /* JADX WARN: Code duplicated, block: B:85:0x026b  */
        /* JADX WARN: Code duplicated, block: B:87:0x026f  */
        /* JADX WARN: Code duplicated, block: B:92:0x0288  */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0201, code lost:
        
            if (r13.showErrorModel(r3, r4) == r0) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x024d, code lost:
        
            if (r13.showErrorModel(r14, r4) == r0) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x0268, code lost:
        
            if (r13.showErrorModel(r1, r4) == r0) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0282, code lost:
        
            if (r13.showErrorModel(r1, r4) == r0) goto L89;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            C02611 c02611;
            com.disney.wdpro.eservices_ui.commons.utils.Result result;
            com.disney.wdpro.eservices_ui.commons.utils.Result.Success success;
            ResortItem reservation;
            String str;
            ResortItem reservation2;
            String str2;
            ResortItem resortItem;
            com.disney.wdpro.eservices_ui.commons.utils.Result result2;
            List accommodations;
            String id;
            List listSplit$default;
            String facilityId;
            List listSplit$default2;
            Result result3;
            SelfEncode selfEncode;
            Result result4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ResortUIManager resortUIManager = SelfEncodeViewModel.this.resortUIManager;
                    String str3 = this.$reservationNumber;
                    this.label = 1;
                    c02611 = this;
                    obj = ResortUIManager.fetchReservationDetails$default(resortUIManager, str3, false, c02611, 2, null);
                    if (obj != coroutine_suspended) {
                        result = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
                        if (result instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success) {
                            success = (com.disney.wdpro.eservices_ui.commons.utils.Result.Success) result;
                            SelfEncodeViewModel.this.setResortItem(((ResortReservationModel) success.getData()).getReservation());
                            SelfEncodeViewModel selfEncodeViewModel = SelfEncodeViewModel.this;
                            reservation = ((ResortReservationModel) success.getData()).getReservation();
                            if (reservation != null || (facilityId = reservation.getFacilityId()) == null || (listSplit$default2 = StringsKt.split$default(facilityId, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
                                str = null;
                            } else {
                                str = (String) listSplit$default2.get(0);
                            }
                            selfEncodeViewModel.setFacilityId(str);
                            SelfEncodeViewModel selfEncodeViewModel2 = SelfEncodeViewModel.this;
                            reservation2 = ((ResortReservationModel) success.getData()).getReservation();
                            if (reservation2 != null || (id = reservation2.getId()) == null || (listSplit$default = StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
                                str2 = null;
                            } else {
                                str2 = (String) listSplit$default.get(0);
                            }
                            selfEncodeViewModel2.setReservationId(str2);
                            SelfEncodeViewModel selfEncodeViewModel3 = SelfEncodeViewModel.this;
                            selfEncodeViewModel3.reservationIdByFacility = selfEncodeViewModel3.getReservationId();
                            resortItem = SelfEncodeViewModel.this.getResortItem();
                            if (resortItem != null && (accommodations = resortItem.getAccommodations()) != null) {
                                SelfEncodeViewModel selfEncodeViewModel4 = SelfEncodeViewModel.this;
                                selfEncodeViewModel4.reservationGuestIds = AccessManager.getReservationGuest$default(selfEncodeViewModel4.accessManager, accommodations, (String) null, 2, (Object) null);
                            }
                            if (((ResortReservationModel) success.getData()).isResortIsDisneyOwned() || !SelfEncodeViewModel.this.accessManager.currentUserHasMagicBandAccess(((ResortReservationModel) success.getData()).getReservation())) {
                                SelfEncodeViewModel selfEncodeViewModel5 = SelfEncodeViewModel.this;
                                String facilityId2 = selfEncodeViewModel5.getFacilityId();
                                c02611.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                c02611.label = 2;
                            } else {
                                SelfEncodingRepository selfEncodingRepository = SelfEncodeViewModel.this.selfEncodingRepository;
                                String reservationId = SelfEncodeViewModel.this.getReservationId();
                                if (reservationId == null) {
                                    reservationId = "";
                                }
                                String facilityId3 = SelfEncodeViewModel.this.getFacilityId();
                                String str4 = facilityId3 != null ? facilityId3 : "";
                                ResortItem reservation3 = ((ResortReservationModel) success.getData()).getReservation();
                                c02611.L$0 = result;
                                c02611.label = 3;
                                Object objEncodeEligibilityAsync = selfEncodingRepository.encodeEligibilityAsync(reservationId, str4, reservation3, c02611);
                                if (objEncodeEligibilityAsync != coroutine_suspended) {
                                    result2 = result;
                                    obj = objEncodeEligibilityAsync;
                                    result3 = (Result) obj;
                                    if (result3 instanceof Result.Success) {
                                        if (((ResortReservationModel) ((com.disney.wdpro.eservices_ui.commons.utils.Result.Success) result2).getData()).getReservation() != null) {
                                            SelfEncodeViewModel.this.trackState(SelfEncodeStates.SCREEN_LANDING);
                                        }
                                        selfEncode = SelfEncodeViewModel.this.selfEncodeModel;
                                        if (selfEncode != null) {
                                            SelfEncodingRepository selfEncodingRepository2 = SelfEncodeViewModel.this.selfEncodingRepository;
                                            c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                            c02611.L$1 = result3;
                                            c02611.label = 4;
                                            obj = selfEncodingRepository2.getSelfEncodeModel(c02611);
                                            if (obj != coroutine_suspended) {
                                                result4 = (Result) obj;
                                                if (!(result4 instanceof Result.Success)) {
                                                    SelfEncodeViewModel selfEncodeViewModel6 = SelfEncodeViewModel.this;
                                                    Object data = ((Result.Success) result4).getData();
                                                    SelfEncodeViewModel selfEncodeViewModel7 = SelfEncodeViewModel.this;
                                                    SelfEncode selfEncode2 = (SelfEncode) data;
                                                    selfEncodeViewModel7.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode2, selfEncodeViewModel7.getFacilityId(), ((SelfEncodeEligibleResponse) ((Result.Success) result3).getData()).getSelfEncodeEligible()));
                                                    selfEncodeViewModel6.selfEncodeModel = selfEncode2;
                                                } else {
                                                    if (!(result4 instanceof Result.Failure)) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    SelfEncodeViewModel selfEncodeViewModel8 = SelfEncodeViewModel.this;
                                                    String facilityId4 = selfEncodeViewModel8.getFacilityId();
                                                    c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                                    c02611.L$1 = SpillingKt.nullOutSpilledVariable(result3);
                                                    c02611.L$2 = SpillingKt.nullOutSpilledVariable(result4);
                                                    c02611.label = 5;
                                                }
                                            }
                                            break;
                                        } else {
                                            SelfEncodeViewModel selfEncodeViewModel9 = SelfEncodeViewModel.this;
                                            selfEncodeViewModel9.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode, selfEncodeViewModel9.getFacilityId(), ((SelfEncodeEligibleResponse) ((Result.Success) result3).getData()).getSelfEncodeEligible()));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    if (result3 instanceof Result.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(SelfEncodeViewModel.this.selfEncodeAnalyticsUtils, SelfEncodeViewModel.this.getFacilityId(), SelfEncodeViewModel.this.getReservationId(), null, ((Result.Failure) result3).getException().getMessage(), EligibilityTrack.SERVICE_ERROR, 4, null);
                                    SelfEncodeViewModel selfEncodeViewModel10 = SelfEncodeViewModel.this;
                                    String facilityId5 = selfEncodeViewModel10.getFacilityId();
                                    c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                    c02611.L$1 = SpillingKt.nullOutSpilledVariable(result3);
                                    c02611.label = 6;
                                }
                            }
                        } else {
                            if (result instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Failure) {
                                throw new NoWhenBranchMatchedException();
                            }
                            SelfEncodeViewModel selfEncodeViewModel11 = SelfEncodeViewModel.this;
                            String facilityId6 = selfEncodeViewModel11.getFacilityId();
                            c02611.L$0 = SpillingKt.nullOutSpilledVariable(result);
                            c02611.label = 7;
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    c02611 = this;
                    result = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
                    if (result instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success) {
                        success = (com.disney.wdpro.eservices_ui.commons.utils.Result.Success) result;
                        SelfEncodeViewModel.this.setResortItem(((ResortReservationModel) success.getData()).getReservation());
                        SelfEncodeViewModel selfEncodeViewModel12 = SelfEncodeViewModel.this;
                        reservation = ((ResortReservationModel) success.getData()).getReservation();
                        if (reservation != null) {
                            str = null;
                        } else {
                            str = null;
                        }
                        selfEncodeViewModel12.setFacilityId(str);
                        SelfEncodeViewModel selfEncodeViewModel13 = SelfEncodeViewModel.this;
                        reservation2 = ((ResortReservationModel) success.getData()).getReservation();
                        if (reservation2 != null) {
                            str2 = null;
                        } else {
                            str2 = null;
                        }
                        selfEncodeViewModel13.setReservationId(str2);
                        SelfEncodeViewModel selfEncodeViewModel14 = SelfEncodeViewModel.this;
                        selfEncodeViewModel14.reservationIdByFacility = selfEncodeViewModel14.getReservationId();
                        resortItem = SelfEncodeViewModel.this.getResortItem();
                        if (resortItem != null) {
                            SelfEncodeViewModel selfEncodeViewModel15 = SelfEncodeViewModel.this;
                            selfEncodeViewModel15.reservationGuestIds = AccessManager.getReservationGuest$default(selfEncodeViewModel15.accessManager, accommodations, (String) null, 2, (Object) null);
                        }
                        if (((ResortReservationModel) success.getData()).isResortIsDisneyOwned()) {
                        }
                        SelfEncodeViewModel selfEncodeViewModel16 = SelfEncodeViewModel.this;
                        String facilityId7 = selfEncodeViewModel16.getFacilityId();
                        c02611.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        c02611.label = 2;
                    } else {
                        if (result instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Failure) {
                            throw new NoWhenBranchMatchedException();
                        }
                        SelfEncodeViewModel selfEncodeViewModel17 = SelfEncodeViewModel.this;
                        String facilityId8 = selfEncodeViewModel17.getFacilityId();
                        c02611.L$0 = SpillingKt.nullOutSpilledVariable(result);
                        c02611.label = 7;
                    }
                    break;
                case 2:
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 3:
                    com.disney.wdpro.eservices_ui.commons.utils.Result result5 = (com.disney.wdpro.eservices_ui.commons.utils.Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c02611 = this;
                    result2 = result5;
                    result3 = (Result) obj;
                    if (result3 instanceof Result.Success) {
                        if (((ResortReservationModel) ((com.disney.wdpro.eservices_ui.commons.utils.Result.Success) result2).getData()).getReservation() != null) {
                            SelfEncodeViewModel.this.trackState(SelfEncodeStates.SCREEN_LANDING);
                        }
                        selfEncode = SelfEncodeViewModel.this.selfEncodeModel;
                        if (selfEncode != null) {
                            SelfEncodingRepository selfEncodingRepository3 = SelfEncodeViewModel.this.selfEncodingRepository;
                            c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                            c02611.L$1 = result3;
                            c02611.label = 4;
                            obj = selfEncodingRepository3.getSelfEncodeModel(c02611);
                            if (obj != coroutine_suspended) {
                                result4 = (Result) obj;
                                if (!(result4 instanceof Result.Success)) {
                                    SelfEncodeViewModel selfEncodeViewModel18 = SelfEncodeViewModel.this;
                                    Object data2 = ((Result.Success) result4).getData();
                                    SelfEncodeViewModel selfEncodeViewModel19 = SelfEncodeViewModel.this;
                                    SelfEncode selfEncode3 = (SelfEncode) data2;
                                    selfEncodeViewModel19.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode3, selfEncodeViewModel19.getFacilityId(), ((SelfEncodeEligibleResponse) ((Result.Success) result3).getData()).getSelfEncodeEligible()));
                                    selfEncodeViewModel18.selfEncodeModel = selfEncode3;
                                } else {
                                    if (!(result4 instanceof Result.Failure)) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    SelfEncodeViewModel selfEncodeViewModel20 = SelfEncodeViewModel.this;
                                    String facilityId9 = selfEncodeViewModel20.getFacilityId();
                                    c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                    c02611.L$1 = SpillingKt.nullOutSpilledVariable(result3);
                                    c02611.L$2 = SpillingKt.nullOutSpilledVariable(result4);
                                    c02611.label = 5;
                                }
                                break;
                            }
                            return coroutine_suspended;
                        }
                        SelfEncodeViewModel selfEncodeViewModel21 = SelfEncodeViewModel.this;
                        selfEncodeViewModel21.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode, selfEncodeViewModel21.getFacilityId(), ((SelfEncodeEligibleResponse) ((Result.Success) result3).getData()).getSelfEncodeEligible()));
                        return Unit.INSTANCE;
                    }
                    if (result3 instanceof Result.Failure) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(SelfEncodeViewModel.this.selfEncodeAnalyticsUtils, SelfEncodeViewModel.this.getFacilityId(), SelfEncodeViewModel.this.getReservationId(), null, ((Result.Failure) result3).getException().getMessage(), EligibilityTrack.SERVICE_ERROR, 4, null);
                    SelfEncodeViewModel selfEncodeViewModel110 = SelfEncodeViewModel.this;
                    String facilityId10 = selfEncodeViewModel110.getFacilityId();
                    c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                    c02611.L$1 = SpillingKt.nullOutSpilledVariable(result3);
                    c02611.label = 6;
                    break;
                    break;
                case 4:
                    result3 = (Result) this.L$1;
                    result2 = (com.disney.wdpro.eservices_ui.commons.utils.Result) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    c02611 = this;
                    result4 = (Result) obj;
                    if (!(result4 instanceof Result.Success)) {
                        if (!(result4 instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        SelfEncodeViewModel selfEncodeViewModel22 = SelfEncodeViewModel.this;
                        String facilityId11 = selfEncodeViewModel22.getFacilityId();
                        c02611.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        c02611.L$1 = SpillingKt.nullOutSpilledVariable(result3);
                        c02611.L$2 = SpillingKt.nullOutSpilledVariable(result4);
                        c02611.label = 5;
                        break;
                    } else {
                        SelfEncodeViewModel selfEncodeViewModel111 = SelfEncodeViewModel.this;
                        Object data3 = ((Result.Success) result4).getData();
                        SelfEncodeViewModel selfEncodeViewModel112 = SelfEncodeViewModel.this;
                        SelfEncode selfEncode4 = (SelfEncode) data3;
                        selfEncodeViewModel112.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode4, selfEncodeViewModel112.getFacilityId(), ((SelfEncodeEligibleResponse) ((Result.Success) result3).getData()).getSelfEncodeEligible()));
                        selfEncodeViewModel111.selfEncodeModel = selfEncode4;
                    }
                    return Unit.INSTANCE;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateReservationList$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel$validateReservationList$1", f = "SelfEncodeViewModel.kt", i = {1}, l = {134, 146}, m = "invokeSuspend", n = {"res"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSelfEncodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$validateReservationList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,668:1\n774#2:669\n865#2,2:670\n*S KotlinDebug\n*F\n+ 1 SelfEncodeViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/self_encode/presentation/detail/SelfEncodeViewModel$validateReservationList$1\n*L\n136#1:669\n136#1:670,2\n*E\n"})
    static final class C02621 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $comesFromDeepLink;
        final /* synthetic */ String $reservationNumber;
        Object L$0;
        int label;
        final /* synthetic */ SelfEncodeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02621(boolean z, SelfEncodeViewModel selfEncodeViewModel, String str, Continuation<? super C02621> continuation) {
            super(2, continuation);
            this.$comesFromDeepLink = z;
            this.this$0 = selfEncodeViewModel;
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02621(this.$comesFromDeepLink, this.this$0, this.$reservationNumber, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b6, code lost:
        
            if (r1.showErrorModel(r3, r4) == r0) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$comesFromDeepLink) {
                this.this$0.resortUIManager.invalidateCache();
            }
            ResortUIManager resortUIManager = this.this$0.resortUIManager;
            this.label = 1;
            obj = resortUIManager.fetchAllReservations(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            com.disney.wdpro.eservices_ui.commons.utils.Result.Success success = (com.disney.wdpro.eservices_ui.commons.utils.Result) obj;
            if (success instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Success) {
                Iterable iterable = (Iterable) success.getData();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    List accommodations = ((ResortItem) obj2).getAccommodations();
                    Intrinsics.checkNotNullExpressionValue(accommodations, "getAccommodations(...)");
                    if (!Intrinsics.areEqual(((Accommodation) CollectionsKt.first(accommodations)).getStatus(), SelfEncodeViewModel.ACCOMMODATION_PAST_VISIT)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.this$0.selfEncodeStatesMutableLiveData.setValue(State.NavigateToUri.INSTANCE);
                } else {
                    this.this$0.validateEligibility(this.$reservationNumber);
                }
            } else {
                if (!(success instanceof com.disney.wdpro.eservices_ui.commons.utils.Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                SelfEncodeViewModel selfEncodeViewModel = this.this$0;
                String facilityId = selfEncodeViewModel.getFacilityId();
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public SelfEncodeViewModel(@NotNull w70.a aVar, @NotNull SelfEncodingRepository selfEncodingRepository, @NotNull MagicBandInfoUseCase magicBandInfoUseCase, @NotNull com.disney.wdpro.commons.monitor.v vVar, @NotNull ResortUIManager resortUIManager, @NotNull SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, @NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull AccessManager accessManager, @NotNull SelfEncodeNewRelicUtils selfEncodeNewRelicUtils) {
        Intrinsics.checkNotNullParameter(aVar, "nfcEncoder");
        Intrinsics.checkNotNullParameter(selfEncodingRepository, "selfEncodingRepository");
        Intrinsics.checkNotNullParameter(magicBandInfoUseCase, "magicBandInfoUseCase");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(resortUIManager, "resortUIManager");
        Intrinsics.checkNotNullParameter(selfEncodeAnalyticsUtils, "selfEncodeAnalyticsUtils");
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(selfEncodeNewRelicUtils, "selfEncodeNewRelicUtils");
        this.nfcEncoder = aVar;
        this.selfEncodingRepository = selfEncodingRepository;
        this.magicBandInfoUseCase = magicBandInfoUseCase;
        this.reachabilityMonitor = vVar;
        this.resortUIManager = resortUIManager;
        this.selfEncodeAnalyticsUtils = selfEncodeAnalyticsUtils;
        this.preferencesUtils = commonPreferencesUtils;
        this.accessManager = accessManager;
        this.selfEncodeNewRelicUtils = selfEncodeNewRelicUtils;
        this.selfEncodeEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.selfEncodeStatesMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        r0<Integer> r0Var = new r0<>();
        r0Var.setValue(0);
        this.scanAttemptsMutableLiveData = r0Var;
        this._encodeState = s0.a(com.disney.wdpro.self_encode_core.encode.f.b.INSTANCE);
        this.reservationGuestIds = "";
        aVar.e(this);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final HashMap<String, Object> addLogData(com.disney.wdpro.self_encode_core.encode.i iVar, EncodeStatus encodeStatus, ErrorType errorType) {
        HashMap<String, Object> mapD = com.disney.wdpro.self_encode_core.encode.i.d(iVar, (String) null, 1, (Object) null);
        if (encodeStatus != null) {
            mapD.put(ENCODE_STATUS, encodeStatus.getType());
        }
        if (errorType != null) {
            mapD.put("errorType", errorType.getType());
        }
        mapD.put("facilityId", this.facilityId);
        mapD.put("reservationId", this.reservationId);
        return mapD;
    }

    static /* synthetic */ HashMap addLogData$default(SelfEncodeViewModel selfEncodeViewModel, com.disney.wdpro.self_encode_core.encode.i iVar, EncodeStatus encodeStatus, ErrorType errorType, int i, Object obj) {
        if ((i & 1) != 0) {
            encodeStatus = null;
        }
        if ((i & 2) != 0) {
            errorType = null;
        }
        return selfEncodeViewModel.addLogData(iVar, encodeStatus, errorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildLinkUri(String mediaVisualId, String displayVisualId, String mediaProductId, String productCategory) {
        String string = new Uri.Builder().appendEncodedPath(LINK_MB_PATH).appendQueryParameter("visualId", mediaVisualId).appendQueryParameter("displayVisualId", displayVisualId).appendQueryParameter("productId", mediaProductId).appendQueryParameter("productCategory", productCategory).appendQueryParameter("guestIds", this.reservationGuestIds).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkModel(Function1<? super SelfEncode, Unit> onSuccess) {
        SelfEncode selfEncode = this.selfEncodeModel;
        if (selfEncode != null) {
            Intrinsics.checkNotNull(selfEncode);
            onSuccess.invoke(selfEncode);
        } else {
            SelfEncode selfEncode2 = null;
            int i = 1;
            this.selfEncodeStatesMutableLiveData.setValue(new State.Error(selfEncode2, i, i, selfEncode2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit checkNetworkConnection$lambda$0$0(SelfEncodeViewModel selfEncodeViewModel, SelfEncode selfEncode) {
        Intrinsics.checkNotNullParameter(selfEncode, "it");
        selfEncodeViewModel.selfEncodeStatesMutableLiveData.setValue(new State.Error(selfEncode, 0));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b80.a getErrorCodeStatusCode(Integer statusCode) {
        return ((statusCode != null && statusCode.intValue() == 429) || (statusCode != null && statusCode.intValue() == 400)) ? b80.a.MEDIA_CONNECTION : b80.a.SERVER_ERROR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getErrorMessageFromStatusCode(Integer statusCode) {
        if (statusCode != null && statusCode.intValue() == 429) {
            return TO_MANY_REQUEST_MESSAGE;
        }
        return (statusCode != null && statusCode.intValue() == 400) ? TO_MANY_REQUEST_MESSAGE : ENCODE_PROCESS_FAILURE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    public final com.disney.wdpro.self_encode_core.encode.l manageRetrieveTrackInfoSuccess(String muId, TrackResponse trackResponse, com.disney.wdpro.self_encode_core.encode.l trackInfo) {
        String value;
        List<MediaIdentifier> mediaIdentifiers;
        MediaIdentifier mediaIdentifier;
        if (trackResponse.isAssociated()) {
            if (trackResponse.isValidResponse()) {
                return trackInfo;
            }
            EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
            if (Intrinsics.areEqual(encodingDetails != null ? encodingDetails.getEncodingStatus() : null, STATUS_ENCODED)) {
                manageTrackResponseStatusEncoded(muId, trackInfo, trackResponse);
            } else {
                manageTrackResponseStatusNotEncoded(muId, trackInfo, trackResponse);
            }
            return null;
        }
        MediaDetails mediaDetails = trackResponse.getMediaDetails();
        if (mediaDetails == null || (mediaIdentifiers = mediaDetails.getMediaIdentifiers()) == null) {
            value = null;
        } else {
            Iterator<T> it = mediaIdentifiers.iterator();
            do {
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                mediaIdentifier = (MediaIdentifier) it.next();
            } while (!Intrinsics.areEqual(mediaIdentifier.getType(), TrackRequestKt.VISUAL_ID));
            if (mediaIdentifier != null) {
                value = mediaIdentifier.getValue();
            } else {
                value = null;
            }
        }
        MediaDetails mediaDetails2 = trackResponse.getMediaDetails();
        onUnlinkedBand(value, mediaDetails2 != null ? mediaDetails2.getMediaProductId() : null);
        return null;
    }

    private final void manageTrackResponseStatusEncoded(String muId, com.disney.wdpro.self_encode_core.encode.l trackInfo, TrackResponse trackResponse) {
        String encodingMessage;
        Object value;
        com.disney.wdpro.self_encode_core.encode.j jVar = com.disney.wdpro.self_encode_core.encode.j.CUSTOM;
        com.disney.wdpro.self_encode_core.encode.h hVar = com.disney.wdpro.self_encode_core.encode.h.RX;
        EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
        if (encodingDetails == null || (encodingMessage = encodingDetails.getEncodingMessage()) == null) {
            encodingMessage = ENCODE_PROCESS_FAILURE;
        }
        trackNewRelicError(new b80.b(Events.ENCODE_STATUS.getType(), (String) null, (b80.a) null, addLogData$default(this, new com.disney.wdpro.self_encode_core.encode.i(jVar, hVar, (Integer) null, trackInfo, (String) null, muId, (String) null, encodingMessage, (String) null, 340, (DefaultConstructorMarker) null), EncodeStatus.ALREADY_ENCODED, null, 2, null), 6, (DefaultConstructorMarker) null));
        po0.d0<com.disney.wdpro.self_encode_core.encode.f> d0Var = this._encodeState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, com.disney.wdpro.self_encode_core.encode.f.c.INSTANCE));
    }

    private final void manageTrackResponseStatusNotEncoded(String muId, com.disney.wdpro.self_encode_core.encode.l trackInfo, TrackResponse trackResponse) {
        Object value;
        String encodingMessage;
        String encodingMessage2;
        com.disney.wdpro.self_encode_core.encode.j jVar = com.disney.wdpro.self_encode_core.encode.j.CUSTOM;
        com.disney.wdpro.self_encode_core.encode.h hVar = com.disney.wdpro.self_encode_core.encode.h.RX;
        EncodingDetails encodingDetails = trackResponse.getEncodingDetails();
        String str = ENCODE_PROCESS_FAILURE;
        com.disney.wdpro.self_encode_core.encode.i iVar = new com.disney.wdpro.self_encode_core.encode.i(jVar, hVar, (Integer) null, trackInfo, (String) null, muId, (String) null, (encodingDetails == null || (encodingMessage2 = encodingDetails.getEncodingMessage()) == null) ? ENCODE_PROCESS_FAILURE : encodingMessage2, (String) null, 340, (DefaultConstructorMarker) null);
        String type = Events.ENCODE_STATUS.getType();
        EncodingDetails encodingDetails2 = trackResponse.getEncodingDetails();
        if (encodingDetails2 != null && (encodingMessage = encodingDetails2.getEncodingMessage()) != null) {
            str = encodingMessage;
        }
        b80.b bVar = new b80.b(type, str, trackResponse.isAssociated() ? b80.a.SERVER_ERROR : b80.a.MEDIA_CONNECTION, addLogData$default(this, iVar, EncodeStatus.NOT_ASSOCIATED, null, 2, null));
        po0.d0<com.disney.wdpro.self_encode_core.encode.f> d0Var = this._encodeState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.c(value, new com.disney.wdpro.self_encode_core.encode.f.a(bVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onDismissBandFlow$lambda$0(SelfEncodeViewModel selfEncodeViewModel, String str, SelfEncode selfEncode) {
        Intrinsics.checkNotNullParameter(selfEncode, "it");
        selfEncodeViewModel.selfEncodeStatesMutableLiveData.setValue(new State.DismissLinked(str, selfEncode));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorScanner$lambda$1(SelfEncodeViewModel selfEncodeViewModel, SelfEncode selfEncode) {
        Intrinsics.checkNotNullParameter(selfEncode, "it");
        selfEncodeViewModel.selfEncodeStatesMutableLiveData.setValue(new State.Error(selfEncode, 4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onErrorScanner$lambda$2(SelfEncodeViewModel selfEncodeViewModel, com.disney.wdpro.self_encode_core.encode.f.a aVar, SelfEncode selfEncode) {
        int i;
        Intrinsics.checkNotNullParameter(selfEncode, "it");
        com.disney.wdpro.commons.livedata.b<State> bVar = selfEncodeViewModel.selfEncodeStatesMutableLiveData;
        int i2 = WhenMappings.$EnumSwitchMapping$0[aVar.a().a().ordinal()];
        if (i2 != 1) {
            i = 2;
            if (i2 == 2) {
                i = 4;
            }
        } else {
            i = 3;
        }
        bVar.setValue(new State.Error(selfEncode, i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onOpenScanner$lambda$0$0(com.disney.wdpro.commons.livedata.b bVar, SelfEncode selfEncode) {
        Intrinsics.checkNotNullParameter(selfEncode, "it");
        bVar.setValue(new Event.OnOpenScanner(selfEncode));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object showErrorModel(String str, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02591 c02591;
        if (continuation instanceof C02591) {
            c02591 = (C02591) continuation;
            int i = c02591.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02591.label = i - Integer.MIN_VALUE;
            } else {
                c02591 = new C02591(continuation);
            }
        } else {
            c02591 = new C02591(continuation);
        }
        Object selfEncodeModel = c02591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02591.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(selfEncodeModel);
            SelfEncode selfEncode = this.selfEncodeModel;
            if (selfEncode != null) {
                this.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode, str, false));
            } else {
                SelfEncodingRepository selfEncodingRepository = this.selfEncodingRepository;
                c02591.L$0 = str;
                c02591.label = 1;
                selfEncodeModel = selfEncodingRepository.getSelfEncodeModel(c02591);
                if (selfEncodeModel == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = (String) c02591.L$0;
        ResultKt.throwOnFailure(selfEncodeModel);
        Result result = (Result) selfEncodeModel;
        if (result instanceof Result.Success) {
            SelfEncode selfEncode2 = (SelfEncode) ((Result.Success) result).getData();
            this.selfEncodeStatesMutableLiveData.setValue(new State.Loaded(selfEncode2, str, false));
            this.selfEncodeModel = selfEncode2;
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            SelfEncode selfEncode3 = null;
            this.selfEncodeStatesMutableLiveData.setValue(new State.Error(selfEncode3, i3, i3, selfEncode3));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void trackAlertAction$default(SelfEncodeViewModel selfEncodeViewModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        selfEncodeViewModel.trackAlertAction(str, str2);
    }

    public final boolean checkNetworkConnection() {
        boolean zB = this.reachabilityMonitor.r().b();
        if (!zB) {
            checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.j0
                public final Object invoke(Object obj) {
                    return SelfEncodeViewModel.checkNetworkConnection$lambda$0$0(this.a, (SelfEncode) obj);
                }
            });
        }
        return zB;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.self_encode_core.encode.f> getEncodeStateLiveData() {
        return androidx.lifecycle.q.c(po0.k.S(new po0.i[]{this._encodeState, this.nfcEncoder.c()}), (CoroutineContext) null, 0L, 3, (Object) null);
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getReservationId() {
        return this.reservationId;
    }

    @Nullable
    public final ResortItem getResortItem() {
        return this.resortItem;
    }

    @NotNull
    public final androidx.lifecycle.m0<Event> getSelfEncodeEventsLiveData() {
        return this.selfEncodeEventsMutableLiveData;
    }

    @NotNull
    public final androidx.lifecycle.m0<State> getSelfEncodeStatesLiveData() {
        return this.selfEncodeStatesMutableLiveData;
    }

    public final boolean maxScanAttempts() {
        r0<Integer> r0Var = this.scanAttemptsMutableLiveData;
        Integer num = (Integer) r0Var.getValue();
        boolean z = (num != null ? num.intValue() : 0) > 5;
        if (z) {
            r0Var.setValue(0);
        }
        return z;
    }

    public final void onClose(@NotNull ButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        com.disney.wdpro.commons.livedata.b<Event> bVar = this.selfEncodeEventsMutableLiveData;
        SelfEncodeAnalyticsUtils.trackSelfEncodeButtonAction$default(this.selfEncodeAnalyticsUtils, this.resortItem, action, null, 4, null);
        bVar.setValue(Event.OnClose.INSTANCE);
    }

    public final void onDisabledScanner(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.nfcEncoder.b(activity);
    }

    public final void onDismissBandFlow(@NotNull final String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.selfEncodeNewRelicUtils.trackLinkBandError(this.accessManager, this, errorMsg);
        checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.l0
            public final Object invoke(Object obj) {
                return SelfEncodeViewModel.onDismissBandFlow$lambda$0(this.a, errorMsg, (SelfEncode) obj);
            }
        });
    }

    public final void onErrorScanner(@NotNull final com.disney.wdpro.self_encode_core.encode.f.a encodeState) {
        Intrinsics.checkNotNullParameter(encodeState, "encodeState");
        HashMap mapB = encodeState.a().b();
        Object obj = mapB != null ? mapB.get(ERROR_CODE_KEY) : null;
        String str = obj instanceof String ? (String) obj : null;
        if (!Intrinsics.areEqual(encodeState.a().c(), Events.INFO.getType()) || !Intrinsics.areEqual(str, BAD_REQUEST_CODE)) {
            checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.n0
                public final Object invoke(Object obj2) {
                    return SelfEncodeViewModel.onErrorScanner$lambda$2(this.a, encodeState, (SelfEncode) obj2);
                }
            });
        } else {
            this.scanAttemptsMutableLiveData.setValue(6);
            checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.m0
                public final Object invoke(Object obj2) {
                    return SelfEncodeViewModel.onErrorScanner$lambda$1(this.a, (SelfEncode) obj2);
                }
            });
        }
    }

    public final void onLinkedBand(@Nullable String avatarId, @Nullable String guestName) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02541(avatarId, guestName, null), 3, (Object) null);
        this.selfEncodeNewRelicUtils.trackLinkBandSuccess(this.accessManager, this, avatarId, guestName);
    }

    public final void onLoad() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02551(null), 3, (Object) null);
    }

    public final void onOpenScanner() {
        final com.disney.wdpro.commons.livedata.b<Event> bVar = this.selfEncodeEventsMutableLiveData;
        if (checkNetworkConnection()) {
            trackButtonAction(ButtonAction.OPEN_SCANNER);
            checkModel(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.k0
                public final Object invoke(Object obj) {
                    return SelfEncodeViewModel.onOpenScanner$lambda$0$0(bVar, (SelfEncode) obj);
                }
            });
        }
    }

    public final void onPause() {
        this.reachabilityMonitor.A();
    }

    public final void onPhoneNumberClicked(@NotNull String phoneNumber, boolean hasTelephony, boolean onError) {
        Intrinsics.checkNotNullParameter(phoneNumber, CallDialogFragment.PHONE_NUMBER_ARGS);
        trackButtonAction(onError ? ButtonAction.CALL_ROOM_ENTRY_ALERT : ButtonAction.CALL_ROOM_ENTRY);
        this.selfEncodeEventsMutableLiveData.setValue(new Event.OnPhoneNumberClicked(hasTelephony, phoneNumber));
    }

    public final void onResume() {
        this.reachabilityMonitor.z();
        checkNetworkConnection();
    }

    public final void onStarScanner(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02561(null), 3, (Object) null);
        com.disney.wdpro.commons.livedata.b<Event> bVar = this.selfEncodeEventsMutableLiveData;
        this.nfcEncoder.f(activity);
        checkNetworkConnection();
        bVar.postValue(Event.OnStartScanner.INSTANCE);
    }

    public final void onSuccessScanner() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02571(null), 3, (Object) null);
    }

    public final void onUnlinkedBand(@Nullable String mediaId, @Nullable String mediaProductId) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02581(mediaId, mediaProductId, null), 3, (Object) null);
    }

    @Nullable
    public Object retrieveTrackInfo(@NotNull String str, @NotNull Continuation<? super com.disney.wdpro.self_encode_core.encode.l> continuation) {
        return kotlinx.coroutines.i.b(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(str, null), 3, (Object) null).await(continuation);
    }

    public final void setFacilityId(@Nullable String str) {
        this.facilityId = str;
    }

    public final void setReservationId(@Nullable String str) {
        this.reservationId = str;
    }

    public final void setResortItem(@Nullable ResortItem resortItem) {
        this.resortItem = resortItem;
    }

    public final void setSelfEncodeModel$resort_ui_keyRelease(@Nullable SelfEncode model) {
        this.selfEncodeModel = model;
    }

    public final void trackAlertAction(@Nullable String title, @Nullable String message) {
        this.selfEncodeAnalyticsUtils.trackAlertAction(this.resortItem, title, message);
    }

    public final void trackButtonAction(@NotNull ButtonAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        SelfEncodeAnalyticsUtils.trackSelfEncodeButtonAction$default(this.selfEncodeAnalyticsUtils, this.resortItem, action, null, 4, null);
    }

    public final void trackNewRelicError(@NotNull b80.b errorModel) {
        Intrinsics.checkNotNullParameter(errorModel, "errorModel");
        SelfEncodeNewRelicUtils selfEncodeNewRelicUtils = this.selfEncodeNewRelicUtils;
        String strC = errorModel.c();
        if (strC == null) {
            strC = "";
        }
        HashMap<String, Object> mapB = errorModel.b();
        if (mapB == null) {
            mapB = new HashMap<>();
        }
        selfEncodeNewRelicUtils.logSelfEncodeError(strC, mapB);
    }

    public final void trackState(@NotNull SelfEncodeStates state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.selfEncodeAnalyticsUtils.trackState(this.resortItem, state);
    }

    @Nullable
    public Object updateEncodingStatus(@NotNull String str, @NotNull a80.b bVar, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02602(str, bVar, str2, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final void validateEligibility(@Nullable String reservationNumber) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02611(reservationNumber, null), 3, (Object) null);
    }

    public final void validateReservationList(@Nullable String reservationNumber, boolean comesFromDeepLink) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02621(comesFromDeepLink, this, reservationNumber, null), 3, (Object) null);
    }
}
