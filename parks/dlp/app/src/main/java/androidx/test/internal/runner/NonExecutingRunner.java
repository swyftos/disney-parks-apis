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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
