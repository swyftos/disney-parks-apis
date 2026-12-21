package co.ujet.android.app;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import co.ujet.android.R;
import co.ujet.android.app.common.BaseFragment;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class FragmentHelper {
    public static boolean a(AppCompatActivity appCompatActivity) {
        Iterator it = appCompatActivity.getSupportFragmentManager().getFragments().iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()).getClass().getName().startsWith("co.ujet.android.")) {
                return false;
            }
        }
        return true;
    }

    public static void b(BaseFragment baseFragment, BaseFragment baseFragment2, String str) {
        FragmentManager fragmentManager = baseFragment.getFragmentManager();
        if (!baseFragment.isAdded() || fragmentManager == null) {
            return;
        }
        if (fragmentManager.getBackStackEntryCount() > 0) {
            fragmentManager.popBackStackImmediate(fragmentManager.getBackStackEntryAt(0).getId(), 1);
        }
        fragmentManager.beginTransaction().replace(R.id.fragment_container, baseFragment2, str).addToBackStack((String) null).setTransition(4097).commitAllowingStateLoss();
    }

    public static void a(BaseFragment baseFragment, BaseFragment baseFragment2, String str) {
        FragmentManager fragmentManager = baseFragment.getFragmentManager();
        if (!baseFragment.isAdded() || fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().replace(R.id.fragment_container, baseFragment2, str).addToBackStack(baseFragment.getTag()).setTransition(4097).commitAllowingStateLoss();
    }

    public static void a(AppCompatActivity appCompatActivity, BaseFragment baseFragment, String str) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        if (supportFragmentManager.findFragmentByTag(str) != null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        for (Fragment fragment : supportFragmentManager.getFragments()) {
            if (fragment.getClass().getName().startsWith("co.ujet.android.")) {
                fragmentTransactionBeginTransaction.remove(fragment);
            }
        }
        if (supportFragmentManager.isDestroyed()) {
            return;
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        supportFragmentManager.beginTransaction().replace(R.id.fragment_container, baseFragment, str).addToBackStack((String) null).commitAllowingStateLoss();
    }
}
