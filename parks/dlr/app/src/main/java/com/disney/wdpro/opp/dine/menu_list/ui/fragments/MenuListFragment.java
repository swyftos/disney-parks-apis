package com.disney.wdpro.opp.dine.menu_list.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.menu_list.adapters.MenuSelectorListRecycleAdapter;
import com.disney.wdpro.opp.dine.menu_list.model.DescriptionItem;
import com.disney.wdpro.opp.dine.menu_list.model.Descriptions;
import com.disney.wdpro.opp.dine.menu_list.model.Menu;
import com.disney.wdpro.opp.dine.menu_list.model.MenuGroup;
import com.disney.wdpro.opp.dine.menu_list.model.MenuItem;
import com.disney.wdpro.opp.dine.menu_list.model.MenuItemModel;
import com.disney.wdpro.opp.dine.menu_list.model.PriceDetails;
import com.disney.wdpro.opp.dine.menu_list.model.Prices;
import com.disney.wdpro.opp.dine.menu_list.ui.fragments.di.MenuListFragmentSubcomponent;
import com.disney.wdpro.opp.dine.menu_list.util.Price;
import com.disney.wdpro.support.sticky_header.e;
import com.google.common.base.s;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuListFragment extends f {
    private static final String ALCOHOLIC_BEVERAGE = "Alcoholic Beverage";
    public static final String ARG_MEAL = "meal";
    public static final String MENU = "menu";
    private MenuSelectorListRecycleAdapter adapter;

    @Inject
    protected l glueTextUtil;
    private Menu listMenu;
    private Listener listener;
    private String meal;

    public interface Listener {
        MenuListFragmentSubcomponent getMenuListFragmentSubComponent();
    }

    private List<MenuItemModel> getMenusItemModel(String str) {
        ArrayList arrayList = new ArrayList();
        Menu menu = this.listMenu;
        if (menu != null && menu.getMenuType().equalsIgnoreCase(str)) {
            for (MenuGroup menuGroup : this.listMenu.getMenuGroups()) {
                arrayList.add(new MenuItemModel(null, null, null, menuGroup.getNames() != null ? (String) menuGroup.getNames().getMobileShort().g((String) menuGroup.getNames().getMobileLong().g("")) : ""));
                for (MenuItem menuItem : menuGroup.getMenuItems()) {
                    String text = menuItem.getDescriptions().d() ? ((DescriptionItem) ((Descriptions) menuItem.getDescriptions().c()).getMobileShort().g(new DescriptionItem())).getText() : "";
                    ArrayList arrayList2 = new ArrayList();
                    boolean zEquals = TextUtils.equals((CharSequence) menuGroup.getMenuGroupType().g(""), ALCOHOLIC_BEVERAGE);
                    DecimalFormat decimalFormat = new DecimalFormat("$###.00");
                    if (menuItem.getPrices().d()) {
                        Prices prices = (Prices) menuItem.getPrices().c();
                        if (prices.getPerServing().d()) {
                            arrayList2.add(new Price(decimalFormat.format(((PriceDetails) prices.getPerServing().c()).getWithoutTax()), Price.PriceType.SERVING, zEquals));
                        } else if (prices.getPerBottle().d() && prices.getPerGlass().d()) {
                            arrayList2.add(new Price(decimalFormat.format(((PriceDetails) prices.getPerGlass().c()).getWithoutTax()), Price.PriceType.GLASS, zEquals));
                            arrayList2.add(new Price(decimalFormat.format(((PriceDetails) prices.getPerBottle().c()).getWithoutTax()), Price.PriceType.BOTTLE, zEquals));
                        } else if (prices.getPerBottle().d()) {
                            arrayList2.add(new Price(decimalFormat.format(((PriceDetails) prices.getPerBottle().c()).getWithoutTax()), Price.PriceType.BOTTLE, zEquals));
                        } else if (prices.getPerGlass().d()) {
                            arrayList2.add(new Price(decimalFormat.format(((PriceDetails) prices.getPerGlass().c()).getWithoutTax()), Price.PriceType.GLASS, zEquals));
                        }
                    }
                    arrayList.add(new MenuItemModel(text, menuItem.getNames() != null ? (String) menuItem.getNames().getMobileShort().g((String) menuItem.getNames().getMobileLong().g("")) : "", arrayList2, null));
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

    public String getAnalyticsPageName() {
        return "ignore";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof Listener, "activity must implement " + Listener.class.getName());
        Listener listener = (Listener) context;
        this.listener = listener;
        MenuListFragmentSubcomponent menuListFragmentSubComponent = listener.getMenuListFragmentSubComponent();
        if (menuListFragmentSubComponent != null) {
            menuListFragmentSubComponent.inject(this);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.meal = getArguments().getString(ARG_MEAL);
            this.listMenu = (Menu) getArguments().getSerializable(MENU);
        }
        s.t(this.meal, "Meal cannot be null");
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.menu_list_layout, viewGroup, false);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.menu_list);
        MenuSelectorListRecycleAdapter menuSelectorListRecycleAdapter = new MenuSelectorListRecycleAdapter(getMenusItemModel(this.meal), this.glueTextUtil.c(getContext().getString(R.string.cb_dine_menu_disclaimer)));
        this.adapter = menuSelectorListRecycleAdapter;
        recyclerViewFindViewById.setAdapter(menuSelectorListRecycleAdapter);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(requireActivity()));
        recyclerViewFindViewById.addItemDecoration(new e());
        return viewInflate;
    }

    public void reload() {
        this.adapter.notifyDataSetChanged();
    }
}
