package com.disney.wdpro.eservices_ui.resort.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.coroutines.MMEConstants;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.DialogFragmentNavigationEntry;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.analytics.m;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.base.ViewModelFoundationActivity;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.ui.fragments.listeners.DismissFragmentListener;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.databinding.ActivityReservationDetailBinding;
import com.disney.wdpro.eservices_ui.databinding.ResortErrorScreenBinding;
import com.disney.wdpro.eservices_ui.dine_plans.detail.DinePlansDetailFragment;
import com.disney.wdpro.eservices_ui.dine_plans.history.DinePlansHistoryDetailFragment;
import com.disney.wdpro.eservices_ui.folio.detail.FolioDetailFragment;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment;
import com.disney.wdpro.eservices_ui.resort.detail.ResortDetailViewModel;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter;
import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.base.SelfEncodeBaseActivity;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnErrorListener;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnFacilityItemClickListener;
import com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.fragments.detail.n;
import com.disney.wdpro.facilityui.fragments.v0;
import com.disney.wdpro.profile_ui.ui.activities.base.SignInCancelListener;
import com.disney.wdpro.support.anim.g;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.f;
import com.disney.wdpro.support.dialog.p;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.recyclerview.e;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.views.j;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0094\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e:\u0002\u0094\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0010J\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0011H\u0002¢\u0006\u0004\b$\u0010\u0010J\u0019\u0010%\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010\u0010J\u000f\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u0010J\u000f\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b(\u0010\u0010J)\u0010.\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\b\u0002\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0011H\u0002¢\u0006\u0004\b0\u0010\u0010J\u000f\u00101\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010\u0010J\u0019\u00104\u001a\u00020\u00112\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u0010\u0010J\u000f\u00107\u001a\u00020\u0011H\u0002¢\u0006\u0004\b7\u0010\u0010J\u000f\u00108\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u0010\u0010J!\u0010<\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010;\u001a\u00020,H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u00112\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020\u00112\b\u0010H\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bI\u0010?J\u000f\u0010J\u001a\u00020\u0011H\u0002¢\u0006\u0004\bJ\u0010\u0010J\u000f\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u0011H\u0002¢\u0006\u0004\bN\u0010\u0010J\u0017\u0010P\u001a\u00020\u00112\u0006\u0010O\u001a\u000209H\u0002¢\u0006\u0004\bP\u0010?J\u000f\u0010Q\u001a\u00020\u0011H\u0002¢\u0006\u0004\bQ\u0010\u0010J\u0017\u0010T\u001a\u00020\u00022\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010\u0010J\u0019\u0010Y\u001a\u00020\u00112\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0011H\u0016¢\u0006\u0004\b[\u0010\u0010J\u000f\u0010\\\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\\\u0010\u0010J\u000f\u0010]\u001a\u00020\u0011H\u0016¢\u0006\u0004\b]\u0010\u0010J\u0017\u0010`\u001a\u00020\u00112\u0006\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u0011H\u0016¢\u0006\u0004\bb\u0010\u0010J'\u0010e\u001a\u00020\u00112\u0006\u0010c\u001a\u00020,2\u0006\u0010d\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010g\u001a\u00020\u0011H\u0016¢\u0006\u0004\bg\u0010\u0010J\u001d\u0010-\u001a\u00020\u00112\u0006\u0010h\u001a\u00020,2\u0006\u0010d\u001a\u00020,¢\u0006\u0004\b-\u0010iJ\u0017\u0010l\u001a\u00020\u00112\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010mJ#\u0010o\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010n\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010\u0019\u001a\u00020\u00112\u0006\u0010H\u001a\u000209H\u0016¢\u0006\u0004\b\u0019\u0010?J\u0015\u0010r\u001a\b\u0012\u0002\b\u0003\u0018\u00010qH\u0016¢\u0006\u0004\br\u0010sJ\u0019\u0010t\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\bt\u0010?J\u0017\u0010v\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020uH\u0007¢\u0006\u0004\bv\u0010wJ\u0017\u0010x\u001a\u00020\u00112\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bx\u0010GJ)\u0010}\u001a\u00020\u00112\u0006\u0010y\u001a\u00020)2\u0006\u0010z\u001a\u00020)2\b\u0010|\u001a\u0004\u0018\u00010{H\u0014¢\u0006\u0004\b}\u0010~J\u000f\u0010\u007f\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u007f\u0010\u0010J\u0019\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010O\u001a\u000209H\u0016¢\u0006\u0005\b\u0080\u0001\u0010?J\u001a\u0010\u0082\u0001\u001a\u00020\u00112\u0007\u0010\u0081\u0001\u001a\u000209H\u0016¢\u0006\u0005\b\u0082\u0001\u0010?J\u0019\u0010\u0083\u0001\u001a\u00020\u00112\u0006\u0010O\u001a\u000209H\u0016¢\u0006\u0005\b\u0083\u0001\u0010?J\u0011\u0010\u0084\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0084\u0001\u0010\u0010J\u001a\u0010\u0086\u0001\u001a\u00020\u00112\u0007\u0010\u0085\u0001\u001a\u000209H\u0016¢\u0006\u0005\b\u0086\u0001\u0010?J\u001b\u0010\u0087\u0001\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0005\b\u0087\u0001\u0010?J-\u0010\u008b\u0001\u001a\u00020\u00112\r\u0010\u0088\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010q2\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001e\u0010\u008f\u0001\u001a\u00020\u00112\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006\u0095\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity;", "Lcom/disney/wdpro/eservices_ui/commons/base/ViewModelFoundationActivity;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnFacilityItemClickListener;", "Lcom/disney/wdpro/support/views/CTASection$c;", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnErrorListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/OlciWidget$OlciWidgetListener;", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "Lcom/disney/wdpro/profile_ui/ui/activities/base/SignInCancelListener;", "Lcom/disney/wdpro/eservices_ui/dine_plans/detail/DinePlansDetailFragment$DiningPlansHistoryCTAListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAdapter$DirectToRoomDeepLinkListener;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/ViewMyPlansAdapter$ViewMyPlansDeepLinkListener;", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/presentation/adapters/ResortSelfEncodeBannerAdapter$ResortSelfEncodeBannerListener;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/support/recyclerview/e;", "<init>", "()V", "", "loadObservers", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;", MMEConstants.CUSTOM_INFO_LOG, "handleEvents", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityEvents;)V", "Lcom/disney/wdpro/support/dialog/f;", "callDialogFragment", "onPhoneNumberClicked", "(Lcom/disney/wdpro/support/dialog/f;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;", "state", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ActivityStates;)V", "navigateToLinkAccount", "Landroidx/fragment/app/Fragment;", "fragment", "handleFragmentBackPressed", "(Landroidx/fragment/app/Fragment;)V", "restoreResortDetailAfterMapDismissed", "dismissFragment", "dismissSuper", "showLoading", "dismissLoading", "", "resortFragmentVisibility", "resortErrorVisibility", "", "showErrorBanner", "setVisibility", "(IIZ)V", "showErrorBannerWithoutRetry", "showErrorBannerWithRetry", "Lcom/disney/wdpro/support/dialog/p$d;", "retryListener", "showErrorBannerWithRetryAndCustomListener", "(Lcom/disney/wdpro/support/dialog/p$d;)V", "showFatalServiceErrorBannerWithoutRetry", "showFatalServiceErrorBannerWithRetry", "showWeakOrNoConnectionErrorBanner", "", "reservationNumber", "reservationPrioritization", "showResortDetails", "(Ljava/lang/String;Z)V", "showFolioDetails", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;", "resortDetailFragment", "navigateToResortDetails", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;)V", "Lgp/x;", "finderItem", "showDefaultFacilityDetails", "(Lgp/x;)V", CallDialogFragment.PHONE_NUMBER_ARGS, "callPhoneNumberClicked", "showErrorDialogForPhoneNumberFeature", "Lcom/disney/wdpro/support/dialog/Banner$b;", "createBannersBuilder", "()Lcom/disney/wdpro/support/dialog/Banner$b;", "handleSuccessfulCancellation", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "navigateToDeepLink", "close", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "Lcom/disney/wdpro/support/views/j;", "callToAction", "onCallToActionClicked", "(Lcom/disney/wdpro/support/views/j;)V", "onBackPressed", "isFatalError", "withRetry", "showErrorScreen", "(ZZZ)V", "hideErrorScreen", "isFatalServiceError", "(ZZ)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "olciNavigationEntry", "onOlciButtonClicked", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "facilityType", "navigateToDetails", "(Lgp/x;Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "getCancelSignInNavigation", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "onDinePlansHistoryCTAPressed", "Lwo/d$a;", "onFindOnMapFacilityEvent", "(Lwo/d$a;)V", "navigateToMap", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onWelcomeMomentLinkTap", "onAncillaryLinkTap", "videoURL", "onBrandingLinkTap", "onNextStepLinkTap", "onReload", "url", "onViewMyPlansClick", "onSelfEncodeBannerLinkClick", "navigationEntry", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewType", "onItemClicked", "(Lcom/disney/wdpro/aligator/NavigationEntry;Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/analytics/m;", "analyticsModel", "onAnalyticsModelFired", "(Lcom/disney/wdpro/analytics/m;)V", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityReservationDetailBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/ActivityReservationDetailBinding;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortReservationDetailsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortReservationDetailsActivity.kt\ncom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity\n+ 2 IntentUtils.kt\ncom/disney/wdpro/eservices_ui/commons/utils/IntentUtilsKt\n*L\n1#1,749:1\n26#2,3:750\n*S KotlinDebug\n*F\n+ 1 ResortReservationDetailsActivity.kt\ncom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity\n*L\n532#1:750,3\n*E\n"})
public final class ResortReservationDetailsActivity extends ViewModelFoundationActivity<ResortDetailViewModel> implements OnFacilityItemClickListener, CTASection.c, OnErrorListener, OlciWidget.OlciWidgetListener, DisclaimerListener, SignInCancelListener, DinePlansDetailFragment.DiningPlansHistoryCTAListener, DirectToRoomAdapter.DirectToRoomDeepLinkListener, ViewMyPlansAdapter.ViewMyPlansDeepLinkListener, ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener, d0, e {
    public static final int CANCEL_RESERVATION_REQUEST_CODE = 258;

    @NotNull
    public static final String CANCEL_SIGN_IN_NAVIGATION_KEY = "cancel_sign_in_navigation_key";

    @NotNull
    public static final String CLEAR_CACHE_ITINERARY_RES_DETAILS = "clear_cache_itinerary_res_details";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEEP_LINK_FILTER = "://";

    @NotNull
    public static final String EXTRA_COMPLETION_DEEPLINK = "extra_completion_deeplink";

    @NotNull
    public static final String IS_FOLIO_PARAM = "is_folio";
    public static final char PARAM_DELIMITER = '?';

    @NotNull
    public static final String RESERVATION_DETAIL_PARAM = "reservation_detail";

    @NotNull
    public static final String RESERVATION_PARAM = "reservation_id";

    @NotNull
    public static final String RESORT_RESERVATION_PRIORITIZATION = "resort_reservation_prioritization";

    @Nullable
    private ActivityReservationDetailBinding binding;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000e\u0010\u0012J-\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010%\u001a\u00020$8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u001eR\u0014\u0010)\u001a\u00020(8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u001e¨\u0006,"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/activities/ResortReservationDetailsActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "reservationNumber", "Lcom/disney/wdpro/aligator/NavigationEntry;", "cancelNavigationEntry", "", "clearCacheResDetails", "validatePrioritization", "Landroid/content/Intent;", "createIntentForReservation", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/content/Intent;", "Landroid/net/Uri;", "uri", "(Landroid/content/Context;Landroid/net/Uri;Lcom/disney/wdpro/aligator/NavigationEntry;)Landroid/content/Intent;", "Lgp/x;", n.FACILITY_PARAM, "createIntentForFacility", "(Landroid/content/Context;Lgp/x;Lcom/disney/wdpro/aligator/NavigationEntry;)Landroid/content/Intent;", "createIntentForFolio", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP, "buildDeepLinkTarget$resort_ui_keyRelease", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "buildDeepLinkTarget", "IS_FOLIO_PARAM", "Ljava/lang/String;", "RESERVATION_PARAM", "CLEAR_CACHE_ITINERARY_RES_DETAILS", "RESORT_RESERVATION_PRIORITIZATION", "RESERVATION_DETAIL_PARAM", "CANCEL_SIGN_IN_NAVIGATION_KEY", "", "CANCEL_RESERVATION_REQUEST_CODE", "I", "EXTRA_COMPLETION_DEEPLINK", "", "PARAM_DELIMITER", "C", "DEEP_LINK_FILTER", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntentForReservation$default(Companion companion, Context context, String str, NavigationEntry navigationEntry, Boolean bool, Boolean bool2, int i, Object obj) {
            if ((i & 8) != 0) {
                bool = null;
            }
            if ((i & 16) != 0) {
                bool2 = null;
            }
            return companion.createIntentForReservation(context, str, navigationEntry, bool, bool2);
        }

        @JvmStatic
        @NotNull
        public final String buildDeepLinkTarget$resort_ui_keyRelease(@NotNull Context context, @NotNull String deepLink) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
            return StringsKt.contains$default((String) StringsKt.split$default(deepLink, new char[]{ResortReservationDetailsActivity.PARAM_DELIMITER}, false, 0, 6, (Object) null).get(0), ResortReservationDetailsActivity.DEEP_LINK_FILTER, false, 2, (Object) null) ? deepLink : DeepLinkUriParserUtils.getDeepLinkUriWithScheme(context, deepLink);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForFacility(@NotNull Context context, @NotNull x facility, @Nullable NavigationEntry<?> cancelNavigationEntry) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facility, n.FACILITY_PARAM);
            Intent intent = new Intent(context, (Class<?>) ResortReservationDetailsActivity.class);
            intent.putExtra(FinderDetailsActivity.FACILITY_PARAM, facility);
            intent.putExtra(ResortReservationDetailsActivity.CANCEL_SIGN_IN_NAVIGATION_KEY, (Parcelable) cancelNavigationEntry);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForFolio(@NotNull Context context, @NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) ResortReservationDetailsActivity.class);
            intent.putExtra("reservation_id", DeepLinkUriParserUtils.getReservationNumberFromUri(uri));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            intent.putExtra(ResortReservationDetailsActivity.IS_FOLIO_PARAM, true);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForReservation(@NotNull Context context, @Nullable String reservationNumber, @Nullable NavigationEntry<?> cancelNavigationEntry, @Nullable Boolean clearCacheResDetails, @Nullable Boolean validatePrioritization) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ResortReservationDetailsActivity.class);
            intent.putExtra("reservation_id", (reservationNumber == null || reservationNumber.length() == 0) ? null : (String) StringsKt.split$default(reservationNumber, new String[]{";"}, false, 0, 6, (Object) null).get(0));
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            intent.putExtra(ResortReservationDetailsActivity.CLEAR_CACHE_ITINERARY_RES_DETAILS, clearCacheResDetails);
            intent.putExtra(ResortReservationDetailsActivity.CANCEL_SIGN_IN_NAVIGATION_KEY, (Parcelable) cancelNavigationEntry);
            intent.putExtra("resort_reservation_prioritization", validatePrioritization != null ? validatePrioritization.booleanValue() : false);
            return intent;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForReservation(@NotNull Context context, @NotNull Uri uri, @Nullable NavigationEntry<?> cancelNavigationEntry) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intent intent = new Intent(context, (Class<?>) ResortReservationDetailsActivity.class);
            intent.putExtra("reservation_id", DeepLinkUriParserUtils.getReservationNumberFromUri(uri));
            intent.putExtra(ResortReservationDetailsActivity.CANCEL_SIGN_IN_NAVIGATION_KEY, (Parcelable) cancelNavigationEntry);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.FOUNDATION);
            String completionDeepLinkFromUri = DeepLinkUriParserUtils.getCompletionDeepLinkFromUri(uri);
            if (completionDeepLinkFromUri != null) {
                intent.putExtra(ResortReservationDetailsActivity.EXTRA_COMPLETION_DEEPLINK, completionDeepLinkFromUri);
            }
            return intent;
        }
    }

    public static final /* synthetic */ ResortDetailViewModel access$getViewModel(ResortReservationDetailsActivity resortReservationDetailsActivity) {
        return (ResortDetailViewModel) resortReservationDetailsActivity.getViewModel();
    }

    private final void callPhoneNumberClicked(String phoneNumber) {
        ((com.disney.wdpro.commons.d) this).navigator.u(new f.a().e(phoneNumber).f(phoneNumber).d()).navigate();
    }

    private final void close() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Banner.b createBannersBuilder() {
        Banner.b bVarW = new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_message)), ResortReservationDetailsActivity.class.getSimpleName(), this).g().c(new p.d() { // from class: com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity.createBannersBuilder.1
            public void onErrorBannerDismiss(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            public void onErrorBannerRetry(String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                ResortReservationDetailsActivity.access$getViewModel(ResortReservationDetailsActivity.this).loadData(ResortReservationDetailsActivity.this.getIntent());
            }
        }).w(Banner.a.ERROR);
        Intrinsics.checkNotNullExpressionValue(bVarW, "setBannerType(...)");
        return bVarW;
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForFacility(@NotNull Context context, @NotNull x xVar, @Nullable NavigationEntry<?> navigationEntry) {
        return INSTANCE.createIntentForFacility(context, xVar, navigationEntry);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForFolio(@NotNull Context context, @NotNull Uri uri) {
        return INSTANCE.createIntentForFolio(context, uri);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForReservation(@NotNull Context context, @NotNull Uri uri, @Nullable NavigationEntry<?> navigationEntry) {
        return INSTANCE.createIntentForReservation(context, uri, navigationEntry);
    }

    private final void dismissFragment(Fragment fragment) {
        DismissFragmentListener dismissFragmentListener = fragment instanceof DismissFragmentListener ? (DismissFragmentListener) fragment : null;
        if (dismissFragmentListener != null) {
            dismissFragmentListener.onBackPressed();
        }
    }

    private final void dismissLoading() {
        FrameLayout frameLayout;
        VistaRadialLoader vistaRadialLoader;
        ActivityReservationDetailBinding activityReservationDetailBinding = this.binding;
        if (activityReservationDetailBinding != null && (vistaRadialLoader = activityReservationDetailBinding.reservationDetailLoader) != null) {
            vistaRadialLoader.stop();
        }
        ActivityReservationDetailBinding activityReservationDetailBinding2 = this.binding;
        if (activityReservationDetailBinding2 == null || (frameLayout = activityReservationDetailBinding2.reservationDetailLoaderOverlay) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    private final void dismissSuper() {
        try {
            if (getSupportFragmentManager().y0() > 0) {
                getSupportFragmentManager().m1();
                return;
            }
            Fragment fragmentO0 = getSupportFragmentManager().o0(R.id.resort_fragment_container);
            if (fragmentO0 instanceof DinePlansHistoryDetailFragment) {
                getSupportFragmentManager().r().u(fragmentO0).k();
            } else {
                super/*com.disney.wdpro.support.activities.f*/.onBackPressed();
            }
        } catch (IllegalStateException unused) {
        }
    }

    private final void handleEvents(ResortDetailViewModel.ActivityEvents event) {
        if (event instanceof ResortDetailViewModel.ActivityEvents.OnDismissSuper) {
            dismissSuper();
            return;
        }
        if (event instanceof ResortDetailViewModel.ActivityEvents.OnDismissFragment) {
            dismissFragment(((ResortDetailViewModel.ActivityEvents.OnDismissFragment) event).getFragment());
            return;
        }
        if (event instanceof ResortDetailViewModel.ActivityEvents.OnClose) {
            close();
            return;
        }
        if (!(event instanceof ResortDetailViewModel.ActivityEvents.OnPhoneNumberClicked)) {
            if (event instanceof ResortDetailViewModel.ActivityEvents.OnDismissLoading) {
                dismissLoading();
            }
        } else {
            ResortDetailViewModel.ActivityEvents.OnPhoneNumberClicked onPhoneNumberClicked = (ResortDetailViewModel.ActivityEvents.OnPhoneNumberClicked) event;
            if (onPhoneNumberClicked.getHasTelephony()) {
                callPhoneNumberClicked(onPhoneNumberClicked.getPhoneNumber());
            } else {
                showErrorDialogForPhoneNumberFeature();
            }
        }
    }

    private final void handleFragmentBackPressed(Fragment fragment) {
        DismissFragmentListener dismissFragmentListener = fragment instanceof DismissFragmentListener ? (DismissFragmentListener) fragment : null;
        if (dismissFragmentListener != null) {
            dismissFragmentListener.onBackPressed();
        }
        if (fragment instanceof v0) {
            ((ResortDetailViewModel) getViewModel()).markSkipSetDataOnResume();
            dismissSuper();
            restoreResortDetailAfterMapDismissed();
            ((ResortDetailViewModel) getViewModel()).resumeFromStackedDetailScreen();
            return;
        }
        bn.a aVar = fragment instanceof bn.a ? (bn.a) fragment : null;
        if (aVar == null || !aVar.onBackPressed()) {
            if (!(fragment instanceof DinePlansHistoryDetailFragment) && getSupportFragmentManager().y0() <= 0) {
                ((ResortDetailViewModel) getViewModel()).onBackPressed(null);
                return;
            }
            ((ResortDetailViewModel) getViewModel()).markSkipSetDataOnResume();
            dismissSuper();
            ((ResortDetailViewModel) getViewModel()).resumeFromStackedDetailScreen();
        }
    }

    private final void handleStateChange(ResortDetailViewModel.ActivityStates state) {
        if (state instanceof ResortDetailViewModel.ActivityStates.Loading) {
            showLoading();
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.NavigateToUri) {
            navigateToLinkAccount();
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.ShowResortDetails) {
            ResortDetailViewModel.ActivityStates.ShowResortDetails showResortDetails = (ResortDetailViewModel.ActivityStates.ShowResortDetails) state;
            showResortDetails(showResortDetails.getReservationNumber(), showResortDetails.getReservationPrioritization());
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.ShowFacilityDetails) {
            dismissLoading();
            showDefaultFacilityDetails(((ResortDetailViewModel.ActivityStates.ShowFacilityDetails) state).getFinderItem());
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.ShowFolioScreen) {
            showFolioDetails(((ResortDetailViewModel.ActivityStates.ShowFolioScreen) state).getReservationNumber());
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.OnError) {
            ResortDetailViewModel.ActivityStates.OnError onError = (ResortDetailViewModel.ActivityStates.OnError) state;
            if (onError.getShouldDismissLoading()) {
                dismissLoading();
            }
            showErrorScreen(onError.getIsFatalError(), onError.getWithRetry(), onError.getShouldShowErrorBanner());
            return;
        }
        if (state instanceof ResortDetailViewModel.ActivityStates.OnHideError) {
            if (((ResortDetailViewModel.ActivityStates.OnHideError) state).getShouldDismissLoading()) {
                dismissLoading();
            }
            hideErrorScreen();
        } else if (state instanceof ResortDetailViewModel.ActivityStates.OnShowNetworkError) {
            showWeakOrNoConnectionErrorBanner();
        } else if (state instanceof ResortDetailViewModel.ActivityStates.OnShowServiceErrorWithRetry) {
            showErrorBannerWithRetryAndCustomListener(((ResortDetailViewModel.ActivityStates.OnShowServiceErrorWithRetry) state).getErrorBannerListener());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleSuccessfulCancellation() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra(EXTRA_COMPLETION_DEEPLINK) : null;
        if (stringExtra != null && !StringsKt.isBlank(stringExtra)) {
            navigateToDeepLink(stringExtra);
            Intent intent2 = getIntent();
            if (intent2 != null) {
                intent2.removeExtra(EXTRA_COMPLETION_DEEPLINK);
            }
        }
        finish();
    }

    private final void loadObservers() {
        ((ResortDetailViewModel) getViewModel()).getResortActivityStatesLiveData().removeObservers(this);
        ((ResortDetailViewModel) getViewModel()).getResortActivityStatesLiveData().observe(this, new ResortReservationDetailsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.ui.activities.a
            public final Object invoke(Object obj) {
                return ResortReservationDetailsActivity.loadObservers$lambda$0(this.a, (ResortDetailViewModel.ActivityStates) obj);
            }
        }));
        ((ResortDetailViewModel) getViewModel()).getResortActivityEventsLiveData().removeObservers(this);
        ((ResortDetailViewModel) getViewModel()).getResortActivityEventsLiveData().observe(this, new ResortReservationDetailsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.ui.activities.b
            public final Object invoke(Object obj) {
                return ResortReservationDetailsActivity.loadObservers$lambda$1(this.a, (ResortDetailViewModel.ActivityEvents) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(ResortReservationDetailsActivity resortReservationDetailsActivity, ResortDetailViewModel.ActivityStates activityStates) {
        resortReservationDetailsActivity.handleStateChange(activityStates);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(ResortReservationDetailsActivity resortReservationDetailsActivity, ResortDetailViewModel.ActivityEvents activityEvents) {
        Intrinsics.checkNotNullParameter(activityEvents, "it");
        resortReservationDetailsActivity.handleEvents(activityEvents);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToDeepLink(String deepLink) {
        ((com.disney.wdpro.commons.d) this).navigator.o(new DeepLinkNavigationEntry.b(INSTANCE.buildDeepLinkTarget$resort_ui_keyRelease(this, deepLink)).k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToLinkAccount() {
        String string = new Uri.Builder().appendEncodedPath(r.LINK_TO_ACCOUNT.getLink()).appendQueryParameter("tab", "manual_entry").toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        cVar.o(new IntentNavigationEntry.b(q0.c(q0.a(applicationContext, string))).m());
        finish();
    }

    private final void navigateToResortDetails(ResortDetailFragment resortDetailFragment) {
        setVisibility$default(this, 0, 8, false, 4, null);
        ((com.disney.wdpro.commons.d) this).navigator.v(resortDetailFragment).o(R.id.resort_fragment_container).p(ResortDetailFragment.INSTANCE.getTAG()).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onPhoneNumberClicked(f callDialogFragment) {
        if (getPackageManager().hasSystemFeature("android.hardware.telephony")) {
            ((com.disney.wdpro.commons.d) this).navigator.u(callDialogFragment).navigate();
        } else {
            showErrorDialogForPhoneNumberFeature();
        }
    }

    private final void restoreResortDetailAfterMapDismissed() {
        ResortDetailFragment resortDetailFragmentP0 = getSupportFragmentManager().p0(ResortDetailFragment.INSTANCE.getTAG());
        ResortDetailFragment resortDetailFragment = resortDetailFragmentP0 instanceof ResortDetailFragment ? resortDetailFragmentP0 : null;
        if (resortDetailFragment != null) {
            resortDetailFragment.restoreLayoutAfterMapDismissed();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setVisibility(int resortFragmentVisibility, int resortErrorVisibility, boolean showErrorBanner) {
        ActivityReservationDetailBinding activityReservationDetailBinding;
        ResortErrorScreenBinding resortErrorScreenBinding;
        GlueTextView glueTextView;
        ResortErrorScreenBinding resortErrorScreenBinding2;
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        ActivityReservationDetailBinding activityReservationDetailBinding2 = this.binding;
        if (activityReservationDetailBinding2 != null && (frameLayout = activityReservationDetailBinding2.resortFragmentContainer) != null) {
            frameLayout.setVisibility(resortFragmentVisibility);
        }
        ActivityReservationDetailBinding activityReservationDetailBinding3 = this.binding;
        if (activityReservationDetailBinding3 != null && (resortErrorScreenBinding2 = activityReservationDetailBinding3.resortErrorReservation) != null && (linearLayout = resortErrorScreenBinding2.errorResortReservation) != null) {
            linearLayout.setVisibility(resortErrorVisibility);
        }
        if (showErrorBanner || (activityReservationDetailBinding = this.binding) == null || (resortErrorScreenBinding = activityReservationDetailBinding.resortErrorReservation) == null || (glueTextView = resortErrorScreenBinding.resortErrorMessage) == null) {
            return;
        }
        glueTextView.setText(GlueTextUtilKt.asEServicesGlueText(getString(R.string.error_resort_information_sog)));
    }

    static /* synthetic */ void setVisibility$default(ResortReservationDetailsActivity resortReservationDetailsActivity, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        resortReservationDetailsActivity.setVisibility(i, i2, z);
    }

    private final void showDefaultFacilityDetails(x finderItem) {
        setVisibility$default(this, 0, 8, false, 4, null);
        ((com.disney.wdpro.commons.d) this).navigator.v(n.X0(finderItem)).o(R.id.resort_fragment_container).p(n.TAG).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBannerWithRetry() {
        Banner.b bVarCreateBannersBuilder = createBannersBuilder();
        bVarCreateBannersBuilder.B();
        bVarCreateBannersBuilder.C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_with_retry_title)));
        Banner.showBanner(bVarCreateBannersBuilder, getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBannerWithRetryAndCustomListener(p.d retryListener) {
        Banner.b bVar = new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_message)), ResortReservationDetailsActivity.class.getSimpleName(), this);
        bVar.B().g().c(retryListener).C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_with_retry_title))).w(Banner.a.ERROR);
        Banner.showBanner(bVar, getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorBannerWithoutRetry() {
        Banner.b bVarCreateBannersBuilder = createBannersBuilder();
        bVarCreateBannersBuilder.C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.general_service_error_banner_without_retry_title)));
        Banner.showBanner(bVarCreateBannersBuilder, getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showErrorDialogForPhoneNumberFeature() {
        ((com.disney.wdpro.commons.d) this).navigator.u(Banner.from(GlueTextUtilKt.asEServicesGlueText(getString(R.string.common_not_supported)), GlueTextUtilKt.asEServicesGlueText(getString(R.string.no_telephony_message))).g().f()).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showFatalServiceErrorBannerWithRetry() {
        Banner.b bVarCreateBannersBuilder = createBannersBuilder();
        bVarCreateBannersBuilder.x(Banner.c.TRANSACTIONAL);
        bVarCreateBannersBuilder.B();
        bVarCreateBannersBuilder.C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.cb_general_service_error_banner_with_retry_title)));
        Banner.showBanner(bVarCreateBannersBuilder, getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showFatalServiceErrorBannerWithoutRetry() {
        Banner.b bVarCreateBannersBuilder = createBannersBuilder();
        bVarCreateBannersBuilder.x(Banner.c.TRANSACTIONAL);
        bVarCreateBannersBuilder.C(GlueTextUtilKt.asEServicesGlueText(getString(R.string.general_service_error_banner_without_retry_title)));
        Banner.showBanner(bVarCreateBannersBuilder, getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    private final void showFolioDetails(String reservationNumber) {
        dismissLoading();
        FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(FolioDetailFragment.Companion.newInstance(reservationNumber)).o(R.id.resort_fragment_container).withAnimations(new g()).k();
        Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
        ((com.disney.wdpro.commons.d) this).navigator.o(fragmentNavigationEntryK);
    }

    private final void showLoading() {
        VistaRadialLoader vistaRadialLoader;
        FrameLayout frameLayout;
        ResortErrorScreenBinding resortErrorScreenBinding;
        LinearLayout linearLayout;
        ActivityReservationDetailBinding activityReservationDetailBinding = this.binding;
        if (activityReservationDetailBinding != null && (resortErrorScreenBinding = activityReservationDetailBinding.resortErrorReservation) != null && (linearLayout = resortErrorScreenBinding.errorResortReservation) != null) {
            linearLayout.setVisibility(8);
        }
        ActivityReservationDetailBinding activityReservationDetailBinding2 = this.binding;
        if (activityReservationDetailBinding2 != null && (frameLayout = activityReservationDetailBinding2.reservationDetailLoaderOverlay) != null) {
            frameLayout.setVisibility(0);
        }
        ActivityReservationDetailBinding activityReservationDetailBinding3 = this.binding;
        if (activityReservationDetailBinding3 == null || (vistaRadialLoader = activityReservationDetailBinding3.reservationDetailLoader) == null) {
            return;
        }
        vistaRadialLoader.u();
    }

    private final void showResortDetails(String reservationNumber, boolean reservationPrioritization) {
        navigateToResortDetails(ResortDetailFragment.INSTANCE.newInstance(reservationNumber, reservationPrioritization));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showWeakOrNoConnectionErrorBanner() {
        Banner.showBanner(new Banner.b(GlueTextUtilKt.asEServicesGlueText(getString(R.string.weak_or_no_connection)), ResortReservationDetailsActivity.class.getSimpleName(), this).A(), getSupportFragmentManager(), ResortReservationDetailsActivity.class.getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public NavigationEntry<?> getCancelSignInNavigation() {
        Intent intent;
        Bundle extras;
        Intent intent2 = getIntent();
        if (intent2 == null || !intent2.hasExtra(CANCEL_SIGN_IN_NAVIGATION_KEY) || (intent = getIntent()) == null || (extras = intent.getExtras()) == null) {
            return null;
        }
        return (NavigationEntry) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) extras.getParcelable(CANCEL_SIGN_IN_NAVIGATION_KEY, NavigationEntry.class) : extras.getParcelable(CANCEL_SIGN_IN_NAVIGATION_KEY));
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnErrorListener
    public void hideErrorScreen() {
        setVisibility$default(this, 0, 8, false, 4, null);
        Banner.dismissCurrentBanner();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void injectThis() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) application).getResortUiComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnFacilityItemClickListener
    public void navigateToDetails(@Nullable x finderItem, @Nullable String facilityType) {
        ((com.disney.wdpro.commons.d) this).navigator.v(n.Y0(finderItem, GlueTextUtilKt.asEServicesGlueText(getString(R.string.tab_title, facilityType)))).o(R.id.resort_fragment_container).p(n.TAG).withAnimations(new g()).navigate();
    }

    public final void navigateToMap(@Nullable x finderItem) {
        ((com.disney.wdpro.commons.d) this).navigator.v(v0.newInstance(finderItem, true)).o(R.id.resort_fragment_container).withAnimations(new g()).navigate();
        ((ResortDetailViewModel) getViewModel()).onMapNavigationStarted();
    }

    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 258 && resultCode == -1) {
            handleSuccessfulCancellation();
        } else {
            super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        }
    }

    public void onAnalyticsModelFired(@Nullable m analyticsModel) {
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.DirectToRoomDeepLinkListener
    public void onAncillaryLinkTap(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        navigateToDeepLink(deepLink);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        Fragment fragmentO0 = getSupportFragmentManager().o0(R.id.resort_fragment_container);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra(IS_FOLIO_PARAM)) {
            ResortDetailViewModel.onBackPressed$default((ResortDetailViewModel) getViewModel(), null, 1, null);
        } else if (fragmentO0 == null) {
            ((ResortDetailViewModel) getViewModel()).onBackPressed(null);
        } else {
            handleFragmentBackPressed(fragmentO0);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.DirectToRoomDeepLinkListener
    public void onBrandingLinkTap(@NotNull String videoURL) {
        Intrinsics.checkNotNullParameter(videoURL, "videoURL");
        navigateToDeepLink(videoURL);
    }

    public void onCallToActionClicked(@NotNull j callToAction) {
        Intrinsics.checkNotNullParameter(callToAction, "callToAction");
        Intrinsics.checkNotNullParameter(callToAction, "callToAction");
        FragmentNavigationEntry navigationEntry = callToAction.getNavigationEntry();
        if (navigationEntry instanceof FragmentNavigationEntry) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(navigationEntry).o(R.id.resort_fragment_container).k());
        } else if ((navigationEntry instanceof IntentNavigationEntry) || (navigationEntry instanceof DialogFragmentNavigationEntry) || (navigationEntry instanceof DeepLinkNavigationEntry)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.fragment_container);
        ActivityReservationDetailBinding activityReservationDetailBindingInflate = ActivityReservationDetailBinding.inflate(getLayoutInflater(), frameLayout, false);
        activityReservationDetailBindingInflate.reservationDetailLoader.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new i(GlueTextUtilKt.asEServicesGlueText(getString(R.string.retrieving_reservation)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortReservationDetailsScreen", ResortReservationDetailsActivity.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        this.binding = activityReservationDetailBindingInflate;
        frameLayout.addView(activityReservationDetailBindingInflate.getRoot());
        loadObservers();
    }

    public void onDestroy() {
        VistaRadialLoader vistaRadialLoader;
        ActivityReservationDetailBinding activityReservationDetailBinding = this.binding;
        if (activityReservationDetailBinding != null && (vistaRadialLoader = activityReservationDetailBinding.reservationDetailLoader) != null) {
            vistaRadialLoader.stop();
        }
        this.binding = null;
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    public void onDinePlansHistoryCTAPressed(@Nullable String reservationNumber) {
        ((com.disney.wdpro.commons.d) this).navigator.v(DinePlansHistoryDetailFragment.Companion.newInstance(reservationNumber)).o(R.id.resort_fragment_container).p("DinePlansHistoryDetailFragment").withAnimations(new g()).navigate();
    }

    @Subscribe
    public final void onFindOnMapFacilityEvent(@NotNull wo.d.a event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        navigateToMap(event.a());
    }

    public void onItemClicked(@Nullable NavigationEntry<?> navigationEntry, @Nullable com.disney.wdpro.commons.adapter.g recyclerViewType) {
        if (navigationEntry == null) {
            return;
        }
        boolean z = navigationEntry instanceof FragmentNavigationEntry;
        if (z) {
            ((com.disney.wdpro.commons.d) this).navigator.o(new FragmentNavigationEntry.b(z ? (FragmentNavigationEntry) navigationEntry : null).o(R.id.resort_fragment_container).k());
        } else if ((navigationEntry instanceof IntentNavigationEntry) || (navigationEntry instanceof DialogFragmentNavigationEntry) || (navigationEntry instanceof DeepLinkNavigationEntry)) {
            ((com.disney.wdpro.commons.d) this).navigator.o(navigationEntry);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.DirectToRoomDeepLinkListener
    public void onNextStepLinkTap(@NotNull String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, FacilityFacet.VirtualFacets.PLAY_APP_DEEP_LINK_FACET_GROUP);
        navigateToDeepLink(deepLink);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.views.OlciWidget.OlciWidgetListener
    public void onOlciButtonClicked(@NotNull IntentNavigationEntry olciNavigationEntry) {
        Intrinsics.checkNotNullParameter(olciNavigationEntry, "olciNavigationEntry");
        ((com.disney.wdpro.commons.d) this).navigator.o(olciNavigationEntry);
    }

    public void onPause() {
        super/*com.disney.wdpro.commons.d*/.onPause();
        ResortDetailViewModel resortDetailViewModel = (ResortDetailViewModel) getViewModel();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.d) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        resortDetailViewModel.clear(stickyEventBus);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.DirectToRoomDeepLinkListener
    public void onReload() {
        ((ResortDetailViewModel) getViewModel()).reloadDtr();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        Intent intent;
        super/*com.disney.wdpro.commons.d*/.onResume();
        ResortDetailViewModel resortDetailViewModel = (ResortDetailViewModel) getViewModel();
        StickyEventBus stickyEventBus = ((com.disney.wdpro.commons.d) this).bus;
        Intrinsics.checkNotNullExpressionValue(stickyEventBus, "bus");
        resortDetailViewModel.init(stickyEventBus);
        if (getSupportFragmentManager().o0(R.id.resort_fragment_container) == null || ((intent = getIntent()) != null && intent.hasExtra(IS_FOLIO_PARAM))) {
            ((ResortDetailViewModel) getViewModel()).loadData(getIntent());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.resort.self_encode.presentation.adapters.ResortSelfEncodeBannerAdapter.ResortSelfEncodeBannerListener
    public void onSelfEncodeBannerLinkClick(@Nullable String reservationNumber) {
        c cVar = ((com.disney.wdpro.commons.d) this).navigator;
        SelfEncodeBaseActivity.Companion companion = SelfEncodeBaseActivity.INSTANCE;
        Context baseContext = getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        cVar.w(companion.createIntentForReservation(baseContext, reservationNumber, Boolean.FALSE)).navigate();
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.ViewMyPlansAdapter.ViewMyPlansDeepLinkListener
    public void onViewMyPlansClick(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        navigateToDeepLink(url);
        close();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.resort.ui.adapters.DirectToRoomAdapter.DirectToRoomDeepLinkListener
    public void onWelcomeMomentLinkTap() {
        Toast.makeText((Context) this, (CharSequence) "Open Web browser link", 0).show();
    }

    public final void showErrorBanner(boolean isFatalServiceError, boolean withRetry) {
        if (isFatalServiceError && withRetry) {
            showFatalServiceErrorBannerWithRetry();
            return;
        }
        if (isFatalServiceError && !withRetry) {
            showFatalServiceErrorBannerWithoutRetry();
            return;
        }
        if (!isFatalServiceError && withRetry) {
            showErrorBannerWithRetry();
        } else {
            if (isFatalServiceError || withRetry) {
                return;
            }
            showErrorBannerWithoutRetry();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnErrorListener
    public void showErrorScreen(boolean isFatalError, boolean withRetry, boolean showErrorBanner) {
        setVisibility(8, 0, showErrorBanner);
        if (showErrorBanner) {
            showErrorBanner(isFatalError, withRetry);
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForReservation(@NotNull Context context, @Nullable String str, @Nullable NavigationEntry<?> navigationEntry, @Nullable Boolean bool, @Nullable Boolean bool2) {
        return INSTANCE.createIntentForReservation(context, str, navigationEntry, bool, bool2);
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public ResortDetailViewModel m365getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (ResortDetailViewModel) v1.f(this, factory).a(ResortDetailViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPhoneNumberClicked(@NotNull String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, CallDialogFragment.PHONE_NUMBER_ARGS);
        ((ResortDetailViewModel) getViewModel()).onPhoneNumberClicked(phoneNumber, getPackageManager().hasSystemFeature("android.hardware.telephony"));
    }
}
