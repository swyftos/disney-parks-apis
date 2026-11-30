package com.disney.wdpro.facilityui.adapters;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.model.MenuItemModel;
import com.disney.wdpro.facilityui.util.Price;
import com.disney.wdpro.facilityui.views.PinnedSectionListView;
import com.disney.wdpro.support.util.AccessibilityUtil;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class MenuSelectorListRecycleAdapter extends BaseAdapter implements PinnedSectionListView.PinnedSectionListAdapter {
    private static final int FOOTER_CONTENT_VIEW_HOLDER = 2;
    private static final int HEADER_MENU_VIEW_HOLDER = 0;
    private static final int MENU_CONTENT_VIEW_HOLDER = 1;
    private List<MenuItemModel> menus;

    public class FooterMenuViewHolder implements ViewHolder {
        protected TextView txtFooter;

        public FooterMenuViewHolder(View view) {
            this.txtFooter = (TextView) view.findViewById(R.id.txt_footer);
        }
    }

    public class HeaderMenuViewHolder implements ViewHolder {
        protected TextView txtTitleMeal;

        public HeaderMenuViewHolder(View view) {
            this.txtTitleMeal = (TextView) view.findViewById(R.id.txt_title_meal);
        }
    }

    public class MenuViewHolder implements ViewHolder {
        protected TextView txtBottlePrice;
        protected TextView txtDishCents;
        protected TextView txtDishElements;
        protected TextView txtDishName;
        protected TextView txtDishPrice;
        protected TextView txtGlassPrice;
        protected View viewRegularPrice;
        protected View viewWinePrice;

        public MenuViewHolder(View view) {
            this.txtDishName = (TextView) view.findViewById(R.id.txt_dish);
            this.txtDishElements = (TextView) view.findViewById(R.id.txt_dish_elements);
            this.txtDishPrice = (TextView) view.findViewById(R.id.txt_dish_price);
            this.txtDishCents = (TextView) view.findViewById(R.id.txt_dish_cents);
            this.txtGlassPrice = (TextView) view.findViewById(R.id.txt_glass_price);
            this.txtBottlePrice = (TextView) view.findViewById(R.id.txt_bottle_price);
            this.viewRegularPrice = view.findViewById(R.id.regular_price);
            this.viewWinePrice = view.findViewById(R.id.wine_price);
        }
    }

    public interface ViewHolder {
    }

    public MenuSelectorListRecycleAdapter(List<MenuItemModel> list) {
        this.menus = list;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.menus.add(new MenuItemModel(null, "Menu items and prices are subject to change without notice.", null, null));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.menus.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.menus.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        if (this.menus.get(i).getMenuType() != null) {
            return 0;
        }
        return i == this.menus.size() - 1 ? 2 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder menuViewHolder;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (view == null) {
            if (getItemViewType(i) == 0) {
                view = layoutInflaterFrom.inflate(R.layout.menu_card_layout_header, viewGroup, false);
                menuViewHolder = new HeaderMenuViewHolder(view);
            } else if (i == this.menus.size() - 1) {
                view = layoutInflaterFrom.inflate(R.layout.menu_card_layout_footer, viewGroup, false);
                menuViewHolder = new FooterMenuViewHolder(view);
            } else {
                view = layoutInflaterFrom.inflate(R.layout.menu_card_layout, viewGroup, false);
                menuViewHolder = new MenuViewHolder(view);
            }
            view.setTag(menuViewHolder);
        } else {
            menuViewHolder = (ViewHolder) view.getTag();
        }
        MenuItemModel menuItemModel = this.menus.get(i);
        if (getItemViewType(i) == 0) {
            ((HeaderMenuViewHolder) menuViewHolder).txtTitleMeal.setText(menuItemModel.getMenuType());
            return view;
        }
        if (getItemViewType(i) != 1) {
            ((FooterMenuViewHolder) menuViewHolder).txtFooter.setText(menuItemModel.getMenuName());
            return view;
        }
        MenuViewHolder menuViewHolder2 = (MenuViewHolder) menuViewHolder;
        menuViewHolder2.txtDishName.setText(menuItemModel.getMenuName());
        if (TextUtils.isEmpty(menuItemModel.getMenuElements())) {
            menuViewHolder2.txtDishElements.setVisibility(8);
        } else {
            menuViewHolder2.txtDishElements.setText(menuItemModel.getMenuElements());
            menuViewHolder2.txtDishElements.setVisibility(0);
        }
        List<Price> menuPrices = menuItemModel.getMenuPrices();
        if (menuPrices == null || menuPrices.isEmpty()) {
            menuViewHolder2.viewRegularPrice.setVisibility(8);
            menuViewHolder2.viewWinePrice.setVisibility(8);
            return view;
        }
        if (menuPrices.size() == 1) {
            menuViewHolder2.txtDishPrice.setText(menuPrices.get(0).getPrice());
            menuViewHolder2.txtDishCents.setText(menuPrices.get(0).getCents());
            menuViewHolder2.txtDishCents.setVisibility(menuPrices.get(0).isAlcoholic() ? 8 : 0);
            menuViewHolder2.viewRegularPrice.setVisibility(0);
            menuViewHolder2.viewWinePrice.setVisibility(8);
            return view;
        }
        for (Price price : menuPrices) {
            if (price.getPriceType().equals(Price.PriceType.BOTTLE)) {
                AccessibilityUtil.setTextViewContentDescription(menuViewHolder2.txtBottlePrice, menuViewHolder2.txtBottlePrice.getContext().getString(com.disney.wdpro.support.R.string.accessibility_label_separator) + price.getPrice());
                menuViewHolder2.txtBottlePrice.setText(" / " + price.getPrice());
            } else if (price.getPriceType().equals(Price.PriceType.GLASS)) {
                menuViewHolder2.txtGlassPrice.setText(price.getPrice());
            }
        }
        menuViewHolder2.viewRegularPrice.setVisibility(8);
        menuViewHolder2.viewWinePrice.setVisibility(0);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 3;
    }

    @Override // com.disney.wdpro.facilityui.views.PinnedSectionListView.PinnedSectionListAdapter
    public boolean isItemViewTypePinned(int i) {
        return i == 0;
    }

    public void setMenus(List<MenuItemModel> list) {
        this.menus = list;
    }
}
