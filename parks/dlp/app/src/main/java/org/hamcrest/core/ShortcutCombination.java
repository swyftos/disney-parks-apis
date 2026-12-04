package org.hamcrest.core;

import java.util.Iterator;
import org.apache.commons.lang3.StringUtils;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes6.dex */
abstract class ShortcutCombination extends BaseMatcher {
    private final Iterable matchers;

    public ShortcutCombination(Iterable iterable) {
        this.matchers = iterable;
    }

    protected boolean matches(Object obj, boolean z) {
        Iterator it = this.matchers.iterator();
        while (it.hasNext()) {
            if (((Matcher) it.next()).matches(obj) == z) {
                return z;
            }
        }
        return !z;
    }

    public void describeTo(Description description, String str) {
        description.appendList("(", StringUtils.SPACE + str + StringUtils.SPACE, ")", this.matchers);
    }
}
