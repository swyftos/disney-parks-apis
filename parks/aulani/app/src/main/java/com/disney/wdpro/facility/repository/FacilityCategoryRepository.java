package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.Category;
import com.disney.wdpro.facility.model.CategoryListItem;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface FacilityCategoryRepository {
    Category findCategory(String str);

    Result<Category> observeCategory(String str);

    List<CategoryListItem> retrieveCategories();
}
