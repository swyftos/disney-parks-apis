package com.disney.wdpro.dine.mvvm.restaurant;

import android.content.Context;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.host.DineConfiguration;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.cta.FindOnMapCTA;
import com.disney.wdpro.dine.mvvm.common.cta.GetDirectionsCTA;
import com.disney.wdpro.dine.mvvm.common.cta.RestaurantDetailCTAProvider;
import com.disney.wdpro.dine.mvvm.common.cta.ViewMenuCTA;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.TextViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.LayoutDineRestaurantDetailsBinding;
import com.disney.wdpro.dine.ui.databinding.LayoutDineRestaurantDetailsMealPeriodScheduleBinding;
import com.disney.wdpro.dine.ui.databinding.LayoutDineThreeLineContainerBinding;
import com.disney.wdpro.dine.ui.databinding.LayoutDineTwoLineContainerBinding;
import com.disney.wdpro.dine.ui.databinding.ViewDineRestaurantDetailAvailabilityTimeItemBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.detail.WalkUpRestaurantDetailFragment;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.views.CTASection;
import com.disney.wdpro.support.widget.ExpandableView;
import com.disney.wdpro.support.widget.ProgressWheel;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.common.base.y;
import com.squareup.picasso.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 ¾\u00012\u00020\u0001:\u0002¾\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0016\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J)\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b%\u0010&JW\u00100\u001a\u00020\u00042\u001a\u0010+\u001a\u0016\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0018\u00010'2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010-2\b\u0010$\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\u00042\u000e\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010)2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u0002062\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\u00042\u0006\u00107\u001a\u0002062\f\u00103\u001a\b\u0012\u0004\u0012\u0002020)H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b>\u0010?J]\u0010@\u001a\u00020\u00042\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u0002062\u001a\u0010+\u001a\u0016\u0012\u0004\u0012\u00020(\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0018\u00010'2\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b@\u0010AJ%\u0010D\u001a\u00020\u00042\f\u0010,\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bF\u0010GJ)\u0010J\u001a\u00020\u00042\u0006\u00107\u001a\u00020H2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010I\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bL\u0010GJE\u0010U\u001a\u00020\u00042\u0006\u0010N\u001a\u00020M2\b\b\u0001\u0010P\u001a\u00020O2\b\b\u0001\u0010Q\u001a\u00020O2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010)2\b\b\u0001\u0010T\u001a\u00020OH\u0002¢\u0006\u0004\bU\u0010VJ+\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010=\u001a\u00020<2\u0006\u0010W\u001a\u0002062\b\u0010X\u001a\u0004\u0018\u00010RH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\\\u0010]J\u0019\u0010_\u001a\u00020\u00042\b\u0010^\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u0004H\u0002¢\u0006\u0004\ba\u0010\u0003J\u0017\u0010d\u001a\u00020\u00042\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ\u0019\u0010h\u001a\u00020\u00042\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bh\u0010iJ-\u0010j\u001a\u0004\u0018\u00010Y2\u0006\u0010=\u001a\u00020<2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bj\u0010kJ!\u0010m\u001a\u00020\u00042\u0006\u0010l\u001a\u00020Y2\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bm\u0010nJ\u0019\u0010o\u001a\u00020\u00042\b\u0010g\u001a\u0004\u0018\u00010fH\u0016¢\u0006\u0004\bo\u0010iJ\u0017\u0010q\u001a\u00020\u00042\u0006\u0010p\u001a\u00020fH\u0016¢\u0006\u0004\bq\u0010iJ\u000f\u0010r\u001a\u00020\u0004H\u0016¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\u0004H\u0016¢\u0006\u0004\bs\u0010\u0003J\u000f\u0010t\u001a\u00020\u0004H\u0016¢\u0006\u0004\bt\u0010\u0003R\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR(\u0010z\u001a\b\u0012\u0004\u0012\u00020y0x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR-\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010x8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010{\u001a\u0005\b\u0082\u0001\u0010}\"\u0005\b\u0083\u0001\u0010\u007fR*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010¨\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001a\u0010«\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001f\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001f\u0010²\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010°\u0001R \u0010¶\u0001\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b³\u0001\u0010°\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R!\u0010º\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b·\u0001\u0010°\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u0017\u0010½\u0001\u001a\u00020u8BX\u0082\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010¼\u0001¨\u0006¿\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "<init>", "()V", "", "setupHeaderVisibility", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;", "state", "updateViewState", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$InitialLoading;", "onInitialLoadingState", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailState$InitialLoading;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;", "wrapper", "onDetailsLoadedState", "(Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModelWrapper;)V", "onDetailsLoadFailureState", "onResultTimeSelectedState", "", "title", "message", "onServiceErrorState", "(Ljava/lang/String;Ljava/lang/String;)V", "onCreateOrderSuccessState", "onShowMenuHeader", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getRefreshResultsBannerListener", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "show", "showResultListProgress", "(Z)V", "facilityId", "Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;", "facilityModel", "showViewAvailableOptionsCTA", "setupFacilityDetailView", "(Ljava/lang/String;Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;Ljava/lang/Boolean;)V", "", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultMap", "searchResultList", "Lro/x;", "finderItem", "childFinderItem", "setupSearchResults", "(Ljava/util/Map;Ljava/util/List;Lro/x;Lro/x;Ljava/lang/Boolean;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/MealPeriodModel;", "mealPeriods", "displayMealPeriods", "(Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;)V", "Landroid/view/ViewGroup;", "container", "createDefaultPriceRangeContainer", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;)V", "createMealPeriods", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "createViewAvailableOptionsButton", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V", "createAndAddTimeSlider", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Ljava/util/Map;Ljava/util/List;Lro/x;Lro/x;)V", "Lcom/disney/wdpro/dine/ui/databinding/ViewDineRestaurantDetailAvailabilityTimeItemBinding;", "availableTimesLayoutBinding", "populateAvailableTimesCTAs", "(Ljava/util/List;Lcom/disney/wdpro/dine/ui/databinding/ViewDineRestaurantDetailAvailabilityTimeItemBinding;)V", "setupFacetsInfo", "(Lcom/disney/wdpro/dine/mvvm/restaurant/FacilityModel;)V", "Lcom/disney/wdpro/dine/ui/databinding/LayoutDineTwoLineContainerBinding;", "description", "fillTwoLineDetail", "(Lcom/disney/wdpro/dine/ui/databinding/LayoutDineTwoLineContainerBinding;Ljava/lang/String;Ljava/lang/String;)V", "setupExpandableViews", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "", "expandedLayoutId", "contentLayoutId", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel;", "facets", "tile", "fillExpandableView", "(Lcom/disney/wdpro/support/widget/ExpandableView;IILjava/util/List;I)V", "parentContainer", "facet", "Landroid/view/View;", "createFacetViewForExpanded", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Lcom/disney/wdpro/dine/mvvm/restaurant/DineFacilityFacetModel;)Landroid/view/View;", "setupCallToActionButtons", "(Ljava/lang/String;)V", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "setupAccessibility", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "walkUpSearchResult", "onShowWalkUpDetails", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "outState", "onSaveInstanceState", "onStart", "onStop", "onDestroyView", "Lcom/disney/wdpro/dine/ui/databinding/LayoutDineRestaurantDetailsBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/LayoutDineRestaurantDetailsBinding;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel;", "dineRestaurantDetailViewModelFactory", "getDineRestaurantDetailViewModelFactory", "setDineRestaurantDetailViewModelFactory", "Lcom/disney/wdpro/commons/x;", DineCrashHelper.DINE_RESERVATION_TIME, "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/dine/mvvm/common/cta/RestaurantDetailCTAProvider;", "ctaProvider", "Lcom/disney/wdpro/dine/mvvm/common/cta/RestaurantDetailCTAProvider;", "getCtaProvider", "()Lcom/disney/wdpro/dine/mvvm/common/cta/RestaurantDetailCTAProvider;", "setCtaProvider", "(Lcom/disney/wdpro/dine/mvvm/common/cta/RestaurantDetailCTAProvider;)V", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "dineConfiguration", "Lcom/disney/wdpro/dine/host/DineConfiguration;", "getDineConfiguration", "()Lcom/disney/wdpro/dine/host/DineConfiguration;", "setDineConfiguration", "(Lcom/disney/wdpro/dine/host/DineConfiguration;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "restaurantDetailModel", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "Lcom/disney/wdpro/support/util/b;", "accessibilityUtil", "Lcom/disney/wdpro/support/util/b;", "Lkotlin/Lazy;", "", "imageHeight", "Lkotlin/Lazy;", "Lcom/google/android/material/appbar/AppBarLayout$h;", "addOnOffsetChangedListener", "dineActivityViewModel$delegate", "getDineActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "dineActivityViewModel", "restaurantDetailViewModel$delegate", "getRestaurantDetailViewModel", "()Lcom/disney/wdpro/dine/mvvm/restaurant/DineRestaurantDetailViewModel;", "restaurantDetailViewModel", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/LayoutDineRestaurantDetailsBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRestaurantDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestaurantDetailFragment.kt\ncom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n+ 6 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,592:1\n41#2,2:593\n29#2:595\n43#2:596\n41#2,2:597\n29#2:599\n43#2:600\n19#2,3:618\n22#2:622\n13#2,3:623\n16#2:627\n1924#3,3:601\n1915#3,2:605\n1586#3:608\n1661#3,3:609\n1915#3,2:614\n1915#3,2:616\n221#4:604\n222#4:607\n221#4,2:612\n19#5:621\n13#6:626\n*S KotlinDebug\n*F\n+ 1 RestaurantDetailFragment.kt\ncom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailFragment\n*L\n163#1:593,2\n163#1:595\n163#1:596\n164#1:597,2\n164#1:599\n164#1:600\n136#1:618,3\n136#1:622\n140#1:623,3\n140#1:627\n362#1:601,3\n400#1:605,2\n404#1:608\n404#1:609,3\n422#1:614,2\n506#1:616,2\n399#1:604\n399#1:607\n411#1:612,2\n136#1:621\n140#1:626\n*E\n"})
public final class RestaurantDetailFragment extends KDineBaseFragment {

