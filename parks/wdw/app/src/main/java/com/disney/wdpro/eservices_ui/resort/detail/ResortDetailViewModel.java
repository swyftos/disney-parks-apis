package com.disney.wdpro.eservices_ui.resort.detail;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.recyclerview.widget.RecyclerView;
import com.coroutines.MMEConstants;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.PushReservationInfo;
import com.disney.wdpro.eservices_ui.commons.dto.RoomDetails;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.DismissFragmentListener;
import com.disney.wdpro.eservices_ui.commons.utils.CommonNewRelicUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.commons.utils.FacilityUtilsKt;
import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.dine_plans.utils.DiningPlanNewRelicUtils;
import com.disney.wdpro.eservices_ui.folio.utils.FolioNewRelicUtils;
import com.disney.wdpro.eservices_ui.key.dto.status.Detail;
import com.disney.wdpro.eservices_ui.key.dto.status.DeviceIdentifier;
import com.disney.wdpro.eservices_ui.key.dto.status.FirstTapInfo;
import com.disney.wdpro.eservices_ui.key.manager.ResortKeyManager;
import com.disney.wdpro.eservices_ui.key.utils.PreferencesUtils;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.eservices_ui.resort.config.ResortReservationTabs;
import com.disney.wdpro.eservices_ui.resort.domain.GetCountdownModel;
import com.disney.wdpro.eservices_ui.resort.domain.GetResortAvailableTabs;
import com.disney.wdpro.eservices_ui.resort.dto.DTRDetails;
import com.disney.wdpro.eservices_ui.resort.dto.FacilityDetails;
import com.disney.wdpro.eservices_ui.resort.mvp.model.CountdownModel;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities.SelfEncodeEligibleResponse;
import com.disney.wdpro.eservices_ui.resort.self_encode.domain.repositories.SelfEncodingRepository;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.EligibilityError;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.EligibilityTrack;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodeAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.ctas.FindResortOnMapCTA;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.eservices_ui.resort.utils.CountdownAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.DatesUtilsKt;
import com.disney.wdpro.eservices_ui.resort.utils.ResortAnalyticsUtils;
import com.disney.wdpro.eservices_ui.resort.utils.ResortUIManager;
import com.disney.wdpro.eservices_ui.resort.utils.TransformationUtilsKt;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.p;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 ó\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u000eô\u0001õ\u0001ö\u0001÷\u0001ø\u0001ù\u0001ó\u0001B\u0091\u0001\b\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u00020,H\u0002¢\u0006\u0004\b3\u00101J \u00107\u001a\u00020,2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204H\u0082@¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u0002042\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J\u001b\u0010?\u001a\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020A2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020AH\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020,H\u0002¢\u0006\u0004\bF\u00101J\u0019\u0010I\u001a\u00020A2\b\u0010H\u001a\u0004\u0018\u00010GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020,H\u0002¢\u0006\u0004\bK\u00101J\u000f\u0010L\u001a\u00020,H\u0002¢\u0006\u0004\bL\u00101J\u0017\u0010O\u001a\u00020,2\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bO\u0010PJ#\u0010S\u001a\u00020,2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bV\u0010WJ7\u0010[\u001a\u00020,2\u0006\u0010X\u001a\u0002042\u0006\u0010Y\u001a\u0002042\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010;2\n\b\u0002\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020,H\u0002¢\u0006\u0004\b]\u00101J\u000f\u0010^\u001a\u00020,H\u0002¢\u0006\u0004\b^\u00101J\u000f\u0010_\u001a\u00020AH\u0002¢\u0006\u0004\b_\u0010EJ\u000f\u0010`\u001a\u00020,H\u0002¢\u0006\u0004\b`\u00101J\u0019\u0010c\u001a\u00020,2\b\u0010b\u001a\u0004\u0018\u00010aH\u0007¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020,2\b\u0010<\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0004\be\u0010fJ\u0017\u0010i\u001a\u00020,2\u0006\u0010h\u001a\u00020gH\u0007¢\u0006\u0004\bi\u0010jJ\u0019\u0010k\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u000104H\u0007¢\u0006\u0004\bk\u0010lJ\u000f\u0010n\u001a\u00020mH\u0007¢\u0006\u0004\bn\u0010oJ\u0015\u0010p\u001a\u00020,2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bp\u0010.J\u0015\u0010q\u001a\u00020,2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\bq\u0010.J\u000f\u0010r\u001a\u000204H\u0016¢\u0006\u0004\br\u0010sJ\u0015\u0010u\u001a\u00020,2\u0006\u0010t\u001a\u00020m¢\u0006\u0004\bu\u0010vJ\r\u0010w\u001a\u00020,¢\u0006\u0004\bw\u00101J\r\u0010x\u001a\u00020,¢\u0006\u0004\bx\u00101J\r\u0010y\u001a\u00020,¢\u0006\u0004\by\u00101J\r\u0010z\u001a\u00020A¢\u0006\u0004\bz\u0010EJ\u0019\u0010|\u001a\u00020,2\b\b\u0002\u0010{\u001a\u00020AH\u0007¢\u0006\u0004\b|\u0010}J#\u0010\u0081\u0001\u001a\u00020,2\u0006\u0010~\u001a\u0002042\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001d\u0010\u0083\u0001\u001a\u00020,2\b\u0010R\u001a\u0004\u0018\u00010QH\u0086@¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J2\u0010\u0086\u0001\u001a\u00020,2\b\u00106\u001a\u0004\u0018\u0001042\b\u0010:\u001a\u0004\u0018\u0001092\t\u0010\u0085\u0001\u001a\u0004\u0018\u000104H\u0086@¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J!\u0010\u008a\u0001\u001a\u0004\u0018\u0001042\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001H\u0087@¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u00020,2\n\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020,2\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0005\b\u008e\u0001\u0010dJ\u000f\u0010\u008f\u0001\u001a\u00020,¢\u0006\u0005\b\u008f\u0001\u00101J\u001e\u0010\u0092\u0001\u001a\u00020,2\f\b\u0002\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\"\u0010\u0096\u0001\u001a\u00020,2\u0007\u0010\u0094\u0001\u001a\u0002042\u0007\u0010\u0095\u0001\u001a\u00020A¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u000f\u0010\u0098\u0001\u001a\u00020,¢\u0006\u0005\b\u0098\u0001\u00101J&\u0010\u009c\u0001\u001a\u00020,2\b\u0010\u0099\u0001\u001a\u00030\u0088\u00012\n\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001c\u0010\u009f\u0001\u001a\u00020,2\n\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0088\u0001¢\u0006\u0006\b\u009f\u0001\u0010\u008d\u0001J\u001e\u0010¢\u0001\u001a\u00020,2\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0007¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u001c\u0010¥\u0001\u001a\u00020,2\b\u0010¡\u0001\u001a\u00030¤\u0001H\u0007¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001c\u0010¨\u0001\u001a\u00020,2\b\u0010¡\u0001\u001a\u00030§\u0001H\u0007¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u001c\u0010«\u0001\u001a\u00020,2\b\u0010¡\u0001\u001a\u00030ª\u0001H\u0007¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b\u00ad\u0001\u00101J\u0011\u0010®\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b®\u0001\u00101J\u000f\u0010¯\u0001\u001a\u00020,¢\u0006\u0005\b¯\u0001\u00101J\u000f\u0010°\u0001\u001a\u00020,¢\u0006\u0005\b°\u0001\u00101R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010±\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010²\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000b\u0010³\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\r\u0010´\u0001R\u0015\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010µ\u0001R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0011\u0010¶\u0001R\u0015\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010·\u0001R\u0015\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0015\u0010¸\u0001R\u0015\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010¹\u0001R\u0015\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0019\u0010º\u0001R\u0015\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001b\u0010»\u0001R\u0015\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010¼\u0001R\u0015\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010½\u0001R\u0015\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b!\u0010¾\u0001R\u0015\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b#\u0010¿\u0001R\u0015\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b%\u0010À\u0001R\u0015\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010Á\u0001R\u001f\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001f\u0010Ç\u0001\u001a\n\u0012\u0005\u0012\u00030Æ\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÇ\u0001\u0010Å\u0001R\u001f\u0010É\u0001\u001a\n\u0012\u0005\u0012\u00030È\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Å\u0001R\u001f\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010Â\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Å\u0001R\u001f\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001f\u0010Ñ\u0001\u001a\n\u0012\u0005\u0012\u00030Ð\u00010Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ï\u0001R\u0019\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bb\u0010Ò\u0001R\u0019\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bR\u0010Ó\u0001R\u0019\u0010Ô\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0019\u0010Ö\u0001\u001a\u00020m8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0019\u0010Z\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010Ø\u0001R\u001b\u0010Ù\u0001\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010Û\u0001R,\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÝ\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R\u0018\u0010\u0085\u0001\u001a\u0004\u0018\u0001048BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bã\u0001\u0010sR\u001c\u0010ç\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010ä\u00018F¢\u0006\b\u001a\u0006\bå\u0001\u0010æ\u0001R\u001c\u0010é\u0001\u001a\n\u0012\u0005\u0012\u00030Æ\u00010ä\u00018F¢\u0006\b\u001a\u0006\bè\u0001\u0010æ\u0001R\u001c\u0010ë\u0001\u001a\n\u0012\u0005\u0012\u00030È\u00010ä\u00018F¢\u0006\b\u001a\u0006\bê\u0001\u0010æ\u0001R\u001c\u0010í\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010ä\u00018F¢\u0006\b\u001a\u0006\bì\u0001\u0010æ\u0001R\u001c\u0010ð\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010Ì\u00018F¢\u0006\b\u001a\u0006\bî\u0001\u0010ï\u0001R\u001c\u0010ò\u0001\u001a\n\u0012\u0005\u0012\u00030Ð\u00010Ì\u00018F¢\u0006\b\u001a\u0006\bñ\u0001\u0010ï\u0001¨\u0006ú\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ResortRoomNumberAdapter$ResortRoomNumberListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$WelcomeMomentListener;", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "resortUIManager", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "resortManager", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "resortKeyManager", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "preferencesUtils", "Lcom/disney/wdpro/eservices_ui/resort/domain/GetCountdownModel;", "countdownModel", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "commonNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioNewRelicUtils;", "folioNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/resort/utils/CountdownAnalyticsUtils;", "countdownNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "selfEncodeAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningPlanNewRelicUtils;", "diningPlanNewRelicUtils", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "commonsManager", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "selfEncodingRepository", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "accessManager", "Lcom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs;", "availableTabsUseCase", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;Lcom/disney/wdpro/eservices_ui/resort/domain/GetCountdownModel;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;Lcom/disney/wdpro/eservices_ui/folio/utils/FolioNewRelicUtils;Lcom/disney/wdpro/eservices_ui/resort/utils/CountdownAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningPlanNewRelicUtils;Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;Lcom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "", "register", "(Lcom/squareup/otto/StickyEventBus;)V", "unregister", "resetToLoadingStates", "()V", "clearMapNavigationState", "logEligibilityCriteriaEvents", "", "reservationNumber", "facilityId", "getSelfEncodeEligibility", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "reservationModel", "selectErrorMessage", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)Ljava/lang/String;", "normalizeReservationNumber", "(Ljava/lang/String;)Ljava/lang/String;", "", "isTheSameReservation", "(Ljava/lang/String;)Z", "shouldResumeWithCachedReservationSnapshot", "()Z", "applyResumeFromStackedDetailScreen", "", "throwable", "isFatalServiceError", "(Ljava/lang/Throwable;)Z", "onEarliestReservationRetrieved", "getReservationById", "Lcom/disney/wdpro/eservices_ui/commons/domain/PushReservationInfo;", "pushReservationInfo", "pushReservationInfoGoTo", "(Lcom/disney/wdpro/eservices_ui/commons/domain/PushReservationInfo;)V", "Lgp/x;", "finderItem", "facilityInfoRetrieved", "(Lgp/x;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowServiceErrorWithRetry;", "showServiceErrorBannerWithRetry", "()Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowServiceErrorWithRetry;", SelfEncodeViewModel.ERROR_CODE_KEY, "errorMessage", "resortReservationModel", "trackReservationDetailsError", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Ljava/lang/String;)V", "startNetworkMonitoring", "stopNetworkMonitoring", "hasNetworkConnection", "notifyFirstTapRetry", "Landroid/content/Intent;", "intent", "setIntent", "(Landroid/content/Intent;)V", "setResortReservationModel", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodeEligibleResponse", "setSelfEncodeEligibleResponse", "(Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;)V", "setReservationNumber", "(Ljava/lang/String;)V", "", "getTabSelectedIndex", "()I", "init", "clear", "getStickyListenerId", "()Ljava/lang/String;", "tabSelected", "setTabSelected", "(I)V", "onMapNavigationStarted", "markSkipSetDataOnResume", "resumeFromStackedDetailScreen", "shouldSkipSetDataOnResume", "logEligibilityEvents", "loadReservationDetails", "(Z)V", "eventName", "", "eventMsg", "logCountdownClockErrorEvents", "(Ljava/lang/String;Ljava/lang/Object;)V", "getTabsConfiguration", "(Lgp/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resortImageUrl", "getCountdownConfiguration", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/Bundle;", "arguments", "validateReservationPrioritization", "(Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setData", "(Landroid/os/Bundle;)V", "loadData", "reloadDtr", "Landroidx/fragment/app/Fragment;", "fragment", "onBackPressed", "(Landroidx/fragment/app/Fragment;)V", CallDialogFragment.PHONE_NUMBER_ARGS, "hasTelephony", "onPhoneNumberClicked", "(Ljava/lang/String;Z)V", "onTabSelected", "outState", "Landroidx/recyclerview/widget/RecyclerView$q;", "layoutManager", "onSaveInstanceState", "(Landroid/os/Bundle;Landroidx/recyclerview/widget/RecyclerView$q;)V", "savedInstanceState", "onViewStateRestored", "Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/FindResortOnMapCTA$FindResortOnMapEvent;", MMEConstants.CUSTOM_INFO_LOG, "onFindOnMapReservationEvent", "(Lcom/disney/wdpro/eservices_ui/resort/ui/ctas/FindResortOnMapCTA$FindResortOnMapEvent;)V", "Lcom/disney/wdpro/commons/monitor/v$c;", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;", "onFirstTap", "(Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager$FirstTapEvent;)V", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;", "onRoomDetailsRetrieved", "(Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$RoomDetailsEvent;)V", "onWelcomeMomentEnabled", "onSeeRoomNumberTap", "onDismissLoading", "onShowLoading", "Lcom/disney/wdpro/eservices_ui/resort/manager/ResortUIManager;", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager;", "Lcom/disney/wdpro/eservices_ui/resort/utils/ResortAnalyticsUtils;", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/eservices_ui/key/manager/ResortKeyManager;", "Lcom/disney/wdpro/eservices_ui/key/utils/PreferencesUtils;", "Lcom/disney/wdpro/eservices_ui/resort/domain/GetCountdownModel;", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/resort/utils/CountdownAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeAnalyticsUtils;", "Lcom/disney/wdpro/eservices_ui/dine_plans/utils/DiningPlanNewRelicUtils;", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/repositories/SelfEncodingRepository;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "Lcom/disney/wdpro/eservices_ui/resort/domain/GetResortAvailableTabs;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;", "countdownStatesMutableLiveData", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "resortActivityStatesMutableLiveData", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;", "resortStatesMutableLiveData", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "reservationStatesMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "resortActivityEventsMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents;", "reservationEventsMutableLiveData", "Landroid/content/Intent;", "Lgp/x;", "skipNextSetDataOnResume", "Z", "tabSelectedIndex", "I", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "selfEncodeModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "roomDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "getRoomDetails", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "setRoomDetails", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "getResortImageUrl", "Landroidx/lifecycle/m0;", "getCountdownStatesLiveData", "()Landroidx/lifecycle/m0;", "countdownStatesLiveData", "getResortActivityStatesLiveData", "resortActivityStatesLiveData", "getResortStatesLiveData", "resortStatesLiveData", "getReservationStatesLiveData", "reservationStatesLiveData", "getResortActivityEventsLiveData", "()Lcom/disney/wdpro/commons/livedata/b;", "resortActivityEventsLiveData", "getReservationEventsLiveData", "reservationEventsLiveData", "Companion", "CountdownStates", "ActivityStates", "ResortStates", "ReservationStates", "ReservationEvents", "ActivityEvents", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortDetailViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntentUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/IntentUtilsKt\n*L\n1#1,999:1\n295#2,2:1000\n1869#2,2:1009\n1#3:1002\n12#4,3:1003\n26#4,3:1006\n*S KotlinDebug\n*F\n+ 1 ResortDetailViewModel.kt\ncom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel\n*L\n271#1:1000,2\n855#1:1009,2\n497#1:1003,3\n742#1:1006,3\n*E\n"})
public final class ResortDetailViewModel extends r1 implements d0, StickyEventListener, ResortRoomNumberAdapter.ResortRoomNumberListener, DirectToRoomAdapter.WelcomeMomentListener {

