package org.junit.rules;

import java.util.ArrayList;
import java.util.List;
import org.hamcrest.CoreMatchers;
import org.hamcrest.Matcher;
import org.junit.matchers.JUnitMatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes7.dex */
class ExpectedExceptionMatcherBuilder {
    private final List matchers = new ArrayList();

    private Matcher cast(Matcher matcher) {
        return matcher;
    }

    ExpectedExceptionMatcherBuilder() {
    }

    void add(Matcher matcher) {
        this.matchers.add(matcher);
    }

    boolean expectsThrowable() {
        return !this.matchers.isEmpty();
    }

    Matcher build() {
        return JUnitMatchers.isThrowable(allOfTheMatchers());
    }

    private Matcher allOfTheMatchers() {
        if (this.matchers.size() == 1) {
            return cast((Matcher) this.matchers.get(0));
        }
        return CoreMatchers.allOf(castedMatchers());
    }

    private List castedMatchers() {
        return new ArrayList(this.matchers);
    }
}
