package org.junit.experimental.categories;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.runner.FilterFactory;
import org.junit.runner.FilterFactoryParams;
import org.junit.runner.manipulation.Filter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes3.dex */
public final class IncludeCategories extends CategoryFilterFactory {
    @Override // org.junit.experimental.categories.CategoryFilterFactory
    public /* bridge */ /* synthetic */ Filter createFilter(FilterFactoryParams filterFactoryParams) throws FilterFactory.FilterNotCreatedException {
        return super.createFilter(filterFactoryParams);
    }

    @Override // org.junit.experimental.categories.CategoryFilterFactory
    protected Filter createFilter(List<Class<?>> list) {
        return new IncludesAny(list);
    }

    private static class IncludesAny extends Categories.CategoryFilter {
        public IncludesAny(List list) {
            this(new HashSet(list));
        }

        public IncludesAny(Set set) {
            super(true, (Set<Class<?>>) set, true, (Set<Class<?>>) null);
        }

        @Override // org.junit.experimental.categories.Categories.CategoryFilter
        public String describe() {
            return "includes " + super.describe();
        }
    }
}
