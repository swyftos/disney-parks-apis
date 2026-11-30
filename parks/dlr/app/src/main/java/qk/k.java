package qk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.engine.FlutterEngine;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0004*\u0001K\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001c\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010#\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\u0013J!\u0010+\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010.J\u0017\u00101\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010.J\u001f\u00103\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00042\u0006\u00102\u001a\u00020)H\u0016¢\u0006\u0004\b3\u0010,J\u0017\u00104\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u0010.R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00106R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010;R*\u0010F\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00106R\u0016\u0010I\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010;R\u0016\u0010J\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010;R\u0014\u0010M\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010L¨\u0006N"}, d2 = {"Lqk/k;", "Lqk/j;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activityRef", "Lio/flutter/embedding/engine/FlutterEngine;", "engineRef", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/lang/ref/WeakReference;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "l", "(Landroidx/fragment/app/Fragment;)Z", "Lqk/g;", "event", "", "n", "(Lqk/g;)V", "i", "p", "()V", "k", "()Z", "hidden", "j", "(Landroidx/fragment/app/Fragment;Z)V", "o", "(Ljava/lang/ref/WeakReference;)V", "", "arguments", "Lqk/i;", "Lqk/h;", "sink", "a", "(Ljava/lang/Object;Lqk/i;)V", "onCancel", "(Ljava/lang/Object;)V", "m", "activity", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "b", "Ljava/lang/ref/WeakReference;", "c", "d", "Lqk/i;", "e", "Z", "isRegistered", "f", "hasDeliveredAppearToSink", "Lkotlin/Function0;", "g", "Lkotlin/jvm/functions/Function0;", "getShouldSyncAppearOnListen", "()Lkotlin/jvm/functions/Function0;", "setShouldSyncAppearOnListen", "(Lkotlin/jvm/functions/Function0;)V", "shouldSyncAppearOnListen", "h", "fragmentRef", "isFragmentMode", "isFragmentVisible", "qk/k$b", "Lqk/k$b;", "fragmentCallbacks", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nViewLifecycleStreamHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLifecycleStreamHandler.kt\ncom/disney/dpep_lifecycle/ViewLifecycleStreamHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,349:1\n1#2:350\n*E\n"})
public final class k extends j implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private WeakReference<Activity> activityRef;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private final WeakReference<FlutterEngine> engineRef;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private i<LifecycleEventData> sink;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isRegistered;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean hasDeliveredAppearToSink;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private Function0<Boolean> shouldSyncAppearOnListen;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private WeakReference<Fragment> fragmentRef;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isFragmentMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isFragmentVisible;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final b fragmentCallbacks = new b();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            try {
                iArr[g.VIEW_DID_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g.VIEW_DID_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ)\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0014¨\u0006\u001d"}, d2 = {"qk/k$b", "Landroidx/fragment/app/FragmentManager$m;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "onFragmentAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onFragmentCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "Landroid/view/View;", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "onFragmentStarted", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentResumed", "onFragmentPaused", "onFragmentStopped", "outState", "onFragmentSaveInstanceState", "onFragmentViewDestroyed", "onFragmentDestroyed", "onFragmentDetached", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b extends FragmentManager.m {
        b() {
        }

        public void onFragmentAttached(FragmentManager fm, Fragment fragment, Context context) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        }

        public void onFragmentCreated(FragmentManager fm, Fragment fragment, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }

        public void onFragmentDestroyed(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (k.this.l(fragment)) {
                WeakReference weakReference = k.this.fragmentRef;
                if (Intrinsics.areEqual(fragment, weakReference != null ? (Fragment) weakReference.get() : null)) {
                    k.this.fragmentRef = null;
                    k.this.isFragmentMode = false;
                }
            }
        }

        public void onFragmentDetached(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }

        public void onFragmentPaused(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            WeakReference weakReference = k.this.fragmentRef;
            if (Intrinsics.areEqual(fragment, weakReference != null ? (Fragment) weakReference.get() : null)) {
                fragment.getClass();
                k.this.n(g.VIEW_WILL_DISAPPEAR);
            }
        }

        public void onFragmentResumed(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (k.this.l(fragment)) {
                r activity = fragment.getActivity();
                WeakReference weakReference = k.this.activityRef;
                if (Intrinsics.areEqual(activity, weakReference != null ? (Activity) weakReference.get() : null)) {
                    k.this.fragmentRef = new WeakReference(fragment);
                    k.this.isFragmentMode = true;
                    k.this.isFragmentVisible = true;
                    k.this.n(g.VIEW_DID_APPEAR);
                }
            }
        }

        public void onFragmentSaveInstanceState(FragmentManager fm, Fragment fragment, Bundle outState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        public void onFragmentStarted(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (k.this.l(fragment)) {
                r activity = fragment.getActivity();
                WeakReference weakReference = k.this.activityRef;
                if (Intrinsics.areEqual(activity, weakReference != null ? (Activity) weakReference.get() : null)) {
                    WeakReference weakReference2 = k.this.fragmentRef;
                    if (!Intrinsics.areEqual(fragment, weakReference2 != null ? (Fragment) weakReference2.get() : null)) {
                        k.this.fragmentRef = new WeakReference(fragment);
                        k.this.isFragmentMode = true;
                    }
                    k.this.isFragmentVisible = true;
                    k.this.n(g.VIEW_WILL_APPEAR);
                }
            }
        }

        public void onFragmentStopped(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            WeakReference weakReference = k.this.fragmentRef;
            if (Intrinsics.areEqual(fragment, weakReference != null ? (Fragment) weakReference.get() : null)) {
                fragment.getClass();
                k.this.n(g.VIEW_DID_DISAPPEAR);
            }
        }

        public void onFragmentViewCreated(FragmentManager fm, Fragment fragment, View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
        }

        public void onFragmentViewDestroyed(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
        }
    }

