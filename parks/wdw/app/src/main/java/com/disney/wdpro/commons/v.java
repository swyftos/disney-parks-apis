package com.disney.wdpro.commons;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.google.common.collect.q1;
import com.squareup.otto.Bus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
public class v {
    private List<b> actions;
    private Activity currentActivity;

    public static class a {
        private List<b> actions = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        public List<b> c() {
            return this.actions;
        }

        @SafeVarargs
        public final a b(u uVar, Class<? extends Activity>... clsArr) {
            this.actions.add(new b(uVar, clsArr));
            return this;
        }
    }

    private static class b implements u {
        private final u action;
        private final List<Class<? extends Activity>> activities;

        public b(u uVar, Class<? extends Activity>... clsArr) {
            this.activities = q1.l(clsArr);
            this.action = uVar;
        }

        public boolean a(Activity activity) {
            return this.activities.contains(activity.getClass());
        }

        @Override // com.disney.wdpro.commons.u
        public String getId() {
            return this.action.getId();
        }

        @Override // com.disney.wdpro.commons.u
        public void onHide(Activity activity) {
            this.action.onHide(activity);
        }

        @Override // com.disney.wdpro.commons.u
        public void onShow(Activity activity) {
            this.action.onShow(activity);
        }
    }

    public static class c {
        private String id;
        private IntentNavigationEntry navigationEntry;
    }

    public interface d {
        boolean a(String str, IntentNavigationEntry intentNavigationEntry);
    }

    @Inject
    public v(a aVar, Bus bus) {
        this.actions = aVar.c();
        bus.register(this);
    }

    private void d(IntentNavigationEntry intentNavigationEntry) {
        this.currentActivity.startActivity((Intent) intentNavigationEntry.getTarget());
        NavigationEntry.b animations = intentNavigationEntry.getAnimations();
        if (animations != null) {
            this.currentActivity.overridePendingTransition(animations.enter, animations.exit);
        }
    }

    public void a(Activity activity) {
        if (this.currentActivity != null) {
            for (b bVar : this.actions) {
                if (bVar.a(this.currentActivity)) {
                    bVar.onHide(activity);
                }
            }
        }
        this.currentActivity = null;
    }

    public void b(Activity activity) {
        this.currentActivity = activity;
        if (activity != null) {
            for (b bVar : this.actions) {
                if (bVar.a(this.currentActivity)) {
                    bVar.onShow(activity);
                }
            }
        }
    }

    @Subscribe
    public void c(c cVar) {
        if (this.currentActivity != null) {
            for (b bVar : this.actions) {
                if (bVar.getId().equals(cVar.id) && bVar.a(this.currentActivity)) {
                    ComponentCallbacks2 componentCallbacks2 = this.currentActivity;
                    if (!(componentCallbacks2 instanceof d) || ((d) componentCallbacks2).a(bVar.getId(), cVar.navigationEntry)) {
                        d(cVar.navigationEntry);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
