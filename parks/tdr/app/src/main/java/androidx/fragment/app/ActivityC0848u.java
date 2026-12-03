package androidx.fragment.app;

import Ta.InterfaceC1313w;
import Ta.InterfaceC1316z;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.p005lifecycle.AbstractC0862h;
import androidx.p005lifecycle.C0868n;
import androidx.view.ComponentActivity;
import androidx.view.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentActivity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ActivityC0848u extends ComponentActivity implements androidx.core.app.a.f {
    boolean mCreated;
    boolean mResumed;
    final C0851x mFragments = C0851x.b(new a());
    final C0868n mFragmentLifecycleRegistry = new C0868n(this);
    boolean mStopped = true;

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: FragmentActivity.java */
    class a extends AbstractC0853z<ActivityC0848u> implements androidx.core.content.b, androidx.core.content.c, androidx.core.app.o, androidx.core.app.p, androidx.p005lifecycle.N, androidx.view.E, p011c.f, S1.c, L, InterfaceC1313w {
        public a() {
            super(ActivityC0848u.this);
        }

        @Override // androidx.fragment.app.L
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            ActivityC0848u.this.onAttachFragment(fragment);
        }

        @Override // Ta.InterfaceC1313w
        public void addMenuProvider(InterfaceC1316z interfaceC1316z) {
            ActivityC0848u.this.addMenuProvider(interfaceC1316z);
        }

        @Override // androidx.core.content.b
        public void addOnConfigurationChangedListener(p062m0.a<Configuration> aVar) {
            ActivityC0848u.this.addOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.o
        public void addOnMultiWindowModeChangedListener(p062m0.a<androidx.core.app.f> aVar) {
            ActivityC0848u.this.addOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.p
        public void addOnPictureInPictureModeChangedListener(p062m0.a<androidx.core.app.r> aVar) {
            ActivityC0848u.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.c
        public void addOnTrimMemoryListener(p062m0.a<Integer> aVar) {
            ActivityC0848u.this.addOnTrimMemoryListener(aVar);
        }

        @Override // androidx.fragment.app.AbstractC0853z, androidx.fragment.app.AbstractC0850w
        public View c(int i5) {
            return ActivityC0848u.this.findViewById(i5);
        }

        @Override // androidx.fragment.app.AbstractC0853z, androidx.fragment.app.AbstractC0850w
        public boolean d() {
            Window window = ActivityC0848u.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p011c.f
        public p011c.e getActivityResultRegistry() {
            return ActivityC0848u.this.getActivityResultRegistry();
        }

        @Override // androidx.p005lifecycle.InterfaceC0867m
        public AbstractC0862h getLifecycle() {
            return ActivityC0848u.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.view.E
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return ActivityC0848u.this.getOnBackPressedDispatcher();
        }

        @Override // S1.c
        public androidx.savedstate.a getSavedStateRegistry() {
            return ActivityC0848u.this.getSavedStateRegistry();
        }

        @Override // androidx.p005lifecycle.N
        public androidx.p005lifecycle.M getViewModelStore() {
            return ActivityC0848u.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC0853z
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            ActivityC0848u.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC0853z
        public LayoutInflater k() {
            return ActivityC0848u.this.getLayoutInflater().cloneInContext(ActivityC0848u.this);
        }

        @Override // androidx.fragment.app.AbstractC0853z
        public void m() {
            n();
        }

        public void n() {
            ActivityC0848u.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC0853z
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public ActivityC0848u j() {
            return ActivityC0848u.this;
        }

        @Override // Ta.InterfaceC1313w
        public void removeMenuProvider(InterfaceC1316z interfaceC1316z) {
            ActivityC0848u.this.removeMenuProvider(interfaceC1316z);
        }

        @Override // androidx.core.content.b
        public void removeOnConfigurationChangedListener(p062m0.a<Configuration> aVar) {
            ActivityC0848u.this.removeOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.o
        public void removeOnMultiWindowModeChangedListener(p062m0.a<androidx.core.app.f> aVar) {
            ActivityC0848u.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.p
        public void removeOnPictureInPictureModeChangedListener(p062m0.a<androidx.core.app.r> aVar) {
            ActivityC0848u.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.c
        public void removeOnTrimMemoryListener(p062m0.a<Integer> aVar) {
            ActivityC0848u.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public ActivityC0848u() {
        init();
    }

    public static /* synthetic */ Bundle c1(ActivityC0848u activityC0848u) {
        activityC0848u.markFragmentsCreated();
        activityC0848u.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_STOP);
        return new Bundle();
    }

    private void init() {
        getSavedStateRegistry().h("android:support:lifecycle", new androidx.savedstate.a.c() { // from class: androidx.fragment.app.q
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return ActivityC0848u.c1(this.f9600a);
            }
        });
        addOnConfigurationChangedListener(new p062m0.a() { // from class: androidx.fragment.app.r
            @Override // p062m0.a
            public final void accept(Object obj) {
                this.f9601a.mFragments.m();
            }
        });
        addOnNewIntentListener(new p062m0.a() { // from class: androidx.fragment.app.s
            @Override // p062m0.a
            public final void accept(Object obj) {
                this.f9602a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new p006b.b() { // from class: androidx.fragment.app.t
            @Override // p006b.b
            public final void a(Context context) {
                this.f9610a.mFragments.a(null);
            }
        });
    }

    private static boolean markState(FragmentManager fragmentManager, AbstractC0862h.b bVar) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.B0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                V v4 = fragment.mViewLifecycleOwner;
                if (v4 != null && v4.getLifecycle().getState().b(AbstractC0862h.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.getState().b(AbstractC0862h.b.STARTED)) {
                    fragment.mLifecycleRegistry.m(bVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().b0(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.l();
    }

    void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), AbstractC0862h.b.CREATED)) {
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i5, i6, intent);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_CREATE);
        this.mFragments.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_DESTROY);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_RESUME);
        this.mFragments.h();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_START);
        this.mFragments.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.h(AbstractC0862h.a.ON_STOP);
    }

    public void supportFinishAfterTransition() {
        androidx.core.app.a.l(this);
    }

    public void supportPostponeEnterTransition() {
        androidx.core.app.a.m(this);
    }

    public void supportStartPostponedEnterTransition() {
        androidx.core.app.a.t(this);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.core.app.a.f
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i5) {
    }
}