    public k(@Nullable WeakReference<Activity> weakReference, @Nullable WeakReference<FlutterEngine> weakReference2) {
        this.activityRef = weakReference;
        this.engineRef = weakReference2;
    }

    private final void i(g event) {
        i<LifecycleEventData> iVar = this.sink;
        LifecycleEventData lifecycleEventData = new LifecycleEventData(event, System.currentTimeMillis());
        int i = a.a[event.ordinal()];
        if (i == 1) {
            if (iVar == null || this.hasDeliveredAppearToSink) {
                return;
            }
            iVar.a(lifecycleEventData);
            this.hasDeliveredAppearToSink = true;
            return;
        }
        if (i != 2) {
            if (iVar != null) {
                iVar.a(lifecycleEventData);
            }
        } else {
            this.hasDeliveredAppearToSink = false;
            if (iVar != null) {
                iVar.a(lifecycleEventData);
            }
        }
    }

    private final boolean k() {
        Activity activity;
        Function0<Boolean> function0 = this.shouldSyncAppearOnListen;
        if (function0 != null) {
            return ((Boolean) function0.invoke()).booleanValue();
        }
        WeakReference<Activity> weakReference = this.activityRef;
        if (weakReference == null || (activity = weakReference.get()) == null || activity.isFinishing()) {
            return false;
        }
        if (this.isFragmentMode) {
            return this.isFragmentVisible;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l(Fragment fragment) {
        if (!(fragment instanceof FlutterFragment)) {
            return false;
        }
        WeakReference<FlutterEngine> weakReference = this.engineRef;
        FlutterEngine flutterEngine = weakReference != null ? weakReference.get() : null;
        FlutterEngine flutterEngine2 = ((FlutterFragment) fragment).getFlutterEngine();
        return flutterEngine == null || flutterEngine2 == null || flutterEngine == flutterEngine2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(g event) {
        i(event);
    }

    private final void p() {
        if (this.sink == null || this.hasDeliveredAppearToSink || !k()) {
            return;
        }
        i(g.VIEW_DID_APPEAR);
    }

    @Override // qk.c
    public void a(@Nullable Object arguments, @NotNull i<LifecycleEventData> sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.sink = sink;
        WeakReference<Activity> weakReference = this.activityRef;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity != null && !this.isRegistered) {
            Application application = activity.getApplication();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
            if (activity instanceof r) {
                ((r) activity).getSupportFragmentManager().t1(this.fragmentCallbacks, true);
            }
            this.isRegistered = true;
        }
        p();
    }

    public final void j(@NotNull Fragment fragment, boolean hidden) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (l(fragment)) {
            if (hidden) {
                this.isFragmentVisible = false;
                fragment.getClass();
                n(g.VIEW_WILL_DISAPPEAR);
                n(g.VIEW_DID_DISAPPEAR);
                return;
            }
            this.fragmentRef = new WeakReference<>(fragment);
            this.isFragmentMode = true;
            this.isFragmentVisible = true;
            fragment.getClass();
            n(g.VIEW_WILL_APPEAR);
            n(g.VIEW_DID_APPEAR);
        }
    }

    public final void m(@NotNull g event) {
        Intrinsics.checkNotNullParameter(event, "event");
        i(event);
    }

    public final void o(@NotNull WeakReference<Activity> activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.activityRef = activityRef;
        r rVar = (Activity) activityRef.get();
        if (this.sink != null && rVar != null && !this.isRegistered) {
            Application application = rVar.getApplication();
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this);
            }
            if (rVar instanceof r) {
                rVar.getSupportFragmentManager().t1(this.fragmentCallbacks, true);
            }
            this.isRegistered = true;
        }
        p();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.activityRef;
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            onCancel(null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.activityRef;
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            if (!this.isFragmentMode) {
                m(g.VIEW_WILL_DISAPPEAR);
            }
            m(g.APP_DID_ENTER_BACKGROUND);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.activityRef;
        if (Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null)) {
            if (!this.isFragmentMode) {
                m(g.VIEW_DID_APPEAR);
            }
            m(g.APP_WILL_ENTER_FOREGROUND);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.activityRef;
        if (!Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null) || this.isFragmentMode) {
            return;
        }
        m(g.VIEW_WILL_APPEAR);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.activityRef;
        if (!Intrinsics.areEqual(activity, weakReference != null ? weakReference.get() : null) || this.isFragmentMode) {
            return;
        }
        m(g.VIEW_DID_DISAPPEAR);
    }

    @Override // qk.c
    public void onCancel(@Nullable Object arguments) {
        FragmentManager supportFragmentManager;
        Activity activity;
        Application application;
        this.sink = null;
        if (this.isRegistered) {
            WeakReference<Activity> weakReference = this.activityRef;
            if (weakReference != null && (activity = weakReference.get()) != null && (application = activity.getApplication()) != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
            WeakReference<Activity> weakReference2 = this.activityRef;
            Activity activity2 = weakReference2 != null ? weakReference2.get() : null;
            r rVar = activity2 instanceof r ? (r) activity2 : null;
            if (rVar != null && (supportFragmentManager = rVar.getSupportFragmentManager()) != null) {
                supportFragmentManager.R1(this.fragmentCallbacks);
            }
            this.isRegistered = false;
        }
        this.fragmentRef = null;
        this.isFragmentMode = false;
    }
}
