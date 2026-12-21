package androidx.test.espresso;

import android.view.View;
import androidx.test.espresso.base.RootViewPicker;
import androidx.test.espresso.base.ViewFinderImpl;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.matcher.RootMatchers;
import androidx.test.espresso.remote.RemoteInteraction;
import androidx.test.espresso.remote.RemoteInteractionRegistry;
import java.util.concurrent.atomic.AtomicReference;
import org.hamcrest.Matcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
class ViewInteractionModule {
    private final Matcher viewMatcher;
    private final AtomicReference rootMatcher = new AtomicReference(RootMatchers.DEFAULT);
    private final AtomicReference needsActivity = new AtomicReference(Boolean.TRUE);

    ViewInteractionModule(Matcher matcher) {
        this.viewMatcher = (Matcher) Preconditions.checkNotNull(matcher);
    }

    AtomicReference provideNeedsActivity() {
        return this.needsActivity;
    }

    RemoteInteraction provideRemoteInteraction() {
        return RemoteInteractionRegistry.getInstance();
    }

    AtomicReference provideRootMatcher() {
        return this.rootMatcher;
    }

    public View provideRootView(RootViewPicker rootViewPicker) {
        return rootViewPicker.m55get();
    }

    ViewFinder provideViewFinder(ViewFinderImpl viewFinderImpl) {
        return viewFinderImpl;
    }

    Matcher provideViewMatcher() {
        return this.viewMatcher;
    }
}
