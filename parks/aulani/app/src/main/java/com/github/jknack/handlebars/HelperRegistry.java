package com.github.jknack.handlebars;

import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URI;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface HelperRegistry {
    public static final String HELPER_MISSING = "helperMissing";

    <C> Helper<C> helper(String str);

    Set<Map.Entry<String, Helper<?>>> helpers();

    <H> HelperRegistry registerHelper(String str, Helper<H> helper);

    <H> HelperRegistry registerHelperMissing(Helper<H> helper);

    HelperRegistry registerHelpers(File file) throws Exception;

    HelperRegistry registerHelpers(Class<?> cls);

    HelperRegistry registerHelpers(Object obj);

    HelperRegistry registerHelpers(String str, InputStream inputStream) throws Exception;

    HelperRegistry registerHelpers(String str, Reader reader) throws Exception;

    HelperRegistry registerHelpers(String str, String str2) throws Exception;

    HelperRegistry registerHelpers(URI uri) throws Exception;
}
