package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.google.common.collect.Lists;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class TakeOverManager {
    private List<TakeOverConfiguration> actions;
    private Activity currentActivity;

    public interface TakeOverListener {
        boolean onTakeOver(String str, IntentNavigationEntry intentNavigationEntry);
    }

    @Inject
    public TakeOverManager(TakeOverActions takeOverActions, Bus bus) {
        this.actions = takeOverActions.getActions();
        bus.register(this);
    }

    public void onShow(Activity activity) {
        this.currentActivity = activity;
        if (activity != null) {
            for (TakeOverConfiguration takeOverConfiguration : this.actions) {
                if (takeOverConfiguration.shouldShow(this.currentActivity)) {
                    takeOverConfiguration.onShow(activity);
                }
            }
        }
    }

    public void onHide(Activity activity) {
        if (this.currentActivity != null) {
            for (TakeOverConfiguration takeOverConfiguration : this.actions) {
                if (takeOverConfiguration.shouldShow(this.currentActivity)) {
                    takeOverConfiguration.onHide(activity);
                }
            }
        }
        this.currentActivity = null;
    }

    private void showTakeOver(IntentNavigationEntry intentNavigationEntry) {
        this.currentActivity.startActivity(intentNavigationEntry.getTarget());
        NavigationEntry.CustomAnimations animations = intentNavigationEntry.getAnimations();
        if (animations != null) {
            this.currentActivity.overridePendingTransition(animations.enter, animations.exit);
        }
    }

    @Subscribe
    public void onTakeOver(TakeOverEvent takeOverEvent) {
        if (this.currentActivity != null) {
            for (TakeOverConfiguration takeOverConfiguration : this.actions) {
                if (takeOverConfiguration.getId().equals(takeOverEvent.id) && takeOverConfiguration.shouldShow(this.currentActivity)) {
                    ComponentCallbacks2 componentCallbacks2 = this.currentActivity;
                    if (!(componentCallbacks2 instanceof TakeOverListener) || ((TakeOverListener) componentCallbacks2).onTakeOver(takeOverConfiguration.getId(), takeOverEvent.navigationEntry)) {
                        showTakeOver(takeOverEvent.navigationEntry);
                        return;
                    }
                    return;
                }
            }
        }
    }

    private static class TakeOverConfiguration implements TakeOverAction {
        private final TakeOverAction action;
        private final List<Class<? extends Activity>> activities;

        public TakeOverConfiguration(TakeOverAction takeOverAction, Class<? extends Activity>... clsArr) {
            this.activities = Lists.newArrayList(clsArr);
            this.action = takeOverAction;
        }

        @Override // com.disney.wdpro.commons.TakeOverAction
        public String getId() {
            return this.action.getId();
        }

        public boolean shouldShow(Activity activity) {
            return this.activities.contains(activity.getClass());
        }

        @Override // com.disney.wdpro.commons.TakeOverAction
        public void onShow(Activity activity) {
            this.action.onShow(activity);
        }

        @Override // com.disney.wdpro.commons.TakeOverAction
        public void onHide(Activity activity) {
            this.action.onHide(activity);
        }
    }

    public static class TakeOverEvent {
        private String id;
        private IntentNavigationEntry navigationEntry;

        public TakeOverEvent(String str, IntentNavigationEntry intentNavigationEntry) {
            this.id = str;
            this.navigationEntry = intentNavigationEntry;
        }
    }

    public static class TakeOverActions {
        private List<TakeOverConfiguration> actions = new ArrayList();

        @SafeVarargs
        public final TakeOverActions addAction(TakeOverAction takeOverAction, Class<? extends Activity>... clsArr) {
            this.actions.add(new TakeOverConfiguration(takeOverAction, clsArr));
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<TakeOverConfiguration> getActions() {
            return this.actions;
        }
    }
}
