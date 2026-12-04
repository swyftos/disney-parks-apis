package androidx.test.internal.runner.filters;

import java.util.Iterator;
import org.junit.runner.Description;
import org.junit.runner.manipulation.Filter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public abstract class ParentFilter extends Filter {
    protected abstract boolean evaluateTest(Description description);

    public boolean shouldRun(Description description) {
        if (description.isTest()) {
            return evaluateTest(description);
        }
        Iterator it = description.getChildren().iterator();
        while (it.hasNext()) {
            if (shouldRun((Description) it.next())) {
                return true;
            }
        }
        return false;
    }
}
