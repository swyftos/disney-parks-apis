package org.junit.runner;

import org.junit.internal.Classes;
import org.junit.runner.manipulation.Filter;
import org.picocontainer.paranamer.AnnotationParanamer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
abstract class FilterFactories {
    public static Filter createFilterFromFilterSpec(Request request, String str) {
        String[] strArrSplit;
        Description description = request.getRunner().getDescription();
        if (str.contains("=")) {
            strArrSplit = str.split("=", 2);
        } else {
            strArrSplit = new String[]{str, AnnotationParanamer.Jsr330Helper.__PARANAMER_DATA};
        }
        return createFilter(strArrSplit[0], new FilterFactoryParams(description, strArrSplit[1]));
    }

    public static Filter createFilter(String str, FilterFactoryParams filterFactoryParams) {
        return createFilterFactory(str).createFilter(filterFactoryParams);
    }

    static FilterFactory createFilterFactory(String str) throws FilterFactory.FilterNotCreatedException {
        try {
            return createFilterFactory(Classes.getClass(str).asSubclass(FilterFactory.class));
        } catch (Exception e) {
            throw new FilterFactory.FilterNotCreatedException(e);
        }
    }

    static FilterFactory createFilterFactory(Class cls) throws FilterFactory.FilterNotCreatedException {
        try {
            return (FilterFactory) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            throw new FilterFactory.FilterNotCreatedException(e);
        }
    }
}
