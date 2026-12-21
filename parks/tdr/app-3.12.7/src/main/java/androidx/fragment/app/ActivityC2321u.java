package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.p013lifecycle.AbstractC2335h;
import androidx.p013lifecycle.C2341n;
import androidx.view.ComponentActivity;
import androidx.view.OnBackPressedDispatcher;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p159m0.InterfaceC4527w;
import p159m0.InterfaceC4530z;

/* JADX INFO: renamed from: androidx.fragment.app.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentActivity.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class ActivityC2321u extends ComponentActivity implements androidx.core.app.a.f {
    boolean mCreated;
    boolean mResumed;
    final C2324x mFragments = C2324x.b(new a());
    final C2341n mFragmentLifecycleRegistry = new C2341n(this);
    boolean mStopped = true;

    /* JADX INFO: renamed from: androidx.fragment.app.u$a */
    /* JADX INFO: compiled from: FragmentActivity.java */
    class a extends AbstractC2326z<ActivityC2321u> implements androidx.core.content.b, androidx.core.content.c, androidx.core.app.o, androidx.core.app.p, androidx.p013lifecycle.N, androidx.view.E, p027c.f, R1.c, L, InterfaceC4527w {
        public a() {
            super(ActivityC2321u.this);
        }

        @Override // androidx.fragment.app.L
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            ActivityC2321u.this.onAttachFragment(fragment);
        }

        @Override // p159m0.InterfaceC4527w
        public void addMenuProvider(InterfaceC4530z interfaceC4530z) {
            ActivityC2321u.this.addMenuProvider(interfaceC4530z);
        }

        @Override // androidx.core.content.b
        public void addOnConfigurationChangedListener(p146l0.a<Configuration> aVar) {
            ActivityC2321u.this.addOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.o
        public void addOnMultiWindowModeChangedListener(p146l0.a<androidx.core.app.f> aVar) {
            ActivityC2321u.this.addOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.p
        public void addOnPictureInPictureModeChangedListener(p146l0.a<androidx.core.app.r> aVar) {
            ActivityC2321u.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.c
        public void addOnTrimMemoryListener(p146l0.a<Integer> aVar) {
            ActivityC2321u.this.addOnTrimMemoryListener(aVar);
        }

        @Override // androidx.fragment.app.AbstractC2326z, androidx.fragment.app.AbstractC2323w
        public View c(int i10) {
            return ActivityC2321u.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.AbstractC2326z, androidx.fragment.app.AbstractC2323w
        public boolean d() {
            Window window = ActivityC2321u.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // p027c.f
        public p027c.e getActivityResultRegistry() {
            return ActivityC2321u.this.getActivityResultRegistry();
        }

        @Override // androidx.p013lifecycle.InterfaceC2340m
        public AbstractC2335h getLifecycle() {
            return ActivityC2321u.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.view.E
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return ActivityC2321u.this.getOnBackPressedDispatcher();
        }

        @Override // R1.c
        public androidx.savedstate.a getSavedStateRegistry() {
            return ActivityC2321u.this.getSavedStateRegistry();
        }

        @Override // androidx.p013lifecycle.N
        public androidx.p013lifecycle.M getViewModelStore() {
            return ActivityC2321u.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC2326z
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            ActivityC2321u.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC2326z
        public LayoutInflater k() {
            return ActivityC2321u.this.getLayoutInflater().cloneInContext(ActivityC2321u.this);
        }

        @Override // androidx.fragment.app.AbstractC2326z
        public void m() {
            n();
        }

        public void n() {
            ActivityC2321u.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC2326z
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public ActivityC2321u j() {
            return ActivityC2321u.this;
        }

        @Override // p159m0.InterfaceC4527w
        public void removeMenuProvider(InterfaceC4530z interfaceC4530z) {
            ActivityC2321u.this.removeMenuProvider(interfaceC4530z);
        }

        @Override // androidx.core.content.b
        public void removeOnConfigurationChangedListener(p146l0.a<Configuration> aVar) {
            ActivityC2321u.this.removeOnConfigurationChangedListener(aVar);
        }

        @Override // androidx.core.app.o
        public void removeOnMultiWindowModeChangedListener(p146l0.a<androidx.core.app.f> aVar) {
            ActivityC2321u.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        @Override // androidx.core.app.p
        public void removeOnPictureInPictureModeChangedListener(p146l0.a<androidx.core.app.r> aVar) {
            ActivityC2321u.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // androidx.core.content.c
        public void removeOnTrimMemoryListener(p146l0.a<Integer> aVar) {
            ActivityC2321u.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public ActivityC2321u() {
        init();
    }

    public static /* synthetic */ Bundle c1(ActivityC2321u activityC2321u) {
        activityC2321u.markFragmentsCreated();
        activityC2321u.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_STOP);
        return new Bundle();
    }

    private void init() {
        getSavedStateRegistry().h("android:support:lifecycle", new androidx.savedstate.a.c() { // from class: androidx.fragment.app.q
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return ActivityC2321u.c1(this.f18952a);
            }
        });
        addOnConfigurationChangedListener(new p146l0.a() { // from class: androidx.fragment.app.r
            @Override // p146l0.a
            public final void accept(Object obj) {
                this.f18953a.mFragments.m();
            }
        });
        addOnNewIntentListener(new p146l0.a() { // from class: androidx.fragment.app.s
            @Override // p146l0.a
            public final void accept(Object obj) {
                this.f18954a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new p014b.b() { // from class: androidx.fragment.app.t
            @Override // p014b.b
            public final void a(Context context) {
                this.f18962a.mFragments.a(null);
            }
        });
    }

    private static boolean markState(FragmentManager fragmentManager, AbstractC2335h.b bVar) {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.B0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                V v10 = fragment.mViewLifecycleOwner;
                if (v10 != null && v10.getLifecycle().getState().b(AbstractC2335h.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.getState().b(AbstractC2335h.b.STARTED)) {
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
        while (markState(getSupportFragmentManager(), AbstractC2335h.b.CREATED)) {
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_CREATE);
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
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_DESTROY);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_RESUME);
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
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_START);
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
        this.mFragmentLifecycleRegistry.h(AbstractC2335h.a.ON_STOP);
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
    public final void validateRequestPermissionsRequestCode(int i10) {
    }
}
