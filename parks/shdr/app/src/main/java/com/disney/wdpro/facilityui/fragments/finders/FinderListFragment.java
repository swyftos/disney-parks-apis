package com.disney.wdpro.facilityui.fragments.finders;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.adapters.FinderListAdHockViewHolder;
import com.disney.wdpro.facilityui.adapters.FinderListAdapter;
import com.disney.wdpro.facilityui.adapters.FinderListViewHolder;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.BaymaxFinderListFragment;
import com.disney.wdpro.facilityui.fragments.FinderChildFragment;
import com.disney.wdpro.facilityui.fragments.FinderListener;
import com.disney.wdpro.facilityui.manager.FacilityTypeContainer;
import com.disney.wdpro.facilityui.manager.FinderReminderCallManager;
import com.disney.wdpro.facilityui.model.ChildFinderListContents;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.ReminderState;
import com.disney.wdpro.facilityui.model.SearchFacilityInfo;
import com.disney.wdpro.facilityui.model.SearchFinderItem;
import com.disney.wdpro.facilityui.model.jpushModel.JPushDeleteReminderScheduleBody;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderReminderUtil;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.viewmodels.FinderListViewModel;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.RecyclerItemClickListener;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Maps;
import com.h6ah4i.android.widget.advrecyclerview.animator.RefactoredDefaultItemAnimator;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Pair;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class FinderListFragment extends BaseFragment implements FinderChildFragment, OnExpandListener {
    private static final int FOCUS_DELAY = 300;
    private static final String LAST_CHILD_FINDER_CONTENT = "LastChildContent";
    private static final String LIST_VIEW_STATE = "ListViewState";

    @Inject
    protected ACPUtils acpUtils;
    private View bottomGradientView;
    private ChildFinderListContents currentFinderListContentType;

    @Inject
    protected FacilityTypeContainer facilityTypeContainer;

    @Inject
    protected FinderListAdapter finderListAdapter;
    private FrameLayout finderListFL;
    private RecyclerView finderListView;
    private FinderListener finderListener;

    @Inject
    protected FinderReminderCallManager finderReminderCallManager;
    private FinderListViewModel finderViewModel;
    private LinearLayoutManager layoutManager;
    private Parcelable listViewState;

    @Inject
    protected FacilityNavigationEntriesProvider navigationEntriesProvider;
    private NavigationExecutor navigator;
    private ImageView noResultsTipsImageView;
    private TextView noResultsTipsTextView;
    private ViewGroup noResultsView;

    @Inject
    protected Time time;

    @Inject
    protected ViewModelProvider.Factory viewModelFactory;
    private String dummyType = "";
    private boolean isNormalList = true;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment$1, reason: invalid class name */
    class AnonymousClass1 implements RecyclerItemClickListener.OnItemClickListener {
        AnonymousClass1() {
        }

        @Override // com.disney.wdpro.support.views.RecyclerItemClickListener.OnItemClickListener
        public void onItemClick(final View view, final int i) {
            if (AccessibilityUtil.getInstance(FinderListFragment.this.requireContext()).isAccessibilityService()) {
                AccessibilityUtil.getInstance(FinderListFragment.this.requireContext()).showAccessibilityDialog(FinderListFragment.this.requireContext(), new AccessibilityUtil.DialogButtonCallback() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment$1$$ExternalSyntheticLambda0
                    @Override // com.disney.wdpro.support.util.AccessibilityUtil.DialogButtonCallback
                    public final void onNegativeButtonClick() {
                        FinderListFragment.this.handlerRecyclerItemClick(view, i);
                    }
                });
            } else {
                FinderListFragment.this.handlerRecyclerItemClick(view, i);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$facilityui$model$ChildFinderListContents;

        static {
            int[] iArr = new int[ChildFinderListContents.values().length];
            $SwitchMap$com$disney$wdpro$facilityui$model$ChildFinderListContents = iArr;
            try {
                iArr[ChildFinderListContents.GUEST_SERVICES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$facilityui$model$ChildFinderListContents[ChildFinderListContents.OTHERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$y8ezuN0zTNBItKdKRn0hl_bUGxc(FinderListFragment finderListFragment, Pair pair) {
        Intent intentCreateDummyTypeIntentForFacility;
        finderListFragment.getClass();
        FacilityFinderItem facilityFinderItem = new FacilityFinderItem(((FinderItem) pair.getFirst()).getFacility(), ((FinderItem) pair.getFirst()).getRelatedFacilities(), ((FinderItem) pair.getFirst()).getFacilityType());
        if (finderListFragment.isNormalList) {
            intentCreateDummyTypeIntentForFacility = FinderDetailsActivity.createDummyTypeIntentForFacility(finderListFragment.requireContext(), facilityFinderItem, finderListFragment.dummyType, FinderAnalyticsConstants.FINDER_SCREEN_TYPE_PREFIX + finderListFragment.dummyType, FinderAnalyticsConstants.FINDER_SCREEN_TYPE_PREFIX + finderListFragment.dummyType, false);
        } else {
            intentCreateDummyTypeIntentForFacility = FinderDetailsActivity.createDummyTypeIntentForFacility(finderListFragment.requireContext(), facilityFinderItem, null, "search_result", "search_result", false);
        }
        finderListFragment.navigator.navigate(null, ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(intentCreateDummyTypeIntentForFacility).withAnimations(new SlidingFromRightAnimation())).clearTop().build());
        if (finderListFragment.isNormalList) {
            finderListFragment.handlerFacilityRecyclerItemClickTrack(facilityFinderItem);
        } else {
            finderListFragment.handlerSearchRecyclerItemClickTrack(((Integer) pair.getSecond()).intValue(), new SearchFinderItem(facilityFinderItem, null));
        }
    }

    private void callDeleteFacilityReminderScheduleApi(List<String> list) {
        if (CollectionsUtils.isNullOrEmpty(list)) {
            return;
        }
        this.finderReminderCallManager.deleteJPushReminderScheduleApi(new JPushDeleteReminderScheduleBody(list));
    }

    public static <T extends FinderListViewModel> FinderListFragment getInstance(Class<T> cls) {
        FinderListFragment finderListFragment = new FinderListFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaymaxFinderListFragment.VIEWMODEL, cls);
        finderListFragment.setArguments(bundle);
        return finderListFragment;
    }

    private void handleFacilityReminderScheduleStory(SchedulesEvent schedulesEvent) {
        Context contextRequireContext = requireContext();
        FinderReminderUtil finderReminderUtil = FinderReminderUtil.INSTANCE;
        ReminderState reminderState = (ReminderState) SharedPreferenceUtility.getObject(contextRequireContext, finderReminderUtil.reminderStateKey(this.time), null, ReminderState.class);
        List<ReminderState.ReminderItem> listBuildCloseStatusFacilityRemindersAndSendReminderBroadcast = finderReminderUtil.buildCloseStatusFacilityRemindersAndSendReminderBroadcast(requireContext(), this.time, schedulesEvent, reminderState, this.acpUtils.getFinderReminderNotification());
        ArrayList arrayList = new ArrayList();
        if (!CollectionsUtils.isNullOrEmpty(listBuildCloseStatusFacilityRemindersAndSendReminderBroadcast)) {
            Iterator<ReminderState.ReminderItem> it = listBuildCloseStatusFacilityRemindersAndSendReminderBroadcast.iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getJPushScheduleIds());
            }
        }
        List<String> listBuildCancelReminderJPushScheduleIdsAndSendReminderBroadcast = FinderReminderUtil.INSTANCE.buildCancelReminderJPushScheduleIdsAndSendReminderBroadcast(requireContext(), this.time, schedulesEvent, reminderState, this.acpUtils.getFinderReminderNotification());
        if (!CollectionsUtils.isNullOrEmpty(listBuildCancelReminderJPushScheduleIdsAndSendReminderBroadcast)) {
            arrayList.addAll(listBuildCancelReminderJPushScheduleIdsAndSendReminderBroadcast);
        }
        callDeleteFacilityReminderScheduleApi(arrayList);
    }

    private void handlerDeeplinkRecyclerItemClick(SearchFinderItem searchFinderItem, int i) {
        SearchFacilityInfo searchInfo;
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        SearchFinderItem searchFinderItem2 = finderUtils.getSearchFinderItem(searchFinderItem);
        if (searchFinderItem2 == null || (searchInfo = searchFinderItem2.getSearchInfo()) == null || TextUtils.isEmpty(searchInfo.getUrl())) {
            return;
        }
        String url = searchInfo.getUrl();
        if (url.startsWith("wdpr-shdr://")) {
            this.navigator.navigate("", this.navigationEntriesProvider.getDeepLinkNavigationEntry(finderUtils.decodeDeepLink(url)));
        } else {
            this.navigator.navigate("", this.navigationEntriesProvider.getHybridWebViewNavigationEntry(url));
        }
        handlerSearchRecyclerItemClickTrack(i, searchFinderItem);
    }

    private void handlerFacilityRecyclerItemClickTrack(FinderItem finderItem) {
        this.analyticsHelper.trackEvent(FinderAnalyticsConstants.FINDER_LIST_ITEM_CLICK_TRACK, Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(finderItem.getId())), Maps.immutableEntry("screen_type", FinderAnalyticsConstants.INSTANCE.buildFinderCategory(this.dummyType)), Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(this.dummyType)), Maps.immutableEntry("page_name", "content/map"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerRecyclerItemClick(View view, int i) {
        FinderItem finderItem;
        RecyclerView.ViewHolder childViewHolder = this.finderListView.getChildViewHolder(view);
        if (!(childViewHolder instanceof FinderListViewHolder)) {
            if (childViewHolder instanceof FinderListAdHockViewHolder) {
                handlerDeeplinkRecyclerItemClick(((FinderListAdHockViewHolder) this.finderListView.getChildViewHolder(view)).getSearchFinderItem(), i);
                return;
            }
            return;
        }
        FinderListViewHolder finderListViewHolder = (FinderListViewHolder) this.finderListView.getChildViewHolder(view);
        if (finderListViewHolder == null || (finderItem = finderListViewHolder.finderItem) == null) {
            return;
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        if (!finderUtils.isFacilityCategory(finderItem)) {
            if (finderUtils.getSearchFinderItem(finderItem) != null) {
                handlerDeeplinkRecyclerItemClick((SearchFinderItem) finderItem, i);
            }
        } else {
            FinderListener finderListener = this.finderListener;
            if (finderListener != null) {
                finderListener.onNavigateToDetails(finderItem, i);
            } else {
                this.finderViewModel.onFacilitySelected(finderItem, i);
            }
            this.listViewState = this.finderListView.getLayoutManager().onSaveInstanceState();
        }
    }

    private void handlerSearchRecyclerItemClickTrack(int i, SearchFinderItem searchFinderItem) {
        String strValueOf = String.valueOf(this.finderViewModel.getRequestListSize());
        HashMap map = new HashMap();
        map.put("screen_type", FinderAnalyticsConstants.FINDER_PROPERTY_VALUE_SEARCH_RESULT_LIST);
        map.put("search_keyword", this.finderViewModel.getSearchContent());
        map.put("search_results_order", "");
        map.put(FinderAnalyticsConstants.FINDER_MAP_SEARCH_BACKFILL_NAME, "");
        map.put(FinderAnalyticsConstants.FINDER_MAP_SEARCH_BACKFILL_LIST_RANKING, "");
        map.put("insertion_name", "");
        if (searchFinderItem.getFacilityFinderItemInfo() != null) {
            FacilityFinderItem facilityFinderItemInfo = searchFinderItem.getFacilityFinderItemInfo();
            map.put("facility_id", PropertyUtil.getChildId(facilityFinderItemInfo.getId()));
            map.put("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(facilityFinderItemInfo.getType().getType()));
            if (this.finderViewModel.getIsShowSearchBackFillList()) {
                map.put("search_results_number", "0");
                map.put(FinderAnalyticsConstants.FINDER_MAP_SEARCH_BACKFILL_NAME, facilityFinderItemInfo.getName());
                map.put(FinderAnalyticsConstants.FINDER_MAP_SEARCH_BACKFILL_LIST_RANKING, String.valueOf(i));
            } else {
                map.put("search_results_order", String.valueOf(i + 1) + '/' + strValueOf);
                map.put("search_results_number", strValueOf);
            }
        } else if (searchFinderItem.getSearchInfo() != null) {
            SearchFacilityInfo searchInfo = searchFinderItem.getSearchInfo();
            map.put("facility_id", "");
            map.put("entity_type", "");
            map.put("search_results_order", this.finderViewModel.getIsShowSearchBackFillList() ? "" : String.valueOf(i + 1));
            if (this.finderViewModel.getIsShowSearchBackFillList()) {
                strValueOf = "0";
            }
            map.put("search_results_number", strValueOf);
            map.put("insertion_name", searchInfo.getTitle());
        }
        this.analyticsHelper.trackEvent("search_result_click", map);
    }

    private boolean isEmptyTodayPlanStatus(List<FinderItem> list) {
        return FinderUtils.INSTANCE.isShowTodayPlanList() && CollectionsUtils.isNullOrEmpty(list);
    }

    private void observeViews() {
        this.finderViewModel.facilitySelected().observe(this, new Observer() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FinderListFragment.$r8$lambda$y8ezuN0zTNBItKdKRn0hl_bUGxc(this.f$0, (Pair) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayControls(boolean z) {
        if (z) {
            this.bottomGradientView.setVisibility(0);
        } else {
            this.bottomGradientView.setVisibility(8);
        }
        showControls(z);
    }

    private void showControls(final boolean z) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (FinderListFragment.this.finderListener != null) {
                    if (z) {
                        FinderListFragment.this.finderListener.onShowControls();
                    } else {
                        FinderListFragment.this.finderListener.onHideControls();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private void showEmptyTodayPlanView() {
        String myPlanTabListEmptyImage = this.acpUtils.getFinderConfiguration().getMyPlanTabListEmptyImage();
        String myPlanTabListEmptyText = this.acpUtils.getFinderConfiguration().getMyPlanTabListEmptyText();
        if (!TextUtils.isEmpty(myPlanTabListEmptyImage)) {
            Glide.with(requireContext()).load(myPlanTabListEmptyImage).into(this.noResultsTipsImageView);
        }
        this.noResultsTipsImageView.setVisibility(TextUtils.isEmpty(myPlanTabListEmptyImage) ? 8 : 0);
        this.noResultsTipsTextView.setVisibility(TextUtils.isEmpty(myPlanTabListEmptyText) ? 8 : 0);
        this.noResultsTipsTextView.setText(myPlanTabListEmptyText);
    }

    private void toggleNoResults(boolean z) {
        if (z) {
            this.finderListView.setVisibility(8);
            this.noResultsView.setVisibility(0);
            this.noResultsView.sendAccessibilityEvent(8);
        } else {
            this.finderListView.setVisibility(0);
            this.noResultsView.setVisibility(8);
            focusFirstItem();
        }
    }

    public void clearFacilitiesWithNoPrompt(boolean z) {
        toggleNoResults(false);
        setFacilities(null, z);
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void finderListNotify() {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.notifyDataSetChanged();
        }
    }

    public void focusFirstItem() {
        RecyclerView recyclerView = this.finderListView;
        if (recyclerView == null || recyclerView.getVisibility() != 0) {
            return;
        }
        this.finderListView.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                View childAt = FinderListFragment.this.finderListView.getChildAt(0);
                if (childAt != null) {
                    childAt.sendAccessibilityEvent(8);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, 300L);
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof FinderListener) {
            this.finderListener = (FinderListener) context;
        }
        this.navigator = (NavigationExecutor) requireActivity();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((FacilityUIComponentProvider) getActivity().getApplication()).getFacilityUiComponent().inject(this);
        this.finderViewModel = (FinderListViewModel) ViewModelProviders.of(requireActivity(), this.viewModelFactory).get((Class) getArguments().getSerializable(BaymaxFinderListFragment.VIEWMODEL));
        observeViews();
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, final boolean z, int i2) {
        if (i2 <= 0) {
            return null;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getActivity(), i2);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (!z || FinderListFragment.this.finderListener == null) {
                    return;
                }
                FinderListFragment.this.finderListener.setMapVisibility(false);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (z || FinderListFragment.this.finderListener == null) {
                    return;
                }
                FinderListFragment.this.finderListener.setMapVisibility(true);
            }
        });
        return animationLoadAnimation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        if (bundle != null) {
            this.currentFinderListContentType = (ChildFinderListContents) bundle.getSerializable(LAST_CHILD_FINDER_CONTENT);
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_finder_list, viewGroup, false);
        this.finderListFL = (FrameLayout) viewInflate.findViewById(R.id.finderListFL);
        this.noResultsView = (ViewGroup) viewInflate.findViewById(R.id.view_no_results);
        this.noResultsTipsTextView = (TextView) viewInflate.findViewById(R.id.no_result_tip);
        this.noResultsTipsImageView = (ImageView) viewInflate.findViewById(R.id.no_result_image);
        this.bottomGradientView = viewInflate.findViewById(R.id.view_bottom_gradient);
        this.finderListView = (RecyclerView) viewInflate.findViewById(R.id.finder_list);
        RecyclerItemClickListener recyclerItemClickListener = new RecyclerItemClickListener(layoutInflater.getContext(), new AnonymousClass1());
        RefactoredDefaultItemAnimator refactoredDefaultItemAnimator = new RefactoredDefaultItemAnimator();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(layoutInflater.getContext(), 1, false);
        this.layoutManager = linearLayoutManager;
        this.finderListView.setLayoutManager(linearLayoutManager);
        this.finderListView.setItemAnimator(refactoredDefaultItemAnimator);
        this.finderListView.setHasFixedSize(true);
        this.finderListView.addOnItemTouchListener(recyclerItemClickListener);
        this.finderListView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                Object picassoTag = FinderListFragment.this.finderListAdapter.getPicassoTag();
                if (i == 0) {
                    Picasso.get().resumeTag(picassoTag);
                } else {
                    Picasso.get().pauseTag(picassoTag);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                View childAt = recyclerView.getChildAt(0);
                if (i2 > 0 && childAt.getTop() < childAt.getPaddingTop()) {
                    FinderListFragment.this.onDisplayControls(false);
                } else {
                    if (FinderListFragment.this.finderListener == null || FinderListFragment.this.finderListener.isMaskViewVisible()) {
                        return;
                    }
                    FinderListFragment.this.onDisplayControls(true);
                }
            }
        });
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.finderListener = null;
    }

    @Override // com.disney.wdpro.facilityui.fragments.finders.OnExpandListener
    public void onGroupExpanded(boolean z, int i, FinderItem finderItem) {
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        FinderListener finderListener = this.finderListener;
        if (finderListener != null) {
            finderListener.onFacilitiesRequested(this);
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        RecyclerView recyclerView = this.finderListView;
        if (recyclerView != null) {
            Parcelable parcelableOnSaveInstanceState = recyclerView.getLayoutManager().onSaveInstanceState();
            this.listViewState = parcelableOnSaveInstanceState;
            bundle.putParcelable(LIST_VIEW_STATE, parcelableOnSaveInstanceState);
        }
        ChildFinderListContents childFinderListContents = this.currentFinderListContentType;
        if (childFinderListContents != null) {
            bundle.putSerializable(LAST_CHILD_FINDER_CONTENT, childFinderListContents);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.listViewState = bundle.getParcelable(LIST_VIEW_STATE);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void reload(ChildFinderListContents childFinderListContents) {
        if (childFinderListContents == null || this.finderListView == null) {
            return;
        }
        int i = AnonymousClass7.$SwitchMap$com$disney$wdpro$facilityui$model$ChildFinderListContents[childFinderListContents.ordinal()];
        if (i == 1 || i == 2) {
            this.finderListAdapter.showLocationOnMaker(false);
            this.finderListView.setAdapter(this.finderListAdapter);
        }
        this.currentFinderListContentType = childFinderListContents;
        if (this.listViewState != null) {
            this.finderListView.getLayoutManager().onRestoreInstanceState(this.listViewState);
        }
        focusFirstItem();
    }

    public void scrollToFirstItem() {
        RecyclerView recyclerView = this.finderListView;
        if (recyclerView == null || recyclerView.getVisibility() != 0) {
            return;
        }
        this.finderListView.post(new Runnable() { // from class: com.disney.wdpro.facilityui.fragments.finders.FinderListFragment.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                View childAt = FinderListFragment.this.finderListView.getChildAt(0);
                if (childAt != null) {
                    childAt.setSelected(true);
                    FinderListFragment.this.finderListView.smoothScrollToPosition(0);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setDetailFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setDetailFacets(arrayListMultimap);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setDummyType(String str) {
        this.dummyType = str;
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setFacilities(List<FinderItem> list) {
        setFacilities(list, this.finderViewModel.getIsSearchMode());
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setFacilities(List<FinderItem> list, boolean z) {
        if (isEmptyTodayPlanStatus(list)) {
            toggleNoResults(true);
            showEmptyTodayPlanView();
        } else {
            toggleNoResults(false);
        }
        this.finderListFL.setBackgroundResource((z && CollectionsUtils.isNullOrEmpty(list)) ? com.disney.wdpro.support.R.color.white : com.disney.wdpro.support.R.color.shdr_mulan_gray_five);
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            if (z) {
                finderListAdapter.setSearchFacilities(list, Boolean.valueOf(this.finderViewModel.getIsShowSearchBackFillList()));
            } else {
                finderListAdapter.setFacilities(list);
            }
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setFacilityCoupons(ArrayListMultimap<String, String> arrayListMultimap) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setCoupons(arrayListMultimap);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setFacilityFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setFacets(arrayListMultimap);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setFacilityTickets(ArrayListMultimap<String, RelatedTickets> arrayListMultimap) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setTickets(arrayListMultimap);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setIsNormalList(boolean z) {
        this.isNormalList = z;
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setListFacets(ArrayListMultimap<String, FacilityFacet> arrayListMultimap) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setListFacets(arrayListMultimap);
        }
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setSchedules(SchedulesEvent schedulesEvent) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setSchedules(schedulesEvent);
        }
        handleFacilityReminderScheduleStory(schedulesEvent);
    }

    @Override // com.disney.wdpro.facilityui.fragments.FinderChildFragment
    public void setWaitTimes(WaitTimesEvent waitTimesEvent) {
        FinderListAdapter finderListAdapter = this.finderListAdapter;
        if (finderListAdapter != null) {
            finderListAdapter.setWaitTimes(waitTimesEvent);
        }
    }
}
