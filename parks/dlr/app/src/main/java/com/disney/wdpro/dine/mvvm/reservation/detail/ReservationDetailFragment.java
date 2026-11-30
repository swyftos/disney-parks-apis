package com.disney.wdpro.dine.mvvm.reservation.detail;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ExpandableHeaderRecyclerModel;
import com.disney.wdpro.dine.mvvm.common.adapter.FacilityDetailsDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HeaderWithDescriptionDA;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.dine.mvvm.common.adapter.ReceiptEntryDA;
import com.disney.wdpro.dine.mvvm.common.adapter.TotalPaymentDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductHeaderDA;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductQuantityDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.CreditCardDA;
import com.disney.wdpro.dine.mvvm.common.adapter.reservation.ReservationDateDA;
import com.disney.wdpro.dine.mvvm.common.view.BackKeyListener;
import com.disney.wdpro.dine.mvvm.common.view.DineLineDividerItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.HorizontalMarginItemDecoration;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.RecyclerViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.CakeBannerDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.GenericDineReservationDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailAdapter;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationDetailModelWrapper;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.ReservationPartyDA;
import com.disney.wdpro.dine.mvvm.reservation.detail.adapter.SpecialRequestTypeDA;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailFragmentBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.VistaRadialLoaderDine;
import com.disney.wdpro.dinecheckin.checkin.interactor.CheckInState;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.service.business.dining.DineOrderConfirmation;
import com.disney.wdpro.service.model.dining.DiningItem;
import com.disney.wdpro.service.model.dining.DiningItemsOrder;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u009b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u000b\u0005\u009b\u0001¡\u0001¤\u0001§\u0001ª\u0001\u0018\u0000 ³\u00012\u00020\u00012\u00020\u0002:\u0002³\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\t*\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u000bJ\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b*\u0010%J\u0017\u0010+\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b+\u0010%J\u0017\u0010,\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b,\u0010%J\u0017\u0010-\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b-\u0010%J\u0017\u0010.\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010%J5\u00105\u001a\u00020\u001a2\u0006\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u00102\u001a\u00020\t2\b\b\u0002\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00109\u001a\u00020\u001a2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u001aH\u0002¢\u0006\u0004\b;\u0010\u0004J\u000f\u0010<\u001a\u00020\u001aH\u0002¢\u0006\u0004\b<\u0010\u0004J\u000f\u0010=\u001a\u00020\u001aH\u0002¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u001aH\u0002¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u001aH\u0002¢\u0006\u0004\b?\u0010\u0004J\u0017\u0010A\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bA\u0010%J\u0017\u0010B\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bB\u0010%J\u0017\u0010C\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bE\u0010%J\u0019\u0010G\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u001aH\u0002¢\u0006\u0004\bI\u0010\u0004J\u000f\u0010J\u001a\u00020\u001aH\u0002¢\u0006\u0004\bJ\u0010\u0004J\u000f\u0010K\u001a\u00020\u001aH\u0002¢\u0006\u0004\bK\u0010\u0004J\u0019\u0010M\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020RH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bU\u0010%J\u000f\u0010V\u001a\u00020\u001aH\u0002¢\u0006\u0004\bV\u0010\u0004J\u0017\u0010W\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\"H\u0002¢\u0006\u0004\bW\u0010%J\u001f\u0010X\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u001aH\u0002¢\u0006\u0004\bZ\u0010\u0004J-\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010\\\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010_\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\ba\u0010bJ\u0019\u0010c\u001a\u00020\u001a2\b\u0010_\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bc\u0010dJ)\u0010h\u001a\u00020\u001a2\u0006\u0010e\u001a\u0002072\u0006\u00108\u001a\u0002072\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u001aH\u0016¢\u0006\u0004\bj\u0010\u0004J\u000f\u0010k\u001a\u00020\u001aH\u0016¢\u0006\u0004\bk\u0010\u0004J\u000f\u0010l\u001a\u000203H\u0016¢\u0006\u0004\bl\u0010mR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\"\u0010r\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010y\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R0\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R0\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0082\u0001\u001a\u0006\b\u0089\u0001\u0010\u0084\u0001\"\u0006\b\u008a\u0001\u0010\u0086\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0096\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009a\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0093\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¢\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0018\u0010¥\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010«\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u0017\u0010²\u0001\u001a\u00020n8BX\u0082\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001¨\u0006´\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/BackKeyListener;", "<init>", "()V", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$getMainRecyclerViewItemAnimator$1", "getMainRecyclerViewItemAnimator", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$getMainRecyclerViewItemAnimator$1;", "Landroid/os/Bundle;", "", "getDiningItineraryId", "(Landroid/os/Bundle;)Ljava/lang/String;", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningItem", "(Landroid/os/Bundle;)Lcom/disney/wdpro/service/model/dining/DiningItem;", "getDiningAsset", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "getDiningItemsOrder", "(Landroid/os/Bundle;)Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "getDineOrderConfirmation", "(Landroid/os/Bundle;)Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "getCompletionDeepLink", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "getProcessedCards", "(Landroid/os/Bundle;)Lcom/disney/wdpro/payments/models/ProcessedCards;", "", "mainRecyclerViewSetup", "enableAdapterViews", "disableAdapterViews", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$Initialized;", "state", "onReservationDetailInitializedState", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState$Initialized;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;", "modelWrapper", "onExpandedDetailsState", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailModelWrapper;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;", "expandableHeaderRecyclerModel", "onCollapsedDetailsState", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/ExpandableHeaderRecyclerModel;)V", "onDisplayLoaderToModify", "replaceLoaderWithReservationActions", "onDisplayLoaderToCancel", "showCancellationPrompt", "hideCancellationPrompt", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "title", "message", "", "enableRetry", "showBlueErrorBanner", "(Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;Ljava/lang/String;Ljava/lang/String;Z)V", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "onLoadFailure", "onCancelFailure", "onLoadReservationDetailsFailure", "onLoginDataFailure", "onShowPlaceOrModifyBanner", "reservationDetailModelWrapper", "onExpandAddOnDetails", "onCollapseAddOnDetails", "changeHeaderFragmentTitle", "(Ljava/lang/String;)V", "redirectToGenericPage", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;", "onReservationDetailStateChanged", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailState;)V", "setupReservationDetailsFullScreenVistaLoader", "showFullScreenLoader", "hideFullScreenLoader", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;", "onDineCheckInStateChanged", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/DineCheckInState;)V", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "onCheckInStateChanged", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;)V", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$NotAllowedDialog;", "displayCheckInDistanceDialog", "(Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState$NotAllowedDialog;)V", "updateReservationCheckIn", "hideCheckInSection", "displayCheckInUnavailableSection", "displayCheckInErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "checkLocationPermissions", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "requestCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onDestroyView", "isBackPressHandled", "()Z", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailFragmentBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailFragmentBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "reservationDetailAdapter", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "getReservationDetailAdapter", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;", "setReservationDetailAdapter", "(Lcom/disney/wdpro/dine/mvvm/reservation/detail/adapter/ReservationDetailAdapter;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel;", "reservationDetailViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getReservationDetailViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setReservationDetailViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory", "setCommonActivityViewModelFactory", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "cbCommerceDineDetailManager", "Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "getCbCommerceDineDetailManager", "()Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;", "setCbCommerceDineDetailManager", "(Lcom/disney/wdpro/dine/service/manager/cms/CBCommerceDineDetailManager;)V", "reservationDetailViewModel$delegate", "Lkotlin/Lazy;", "getReservationDetailViewModel", "()Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailViewModel;", "reservationDetailViewModel", "commonActivityViewModel$delegate", "getCommonActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loadFailureErrorBannerListener$1", "loadFailureErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loadFailureErrorBannerListener$1;", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "fadeRecyclerViewItems", "Lcom/disney/wdpro/support/recyclerview/fade/c;", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$cancelErrorBannerListener$1", "cancelErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$cancelErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$fetchReservationErrorBannerListener$1", "fetchReservationErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$fetchReservationErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loadCheckInStateErrorBannerListener$1", "loadCheckInStateErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loadCheckInStateErrorBannerListener$1;", "com/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loginDataFailureErrorBannerListener$1", "loginDataFailureErrorBannerListener", "Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$loginDataFailureErrorBannerListener$1;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "addOnItemDecorator", "Lcom/disney/wdpro/dine/mvvm/common/adapter/addons/AddOnSummaryProductDecorator;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailFragmentBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReservationDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationDetailFragment.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n*L\n1#1,596:1\n41#2,2:597\n29#2:599\n43#2:600\n41#2,2:601\n29#2:603\n43#2:604\n41#2,2:605\n29#2:607\n43#2:608\n41#2,2:609\n29#2:611\n43#2:612\n13#2,3:614\n16#2:618\n19#2,3:619\n22#2:623\n1#3:613\n13#4:617\n19#5:622\n*S KotlinDebug\n*F\n+ 1 ReservationDetailFragment.kt\ncom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment\n*L\n197#1:597,2\n197#1:599\n197#1:600\n198#1:601,2\n198#1:603\n198#1:604\n199#1:605,2\n199#1:607\n199#1:608\n200#1:609,2\n200#1:611\n200#1:612\n112#1:614,3\n112#1:618\n115#1:619,3\n115#1:623\n112#1:617\n115#1:622\n*E\n"})
public final class ReservationDetailFragment extends KDineBaseFragment implements BackKeyListener {