    @NotNull
    private static final String CC_CODE = "CC";

    @NotNull
    private static final String CC_MESSAGE = "Unable to retrieve Countdown Clock";

    @NotNull
    private static final String DTR2_CODE = "DTR2";

    @NotNull
    private static final String DTR2_MESSAGE = "DTR Invalid information";

    @NotNull
    private static final String DTR_CODE = "DTR1";

    @NotNull
    private static final String DTR_MESSAGE = "Unable to retrieve DTR Information";

    @NotNull
    private static final String LIST_STATE = "listState";

    @NotNull
    private static final String PN_CODE = "PN";

    @NotNull
    private static final String PN_MESSAGE = "Push Notification is empty";

    @NotNull
    private static final String RD1_CODE = "RD1";

    @NotNull
    private static final String RD1_MESSAGE = "Room Details Network Error";

    @NotNull
    private static final String RD2_CODE = "RD2";

    @NotNull
    private static final String RD2_MESSAGE = "Room Details Not Found Error";

    @NotNull
    private static final String RD3_CODE = "RD3";

    @NotNull
    private static final String RD3_MESSAGE = "Failed to get Room Details";

    @NotNull
    private static final String RR1_CODE = "RR1";

    @NotNull
    private static final String RR1_MESSAGE = "Unable to Retrieve Facility Info";

    @NotNull
    private static final String RR2_CODE = "RR2";

    @NotNull
    private static final String RR2_MESSAGE = "Unable to retrieve Earlier Reservation";

    @NotNull
    private static final String RR3_CODE = "RR3";

    @NotNull
    private static final String RR3_MESSAGE = "Unable to retrieve Reservation by Id";

    @NotNull
    private static final String RR4_CODE = "RR4";

    @NotNull
    private static final String RR4_MESSAGE = "Failed to retrieve Reservation by Id";

    @NotNull
    private static final String RR5_CODE = "RR5";

    @NotNull
    private static final String RR5_MESSAGE = "No reservation number";

    @NotNull
    private static final String RR6_CODE = "RR6";

    @NotNull
    private static final String RR6_MESSAGE = "Failed to retrieve Reservation";

    @NotNull
    public static final String SELF_ENCODE_DISMISS_STATE = "DISMISS";

    @NotNull
    public static final String SELF_ENCODE_HIDE_STATE = "HIDE";

    @NotNull
    private static final String SE_CODE = "SE";

    @NotNull
    private static final String SE_MESSAGE = "Self Encode not eligible";

    @NotNull
    private static final String SHADES_OF_GREEN_ID = "80069790";
    public static final int UN_SUCCESS_STATUS_ERROR_CODE = 500;

    @NotNull
    private final AccessManager accessManager;

    @NotNull
    private final ResortAnalyticsUtils analyticsUtils;

    @NotNull
    private final GetResortAvailableTabs availableTabsUseCase;

    @NotNull
    private final CommonNewRelicUtils commonNewRelicUtils;

    @NotNull
    private final CommonsManager commonsManager;

    @NotNull
    private final GetCountdownModel countdownModel;

    @NotNull
    private final CountdownAnalyticsUtils countdownNewRelicUtils;

    @NotNull
    private final r0<CountdownStates> countdownStatesMutableLiveData;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final DiningPlanNewRelicUtils diningPlanNewRelicUtils;

    @Nullable
    private x finderItem;

    @NotNull
    private final FolioNewRelicUtils folioNewRelicUtils;

    @Nullable
    private Intent intent;

    @NotNull
    private final PreferencesUtils preferencesUtils;

    @NotNull
    private final v reachabilityMonitor;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ReservationEvents> reservationEventsMutableLiveData;

    @Nullable
    private String reservationNumber;

    @NotNull
    private final r0<ReservationStates> reservationStatesMutableLiveData;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ActivityEvents> resortActivityEventsMutableLiveData;

    @NotNull
    private final r0<ActivityStates> resortActivityStatesMutableLiveData;

    @NotNull
    private final ResortKeyManager resortKeyManager;

    @NotNull
    private final ResortManager resortManager;

    @Nullable
    private ResortReservationModel resortReservationModel;

    @NotNull
    private final r0<ResortStates> resortStatesMutableLiveData;

    @NotNull
    private final ResortUIManager resortUIManager;

    @Nullable
    private RoomDetails roomDetails;

    @NotNull
    private final SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils;

    @Nullable
    private SelfEncodeEligibleResponse selfEncodeModel;

