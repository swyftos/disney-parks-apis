package com.disney.wdpro.commons.utils;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ActivityManager {
    private static Stack<Activity> activityStack;
    private static volatile ActivityManager sInstance;
    private AnalyticsHelper analyticsHelper;

    private ActivityManager() {
    }

    public static ActivityManager getInstance() {
        if (sInstance == null) {
            synchronized (ActivityManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ActivityManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void addActivity(Activity activity) {
        if (activityStack == null) {
            activityStack = new Stack<>();
        }
        activityStack.add(activity);
    }

    public void clearTop(Class<?> cls, boolean z) {
        Iterator<Activity> it = activityStack.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                for (int size = activityStack.size() - 1; size >= 0; size--) {
                    Activity activity = activityStack.get(size);
                    if (cls.equals(activity.getClass())) {
                        if (z) {
                            return;
                        }
                        activityStack.remove(size);
                        activity.finish();
                        return;
                    }
                    activityStack.remove(size);
                    activity.finish();
                }
                return;
            }
        }
    }

    public Activity currentActivity() {
        return activityStack.lastElement();
    }

    public void finishActivitiesCurrentTime(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        for (Activity activity : activityStack) {
            if (activity.getClass().equals(cls)) {
                arrayList.add(activity);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            finishActivity((Activity) it.next());
        }
    }

    public void finishActivity() {
        finishActivity(activityStack.lastElement());
    }

    public void finishActivity(Activity activity) {
        if (activity != null) {
            activityStack.remove(activity);
            activity.finish();
        }
    }

    public void finishActivity(Class<?> cls) {
        for (Activity activity : activityStack) {
            if (activity.getClass().equals(cls)) {
                finishActivity(activity);
            }
        }
    }

    public void finishAllActivity() {
        for (int i = 0; i < activityStack.size(); i++) {
            if (activityStack.get(i) != null) {
                activityStack.get(i).finish();
            }
        }
        activityStack.clear();
    }

    public void finishAtActivityReserveTop(Class<?> cls) {
        if (cls == null) {
            return;
        }
        for (int size = activityStack.size() - 2; size >= 0; size--) {
            Activity activity = activityStack.get(size);
            activityStack.remove(size);
            activity.finish();
            if (cls.equals(activity.getClass())) {
                return;
            }
        }
    }

    public void finishAtSpecifiedActivity(Class<?> cls) {
        Iterator<Activity> it = activityStack.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (!next.getClass().equals(cls)) {
                it.remove();
                next.finish();
            }
        }
    }

    public Activity getActivity(Class<?> cls) {
        for (Activity activity : activityStack) {
            if (activity.getClass().equals(cls)) {
                return activity;
            }
        }
        return null;
    }

    public AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public FragmentActivity getFragmentActivity() {
        for (int i = 0; i < activityStack.size(); i++) {
            Object obj = (Activity) activityStack.get(i);
            if (obj instanceof FragmentActivity) {
                return (FragmentActivity) obj;
            }
        }
        return null;
    }

    public Activity getNthLastActivity(int i) {
        if (activityStack.isEmpty() || i <= 0 || i > activityStack.size()) {
            return null;
        }
        Stack<Activity> stack = activityStack;
        return stack.get(stack.size() - i);
    }

    public Activity getTopActivity(Class<?> cls) {
        for (int size = activityStack.size() - 1; size >= 0; size--) {
            Activity activity = activityStack.get(size);
            if (!cls.equals(activity.getClass())) {
                return activity;
            }
        }
        return null;
    }

    public void removeActivity(Activity activity) {
        Stack<Activity> stack = activityStack;
        if (stack == null) {
            return;
        }
        stack.remove(activity);
    }

    public void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }
}