    @NotNull
    private static final String ARG_COMPLETION_DEEP_LINK = "ARG_COMPLETION_DEEP_LINK";

    @NotNull
    private static final String ARG_DINE_ORDER_CONFIRMATION = "ARG_DINE_ORDER_CONFIRMATION";

    @NotNull
    private static final String ARG_DINING_ASSET = "ARG_DINING_ASSET";

    @NotNull
    private static final String ARG_DINING_ITEM = "ARG_DINING_ITEM";

    @NotNull
    private static final String ARG_DINING_ITEMS_ORDER = "ARG_DINING_ITEMS_ORDER";

    @NotNull
    private static final String ARG_DINING_ITINERARY_ID = "ARG_DINING_ITINERARY_ID";

    @NotNull
    private static final String ARG_ENTRY_POINT = "ARG_ENTRY_POINT";

    @NotNull
    private static final String ARG_IS_CONFIRMATION = "ARG_IS_CONFIRMATION";

    @NotNull
    private static final String ARG_PROCESSED_CARDS = "ARG_PROCESSED_CARDS";

    @NotNull
    private static final String ARG_RESERVATION_STATUS = "ARG_RESERVATION_STATUS";
    private static final int CHECK_IN = 2;
    private static final int CONFIRMATION = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int DETAIL = 0;

    @NotNull
    public static final String TAG = "TAG_RESERVATION_DETAIL";

    @Nullable
    private DineUiReservationDetailFragmentBinding _binding;

    @Inject
    public CBCommerceDineDetailManager cbCommerceDineDetailManager;

    @Inject
    public com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> commonActivityViewModelFactory;
    private com.disney.wdpro.support.recyclerview.fade.c fadeRecyclerViewItems;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public ReservationDetailAdapter reservationDetailAdapter;

    @Inject
    public com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel> reservationDetailViewModelFactory;

