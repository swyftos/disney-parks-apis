package com.disney.cruise.disneycruise.adapters;

import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.adapters.delegates.DiningMenuElementDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DiningMenuFootNoteDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DiningMenuHeaderDelegate;
import com.disney.cruise.disneycruise.adapters.delegates.DiningMenuLegendDelegate;
import com.disney.cruise.disneycruise.feature.menu.delegate.DiningDividerDelegate;
import com.disney.cruise.disneycruise.feature.menu.delegate.DiningSpaceDelegate;
import com.disney.cruise.disneycruise.feature.menu.model.DiningMenuFootNote;
import com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener;
import com.disney.cruise.disneycruise.model.DiningMenu;
import com.disney.cruise.disneycruise.model.MenuElement;
import com.disney.cruise.disneycruise.model.MenuGroup;
import com.disney.cruise.disneycruise.model.MenuItemImage;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.WildcardDelegate;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class DiningMenuAdapter extends MultiViewTypeAdapter implements StickyHeaders, DiningMenuDetailsOnCategoryDetectedListener.CategoryAdapterPosition {
    private String lastMenuGroupId;
    private int lastCategoryTabPosition = -1;
    private List<String> categoryList = Lists.newArrayList();
    private Map<String, List<String>> menuItemsMap = Maps.newHashMap();

    public DiningMenuAdapter() {
        putDelegate(ViewType.DINING_MENU_HEADER.ordinal(), new DiningMenuHeaderDelegate());
        putDelegate(ViewType.DINING_MENU_INFO_ELEMENT.ordinal(), new DiningMenuElementDelegate());
        putDelegate(ViewType.DIVIDER.ordinal(), new DiningDividerDelegate());
        putDelegate(ViewType.EMPTY_SPACE.ordinal(), new DiningSpaceDelegate());
        putDelegate(ViewType.DINING_MENU_VEGETARIAN.ordinal(), new WildcardDelegate(R$layout.view_dining_vegetarian_disclaimer));
        putDelegate(ViewType.DINING_MENU_LEGEND.ordinal(), new DiningMenuLegendDelegate());
        putDelegate(ViewType.DINING_MENU_FOOT_NOTE.ordinal(), new DiningMenuFootNoteDelegate());
        putDelegate(ViewType.NO_DATA_ITEM.ordinal(), new WildcardDelegate(R$layout.view_dining_menu_empty_state));
    }

    public void setMenu(DiningMenu diningMenu, boolean isRoomService) {
        int i;
        clearItemList();
        this.categoryList.clear();
        this.menuItemsMap.clear();
        if (diningMenu.getMenuGroupList().isEmpty()) {
            addItem(ViewType.NO_DATA_ITEM.ordinal(), (Object) null);
            return;
        }
        Iterator<MenuGroup> it = diningMenu.getMenuGroupList().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            MenuGroup next = it.next();
            this.categoryList.add(next.getId());
            addItem(ViewType.DINING_MENU_HEADER.ordinal(), next);
            List<MenuElement> menuElementList = next.getMenuElementList();
            ArrayList arrayListNewArrayList = Lists.newArrayList();
            while (i < menuElementList.size()) {
                MenuElement menuElement = menuElementList.get(i);
                arrayListNewArrayList.add(next.getId() + menuElement.getId());
                addItem(ViewType.DINING_MENU_INFO_ELEMENT.ordinal(), menuElement);
                if (i < menuElementList.size() - 1) {
                    addItem(ViewType.DIVIDER.ordinal(), Integer.valueOf(R.dimen.margin16));
                }
                i++;
            }
            this.menuItemsMap.put(next.getId(), arrayListNewArrayList);
        }
        if (diningMenu.hasVegetarianDisclaimer()) {
            ViewType viewType = ViewType.EMPTY_SPACE;
            addItem(viewType.ordinal(), Boolean.FALSE);
            addItem(ViewType.DINING_MENU_VEGETARIAN.ordinal(), (Object) null);
            addItem(viewType.ordinal(), Boolean.TRUE);
        } else {
            addItem(ViewType.EMPTY_SPACE.ordinal(), Boolean.FALSE);
        }
        int size = diningMenu.getMenuItemImageLegendList().size();
        while (i < size) {
            MenuItemImage menuItemImage = diningMenu.getMenuItemImageLegendList().get(i);
            i++;
            menuItemImage.setLegendPosition(i);
            menuItemImage.setLegendCount(size);
            addItem(ViewType.DINING_MENU_LEGEND.ordinal(), menuItemImage);
        }
        if (size > 0) {
            addItem(ViewType.EMPTY_SPACE.ordinal(), Boolean.TRUE);
        }
        addItem(ViewType.DINING_MENU_FOOT_NOTE.ordinal(), new DiningMenuFootNote(isRoomService, diningMenu.isHasPrice()));
    }

    public boolean isStickyHeader(int position) {
        return getViewType(position) == ViewType.DINING_MENU_HEADER.ordinal();
    }

    @Override // com.disney.cruise.disneycruise.feature.menu.scroll.DiningMenuDetailsOnCategoryDetectedListener.CategoryAdapterPosition
    public int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition) {
        if (this.categoryList.size() < 2 || itemAdapterPosition <= -1 || itemAdapterPosition >= getItemCount()) {
            return -1;
        }
        int iFindCategoryPositionByCategoryElementId = -1;
        while (itemAdapterPosition >= 0) {
            Object item = getItem(itemAdapterPosition);
            if (item instanceof MenuGroup) {
                String id = ((MenuGroup) item).getId();
                int iFindCategoryPositionByCategoryId = findCategoryPositionByCategoryId(id);
                this.lastMenuGroupId = id;
                iFindCategoryPositionByCategoryElementId = iFindCategoryPositionByCategoryId;
            } else if (item instanceof MenuElement) {
                iFindCategoryPositionByCategoryElementId = findCategoryPositionByCategoryElementId(this.lastMenuGroupId + ((MenuElement) item).getId());
            }
            if (iFindCategoryPositionByCategoryElementId != -1) {
                this.lastCategoryTabPosition = iFindCategoryPositionByCategoryElementId;
                return iFindCategoryPositionByCategoryElementId;
            }
            itemAdapterPosition--;
        }
        return this.lastCategoryTabPosition;
    }

    private int findCategoryPositionByCategoryId(String categoryId) {
        for (int i = 0; i < this.categoryList.size(); i++) {
            if (this.categoryList.get(i).equals(categoryId)) {
                return i;
            }
        }
        return -1;
    }

    private int findCategoryPositionByCategoryElementId(String menuElementId) {
        for (Map.Entry<String, List<String>> entry : this.menuItemsMap.entrySet()) {
            if (entry.getValue().contains(menuElementId)) {
                return findCategoryPositionByCategoryId(entry.getKey());
            }
        }
        return -1;
    }

    private String findCategoryIdByCategoryPosition(int categoryPosition) {
        if (categoryPosition <= -1 || categoryPosition >= this.categoryList.size()) {
            return null;
        }
        return this.categoryList.get(categoryPosition);
    }

    public int getAdapterPositionByCategoryTabPosition(int categoryTabPosition) {
        String strFindCategoryIdByCategoryPosition = findCategoryIdByCategoryPosition(categoryTabPosition);
        if (Strings.isNullOrEmpty(strFindCategoryIdByCategoryPosition)) {
            return -1;
        }
        for (int i = 0; i < getItemCount(); i++) {
            if ((getItem(i) instanceof MenuGroup) && strFindCategoryIdByCategoryPosition.equals(((MenuGroup) getItem(i)).getId())) {
                return i + 1;
            }
        }
        return -1;
    }
}
