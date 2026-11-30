package com.disney.wdpro.aligator;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class Navigator {
    private static String MARKERS = "com.disney.wdpro.navigation.navigation.navigator.markers";
    private static String PENDING_NAVIGATIONS = "com.disney.wdpro.navigation.navigation.navigator.pending_navigations";
    private FragmentActivity activity;
    private LinkedList<Integer> flowMarkers;
    private FragmentManager fragmentManager;
    private int layoutId;
    private NavigationListener listener;
    private Bundle pendingNavigations;

    public interface NavigationListener {
        boolean onNavigate(Navigator navigator, NavigationEntry<?> navigationEntry);
    }

    public Navigator(FragmentActivity fragmentActivity, Bundle bundle) {
        this(fragmentActivity, bundle, android.R.id.content, (NavigationListener) null);
    }

    public Navigator(FragmentActivity fragmentActivity, Bundle bundle, int i, NavigationListener navigationListener) {
        this(fragmentActivity, fragmentActivity.getSupportFragmentManager(), bundle, i, navigationListener);
    }

    public Navigator(Fragment fragment, Bundle bundle, int i, NavigationListener navigationListener) {
        this(fragment.getActivity(), fragment.getChildFragmentManager(), bundle, i, navigationListener);
    }

    private Navigator(FragmentActivity fragmentActivity, FragmentManager fragmentManager, Bundle bundle, int i, NavigationListener navigationListener) {
        this.activity = fragmentActivity;
        this.listener = navigationListener;
        this.layoutId = i;
        this.fragmentManager = fragmentManager;
        if (bundle == null || bundle.get(MARKERS) == null) {
            this.flowMarkers = Lists.newLinkedList();
        } else {
            this.flowMarkers = Lists.newLinkedList((List) bundle.get(MARKERS));
        }
        restorePendingNavigations(bundle);
        this.fragmentManager.addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.disney.wdpro.aligator.Navigator.1
            public void onBackStackChanged() {
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                for (int i2 = 0; i2 < Navigator.this.fragmentManager.getBackStackEntryCount(); i2++) {
                    arrayListNewArrayList.add(Integer.valueOf(Navigator.this.fragmentManager.getBackStackEntryAt(i2).getId()));
                }
                Navigator.this.flowMarkers.retainAll(arrayListNewArrayList);
            }
        });
    }

    private void restorePendingNavigations(Bundle bundle) {
        if (bundle != null && bundle.containsKey(PENDING_NAVIGATIONS)) {
            this.pendingNavigations = bundle.getBundle(PENDING_NAVIGATIONS);
        } else {
            this.pendingNavigations = new Bundle();
        }
    }

    public void saveInstanceState(Bundle bundle) {
        bundle.putSerializable(MARKERS, this.flowMarkers);
        bundle.putBundle(PENDING_NAVIGATIONS, this.pendingNavigations);
    }

    private int pushFragment(int i, Fragment fragment, String str, boolean z, NavigationEntry.CustomAnimations customAnimations) {
        String resourceName = this.activity.getResources().getResourceName(i);
        if (resourceName == null || !resourceName.startsWith(this.activity.getPackageName())) {
            throw new IllegalArgumentException("Layout id provided to navigator is invalid.");
        }
        FragmentTransaction fragmentTransactionBeginTransaction = this.fragmentManager.beginTransaction();
        if (customAnimations != null) {
            fragmentTransactionBeginTransaction.setCustomAnimations(customAnimations.enter, customAnimations.exit, customAnimations.popEnter, customAnimations.popExit);
        }
        if (z) {
            fragmentTransactionBeginTransaction.addToBackStack(str);
        }
        return fragmentTransactionBeginTransaction.replace(i, fragment, str).commitAllowingStateLoss();
    }

    public FragmentNavigationEntry.Builder to(Fragment fragment) {
        Preconditions.checkState(!fragment.isAdded(), "The fragment was already added to an activity before calling the navigator.");
        return new FragmentNavigationEntry.Builder(this, fragment);
    }

    public IntentNavigationEntry.Builder to(Intent intent) {
        return new IntentNavigationEntry.Builder(this, intent);
    }

    public DialogFragmentNavigationEntry.Builder to(DialogFragment dialogFragment) {
        return new DialogFragmentNavigationEntry.Builder(this, dialogFragment);
    }

    public DeepLinkNavigationEntry.Builder to(Uri uri) {
        return new DeepLinkNavigationEntry.Builder(this, uri);
    }

    protected void navigateTo(FragmentNavigationEntry fragmentNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, fragmentNavigationEntry)) {
            if (fragmentNavigationEntry.isClearHistory()) {
                clearFragmentNavigationHistory();
            }
            Fragment target = fragmentNavigationEntry.getTarget();
            String tag = fragmentNavigationEntry.getTag();
            NavigationEntry.CustomAnimations animations = fragmentNavigationEntry.getAnimations();
            Integer containerId = fragmentNavigationEntry.getContainerId();
            if (containerId == null) {
                containerId = Integer.valueOf(this.layoutId);
            }
            if (fragmentNavigationEntry.isNoPush()) {
                pushFragment(containerId.intValue(), target, tag, false, animations);
            } else {
                if (fragmentNavigationEntry.isSubFlow()) {
                    DLog.d("Starting subflow from fragment: %s", target.getClass().getSimpleName());
                    Preconditions.checkState(this.flowMarkers.isEmpty(), "You can only have one subflow. Nested subflows are not supported at the moment.");
                    this.flowMarkers.add(Integer.valueOf(pushFragment(containerId.intValue(), target, null, true, animations)));
                    return;
                }
                pushFragment(containerId.intValue(), target, tag, true, animations);
            }
        }
    }

    protected void navigateTo(IntentNavigationEntry intentNavigationEntry) {
        Fragment fragmentFindFragmentByTag;
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, intentNavigationEntry)) {
            int requestCode = intentNavigationEntry.getRequestCode();
            Intent target = intentNavigationEntry.getTarget();
            Bundle activityOptionsBundle = intentNavigationEntry.getActivityOptionsBundle(this.activity);
            if (requestCode == -1) {
                this.activity.startActivity(target, activityOptionsBundle);
            } else {
                int startFromFragmentId = intentNavigationEntry.getStartFromFragmentId();
                String startFromFragmentWithTag = intentNavigationEntry.getStartFromFragmentWithTag();
                if (startFromFragmentId == -1 && startFromFragmentWithTag == null) {
                    this.activity.startActivityForResult(target, requestCode, activityOptionsBundle);
                } else {
                    if (startFromFragmentId != -1) {
                        fragmentFindFragmentByTag = this.fragmentManager.findFragmentById(startFromFragmentId);
                    } else {
                        fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag(startFromFragmentWithTag);
                    }
                    if (fragmentFindFragmentByTag == null) {
                        DLog.e("Trying to start an activity from an unexisting fragment with id: %s", Integer.valueOf(startFromFragmentId));
                        return;
                    }
                    this.activity.startActivityFromFragment(fragmentFindFragmentByTag, target, requestCode, activityOptionsBundle);
                }
            }
            NavigationEntry.CustomAnimations animations = intentNavigationEntry.getAnimations();
            if (animations != null) {
                this.activity.overridePendingTransition(animations.enter, animations.exit);
            }
        }
    }

    protected void navigateTo(DialogFragmentNavigationEntry dialogFragmentNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, dialogFragmentNavigationEntry)) {
            dialogFragmentNavigationEntry.getTarget().show(this.fragmentManager, dialogFragmentNavigationEntry.getTag());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.disney.wdpro.aligator.IntentNavigationEntry] */
    protected void navigateTo(DeepLinkNavigationEntry deepLinkNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if ((navigationListener == null || !navigationListener.onNavigate(this, deepLinkNavigationEntry)) && deepLinkNavigationEntry.willLaunchWithImplicitIntent()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(deepLinkNavigationEntry.getTarget());
            if (deepLinkNavigationEntry.getBundle() != null) {
                intent.putExtras(deepLinkNavigationEntry.getBundle());
            }
            if (this.activity.getPackageManager().queryIntentActivities(intent, 131072).size() > 0) {
                navigateTo((IntentNavigationEntry) new IntentNavigationEntry.Builder(intent).build2());
            } else {
                DLog.e("No activity resolved for intent %s", intent);
            }
        }
    }

    public void clearFragmentNavigationHistory() {
        if (this.fragmentManager.getBackStackEntryCount() > 0) {
            this.fragmentManager.popBackStack(this.fragmentManager.getBackStackEntryAt(0).getId(), 1);
        } else {
            DLog.w("No backstack found trying to clear backstack.", new Object[0]);
        }
    }

    public void finishSubFlow() {
        Integer numPollLast = this.flowMarkers.pollLast();
        if (numPollLast != null) {
            DLog.d("Ending subflow.", new Object[0]);
            this.fragmentManager.popBackStack(numPollLast.intValue(), 1);
        }
    }

    public void navigateOneStepBack() {
        this.fragmentManager.popBackStack();
    }

    public void addPendingNavigation(String str, NavigationEntry<?> navigationEntry) {
        this.pendingNavigations.putParcelable(str, navigationEntry);
    }

    public void executePendingNavigation(String str, Boolean bool) {
        boolean zBooleanValue;
        NavigationEntry<?> navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
        if (bool == null) {
            zBooleanValue = (navigationEntry == null || navigationEntry.isSticky()) ? false : true;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        if (zBooleanValue) {
            navigateTo(removePendingNavigation(str));
        } else {
            navigateTo(navigationEntry);
        }
    }

    public void executePendingNavigation(String str) {
        executePendingNavigation(str, null);
    }

    public NavigationEntry<?> getPendingNavigation(String str) {
        return (NavigationEntry) this.pendingNavigations.getParcelable(str);
    }

    public NavigationEntry<?> removePendingNavigation(String str) {
        NavigationEntry<?> navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
        this.pendingNavigations.remove(str);
        return navigationEntry;
    }

    public Activity getActivity() {
        return this.activity;
    }

    public void navigateTo(NavigationEntry<?> navigationEntry) {
        NavigationListener navigationListener;
        if (navigationEntry instanceof FragmentNavigationEntry) {
            navigateTo((FragmentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof IntentNavigationEntry) {
            navigateTo((IntentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof DialogFragmentNavigationEntry) {
            navigateTo((DialogFragmentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof DeepLinkNavigationEntry) {
            navigateTo((DeepLinkNavigationEntry) navigationEntry);
        } else {
            if (navigationEntry == null || (navigationListener = this.listener) == null) {
                return;
            }
            navigationListener.onNavigate(this, navigationEntry);
        }
    }
}
