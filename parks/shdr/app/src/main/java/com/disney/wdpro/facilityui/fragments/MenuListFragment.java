package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.facility.model.DescriptionItem;
import com.disney.wdpro.facility.model.Menu;
import com.disney.wdpro.facility.model.MenuGroup;
import com.disney.wdpro.facility.model.MenuItem;
import com.disney.wdpro.facility.model.Prices;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.MenuSelectorListRecycleAdapter;
import com.disney.wdpro.facilityui.model.MenuItemModel;
import com.disney.wdpro.facilityui.util.Price;
import com.disney.wdpro.facilityui.views.PinnedSectionListView;
import com.google.common.base.Preconditions;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class MenuListFragment extends BaseFragment {
    private static final String ALCOHOLIC_BEVERAGE = "Alcoholic Beverage";
    public static final String ARG_MEAL = "meal";
    public static final String MENU = "menu";
    private MenuSelectorListRecycleAdapter adapter;
    private String meal;
    private Menu menu;

    private List<MenuItemModel> getMenusItemModel(String str) {
        ArrayList arrayList = new ArrayList();
        Menu menu = this.menu;
        if (menu != null && menu.getMenuType().equalsIgnoreCase(str)) {
            for (MenuGroup menuGroup : this.menu.getMenuGroups()) {
                arrayList.add(new MenuItemModel(null, null, null, menuGroup.getNames().getMobileShort().or(menuGroup.getNames().getMobileLong().or(""))));
                for (MenuItem menuItem : menuGroup.getMenuItems()) {
                    String text = menuItem.getDescriptions().isPresent() ? menuItem.getDescriptions().get().getMobileShort().or(new DescriptionItem()).getText() : "";
                    ArrayList arrayList2 = new ArrayList();
                    boolean zEquals = TextUtils.equals(menuGroup.getMenuGroupType().or(""), ALCOHOLIC_BEVERAGE);
                    DecimalFormat decimalFormat = new DecimalFormat("$###.00");
                    if (menuItem.getPrices().isPresent()) {
                        Prices prices = menuItem.getPrices().get();
                        if (prices.getPerServing().isPresent()) {
                            arrayList2.add(new Price(decimalFormat.format(prices.getPerServing().get().getWithoutTax()), Price.PriceType.SERVING, zEquals));
                        } else if (prices.getPerBottle().isPresent() && prices.getPerGlass().isPresent()) {
                            arrayList2.add(new Price(decimalFormat.format(prices.getPerGlass().get().getWithoutTax()), Price.PriceType.GLASS, zEquals));
                            arrayList2.add(new Price(decimalFormat.format(prices.getPerBottle().get().getWithoutTax()), Price.PriceType.BOTTLE, zEquals));
                        } else if (prices.getPerBottle().isPresent()) {
                            arrayList2.add(new Price(decimalFormat.format(prices.getPerBottle().get().getWithoutTax()), Price.PriceType.BOTTLE, zEquals));
                        } else if (prices.getPerGlass().isPresent()) {
                            arrayList2.add(new Price(decimalFormat.format(prices.getPerGlass().get().getWithoutTax()), Price.PriceType.GLASS, zEquals));
                        }
                    }
                    arrayList.add(new MenuItemModel(text, menuItem.getNames().getMobileShort().or(menuItem.getNames().getMobileLong().or("")), arrayList2, null));
                }
            }
        }
        return arrayList;
    }

    public static Fragment newInstance(Menu menu, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(ARG_MEAL, str);
        bundle.putSerializable(MENU, menu);
        MenuListFragment menuListFragment = new MenuListFragment();
        menuListFragment.setArguments(bundle);
        return menuListFragment;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.meal = getArguments().getString(ARG_MEAL);
        this.menu = (Menu) getArguments().getSerializable(MENU);
        Preconditions.checkNotNull(this.meal, "Meal cannot be null");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.menu_list_layout, viewGroup, false);
        PinnedSectionListView pinnedSectionListView = (PinnedSectionListView) viewInflate.findViewById(R.id.menu_list);
        MenuSelectorListRecycleAdapter menuSelectorListRecycleAdapter = new MenuSelectorListRecycleAdapter(getMenusItemModel(this.meal));
        this.adapter = menuSelectorListRecycleAdapter;
        pinnedSectionListView.setAdapter((ListAdapter) menuSelectorListRecycleAdapter);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
}
