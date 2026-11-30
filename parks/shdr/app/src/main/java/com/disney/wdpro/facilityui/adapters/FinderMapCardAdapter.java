package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.google.common.base.Strings;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001LBA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020!J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0016J\u0018\u00105\u001a\u00020-2\u0006\u00106\u001a\u0002002\u0006\u00107\u001a\u000204H\u0016J \u00108\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u00107\u001a\u000204H\u0002J \u0010;\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u00107\u001a\u000204H\u0002J\u0018\u0010<\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u0010=\u001a\u00020>H\u0002J \u0010?\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u00107\u001a\u000204H\u0002J\u0012\u0010@\u001a\u0004\u0018\u00010:2\u0006\u00109\u001a\u00020:H\u0002J\u001a\u0010A\u001a\u00020B2\u0006\u00109\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010:H\u0002J*\u0010D\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010:2\u0006\u0010E\u001a\u00020BH\u0002J \u0010F\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\u0006\u0010E\u001a\u00020BH\u0002J\"\u0010G\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010:H\u0002J\"\u0010H\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:2\b\u0010C\u001a\u0004\u0018\u00010:H\u0002J\u0018\u0010I\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00107\u001a\u000204H\u0002J\u0018\u0010J\u001a\u00020-2\u0006\u00106\u001a\u00020'2\u0006\u00109\u001a\u00020:H\u0002J\u0010\u0010K\u001a\u00020-2\u0006\u00106\u001a\u00020'H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020'X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006M"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FinderMapCardAdapter;", "Lcom/disney/wdpro/facilityui/adapters/FinderListAdapter;", "context", "Landroid/content/Context;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "getContext", "()Landroid/content/Context;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getFacilityUIManager", "()Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "mapClickListener", "Lcom/disney/wdpro/facilityui/adapters/FinderMapCardAdapter$MapCardClickListener;", "getMapClickListener", "()Lcom/disney/wdpro/facilityui/adapters/FinderMapCardAdapter$MapCardClickListener;", "setMapClickListener", "(Lcom/disney/wdpro/facilityui/adapters/FinderMapCardAdapter$MapCardClickListener;)V", "mapViewHolder", "Lcom/disney/wdpro/facilityui/adapters/FinderListViewHolder;", "getMapViewHolder", "()Lcom/disney/wdpro/facilityui/adapters/FinderListViewHolder;", "setMapViewHolder", "(Lcom/disney/wdpro/facilityui/adapters/FinderListViewHolder;)V", "setMapCardClickListener", "", "clickListener", "onCreateViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "viewHolder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "initItemViewDataBinding", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "bindImage", "bindDefaultImage", "facilityType", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "loadHeaderImage", "getAncestor", "getStatusString", "", "ancestor", "bindShowTimes", "statusString", "bindStatus", "bindTimeSlot", "bindPromotions", "hideDividerOnLastPosition", "bindNavigation", "bindClickListeners", "MapCardClickListener", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderMapCardAdapter extends FinderListAdapter {
    private final ACPUtils acpUtils;
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private final FacilityDAO facilityDAO;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityUIManager facilityUIManager;
    public MapCardClickListener mapClickListener;
    public FinderListViewHolder mapViewHolder;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/facilityui/adapters/FinderMapCardAdapter$MapCardClickListener;", "", "collectClick", "", "navigateClick", "itemClick", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface MapCardClickListener {
        void collectClick();

        void itemClick();

        void navigateClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FinderMapCardAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityDAO facilityDAO, ACPUtils acpUtils, AuthenticationManager authenticationManager, FacilityUIManager facilityUIManager) {
        super(context, facilityLocationRule, facilityStatusRule, facilityDAO, facilityUIManager, authenticationManager, acpUtils);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        this.context = context;
        this.facilityLocationRule = facilityLocationRule;
        this.facilityStatusRule = facilityStatusRule;
        this.facilityDAO = facilityDAO;
        this.acpUtils = acpUtils;
        this.authenticationManager = authenticationManager;
        this.facilityUIManager = facilityUIManager;
    }

    private final void bindClickListeners(FinderListViewHolder viewHolder) {
        viewHolder.collectView.setOnClickListener(new DebouncedOnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter.bindClickListeners.1
            {
                super(1500L);
            }

            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View v) {
                FinderMapCardAdapter.this.getMapClickListener().collectClick();
            }
        });
        viewHolder.navigationTxt.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderMapCardAdapter.bindClickListeners$lambda$0(this.f$0, view);
            }
        });
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FinderMapCardAdapter.bindClickListeners$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindClickListeners$lambda$0(FinderMapCardAdapter finderMapCardAdapter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderMapCardAdapter.getMapClickListener().navigateClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void bindClickListeners$lambda$1(FinderMapCardAdapter finderMapCardAdapter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        finderMapCardAdapter.getMapClickListener().itemClick();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void bindDefaultImage(FinderListViewHolder viewHolder, FacilityType facilityType) {
        if (!shouldShowLocalImage(facilityType)) {
            viewHolder.defaultImageView.setVisibility(8);
            viewHolder.defaultImage.setVisibility(0);
            return;
        }
        viewHolder.defaultImageView.setVisibility(0);
        viewHolder.defaultImage.setVisibility(8);
        int title = facilityType.getTitle();
        if (title == R.string.facility_type_shopping) {
            viewHolder.defaultImageView.setBackgroundResource(R.drawable.shop);
        } else if (title == R.string.facility_type_dining) {
            viewHolder.defaultImageView.setBackgroundResource(R.drawable.restaurant);
        } else if (title == R.string.facility_type_tours) {
            viewHolder.defaultImageView.setBackgroundResource(R.drawable.ic_disney_tours_unselect);
        }
    }

    private final void bindImage(FinderListViewHolder viewHolder, FinderItem finderItem, int position) {
        FacilityType facilityType = finderItem.getFacilityType();
        viewHolder.defaultImage.setText(facilityType.getFinderIcon());
        if (finderItem.isLoading()) {
            return;
        }
        viewHolder.image.setVisibility(8);
        Intrinsics.checkNotNull(facilityType);
        bindDefaultImage(viewHolder, facilityType);
        if (viewHolder.getViewHolderType() == FinderListViewHolder.ViewHolderType.MAP) {
            finderItem.setLoading(true);
        }
        loadHeaderImage(viewHolder, finderItem, position);
    }

    private final void bindNavigation(FinderListViewHolder viewHolder, FinderItem finderItem) {
        if (FinderDistanceUtil.shouldShowDistance(finderItem, this.context)) {
            viewHolder.navigationDistance.setVisibility(0);
            viewHolder.navigationDividerView.setVisibility(0);
            TextView textView = viewHolder.navigationDistance;
            Context context = this.context;
            Double lineDistance = finderItem.getLineDistance();
            Intrinsics.checkNotNullExpressionValue(lineDistance, "getLineDistance(...)");
            textView.setText(FinderDistanceUtil.getFormatDistance(context, lineDistance.doubleValue()));
        } else {
            viewHolder.navigationDividerView.setVisibility(8);
            viewHolder.navigationDistance.setVisibility(8);
        }
        String locationString = this.facilityLocationRule.getLocationString(finderItem);
        if (locationString == null) {
            locationString = "";
        }
        if (TextUtils.isEmpty(locationString)) {
            viewHolder.navigationDividerView.setVisibility(8);
        } else {
            viewHolder.navigationLocation.setText(locationString);
        }
        viewHolder.navigationTxt.setVisibility(this.acpUtils.isNavigationToggleOff() ? 8 : 0);
        if (viewHolder.navigationTxt.getVisibility() == 8) {
            ViewGroup.LayoutParams layoutParams = viewHolder.middleContent.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.addRule(11);
            viewHolder.middleContent.setLayoutParams(layoutParams2);
        }
    }

    private final void bindPromotions(FinderListViewHolder viewHolder, FinderItem finderItem, FinderItem ancestor) {
        String id;
        if (ancestor == null || (id = ancestor.getId()) == null) {
            id = finderItem.getId();
        }
        viewHolder.dpaLayout.setVisibility(PropertyUtil.isDPAFacility(this.tickets, id) ? 0 : 8);
        viewHolder.couponLayout.setVisibility(PropertyUtil.isCouponFacility(this.coupons, id) ? 0 : 8);
    }

    private final void bindShowTimes(FinderListViewHolder viewHolder, FinderItem finderItem, FinderItem ancestor, CharSequence statusString) {
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        FinderItem finderItem2 = ancestor == null ? finderItem : ancestor;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facets;
        FinderAdapterUtils.setENTInfoOrHide(viewHolder.showTimesLayout, viewHolder.status, this.context, FinderAdapterUtils.getShowTimes(facilityUIManager, facilityStatusRule, finderItem2, arrayListMultimap != null ? arrayListMultimap.get((Object) finderItem.getId()) : CollectionsKt.emptyList(), this.waitTimesEvent, this.schedulesEvent, TextUtils.isEmpty(statusString)));
    }

    private final void bindStatus(FinderListViewHolder viewHolder, FinderItem finderItem, CharSequence statusString) {
        FinderAdapterUtils.setStatusTextOrHide(this.facilityStatusRule, viewHolder.statusLayout, viewHolder.waitTimeLayout, viewHolder.statusString, viewHolder.waitTime, statusString, finderItem, this.waitTimesEvent, this.schedulesEvent);
    }

    private final void bindTimeSlot(FinderListViewHolder viewHolder, FinderItem finderItem, FinderItem ancestor) {
        String id;
        if (ancestor == null || (id = ancestor.getId()) == null) {
            id = finderItem.getId();
        }
        FinderAdapterUtils.setDSPTextOrHide(viewHolder.describeContainer, viewHolder.timeSlot, this.context, PropertyUtil.getDSPTimeSlot(id, this.context));
    }

    private final FinderItem getAncestor(FinderItem finderItem) {
        ImmutableMap<String, FinderItem> immutableMap = this.ancestors;
        if (immutableMap == null || immutableMap.get(finderItem.getAncestorFacilityId()) == null) {
            return null;
        }
        return this.ancestors.get(finderItem.getAncestorFacilityId());
    }

    private final CharSequence getStatusString(FinderItem finderItem, FinderItem ancestor) {
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        if (ancestor == null) {
            ancestor = finderItem;
        }
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facets;
        CharSequence listStatus = facilityStatusRule.getListStatus(ancestor, arrayListMultimap != null ? arrayListMultimap.get((Object) finderItem.getId()) : CollectionsKt.emptyList(), this.waitTimesEvent, this.schedulesEvent);
        Intrinsics.checkNotNullExpressionValue(listStatus, "getListStatus(...)");
        return listStatus;
    }

    private final void hideDividerOnLastPosition(FinderListViewHolder viewHolder, int position) {
        View view = viewHolder.divider;
        if (view == null) {
            return;
        }
        view.setVisibility(position == getFacilities().size() + (-1) ? 8 : 0);
    }

    private final void initItemViewDataBinding(FinderListViewHolder viewHolder, FinderItem finderItem, int position) {
        viewHolder.finderItem = finderItem;
        bindImage(viewHolder, finderItem, position);
        FinderItem ancestor = getAncestor(finderItem);
        FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
        String finderItemTitle = finderItemUtils.getFinderItemTitle(finderItem, null);
        FinderAdapterUtils.setTextOrHide(viewHolder.title, Html.fromHtml(finderItemTitle, 0));
        ArrayListMultimap<String, FacilityFacet> facets = this.facets;
        Intrinsics.checkNotNullExpressionValue(facets, "facets");
        String mainMapFacilityCardLabel = finderItemUtils.getMainMapFacilityCardLabel(finderItem, facets);
        FinderAdapterUtils.setTextOrHide(viewHolder.location, mainMapFacilityCardLabel);
        CharSequence statusString = getStatusString(finderItem, ancestor);
        bindShowTimes(viewHolder, finderItem, ancestor, statusString);
        bindStatus(viewHolder, finderItem, statusString);
        bindTimeSlot(viewHolder, finderItem, ancestor);
        bindPromotions(viewHolder, finderItem, ancestor);
        PropertyUtil.displayPlanTagView(this.acpUtils, viewHolder.planTagView, finderItem, this.authenticationManager.isUserAuthenticated());
        hideDividerOnLastPosition(viewHolder, position);
        AccessibilityUtil.setCompositeViewContentDescription(viewHolder.itemView, finderItemTitle, mainMapFacilityCardLabel, statusString.toString(), this.resources.getString(com.disney.wdpro.support.R.string.accessibility_button_suffix));
        bindNavigation(viewHolder, finderItem);
        bindClickListeners(viewHolder);
    }

    private final void loadHeaderImage(final FinderListViewHolder viewHolder, final FinderItem finderItem, final int position) {
        String facilityHeaderImage = FinderItemUtils.INSTANCE.getFacilityHeaderImage(finderItem, true);
        if (Strings.isNullOrEmpty(facilityHeaderImage)) {
            return;
        }
        Picasso.get().load(facilityHeaderImage).config(Bitmap.Config.RGB_565).tag(getPicassoTag()).into(viewHolder.image, new Callback() { // from class: com.disney.wdpro.facilityui.adapters.FinderMapCardAdapter.loadHeaderImage.1
            @Override // com.squareup.picasso.Callback
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                FinderListAdapter.ImageDownloadListener imageDownloadListener = this.imageDownloadListener;
                if (imageDownloadListener != null) {
                    imageDownloadListener.onImageDownloaded(position, false);
                }
                finderItem.setLoading(false);
            }

            @Override // com.squareup.picasso.Callback
            public void onSuccess() {
                viewHolder.defaultImage.setVisibility(8);
                viewHolder.defaultImageView.setVisibility(8);
                viewHolder.image.setVisibility(0);
                int bindingAdapterPosition = viewHolder.getBindingAdapterPosition();
                FinderMapCardAdapter finderMapCardAdapter = this;
                if (finderMapCardAdapter.imageDownloadListener != null && !finderMapCardAdapter.downloadImages.contains(Integer.valueOf(bindingAdapterPosition))) {
                    this.downloadImages.add(Integer.valueOf(bindingAdapterPosition));
                    this.imageDownloadListener.onImageDownloaded(bindingAdapterPosition, true);
                }
                finderItem.setLoading(false);
            }
        });
    }

    public final ACPUtils getAcpUtils() {
        return this.acpUtils;
    }

    public final AuthenticationManager getAuthenticationManager() {
        return this.authenticationManager;
    }

    public final Context getContext() {
        return this.context;
    }

    public final FacilityDAO getFacilityDAO() {
        return this.facilityDAO;
    }

    public final FacilityLocationRule getFacilityLocationRule() {
        return this.facilityLocationRule;
    }

    public final FacilityStatusRule getFacilityStatusRule() {
        return this.facilityStatusRule;
    }

    public final FacilityUIManager getFacilityUIManager() {
        return this.facilityUIManager;
    }

    public final MapCardClickListener getMapClickListener() {
        MapCardClickListener mapCardClickListener = this.mapClickListener;
        if (mapCardClickListener != null) {
            return mapCardClickListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapClickListener");
        return null;
    }

    public final FinderListViewHolder getMapViewHolder() {
        FinderListViewHolder finderListViewHolder = this.mapViewHolder;
        if (finderListViewHolder != null) {
            return finderListViewHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapViewHolder");
        return null;
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int position) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, position);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        FinderItem finderItem = getFacilities().get(position);
        if (viewHolder instanceof FinderListViewHolder) {
            Intrinsics.checkNotNull(finderItem);
            initItemViewDataBinding((FinderListViewHolder) viewHolder, finderItem, position);
        }
    }

    @Override // com.disney.wdpro.facilityui.adapters.FinderListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cell_finder_map_card, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        setMapViewHolder(new FinderListViewHolder(viewInflate));
        return getMapViewHolder();
    }

    public final void setMapCardClickListener(MapCardClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        setMapClickListener(clickListener);
    }

    public final void setMapClickListener(MapCardClickListener mapCardClickListener) {
        Intrinsics.checkNotNullParameter(mapCardClickListener, "<set-?>");
        this.mapClickListener = mapCardClickListener;
    }

    public final void setMapViewHolder(FinderListViewHolder finderListViewHolder) {
        Intrinsics.checkNotNullParameter(finderListViewHolder, "<set-?>");
        this.mapViewHolder = finderListViewHolder;
    }
}
