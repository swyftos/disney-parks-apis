package com.disney.wdpro.facility.repository;

import com.disney.wdpro.dash.Result;
import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface ExtendedCategoriesRepository {
    Result<ExtendedCategory> getExtendedCategory(String str);
}