    @NotNull
    private static final String ARG_DETAIL_MODEL = "ARG_DETAIL_MODEL";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final float HEADER_ELEVATION = 4.0f;

    @Nullable
    private LayoutDineRestaurantDetailsBinding _binding;
    private com.disney.wdpro.support.util.b accessibilityUtil;

    @Inject
    public RestaurantDetailCTAProvider ctaProvider;

    @Inject
    public com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> dineActivityViewModelFactory;

    @Inject
    public DineConfiguration dineConfiguration;

    @Inject
    public com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel> dineRestaurantDetailViewModelFactory;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public LiveConfigurations liveConfigurations;
    private RestaurantDetailModel restaurantDetailModel;

    @Inject
    public x time;

    @NotNull
    private final Lazy<Float> imageHeight = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.j
        public final Object invoke() {
            return Float.valueOf(RestaurantDetailFragment.imageHeight$lambda$0(this.a));
        }
    });

    @NotNull
    private final Lazy<AppBarLayout.h> addOnOffsetChangedListener = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.k
        public final Object invoke() {
            return RestaurantDetailFragment.addOnOffsetChangedListener$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: dineActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.l
        public final Object invoke() {
            return RestaurantDetailFragment.dineActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: restaurantDetailViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy restaurantDetailViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.m
        public final Object invoke() {
            return RestaurantDetailFragment.restaurantDetailViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailFragment$Companion;", "", "<init>", "()V", "HEADER_ELEVATION", "", RestaurantDetailFragment.ARG_DETAIL_MODEL, "", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "restaurantDetailModel", "Lcom/disney/wdpro/dine/mvvm/restaurant/RestaurantDetailModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull RestaurantDetailModel restaurantDetailModel) {
            Intrinsics.checkNotNullParameter(restaurantDetailModel, "restaurantDetailModel");
            Bundle bundle = new Bundle();
            bundle.putParcelable(RestaurantDetailFragment.ARG_DETAIL_MODEL, restaurantDetailModel);
            RestaurantDetailFragment restaurantDetailFragment = new RestaurantDetailFragment();
            restaurantDetailFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(restaurantDetailFragment).withAnimations(new com.disney.wdpro.support.anim.e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppBarLayout.h addOnOffsetChangedListener$lambda$0(final RestaurantDetailFragment restaurantDetailFragment) {
        return new AppBarLayout.h() { // from class: com.disney.wdpro.dine.mvvm.restaurant.d
            public final void a(AppBarLayout appBarLayout, int i) {
                RestaurantDetailFragment.addOnOffsetChangedListener$lambda$0$0(this.a, appBarLayout, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addOnOffsetChangedListener$lambda$0$0(RestaurantDetailFragment restaurantDetailFragment, AppBarLayout appBarLayout, int i) {
        if (i <= (-((Number) restaurantDetailFragment.imageHeight.getValue()).floatValue())) {
            SnowballHeader snowballHeader = restaurantDetailFragment.getBinding().detailHeader;
            snowballHeader.setAlpha(1.0f);
            snowballHeader.setElevation(HEADER_ELEVATION);
        } else {
            float fFloatValue = 1.0f - (1.0f / (((Number) restaurantDetailFragment.imageHeight.getValue()).floatValue() / (((Number) restaurantDetailFragment.imageHeight.getValue()).floatValue() - Math.abs(i))));
            SnowballHeader snowballHeader2 = restaurantDetailFragment.getBinding().detailHeader;
            snowballHeader2.setAlpha(fFloatValue);
            snowballHeader2.setElevation(fFloatValue * HEADER_ELEVATION);
        }
    }

    private final void createAndAddTimeSlider(LayoutInflater inflater, ViewGroup container, Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> searchResultMap, List<SearchResultTimeModel> searchResultList, ro.x finderItem, ro.x childFinderItem) {
        if (searchResultMap == null) {
            ViewDineRestaurantDetailAvailabilityTimeItemBinding viewDineRestaurantDetailAvailabilityTimeItemBindingInflate = ViewDineRestaurantDetailAvailabilityTimeItemBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate, "inflate(...)");
            TextView textView = viewDineRestaurantDetailAvailabilityTimeItemBindingInflate.tvDineSearchShowtimeName;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchShowtimeName");
            ViewExtensionsKt.setAsGone(textView);
            Intrinsics.checkNotNull(searchResultList);
            populateAvailableTimesCTAs(searchResultList, viewDineRestaurantDetailAvailabilityTimeItemBindingInflate);
            container.addView(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate.getRoot());
            return;
        }
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        if (StringsKt.contains((CharSequence) id, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            HashMap map = new HashMap();
            Iterator<Map.Entry<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>>> it = searchResultMap.entrySet().iterator();
            while (it.hasNext()) {
                for (SearchResultTimeModel searchResultTimeModel : it.next().getValue()) {
                    map.put(searchResultTimeModel.getFormattedTime(), searchResultTimeModel);
                }
            }
            Collection collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Collection collection = collectionValues;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                arrayList.add((SearchResultTimeModel) it2.next());
            }
            List<SearchResultTimeModel> listSorted = CollectionsKt.sorted(arrayList);
            ViewDineRestaurantDetailAvailabilityTimeItemBinding viewDineRestaurantDetailAvailabilityTimeItemBindingInflate2 = ViewDineRestaurantDetailAvailabilityTimeItemBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate2, "inflate(...)");
            TextView textView2 = viewDineRestaurantDetailAvailabilityTimeItemBindingInflate2.tvDineSearchShowtimeName;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineSearchShowtimeName");
            ViewExtensionsKt.setAsGone(textView2);
            populateAvailableTimesCTAs(listSorted, viewDineRestaurantDetailAvailabilityTimeItemBindingInflate2);
            container.addView(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate2.getRoot());
            return;
        }
        if (childFinderItem == null) {
            String id2 = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            if (!StringsKt.contains((CharSequence) id2, (CharSequence) DineConstants.DINING_EVENT_ENTITY_TYPE, true)) {
                ViewDineRestaurantDetailAvailabilityTimeItemBinding viewDineRestaurantDetailAvailabilityTimeItemBindingInflate3 = ViewDineRestaurantDetailAvailabilityTimeItemBinding.inflate(inflater, container, false);
                Intrinsics.checkNotNullExpressionValue(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate3, "inflate(...)");
                TextView textView3 = viewDineRestaurantDetailAvailabilityTimeItemBindingInflate3.tvDineSearchShowtimeName;
                Intrinsics.checkNotNullExpressionValue(textView3, "tvDineSearchShowtimeName");
                ViewExtensionsKt.setAsGone(textView3);
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it3 = searchResultMap.values().iterator();
                while (it3.hasNext()) {
                    arrayList2.addAll((List) it3.next());
                }
                CollectionsKt.sort(arrayList2);
                populateAvailableTimesCTAs(arrayList2, viewDineRestaurantDetailAvailabilityTimeItemBindingInflate3);
                container.addView(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate3.getRoot());
                return;
            }
        }
        for (Map.Entry<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> entry : searchResultMap.entrySet()) {
            ExplorerDiningProduct key = entry.getKey();
            List<SearchResultTimeModel> value = entry.getValue();
            ViewDineRestaurantDetailAvailabilityTimeItemBinding viewDineRestaurantDetailAvailabilityTimeItemBindingInflate4 = ViewDineRestaurantDetailAvailabilityTimeItemBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate4, "inflate(...)");
            TextView textView4 = viewDineRestaurantDetailAvailabilityTimeItemBindingInflate4.tvDineSearchShowtimeName;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvDineSearchShowtimeName");
            TextViewExtensionsKt.setTextWithVisibility(textView4, getString(R.string.dine_booking_search_meal_times_for_showtime, new Object[]{key.getName()}));
            populateAvailableTimesCTAs(value, viewDineRestaurantDetailAvailabilityTimeItemBindingInflate4);
            container.addView(viewDineRestaurantDetailAvailabilityTimeItemBindingInflate4.getRoot());
        }
    }

    private final void createDefaultPriceRangeContainer(ViewGroup container, FacilityModel facilityModel) {
        LayoutDineThreeLineContainerBinding layoutDineThreeLineContainerBindingInflate = LayoutDineThreeLineContainerBinding.inflate(LayoutInflater.from(getContext()), container, false);
        Intrinsics.checkNotNullExpressionValue(layoutDineThreeLineContainerBindingInflate, "inflate(...)");
        TextView textView = layoutDineThreeLineContainerBindingInflate.tvDineDetailThreeLineSubText;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineDetailThreeLineSubText");
        TextView textView2 = layoutDineThreeLineContainerBindingInflate.tvDineDetailThreeLineMiddle;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvDineDetailThreeLineMiddle");
        textView.setText(facilityModel.getDisplayPriceRange());
        textView2.setText(facilityModel.getDisplaySymbolPriceRange());
        container.addView(layoutDineThreeLineContainerBindingInflate.getRoot());
    }

    private final View createFacetViewForExpanded(LayoutInflater inflater, ViewGroup parentContainer, DineFacilityFacetModel facet) {
        if (facet == null || facet.getFacetValue().length() == 0) {
            return null;
        }
        View viewInflate = inflater.inflate(R.layout.finder_detail_guest_policies_accessibility_list_item, parentContainer, false);
        ((TextView) viewInflate.findViewById(R.id.finder_detail_bullet_text)).setText(facet.getFacetValue());
        if (facet.getIconResourceId() != 0) {
            ((TextView) viewInflate.findViewById(R.id.finder_detail_guest_policies_icon)).setText(facet.getIconResourceId());
        }
        return viewInflate;
    }

    private final void createMealPeriods(ViewGroup container, List<MealPeriodModel> mealPeriods) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = 0;
        for (Object obj : mealPeriods) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MealPeriodModel mealPeriodModel = (MealPeriodModel) obj;
            LayoutDineRestaurantDetailsMealPeriodScheduleBinding layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate = LayoutDineRestaurantDetailsMealPeriodScheduleBinding.inflate(layoutInflaterFrom, container, false);
            Intrinsics.checkNotNullExpressionValue(layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate, "inflate(...)");
            TextView textView = layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.dineDetailMealPeriodType;
            Intrinsics.checkNotNullExpressionValue(textView, "dineDetailMealPeriodType");
            TextView textView2 = layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.dineDetailMealPeriodSchedule;
            Intrinsics.checkNotNullExpressionValue(textView2, "dineDetailMealPeriodSchedule");
            TextView textView3 = layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.dineDetailMealPeriodPrice;
            Intrinsics.checkNotNullExpressionValue(textView3, "dineDetailMealPeriodPrice");
            TextView textView4 = layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.dineDetailMealPeriodExperience;
            Intrinsics.checkNotNullExpressionValue(textView4, "dineDetailMealPeriodExperience");
            View view = layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.dineDetailMealPeriodSeparator;
            Intrinsics.checkNotNullExpressionValue(view, "dineDetailMealPeriodSeparator");
            textView.setText(mealPeriodModel.getMealType());
            textView2.setText(mealPeriodModel.getSchedule());
            textView3.setText(mealPeriodModel.getPriceRange());
            textView4.setText(mealPeriodModel.getExperience());
            if (i == CollectionsKt.getLastIndex(mealPeriods)) {
                ViewExtensionsKt.setAsGone(view);
            }
            container.addView(layoutDineRestaurantDetailsMealPeriodScheduleBindingInflate.getRoot());
            i = i2;
        }
    }

    private final void createViewAvailableOptionsButton(LayoutInflater inflater, ViewGroup container) {
        View viewInflate = inflater.inflate(R.layout.view_dine_restaurant_detail_view_available_options_item, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewInflate;
        String string = getString(R.string.dine_booking_search_view_available_options);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        textView.setText(string);
        textView.setContentDescription(string);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.restaurant.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RestaurantDetailFragment.createViewAvailableOptionsButton$lambda$0(this.a, view);
            }
        });
        container.addView(textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createViewAvailableOptionsButton$lambda$0(RestaurantDetailFragment restaurantDetailFragment, View view) {
        restaurantDetailFragment.getRestaurantDetailViewModel().onViewAvailableOptionsSelected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel dineActivityViewModel_delegate$lambda$0(RestaurantDetailFragment restaurantDetailFragment) {
        r rVarRequireActivity = restaurantDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, restaurantDetailFragment.getDineActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    private final void displayMealPeriods(List<MealPeriodModel> mealPeriods, FacilityModel facilityModel) {
        LayoutDineRestaurantDetailsBinding binding = getBinding();
        ProgressWheel progressWheel = binding.containerMealPeriodScheduleProgress;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "containerMealPeriodScheduleProgress");
        ViewExtensionsKt.setAsGone(progressWheel);
        if (!com.disney.wdpro.commons.utils.d.a(mealPeriods)) {
            LinearLayout linearLayout = binding.containerMealPeriodSchedule;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "containerMealPeriodSchedule");
            Intrinsics.checkNotNull(mealPeriods);
            createMealPeriods(linearLayout, mealPeriods);
            return;
        }
        if (facilityModel.getHasPriceRangeFacet()) {
            LinearLayout linearLayout2 = binding.containerMealPeriodSchedule;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "containerMealPeriodSchedule");
            createDefaultPriceRangeContainer(linearLayout2, facilityModel);
        }
    }

    private final void fillExpandableView(ExpandableView expandableView, int expandedLayoutId, int contentLayoutId, List<DineFacilityFacetModel> facets, int tile) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View viewInflate = layoutInflaterFrom.inflate(expandedLayoutId, (ViewGroup) expandableView, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(contentLayoutId);
        if (facets == null || facets.isEmpty()) {
            ViewExtensionsKt.setAsGone(expandableView);
            return;
        }
        for (DineFacilityFacetModel dineFacilityFacetModel : facets) {
            Intrinsics.checkNotNull(layoutInflaterFrom);
            Intrinsics.checkNotNull(linearLayout);
            linearLayout.addView(createFacetViewForExpanded(layoutInflaterFrom, linearLayout, dineFacilityFacetModel));
        }
        expandableView.o(getString(tile), R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(expandableView.getContext(), R.color.disney_blue), viewInflate);
    }

    private final void fillTwoLineDetail(LayoutDineTwoLineContainerBinding container, String title, String description) {
        if (description == null || description.length() == 0) {
            LinearLayout root = container.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtensionsKt.setAsGone(root);
        } else {
            LinearLayout root2 = container.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            ViewExtensionsKt.setAsVisible(root2);
            container.dineDetailTwoLineTitle.setText(title);
            container.dineDetailTwoLineText.setText(description);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LayoutDineRestaurantDetailsBinding getBinding() {
        LayoutDineRestaurantDetailsBinding layoutDineRestaurantDetailsBinding = this._binding;
        Intrinsics.checkNotNull(layoutDineRestaurantDetailsBinding);
        return layoutDineRestaurantDetailsBinding;
    }

    private final CommonActivityViewModel getDineActivityViewModel() {
        return (CommonActivityViewModel) this.dineActivityViewModel.getValue();
    }

    private final ErrorBannerFragment.d getRefreshResultsBannerListener() {
        return new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment.getRefreshResultsBannerListener.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                RestaurantDetailFragment.this.getRestaurantDetailViewModel().onServiceErrorRetry();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DineRestaurantDetailViewModel getRestaurantDetailViewModel() {
        return (DineRestaurantDetailViewModel) this.restaurantDetailViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float imageHeight$lambda$0(RestaurantDetailFragment restaurantDetailFragment) {
        return restaurantDetailFragment.getResources().getDimension(R.dimen.dine_restaurant_detail_image_height);
    }

    private final void onCreateOrderSuccessState() {
        showResultListProgress(false);
    }

    private final void onDetailsLoadFailureState() {
        String string = getString(R.string.dine_booking_search_generic_error_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FragmentExtensionsKt.showBanner$default(this, string, null, false, null, 8, null);
    }

    private final void onDetailsLoadedState(RestaurantDetailModelWrapper wrapper) {
        String id;
        showResultListProgress(false);
        FacilityModel facilityModel = wrapper.getFacilityModel();
        String id2 = wrapper.getFinderItemForMap().getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        setupFacilityDetailView(id2, facilityModel, wrapper.getShowViewAvailableOptionsCTA());
        setupSearchResults(wrapper.getSearchResultMap(), wrapper.getSearchResultList(), wrapper.getFinderItemForMap(), wrapper.getChildFinderItem(), wrapper.getShowViewAvailableOptionsCTA());
        setupFacetsInfo(facilityModel);
        displayMealPeriods(wrapper.getMealPeriods(), facilityModel);
        setupExpandableViews(facilityModel);
        ro.x childFinderItem = wrapper.getChildFinderItem();
        if (childFinderItem == null || (id = childFinderItem.getId()) == null) {
            id = wrapper.getFinderItemForMap().getId();
        }
        Intrinsics.checkNotNull(id);
        setupCallToActionButtons(id);
    }

    private final void onInitialLoadingState(RestaurantDetailState.InitialLoading state) {
        if (state != null) {
            showResultListProgress(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        if (resultCode != null && resultCode.intValue() == -1) {
            getRestaurantDetailViewModel().onLoginSuccess();
        } else {
            getRestaurantDetailViewModel().logErrorAndNotifyErrorState(null);
        }
    }

    private final void onResultTimeSelectedState() {
        com.disney.wdpro.support.dialog.c.e();
        showResultListProgress(true);
    }

    private final void onServiceErrorState(String title, String message) {
        showResultListProgress(false);
        FragmentExtensionsKt.showBanner(this, message, getRefreshResultsBannerListener(), false, title);
    }

    private final void onShowMenuHeader() {
        getHeaderActions().updateTitle(getString(R.string.dining_menu_title));
    }

    private final void onShowWalkUpDetails(WalkUpSearchResultDA.Model walkUpSearchResult) {
        FrameLayout frameLayout = getBinding().fragmentContainerWalkUpDetails;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fragmentContainerWalkUpDetails");
        ViewExtensionsKt.setAsVisible(frameLayout);
        getChildFragmentManager().r().v(R.id.fragment_container_walk_up_details, WalkUpRestaurantDetailFragment.Companion.newInstance(walkUpSearchResult)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0(RestaurantDetailFragment restaurantDetailFragment) {
        restaurantDetailFragment.setupAccessibility();
        return Unit.INSTANCE;
    }

    private final void populateAvailableTimesCTAs(List<SearchResultTimeModel> searchResultList, ViewDineRestaurantDetailAvailabilityTimeItemBinding availableTimesLayoutBinding) {
        int childCount = availableTimesLayoutBinding.llAvailableTimesPerShowtime.getChildCount();
        int size = searchResultList.size();
        for (int i = 0; i < childCount; i++) {
            View childAt = availableTimesLayoutBinding.llAvailableTimesPerShowtime.getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.Button");
            Button button = (Button) childAt;
            if (i < size) {
                SearchResultTimeModel searchResultTimeModel = searchResultList.get(i);
                Intrinsics.checkNotNullExpressionValue(searchResultTimeModel, "get(...)");
                final SearchResultTimeModel searchResultTimeModel2 = searchResultTimeModel;
                button.setText(searchResultTimeModel2.getFormattedTime());
                button.setContentDescription(searchResultTimeModel2.getFormattedTime());
                button.setVisibility(0);
                button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.restaurant.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        RestaurantDetailFragment.populateAvailableTimesCTAs$lambda$0(this.a, searchResultTimeModel2, view);
                    }
                });
            } else {
                button.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateAvailableTimesCTAs$lambda$0(RestaurantDetailFragment restaurantDetailFragment, SearchResultTimeModel searchResultTimeModel, View view) {
        restaurantDetailFragment.getRestaurantDetailViewModel().onTimeSliderClick(searchResultTimeModel, searchResultTimeModel.getProduct());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineRestaurantDetailViewModel restaurantDetailViewModel_delegate$lambda$0(RestaurantDetailFragment restaurantDetailFragment) {
        return (DineRestaurantDetailViewModel) v1.d(restaurantDetailFragment, restaurantDetailFragment.getDineRestaurantDetailViewModelFactory()).a(DineRestaurantDetailViewModel.class);
    }

    private final void setupAccessibility() {
        RelativeLayout relativeLayout = getBinding().rlRestaurantDetailTitleSection;
        Intrinsics.checkNotNullExpressionValue(relativeLayout, "rlRestaurantDetailTitleSection");
        ViewExtensionsKt.setAccessibilityDelegateActions(relativeLayout, true, new Pair[0]);
        View.AccessibilityDelegate accessibilityDelegate = new View.AccessibilityDelegate() { // from class: com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment$setupAccessibility$focusAccessibilityDelegate$1
            @Override // android.view.View.AccessibilityDelegate
            public boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, DineConstants.KEY_TYPE_PERSON_CHILD);
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getEventType() == 32768) {
                    this.this$0.getBinding().detailsScrollView.scrollTo(0, (host.getTop() + child.getTop()) - (this.this$0.getBinding().detailsScrollView.getHeight() / 2));
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        };
        View childAt = getBinding().detailsScrollView.getChildAt(0);
        LinearLayout linearLayout = childAt instanceof LinearLayout ? (LinearLayout) childAt : null;
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                linearLayout.getChildAt(i).setAccessibilityDelegate(accessibilityDelegate);
            }
        }
    }

    private final void setupCallToActionButtons(final String facilityId) {
        getBinding().restaurantDetailCtaButtons.setUpCTAs(new com.disney.wdpro.support.views.h() { // from class: com.disney.wdpro.dine.mvvm.restaurant.f
            public final List getCTAs() {
                return RestaurantDetailFragment.setupCallToActionButtons$lambda$0(this.a, facilityId);
            }
        });
        getBinding().restaurantDetailCtaButtons.setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.dine.mvvm.restaurant.g
            public final void onCallToActionClicked(com.disney.wdpro.support.views.j jVar) {
                RestaurantDetailFragment.setupCallToActionButtons$lambda$1(this.a, jVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List setupCallToActionButtons$lambda$0(RestaurantDetailFragment restaurantDetailFragment, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FindOnMapCTA(null, 1, null));
        if (restaurantDetailFragment.getDineConfiguration().getIsWayFindingEnabled()) {
            arrayList.add(new GetDirectionsCTA());
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) DineConstants.RESTAURANT_ENTITY_TYPE, false, 2, (Object) null)) {
            arrayList.add(new ViewMenuCTA(null, 1, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCallToActionButtons$lambda$1(RestaurantDetailFragment restaurantDetailFragment, com.disney.wdpro.support.views.j jVar) {
        if (jVar instanceof FindOnMapCTA) {
            restaurantDetailFragment.getRestaurantDetailViewModel().onShowMap();
        } else if (jVar instanceof ViewMenuCTA) {
            restaurantDetailFragment.getRestaurantDetailViewModel().onViewMenu();
        } else if (jVar instanceof GetDirectionsCTA) {
            restaurantDetailFragment.getRestaurantDetailViewModel().onWayFinding();
        }
    }

    private final void setupExpandableViews(FacilityModel facilityModel) {
        androidx.core.widget.i.n((TextView) getBinding().dineDetailAccessibilityView.findViewById(R.id.expandable_view_title), R.style.sb_B1B);
        ExpandableView expandableView = getBinding().dineDetailAccessibilityView;
        Intrinsics.checkNotNullExpressionValue(expandableView, "dineDetailAccessibilityView");
        fillExpandableView(expandableView, R.layout.layout_dine_detail_accessibility_details, R.id.dine_detail_guest_accessibility_facets, facilityModel.getAccessibilityFacets(), R.string.accessibility_and_other_information);
        androidx.core.widget.i.n((TextView) getBinding().dineDetailAnnualPassholderView.findViewById(R.id.expandable_view_title), R.style.sb_B1B);
        ExpandableView expandableView2 = getBinding().dineDetailAnnualPassholderView;
        Intrinsics.checkNotNullExpressionValue(expandableView2, "dineDetailAnnualPassholderView");
        fillExpandableView(expandableView2, R.layout.layout_dine_detail_annual_passholder_details, R.id.dine_detail_guest_ap_facets, facilityModel.getAnnualDiscountFacets(), R.string.facet_category_annual_passholder_type);
    }

    private final void setupFacetsInfo(FacilityModel facilityModel) {
        LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding = getBinding().containerExperienceType;
        Intrinsics.checkNotNullExpressionValue(layoutDineTwoLineContainerBinding, "containerExperienceType");
        String string = getString(R.string.detail_view_experience_type);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        fillTwoLineDetail(layoutDineTwoLineContainerBinding, string, facilityModel.getDiningExperienceFacetString());
        LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding2 = getBinding().containerCuisineType;
        Intrinsics.checkNotNullExpressionValue(layoutDineTwoLineContainerBinding2, "containerCuisineType");
        String string2 = getString(R.string.cuisine_type);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        fillTwoLineDetail(layoutDineTwoLineContainerBinding2, string2, facilityModel.getCuisineTypesFaceString());
        String addOnsAvailableString = facilityModel.getAddOnsAvailableString();
        if (addOnsAvailableString != null) {
            LayoutDineTwoLineContainerBinding layoutDineTwoLineContainerBinding3 = getBinding().containerReservationOfferings;
            Intrinsics.checkNotNullExpressionValue(layoutDineTwoLineContainerBinding3, "containerReservationOfferings");
            String string3 = getString(R.string.celebration_add_ons);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            fillTwoLineDetail(layoutDineTwoLineContainerBinding3, string3, addOnsAvailableString);
        }
    }

    private final void setupFacilityDetailView(String facilityId, FacilityModel facilityModel, Boolean showViewAvailableOptionsCTA) {
        String name;
        LayoutDineRestaurantDetailsBinding binding = getBinding();
        binding.tvDineSearchResultRestaurantOrPackageName.setText(facilityModel.getName());
        TextView textView = binding.tvDineRestaurantNameForPackage;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineRestaurantNameForPackage");
        RestaurantDetailModel restaurantDetailModel = this.restaurantDetailModel;
        RestaurantDetailModel restaurantDetailModel2 = null;
        if (restaurantDetailModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel = null;
        }
        ro.x childFinderItem = restaurantDetailModel.getChildFinderItem();
        if (childFinderItem == null || (name = childFinderItem.getName()) == null) {
            name = null;
        }
        TextViewExtensionsKt.setTextWithVisibility(textView, name);
        if (!Intrinsics.areEqual(showViewAvailableOptionsCTA, Boolean.TRUE)) {
            TextView textView2 = binding.tvDineRestaurantLocationPark;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineRestaurantLocationPark");
            TextViewExtensionsKt.setTextWithVisibility(textView2, facilityModel.getLocationPark());
            TextView textView3 = binding.tvDineRestaurantLocationLand;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvDineRestaurantLocationLand");
            TextViewExtensionsKt.setTextWithVisibility(textView3, facilityModel.getLocationLand());
        } else if (StringsKt.contains((CharSequence) facilityId, (CharSequence) DineConstants.DINNER_SHOW_ENTITY_TYPE, true)) {
            TextView textView4 = binding.tvDineRestaurantLocationPark;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvDineRestaurantLocationPark");
            TextViewExtensionsKt.setTextWithVisibility(textView4, facilityModel.getLocationPark());
            TextView textView5 = binding.tvDineRestaurantLocationLand;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvDineRestaurantLocationLand");
            TextViewExtensionsKt.setTextWithVisibility(textView5, facilityModel.getLocationLand());
        } else {
            TextView textView6 = binding.tvDineRestaurantLocationPark;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvDineRestaurantLocationPark");
            ViewExtensionsKt.setAsGone(textView6);
            binding.tvDineRestaurantLocationLand.setText(getString(R.string.dine_booking_search_various_locations));
        }
        RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
        if (restaurantDetailModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel2 = restaurantDetailModel3;
        }
        String adultPrice = restaurantDetailModel2.getAdultPrice();
        if (adultPrice != null) {
            TextView textView7 = binding.tvDinePackagePrixFixeMeal;
            Intrinsics.checkNotNullExpressionValue(textView7, "tvDinePackagePrixFixeMeal");
            int i = R.string.dine_booking_search_price_range_label;
            String string = getString(R.string.dine_booking_search_per_adult_label);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(i, new Object[]{StringExtensionsKt.removeParenthesis(StringsKt.replace$default(adultPrice, string, "", false, 4, (Object) null))});
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextViewExtensionsKt.setTextWithVisibility(textView7, StringsKt.replace$default(string2, "to", StringUtils.DASH_SYMBOL, false, 4, (Object) null));
            TextView textView8 = binding.tvDineSearchResultTaxAndGratuityFooter;
            Intrinsics.checkNotNullExpressionValue(textView8, "tvDineSearchResultTaxAndGratuityFooter");
            ViewExtensionsKt.setAsVisible(textView8);
        } else {
            TextView textView9 = binding.tvDinePackagePrixFixeMeal;
            Intrinsics.checkNotNullExpressionValue(textView9, "tvDinePackagePrixFixeMeal");
            ViewExtensionsKt.setAsGone(textView9);
        }
        if (!y.b(facilityModel.getImageUrl())) {
            v.h().l(facilityModel.getImageUrl()).j(binding.imgRestaurantDetail);
        }
        String description = facilityModel.getDescription();
        if (description.length() > 0) {
            binding.tvRestaurantDescription.setMovementMethod(LinkMovementMethod.getInstance());
            binding.tvRestaurantDescription.setText(StringsKt.trim(StringExtensionsKt.toHtml(StringsKt.replace$default(StringsKt.replace$default(description, DineConstants.DEEP_LINK_QUERY_PARAMETER_FOUNDATION_TRUE, "", false, 4, (Object) null), DineConstants.DEEP_LINK_QUERY_PARAMETER_ENCODED_FOUNDATION_TRUE, "", false, 4, (Object) null))));
        }
    }

    private final void setupHeaderVisibility() {
        getHeaderActions().showTitle(false);
        com.disney.wdpro.support.util.b bVar = this.accessibilityUtil;
        if (bVar != null) {
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("accessibilityUtil");
                bVar = null;
            }
            if (bVar.w()) {
                SnowballHeader snowballHeader = getBinding().detailHeader;
                Intrinsics.checkNotNullExpressionValue(snowballHeader, "detailHeader");
                ViewExtensionsKt.setAsGone(snowballHeader);
                return;
            }
        }
        SnowballHeader snowballHeader2 = getBinding().detailHeader;
        Intrinsics.checkNotNullExpressionValue(snowballHeader2, "detailHeader");
        ViewExtensionsKt.setAsVisible(snowballHeader2);
        getBinding().ablDineRestaurantDetails.addOnOffsetChangedListener((AppBarLayout.h) this.addOnOffsetChangedListener.getValue());
    }

    private final void setupSearchResults(Map<ExplorerDiningProduct, ? extends List<SearchResultTimeModel>> searchResultMap, List<SearchResultTimeModel> searchResultList, ro.x finderItem, ro.x childFinderItem, Boolean showViewAvailableOptionsCTA) {
        LayoutDineRestaurantDetailsBinding binding = getBinding();
        if (com.disney.wdpro.commons.utils.d.b(searchResultMap) && com.disney.wdpro.commons.utils.d.a(searchResultList)) {
            View view = binding.viewSectionDivider;
            Intrinsics.checkNotNullExpressionValue(view, "viewSectionDivider");
            ViewExtensionsKt.setAsGone(view);
            FrameLayout frameLayout = binding.frameLayoutTimeView;
            Intrinsics.checkNotNullExpressionValue(frameLayout, "frameLayoutTimeView");
            ViewExtensionsKt.setAsGone(frameLayout);
            LinearLayout linearLayout = binding.llTimeView;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "llTimeView");
            ViewExtensionsKt.setAsGone(linearLayout);
            return;
        }
        View view2 = binding.viewSectionDivider;
        Intrinsics.checkNotNullExpressionValue(view2, "viewSectionDivider");
        ViewExtensionsKt.setAsVisible(view2);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (Intrinsics.areEqual(showViewAvailableOptionsCTA, Boolean.TRUE)) {
            Intrinsics.checkNotNull(layoutInflaterFrom);
            LinearLayout linearLayout2 = binding.llTimeView;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "llTimeView");
            createViewAvailableOptionsButton(layoutInflaterFrom, linearLayout2);
            return;
        }
        Intrinsics.checkNotNull(layoutInflaterFrom);
        LinearLayout linearLayout3 = binding.llTimeView;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "llTimeView");
        createAndAddTimeSlider(layoutInflaterFrom, linearLayout3, searchResultMap, searchResultList, finderItem, childFinderItem);
    }

    private final void showResultListProgress(boolean show) {
        LayoutDineRestaurantDetailsBinding binding = getBinding();
        LinearLayout linearLayout = binding.llTimeView;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llTimeView");
        ViewExtensionsKt.setAsVisibleOrGone(linearLayout, !show);
        ProgressWheel progressWheel = binding.timeViewLoader;
        Intrinsics.checkNotNullExpressionValue(progressWheel, "timeViewLoader");
        ViewExtensionsKt.setAsVisibleOrGone(progressWheel, show);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewState(RestaurantDetailState state) {
        if (state instanceof RestaurantDetailState.InitialLoading) {
            onInitialLoadingState((RestaurantDetailState.InitialLoading) state);
            return;
        }
        if (state instanceof RestaurantDetailState.DetailsLoaded) {
            onDetailsLoadedState(((RestaurantDetailState.DetailsLoaded) state).getRestaurantDetailModelWrapper());
            return;
        }
        if (state instanceof RestaurantDetailState.ResultTimeSelected) {
            onResultTimeSelectedState();
            return;
        }
        if (state instanceof RestaurantDetailState.DetailsLoadFailure) {
            onDetailsLoadFailureState();
            return;
        }
        if (state instanceof RestaurantDetailState.ServiceError) {
            RestaurantDetailState.ServiceError serviceError = (RestaurantDetailState.ServiceError) state;
            onServiceErrorState(serviceError.getErrorTitle(), serviceError.getErrorMessage());
        } else if (state instanceof RestaurantDetailState.CreateOrderSuccess) {
            onCreateOrderSuccessState();
        } else if (state instanceof RestaurantDetailState.ShowMenuHeader) {
            onShowMenuHeader();
        } else if (state instanceof RestaurantDetailState.ShowWalkUpDetails) {
            onShowWalkUpDetails(((RestaurantDetailState.ShowWalkUpDetails) state).getWalkUpSearchResult());
        }
    }

    @NotNull
    public final RestaurantDetailCTAProvider getCtaProvider() {
        RestaurantDetailCTAProvider restaurantDetailCTAProvider = this.ctaProvider;
        if (restaurantDetailCTAProvider != null) {
            return restaurantDetailCTAProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ctaProvider");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> getDineActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final DineConfiguration getDineConfiguration() {
        DineConfiguration dineConfiguration = this.dineConfiguration;
        if (dineConfiguration != null) {
            return dineConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineConfiguration");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel> getDineRestaurantDetailViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel> kVar = this.dineRestaurantDetailViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineRestaurantDetailViewModelFactory");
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
    public final LiveConfigurations getLiveConfigurations() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException(DineCrashHelper.DINE_RESERVATION_TIME);
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        RestaurantDetailModel restaurantDetailModel;
        super.onActivityCreated(savedInstanceState);
        SingleLiveEventMediator<RestaurantDetailState> stateLiveData$dine_ui_release = getRestaurantDetailViewModel().getStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, stateLiveData$dine_ui_release);
        stateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.updateViewState((RestaurantDetailState) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getDineActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.RestaurantDetailFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        Bundle arguments = getArguments();
        if (arguments == null || (restaurantDetailModel = (RestaurantDetailModel) arguments.getParcelable(ARG_DETAIL_MODEL)) == null) {
            throw new IllegalArgumentException("Create this Fragment with createNavigationEntry.");
        }
        this.restaurantDetailModel = restaurantDetailModel;
        RestaurantDetailModel restaurantDetailModel2 = null;
        if (savedInstanceState != null) {
            getRestaurantDetailViewModel().onRestore$dine_ui_release(savedInstanceState);
        } else {
            DineRestaurantDetailViewModel restaurantDetailViewModel = getRestaurantDetailViewModel();
            RestaurantDetailModel restaurantDetailModel3 = this.restaurantDetailModel;
            if (restaurantDetailModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
                restaurantDetailModel3 = null;
            }
            restaurantDetailViewModel.startFlow(restaurantDetailModel3);
        }
        HeaderActions headerActions = getHeaderActions();
        RestaurantDetailModel restaurantDetailModel4 = this.restaurantDetailModel;
        if (restaurantDetailModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
            restaurantDetailModel4 = null;
        }
        headerActions.updateTitle(restaurantDetailModel4.getFinderItem().getName());
        SnowballHeader snowballHeader = getBinding().detailHeader;
        RestaurantDetailModel restaurantDetailModel5 = this.restaurantDetailModel;
        if (restaurantDetailModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restaurantDetailModel");
        } else {
            restaurantDetailModel2 = restaurantDetailModel5;
        }
        snowballHeader.setHeaderTitle(restaurantDetailModel2.getFinderItem().getName());
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getRestaurantDetailViewModel());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = LayoutDineRestaurantDetailsBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getRestaurantDetailViewModel().onSaveInstance$dine_ui_release(outState);
    }

    @Override // com.disney.wdpro.commons.f
    public void onStart() {
        super.onStart();
        setupHeaderVisibility();
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        getBinding().ablDineRestaurantDetails.removeOnOffsetChangedListener((AppBarLayout.h) this.addOnOffsetChangedListener.getValue());
        getHeaderActions().showTitle(true);
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        if (context != null) {
            ContextUtils.runIfScreenReaderOn(context, new Function0() { // from class: com.disney.wdpro.dine.mvvm.restaurant.i
                public final Object invoke() {
                    return RestaurantDetailFragment.onViewCreated$lambda$0$0(this.a);
                }
            });
            com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(context);
            Intrinsics.checkNotNullExpressionValue(bVarR, "getInstance(...)");
            this.accessibilityUtil = bVarR;
        }
    }

    public final void setCtaProvider(@NotNull RestaurantDetailCTAProvider restaurantDetailCTAProvider) {
        Intrinsics.checkNotNullParameter(restaurantDetailCTAProvider, "<set-?>");
        this.ctaProvider = restaurantDetailCTAProvider;
    }

    public final void setDineActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }

    public final void setDineConfiguration(@NotNull DineConfiguration dineConfiguration) {
        Intrinsics.checkNotNullParameter(dineConfiguration, "<set-?>");
        this.dineConfiguration = dineConfiguration;
    }

    public final void setDineRestaurantDetailViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<DineRestaurantDetailViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineRestaurantDetailViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setLiveConfigurations(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "<set-?>");
        this.liveConfigurations = liveConfigurations;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }
}
