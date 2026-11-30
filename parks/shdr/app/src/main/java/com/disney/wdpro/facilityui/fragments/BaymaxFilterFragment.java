package com.disney.wdpro.facilityui.fragments;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.facilityui.FacilityUIComponentProvider;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.fragments.finders.FinderFilterFragment;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem;
import com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 K2\u00020\u0001:\u0001KB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J&\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010A\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u001a\u0010B\u001a\u0002082\u0006\u0010C\u001a\u00020<2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010D\u001a\u000208H\u0002J\u0010\u0010\u0010\u001a\u0002082\b\u0010E\u001a\u0004\u0018\u00010FJ\b\u0010G\u001a\u000208H\u0016J\u000e\u0010H\u001a\u0002082\u0006\u0010I\u001a\u00020JR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR+\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010(\u001a\b\u0012\u0004\u0012\u00020*0)X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R2\u0010/\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020*0100X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006L"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxFilterFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "facilityConfig", "Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "getFacilityConfig", "()Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;", "setFacilityConfig", "(Lcom/disney/wdpro/facilityui/fragments/FacilityConfig;)V", "filterFragment", "Lcom/disney/wdpro/facilityui/fragments/finders/FinderFilterFragment;", "filterActionsListener", "Lcom/disney/wdpro/facilityui/fragments/finders/FinderFilterFragment$FilterActionsListener;", "getFilterActionsListener", "()Lcom/disney/wdpro/facilityui/fragments/finders/FinderFilterFragment$FilterActionsListener;", "setFilterActionsListener", "(Lcom/disney/wdpro/facilityui/fragments/finders/FinderFilterFragment$FilterActionsListener;)V", "dummyType", "", "getDummyType", "()Ljava/lang/String;", "setDummyType", "(Ljava/lang/String;)V", "locationFilterItems", "", "Lcom/disney/wdpro/facilityui/model/finderfilter/LocationFilterItem;", "getLocationFilterItems", "()Ljava/util/List;", "setLocationFilterItems", "(Ljava/util/List;)V", "<set-?>", "", BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, "getParkHoursLocation", "()Z", "setParkHoursLocation", "(Z)V", "parkHoursLocation$delegate", "Lkotlin/properties/ReadWriteProperty;", "filterSelectedLocations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/facilityui/model/finderfilter/FinderFacetItem;", "getFilterSelectedLocations", "()Ljava/util/ArrayList;", "setFilterSelectedLocations", "(Ljava/util/ArrayList;)V", "selectedFacilityFacets", "Ljava/util/HashMap;", "Lcom/google/common/collect/Multimap;", "Lcom/disney/wdpro/facilityui/model/FacetCategory$FacetCategoryTypes;", "getSelectedFacilityFacets", "()Ljava/util/HashMap;", "setSelectedFacilityFacets", "(Ljava/util/HashMap;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onActivityCreated", "onViewCreated", "view", "initializeUIComponents", "fragment", "Landroidx/fragment/app/Fragment;", "onStart", "setFilterResultCount", "num", "", "Companion", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaymaxFilterFragment extends DialogFragment {
    private static final String FACILITY_TYPE_ARGS = "facilityTypeArgs";
    private static final String LOCATION_FILTER_ARGS = "locationFilterArgs";
    private static final String SELECTED_FILTER_ITEMS = "filterSelectItems";
    private static final String SELECTED_LOCATION_ITEMS = "filterSelectLocation";
    public String dummyType;

    @Inject
    public FacilityConfig facilityConfig;
    public FinderFilterFragment.FilterActionsListener filterActionsListener;
    private FinderFilterFragment filterFragment;
    public ArrayList<FinderFacetItem> filterSelectedLocations;
    public List<? extends LocationFilterItem> locationFilterItems;

    /* JADX INFO: renamed from: parkHoursLocation$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty parkHoursLocation = Delegates.INSTANCE.notNull();
    public HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets;
    private static final String PARK_HOURS_LOCATION_ARGS = "parkHoursLocation";
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(BaymaxFilterFragment.class, PARK_HOURS_LOCATION_ARGS, "getParkHoursLocation()Z", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011J:\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013JL\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00112 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017\u0018\u00010\u0016J\\\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132 \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0017\u0018\u00010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/BaymaxFilterFragment$Companion;", "", "<init>", "()V", "FACILITY_TYPE_ARGS", "", "LOCATION_FILTER_ARGS", "PARK_HOURS_LOCATION_ARGS", "SELECTED_LOCATION_ITEMS", "SELECTED_FILTER_ITEMS", "newInstance", "Lcom/disney/wdpro/facilityui/fragments/BaymaxFilterFragment;", "facilityType", "locationFilterItems", "", "Lcom/disney/wdpro/facilityui/model/finderfilter/LocationFilterItem;", BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, "", "filterSelectedLocations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/facilityui/model/finderfilter/FinderFacetItem;", "selectedFacilityFacets", "Ljava/util/HashMap;", "Lcom/google/common/collect/Multimap;", "Lcom/disney/wdpro/facilityui/model/FacetCategory$FacetCategoryTypes;", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BaymaxFilterFragment newInstance(String facilityType, List<? extends LocationFilterItem> locationFilterItems, boolean parkHoursLocation) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaymaxFilterFragment.FACILITY_TYPE_ARGS, facilityType);
            bundle.putSerializable(BaymaxFilterFragment.LOCATION_FILTER_ARGS, Lists.newArrayList(locationFilterItems));
            bundle.putSerializable(BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, Boolean.valueOf(parkHoursLocation));
            BaymaxFilterFragment baymaxFilterFragment = new BaymaxFilterFragment();
            baymaxFilterFragment.setArguments(bundle);
            return baymaxFilterFragment;
        }

        public final BaymaxFilterFragment newInstance(String facilityType, List<? extends LocationFilterItem> locationFilterItems, boolean parkHoursLocation, ArrayList<FinderFacetItem> filterSelectedLocations) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaymaxFilterFragment.FACILITY_TYPE_ARGS, facilityType);
            bundle.putSerializable(BaymaxFilterFragment.LOCATION_FILTER_ARGS, Lists.newArrayList(locationFilterItems));
            bundle.putSerializable(BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, Boolean.valueOf(parkHoursLocation));
            bundle.putSerializable(BaymaxFilterFragment.SELECTED_LOCATION_ITEMS, filterSelectedLocations);
            BaymaxFilterFragment baymaxFilterFragment = new BaymaxFilterFragment();
            baymaxFilterFragment.setArguments(bundle);
            return baymaxFilterFragment;
        }

        public final BaymaxFilterFragment newInstance(String facilityType, List<? extends LocationFilterItem> locationFilterItems, boolean parkHoursLocation, ArrayList<FinderFacetItem> filterSelectedLocations, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaymaxFilterFragment.FACILITY_TYPE_ARGS, facilityType);
            bundle.putSerializable(BaymaxFilterFragment.LOCATION_FILTER_ARGS, Lists.newArrayList(locationFilterItems));
            bundle.putSerializable(BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, Boolean.valueOf(parkHoursLocation));
            bundle.putSerializable(BaymaxFilterFragment.SELECTED_LOCATION_ITEMS, filterSelectedLocations);
            bundle.putSerializable(BaymaxFilterFragment.SELECTED_FILTER_ITEMS, selectedFacilityFacets);
            BaymaxFilterFragment baymaxFilterFragment = new BaymaxFilterFragment();
            baymaxFilterFragment.setArguments(bundle);
            return baymaxFilterFragment;
        }

        public final BaymaxFilterFragment newInstance(String facilityType, List<? extends LocationFilterItem> locationFilterItems, boolean parkHoursLocation, HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> selectedFacilityFacets) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaymaxFilterFragment.FACILITY_TYPE_ARGS, facilityType);
            bundle.putSerializable(BaymaxFilterFragment.LOCATION_FILTER_ARGS, Lists.newArrayList(locationFilterItems));
            bundle.putSerializable(BaymaxFilterFragment.PARK_HOURS_LOCATION_ARGS, Boolean.valueOf(parkHoursLocation));
            bundle.putSerializable(BaymaxFilterFragment.SELECTED_FILTER_ITEMS, selectedFacilityFacets);
            BaymaxFilterFragment baymaxFilterFragment = new BaymaxFilterFragment();
            baymaxFilterFragment.setArguments(bundle);
            return baymaxFilterFragment;
        }
    }

    private final void initializeUIComponents() {
        FinderFilterFragment finderFilterFragmentNewInstance;
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.filterContainer);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (fragmentFindFragmentById == null) {
            ArrayList<FinderFacetItem> arrayList = this.filterSelectedLocations;
            if (arrayList != null && this.selectedFacilityFacets != null) {
                finderFilterFragmentNewInstance = FinderFilterFragment.newInstance(getDummyType(), getFilterSelectedLocations(), getSelectedFacilityFacets(), getLocationFilterItems());
            } else if (arrayList != null) {
                finderFilterFragmentNewInstance = FinderFilterFragment.newInstance(getDummyType(), getFilterSelectedLocations(), getLocationFilterItems());
            } else {
                finderFilterFragmentNewInstance = this.selectedFacilityFacets != null ? FinderFilterFragment.newInstance(getDummyType(), getSelectedFacilityFacets(), getLocationFilterItems()) : FinderFilterFragment.newInstance(getDummyType(), getLocationFilterItems());
            }
            this.filterFragment = finderFilterFragmentNewInstance;
            FinderFilterFragment finderFilterFragment = null;
            if (finderFilterFragmentNewInstance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
                finderFilterFragmentNewInstance = null;
            }
            finderFilterFragmentNewInstance.setFilterActionsListener(getFilterActionsListener());
            int i = R.id.filterContainer;
            FinderFilterFragment finderFilterFragment2 = this.filterFragment;
            if (finderFilterFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            } else {
                finderFilterFragment = finderFilterFragment2;
            }
            Intrinsics.checkNotNull(fragmentTransactionBeginTransaction.add(i, finderFilterFragment));
        } else {
            this.filterFragment = (FinderFilterFragment) fragmentFindFragmentById;
        }
        fragmentTransactionBeginTransaction.commit();
    }

    @Override // androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public final String getDummyType() {
        String str = this.dummyType;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dummyType");
        return null;
    }

    public final FacilityConfig getFacilityConfig() {
        FacilityConfig facilityConfig = this.facilityConfig;
        if (facilityConfig != null) {
            return facilityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityConfig");
        return null;
    }

    public final FinderFilterFragment.FilterActionsListener getFilterActionsListener() {
        FinderFilterFragment.FilterActionsListener filterActionsListener = this.filterActionsListener;
        if (filterActionsListener != null) {
            return filterActionsListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("filterActionsListener");
        return null;
    }

    public final ArrayList<FinderFacetItem> getFilterSelectedLocations() {
        ArrayList<FinderFacetItem> arrayList = this.filterSelectedLocations;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("filterSelectedLocations");
        return null;
    }

    public final List<LocationFilterItem> getLocationFilterItems() {
        List list = this.locationFilterItems;
        if (list != null) {
            return list;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationFilterItems");
        return null;
    }

    public final boolean getParkHoursLocation() {
        return ((Boolean) this.parkHoursLocation.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> getSelectedFacilityFacets() {
        HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map = this.selectedFacilityFacets;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectedFacilityFacets");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Window window2;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 == null || (window = dialog2.getWindow()) == null) {
            return;
        }
        FinderUtils finderUtils = FinderUtils.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        window.setLayout(-1, (int) (((double) finderUtils.getScreenRealHeight(contextRequireContext)) * 0.78d));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.requestFeature(1);
        }
        super.onCreate(savedInstanceState);
        ComponentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.facilityui.FacilityUIComponentProvider");
        ((FacilityUIComponentProvider) application).getFacilityUiComponent().inject(this);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(FACILITY_TYPE_ARGS) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.String");
        setDummyType((String) serializable);
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(LOCATION_FILTER_ARGS) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.facilityui.model.finderfilter.LocationFilterItem>");
        setLocationFilterItems((List) serializable2);
        Bundle arguments3 = getArguments();
        Serializable serializable3 = arguments3 != null ? arguments3.getSerializable(PARK_HOURS_LOCATION_ARGS) : null;
        Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type kotlin.Boolean");
        setParkHoursLocation(((Boolean) serializable3).booleanValue());
        Bundle arguments4 = getArguments();
        if (arguments4 != null && arguments4.containsKey(SELECTED_LOCATION_ITEMS)) {
            Bundle arguments5 = getArguments();
            Serializable serializable4 = arguments5 != null ? arguments5.getSerializable(SELECTED_LOCATION_ITEMS) : null;
            Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type java.util.ArrayList<com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem>");
            setFilterSelectedLocations((ArrayList) serializable4);
        }
        Bundle arguments6 = getArguments();
        if (arguments6 == null || !arguments6.containsKey(SELECTED_FILTER_ITEMS)) {
            return;
        }
        Bundle arguments7 = getArguments();
        Serializable serializable5 = arguments7 != null ? arguments7.getSerializable(SELECTED_FILTER_ITEMS) : null;
        Intrinsics.checkNotNull(serializable5, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.google.common.collect.Multimap<com.disney.wdpro.facilityui.model.FacetCategory.FacetCategoryTypes, com.disney.wdpro.facilityui.model.finderfilter.FinderFacetItem>>");
        setSelectedFacilityFacets((HashMap) serializable5);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Window window2;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.windowAnimations = R.style.bottomFilter_animation;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        View viewInflate = inflater.inflate(R.layout.fragment_baymax_filter, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Window window2;
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = (dialog == null || (window2 = dialog.getWindow()) == null) ? null : window2.getAttributes();
        if (attributes != null) {
            attributes.gravity = 80;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setAttributes(attributes);
        }
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @SensorsDataInstrumented
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeUIComponents();
        com.sensorsdata.analytics.android.autotrack.aop.FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
        FragmentTrackHelper.onFragmentViewCreated(this, view, savedInstanceState);
    }

    public final void setDummyType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dummyType = str;
    }

    public final void setFacilityConfig(FacilityConfig facilityConfig) {
        Intrinsics.checkNotNullParameter(facilityConfig, "<set-?>");
        this.facilityConfig = facilityConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFilterActionsListener(Fragment fragment) {
        if (fragment instanceof FinderFilterFragment.FilterActionsListener) {
            setFilterActionsListener((FinderFilterFragment.FilterActionsListener) fragment);
        }
    }

    public final void setFilterActionsListener(FinderFilterFragment.FilterActionsListener filterActionsListener) {
        Intrinsics.checkNotNullParameter(filterActionsListener, "<set-?>");
        this.filterActionsListener = filterActionsListener;
    }

    public final void setFilterResultCount(int num) {
        if (this.filterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
        }
        FinderFilterFragment finderFilterFragment = this.filterFragment;
        if (finderFilterFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterFragment");
            finderFilterFragment = null;
        }
        finderFilterFragment.setFilterResultNum(num);
    }

    public final void setFilterSelectedLocations(ArrayList<FinderFacetItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.filterSelectedLocations = arrayList;
    }

    public final void setLocationFilterItems(List<? extends LocationFilterItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.locationFilterItems = list;
    }

    public final void setParkHoursLocation(boolean z) {
        this.parkHoursLocation.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    public final void setSelectedFacilityFacets(HashMap<String, Multimap<FacetCategory.FacetCategoryTypes, FinderFacetItem>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.selectedFacilityFacets = map;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}
