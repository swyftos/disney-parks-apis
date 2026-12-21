package org.hamcrest.core;

import java.util.Iterator;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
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
        description.appendList("(", " " + str + " ", ")", this.matchers);
    }
}