    /* JADX INFO: renamed from: reservationDetailViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy reservationDetailViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.a
        public final Object invoke() {
            return ReservationDetailFragment.reservationDetailViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.b
        public final Object invoke() {
            return ReservationDetailFragment.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final ReservationDetailFragment$loadFailureErrorBannerListener$1 loadFailureErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$loadFailureErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            this.this$0.getReservationDetailViewModel().exitFlow();
        }

        public void onErrorBannerRetry(String tag) {
            String diningItineraryId;
            DiningItem diningItem;
            Bundle arguments = this.this$0.getArguments();
            if (arguments == null || (diningItem = this.this$0.getDiningItem(arguments)) == null) {
                Bundle arguments2 = this.this$0.getArguments();
                if (arguments2 == null || (diningItineraryId = this.this$0.getDiningItineraryId(arguments2)) == null) {
                    throw new IllegalStateException("DiningItem or itineraryId can't be null. Make sure you call createNavigationEntry(DiningItem)");
                }
                ReservationDetailFragment reservationDetailFragment = this.this$0;
                ReservationDetailViewModel reservationDetailViewModel = reservationDetailFragment.getReservationDetailViewModel();
                Bundle arguments3 = reservationDetailFragment.getArguments();
                reservationDetailViewModel.retrieveDiningReservation(diningItineraryId, arguments3 != null ? reservationDetailFragment.getCompletionDeepLink(arguments3) : null);
                return;
            }
            ReservationDetailFragment reservationDetailFragment2 = this.this$0;
            ReservationDetailViewModel reservationDetailViewModel2 = reservationDetailFragment2.getReservationDetailViewModel();
            Bundle arguments4 = reservationDetailFragment2.getArguments();
            String diningAsset = arguments4 != null ? reservationDetailFragment2.getDiningAsset(arguments4) : null;
            Bundle arguments5 = reservationDetailFragment2.getArguments();
            DiningItemsOrder diningItemsOrder = arguments5 != null ? reservationDetailFragment2.getDiningItemsOrder(arguments5) : null;
            Bundle arguments6 = reservationDetailFragment2.getArguments();
            DineOrderConfirmation dineOrderConfirmation = arguments6 != null ? reservationDetailFragment2.getDineOrderConfirmation(arguments6) : null;
            Bundle arguments7 = reservationDetailFragment2.getArguments();
            ReservationDetailViewModel.startFlow$default(reservationDetailViewModel2, diningItem, diningAsset, diningItemsOrder, dineOrderConfirmation, arguments7 != null ? reservationDetailFragment2.getCompletionDeepLink(arguments7) : null, null, 32, null);
        }
    };

    @NotNull
    private final ReservationDetailFragment$cancelErrorBannerListener$1 cancelErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$cancelErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            this.this$0.enableAdapterViews();
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getReservationDetailViewModel().retryCancellation();
        }
    };

    @NotNull
    private final ReservationDetailFragment$fetchReservationErrorBannerListener$1 fetchReservationErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$fetchReservationErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            com.disney.wdpro.support.recyclerview.fade.c cVar = this.this$0.fadeRecyclerViewItems;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
                cVar = null;
            }
            cVar.b();
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getReservationDetailViewModel().onModifyReservation();
        }
    };

    @NotNull
    private final ReservationDetailFragment$loadCheckInStateErrorBannerListener$1 loadCheckInStateErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$loadCheckInStateErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getReservationDetailViewModel().getCheckInStatus$dine_ui_release();
        }
    };

    @NotNull
    private final ReservationDetailFragment$loginDataFailureErrorBannerListener$1 loginDataFailureErrorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$loginDataFailureErrorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
        }
    };

    @NotNull
    private final AddOnSummaryProductDecorator addOnItemDecorator = new AddOnSummaryProductDecorator();

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J0\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005J&\u0010\u0014\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005JP\u0010\u001d\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#Jn\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/reservation/detail/ReservationDetailFragment$Companion;", "", "<init>", "()V", ReservationDetailFragment.ARG_DINING_ITEM, "", ReservationDetailFragment.ARG_DINING_ITEMS_ORDER, ReservationDetailFragment.ARG_DINE_ORDER_CONFIRMATION, ReservationDetailFragment.ARG_ENTRY_POINT, ReservationDetailFragment.ARG_RESERVATION_STATUS, ReservationDetailFragment.ARG_COMPLETION_DEEP_LINK, DineCrashHelper.DINE_RESERVATION_DETAIL, "", "CONFIRMATION", "CHECK_IN", ReservationDetailFragment.ARG_IS_CONFIRMATION, ReservationDetailFragment.ARG_DINING_ASSET, ReservationDetailFragment.ARG_PROCESSED_CARDS, ReservationDetailFragment.ARG_DINING_ITINERARY_ID, "TAG", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "clearHistory", "", DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "diningAsset", DineCrashHelper.DINE_RESERVATION_ITINERARY, "createNavigationEntryForConfirmation", "diningItemsOrder", "Lcom/disney/wdpro/service/model/dining/DiningItemsOrder;", "dineOrderConfirmation", "Lcom/disney/wdpro/service/business/dining/DineOrderConfirmation;", "processedCards", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "entryPoint", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, DiningItem diningItem, boolean z, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.createNavigationEntry(diningItem, z, str);
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntryForConfirmation$default(Companion companion, DiningItem diningItem, String str, boolean z, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, ProcessedCards processedCards, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.createNavigationEntryForConfirmation(diningItem, str, z, diningItemsOrder, dineOrderConfirmation, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : processedCards);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@Nullable DiningItem diningItem, boolean clearHistory, @Nullable String completionDeepLink) {
            return createNavigationEntry$default(this, diningItem, null, 0, clearHistory, null, null, completionDeepLink, null, null, 434, null);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntryForConfirmation(@Nullable DiningItem diningItem, @Nullable String diningAsset, boolean clearHistory, @Nullable DiningItemsOrder diningItemsOrder, @Nullable DineOrderConfirmation dineOrderConfirmation, @Nullable String completionDeepLink, @Nullable ProcessedCards processedCards) {
            return createNavigationEntry$default(this, diningItem, diningAsset, 1, clearHistory, diningItemsOrder, dineOrderConfirmation, completionDeepLink, processedCards, null, 256, null);
        }

        private Companion() {
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, DiningItem diningItem, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            if ((i & 8) != 0) {
                str2 = null;
            }
            return companion.createNavigationEntry(diningItem, str, z, str2);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@Nullable DiningItem diningItem, @Nullable String diningAsset, boolean clearHistory, @Nullable String completionDeepLink) {
            return createNavigationEntry$default(this, diningItem, diningAsset, 0, clearHistory, null, null, completionDeepLink, null, null, 432, null);
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, String str, boolean z, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.createNavigationEntry(str, z, str2);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@Nullable String itineraryId, boolean clearHistory, @Nullable String completionDeepLink) {
            return createNavigationEntry$default(this, null, null, 0, clearHistory, null, null, completionDeepLink, null, itineraryId, 179, null);
        }

        private final FragmentNavigationEntry createNavigationEntry(DiningItem diningItem, String diningAsset, int entryPoint, boolean clearHistory, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String completionDeepLink, ProcessedCards processedCards, String itineraryId) {
            ReservationDetailFragment reservationDetailFragment = new ReservationDetailFragment();
            Bundle bundle = new Bundle();
            if (diningItem != null) {
                bundle.putSerializable(ReservationDetailFragment.ARG_DINING_ITEM, diningItem);
            }
            bundle.putInt(ReservationDetailFragment.ARG_ENTRY_POINT, entryPoint);
            if (diningItemsOrder != null) {
                bundle.putSerializable(ReservationDetailFragment.ARG_DINING_ITEMS_ORDER, diningItemsOrder);
            }
            if (dineOrderConfirmation != null) {
                bundle.putSerializable(ReservationDetailFragment.ARG_DINE_ORDER_CONFIRMATION, dineOrderConfirmation);
            }
            if (diningAsset != null) {
                bundle.putString(ReservationDetailFragment.ARG_DINING_ASSET, diningAsset);
            }
            if (processedCards != null) {
                bundle.putSerializable(ReservationDetailFragment.ARG_PROCESSED_CARDS, processedCards);
            }
            if (completionDeepLink != null) {
                bundle.putString(ReservationDetailFragment.ARG_COMPLETION_DEEP_LINK, completionDeepLink);
            }
            if (itineraryId != null) {
                bundle.putString(ReservationDetailFragment.ARG_DINING_ITINERARY_ID, itineraryId);
            }
            reservationDetailFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVarP = new FragmentNavigationEntry.b(reservationDetailFragment).m().p(ReservationDetailFragment.TAG);
            if (clearHistory) {
                bVarP.l();
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarP.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, DiningItem diningItem, String str, int i, boolean z, DiningItemsOrder diningItemsOrder, DineOrderConfirmation dineOrderConfirmation, String str2, ProcessedCards processedCards, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                diningItem = null;
            }
            if ((i2 & 2) != 0) {
                str = null;
            }
            if ((i2 & 8) != 0) {
                z = false;
            }
            if ((i2 & 16) != 0) {
                diningItemsOrder = null;
            }
            if ((i2 & 32) != 0) {
                dineOrderConfirmation = null;
            }
            if ((i2 & 64) != 0) {
                str2 = null;
            }
            if ((i2 & Uuid.SIZE_BITS) != 0) {
                processedCards = null;
            }
            if ((i2 & 256) != 0) {
                str3 = null;
            }
            return companion.createNavigationEntry(diningItem, str, i, z, diningItemsOrder, dineOrderConfirmation, str2, processedCards, str3);
        }
    }

    private final void changeHeaderFragmentTitle(String title) {
        getHeaderActions().updateTitle(title);
    }

    private final void checkLocationPermissions() {
        Context context = getContext();
        if (context != null) {
            getReservationDetailViewModel().processLocationPermission(jm.g.e(context, jm.f.LOCATION));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(ReservationDetailFragment reservationDetailFragment) {
        r rVarRequireActivity = reservationDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, reservationDetailFragment.getCommonActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    private final void disableAdapterViews() {
        ArrayList arrayList = new ArrayList();
        if (getReservationDetailAdapter().getLoaderIndex() != -1) {
            arrayList.add(Integer.valueOf(getReservationDetailAdapter().getLoaderIndex()));
        }
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(arrayList, true, true);
    }

    private final void displayCheckInDistanceDialog(CheckInState.NotAllowedDialog state) {
        new AlertDialog.Builder(getContext()).setTitle(state.getTitle()).setMessage(state.getMessage()).setPositiveButton(R.string.dine_check_in_too_far_dialog_cta_text, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    private final void displayCheckInErrorBanner(String title, String message) {
        hideFullScreenLoader();
        showBlueErrorBanner$default(this, this.loadCheckInStateErrorBannerListener, title, message, false, 8, null);
    }

    private final void displayCheckInUnavailableSection(ReservationDetailModelWrapper reservationDetailModelWrapper) {
        getReservationDetailAdapter().insertOrUpdateCheckInSection(reservationDetailModelWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableAdapterViews() {
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DineUiReservationDetailFragmentBinding getBinding() {
        DineUiReservationDetailFragmentBinding dineUiReservationDetailFragmentBinding = this._binding;
        Intrinsics.checkNotNull(dineUiReservationDetailFragmentBinding);
        return dineUiReservationDetailFragmentBinding;
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getCompletionDeepLink(Bundle bundle) {
        return bundle.getString(ARG_COMPLETION_DEEP_LINK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DineOrderConfirmation getDineOrderConfirmation(Bundle bundle) {
        DineOrderConfirmation serializable = bundle.getSerializable(ARG_DINE_ORDER_CONFIRMATION);
        if (serializable instanceof DineOrderConfirmation) {
            return serializable;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDiningAsset(Bundle bundle) {
        return bundle.getString(ARG_DINING_ASSET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DiningItem getDiningItem(Bundle bundle) {
        DiningItem serializable = bundle.getSerializable(ARG_DINING_ITEM);
        if (serializable instanceof DiningItem) {
            return serializable;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DiningItemsOrder getDiningItemsOrder(Bundle bundle) {
        DiningItemsOrder serializable = bundle.getSerializable(ARG_DINING_ITEMS_ORDER);
        if (serializable instanceof DiningItemsOrder) {
            return serializable;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getDiningItineraryId(Bundle bundle) {
        return bundle.getString(ARG_DINING_ITINERARY_ID);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$getMainRecyclerViewItemAnimator$1] */
    private final AnonymousClass1 getMainRecyclerViewItemAnimator() {
        return new androidx.recyclerview.widget.g() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment.getMainRecyclerViewItemAnimator.1
            public void onChangeFinished(RecyclerView.g0 viewHolder, boolean oldItem) {
                int descriptionModelPosition;
                super/*androidx.recyclerview.widget.y*/.onChangeFinished(viewHolder, oldItem);
                if (!(viewHolder instanceof ExpandableHeaderDA.ViewHolder) || (descriptionModelPosition = ReservationDetailFragment.this.getReservationDetailAdapter().getDescriptionModelPosition()) == -1) {
                    return;
                }
                ReservationDetailFragment.this.getBinding().reservationRecyclerView.smoothScrollToPosition(descriptionModelPosition);
            }
        };
    }

    private final ProcessedCards getProcessedCards(Bundle bundle) {
        ProcessedCards serializable = bundle.getSerializable(ARG_PROCESSED_CARDS);
        if (serializable instanceof ProcessedCards) {
            return serializable;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReservationDetailViewModel getReservationDetailViewModel() {
        return (ReservationDetailViewModel) this.reservationDetailViewModel.getValue();
    }

    private final void hideCancellationPrompt(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().hideCancelConfirmation(modelWrapper);
    }

    private final void hideCheckInSection() {
        hideFullScreenLoader();
        getReservationDetailAdapter().hideCheckInSection();
    }

    private final void hideFullScreenLoader() {
        VistaRadialLoader vistaRadialLoader = getBinding().reservationDetailsLoader;
        Intrinsics.checkNotNull(vistaRadialLoader, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
        vistaRadialLoader.stop();
        VistaRadialLoader vistaRadialLoader2 = getBinding().reservationDetailsLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader2, "reservationDetailsLoader");
        ViewExtensionsKt.setAsGone(vistaRadialLoader2);
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.b();
    }

    private final void mainRecyclerViewSetup() {
        RecyclerView recyclerView = getBinding().reservationRecyclerView;
        recyclerView.setAdapter(getReservationDetailAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        int dimension = (int) (recyclerView.getResources().getDimension(R.dimen.zero_dimen) / recyclerView.getResources().getDisplayMetrics().density);
        Drawable drawable = androidx.core.content.a.getDrawable(recyclerView.getContext(), R.drawable.line_divider);
        if (drawable != null) {
            recyclerView.addItemDecoration(new DineLineDividerItemDecoration(drawable, ViewExtensionsKt.dpToPx(dimension), ViewExtensionsKt.dpToPx(dimension), SetsKt.setOf(new Class[]{ReservationDateDA.ViewHolder.class, FacilityDetailsDA.ViewHolder.class, AddOnSummaryHeaderDA.ViewHolder.class, AddOnSummaryProductHeaderDA.ViewHolder.class, AddOnSummaryProductDA.ViewHolder.class, AddOnSummaryProductQuantityDA.ViewHolder.class, GenericDineReservationDA.ViewHolder.class, HeaderWithDescriptionDA.ViewHolder.class, ReceiptEntryDA.ViewHolder.class, TotalPaymentDA.ViewHolder.class, CreditCardDA.ViewHolder.class, HorizontalGrayLineDA.ViewHolder.class, SpecialRequestTypeDA.ViewHolder.class})));
        }
        recyclerView.addItemDecoration(new HorizontalMarginItemDecoration(recyclerView.getResources().getDimensionPixelOffset(R.dimen.margin_normal), HorizontalMarginItemDecoration.FilterType.EXCLUDE, SetsKt.setOf(new Class[]{CakeBannerDA.ViewHolder.class, ReservationPartyDA.ViewHolder.class, ReservationDetailCheckInSectionDelegateAdapter.ViewHolder.class})));
        Intrinsics.checkNotNull(recyclerView);
        RecyclerViewExtensionsKt.reAddItemDecoration(recyclerView, this.addOnItemDecorator);
        recyclerView.setItemAnimator(getMainRecyclerViewItemAnimator());
        this.fadeRecyclerViewItems = new com.disney.wdpro.support.recyclerview.fade.c(recyclerView, recyclerView.getAdapter());
    }

    private final void onCancelFailure() {
        showBlueErrorBanner$default(this, this.cancelErrorBannerListener, null, null, false, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onCheckInStateChanged(CheckInState state) throws NoWhenBranchMatchedException {
        if (state instanceof CheckInState.UpdateCheckInStatus) {
            CheckInState.UpdateCheckInStatus updateCheckInStatus = (CheckInState.UpdateCheckInStatus) state;
            getReservationDetailViewModel().onUpdateCheckInStatus(updateCheckInStatus.getModel(), updateCheckInStatus.getSession(), updateCheckInStatus.getStatus());
            return;
        }
        if (state instanceof CheckInState.HideCheckInStatus) {
            getReservationDetailViewModel().onHideCheckInStatus();
            return;
        }
        if (state instanceof CheckInState.DisplayErrorBanner) {
            hideCheckInSection();
            CheckInState.DisplayErrorBanner displayErrorBanner = (CheckInState.DisplayErrorBanner) state;
            displayCheckInErrorBanner(displayErrorBanner.getTitle(), displayErrorBanner.getMessage());
            return;
        }
        if (state instanceof CheckInState.CheckInUnavailable) {
            hideCheckInSection();
            getReservationDetailViewModel().onCheckInUnavailable((CheckInState.CheckInUnavailable) state);
            return;
        }
        if (state instanceof CheckInState.CheckInRetryExceed) {
            hideCheckInSection();
            getReservationDetailViewModel().onCheckInRetryExceed();
            return;
        }
        if (state instanceof CheckInState.NotAllowedDialog) {
            displayCheckInDistanceDialog((CheckInState.NotAllowedDialog) state);
            return;
        }
        if (state instanceof CheckInState.LocationPermissionPrompt) {
            CheckInState.LocationPermissionPrompt locationPermissionPrompt = (CheckInState.LocationPermissionPrompt) state;
            getReservationDetailViewModel().toLocationPermissionPrompt(locationPermissionPrompt.getDiningItem(), locationPermissionPrompt.getTitle(), locationPermissionPrompt.getSubTitle(), locationPermissionPrompt.getHeaderTitle());
        } else if (state instanceof CheckInState.CheckInReservation) {
            getReservationDetailViewModel().toReservationCheckIn();
        } else {
            if (state != null) {
                throw new NoWhenBranchMatchedException();
            }
            hideCheckInSection();
        }
    }

    private final void onCollapseAddOnDetails(ReservationDetailModelWrapper reservationDetailModelWrapper) {
        getReservationDetailAdapter().collapseAddOnDetails(reservationDetailModelWrapper);
    }

    private final void onCollapsedDetailsState(ExpandableHeaderRecyclerModel expandableHeaderRecyclerModel) {
        getReservationDetailAdapter().collapseReservationDetails(expandableHeaderRecyclerModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDineCheckInStateChanged(DineCheckInState state) {
        if (state instanceof DineCheckInState.UpdateCheckInStatus) {
            updateReservationCheckIn(((DineCheckInState.UpdateCheckInStatus) state).getReservationDetailModelWrapper());
        } else if (state instanceof DineCheckInState.CheckInUnavailable) {
            displayCheckInUnavailableSection(((DineCheckInState.CheckInUnavailable) state).getReservationDetailModelWrapper());
        } else if (state instanceof DineCheckInState.HideCheckInStatus) {
            hideCheckInSection();
        }
    }

    private final void onDisplayLoaderToCancel(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().displayLoaderToCancelConfirmation(modelWrapper);
    }

    private final void onDisplayLoaderToModify(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().displayLoaderToReservationActions(modelWrapper);
        disableAdapterViews();
    }

    private final void onExpandAddOnDetails(ReservationDetailModelWrapper reservationDetailModelWrapper) {
        getReservationDetailAdapter().expandAddOnDetails(reservationDetailModelWrapper);
    }

    private final void onExpandedDetailsState(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().expandReservationDetails(modelWrapper);
    }

    private final void onLoadFailure() {
        showBlueErrorBanner$default(this, this.loadFailureErrorBannerListener, null, null, false, 14, null);
    }

    private final void onLoadReservationDetailsFailure() {
        showBlueErrorBanner$default(this, this.fetchReservationErrorBannerListener, null, null, false, 14, null);
    }

    private final void onLoginDataFailure() {
        showBlueErrorBanner$default(this, this.loginDataFailureErrorBannerListener, null, null, false, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getReservationDetailViewModel().hideLoader();
        if (resultCode != null && resultCode.intValue() == -1) {
            return;
        }
        onLoginDataFailure();
    }

    private final void onReservationDetailInitializedState(ReservationDetailState.Initialized state) {
        getReservationDetailAdapter().setInitialModelWrapper(state.getReservationDetailModelWrapper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReservationDetailStateChanged(ReservationDetailState state) {
        if (state instanceof ReservationDetailState.Initialized) {
            onReservationDetailInitializedState((ReservationDetailState.Initialized) state);
            return;
        }
        if (state instanceof ReservationDetailState.ExpandedDetails) {
            onExpandedDetailsState(((ReservationDetailState.ExpandedDetails) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.CollapsedDetails) {
            onCollapsedDetailsState(((ReservationDetailState.CollapsedDetails) state).getExpandableHeaderRecyclerModel());
            return;
        }
        if (state instanceof ReservationDetailState.DisplayReservationActionsLoader) {
            onDisplayLoaderToModify(((ReservationDetailState.DisplayReservationActionsLoader) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.SwapLoaderWithReservationActions) {
            replaceLoaderWithReservationActions(((ReservationDetailState.SwapLoaderWithReservationActions) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.ShowMenuHeader) {
            changeHeaderFragmentTitle(getCbCommerceDineDetailManager().getDineDetailString(CBDineDetailConstants.MENU_HEADER));
            return;
        }
        if (state instanceof ReservationDetailState.ShowCancelConfirmation) {
            showCancellationPrompt(((ReservationDetailState.ShowCancelConfirmation) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.HideCancelConfirmation) {
            hideCancellationPrompt(((ReservationDetailState.HideCancelConfirmation) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.DisplayCancelConfirmationLoader) {
            onDisplayLoaderToCancel(((ReservationDetailState.DisplayCancelConfirmationLoader) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.CancelFailure) {
            onCancelFailure();
            return;
        }
        if (state instanceof ReservationDetailState.LoadFailure) {
            onLoadFailure();
            return;
        }
        if (state instanceof ReservationDetailState.EnableAdapterViews) {
            enableAdapterViews();
            return;
        }
        if (state instanceof ReservationDetailState.LoadReservationDetailsFailure) {
            onLoadReservationDetailsFailure();
            return;
        }
        if (state instanceof ReservationDetailState.ShowPlaceOrModifyBanner) {
            onShowPlaceOrModifyBanner();
            return;
        }
        if (state instanceof ReservationDetailState.ExpandAddOnDetails) {
            onExpandAddOnDetails(((ReservationDetailState.ExpandAddOnDetails) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.CollapseAddOnDetails) {
            onCollapseAddOnDetails(((ReservationDetailState.CollapseAddOnDetails) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.DisableAdapterViews) {
            disableAdapterViews();
            return;
        }
        if (state instanceof ReservationDetailState.ChangeFragmentTitle) {
            changeHeaderFragmentTitle(((ReservationDetailState.ChangeFragmentTitle) state).getTitle());
            return;
        }
        if (state instanceof ReservationDetailState.DisplayGenericPage) {
            redirectToGenericPage(((ReservationDetailState.DisplayGenericPage) state).getReservationDetailModelWrapper());
            return;
        }
        if (state instanceof ReservationDetailState.ShowFullScreenLoader) {
            showFullScreenLoader();
        } else if (state instanceof ReservationDetailState.HideFullScreenLoader) {
            hideFullScreenLoader();
        } else if (state instanceof ReservationDetailState.CheckLocationPermission) {
            checkLocationPermissions();
        }
    }

    private final void onShowPlaceOrModifyBanner() {
        FragmentExtensionsKt.showBanner$default(this, getCbCommerceDineDetailManager().getDineDetailString(CBDineDetailConstants.GFF_WEB_MESSAGE), null, false, getCbCommerceDineDetailManager().getDineDetailString(CBDineDetailConstants.GFF_WEB_TITLE), 6, null);
    }

    private final void redirectToGenericPage(ReservationDetailModelWrapper reservationDetailModelWrapper) {
        changeHeaderFragmentTitle(reservationDetailModelWrapper.getGenericDineReservationModel().getDiningEventName());
        getReservationDetailAdapter().setGenericPage(reservationDetailModelWrapper.getGenericDineReservationModel());
    }

    private final void replaceLoaderWithReservationActions(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().replaceLoaderWithReservationActions(modelWrapper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReservationDetailViewModel reservationDetailViewModel_delegate$lambda$0(ReservationDetailFragment reservationDetailFragment) {
        return (ReservationDetailViewModel) v1.d(reservationDetailFragment, reservationDetailFragment.getReservationDetailViewModelFactory()).a(ReservationDetailViewModel.class);
    }

    private final void setupReservationDetailsFullScreenVistaLoader() {
        VistaRadialLoader vistaRadialLoader = getBinding().reservationDetailsLoader;
        Intrinsics.checkNotNull(vistaRadialLoader, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
        VistaRadialLoaderDine vistaRadialLoaderDine = VistaRadialLoaderDine.INSTANCE;
        String simpleName = ReservationDetailFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        vistaRadialLoaderDine.configureFullScreenLoader(vistaRadialLoader, "", simpleName);
    }

    private final void showBlueErrorBanner(ErrorBannerFragment.d listener, String title, String message, boolean enableRetry) {
        FragmentExtensionsKt.showBanner(this, message, listener, enableRetry, title);
    }

    static /* synthetic */ void showBlueErrorBanner$default(ReservationDetailFragment reservationDetailFragment, ErrorBannerFragment.d dVar, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str = reservationDetailFragment.getCbCommerceDineDetailManager().getErrorString("title");
        }
        if ((i & 4) != 0) {
            str2 = reservationDetailFragment.getCbCommerceDineDetailManager().getErrorString("description");
        }
        if ((i & 8) != 0) {
            z = true;
        }
        reservationDetailFragment.showBlueErrorBanner(dVar, str, str2, z);
    }

    private final void showCancellationPrompt(ReservationDetailModelWrapper modelWrapper) {
        getReservationDetailAdapter().showCancelConfirmation(modelWrapper);
    }

    private final void showFullScreenLoader() {
        VistaRadialLoader vistaRadialLoader = getBinding().reservationDetailsLoader;
        Intrinsics.checkNotNull(vistaRadialLoader, "null cannot be cast to non-null type com.disney.wdpro.support.radial_spinner.VistaRadialLoader");
        vistaRadialLoader.u();
        VistaRadialLoader vistaRadialLoader2 = getBinding().reservationDetailsLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader2, "reservationDetailsLoader");
        ViewExtensionsKt.setAsVisible(vistaRadialLoader2);
        com.disney.wdpro.support.recyclerview.fade.c cVar = this.fadeRecyclerViewItems;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fadeRecyclerViewItems");
            cVar = null;
        }
        cVar.a(CollectionsKt.emptyList(), true, true);
    }

    private final void updateReservationCheckIn(ReservationDetailModelWrapper reservationDetailModelWrapper) {
        hideFullScreenLoader();
        getReservationDetailAdapter().insertOrUpdateCheckInSection(reservationDetailModelWrapper);
    }

    @NotNull
    public final CBCommerceDineDetailManager getCbCommerceDineDetailManager() {
        CBCommerceDineDetailManager cBCommerceDineDetailManager = this.cbCommerceDineDetailManager;
        if (cBCommerceDineDetailManager != null) {
            return cBCommerceDineDetailManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cbCommerceDineDetailManager");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> getCommonActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar = this.commonActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final ReservationDetailAdapter getReservationDetailAdapter() {
        ReservationDetailAdapter reservationDetailAdapter = this.reservationDetailAdapter;
        if (reservationDetailAdapter != null) {
            return reservationDetailAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationDetailAdapter");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel> getReservationDetailViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel> kVar = this.reservationDetailViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reservationDetailViewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.view.BackKeyListener
    public boolean isBackPressHandled() {
        return getReservationDetailViewModel().isBackPressHandled();
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        String dineDetailString;
        String diningItineraryId;
        DiningItem diningItem;
        super.onActivityCreated(savedInstanceState);
        mainRecyclerViewSetup();
        setupReservationDetailsFullScreenVistaLoader();
        m0<Integer> loginResultLiveData$dine_ui_release = getCommonActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        m0<ReservationDetailState> reservationDetailStateLiveData$dine_ui_release = getReservationDetailViewModel().getReservationDetailStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, reservationDetailStateLiveData$dine_ui_release);
        reservationDetailStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onReservationDetailStateChanged((ReservationDetailState) t);
            }
        });
        m0<CheckInState> checkInStateLiveData$dine_ui_release = getReservationDetailViewModel().getCheckInStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, checkInStateLiveData$dine_ui_release);
        checkInStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onCheckInStateChanged((CheckInState) t);
            }
        });
        m0<DineCheckInState> dineCheckInStatusLiveData = getReservationDetailViewModel().getDineCheckInStatusLiveData();
        ViewModelExtKt.unObserve(this, dineCheckInStatusLiveData);
        dineCheckInStatusLiveData.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.reservation.detail.ReservationDetailFragment$onActivityCreated$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onDineCheckInStateChanged((DineCheckInState) t);
            }
        });
        getLifecycle().a(getReservationDetailViewModel());
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt(ARG_ENTRY_POINT)) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            dineDetailString = getCbCommerceDineDetailManager().getDineDetailString(CBDineDetailConstants.NAVIGATION_TITLE);
        } else if (numValueOf != null && numValueOf.intValue() == 1) {
            dineDetailString = getString(R.string.dine_confirmation_screen_title);
            Intrinsics.checkNotNullExpressionValue(dineDetailString, "getString(...)");
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            dineDetailString = getString(R.string.dine_reservation_check_in_fragment_title);
            Intrinsics.checkNotNullExpressionValue(dineDetailString, "getString(...)");
        } else {
            dineDetailString = getCbCommerceDineDetailManager().getDineDetailString(CBDineDetailConstants.NAVIGATION_TITLE);
        }
        getHeaderActions().showTitle(true);
        getHeaderActions().updateTitle(dineDetailString);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (diningItem = getDiningItem(arguments2)) == null) {
            Bundle arguments3 = getArguments();
            if (arguments3 == null || (diningItineraryId = getDiningItineraryId(arguments3)) == null) {
                throw new IllegalStateException("DiningItem or itineraryId can't be null. Make sure you call createNavigationEntry(DiningItem)");
            }
            ReservationDetailViewModel reservationDetailViewModel = getReservationDetailViewModel();
            Bundle arguments4 = getArguments();
            reservationDetailViewModel.retrieveDiningReservation(diningItineraryId, arguments4 != null ? getCompletionDeepLink(arguments4) : null);
            return;
        }
        ReservationDetailViewModel reservationDetailViewModel2 = getReservationDetailViewModel();
        Bundle arguments5 = getArguments();
        String diningAsset = arguments5 != null ? getDiningAsset(arguments5) : null;
        Bundle arguments6 = getArguments();
        DiningItemsOrder diningItemsOrder = arguments6 != null ? getDiningItemsOrder(arguments6) : null;
        Bundle arguments7 = getArguments();
        DineOrderConfirmation dineOrderConfirmation = arguments7 != null ? getDineOrderConfirmation(arguments7) : null;
        Bundle arguments8 = getArguments();
        String completionDeepLink = arguments8 != null ? getCompletionDeepLink(arguments8) : null;
        Bundle arguments9 = getArguments();
        reservationDetailViewModel2.startFlow(diningItem, diningAsset, diningItemsOrder, dineOrderConfirmation, completionDeepLink, arguments9 != null ? getProcessedCards(arguments9) : null);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        getReservationDetailViewModel().onActivityResult(requestCode, resultCode, data);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = DineUiReservationDetailFragmentBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        getReservationDetailViewModel().refreshCheckInStatus();
    }

    public final void setCbCommerceDineDetailManager(@NotNull CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        Intrinsics.checkNotNullParameter(cBCommerceDineDetailManager, "<set-?>");
        this.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
    }

    public final void setCommonActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.commonActivityViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setReservationDetailAdapter(@NotNull ReservationDetailAdapter reservationDetailAdapter) {
        Intrinsics.checkNotNullParameter(reservationDetailAdapter, "<set-?>");
        this.reservationDetailAdapter = reservationDetailAdapter;
    }

    public final void setReservationDetailViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<ReservationDetailViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.reservationDetailViewModelFactory = kVar;
    }
}
