package com.disney.wdpro.myplanrevamp.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SearchHotWordBean;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.adapters.MyPlanSearchListAdapter;
import com.disney.wdpro.myplanrevamp.databinding.MyplanSearchLayoutBinding;
import com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanSearchPageParam;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchFinderItemModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel;
import com.disney.wdpro.myplanrevamp.widget.HotWordView;
import com.disney.wdpro.myplanrevamp.widget.SearchEditBarView;
import com.disney.wdpro.profile_ui.ui.anim.SlidingFromRightAnimation;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.AddListPageConfig;
import com.disney.wdpro.support.adapter.ViewBindingBaseAdapter;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.google.common.collect.ArrayListMultimap;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 R2\u00020\u0001:\u0001RB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010-\u001a\u00020%H\u0016J\u0012\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J$\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00108\u001a\u00020/2\u0006\u00109\u001a\u0002032\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0010\u0010:\u001a\u00020/2\u0006\u0010;\u001a\u00020)H\u0016J\u0006\u0010<\u001a\u00020/J\b\u0010=\u001a\u00020/H\u0002J\b\u0010>\u001a\u00020/H\u0002J\u0018\u0010?\u001a\u00020/2\u000e\u0010@\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010AH\u0002J\u0010\u0010C\u001a\u00020/2\u0006\u0010D\u001a\u00020#H\u0002J\b\u0010E\u001a\u00020/H\u0002J\"\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010%H\u0002J\u0018\u0010L\u001a\u00020/2\u0006\u0010M\u001a\u00020)2\u0006\u0010D\u001a\u00020#H\u0002J\u0018\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020QH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006S"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSearchFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "myPlanSearchPageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanSearchPageParam;", "<init>", "(Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanSearchPageParam;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "getFacilityLocationRule", "()Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "setFacilityLocationRule", "(Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "getMyPlanTrackingHelper", "()Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "setMyPlanTrackingHelper", "(Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;)V", "viewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchViewModel;", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanSearchLayoutBinding;", "bannerAutoCancelLongTime", "", "fragmentToastTag", "", "searchListAdapter", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanSearchListAdapter;", "isShowSearchView", "", "maximumAddLimit", "getMaximumAddLimit", "()I", "getAnalyticsPageName", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onHiddenChanged", "hidden", "onBackPressed", "observeLiveData", "initView", "initSearchBar", "searchHotWordList", "", "Lcom/disney/wdpro/facilityui/model/SearchHotWordBean;", "initSearchListTopTip", "searchResultCount", "initViewListener", "navigatorToFinderDetailActivity", "context", "Landroid/content/Context;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "dummyType", "showSearchReLayout", "isShowSearchLayout", "showToast", "message", "bannerType", "Lcom/disney/wdpro/support/dialog/MulanBanner$BannerType;", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanSearchFragment extends BaseFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private final int bannerAutoCancelLongTime;
    private MyplanSearchLayoutBinding bindingView;

    @Inject
    public FacilityLocationRule facilityLocationRule;
    private final String fragmentToastTag;
    private boolean isShowSearchView;
    private final MyPlanSearchPageParam myPlanSearchPageParam;

    @Inject
    public MyPlanTrackingHelper myPlanTrackingHelper;
    private MyPlanSearchListAdapter searchListAdapter;
    private MyPlanSearchViewModel viewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSearchFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSearchFragment;", "myPlanSearchPageParam", "Lcom/disney/wdpro/myplanrevamp/page_param/MyPlanSearchPageParam;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized MyPlanSearchFragment newInstance(MyPlanSearchPageParam myPlanSearchPageParam) {
            Intrinsics.checkNotNullParameter(myPlanSearchPageParam, "myPlanSearchPageParam");
            return new MyPlanSearchFragment(myPlanSearchPageParam, null);
        }
    }

    private MyPlanSearchFragment(MyPlanSearchPageParam myPlanSearchPageParam) {
        this.myPlanSearchPageParam = myPlanSearchPageParam;
        this.bannerAutoCancelLongTime = 3000;
        this.fragmentToastTag = MyPlanSearchFragment.class.getName() + "_TOAST_TAG";
    }

    public /* synthetic */ MyPlanSearchFragment(MyPlanSearchPageParam myPlanSearchPageParam, DefaultConstructorMarker defaultConstructorMarker) {
        this(myPlanSearchPageParam);
    }

    private final int getMaximumAddLimit() {
        Integer itemCountLimit;
        AddListPageConfig addListPageConfig = getAcpUtils().getAddListPageConfig();
        if (addListPageConfig == null || (itemCountLimit = addListPageConfig.getItemCountLimit()) == null) {
            return 30;
        }
        return itemCountLimit.intValue();
    }

    private final void initSearchBar(List<SearchHotWordBean> searchHotWordList) {
        MyplanSearchLayoutBinding myplanSearchLayoutBinding;
        Object next;
        Object next2;
        SearchHotWordBean searchHotWordBean;
        MyPlanSearchViewModel myPlanSearchViewModel;
        SearchHotWordBean searchHotWordBean2;
        MyPlanSearchViewModel myPlanSearchViewModel2;
        List<SearchHotWordBean> list = searchHotWordList;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<SearchHotWordBean> list2 = searchHotWordList;
        Iterator<T> it = list2.iterator();
        do {
            myplanSearchLayoutBinding = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            searchHotWordBean2 = (SearchHotWordBean) next;
            myPlanSearchViewModel2 = this.viewModel;
            if (myPlanSearchViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                myPlanSearchViewModel2 = null;
            }
        } while (!StringsKt.equals(myPlanSearchViewModel2.getSearchBusinessType(), searchHotWordBean2.getCategory(), true));
        SearchHotWordBean searchHotWordBean3 = (SearchHotWordBean) next;
        List<String> word = searchHotWordBean3 != null ? searchHotWordBean3.getWord() : null;
        Iterator<T> it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            searchHotWordBean = (SearchHotWordBean) next2;
            myPlanSearchViewModel = this.viewModel;
            if (myPlanSearchViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                myPlanSearchViewModel = null;
            }
        } while (!StringsKt.equals(myPlanSearchViewModel.getSearchBusinessType(), searchHotWordBean.getCategory(), true));
        SearchHotWordBean searchHotWordBean4 = (SearchHotWordBean) next2;
        String searchBarWords = searchHotWordBean4 != null ? searchHotWordBean4.getSearchBarWords() : null;
        MyplanSearchLayoutBinding myplanSearchLayoutBinding2 = this.bindingView;
        if (myplanSearchLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding2 = null;
        }
        myplanSearchLayoutBinding2.searchBar.setHintText(searchBarWords);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding3 = this.bindingView;
        if (myplanSearchLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSearchLayoutBinding = myplanSearchLayoutBinding3;
        }
        myplanSearchLayoutBinding.hotWordView.loadHotWords(word);
    }

    private final void initSearchListTopTip(int searchResultCount) {
        String strValueOf = String.valueOf(searchResultCount);
        SpannableString spannableString = new SpannableString(getString(R.string.myplan_search_list_tip, strValueOf));
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, strValueOf, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(requireContext().getColor(R.color.dsp_cancel_photo_text_color)), iIndexOf$default, strValueOf.length() + iIndexOf$default, 33);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding = this.bindingView;
        if (myplanSearchLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding = null;
        }
        myplanSearchLayoutBinding.searchTipTv.setText(spannableString);
    }

    private final void initView() {
        showSearchReLayout(false, 0);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding = this.bindingView;
        MyplanSearchLayoutBinding myplanSearchLayoutBinding2 = null;
        if (myplanSearchLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding = null;
        }
        myplanSearchLayoutBinding.hotWordView.getSubTitleTv().setTextColor(requireContext().getColor(com.disney.wdpro.support.R.color.white));
        MyplanSearchLayoutBinding myplanSearchLayoutBinding3 = this.bindingView;
        if (myplanSearchLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding3 = null;
        }
        myplanSearchLayoutBinding3.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.searchListAdapter = new MyPlanSearchListAdapter(contextRequireContext, getMaximumAddLimit(), getFacilityLocationRule(), new ArrayList());
        MyplanSearchLayoutBinding myplanSearchLayoutBinding4 = this.bindingView;
        if (myplanSearchLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSearchLayoutBinding2 = myplanSearchLayoutBinding4;
        }
        myplanSearchLayoutBinding2.recyclerView.setAdapter(this.searchListAdapter);
    }

    private final void initViewListener() {
        MyplanSearchLayoutBinding myplanSearchLayoutBinding = this.bindingView;
        MyplanSearchLayoutBinding myplanSearchLayoutBinding2 = null;
        if (myplanSearchLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding = null;
        }
        myplanSearchLayoutBinding.searchBar.setAnalyticsHelper(getMyPlanTrackingHelper());
        MyplanSearchLayoutBinding myplanSearchLayoutBinding3 = this.bindingView;
        if (myplanSearchLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding3 = null;
        }
        myplanSearchLayoutBinding3.searchBar.setOnSearchBarCallBackListener(new SearchEditBarView.OnSearchBarCallBackListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment.initViewListener.1
            @Override // com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.OnSearchBarCallBackListener
            public void onBackBtnClick() {
                MyPlanSearchFragment.this.requireActivity().onBackPressed();
            }

            @Override // com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.OnSearchBarCallBackListener
            public void onCancelBtnClick() {
                MyPlanSearchViewModel myPlanSearchViewModel = MyPlanSearchFragment.this.viewModel;
                if (myPlanSearchViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    myPlanSearchViewModel = null;
                }
                myPlanSearchViewModel.setHideSearchFragment(true);
            }

            @Override // com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.OnSearchBarCallBackListener
            public void onSearchEditClick() {
                MyPlanSearchFragment.this.showSearchReLayout(false, 0);
            }

            @Override // com.disney.wdpro.myplanrevamp.widget.SearchEditBarView.OnSearchBarCallBackListener
            public void onSearchSubmit(String query) {
                MyPlanSearchViewModel myPlanSearchViewModel = MyPlanSearchFragment.this.viewModel;
                if (myPlanSearchViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    myPlanSearchViewModel = null;
                }
                myPlanSearchViewModel.callSearchService(query);
            }
        });
        MyplanSearchLayoutBinding myplanSearchLayoutBinding4 = this.bindingView;
        if (myplanSearchLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSearchLayoutBinding2 = myplanSearchLayoutBinding4;
        }
        myplanSearchLayoutBinding2.hotWordView.setOnHotWordViewCallBackListener(new HotWordView.OnHotWordViewCallBackListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment.initViewListener.2
            @Override // com.disney.wdpro.myplanrevamp.widget.HotWordView.OnHotWordViewCallBackListener
            public void onItemClick(int position, String hotWordStr) {
                Intrinsics.checkNotNullParameter(hotWordStr, "hotWordStr");
                MyplanSearchLayoutBinding myplanSearchLayoutBinding5 = MyPlanSearchFragment.this.bindingView;
                if (myplanSearchLayoutBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bindingView");
                    myplanSearchLayoutBinding5 = null;
                }
                myplanSearchLayoutBinding5.searchBar.setSearchText(hotWordStr);
                MyPlanSearchFragment.this.getMyPlanTrackingHelper().trackingSearchKeywordClickEvent(hotWordStr, position);
            }
        });
        MyPlanSearchListAdapter myPlanSearchListAdapter = this.searchListAdapter;
        if (myPlanSearchListAdapter != null) {
            myPlanSearchListAdapter.setOnCheckBoxListener(new MyPlanSearchListAdapter.OnCheckBoxListener() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment.initViewListener.3
                @Override // com.disney.wdpro.myplanrevamp.adapters.MyPlanSearchListAdapter.OnCheckBoxListener
                public void onCheckItem(MyPlanSearchFinderItemModel item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    MyPlanSearchViewModel myPlanSearchViewModel = MyPlanSearchFragment.this.viewModel;
                    if (myPlanSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        myPlanSearchViewModel = null;
                    }
                    myPlanSearchViewModel.setSelectedInterestedFacility(item, position);
                }
            });
        }
        MyPlanSearchListAdapter myPlanSearchListAdapter2 = this.searchListAdapter;
        if (myPlanSearchListAdapter2 != null) {
            myPlanSearchListAdapter2.setOnItemClickListener(new ViewBindingBaseAdapter.OnItemClickListener<MyPlanSearchFinderItemModel>() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment.initViewListener.4
                @Override // com.disney.wdpro.support.adapter.ViewBindingBaseAdapter.OnItemClickListener
                public void onItemClick(MyPlanSearchFinderItemModel item, int position) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    MyPlanSearchFragment myPlanSearchFragment = MyPlanSearchFragment.this;
                    Context contextRequireContext = myPlanSearchFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    myPlanSearchFragment.navigatorToFinderDetailActivity(contextRequireContext, item.getFinderItem(), item.getFinderItem().getType().getType());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigatorToFinderDetailActivity(Context context, FinderItem finderItem, String dummyType) {
        IntentNavigationEntry intentNavigationEntryBuild = ((IntentNavigationEntry.Builder) new IntentNavigationEntry.Builder(FinderDetailsActivity.createDummyTypeIntentForFacility(context, finderItem, dummyType, null, null, false)).withAnimations(new SlidingFromRightAnimation())).build();
        ComponentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        ((NavigationExecutor) activity).navigate(null, intentNavigationEntryBuild);
    }

    private final void observeLiveData() {
        MyPlanSearchViewModel myPlanSearchViewModel = this.viewModel;
        MyPlanSearchViewModel myPlanSearchViewModel2 = null;
        if (myPlanSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel = null;
        }
        myPlanSearchViewModel.getSearchHotWordBean().observe(getViewLifecycleOwner(), new MyPlanSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSearchFragment.observeLiveData$lambda$0(this.f$0, (List) obj);
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel3 = this.viewModel;
        if (myPlanSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel3 = null;
        }
        myPlanSearchViewModel3.getSearchFacilityList().observe(getViewLifecycleOwner(), new MyPlanSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSearchFragment.observeLiveData$lambda$1(this.f$0, (List) obj);
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel4 = this.viewModel;
        if (myPlanSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel4 = null;
        }
        myPlanSearchViewModel4.getUpdateCheckTotal().observe(getViewLifecycleOwner(), new MyPlanSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSearchFragment.observeLiveData$lambda$2(this.f$0, (Integer) obj);
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel5 = this.viewModel;
        if (myPlanSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel5 = null;
        }
        myPlanSearchViewModel5.getMaximumAddLimitToast().observe(getViewLifecycleOwner(), new MyPlanSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSearchFragment.observeLiveData$lambda$3(this.f$0, (Boolean) obj);
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel6 = this.viewModel;
        if (myPlanSearchViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanSearchViewModel2 = myPlanSearchViewModel6;
        }
        myPlanSearchViewModel2.getFacilityFacets().observe(getViewLifecycleOwner(), new MyPlanSearchFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanSearchFragment.observeLiveData$lambda$4(this.f$0, (ArrayListMultimap) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(MyPlanSearchFragment myPlanSearchFragment, List list) {
        myPlanSearchFragment.initSearchBar(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(MyPlanSearchFragment myPlanSearchFragment, List list) {
        if (list != null) {
            myPlanSearchFragment.showSearchReLayout(true, list.size());
            MyPlanSearchListAdapter myPlanSearchListAdapter = myPlanSearchFragment.searchListAdapter;
            if (myPlanSearchListAdapter != null) {
                myPlanSearchListAdapter.updateData(list);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(MyPlanSearchFragment myPlanSearchFragment, Integer num) {
        List<String> addedFacilityIds = myPlanSearchFragment.myPlanSearchPageParam.getAddedFacilityIds();
        int size = addedFacilityIds != null ? addedFacilityIds.size() : 0;
        MyPlanSearchListAdapter myPlanSearchListAdapter = myPlanSearchFragment.searchListAdapter;
        if (myPlanSearchListAdapter != null) {
            myPlanSearchListAdapter.setCheckTotal(num.intValue() + size);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$3(MyPlanSearchFragment myPlanSearchFragment, Boolean bool) {
        String addLimitToast;
        if (bool.booleanValue()) {
            AddListPageConfig addListPageConfig = myPlanSearchFragment.getAcpUtils().getAddListPageConfig();
            if (addListPageConfig == null || (addLimitToast = addListPageConfig.getAddLimitToast()) == null) {
                addLimitToast = "";
            }
            myPlanSearchFragment.showToast(addLimitToast, MulanBanner.BannerType.ERROR);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$4(MyPlanSearchFragment myPlanSearchFragment, ArrayListMultimap arrayListMultimap) {
        MyPlanSearchListAdapter myPlanSearchListAdapter = myPlanSearchFragment.searchListAdapter;
        if (myPlanSearchListAdapter != null) {
            Intrinsics.checkNotNull(arrayListMultimap);
            myPlanSearchListAdapter.setFacets(arrayListMultimap);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showSearchReLayout(boolean isShowSearchLayout, int searchResultCount) {
        this.isShowSearchView = isShowSearchLayout;
        MyplanSearchLayoutBinding myplanSearchLayoutBinding = this.bindingView;
        MyplanSearchLayoutBinding myplanSearchLayoutBinding2 = null;
        if (myplanSearchLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding = null;
        }
        myplanSearchLayoutBinding.hotWordView.setVisibility(isShowSearchLayout ? 8 : 0);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding3 = this.bindingView;
        if (myplanSearchLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding3 = null;
        }
        myplanSearchLayoutBinding3.searchResultCl.setVisibility((!isShowSearchLayout || searchResultCount <= 0) ? 8 : 0);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding4 = this.bindingView;
        if (myplanSearchLayoutBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBinding4 = null;
        }
        myplanSearchLayoutBinding4.noResultInclude.noResultView.setVisibility((!isShowSearchLayout || searchResultCount > 0) ? 8 : 0);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding5 = this.bindingView;
        if (myplanSearchLayoutBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSearchLayoutBinding2 = myplanSearchLayoutBinding5;
        }
        myplanSearchLayoutBinding2.searchBar.initSearchText(!isShowSearchLayout);
        if (!isShowSearchLayout || searchResultCount <= 0) {
            return;
        }
        initSearchListTopTip(searchResultCount);
    }

    private final void showToast(String message, MulanBanner.BannerType bannerType) {
        MulanBanner.from(message, this.fragmentToastTag, requireActivity()).setBannerType(bannerType).setAutoCancelTime(this.bannerAutoCancelLongTime).cancelable().build().showAllowingStateLoss(requireActivity().getSupportFragmentManager(), this.fragmentToastTag);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        String name = MyPlanSearchFragment.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final FacilityLocationRule getFacilityLocationRule() {
        FacilityLocationRule facilityLocationRule = this.facilityLocationRule;
        if (facilityLocationRule != null) {
            return facilityLocationRule;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityLocationRule");
        return null;
    }

    public final MyPlanTrackingHelper getMyPlanTrackingHelper() {
        MyPlanTrackingHelper myPlanTrackingHelper = this.myPlanTrackingHelper;
        if (myPlanTrackingHelper != null) {
            return myPlanTrackingHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlanTrackingHelper");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void onBackPressed() {
        if (this.isShowSearchView) {
            showSearchReLayout(false, 0);
            return;
        }
        MyPlanSearchViewModel myPlanSearchViewModel = this.viewModel;
        if (myPlanSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel = null;
        }
        myPlanSearchViewModel.setHideSearchFragment(true);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        MyPlanSearchViewModel myPlanSearchViewModel = null;
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.myplanrevamp.di.MyPlanRevampUIComponentProvider");
        ((MyPlanRevampUIComponentProvider) application).getMyPlanRevampUIComponent().inject(this);
        MyPlanSearchViewModel myPlanSearchViewModel2 = (MyPlanSearchViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(MyPlanSearchViewModel.class);
        this.viewModel = myPlanSearchViewModel2;
        if (myPlanSearchViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            myPlanSearchViewModel2 = null;
        }
        myPlanSearchViewModel2.initData(this.myPlanSearchPageParam);
        Lifecycle lifecycle = getLifecycle();
        MyPlanSearchViewModel myPlanSearchViewModel3 = this.viewModel;
        if (myPlanSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            myPlanSearchViewModel = myPlanSearchViewModel3;
        }
        lifecycle.addObserver(myPlanSearchViewModel);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MyplanSearchLayoutBinding myplanSearchLayoutBindingInflate = MyplanSearchLayoutBinding.inflate(inflater, container, false);
        this.bindingView = myplanSearchLayoutBindingInflate;
        if (myplanSearchLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            myplanSearchLayoutBindingInflate = null;
        }
        ConstraintLayout root = myplanSearchLayoutBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return root;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        MyplanSearchLayoutBinding myplanSearchLayoutBinding = null;
        if (hidden) {
            MyplanSearchLayoutBinding myplanSearchLayoutBinding2 = this.bindingView;
            if (myplanSearchLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            } else {
                myplanSearchLayoutBinding = myplanSearchLayoutBinding2;
            }
            myplanSearchLayoutBinding.searchBar.setSearchEditTextFocus(false);
            return;
        }
        if (this.isShowSearchView) {
            return;
        }
        MyplanSearchLayoutBinding myplanSearchLayoutBinding3 = this.bindingView;
        if (myplanSearchLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
        } else {
            myplanSearchLayoutBinding = myplanSearchLayoutBinding3;
        }
        myplanSearchLayoutBinding.searchBar.setSearchEditTextFocus(true);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeLiveData();
        initView();
        initViewListener();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setFacilityLocationRule(FacilityLocationRule facilityLocationRule) {
        Intrinsics.checkNotNullParameter(facilityLocationRule, "<set-?>");
        this.facilityLocationRule = facilityLocationRule;
    }

    public final void setMyPlanTrackingHelper(MyPlanTrackingHelper myPlanTrackingHelper) {
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "<set-?>");
        this.myPlanTrackingHelper = myPlanTrackingHelper;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
