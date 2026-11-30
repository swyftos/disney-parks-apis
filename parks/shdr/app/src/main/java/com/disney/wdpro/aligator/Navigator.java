package com.disney.wdpro.aligator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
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
        boolean onNavigate(Navigator navigator, NavigationEntry navigationEntry);
    }

    public Navigator(Fragment fragment, Bundle bundle, int i, NavigationListener navigationListener) {
        this(fragment.getActivity(), fragment.getChildFragmentManager(), bundle, i, navigationListener);
    }

    public Navigator(FragmentActivity fragmentActivity, Bundle bundle, int i, NavigationListener navigationListener) {
        this(fragmentActivity, fragmentActivity.getSupportFragmentManager(), bundle, i, navigationListener);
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
            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public void onBackStackChanged() {
                ArrayList arrayListNewArrayList = Lists.newArrayList();
                for (int i2 = 0; i2 < Navigator.this.fragmentManager.getBackStackEntryCount(); i2++) {
                    arrayListNewArrayList.add(Integer.valueOf(Navigator.this.fragmentManager.getBackStackEntryAt(i2).getId()));
                }
                Navigator.this.flowMarkers.retainAll(arrayListNewArrayList);
            }
        });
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

    private void restorePendingNavigations(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PENDING_NAVIGATIONS)) {
            this.pendingNavigations = new Bundle();
        } else {
            this.pendingNavigations = bundle.getBundle(PENDING_NAVIGATIONS);
        }
    }

    public void clearFragmentNavigationHistory() {
        if (this.fragmentManager.getBackStackEntryCount() > 0) {
            this.fragmentManager.popBackStack(this.fragmentManager.getBackStackEntryAt(0).getId(), 1);
        }
    }

    public void executePendingNavigation(String str) {
        executePendingNavigation(str, null);
    }

    public void executePendingNavigation(String str, Boolean bool) {
        boolean zBooleanValue;
        NavigationEntry navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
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

    protected void navigateTo(DeepLinkNavigationEntry deepLinkNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if ((navigationListener == null || !navigationListener.onNavigate(this, deepLinkNavigationEntry)) && deepLinkNavigationEntry.willLaunchWithImplicitIntent()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData((Uri) deepLinkNavigationEntry.getTarget());
            if (this.activity.getPackageManager().queryIntentActivities(intent, 131072).size() > 0) {
                navigateTo(new IntentNavigationEntry.Builder(intent).build());
            }
        }
    }

    protected void navigateTo(DialogFragmentNavigationEntry dialogFragmentNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, dialogFragmentNavigationEntry)) {
            ((DialogFragment) dialogFragmentNavigationEntry.getTarget()).show(this.fragmentManager, dialogFragmentNavigationEntry.getTag());
        }
    }

    protected void navigateTo(FragmentNavigationEntry fragmentNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, fragmentNavigationEntry)) {
            if (fragmentNavigationEntry.isClearHistory()) {
                clearFragmentNavigationHistory();
            }
            Fragment fragment = (Fragment) fragmentNavigationEntry.getTarget();
            String tag = fragmentNavigationEntry.getTag();
            NavigationEntry.CustomAnimations animations = fragmentNavigationEntry.getAnimations();
            Integer containerId = fragmentNavigationEntry.getContainerId();
            if (containerId == null) {
                containerId = Integer.valueOf(this.layoutId);
            }
            if (fragmentNavigationEntry.isNoPush()) {
                pushFragment(containerId.intValue(), fragment, tag, false, animations);
            } else {
                if (!fragmentNavigationEntry.isSubFlow()) {
                    pushFragment(containerId.intValue(), fragment, tag, true, animations);
                    return;
                }
                fragment.getClass();
                Preconditions.checkState(this.flowMarkers.isEmpty(), "You can only have one subflow. Nested subflows are not supported at the moment.");
                this.flowMarkers.add(Integer.valueOf(pushFragment(containerId.intValue(), fragment, null, true, animations)));
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected void navigateTo(IntentNavigationEntry intentNavigationEntry) {
        NavigationListener navigationListener = this.listener;
        if (navigationListener == null || !navigationListener.onNavigate(this, intentNavigationEntry)) {
            int requestCode = intentNavigationEntry.getRequestCode();
            Intent intent = (Intent) intentNavigationEntry.getTarget();
            Bundle activityOptionsBundle = intentNavigationEntry.getActivityOptionsBundle(this.activity);
            if (requestCode == -1) {
                this.activity.startActivity(intent, activityOptionsBundle);
            } else {
                int startFromFragmentId = intentNavigationEntry.getStartFromFragmentId();
                String startFromFragmentWithTag = intentNavigationEntry.getStartFromFragmentWithTag();
                if (startFromFragmentId == -1 && startFromFragmentWithTag == null) {
                    this.activity.startActivityForResult(intent, requestCode, activityOptionsBundle);
                } else {
                    Fragment fragmentFindFragmentById = startFromFragmentId != -1 ? this.fragmentManager.findFragmentById(startFromFragmentId) : this.fragmentManager.findFragmentByTag(startFromFragmentWithTag);
                    if (fragmentFindFragmentById == null) {
                        return;
                    } else {
                        this.activity.startActivityFromFragment(fragmentFindFragmentById, intent, requestCode, activityOptionsBundle);
                    }
                }
            }
            NavigationEntry.CustomAnimations animations = intentNavigationEntry.getAnimations();
            if (animations != null) {
                this.activity.overridePendingTransition(animations.enter, animations.exit);
            }
        }
    }

    public void navigateTo(NavigationEntry navigationEntry) {
        if (navigationEntry instanceof FragmentNavigationEntry) {
            navigateTo((FragmentNavigationEntry) navigationEntry);
            return;
        }
        if (navigationEntry instanceof IntentNavigationEntry) {
            navigateTo((IntentNavigationEntry) navigationEntry);
        } else if (navigationEntry instanceof DialogFragmentNavigationEntry) {
            navigateTo((DialogFragmentNavigationEntry) navigationEntry);
        } else if (navigationEntry instanceof DeepLinkNavigationEntry) {
            navigateTo((DeepLinkNavigationEntry) navigationEntry);
        }
    }

    public NavigationEntry removePendingNavigation(String str) {
        NavigationEntry navigationEntry = (NavigationEntry) this.pendingNavigations.getParcelable(str);
        this.pendingNavigations.remove(str);
        return navigationEntry;
    }

    public FragmentNavigationEntry.Builder to(Fragment fragment) {
        Preconditions.checkState(!fragment.isAdded(), "The fragment was already added to an activity before calling the navigator.");
        return new FragmentNavigationEntry.Builder(this, fragment);
    }

    public IntentNavigationEntry.Builder to(Intent intent) {
        return new IntentNavigationEntry.Builder(this, intent);
    }
}
