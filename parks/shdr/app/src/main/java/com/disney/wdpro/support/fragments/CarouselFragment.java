package com.disney.wdpro.support.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.adapter.CarouselAdapter;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.disney.wdpro.support.views.RecyclerItemClickListener;
import com.disney.wdpro.support.widget.BadgeTextView;
import com.google.common.collect.Lists;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
public class CarouselFragment extends Fragment implements CarouselAdapter.CarouselViewInterface {
    private static final String ITEMS_ARGS = "items";
    private static final long MIN_INTERVAL_VALUE_CLICK = 1500;
    private static final String SELECTED_POSITION = "selectedPosition";
    private static final String SHOWING_CAROUSEL = "isShowing";
    private String accessibilityStatusChangedListenerId;
    private AccessibilityUtil accessibilityUtil;
    private BadgeTextView badgeTextView;
    private CarouselAdapter carouselAdapter;
    protected CarouselListener carouselListener;
    protected RecyclerView carouselRecyclerView;
    protected TextView carouselTextView;
    private long fastAnimationDuration;
    private TextView searchTextView;
    private RelativeLayout shoppingCartView;
    private boolean showing = true;
    private boolean useSmoothScroll;

    public interface CarouselItem {
        int getIcon();

        int getTitleResourceId();
    }

    public interface CarouselListener {
        void onCarouselItemSelected(CarouselItem carouselItem);

        void onSearchClicked();

        void onShoppingCartClicked();
    }

    public static CarouselFragment newInstance(ArrayList<CarouselItem> arrayList) {
        CarouselFragment carouselFragment = new CarouselFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("items", arrayList);
        carouselFragment.setArguments(bundle);
        return carouselFragment;
    }

    private void showOrHideCarousel(boolean z, boolean z2) {
        this.showing = z;
        View view = getView();
        if (view == null) {
            return;
        }
        view.setImportantForAccessibility(z ? 1 : 4);
        float f = z ? 0.0f : -view.getHeight();
        if (!z2) {
            view.setTranslationY(f);
            view.setVisibility(z ? 0 : 4);
            return;
        }
        if (z && view.getVisibility() == 4) {
            view.setTranslationY(-view.getHeight());
            view.setVisibility(0);
        }
        view.animate().translationY(f).setInterpolator(new LinearInterpolator()).setDuration(this.fastAnimationDuration);
    }