    @NotNull
    private final SelfEncodingRepository selfEncodingRepository;
    private boolean skipNextSetDataOnResume;
    private int tabSelectedIndex;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "", "<init>", "()V", "OnDismissFragment", "OnDismissSuper", "OnClose", "OnPhoneNumberClicked", "OnDismissLoading", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnClose;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissLoading;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissSuper;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnPhoneNumberClicked;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ActivityEvents {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnClose;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnClose extends ActivityEvents {

            @NotNull
            public static final OnClose INSTANCE = new OnClose();

            private OnClose() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissFragment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "fragment", "Landroidx/fragment/app/Fragment;", "<init>", "(Landroidx/fragment/app/Fragment;)V", "getFragment", "()Landroidx/fragment/app/Fragment;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnDismissFragment extends ActivityEvents {

            @Nullable
            private final Fragment fragment;

            public OnDismissFragment(@Nullable Fragment fragment) {
                super(null);
                this.fragment = fragment;
            }

            @Nullable
            public final Fragment getFragment() {
                return this.fragment;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissLoading;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnDismissLoading extends ActivityEvents {

            @NotNull
            public static final OnDismissLoading INSTANCE = new OnDismissLoading();

            private OnDismissLoading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnDismissSuper;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnDismissSuper extends ActivityEvents {

            @NotNull
            public static final OnDismissSuper INSTANCE = new OnDismissSuper();

            private OnDismissSuper() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents$OnPhoneNumberClicked;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", "hasTelephony", "", CallDialogFragment.PHONE_NUMBER_ARGS, "", "<init>", "(ZLjava/lang/String;)V", "getHasTelephony", "()Z", "getPhoneNumber", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnPhoneNumberClicked extends ActivityEvents {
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

        public /* synthetic */ ActivityEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ActivityEvents() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "", "<init>", "()V", "Loading", "NavigateToUri", "OnError", "ShowFolioScreen", "ShowResortDetails", "ShowFacilityDetails", "OnHideError", "OnShowNetworkError", "OnShowServiceErrorWithRetry", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$NavigateToUri;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnHideError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowNetworkError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowServiceErrorWithRetry;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowFacilityDetails;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowFolioScreen;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowResortDetails;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ActivityStates {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$Loading;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Loading extends ActivityStates {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$NavigateToUri;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NavigateToUri extends ActivityStates {

            @NotNull
            public static final NavigateToUri INSTANCE = new NavigateToUri();

            private NavigateToUri() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnHideError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "shouldDismissLoading", "", "<init>", "(Z)V", "getShouldDismissLoading", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnHideError extends ActivityStates {
            private final boolean shouldDismissLoading;

            public OnHideError(boolean z) {
                super(null);
                this.shouldDismissLoading = z;
            }

            public final boolean getShouldDismissLoading() {
                return this.shouldDismissLoading;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowNetworkError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowNetworkError extends ActivityStates {

            @NotNull
            public static final OnShowNetworkError INSTANCE = new OnShowNetworkError();

            private OnShowNetworkError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnShowServiceErrorWithRetry;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "Lcom/disney/wdpro/support/dialog/p$d;", "errorBannerListener", "<init>", "(Lcom/disney/wdpro/support/dialog/p$d;)V", "Lcom/disney/wdpro/support/dialog/p$d;", "getErrorBannerListener", "()Lcom/disney/wdpro/support/dialog/p$d;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowServiceErrorWithRetry extends ActivityStates {

            @NotNull
            private final p.d errorBannerListener;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnShowServiceErrorWithRetry(@NotNull p.d dVar) {
                super(null);
                Intrinsics.checkNotNullParameter(dVar, "errorBannerListener");
                this.errorBannerListener = dVar;
            }

            @NotNull
            public final p.d getErrorBannerListener() {
                return this.errorBannerListener;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowFacilityDetails;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "Lgp/x;", "finderItem", "<init>", "(Lgp/x;)V", "Lgp/x;", "getFinderItem", "()Lgp/x;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowFacilityDetails extends ActivityStates {

            @Nullable
            private final x finderItem;

            public ShowFacilityDetails(@Nullable x xVar) {
                super(null);
                this.finderItem = xVar;
            }

            @Nullable
            public final x getFinderItem() {
                return this.finderItem;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowFolioScreen;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "reservationNumber", "", "<init>", "(Ljava/lang/String;)V", "getReservationNumber", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowFolioScreen extends ActivityStates {

            @Nullable
            private final String reservationNumber;

            public ShowFolioScreen(@Nullable String str) {
                super(null);
                this.reservationNumber = str;
            }

            @Nullable
            public final String getReservationNumber() {
                return this.reservationNumber;
            }
        }

        public /* synthetic */ ActivityStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ActivityStates() {
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$ShowResortDetails;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "reservationNumber", "", "reservationPrioritization", "", "<init>", "(Ljava/lang/String;Z)V", "getReservationNumber", "()Ljava/lang/String;", "getReservationPrioritization", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ShowResortDetails extends ActivityStates {

            @Nullable
            private final String reservationNumber;
            private final boolean reservationPrioritization;

            public ShowResortDetails(@Nullable String str, boolean z) {
                super(null);
                this.reservationNumber = str;
                this.reservationPrioritization = z;
            }

            @Nullable
            public final String getReservationNumber() {
                return this.reservationNumber;
            }

            public final boolean getReservationPrioritization() {
                return this.reservationPrioritization;
            }

            public /* synthetic */ ShowResortDetails(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? false : z);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates$OnError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "isFatalError", "", "withRetry", "shouldDismissLoading", "shouldShowErrorBanner", "<init>", "(ZZZZ)V", "()Z", "getWithRetry", "getShouldDismissLoading", "getShouldShowErrorBanner", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnError extends ActivityStates {
            private final boolean isFatalError;
            private final boolean shouldDismissLoading;
            private final boolean shouldShowErrorBanner;
            private final boolean withRetry;

            public OnError(boolean z, boolean z2, boolean z3, boolean z4) {
                super(null);
                this.isFatalError = z;
                this.withRetry = z2;
                this.shouldDismissLoading = z3;
                this.shouldShowErrorBanner = z4;
            }

            public final boolean getShouldDismissLoading() {
                return this.shouldDismissLoading;
            }

            public final boolean getShouldShowErrorBanner() {
                return this.shouldShowErrorBanner;
            }

            public final boolean getWithRetry() {
                return this.withRetry;
            }

            /* JADX INFO: renamed from: isFatalError, reason: from getter */
            public final boolean getIsFatalError() {
                return this.isFatalError;
            }

            public /* synthetic */ OnError(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(z, z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? true : z4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;", "", "<init>", "()V", "OnSuccess", "OnError", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnSuccess;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class CountdownStates {

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;", CallDialogFragment.MESSAGE_ARGS, "Ljava/lang/Exception;", "Lkotlin/Exception;", "resortImageUrl", "", "<init>", "(Ljava/lang/Exception;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/Exception;", "getResortImageUrl", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnError extends CountdownStates {

            @NotNull
            private final Exception message;

            @Nullable
            private final String resortImageUrl;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnError(@NotNull Exception exc, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(exc, CallDialogFragment.MESSAGE_ARGS);
                this.message = exc;
                this.resortImageUrl = str;
            }

            @NotNull
            public final Exception getMessage() {
                return this.message;
            }

            @Nullable
            public final String getResortImageUrl() {
                return this.resortImageUrl;
            }
        }

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnSuccess;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;", "countdownModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;", "shouldShowFacility", "", n.FACILITY_PARAM, "Lcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;", "startDateTime", "Ljava/util/Date;", "isOnGoingReservation", "resortImageUrl", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;ZLcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;Ljava/util/Date;ZLjava/lang/String;)V", "getCountdownModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;", "getShouldShowFacility", "()Z", "getFacility", "()Lcom/disney/wdpro/eservices_ui/resort/dto/FacilityDetails;", "getStartDateTime", "()Ljava/util/Date;", "getResortImageUrl", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnSuccess extends CountdownStates {

            @NotNull
            private final CountdownModel countdownModel;

            @Nullable
            private final FacilityDetails facility;
            private final boolean isOnGoingReservation;

            @Nullable
            private final String resortImageUrl;
            private final boolean shouldShowFacility;

            @Nullable
            private final Date startDateTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OnSuccess(@NotNull CountdownModel countdownModel, boolean z, @Nullable FacilityDetails facilityDetails, @Nullable Date date, boolean z2, @Nullable String str) {
                super(null);
                Intrinsics.checkNotNullParameter(countdownModel, "countdownModel");
                this.countdownModel = countdownModel;
                this.shouldShowFacility = z;
                this.facility = facilityDetails;
                this.startDateTime = date;
                this.isOnGoingReservation = z2;
                this.resortImageUrl = str;
            }

            @NotNull
            public final CountdownModel getCountdownModel() {
                return this.countdownModel;
            }

            @Nullable
            public final FacilityDetails getFacility() {
                return this.facility;
            }

            @Nullable
            public final String getResortImageUrl() {
                return this.resortImageUrl;
            }

            public final boolean getShouldShowFacility() {
                return this.shouldShowFacility;
            }

            @Nullable
            public final Date getStartDateTime() {
                return this.startDateTime;
            }

            /* JADX INFO: renamed from: isOnGoingReservation, reason: from getter */
            public final boolean getIsOnGoingReservation() {
                return this.isOnGoingReservation;
            }
        }

        public /* synthetic */ CountdownStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CountdownStates() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents;", "", "<init>", "()V", "OnRetryShowRoomNumber", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents$OnRetryShowRoomNumber;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReservationEvents {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents$OnRetryShowRoomNumber;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationEvents;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnRetryShowRoomNumber extends ReservationEvents {

            @NotNull
            public static final OnRetryShowRoomNumber INSTANCE = new OnRetryShowRoomNumber();

            private OnRetryShowRoomNumber() {
                super(null);
            }
        }

        public /* synthetic */ ReservationEvents(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ReservationEvents() {
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "", "<init>", "()V", "LoadingState", "LoadedState", "OnViewStateRestore", "OnNotifyWelcomeMoment", "OnShowEmptyRoomCell", "OnRoomDetailsReceived", "OnShowMapView", "OnDtrError", "OnDtrReloadSuccess", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$LoadedState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$LoadingState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnDtrError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnDtrReloadSuccess;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnNotifyWelcomeMoment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnRoomDetailsReceived;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnShowEmptyRoomCell;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnShowMapView;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnViewStateRestore;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ReservationStates {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$LoadedState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "selfEncodeModel", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "selfEncodeBannerEnabled", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;Z)V", "getResortReservationModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getSelfEncodeModel", "()Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeEligibleResponse;", "getSelfEncodeBannerEnabled", "()Z", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadedState extends ReservationStates {

            @Nullable
            private final ResortReservationModel resortReservationModel;
            private final boolean selfEncodeBannerEnabled;

            @Nullable
            private final SelfEncodeEligibleResponse selfEncodeModel;

            public LoadedState(@Nullable ResortReservationModel resortReservationModel, @Nullable SelfEncodeEligibleResponse selfEncodeEligibleResponse, boolean z) {
                super(null);
                this.resortReservationModel = resortReservationModel;
                this.selfEncodeModel = selfEncodeEligibleResponse;
                this.selfEncodeBannerEnabled = z;
            }

            @Nullable
            public final ResortReservationModel getResortReservationModel() {
                return this.resortReservationModel;
            }

            public final boolean getSelfEncodeBannerEnabled() {
                return this.selfEncodeBannerEnabled;
            }

            @Nullable
            public final SelfEncodeEligibleResponse getSelfEncodeModel() {
                return this.selfEncodeModel;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$LoadingState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadingState extends ReservationStates {

            @NotNull
            public static final LoadingState INSTANCE = new LoadingState();

            private LoadingState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnDtrError;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnDtrError extends ReservationStates {

            @NotNull
            public static final OnDtrError INSTANCE = new OnDtrError();

            private OnDtrError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnDtrReloadSuccess;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;)V", "getResortReservationModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnDtrReloadSuccess extends ReservationStates {

            @Nullable
            private final ResortReservationModel resortReservationModel;

            public OnDtrReloadSuccess(@Nullable ResortReservationModel resortReservationModel) {
                super(null);
                this.resortReservationModel = resortReservationModel;
            }

            @Nullable
            public final ResortReservationModel getResortReservationModel() {
                return this.resortReservationModel;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnNotifyWelcomeMoment;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnNotifyWelcomeMoment extends ReservationStates {

            @NotNull
            public static final OnNotifyWelcomeMoment INSTANCE = new OnNotifyWelcomeMoment();

            private OnNotifyWelcomeMoment() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnRoomDetailsReceived;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "roomDetails", "Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;)V", "getRoomDetails", "()Lcom/disney/wdpro/eservices_ui/commons/dto/RoomDetails;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnRoomDetailsReceived extends ReservationStates {

            @Nullable
            private final RoomDetails roomDetails;

            public OnRoomDetailsReceived(@Nullable RoomDetails roomDetails) {
                super(null);
                this.roomDetails = roomDetails;
            }

            @Nullable
            public final RoomDetails getRoomDetails() {
                return this.roomDetails;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnShowEmptyRoomCell;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowEmptyRoomCell extends ReservationStates {

            @NotNull
            public static final OnShowEmptyRoomCell INSTANCE = new OnShowEmptyRoomCell();

            private OnShowEmptyRoomCell() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnShowMapView;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowMapView extends ReservationStates {

            @NotNull
            public static final OnShowMapView INSTANCE = new OnShowMapView();

            private OnShowMapView() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates$OnViewStateRestore;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ReservationStates;", "parcelable", "Landroid/os/Parcelable;", "<init>", "(Landroid/os/Parcelable;)V", "getParcelable", "()Landroid/os/Parcelable;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnViewStateRestore extends ReservationStates {

            @Nullable
            private final Parcelable parcelable;

            public OnViewStateRestore(@Nullable Parcelable parcelable) {
                super(null);
                this.parcelable = parcelable;
            }

            @Nullable
            public final Parcelable getParcelable() {
                return this.parcelable;
            }
        }

        public /* synthetic */ ReservationStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ReservationStates() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;", "", "<init>", "()V", "LoadedState", "OnShowMapView", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates$LoadedState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates$OnShowMapView;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ResortStates {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates$LoadedState;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;", "tabSelectedIndex", "", "reservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortImageUrl", "", "<init>", "(ILcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;Ljava/lang/String;)V", "getTabSelectedIndex", "()I", "getReservationModel", "()Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "getResortImageUrl", "()Ljava/lang/String;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadedState extends ResortStates {

            @Nullable
            private final ResortReservationModel reservationModel;

            @Nullable
            private final String resortImageUrl;
            private final int tabSelectedIndex;

            public LoadedState(int i, @Nullable ResortReservationModel resortReservationModel, @Nullable String str) {
                super(null);
                this.tabSelectedIndex = i;
                this.reservationModel = resortReservationModel;
                this.resortImageUrl = str;
            }

            @Nullable
            public final ResortReservationModel getReservationModel() {
                return this.reservationModel;
            }

            @Nullable
            public final String getResortImageUrl() {
                return this.resortImageUrl;
            }

            public final int getTabSelectedIndex() {
                return this.tabSelectedIndex;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates$OnShowMapView;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;", "<init>", "()V", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OnShowMapView extends ResortStates {

            @NotNull
            public static final OnShowMapView INSTANCE = new OnShowMapView();

            private OnShowMapView() {
                super(null);
            }
        }

        public /* synthetic */ ResortStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ResortStates() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$facilityInfoRetrieved$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$facilityInfoRetrieved$1", f = "ResortDetailViewModel.kt", i = {}, l = {647}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ x $finderItem;
        final /* synthetic */ String $reservationNumber;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(x xVar, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$finderItem = xVar;
            this.$reservationNumber = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortDetailViewModel.this.new AnonymousClass1(this.$finderItem, this.$reservationNumber, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objFetchReservationForFacility;
            r0 r0Var;
            Object showFacilityDetails;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = ResortDetailViewModel.this.resortActivityStatesMutableLiveData;
                ResortUIManager resortUIManager = ResortDetailViewModel.this.resortUIManager;
                x xVar = this.$finderItem;
                this.L$0 = r0Var2;
                this.label = 1;
                objFetchReservationForFacility = resortUIManager.fetchReservationForFacility(xVar, this);
                if (objFetchReservationForFacility == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
                objFetchReservationForFacility = obj;
            }
            Result.Success success = (Result) objFetchReservationForFacility;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                if (((ResortReservationModel) success2.getData()).getReservation() != null) {
                    ResortItem reservation = ((ResortReservationModel) success2.getData()).getReservation();
                    showFacilityDetails = new ActivityStates.ShowResortDetails(reservation != null ? reservation.getReservationNumber() : null, false, 2, null);
                } else {
                    x xVar2 = this.$finderItem;
                    if (xVar2 != null) {
                        showFacilityDetails = new ActivityStates.ShowFacilityDetails(xVar2);
                    } else {
                        ResortDetailViewModel.trackReservationDetailsError$default(ResortDetailViewModel.this, ResortDetailViewModel.RR1_CODE, ResortDetailViewModel.RR1_MESSAGE, null, this.$reservationNumber, 4, null);
                        showFacilityDetails = new ActivityStates.OnError(false, true, false, false, 12, null);
                    }
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                x xVar3 = this.$finderItem;
                if (xVar3 != null) {
                    showFacilityDetails = new ActivityStates.ShowFacilityDetails(xVar3);
                } else {
                    ActivityStates.OnError onError = new ActivityStates.OnError(false, true, false, false, 12, null);
                    ResortDetailViewModel.trackReservationDetailsError$default(ResortDetailViewModel.this, ResortDetailViewModel.RR1_CODE, ResortDetailViewModel.RR1_MESSAGE, null, this.$reservationNumber, 4, null);
                    showFacilityDetails = onError;
                }
            }
            r0Var.setValue(showFacilityDetails);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$getCountdownConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel", f = "ResortDetailViewModel.kt", i = {0, 0, 0}, l = {265}, m = "getCountdownConfiguration", n = {"facilityId", "resortItem", "resortImageUrl"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class C02291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C02291(Continuation<? super C02291> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortDetailViewModel.this.getCountdownConfiguration(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$getReservationById$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$getReservationById$1", f = "ResortDetailViewModel.kt", i = {}, l = {593}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02301 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C02301(Continuation<? super C02301> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortDetailViewModel.this.new C02301(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            ActivityStates.OnError onError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = ResortDetailViewModel.this.resortActivityStatesMutableLiveData;
                ResortManager resortManager = ResortDetailViewModel.this.resortManager;
                String str = ResortDetailViewModel.this.reservationNumber;
                this.L$0 = r0Var2;
                this.label = 1;
                Object reservationWithCoroutines = resortManager.getReservationWithCoroutines(2, str, this);
                if (reservationWithCoroutines == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
                obj = reservationWithCoroutines;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                onError = new ActivityStates.OnError(false, false, true, !Intrinsics.areEqual(TransformationUtilsKt.getFacilityId(((DisneyResortItem) success.getData()).getFacilityId()), ResortDetailViewModel.SHADES_OF_GREEN_ID));
                ResortDetailViewModel resortDetailViewModel = ResortDetailViewModel.this;
                ResortDetailViewModel.trackReservationDetailsError$default(resortDetailViewModel, ResortDetailViewModel.RR3_CODE, ResortDetailViewModel.RR3_MESSAGE, null, resortDetailViewModel.reservationNumber, 4, null);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) success;
                ActivityStates.OnError onError2 = new ActivityStates.OnError(ResortDetailViewModel.this.isFatalServiceError(failure.getException()), true, true, false, 8, null);
                ResortDetailViewModel resortDetailViewModel2 = ResortDetailViewModel.this;
                ResortDetailViewModel.trackReservationDetailsError$default(resortDetailViewModel2, ResortDetailViewModel.RR4_CODE, "Failed to retrieve Reservation by Id: " + failure.getException().getMessage(), null, resortDetailViewModel2.reservationNumber, 4, null);
                onError = onError2;
            }
            r0Var.setValue(onError);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$getSelfEncodeEligibility$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel", f = "ResortDetailViewModel.kt", i = {0, 0}, l = {289}, m = "getSelfEncodeEligibility", n = {"reservationNumber", "facilityId"}, s = {"L$0", "L$1"}, v = 1)
    static final class C02311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02311(Continuation<? super C02311> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortDetailViewModel.this.getSelfEncodeEligibility(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$getTabsConfiguration$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel", f = "ResortDetailViewModel.kt", i = {0}, l = {256}, m = "getTabsConfiguration", n = {"finderItem"}, s = {"L$0"}, v = 1)
    static final class C02321 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02321(Continuation<? super C02321> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortDetailViewModel.this.getTabsConfiguration(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$onEarliestReservationRetrieved$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$onEarliestReservationRetrieved$1", f = "ResortDetailViewModel.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02331 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C02331(Continuation<? super C02331> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortDetailViewModel.this.new C02331(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object reservationWithCoroutines;
            r0 r0Var;
            Object onError;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i2 = 2;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = ResortDetailViewModel.this.resortActivityStatesMutableLiveData;
                ResortManager resortManager = ResortDetailViewModel.this.resortManager;
                this.L$0 = r0Var2;
                this.label = 1;
                reservationWithCoroutines = resortManager.getReservationWithCoroutines(2, (String) null, this);
                if (reservationWithCoroutines == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
                reservationWithCoroutines = obj;
            }
            Result.Success success = (Result) reservationWithCoroutines;
            if (success instanceof Result.Success) {
                Intent intent = ResortDetailViewModel.this.intent;
                if (intent != null) {
                    intent.putExtra("reservation_id", ((DisneyResortItem) success.getData()).getReservationNumber());
                }
                onError = new ActivityStates.ShowResortDetails(((DisneyResortItem) success.getData()).getReservationNumber(), false, i2, defaultConstructorMarker);
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                ResortDetailViewModel.trackReservationDetailsError$default(ResortDetailViewModel.this, ResortDetailViewModel.RR2_CODE, ResortDetailViewModel.RR2_MESSAGE, null, null, 12, null);
                onError = new ActivityStates.OnError(false, true, false, false, 12, null);
            }
            r0Var.setValue(onError);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$reloadDtr$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$reloadDtr$1", f = "ResortDetailViewModel.kt", i = {0, 0, 0}, l = {531}, m = "invokeSuspend", n = {"it", "facilityId", "$i$a$-let-ResortDetailViewModel$reloadDtr$1$1"}, s = {"L$1", "L$2", "I$0"}, v = 1)
    static final class C02341 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C02341(Continuation<? super C02341> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResortDetailViewModel.this.new C02341(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            ResortReservationModel resortReservationModel;
            ResortDetailViewModel resortDetailViewModel;
            r0 r0Var;
            OlciEligibility olciEligibility;
            Object onDtrReloadSuccess;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                resortReservationModel = ResortDetailViewModel.this.resortReservationModel;
                if (resortReservationModel != null) {
                    ResortDetailViewModel resortDetailViewModel2 = ResortDetailViewModel.this;
                    ResortItem reservation = resortReservationModel.getReservation();
                    String status = null;
                    String facilityId = FacilityUtilsKt.getFacilityId(reservation != null ? reservation.getFacilityId() : null);
                    Integer numBoxInt = facilityId != null ? Boxing.boxInt(Integer.parseInt(facilityId)) : null;
                    r0 r0Var2 = resortDetailViewModel2.reservationStatesMutableLiveData;
                    ResortUIManager resortUIManager = resortDetailViewModel2.resortUIManager;
                    String str = resortDetailViewModel2.reservationNumber;
                    ResortItem reservation2 = resortReservationModel.getReservation();
                    if (reservation2 != null && (olciEligibility = reservation2.getOlciEligibility()) != null) {
                        status = olciEligibility.getStatus();
                    }
                    boolean z = !StringsKt.equals(status, ResortCacheUtils.OLCI_COMPLETED_STATUS, true);
                    int iIntValue = numBoxInt != null ? numBoxInt.intValue() : 0;
                    this.L$0 = resortDetailViewModel2;
                    this.L$1 = resortReservationModel;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(numBoxInt);
                    this.L$3 = r0Var2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objFetchDTRDetails = resortUIManager.fetchDTRDetails(str, z, iIntValue, this);
                    if (objFetchDTRDetails == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    resortDetailViewModel = resortDetailViewModel2;
                    r0Var = r0Var2;
                    obj = objFetchDTRDetails;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0Var = (r0) this.L$3;
            resortReservationModel = (ResortReservationModel) this.L$1;
            ResortDetailViewModel resortDetailViewModel3 = (ResortDetailViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            resortDetailViewModel = resortDetailViewModel3;
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                Result.Success success2 = success;
                if (((DTRDetails) success2.getData()).isValidRequiredData()) {
                    resortReservationModel.updateDTR((DTRDetails) success2.getData());
                    resortDetailViewModel.resortUIManager.updateOlciEligibilityItinerary(resortReservationModel);
                    onDtrReloadSuccess = new ReservationStates.OnDtrReloadSuccess(resortReservationModel);
                } else {
                    ResortDetailViewModel.trackReservationDetailsError$default(resortDetailViewModel, ResortDetailViewModel.DTR2_CODE, ResortDetailViewModel.DTR2_MESSAGE, resortDetailViewModel.resortReservationModel, null, 8, null);
                    onDtrReloadSuccess = ReservationStates.OnDtrError.INSTANCE;
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                String message = ((Result.Failure) success).getException().getMessage();
                if (message == null) {
                    message = ResortDetailViewModel.DTR_MESSAGE;
                }
                ResortDetailViewModel.trackReservationDetailsError$default(resortDetailViewModel, ResortDetailViewModel.DTR_CODE, message, resortDetailViewModel.resortReservationModel, null, 8, null);
                onDtrReloadSuccess = ReservationStates.OnDtrError.INSTANCE;
            }
            r0Var.setValue(onDtrReloadSuccess);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$setData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$setData$1", f = "ResortDetailViewModel.kt", i = {0, 1, 2, 2, 3, 3, 4, 4, 4, 4, 4, 4}, l = {383, 385, 393, 399, 405}, m = "invokeSuspend", n = {"prioritization", "prioritization", "res", "prioritization", "res", "prioritization", "res", "it", "$this$invokeSuspend_u24lambda_u241_u240", "prioritization", "$i$a$-let-ResortDetailViewModel$setData$1$2", "$i$a$-apply-ResortDetailViewModel$setData$1$2$1"}, s = {"Z$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$3", "Z$0", "I$0", "I$1"}, v = 1)
    static final class C02351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $arguments;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        final /* synthetic */ ResortDetailViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02351(Bundle bundle, ResortDetailViewModel resortDetailViewModel, Continuation<? super C02351> continuation) {
            super(2, continuation);
            this.$arguments = bundle;
            this.this$0 = resortDetailViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02351(this.$arguments, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:100:0x0239 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:103:0x0253  */
        /* JADX WARN: Code duplicated, block: B:107:0x0291 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x0298 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x02d3 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:118:0x02d7 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:119:0x02dd A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0108  */
        /* JADX WARN: Code duplicated, block: B:50:0x010a A[Catch: Exception -> 0x0032, PHI: r0 r14
  0x010a: PHI (r0v20 java.lang.Object) = (r0v18 java.lang.Object), (r0v43 java.lang.Object) binds: [B:48:0x0106, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE]
  0x010a: PHI (r14v3 boolean) = (r14v2 boolean), (r14v6 boolean) binds: [B:48:0x0106, B:24:0x0058] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0110 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x0121 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x0126  */
        /* JADX WARN: Code duplicated, block: B:58:0x012d A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0141 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:61:0x0146  */
        /* JADX WARN: Code duplicated, block: B:64:0x0157 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x017c  */
        /* JADX WARN: Code duplicated, block: B:74:0x0185 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x018a  */
        /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:82:0x01ad A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:86:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:87:0x01c4 A[Catch: Exception -> 0x0032, PHI: r0 r1
  0x01c4: PHI (r0v27 boolean) = (r0v26 boolean), (r0v45 boolean) binds: [B:85:0x01c1, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]
  0x01c4: PHI (r1v11 com.disney.wdpro.eservices_ui.commons.utils.Result) = (r1v10 com.disney.wdpro.eservices_ui.commons.utils.Result), (r1v23 com.disney.wdpro.eservices_ui.commons.utils.Result) binds: [B:85:0x01c1, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:89:0x01cc A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:91:0x01d4 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:93:0x01da A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:98:0x022f A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:10:0x002d, B:105:0x0267, B:107:0x0291, B:115:0x02a7, B:110:0x0298, B:112:0x02a0, B:17:0x0043, B:87:0x01c4, B:89:0x01cc, B:91:0x01d4, B:93:0x01da, B:95:0x01e4, B:98:0x022f, B:100:0x0239, B:102:0x024b, B:104:0x0254, B:20:0x004e, B:80:0x01a5, B:82:0x01ad, B:84:0x01b3, B:23:0x0055, B:50:0x010a, B:52:0x0110, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:60:0x0141, B:62:0x0147, B:64:0x0157, B:66:0x015d, B:68:0x0163, B:70:0x0175, B:72:0x017d, B:74:0x0185, B:76:0x018b, B:116:0x02d3, B:118:0x02d7, B:119:0x02dd, B:120:0x02e2, B:26:0x0063, B:46:0x00e6, B:47:0x00eb, B:29:0x006d, B:32:0x0073, B:35:0x007b, B:36:0x00a3, B:38:0x00b8, B:40:0x00c0, B:41:0x00c7, B:43:0x00d4), top: B:124:0x0011 }] */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x022c, code lost:
        
            if (r4.getSelfEncodeEligibility(r8, r9, r22) == r6) goto L97;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            boolean z;
            ResortDetailViewModel resortDetailViewModel;
            Object objValidateReservationPrioritization;
            boolean z2;
            Object objFetchReservationDetails$default;
            Result result;
            ResortDetailViewModel resortDetailViewModel2;
            ResortItem reservation;
            String reservationNumber;
            ResortReservationModel resortReservationModel;
            boolean isWaitingRoomServiceResponse;
            ResortDetailViewModel resortDetailViewModel3;
            ResortReservationModel resortReservationModel2;
            String str;
            ResortReservationModel resortReservationModel3;
            ResortItem reservation2;
            String resortImageUrl;
            Result result2;
            boolean z3;
            ResortItem reservation3;
            String facilityId;
            List listSplit$default;
            ResortDetailViewModel resortDetailViewModel4;
            ResortReservationModel resortReservationModel4;
            x finderItem;
            ResortReservationModel resortReservationModel5;
            ResortDetailViewModel resortDetailViewModel5;
            ResortItem reservation4;
            String facilityId2;
            String str2;
            List listSplit$default2;
            ResortReservationModel resortReservationModel6;
            ResortReservationModel resortReservationModel7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z4 = false;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Bundle bundle = this.$arguments;
                    if ((bundle != null ? bundle.getString(ResortDetailFragment.RESORT_RESERVATION_NUMBER_PARAM) : null) == null) {
                        ResortDetailViewModel.trackReservationDetailsError$default(this.this$0, ResortDetailViewModel.RR5_CODE, ResortDetailViewModel.RR5_MESSAGE, null, null, 12, null);
                        this.this$0.resortActivityStatesMutableLiveData.setValue(new ActivityStates.OnError(false, false, false, false, 12, null));
                    } else {
                        this.this$0.reservationNumber = this.$arguments.getString(ResortDetailFragment.RESORT_RESERVATION_NUMBER_PARAM);
                        z = this.$arguments.getBoolean("resort_reservation_prioritization");
                        if (z || !this.this$0.shouldResumeWithCachedReservationSnapshot()) {
                            this.this$0.resortActivityStatesMutableLiveData.setValue(ActivityStates.Loading.INSTANCE);
                            if (z) {
                                resortDetailViewModel = this.this$0;
                                Bundle bundle2 = this.$arguments;
                                this.L$0 = resortDetailViewModel;
                                this.Z$0 = z;
                                this.label = 1;
                                objValidateReservationPrioritization = resortDetailViewModel.validateReservationPrioritization(bundle2, this);
                                if (objValidateReservationPrioritization == coroutine_suspended) {
                                }
                            } else {
                                z2 = z;
                                ResortUIManager resortUIManager = this.this$0.resortUIManager;
                                String str3 = this.this$0.reservationNumber;
                                this.L$0 = null;
                                this.Z$0 = z2;
                                this.label = 2;
                                objFetchReservationDetails$default = ResortUIManager.fetchReservationDetails$default(resortUIManager, str3, false, this, 2, null);
                                if (objFetchReservationDetails$default == coroutine_suspended) {
                                    result = (Result) objFetchReservationDetails$default;
                                    if (result instanceof Result.Success) {
                                        resortDetailViewModel2 = this.this$0;
                                        reservation = ((ResortReservationModel) ((Result.Success) result).getData()).getReservation();
                                        if (reservation != null) {
                                            reservationNumber = reservation.getReservationNumber();
                                        } else {
                                            reservationNumber = null;
                                        }
                                        if (resortDetailViewModel2.isTheSameReservation(reservationNumber)) {
                                            ResortDetailViewModel resortDetailViewModel6 = this.this$0;
                                            Object data = ((Result.Success) result).getData();
                                            ResortReservationModel resortReservationModel8 = (ResortReservationModel) data;
                                            resortReservationModel = this.this$0.resortReservationModel;
                                            if (resortReservationModel != null) {
                                                isWaitingRoomServiceResponse = resortReservationModel.getIsWaitingRoomServiceResponse();
                                            } else {
                                                isWaitingRoomServiceResponse = false;
                                            }
                                            resortReservationModel8.setWaitingRoomServiceResponse(isWaitingRoomServiceResponse);
                                            resortDetailViewModel6.resortReservationModel = (ResortReservationModel) data;
                                            resortDetailViewModel3 = this.this$0;
                                            resortReservationModel2 = resortDetailViewModel3.resortReservationModel;
                                            if (resortReservationModel2 != null) {
                                                str = null;
                                            } else {
                                                str = null;
                                            }
                                            resortReservationModel3 = this.this$0.resortReservationModel;
                                            if (resortReservationModel3 != null) {
                                                reservation2 = resortReservationModel3.getReservation();
                                            } else {
                                                reservation2 = null;
                                            }
                                            resortImageUrl = this.this$0.getResortImageUrl();
                                            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                            this.Z$0 = z2;
                                            this.label = 3;
                                            if (resortDetailViewModel3.getCountdownConfiguration(str, reservation2, resortImageUrl, this) != coroutine_suspended) {
                                                result2 = result;
                                                z3 = z2;
                                                resortDetailViewModel4 = this.this$0;
                                                resortReservationModel4 = resortDetailViewModel4.resortReservationModel;
                                                if (resortReservationModel4 != null) {
                                                    finderItem = resortReservationModel4.getFinderItem();
                                                } else {
                                                    finderItem = null;
                                                }
                                                this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                                this.Z$0 = z3;
                                                this.label = 4;
                                                if (resortDetailViewModel4.getTabsConfiguration(finderItem, this) == coroutine_suspended) {
                                                    resortReservationModel5 = this.this$0.resortReservationModel;
                                                    if (resortReservationModel5 != null) {
                                                        resortDetailViewModel5 = this.this$0;
                                                        reservation4 = resortReservationModel5.getReservation();
                                                        if (reservation4 != null) {
                                                            if (resortReservationModel5.isResortIsDisneyOwned()) {
                                                                SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                                facilityId2 = reservation4.getFacilityId();
                                                                if (facilityId2 != null) {
                                                                    str2 = null;
                                                                } else {
                                                                    str2 = null;
                                                                }
                                                                SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                                            } else {
                                                                SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils2 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                                facilityId2 = reservation4.getFacilityId();
                                                                if (facilityId2 != null) {
                                                                    str2 = null;
                                                                } else {
                                                                    str2 = null;
                                                                }
                                                                SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils2, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                                            }
                                                        }
                                                    }
                                                    this.this$0.resortUIManager.updateOlciEligibilityItinerary(this.this$0.resortReservationModel);
                                                    this.this$0.getResortActivityEventsLiveData().setValue(ActivityEvents.OnDismissLoading.INSTANCE);
                                                    r0 r0Var = this.this$0.resortActivityStatesMutableLiveData;
                                                    resortReservationModel6 = this.this$0.resortReservationModel;
                                                    z4 = resortReservationModel6 == null ? true : true;
                                                    r0Var.setValue(new ActivityStates.OnHideError(z4));
                                                    this.this$0.setRoomDetails(null);
                                                    this.this$0.resortStatesMutableLiveData.setValue(new ResortStates.LoadedState(this.this$0.tabSelectedIndex, this.this$0.resortReservationModel, this.this$0.getResortImageUrl()));
                                                }
                                            }
                                        }
                                    } else {
                                        if (!(result instanceof Result.Failure)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        this.this$0.getReservationById();
                                    }
                                }
                            }
                            return coroutine_suspended;
                        }
                        this.this$0.applyResumeFromStackedDetailScreen();
                    }
                    return Unit.INSTANCE;
                }
                if (i == 1) {
                    z = this.Z$0;
                    resortDetailViewModel = (ResortDetailViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objValidateReservationPrioritization = obj;
                } else {
                    if (i == 2) {
                        boolean z5 = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                        z2 = z5;
                        objFetchReservationDetails$default = obj;
                        result = (Result) objFetchReservationDetails$default;
                        if (result instanceof Result.Success) {
                            resortDetailViewModel2 = this.this$0;
                            reservation = ((ResortReservationModel) ((Result.Success) result).getData()).getReservation();
                            if (reservation != null) {
                                reservationNumber = reservation.getReservationNumber();
                            } else {
                                reservationNumber = null;
                            }
                            if (resortDetailViewModel2.isTheSameReservation(reservationNumber)) {
                                ResortDetailViewModel resortDetailViewModel7 = this.this$0;
                                Object data2 = ((Result.Success) result).getData();
                                ResortReservationModel resortReservationModel9 = (ResortReservationModel) data2;
                                resortReservationModel = this.this$0.resortReservationModel;
                                if (resortReservationModel != null) {
                                    isWaitingRoomServiceResponse = resortReservationModel.getIsWaitingRoomServiceResponse();
                                } else {
                                    isWaitingRoomServiceResponse = false;
                                }
                                resortReservationModel9.setWaitingRoomServiceResponse(isWaitingRoomServiceResponse);
                                resortDetailViewModel7.resortReservationModel = (ResortReservationModel) data2;
                                resortDetailViewModel3 = this.this$0;
                                resortReservationModel2 = resortDetailViewModel3.resortReservationModel;
                                if (resortReservationModel2 != null || (reservation3 = resortReservationModel2.getReservation()) == null || (facilityId = reservation3.getFacilityId()) == null || (listSplit$default = StringsKt.split$default(facilityId, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
                                    str = null;
                                } else {
                                    str = (String) CollectionsKt.first(listSplit$default);
                                }
                                resortReservationModel3 = this.this$0.resortReservationModel;
                                if (resortReservationModel3 != null) {
                                    reservation2 = resortReservationModel3.getReservation();
                                } else {
                                    reservation2 = null;
                                }
                                resortImageUrl = this.this$0.getResortImageUrl();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                                this.Z$0 = z2;
                                this.label = 3;
                                if (resortDetailViewModel3.getCountdownConfiguration(str, reservation2, resortImageUrl, this) != coroutine_suspended) {
                                    result2 = result;
                                    z3 = z2;
                                    resortDetailViewModel4 = this.this$0;
                                    resortReservationModel4 = resortDetailViewModel4.resortReservationModel;
                                    if (resortReservationModel4 != null) {
                                        finderItem = resortReservationModel4.getFinderItem();
                                    } else {
                                        finderItem = null;
                                    }
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                    this.Z$0 = z3;
                                    this.label = 4;
                                    if (resortDetailViewModel4.getTabsConfiguration(finderItem, this) == coroutine_suspended) {
                                        resortReservationModel5 = this.this$0.resortReservationModel;
                                        if (resortReservationModel5 != null) {
                                            resortDetailViewModel5 = this.this$0;
                                            reservation4 = resortReservationModel5.getReservation();
                                            if (reservation4 != null) {
                                                if (resortReservationModel5.isResortIsDisneyOwned()) {
                                                    SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils3 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                    facilityId2 = reservation4.getFacilityId();
                                                    if (facilityId2 != null) {
                                                        str2 = null;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils3, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                                } else {
                                                    SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils4 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                    facilityId2 = reservation4.getFacilityId();
                                                    if (facilityId2 != null) {
                                                        str2 = null;
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils4, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                                }
                                            }
                                        }
                                    }
                                }
                                return coroutine_suspended;
                            }
                        } else {
                            if (!(result instanceof Result.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.this$0.getReservationById();
                        }
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        z3 = this.Z$0;
                        result2 = (Result) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        resortDetailViewModel4 = this.this$0;
                        resortReservationModel4 = resortDetailViewModel4.resortReservationModel;
                        if (resortReservationModel4 != null) {
                            finderItem = resortReservationModel4.getFinderItem();
                        } else {
                            finderItem = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                        this.Z$0 = z3;
                        this.label = 4;
                        if (resortDetailViewModel4.getTabsConfiguration(finderItem, this) == coroutine_suspended) {
                            resortReservationModel5 = this.this$0.resortReservationModel;
                            if (resortReservationModel5 != null) {
                                resortDetailViewModel5 = this.this$0;
                                reservation4 = resortReservationModel5.getReservation();
                                if (reservation4 != null) {
                                    if (resortReservationModel5.isResortIsDisneyOwned()) {
                                        SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils5 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                        facilityId2 = reservation4.getFacilityId();
                                        if (facilityId2 != null) {
                                            str2 = null;
                                        } else {
                                            str2 = null;
                                        }
                                        SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils5, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                    } else {
                                        SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils6 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                        facilityId2 = reservation4.getFacilityId();
                                        if (facilityId2 != null) {
                                            str2 = null;
                                        } else {
                                            str2 = null;
                                        }
                                        SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils6, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 4) {
                        z3 = this.Z$0;
                        result2 = (Result) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        resortReservationModel5 = this.this$0.resortReservationModel;
                        if (resortReservationModel5 != null) {
                            resortDetailViewModel5 = this.this$0;
                            reservation4 = resortReservationModel5.getReservation();
                            if (reservation4 != null) {
                                if (resortReservationModel5.isResortIsDisneyOwned() || !resortDetailViewModel5.accessManager.currentUserHasMagicBandAccess(reservation4)) {
                                    SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils7 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                    facilityId2 = reservation4.getFacilityId();
                                    if (facilityId2 != null || (listSplit$default2 = StringsKt.split$default(facilityId2, new String[]{";"}, false, 0, 6, (Object) null)) == null) {
                                        str2 = null;
                                    } else {
                                        str2 = (String) CollectionsKt.first(listSplit$default2);
                                    }
                                    SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils7, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                } else {
                                    String reservationNumber2 = reservation4.getReservationNumber();
                                    Intrinsics.checkNotNullExpressionValue(reservationNumber2, "getReservationNumber(...)");
                                    String facilityId3 = reservation4.getFacilityId();
                                    Intrinsics.checkNotNullExpressionValue(facilityId3, "getFacilityId(...)");
                                    String str4 = (String) CollectionsKt.first(StringsKt.split$default(facilityId3, new String[]{";"}, false, 0, 6, (Object) null));
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(resortReservationModel5);
                                    this.L$2 = reservation4;
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(reservation4);
                                    this.Z$0 = z3;
                                    this.I$0 = 0;
                                    this.I$1 = 0;
                                    this.label = 5;
                                }
                            }
                        }
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                this.this$0.resortUIManager.updateOlciEligibilityItinerary(this.this$0.resortReservationModel);
                this.this$0.getResortActivityEventsLiveData().setValue(ActivityEvents.OnDismissLoading.INSTANCE);
                r0 r0Var2 = this.this$0.resortActivityStatesMutableLiveData;
                resortReservationModel6 = this.this$0.resortReservationModel;
                if ((resortReservationModel6 == null && !resortReservationModel6.getIsCheckOutToggleON()) || ((resortReservationModel7 = this.this$0.resortReservationModel) != null && resortReservationModel7.isDTREnable())) {
                }
                r0Var2.setValue(new ActivityStates.OnHideError(z4));
                this.this$0.setRoomDetails(null);
                this.this$0.resortStatesMutableLiveData.setValue(new ResortStates.LoadedState(this.this$0.tabSelectedIndex, this.this$0.resortReservationModel, this.this$0.getResortImageUrl()));
                return Unit.INSTANCE;
                resortDetailViewModel.reservationNumber = (String) objValidateReservationPrioritization;
                z2 = z;
                ResortUIManager resortUIManager2 = this.this$0.resortUIManager;
                String str5 = this.this$0.reservationNumber;
                this.L$0 = null;
                this.Z$0 = z2;
                this.label = 2;
                objFetchReservationDetails$default = ResortUIManager.fetchReservationDetails$default(resortUIManager2, str5, false, this, 2, null);
                if (objFetchReservationDetails$default == coroutine_suspended) {
                    result = (Result) objFetchReservationDetails$default;
                    if (result instanceof Result.Success) {
                        resortDetailViewModel2 = this.this$0;
                        reservation = ((ResortReservationModel) ((Result.Success) result).getData()).getReservation();
                        if (reservation != null) {
                            reservationNumber = reservation.getReservationNumber();
                        } else {
                            reservationNumber = null;
                        }
                        if (resortDetailViewModel2.isTheSameReservation(reservationNumber)) {
                            ResortDetailViewModel resortDetailViewModel8 = this.this$0;
                            Object data3 = ((Result.Success) result).getData();
                            ResortReservationModel resortReservationModel10 = (ResortReservationModel) data3;
                            resortReservationModel = this.this$0.resortReservationModel;
                            if (resortReservationModel != null) {
                                isWaitingRoomServiceResponse = resortReservationModel.getIsWaitingRoomServiceResponse();
                            } else {
                                isWaitingRoomServiceResponse = false;
                            }
                            resortReservationModel10.setWaitingRoomServiceResponse(isWaitingRoomServiceResponse);
                            resortDetailViewModel8.resortReservationModel = (ResortReservationModel) data3;
                            resortDetailViewModel3 = this.this$0;
                            resortReservationModel2 = resortDetailViewModel3.resortReservationModel;
                            if (resortReservationModel2 != null) {
                                str = null;
                            } else {
                                str = null;
                            }
                            resortReservationModel3 = this.this$0.resortReservationModel;
                            if (resortReservationModel3 != null) {
                                reservation2 = resortReservationModel3.getReservation();
                            } else {
                                reservation2 = null;
                            }
                            resortImageUrl = this.this$0.getResortImageUrl();
                            this.L$0 = SpillingKt.nullOutSpilledVariable(result);
                            this.Z$0 = z2;
                            this.label = 3;
                            if (resortDetailViewModel3.getCountdownConfiguration(str, reservation2, resortImageUrl, this) != coroutine_suspended) {
                                result2 = result;
                                z3 = z2;
                                resortDetailViewModel4 = this.this$0;
                                resortReservationModel4 = resortDetailViewModel4.resortReservationModel;
                                if (resortReservationModel4 != null) {
                                    finderItem = resortReservationModel4.getFinderItem();
                                } else {
                                    finderItem = null;
                                }
                                this.L$0 = SpillingKt.nullOutSpilledVariable(result2);
                                this.Z$0 = z3;
                                this.label = 4;
                                if (resortDetailViewModel4.getTabsConfiguration(finderItem, this) == coroutine_suspended) {
                                    resortReservationModel5 = this.this$0.resortReservationModel;
                                    if (resortReservationModel5 != null) {
                                        resortDetailViewModel5 = this.this$0;
                                        reservation4 = resortReservationModel5.getReservation();
                                        if (reservation4 != null) {
                                            if (resortReservationModel5.isResortIsDisneyOwned()) {
                                                SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils8 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                facilityId2 = reservation4.getFacilityId();
                                                if (facilityId2 != null) {
                                                    str2 = null;
                                                } else {
                                                    str2 = null;
                                                }
                                                SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils8, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                            } else {
                                                SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils9 = resortDetailViewModel5.selfEncodeAnalyticsUtils;
                                                facilityId2 = reservation4.getFacilityId();
                                                if (facilityId2 != null) {
                                                    str2 = null;
                                                } else {
                                                    str2 = null;
                                                }
                                                SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils9, str2, reservation4.getReservationNumber(), null, resortDetailViewModel5.selectErrorMessage(reservation4, resortReservationModel5), EligibilityTrack.ELIGIBILITY_ERROR, 4, null);
                                            }
                                        }
                                    }
                                    this.this$0.resortUIManager.updateOlciEligibilityItinerary(this.this$0.resortReservationModel);
                                    this.this$0.getResortActivityEventsLiveData().setValue(ActivityEvents.OnDismissLoading.INSTANCE);
                                    r0 r0Var3 = this.this$0.resortActivityStatesMutableLiveData;
                                    resortReservationModel6 = this.this$0.resortReservationModel;
                                    if (resortReservationModel6 == null) {
                                    }
                                    r0Var3.setValue(new ActivityStates.OnHideError(z4));
                                    this.this$0.setRoomDetails(null);
                                    this.this$0.resortStatesMutableLiveData.setValue(new ResortStates.LoadedState(this.this$0.tabSelectedIndex, this.this$0.resortReservationModel, this.this$0.getResortImageUrl()));
                                }
                            }
                        }
                    } else {
                        if (!(result instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.this$0.getReservationById();
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e) {
                ResortDetailViewModel.trackReservationDetailsError$default(this.this$0, ResortDetailViewModel.RR6_CODE, "Failed to retrieve Reservation: " + e.getMessage(), null, this.this$0.reservationNumber, 4, null);
                new ActivityStates.OnError(false, false, false, false, 12, null);
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel$validateReservationPrioritization$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel", f = "ResortDetailViewModel.kt", i = {0}, l = {338}, m = "validateReservationPrioritization", n = {"arguments"}, s = {"L$0"}, v = 1)
    static final class C02371 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02371(Continuation<? super C02371> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ResortDetailViewModel.this.validateReservationPrioritization(null, this);
        }
    }

    @Inject
    public ResortDetailViewModel(@NotNull ResortUIManager resortUIManager, @NotNull ResortManager resortManager, @NotNull ResortAnalyticsUtils resortAnalyticsUtils, @NotNull v vVar, @NotNull ResortKeyManager resortKeyManager, @NotNull PreferencesUtils preferencesUtils, @NotNull GetCountdownModel getCountdownModel, @NotNull CommonNewRelicUtils commonNewRelicUtils, @NotNull FolioNewRelicUtils folioNewRelicUtils, @NotNull CountdownAnalyticsUtils countdownAnalyticsUtils, @NotNull SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils, @NotNull DiningPlanNewRelicUtils diningPlanNewRelicUtils, @NotNull CommonsManager commonsManager, @NotNull SelfEncodingRepository selfEncodingRepository, @NotNull DateTimeUtils dateTimeUtils, @NotNull AccessManager accessManager, @NotNull GetResortAvailableTabs getResortAvailableTabs) {
        Intrinsics.checkNotNullParameter(resortUIManager, "resortUIManager");
        Intrinsics.checkNotNullParameter(resortManager, "resortManager");
        Intrinsics.checkNotNullParameter(resortAnalyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(resortKeyManager, "resortKeyManager");
        Intrinsics.checkNotNullParameter(preferencesUtils, "preferencesUtils");
        Intrinsics.checkNotNullParameter(getCountdownModel, "countdownModel");
        Intrinsics.checkNotNullParameter(commonNewRelicUtils, "commonNewRelicUtils");
        Intrinsics.checkNotNullParameter(folioNewRelicUtils, "folioNewRelicUtils");
        Intrinsics.checkNotNullParameter(countdownAnalyticsUtils, "countdownNewRelicUtils");
        Intrinsics.checkNotNullParameter(selfEncodeAnalyticsUtils, "selfEncodeAnalyticsUtils");
        Intrinsics.checkNotNullParameter(diningPlanNewRelicUtils, "diningPlanNewRelicUtils");
        Intrinsics.checkNotNullParameter(commonsManager, "commonsManager");
        Intrinsics.checkNotNullParameter(selfEncodingRepository, "selfEncodingRepository");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        Intrinsics.checkNotNullParameter(getResortAvailableTabs, "availableTabsUseCase");
        this.resortUIManager = resortUIManager;
        this.resortManager = resortManager;
        this.analyticsUtils = resortAnalyticsUtils;
        this.reachabilityMonitor = vVar;
        this.resortKeyManager = resortKeyManager;
        this.preferencesUtils = preferencesUtils;
        this.countdownModel = getCountdownModel;
        this.commonNewRelicUtils = commonNewRelicUtils;
        this.folioNewRelicUtils = folioNewRelicUtils;
        this.countdownNewRelicUtils = countdownAnalyticsUtils;
        this.selfEncodeAnalyticsUtils = selfEncodeAnalyticsUtils;
        this.diningPlanNewRelicUtils = diningPlanNewRelicUtils;
        this.commonsManager = commonsManager;
        this.selfEncodingRepository = selfEncodingRepository;
        this.dateTimeUtils = dateTimeUtils;
        this.accessManager = accessManager;
        this.availableTabsUseCase = getResortAvailableTabs;
        this.countdownStatesMutableLiveData = new r0<>();
        this.resortActivityStatesMutableLiveData = new r0<>();
        this.resortStatesMutableLiveData = new r0<>();
        this.reservationStatesMutableLiveData = new r0<>();
        this.resortActivityEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.reservationEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyResumeFromStackedDetailScreen() {
        ResortReservationModel resortReservationModel;
        getResortActivityEventsLiveData().setValue(ActivityEvents.OnDismissLoading.INSTANCE);
        r0<ActivityStates> r0Var = this.resortActivityStatesMutableLiveData;
        ResortReservationModel resortReservationModel2 = this.resortReservationModel;
        boolean z = true;
        if ((resortReservationModel2 == null || resortReservationModel2.getIsCheckOutToggleON()) && ((resortReservationModel = this.resortReservationModel) == null || !resortReservationModel.isDTREnable())) {
            z = false;
        }
        r0Var.setValue(new ActivityStates.OnHideError(z));
    }

    private final void clearMapNavigationState() {
        if (this.reservationStatesMutableLiveData.getValue() instanceof ReservationStates.OnShowMapView) {
            this.reservationStatesMutableLiveData.setValue((Object) null);
        }
    }

    private final void facilityInfoRetrieved(x finderItem, String reservationNumber) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(finderItem, reservationNumber, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getReservationById() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02301(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getResortImageUrl() {
        x finderItem;
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel == null || (finderItem = resortReservationModel.getFinderItem()) == null) {
            return null;
        }
        return finderItem.getLargeImageUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSelfEncodeEligibility(String str, String str2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02311 c02311;
        if (continuation instanceof C02311) {
            c02311 = (C02311) continuation;
            int i = c02311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02311.label = i - Integer.MIN_VALUE;
            } else {
                c02311 = new C02311(continuation);
            }
        } else {
            c02311 = new C02311(continuation);
        }
        Object objEncodeEligibilityAsync = c02311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objEncodeEligibilityAsync);
            SelfEncodingRepository selfEncodingRepository = this.selfEncodingRepository;
            ResortReservationModel resortReservationModel = this.resortReservationModel;
            ResortItem reservation = resortReservationModel != null ? resortReservationModel.getReservation() : null;
            c02311.L$0 = str;
            c02311.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            c02311.label = 1;
            objEncodeEligibilityAsync = selfEncodingRepository.encodeEligibilityAsync(str, str2, reservation, c02311);
            if (objEncodeEligibilityAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c02311.L$0;
            ResultKt.throwOnFailure(objEncodeEligibilityAsync);
        }
        com.disney.wdpro.eservices_ui.resort.utils.Result result = (com.disney.wdpro.eservices_ui.resort.utils.Result) objEncodeEligibilityAsync;
        if (result instanceof com.disney.wdpro.eservices_ui.resort.utils.Result.Success) {
            ResortReservationModel resortReservationModel2 = this.resortReservationModel;
            if (resortReservationModel2 != null) {
                resortReservationModel2.updateSelfEncodeEligibility(((SelfEncodeEligibleResponse) ((com.disney.wdpro.eservices_ui.resort.utils.Result.Success) result).getData()).getSelfEncodeEligible());
            }
            SelfEncodeEligibleResponse selfEncodeEligibleResponse = (SelfEncodeEligibleResponse) ((com.disney.wdpro.eservices_ui.resort.utils.Result.Success) result).getData();
            this.selfEncodeModel = selfEncodeEligibleResponse;
            if (Intrinsics.areEqual(selfEncodeEligibleResponse != null ? selfEncodeEligibleResponse.getSelfEncodeBannerStatus() : null, SELF_ENCODE_DISMISS_STATE)) {
                this.preferencesUtils.saveBannerValue(str, false);
            }
        } else {
            if (!(result instanceof com.disney.wdpro.eservices_ui.resort.utils.Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            ResortReservationModel resortReservationModel3 = this.resortReservationModel;
            if (resortReservationModel3 != null) {
                resortReservationModel3.updateSelfEncodeEligibility(false);
            }
            trackReservationDetailsError$default(this, SE_CODE, SE_MESSAGE, this.resortReservationModel, null, 8, null);
            this.selfEncodeModel = new SelfEncodeEligibleResponse(false, SELF_ENCODE_HIDE_STATE, null);
        }
        return Unit.INSTANCE;
    }

    private final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFatalServiceError(Throwable throwable) {
        return throwable != null && (throwable instanceof i0) && ((i0) throwable).getStatusCode() == 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isTheSameReservation(String reservationNumber) {
        return Intrinsics.areEqual(normalizeReservationNumber(this.reservationNumber), normalizeReservationNumber(reservationNumber));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void loadReservationDetails$default(ResortDetailViewModel resortDetailViewModel, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = true;
        }
        resortDetailViewModel.loadReservationDetails(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void logEligibilityCriteriaEvents() throws NoWhenBranchMatchedException {
        ResortItem reservation;
        ResortItem reservation2;
        String facilityId;
        List listSplit$default;
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null) {
            this.folioNewRelicUtils.logFolioEligibilityCriteria(resortReservationModel.getReservation(), resortReservationModel.isResortIsDisneyOwned());
            this.diningPlanNewRelicUtils.logDineCTAEligibilityCriteria(resortReservationModel.getReservation(), resortReservationModel.isResortIsDisneyOwned());
        }
        SelfEncodeEligibleResponse selfEncodeEligibleResponse = this.selfEncodeModel;
        if (selfEncodeEligibleResponse != null) {
            SelfEncodeAnalyticsUtils selfEncodeAnalyticsUtils = this.selfEncodeAnalyticsUtils;
            ResortReservationModel resortReservationModel2 = this.resortReservationModel;
            String reservationNumber = null;
            String str = (resortReservationModel2 == null || (reservation2 = resortReservationModel2.getReservation()) == null || (facilityId = reservation2.getFacilityId()) == null || (listSplit$default = StringsKt.split$default(facilityId, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.first(listSplit$default);
            ResortReservationModel resortReservationModel3 = this.resortReservationModel;
            if (resortReservationModel3 != null && (reservation = resortReservationModel3.getReservation()) != null) {
                reservationNumber = reservation.getReservationNumber();
            }
            SelfEncodeAnalyticsUtils.logSelfEncodeEligibilityCriteria$default(selfEncodeAnalyticsUtils, str, reservationNumber, selfEncodeEligibleResponse, null, EligibilityTrack.ELIGIBILITY_CRITERIA, 8, null);
        }
    }

    private final String normalizeReservationNumber(String reservationNumber) {
        String strSubstringBefore$default;
        String string;
        if (reservationNumber == null || (strSubstringBefore$default = StringsKt.substringBefore$default(reservationNumber, ';', (String) null, 2, (Object) null)) == null || (string = StringsKt.trim(strSubstringBefore$default).toString()) == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    private final void notifyFirstTapRetry() {
        Iterator it = this.preferencesUtils.getListFirstTapInfoRetry().iterator();
        while (it.hasNext()) {
            this.resortKeyManager.firstTap((FirstTapInfo) it.next());
        }
    }

    public static /* synthetic */ void onBackPressed$default(ResortDetailViewModel resortDetailViewModel, Fragment fragment, int i, Object obj) {
        if ((i & 1) != 0) {
            fragment = null;
        }
        resortDetailViewModel.onBackPressed(fragment);
    }

    private final void onEarliestReservationRetrieved() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02331(null), 3, (Object) null);
    }

    private final void pushReservationInfoGoTo(PushReservationInfo pushReservationInfo) {
        Object onError;
        r0<ActivityStates> r0Var = this.resortActivityStatesMutableLiveData;
        String travelPlanSegmentId = pushReservationInfo.getTravelPlanSegmentId();
        if (travelPlanSegmentId == null || travelPlanSegmentId.length() == 0) {
            trackReservationDetailsError$default(this, PN_CODE, PN_MESSAGE, null, null, 12, null);
            onError = new ActivityStates.OnError(false, false, false, false, 12, null);
        } else {
            this.resortUIManager.invalidateCache();
            onError = new ActivityStates.ShowResortDetails(pushReservationInfo.getTravelPlanSegmentId(), false, 2, null);
        }
        r0Var.setValue(onError);
    }

    private final void register(StickyEventBus bus) {
        bus.register(this);
    }

    private final void resetToLoadingStates() {
        this.reservationStatesMutableLiveData.setValue(ReservationStates.LoadingState.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String selectErrorMessage(ResortItem resortItem, ResortReservationModel reservationModel) {
        if (!reservationModel.isResortIsDisneyOwned()) {
            return EligibilityError.DISNEY_OWN.getErrorMessage();
        }
        if (this.accessManager.isCurrentGuestPartOfReservation(resortItem.getAccommodations())) {
            return EligibilityError.FUTURE_RES.getErrorMessage();
        }
        StringBuilder sb = new StringBuilder(EligibilityError.PART_OF_RESERVATION.getErrorMessage());
        if (this.accessManager.isGuestManaged(resortItem)) {
            sb.append(EligibilityError.GUEST_MANAGER.getErrorMessage());
        } else {
            sb.append(EligibilityError.GUEST_NOT_MANAGER.getErrorMessage());
        }
        String string = sb.toString();
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldResumeWithCachedReservationSnapshot() {
        ResortItem reservation;
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null) {
            return isTheSameReservation((resortReservationModel == null || (reservation = resortReservationModel.getReservation()) == null) ? null : reservation.getReservationNumber());
        }
        return false;
    }

    private final ActivityStates.OnShowServiceErrorWithRetry showServiceErrorBannerWithRetry() {
        ActivityStates.OnShowServiceErrorWithRetry onShowServiceErrorWithRetry = new ActivityStates.OnShowServiceErrorWithRetry(new p.d() { // from class: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel.showServiceErrorBannerWithRetry.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                ReservationEvents.OnRetryShowRoomNumber onRetryShowRoomNumber = ReservationEvents.OnRetryShowRoomNumber.INSTANCE;
            }
        });
        trackReservationDetailsError$default(this, RD3_CODE, RD3_MESSAGE, this.resortReservationModel, null, 8, null);
        return onShowServiceErrorWithRetry;
    }

    private final void startNetworkMonitoring() {
        this.reachabilityMonitor.z();
    }

    private final void stopNetworkMonitoring() {
        this.reachabilityMonitor.A();
    }

    private final void trackReservationDetailsError(String errorCode, String errorMessage, ResortReservationModel resortReservationModel, String reservationNumber) {
        ResortItem reservation;
        CommonNewRelicUtils commonNewRelicUtils = this.commonNewRelicUtils;
        List accommodations = null;
        ResortItem reservation2 = resortReservationModel != null ? resortReservationModel.getReservation() : null;
        Boolean boolValueOf = resortReservationModel != null ? Boolean.valueOf(resortReservationModel.isResortIsDisneyOwned()) : null;
        AccessManager accessManager = this.accessManager;
        if (resortReservationModel != null && (reservation = resortReservationModel.getReservation()) != null) {
            accommodations = reservation.getAccommodations();
        }
        commonNewRelicUtils.trackReservationDetailsError(reservationNumber, reservation2, boolValueOf, Boolean.valueOf(accessManager.isCurrentGuestPartOfReservation(accommodations)), resortReservationModel != null && resortReservationModel.isDTREnable(), errorCode, errorMessage);
    }

    static /* synthetic */ void trackReservationDetailsError$default(ResortDetailViewModel resortDetailViewModel, String str, String str2, ResortReservationModel resortReservationModel, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            resortReservationModel = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        resortDetailViewModel.trackReservationDetailsError(str, str2, resortReservationModel, str3);
    }

    private final void unregister(StickyEventBus bus) {
        bus.unregister(this);
    }

    public final void clear(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        resetToLoadingStates();
        unregister(bus);
        stopNetworkMonitoring();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getCountdownConfiguration(@Nullable String str, @Nullable ResortItem resortItem, @Nullable String str2, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C02291 c02291;
        if (continuation instanceof C02291) {
            c02291 = (C02291) continuation;
            int i = c02291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02291.label = i - Integer.MIN_VALUE;
            } else {
                c02291 = new C02291(continuation);
            }
        } else {
            c02291 = new C02291(continuation);
        }
        Object objCall = c02291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCall);
            GetCountdownModel getCountdownModel = this.countdownModel;
            c02291.L$0 = str;
            c02291.L$1 = resortItem;
            c02291.L$2 = str2;
            c02291.label = 1;
            objCall = getCountdownModel.call(c02291);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02291.L$2;
            resortItem = (ResortItem) c02291.L$1;
            str = (String) c02291.L$0;
            ResultKt.throwOnFailure(objCall);
        }
        String str3 = str2;
        com.disney.wdpro.eservices_ui.resort.utils.Result result = (com.disney.wdpro.eservices_ui.resort.utils.Result) objCall;
        if (result instanceof com.disney.wdpro.eservices_ui.resort.utils.Result.Success) {
            Object obj = null;
            Date startDateTime = resortItem != null ? resortItem.getStartDateTime() : null;
            Intrinsics.checkNotNull(startDateTime);
            Date serverToGMT = DatesUtilsKt.formatServerToGMT(startDateTime);
            r0<CountdownStates> r0Var = this.countdownStatesMutableLiveData;
            com.disney.wdpro.eservices_ui.resort.utils.Result.Success success = (com.disney.wdpro.eservices_ui.resort.utils.Result.Success) result;
            CountdownModel countdownModel = (CountdownModel) success.getData();
            ArrayList<String> disabledResorts = ((CountdownModel) success.getData()).getDisabledResorts();
            boolean zContains = disabledResorts != null ? CollectionsKt.contains(disabledResorts, str) : true;
            for (Object obj2 : ((CountdownModel) success.getData()).getFacilities()) {
                if (Intrinsics.areEqual(((FacilityDetails) obj2).getId(), str)) {
                    obj = obj2;
                    break;
                }
            }
            r0Var.setValue(new CountdownStates.OnSuccess(countdownModel, zContains, (FacilityDetails) obj, serverToGMT, this.dateTimeUtils.isOnGoingReservationToLocale(resortItem), str3));
        } else {
            if (!(result instanceof com.disney.wdpro.eservices_ui.resort.utils.Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.countdownStatesMutableLiveData.setValue(new CountdownStates.OnError(((com.disney.wdpro.eservices_ui.resort.utils.Result.Failure) result).getException(), str3));
            trackReservationDetailsError$default(this, CC_CODE, CC_MESSAGE, this.resortReservationModel, null, 8, null);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final m0<CountdownStates> getCountdownStatesLiveData() {
        return this.countdownStatesMutableLiveData;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<ReservationEvents> getReservationEventsLiveData() {
        return this.reservationEventsMutableLiveData;
    }

    @NotNull
    public final m0<ReservationStates> getReservationStatesLiveData() {
        return this.reservationStatesMutableLiveData;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<ActivityEvents> getResortActivityEventsLiveData() {
        return this.resortActivityEventsMutableLiveData;
    }

    @NotNull
    public final m0<ActivityStates> getResortActivityStatesLiveData() {
        return this.resortActivityStatesMutableLiveData;
    }

    @NotNull
    public final m0<ResortStates> getResortStatesLiveData() {
        return this.resortStatesMutableLiveData;
    }

    @Nullable
    public final RoomDetails getRoomDetails() {
        return this.roomDetails;
    }

    @NotNull
    public String getStickyListenerId() {
        return ResortCheckInActivity.RESORT_DETAILS_ID;
    }

    public final int getTabSelectedIndex() {
        return this.tabSelectedIndex;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getTabsConfiguration(@Nullable x xVar, @NotNull Continuation<? super Unit> continuation) {
        C02321 c02321;
        if (continuation instanceof C02321) {
            c02321 = (C02321) continuation;
            int i = c02321.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02321.label = i - Integer.MIN_VALUE;
            } else {
                c02321 = new C02321(continuation);
            }
        } else {
            c02321 = new C02321(continuation);
        }
        Object objCall = c02321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02321.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCall);
            GetResortAvailableTabs getResortAvailableTabs = this.availableTabsUseCase;
            c02321.L$0 = SpillingKt.nullOutSpilledVariable(xVar);
            c02321.label = 1;
            objCall = getResortAvailableTabs.call(xVar, (Continuation<? super List<? extends ResortReservationTabs>>) c02321);
            if (objCall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCall);
        }
        List<? extends ResortReservationTabs> list = (List) objCall;
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null) {
            resortReservationModel.updateAvailableTabs(list);
        }
        return Unit.INSTANCE;
    }

    public final void init(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        register(bus);
        startNetworkMonitoring();
    }

    public final void loadData(@Nullable Intent intent) {
        Serializable serializableExtra;
        this.intent = intent;
        this.reservationStatesMutableLiveData.setValue(ReservationStates.LoadingState.INSTANCE);
        this.resortActivityStatesMutableLiveData.setValue(ActivityStates.Loading.INSTANCE);
        x xVar = null;
        PushReservationInfo pushReservationInfo = intent != null ? (PushReservationInfo) r60.a.b(intent, PushReservationInfo.class) : null;
        String stringExtra = intent != null ? intent.getStringExtra("reservation_id") : null;
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("resort_reservation_prioritization", false) : false;
        if (intent != null) {
            String str = FinderDetailsActivity.FACILITY_PARAM;
            if (Build.VERSION.SDK_INT >= 33) {
                serializableExtra = intent.getSerializableExtra(str, x.class);
            } else {
                Serializable serializableExtra2 = intent.getSerializableExtra(str);
                serializableExtra = (x) (serializableExtra2 instanceof x ? serializableExtra2 : null);
            }
            xVar = (x) serializableExtra;
        }
        this.finderItem = xVar;
        if (intent != null && intent.getBooleanExtra(ResortReservationDetailsActivity.CLEAR_CACHE_ITINERARY_RES_DETAILS, false)) {
            this.resortUIManager.invalidateCache();
        }
        if (intent != null && intent.hasExtra(ResortReservationDetailsActivity.IS_FOLIO_PARAM)) {
            this.resortActivityStatesMutableLiveData.setValue(new ActivityStates.ShowFolioScreen(stringExtra));
            return;
        }
        if (stringExtra != null && stringExtra.length() != 0) {
            this.resortActivityStatesMutableLiveData.setValue(new ActivityStates.ShowResortDetails(stringExtra, booleanExtra));
            return;
        }
        x xVar2 = this.finderItem;
        if (xVar2 != null) {
            facilityInfoRetrieved(xVar2, stringExtra);
        } else if (pushReservationInfo != null) {
            pushReservationInfoGoTo(pushReservationInfo);
        } else {
            onEarliestReservationRetrieved();
            this.analyticsUtils.trackDeepLinkAction();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void loadReservationDetails(boolean logEligibilityEvents) throws NoWhenBranchMatchedException {
        ResortItem reservation;
        String reservationNumber;
        if (logEligibilityEvents) {
            logEligibilityCriteriaEvents();
        }
        r0<ReservationStates> r0Var = this.reservationStatesMutableLiveData;
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        r0Var.setValue(new ReservationStates.LoadedState(resortReservationModel, this.selfEncodeModel, (resortReservationModel == null || (reservation = resortReservationModel.getReservation()) == null || (reservationNumber = reservation.getReservationNumber()) == null) ? false : this.preferencesUtils.isBannerSetByReservation(reservationNumber)));
    }

    public final void logCountdownClockErrorEvents(@NotNull String eventName, @Nullable Object eventMsg) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null) {
            this.countdownNewRelicUtils.trackCountdownError(resortReservationModel.getReservation(), eventName, eventMsg);
        }
    }

    public final void markSkipSetDataOnResume() {
        this.skipNextSetDataOnResume = true;
    }

    public final void onBackPressed(@Nullable Fragment fragment) {
        DismissFragmentListener dismissFragmentListener = fragment instanceof DismissFragmentListener ? (DismissFragmentListener) fragment : null;
        if (dismissFragmentListener != null) {
            dismissFragmentListener.onBackPressed();
        }
        bn.a aVar = fragment instanceof bn.a ? (bn.a) fragment : null;
        if (aVar == null || !aVar.onBackPressed()) {
            this.resortActivityEventsMutableLiveData.setValue(fragment == null ? ActivityEvents.OnClose.INSTANCE : ActivityEvents.OnDismissSuper.INSTANCE);
        }
    }

    public final void onDismissLoading() {
        this.resortActivityEventsMutableLiveData.setValue(ActivityEvents.OnDismissLoading.INSTANCE);
    }

    @Subscribe
    public final void onFindOnMapReservationEvent(@Nullable FindResortOnMapCTA.FindResortOnMapEvent event) {
        this.reservationStatesMutableLiveData.setValue(ReservationStates.OnShowMapView.INSTANCE);
    }

    @Subscribe
    public final void onFirstTap(@NotNull ResortKeyManager.FirstTapEvent event) {
        String doorId;
        Detail detail;
        DeviceIdentifier deviceIdentifier;
        String stringExtra;
        Detail detail2;
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.isSuccess()) {
            FirstTapInfo firstTapInfo = (FirstTapInfo) event.getPayload();
            String str = "";
            if (firstTapInfo == null || (detail2 = firstTapInfo.getDetail()) == null || (doorId = detail2.getDoorId()) == null) {
                doorId = "";
            }
            PreferencesUtils preferencesUtils = this.preferencesUtils;
            Intent intent = this.intent;
            if (intent != null && (stringExtra = intent.getStringExtra("reservation_id")) != null) {
                str = stringExtra;
            }
            preferencesUtils.saveFirstTapNotificationSent(str, doorId);
            this.preferencesUtils.removeFirstTapInfoRetry(doorId);
            CommonNewRelicUtils commonNewRelicUtils = this.commonNewRelicUtils;
            String firstTapDateTime = null;
            String reservationNumber = firstTapInfo != null ? firstTapInfo.getReservationNumber() : null;
            String value = (firstTapInfo == null || (deviceIdentifier = firstTapInfo.getDeviceIdentifier()) == null) ? null : deviceIdentifier.getValue();
            if (firstTapInfo != null && (detail = firstTapInfo.getDetail()) != null) {
                firstTapDateTime = detail.getFirstTapDateTime();
            }
            commonNewRelicUtils.trackFirstTap(reservationNumber, doorId, value, firstTapDateTime);
        }
    }

    public final void onMapNavigationStarted() {
        clearMapNavigationState();
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(@NotNull v.c event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        if (event.a() == null || !event.a().b()) {
            return;
        }
        notifyFirstTapRetry();
    }

    public final void onPhoneNumberClicked(@NotNull String phoneNumber, boolean hasTelephony) {
        Intrinsics.checkNotNullParameter(phoneNumber, CallDialogFragment.PHONE_NUMBER_ARGS);
        this.resortActivityEventsMutableLiveData.setValue(new ActivityEvents.OnPhoneNumberClicked(hasTelephony, phoneNumber));
    }

    @Subscribe
    public final void onRoomDetailsRetrieved(@NotNull CommonsManager.RoomDetailsEvent event) {
        Object objShowServiceErrorBannerWithRetry;
        String localizedMessage;
        Object onRoomDetailsReceived;
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        r0<ReservationStates> r0Var = this.reservationStatesMutableLiveData;
        if (event.isSuccess()) {
            onRoomDetailsReceived = new ReservationStates.OnRoomDetailsReceived((RoomDetails) event.getPayload());
        } else {
            r0<ActivityStates> r0Var2 = this.resortActivityStatesMutableLiveData;
            if (!hasNetworkConnection()) {
                objShowServiceErrorBannerWithRetry = ActivityStates.OnShowNetworkError.INSTANCE;
                trackReservationDetailsError$default(this, RD1_CODE, RD1_MESSAGE, this.resortReservationModel, null, 8, null);
                Unit unit = Unit.INSTANCE;
            } else if (event.getThrowable() == null || (localizedMessage = event.getThrowable().getLocalizedMessage()) == null || !StringsKt.contains$default(localizedMessage, "404", false, 2, (Object) null)) {
                objShowServiceErrorBannerWithRetry = showServiceErrorBannerWithRetry();
            } else {
                objShowServiceErrorBannerWithRetry = new ActivityStates.OnError(false, true, false, false, 12, null);
                trackReservationDetailsError$default(this, "RD2 404", RD2_MESSAGE, this.resortReservationModel, null, 8, null);
                Unit unit2 = Unit.INSTANCE;
            }
            r0Var2.setValue(objShowServiceErrorBannerWithRetry);
            onRoomDetailsReceived = ReservationStates.OnShowEmptyRoomCell.INSTANCE;
        }
        r0Var.setValue(onRoomDetailsReceived);
    }

    public final void onSaveInstanceState(@NotNull Bundle outState, @Nullable RecyclerView.q layoutManager) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (layoutManager != null) {
            outState.putParcelable(LIST_STATE, layoutManager.onSaveInstanceState());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.ResortRoomNumberAdapter.ResortRoomNumberListener
    public void onSeeRoomNumberTap() {
        ResortReservationModel resortReservationModel = this.resortReservationModel;
        if (resortReservationModel != null) {
            ResortItem reservation = resortReservationModel != null ? resortReservationModel.getReservation() : null;
            CommonsManager.fetchRoomDetails$default(this.commonsManager, reservation != null ? reservation.getReservationNumber() : null, reservation != null ? reservation.getFacilityId() : null, (String) null, 4, (Object) null);
            this.analyticsUtils.trackShowRoomNumberCTAButtonClicked();
        }
    }

    public final void onShowLoading() {
        this.resortActivityStatesMutableLiveData.setValue(ActivityStates.Loading.INSTANCE);
    }

    public final void onTabSelected() {
        if (this.resortReservationModel == null) {
            return;
        }
        loadReservationDetails$default(this, false, 1, null);
        ResortAnalyticsUtils resortAnalyticsUtils = this.analyticsUtils;
        String simpleName = ResortDetailViewModel.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        resortAnalyticsUtils.trackReservationState(simpleName, this.resortReservationModel);
    }

    public final void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState == null || !savedInstanceState.containsKey(LIST_STATE)) {
            return;
        }
        Parcelable parcelable = Build.VERSION.SDK_INT >= 33 ? (Parcelable) savedInstanceState.getParcelable(LIST_STATE, Parcelable.class) : savedInstanceState.getParcelable(LIST_STATE);
        if (parcelable != null) {
            this.reservationStatesMutableLiveData.setValue(new ReservationStates.OnViewStateRestore(parcelable));
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.WelcomeMomentListener
    public void onWelcomeMomentEnabled() {
        this.reservationStatesMutableLiveData.setValue(ReservationStates.OnNotifyWelcomeMoment.INSTANCE);
    }

    public final void reloadDtr() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02341(null), 3, (Object) null);
    }

    public final void resumeFromStackedDetailScreen() {
        applyResumeFromStackedDetailScreen();
    }

    public final void setData(@Nullable Bundle arguments) {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C02351(arguments, this, null), 3, (Object) null);
    }

    public final void setIntent(@Nullable Intent intent) {
        this.intent = intent;
    }

    public final void setReservationNumber(@Nullable String reservationNumber) {
        this.reservationNumber = reservationNumber;
    }

    public final void setResortReservationModel(@Nullable ResortReservationModel reservationModel) {
        this.resortReservationModel = reservationModel;
    }

    public final void setRoomDetails(@Nullable RoomDetails roomDetails) {
        this.roomDetails = roomDetails;
    }

    public final void setSelfEncodeEligibleResponse(@NotNull SelfEncodeEligibleResponse selfEncodeEligibleResponse) {
        Intrinsics.checkNotNullParameter(selfEncodeEligibleResponse, "selfEncodeEligibleResponse");
        this.selfEncodeModel = selfEncodeEligibleResponse;
    }

    public final void setTabSelected(int tabSelected) {
        this.tabSelectedIndex = tabSelected;
    }

    public final boolean shouldSkipSetDataOnResume() {
        if (!this.skipNextSetDataOnResume) {
            return false;
        }
        this.skipNextSetDataOnResume = false;
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object validateReservationPrioritization(@Nullable Bundle bundle, @NotNull Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
        C02371 c02371;
        if (continuation instanceof C02371) {
            c02371 = (C02371) continuation;
            int i = c02371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02371.label = i - Integer.MIN_VALUE;
            } else {
                c02371 = new C02371(continuation);
            }
        } else {
            c02371 = new C02371(continuation);
        }
        Object objFetchAllReservations = c02371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02371.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchAllReservations);
            ResortUIManager resortUIManager = this.resortUIManager;
            c02371.L$0 = bundle;
            c02371.label = 1;
            objFetchAllReservations = resortUIManager.fetchAllReservations(c02371);
            if (objFetchAllReservations == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bundle = (Bundle) c02371.L$0;
            ResultKt.throwOnFailure(objFetchAllReservations);
        }
        Result.Success success = (Result) objFetchAllReservations;
        if (!(success instanceof Result.Success)) {
            if (!(success instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            if (bundle != null) {
                return bundle.getString(ResortDetailFragment.RESORT_RESERVATION_NUMBER_PARAM);
            }
            return null;
        }
        ResortItem primaryReservation = this.accessManager.getPrimaryReservation((List) success.getData());
        if (primaryReservation == null) {
            this.resortActivityStatesMutableLiveData.setValue(ActivityStates.NavigateToUri.INSTANCE);
            return "";
        }
        String reservationNumber = primaryReservation.getReservationNumber();
        if (reservationNumber != null) {
            return reservationNumber;
        }
        if (bundle != null) {
            return bundle.getString(ResortDetailFragment.RESORT_RESERVATION_NUMBER_PARAM);
        }
        return null;
    }
}
