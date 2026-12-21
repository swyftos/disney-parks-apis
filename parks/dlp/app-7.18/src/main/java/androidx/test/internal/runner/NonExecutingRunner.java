package androidx.test.internal.runner;

import java.util.ArrayList;
import java.util.Iterator;
import org.junit.runner.Description;
import org.junit.runner.Runner;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.manipulation.Filterable;
import org.junit.runner.manipulation.Sortable;
import org.junit.runner.manipulation.Sorter;
import org.junit.runner.notification.RunNotifier;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class NonExecutingRunner extends Runner implements Sortable, Filterable {
    private final Runner runner;

    NonExecutingRunner(Runner runner) {
        this.runner = runner;
    }

    public Description getDescription() {
        return this.runner.getDescription();
    }

    public void run(RunNotifier runNotifier) {
        generateListOfTests(runNotifier, getDescription());
    }

    public void filter(Filter filter) {
        filter.apply(this.runner);
    }

    public void sort(Sorter sorter) {
        sorter.apply(this.runner);
    }

    private void generateListOfTests(RunNotifier runNotifier, Description description) {
        ArrayList children = description.getChildren();
        if (children.isEmpty()) {
            runNotifier.fireTestStarted(description);
            runNotifier.fireTestFinished(description);
        } else {
            Iterator it = children.iterator();
            while (it.hasNext()) {
                generateListOfTests(runNotifier, (Description) it.next());
            }
        }
    }
}
