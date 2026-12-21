package org.picocontainer.paranamer;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
public interface Paranamer {
    public static final String[] EMPTY_NAMES = new String[0];
    public static final String __PARANAMER_DATA = "lookupParameterNames java.lang.reflect.AccessibleObject methodOrConstructor \nlookupParameterNames java.lang.reflect.AccessibleObject,boolean methodOrConstructor,throwExceptionIfMissing \n";

    String[] lookupParameterNames(AccessibleObject accessibleObject);

    String[] lookupParameterNames(AccessibleObject accessibleObject, boolean z);
}
