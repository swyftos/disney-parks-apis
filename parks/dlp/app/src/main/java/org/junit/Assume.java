package org.junit;

import java.util.Arrays;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public class Assume {
    @Deprecated
    public Assume() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeTrue(boolean z) throws org.junit.internal.AssumptionViolatedException {
        assumeThat(Boolean.valueOf(z), CoreMatchers.is(Boolean.TRUE));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeFalse(boolean z) throws org.junit.internal.AssumptionViolatedException {
        assumeThat(Boolean.valueOf(z), CoreMatchers.is(Boolean.FALSE));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeTrue(String str, boolean z) throws org.junit.internal.AssumptionViolatedException {
        if (!z) {
            throw new AssumptionViolatedException(str);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeFalse(String str, boolean z) throws org.junit.internal.AssumptionViolatedException {
        assumeTrue(str, !z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeNotNull(Object... objArr) throws org.junit.internal.AssumptionViolatedException {
        assumeThat(objArr, CoreMatchers.notNullValue());
        assumeThat(Arrays.asList(objArr), CoreMatchers.everyItem(CoreMatchers.notNullValue()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static <T> void assumeThat(T t, Matcher<T> matcher) throws org.junit.internal.AssumptionViolatedException {
        if (!matcher.matches(t)) {
            throw new AssumptionViolatedException(t, matcher);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static <T> void assumeThat(String str, T t, Matcher<T> matcher) throws org.junit.internal.AssumptionViolatedException {
        if (!matcher.matches(t)) {
            throw new AssumptionViolatedException(str, t, matcher);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeNoException(Throwable th) throws org.junit.internal.AssumptionViolatedException {
        assumeThat(th, CoreMatchers.nullValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.junit.internal.AssumptionViolatedException */
    public static void assumeNoException(String str, Throwable th) throws org.junit.internal.AssumptionViolatedException {
        assumeThat(str, th, CoreMatchers.nullValue());
    }
}