    @Override // com.disney.wdpro.support.adapter.CarouselAdapter.CarouselViewInterface
    public CarouselListener getCarouselListener() {
        return this.carouselListener;
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public int getHeight() {
        return this.carouselRecyclerView.getHeight();
    }

    public void hide(boolean z) {
        showOrHideCarousel(false, z);
    }

    public void insertItem(int i, CarouselItem carouselItem) {
        this.carouselAdapter.insertItem(i, carouselItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof CarouselListener) {
            this.carouselListener = (CarouselListener) activity;
            this.fastAnimationDuration = activity.getResources().getInteger(R.integer.fast_animation_duration);
        } else {
            throw new IllegalStateException("Activity must implement " + CarouselListener.class.getName());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.getInstance(getContext());
        this.accessibilityUtil = accessibilityUtil;
        this.accessibilityStatusChangedListenerId = accessibilityUtil.addTouchExplorationListener(new AccessibilityUtil.AccessibilityStateChangeListener() { // from class: com.disney.wdpro.support.fragments.CarouselFragment.1
            @Override // com.disney.wdpro.support.util.AccessibilityUtil.AccessibilityStateChangeListener
            public void onTouchExplorationStateChanged(boolean z) {
                CarouselFragment.this.useSmoothScroll = !z;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        List listNewArrayList = Lists.newArrayList();
        if (bundle != null && bundle.containsKey("items")) {
            listNewArrayList = (List) bundle.getSerializable("items");
        } else if (getArguments() != null && getArguments().containsKey("items")) {
            listNewArrayList = (List) getArguments().getSerializable("items");
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_carousel, viewGroup, false);
        this.searchTextView = (TextView) viewInflate.findViewById(R.id.search_text_view);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.carousel_pager);
        this.carouselRecyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext(), 0, false));
        this.carouselAdapter = new CarouselAdapter(getContext(), this, listNewArrayList);
        if (bundle != null && bundle.containsKey(SELECTED_POSITION)) {
            this.carouselAdapter.setSelectedPosition(bundle.getInt(SELECTED_POSITION));
            this.showing = bundle.getBoolean(SHOWING_CAROUSEL);
        }
        this.carouselRecyclerView.setAdapter(this.carouselAdapter);
        this.carouselRecyclerView.addOnItemTouchListener(new RecyclerItemClickListener(viewGroup.getContext(), new RecyclerItemClickListener.OnItemClickListener() { // from class: com.disney.wdpro.support.fragments.CarouselFragment.2
            @Override // com.disney.wdpro.support.views.RecyclerItemClickListener.OnItemClickListener
            public void onItemClick(View view, int i) {
                view.sendAccessibilityEvent(65536);
                CarouselFragment.this.carouselAdapter.itemClicked(view, i);
            }
        }, getResources().getInteger(R.integer.minimum_interval_between_clicks)));
        this.carouselRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.disney.wdpro.support.fragments.CarouselFragment.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                if (i != 0) {
                    return;
                }
                CarouselFragment.this.carouselAdapter.selectItemInTheMiddle(CarouselFragment.this.carouselRecyclerView);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                CarouselAdapter carouselAdapter = CarouselFragment.this.carouselAdapter;
                CarouselFragment carouselFragment = CarouselFragment.this;
                carouselAdapter.updateSelectedIcon(carouselFragment.carouselRecyclerView, carouselFragment.carouselTextView);
                if (CarouselFragment.this.useSmoothScroll) {
                    return;
                }
                CarouselFragment.this.snapToGrid(CarouselFragment.this.carouselAdapter.findViewInTheMiddle(recyclerView2));
            }
        });
        this.carouselTextView = (TextView) viewInflate.findViewById(R.id.carousel_text_view);
        this.searchTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.fragments.CarouselFragment.4
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                CarouselFragment.this.carouselListener.onSearchClicked();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.shoppingCartView);
        this.shoppingCartView = relativeLayout;
        relativeLayout.setOnClickListener(new DebouncedOnClickListener(1500L) { // from class: com.disney.wdpro.support.fragments.CarouselFragment.5
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                CarouselFragment.this.carouselListener.onShoppingCartClicked();
            }
        });
        this.badgeTextView = (BadgeTextView) viewInflate.findViewById(R.id.shopping_cart_unread_number);
        new LinearSnapHelper().attachToRecyclerView(this.carouselRecyclerView);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.carouselRecyclerView.clearOnScrollListeners();
        this.accessibilityUtil.removeTouchExplorationListener(this.accessibilityStatusChangedListenerId);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.carouselListener = null;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        FragmentTrackHelper.trackOnHiddenChanged(this, z);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.carouselRecyclerView.post(new Runnable() { // from class: com.disney.wdpro.support.fragments.CarouselFragment.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (CarouselFragment.this.isAdded()) {
                    CarouselFragment.this.carouselAdapter.selectItemInTheMiddle(CarouselFragment.this.carouselRecyclerView);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.useSmoothScroll = !this.accessibilityUtil.isVoiceOverEnabled();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.trackFragmentResume(this);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        CarouselAdapter carouselAdapter = this.carouselAdapter;
        if (carouselAdapter != null) {
            bundle.putSerializable(SELECTED_POSITION, Integer.valueOf(carouselAdapter.getSelectedPosition()));
            bundle.putSerializable("items", this.carouselAdapter.getCarouselItems());
        }
        bundle.putSerializable(SHOWING_CAROUSEL, Boolean.valueOf(this.showing));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.showing) {
            show(false);
        } else {
            hide(false);
        }
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    public void removeItem(int i) {
        this.carouselAdapter.removeItem(i);
    }

    public void selectItem(int i) {
        this.carouselRecyclerView.scrollToPosition(i);
    }

    public void setShoppingCartNum(int i) {
        if (i == 0) {
            this.badgeTextView.setVisibility(8);
        } else {
            this.badgeTextView.setVisibility(0);
            this.badgeTextView.setBadgeCount(i);
        }
    }

    public void setShoppingCartVisibility(int i) {
        this.shoppingCartView.setVisibility(i);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }

    public void show(boolean z) {
        showOrHideCarousel(true, z);
    }

    @Override // com.disney.wdpro.support.adapter.CarouselAdapter.CarouselViewInterface
    public void snapToGrid(View view) {
        if (view != null) {
            int width = (this.carouselRecyclerView.getWidth() / 2) - (view.getWidth() / 2);
            int left = view.getLeft();
            int iAbs = Math.abs(width - left);
            if (width >= left) {
                iAbs = -iAbs;
            }
            if (this.useSmoothScroll) {
                this.carouselRecyclerView.smoothScrollBy(iAbs, 0);
            } else {
                this.carouselRecyclerView.scrollBy(iAbs, 0);
            }
        }
    }
}
