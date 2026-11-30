package com.disney.wdpro.facilityui.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.FinderItemUtils;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.google.common.base.Strings;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableMap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderListAdapter extends RecyclerView.Adapter {
    private final ACPUtils acpUtils;
    public ImmutableMap<String, FinderItem> ancestors;
    private final AuthenticationManager authenticationManager;
    private Context context;
    public ArrayListMultimap<String, String> coupons;
    public ArrayListMultimap<String, FacilityFacet> detailFacets;
    private String distanceTag;
    public ArrayListMultimap<String, FacilityFacet> facets;
    private List<FinderItem> facilities;
    FacilityDAO facilityDAO;
    private final FacilityLocationRule facilityLocationRule;
    private final FacilityStatusRule facilityStatusRule;
    private final FacilityUIManager facilityUIManager;
    public ImageDownloadListener imageDownloadListener;
    public Boolean isSearchList;
    public Boolean isShowBackFillView;
    private boolean isShowCouponTag;
    private boolean isShowDPATag;
    public ArrayListMultimap<String, FacilityFacet> listFacets;
    private Object picassoTag;
    public Resources resources;
    public SchedulesEvent schedulesEvent;
    public boolean showLocation;
    private CharSequence showTimeTag;
    private CharSequence statusTag;
    public ArrayListMultimap<String, RelatedTickets> tickets;
    public WaitTimesEvent waitTimesEvent;
    private int DEFAULT_VIEW_TYPE = 0;
    private int NO_RESULT_VIEW_TYPE = 1;
    private int AD_HOCK_VIEW_TYPE = 2;
    public Set<Integer> downloadImages = new HashSet();

    public interface ImageDownloadListener {
        void onImageDownloaded(int i, boolean z);
    }

    @Inject
    public FinderListAdapter(Context context, FacilityLocationRule facilityLocationRule, FacilityStatusRule facilityStatusRule, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager, AuthenticationManager authenticationManager, ACPUtils aCPUtils) {
        Boolean bool = Boolean.FALSE;
        this.isSearchList = bool;
        this.isShowBackFillView = bool;
        this.showLocation = false;
        this.distanceTag = "";
        this.facilityLocationRule = facilityLocationRule;
        this.context = context;
        this.resources = context.getResources();
        this.facilityStatusRule = facilityStatusRule;
        this.facilityDAO = facilityDAO;
        this.facets = ArrayListMultimap.create();
        this.picassoTag = "Picasso tag";
        this.facilityUIManager = facilityUIManager;
        this.authenticationManager = authenticationManager;
        this.acpUtils = aCPUtils;
    }

    private ViewGroup.MarginLayoutParams getItemViewLayoutParams(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        if (i == 0 && !this.isShowBackFillView.booleanValue()) {
            marginLayoutParams.topMargin = DensityUtils.INSTANCE.dipToPx(this.context, 12.0f);
        }
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        marginLayoutParams.bottomMargin = densityUtils.dipToPx(this.context, 12.0f);
        marginLayoutParams.leftMargin = densityUtils.dipToPx(this.context, 14.0f);
        marginLayoutParams.rightMargin = densityUtils.dipToPx(this.context, 14.0f);
        return marginLayoutParams;
    }

    private void initAdHockItemViewDataBinding(FinderListAdHockViewHolder finderListAdHockViewHolder, int i) {
        SearchFinderItem searchFinderItem = FinderUtils.INSTANCE.getSearchFinderItem(this.facilities.get(i));
        if (searchFinderItem == null || searchFinderItem.getSearchInfo() == null) {
            return;
        }
        finderListAdHockViewHolder.setSearchFinderItem(searchFinderItem);
        SearchFacilityInfo searchInfo = searchFinderItem.getSearchInfo();
        finderListAdHockViewHolder.getTitleTv().setText(searchInfo.getTitle());
        finderListAdHockViewHolder.getDescriptionTv().setText(searchInfo.getDescription());
        List<String> tag = searchInfo.getTag();
        if (tag == null || tag.size() <= 0) {
            finderListAdHockViewHolder.getTagFlowLayout().setVisibility(8);
        } else {
            finderListAdHockViewHolder.getTagFlowLayout().setViewSpacing(6.0f);
            finderListAdHockViewHolder.getTagFlowLayout().setSubTextColor(R.color.dpa_label_color);
            finderListAdHockViewHolder.getTagFlowLayout().setSubTextBackgroundRe(R.drawable.search_item_tag_bg);
            finderListAdHockViewHolder.getTagFlowLayout().initData(tag.get(0));
            finderListAdHockViewHolder.getTagFlowLayout().setVisibility(0);
        }
        Glide.with(this.context).load(searchInfo.getMediaUrl()).into(finderListAdHockViewHolder.getRightIv());
        finderListAdHockViewHolder.getRightIv().requestLayout();
    }

    private void initFacilityItemDataBinding(final FinderItem finderItem, final FinderListViewHolder finderListViewHolder, final int i) {
        if (finderItem == null) {
            return;
        }
        finderListViewHolder.finderItem = finderItem;
        FacilityType facilityType = finderItem.getFacilityType();
        finderListViewHolder.defaultImage.setText(facilityType.getFinderIcon());
        if (!finderItem.isLoading()) {
            finderListViewHolder.image.setVisibility(8);
            if (shouldShowLocalImage(facilityType)) {
                finderListViewHolder.defaultImageView.setVisibility(0);
                finderListViewHolder.defaultImage.setVisibility(8);
                int title = facilityType.getTitle();
                if (title == R.string.facility_type_shopping) {
                    finderListViewHolder.defaultImageView.setBackground(this.context.getDrawable(R.drawable.shop));
                } else if (title == R.string.facility_type_dining) {
                    finderListViewHolder.defaultImageView.setBackground(this.context.getDrawable(R.drawable.restaurant));
                } else if (title == R.string.facility_type_tours) {
                    finderListViewHolder.defaultImageView.setBackgroundResource(R.drawable.ic_disney_tours_unselect);
                }
            } else {
                finderListViewHolder.defaultImageView.setVisibility(8);
                finderListViewHolder.defaultImage.setVisibility(0);
            }
            if (finderListViewHolder.getViewHolderType() == FinderListViewHolder.ViewHolderType.MAP) {
                finderItem.setLoading(true);
            }
            String facilityHeaderImage = FinderItemUtils.INSTANCE.getFacilityHeaderImage(finderItem, true);
            if (!Strings.isNullOrEmpty(facilityHeaderImage)) {
                Picasso.get().load(facilityHeaderImage).config(Bitmap.Config.RGB_565).tag(this.picassoTag).into(finderListViewHolder.image, new Callback() { // from class: com.disney.wdpro.facilityui.adapters.FinderListAdapter.1
                    @Override // com.squareup.picasso.Callback
                    public void onError(Exception exc) {
                        ImageDownloadListener imageDownloadListener = FinderListAdapter.this.imageDownloadListener;
                        if (imageDownloadListener != null) {
                            imageDownloadListener.onImageDownloaded(i, false);
                        }
                        finderItem.setLoading(false);
                    }

                    @Override // com.squareup.picasso.Callback
                    public void onSuccess() {
                        finderListViewHolder.defaultImage.setVisibility(8);
                        finderListViewHolder.defaultImageView.setVisibility(8);
                        finderListViewHolder.image.setVisibility(0);
                        int adapterPosition = finderListViewHolder.getAdapterPosition();
                        FinderListAdapter finderListAdapter = FinderListAdapter.this;
                        if (finderListAdapter.imageDownloadListener != null && !finderListAdapter.downloadImages.contains(Integer.valueOf(adapterPosition))) {
                            FinderListAdapter.this.downloadImages.add(Integer.valueOf(adapterPosition));
                            FinderListAdapter.this.imageDownloadListener.onImageDownloaded(adapterPosition, true);
                        }
                        finderItem.setLoading(false);
                    }
                });
            }
        }
        ImmutableMap<String, FinderItem> immutableMap = this.ancestors;
        FinderItem finderItem2 = (immutableMap == null || immutableMap.get(finderItem.getAncestorFacilityId()) == null) ? null : this.ancestors.get(finderItem.getAncestorFacilityId());
        LinearLayout linearLayout = finderListViewHolder.finderItemLinearLayout;
        if (linearLayout != null) {
            linearLayout.setContentDescription(finderItem.getName());
        }
        FinderItemUtils finderItemUtils = FinderItemUtils.INSTANCE;
        String finderItemTitle = finderItemUtils.getFinderItemTitle(finderItem, null);
        FinderAdapterUtils.setTextOrHide(finderListViewHolder.title, Html.fromHtml(finderItemTitle));
        String facilityLocationLabel = finderItemUtils.getFacilityLocationLabel(this.context, finderItem, this.facilityLocationRule, this.facets, true);
        FinderAdapterUtils.setTextOrHide(finderListViewHolder.location, facilityLocationLabel);
        FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
        FinderItem finderItem3 = finderItem2 != null ? finderItem2 : finderItem;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facets;
        this.statusTag = facilityStatusRule.getListStatus(finderItem3, arrayListMultimap != null ? arrayListMultimap.get((Object) finderItem.getId()) : Collections.EMPTY_LIST, this.waitTimesEvent, this.schedulesEvent);
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        FacilityStatusRule facilityStatusRule2 = this.facilityStatusRule;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap2 = this.facets;
        CharSequence showTimes = FinderAdapterUtils.getShowTimes(facilityUIManager, facilityStatusRule2, finderItem, arrayListMultimap2 != null ? arrayListMultimap2.get((Object) finderItem.getId()) : Collections.EMPTY_LIST, this.waitTimesEvent, this.schedulesEvent, TextUtils.isEmpty(this.statusTag));
        this.showTimeTag = showTimes;
        FinderAdapterUtils.setENTInfoOrHide(finderListViewHolder.showTimesLayout, finderListViewHolder.status, this.context, showTimes);
        FinderAdapterUtils.setStatusTextOrHide(this.facilityStatusRule, finderListViewHolder.statusLayout, finderListViewHolder.waitTimeLayout, finderListViewHolder.statusString, finderListViewHolder.waitTime, this.statusTag, finderItem, this.waitTimesEvent, this.schedulesEvent);
        FinderAdapterUtils.setDSPTextOrHide(finderListViewHolder.describeContainer, finderListViewHolder.timeSlot, this.context, PropertyUtil.getDSPTimeSlot(finderItem.getId(), this.context));
        boolean zIsDPAFacility = PropertyUtil.isDPAFacility(this.tickets, finderItem.getId());
        this.isShowDPATag = zIsDPAFacility;
        finderListViewHolder.dpaLayout.setVisibility(zIsDPAFacility ? 0 : 8);
        boolean zIsShowFacilityCouponTag = PropertyUtil.isShowFacilityCouponTag(this.coupons, finderItem);
        this.isShowCouponTag = zIsShowFacilityCouponTag;
        finderListViewHolder.couponLayout.setVisibility(zIsShowFacilityCouponTag ? 0 : 8);
        if (FinderDistanceUtil.shouldShowDistance(finderItem, this.context)) {
            this.distanceTag = FinderDistanceUtil.getFormatDistance(this.context, finderItem.getLineDistance().doubleValue());
            finderListViewHolder.distance.setVisibility(0);
            finderListViewHolder.dividerView.setVisibility(TextUtils.isEmpty(facilityLocationLabel) ? 8 : 0);
            finderListViewHolder.distance.setText(this.distanceTag);
        } else {
            finderListViewHolder.dividerView.setVisibility(8);
            finderListViewHolder.distance.setVisibility(8);
        }
        if (TextUtils.isEmpty(finderListViewHolder.distance.getText()) && TextUtils.isEmpty(facilityLocationLabel)) {
            finderListViewHolder.normalFacetLayout.setVisibility(8);
        } else {
            finderListViewHolder.normalFacetLayout.setVisibility(0);
        }
        PropertyUtil.displayPlanTagView(this.acpUtils, finderListViewHolder.planTagView, finderItem, (!FinderUtils.INSTANCE.isShowTodayPlanList() || this.isSearchList.booleanValue()) && this.authenticationManager.isUserAuthenticated());
        setDividerView(finderListViewHolder, i);
        if (AccessibilityUtil.getInstance(finderListViewHolder.itemView.getContext()).isAccessibilityService()) {
            String string = this.isShowDPATag ? this.context.getString(R.string.item_dpa) : "";
            String string2 = this.isShowCouponTag ? this.context.getString(R.string.item_coupon) : "";
            String timeSlotTagString = FinderAdapterUtils.getTimeSlotTagString(this.context, PropertyUtil.getDSPTimeSlot(finderItem.getId(), this.context));
            String strValueOf = String.valueOf(this.statusTag);
            if (!TextUtils.isEmpty(strValueOf) && TextUtils.isDigitsOnly(strValueOf)) {
                strValueOf = this.context.getString(R.string.accessibility_finder_list_item_wait_time_content_description, this.statusTag);
            }
            AccessibilityUtil.setCompositeViewContentDescription(finderListViewHolder.itemView, finderItemTitle, this.distanceTag, facilityLocationLabel, strValueOf, string, string2, String.valueOf(this.showTimeTag), timeSlotTagString);
        }
    }

    private void initNoResultItemViewDataBinding(FinderListNoResultViewHolder finderListNoResultViewHolder, int i) {
        finderListNoResultViewHolder.getMayLikeIv().setVisibility(getItemCount() > 1 ? 0 : 8);
        finderListNoResultViewHolder.getBottomBgView().setVisibility(getItemCount() > 1 ? 0 : 8);
    }

    private void initNotFacilityItemDataBinding(SearchFinderItem searchFinderItem, FinderListViewHolder finderListViewHolder, int i) {
        if (searchFinderItem == null) {
            return;
        }
        finderListViewHolder.finderItem = searchFinderItem;
        FacilityFinderItem facilityFinderItemInfo = searchFinderItem.getFacilityFinderItemInfo();
        SearchFacilityInfo searchInfo = searchFinderItem.getSearchInfo();
        if (facilityFinderItemInfo != null) {
            initFacilityItemDataBinding(facilityFinderItemInfo, finderListViewHolder, i);
            return;
        }
        if (searchInfo != null) {
            String title = searchInfo.getTitle();
            String description = searchInfo.getDescription();
            String mediaUrl = searchInfo.getMediaUrl();
            FinderAdapterUtils.setTextOrHide(finderListViewHolder.title, Html.fromHtml(title));
            FinderAdapterUtils.setTextOrHide(finderListViewHolder.location, description);
            finderListViewHolder.image.setVisibility(TextUtils.isEmpty(mediaUrl) ? 8 : 0);
            Glide.with(this.context).load(mediaUrl).into(finderListViewHolder.image);
            finderListViewHolder.distance.setVisibility(TextUtils.isEmpty(description) ? 8 : 0);
            finderListViewHolder.distance.setText(description);
            finderListViewHolder.dividerView.setVisibility(8);
            setDividerView(finderListViewHolder, i);
        }
    }

    private boolean isBackFillStatus(List<FinderItem> list, Boolean bool) {
        return !CollectionsUtils.isNullOrEmpty(list) && bool.booleanValue();
    }

    private boolean isEmptyStatus(List<FinderItem> list, Boolean bool) {
        return bool.booleanValue() && CollectionsUtils.isNullOrEmpty(list);
    }

    private void resetFacilities(List<FinderItem> list, ImmutableMap<String, FinderItem> immutableMap) {
        this.facilities = list;
        this.downloadImages.clear();
        this.ancestors = immutableMap;
        notifyDataSetChanged();
    }

    private void setDividerView(FinderListViewHolder finderListViewHolder, int i) {
        if (finderListViewHolder.divider != null) {
            if (i == this.facilities.size() - 1) {
                finderListViewHolder.divider.setVisibility(8);
            } else {
                finderListViewHolder.divider.setVisibility(0);
            }
        }
    }

    public ArrayListMultimap<String, FacilityFacet> getFacets() {
        return this.facets;
    }

    public List<FinderItem> getFacilities() {
        return this.facilities;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (isEmptyStatus(this.facilities, this.isSearchList)) {
            return 1;
        }
        if (CollectionsUtils.isNullOrEmpty(this.facilities)) {
            return 0;
        }
        return this.facilities.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        FinderUtils finderUtils;
        SearchFinderItem searchFinderItem;
        if (isEmptyStatus(this.facilities, this.isSearchList)) {
            return this.NO_RESULT_VIEW_TYPE;
        }
        if (isBackFillStatus(this.facilities, this.isShowBackFillView)) {
            return i == 0 ? this.NO_RESULT_VIEW_TYPE : this.DEFAULT_VIEW_TYPE;
        }
        return (CollectionsUtils.isNullOrEmpty(this.facilities) || this.facilities.get(i) == null || (searchFinderItem = (finderUtils = FinderUtils.INSTANCE).getSearchFinderItem(this.facilities.get(i))) == null || !finderUtils.isAdHockFacilityCategory(searchFinderItem.getSearchInfo())) ? this.DEFAULT_VIEW_TYPE : this.AD_HOCK_VIEW_TYPE;
    }

    public Object getPicassoTag() {
        return this.picassoTag;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        if (viewHolder instanceof FinderListNoResultViewHolder) {
            initNoResultItemViewDataBinding((FinderListNoResultViewHolder) viewHolder, i);
            return;
        }
        if (viewHolder instanceof FinderListAdHockViewHolder) {
            FinderListAdHockViewHolder finderListAdHockViewHolder = (FinderListAdHockViewHolder) viewHolder;
            finderListAdHockViewHolder.getAdHockItemView().setLayoutParams(getItemViewLayoutParams(i));
            initAdHockItemViewDataBinding(finderListAdHockViewHolder, i);
            return;
        }
        if (viewHolder instanceof FinderListViewHolder) {
            FinderListViewHolder finderListViewHolder = (FinderListViewHolder) viewHolder;
            CardView cardView = finderListViewHolder.itemCardView;
            if (cardView != null) {
                cardView.setLayoutParams(getItemViewLayoutParams(i));
            }
            FinderItem finderItem = this.facilities.get(i);
            FinderUtils finderUtils = FinderUtils.INSTANCE;
            SearchFinderItem searchFinderItem = finderUtils.getSearchFinderItem(finderItem);
            if (searchFinderItem != null && !finderUtils.isFacilityCategory(searchFinderItem)) {
                initNotFacilityItemDataBinding(searchFinderItem, finderListViewHolder, i);
            } else if (searchFinderItem != null) {
                initFacilityItemDataBinding(searchFinderItem, finderListViewHolder, i);
            } else if (finderItem != null) {
                initFacilityItemDataBinding(finderItem, finderListViewHolder, i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == this.NO_RESULT_VIEW_TYPE) {
            return new FinderListNoResultViewHolder(layoutInflaterFrom.inflate(R.layout.facility_list_no_result_view, viewGroup, false));
        }
        return i == this.AD_HOCK_VIEW_TYPE ? new FinderListAdHockViewHolder(layoutInflaterFrom.inflate(R.layout.facility_list_item_ad_hoc_view, viewGroup, false)) : new FinderListViewHolder(layoutInflaterFrom.inflate(R.layout.cell_finder_list, viewGroup, false));
    }

    public void setCoupons(ArrayListMultimap<String, String> arrayListMultimap) {
        this.coupons = arrayListMultimap;
    }

    public void setDetailFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        this.detailFacets = arrayListMultimap;
    }

    public void setFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        this.facets = arrayListMultimap;
    }

    public void setFacilities(List<FinderItem> list) {
        setFacilities(list, ImmutableMap.of());
    }

    public void setFacilities(List<FinderItem> list, ImmutableMap<String, FinderItem> immutableMap) {
        Boolean bool = Boolean.FALSE;
        this.isSearchList = bool;
        this.isShowBackFillView = bool;
        this.distanceTag = "";
        resetFacilities(list, immutableMap);
    }

    public void setImageDownloadListener(ImageDownloadListener imageDownloadListener) {
        this.imageDownloadListener = imageDownloadListener;
    }

    public void setListFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        this.listFacets = arrayListMultimap;
    }

    public void setSchedules(SchedulesEvent schedulesEvent) {
        this.schedulesEvent = schedulesEvent;
        notifyDataSetChanged();
    }

    public void setSearchFacilities(List<FinderItem> list, Boolean bool) {
        this.isSearchList = Boolean.TRUE;
        this.isShowBackFillView = bool;
        if (isBackFillStatus(list, bool)) {
            list.add(0, list.get(0));
        }
        resetFacilities(list, ImmutableMap.of());
    }

    public void setTickets(ArrayListMultimap<String, RelatedTickets> arrayListMultimap) {
        this.tickets = arrayListMultimap;
    }

    public void setWaitTimes(WaitTimesEvent waitTimesEvent) {
        this.waitTimesEvent = waitTimesEvent;
        notifyDataSetChanged();
    }

    protected boolean shouldShowDinningFacet(FacilityType facilityType) {
        return this.facets != null && facilityType.getTitle() == R.string.facility_type_dining;
    }

    protected boolean shouldShowHeight(FacilityType facilityType) {
        return this.facets != null && facilityType.getTitle() == R.string.facility_type_attractions;
    }

    protected boolean shouldShowLocalImage(FacilityType facilityType) {
        return facilityType.getTitle() == R.string.facility_type_shopping || facilityType.getTitle() == R.string.facility_type_dining || facilityType.getTitle() == R.string.facility_type_tours;
    }

    protected boolean shouldShowLocation(FacilityType facilityType) {
        return facilityType.getTitle() == R.string.facility_type_restrooms || facilityType.getTitle() == R.string.facility_type_photopass || !facilityType.isGuestService();
    }

    public void showLocationOnMaker(boolean z) {
        this.showLocation = z;
    }
}
