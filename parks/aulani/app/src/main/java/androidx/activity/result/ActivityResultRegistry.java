package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 72\u00020\u0001:\u0003678B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J#\u0010\u0015\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u0002H\u0017H\u0007¢\u0006\u0002\u0010\u001aJ\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0007J8\u0010\u001e\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u0002H\u0017\u0018\u00010\u0006H\u0002J\b\u0010 \u001a\u00020\nH\u0002JG\u0010!\u001a\u00020\u0012\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0018\u001a\u00020\n2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\u0006\u0010%\u001a\u0002H\"2\b\u0010&\u001a\u0004\u0018\u00010'H'¢\u0006\u0002\u0010(J\u0010\u0010)\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u000fJB\u0010-\u001a\b\u0012\u0004\u0012\u0002H\"0.\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H\u001700JJ\u0010-\u001a\b\u0012\u0004\u0012\u0002H\"0.\"\u0004\b\u0000\u0010\"\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u00101\u001a\u0002022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u0002H\"\u0012\u0004\u0012\u0002H\u00170$2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H\u001700J\u0010\u00103\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0002J\u0015\u00104\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0005H\u0001¢\u0006\u0002\b5R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry;", "", "()V", "keyToCallback", "", "", "Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "keyToLifecycleContainers", "Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "keyToRc", "", "launchedKeys", "", "parsedPendingResults", "pendingResults", "Landroid/os/Bundle;", "rcToKey", "bindRcKey", "", "rc", "key", "dispatchResult", "", "O", "requestCode", "result", "(ILjava/lang/Object;)Z", "resultCode", "data", "Landroid/content/Intent;", "doDispatch", "callbackAndContract", "generateRandomNumber", "onLaunch", "I", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "input", "options", "Landroidx/core/app/ActivityOptionsCompat;", "(ILandroidx/activity/result/contract/ActivityResultContract;Ljava/lang/Object;Landroidx/core/app/ActivityOptionsCompat;)V", "onRestoreInstanceState", "savedInstanceState", "onSaveInstanceState", "outState", "register", "Landroidx/activity/result/ActivityResultLauncher;", "callback", "Landroidx/activity/result/ActivityResultCallback;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "registerKey", "unregister", "unregister$activity_release", "CallbackAndContract", "Companion", "LifecycleContainer", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ActivityResultRegistry {
    private static final Companion Companion = null;
    private static final int INITIAL_REQUEST_CODE_VALUE = 65536;
    private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    private static final String LOG_TAG = "ActivityResultRegistry";
    private final transient Map<String, CallbackAndContract<?>> keyToCallback;
    private final Map<String, LifecycleContainer> keyToLifecycleContainers;
    private final Map<String, Integer> keyToRc;
    private final List<String> launchedKeys;
    private final Map<String, Object> parsedPendingResults;
    private final Bundle pendingResults;
    private final Map<Integer, String> rcToKey;

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B%\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$CallbackAndContract;", "O", "", "callback", "Landroidx/activity/result/ActivityResultCallback;", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "(Landroidx/activity/result/ActivityResultCallback;Landroidx/activity/result/contract/ActivityResultContract;)V", "getCallback", "()Landroidx/activity/result/ActivityResultCallback;", "getContract", "()Landroidx/activity/result/contract/ActivityResultContract;", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class CallbackAndContract<O> {
        private final ActivityResultCallback<O> callback;
        private final ActivityResultContract<?, O> contract;

        public CallbackAndContract(ActivityResultCallback<O> r2, ActivityResultContract<?, O> r3) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            Intrinsics.checkNotNullParameter(r3, "contract");
            this.callback = r2;
            this.contract = r3;
        }

        public final ActivityResultCallback<O> getCallback() {
            return this.callback;
        }

        public final ActivityResultContract<?, O> getContract() {
            return this.contract;
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$Companion;", "", "()V", "INITIAL_REQUEST_CODE_VALUE", "", ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, "", "KEY_COMPONENT_ACTIVITY_PENDING_RESULTS", ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, ActivityResultRegistry.KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, "LOG_TAG", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/activity/result/ActivityResultRegistry$LifecycleContainer;", "", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;)V", "getLifecycle", "()Landroidx/lifecycle/Lifecycle;", "observers", "", "Landroidx/lifecycle/LifecycleEventObserver;", "addObserver", "", "observer", "clearObservers", "activity_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class LifecycleContainer {
        private final Lifecycle lifecycle;
        private final List<LifecycleEventObserver> observers;

        public LifecycleContainer(Lifecycle r2) {
            Intrinsics.checkNotNullParameter(r2, "lifecycle");
            this.lifecycle = r2;
            this.observers = new ArrayList();
        }

        public final Lifecycle getLifecycle() {
            return this.lifecycle;
        }

        public final void addObserver(LifecycleEventObserver r3) {
            Intrinsics.checkNotNullParameter(r3, "observer");
            this.lifecycle.addObserver((LifecycleObserver) r3);
            this.observers.add(r3);
        }

        public final void clearObservers() {
            Iterator<T> r0 = this.observers.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            LifecycleObserver r1 = (LifecycleEventObserver) r0.next();
            this.lifecycle.removeObserver(r1);
            goto L4
        L6:
            this.observers.clear();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$TWvtyPFk-iHdx0R-btWVLevVLT0, reason: not valid java name */
    public static /* synthetic */ void m47$r8$lambda$TWvtyPFkiHdx0RbtWVLevVLT0(ActivityResultRegistry r0, String r1, ActivityResultCallback r2, ActivityResultContract r3, LifecycleOwner r4, Lifecycle.Event r5) {
        register$lambda$1(r0, r1, r2, r3, r4, r5);
    }

    static {
        Companion = new Companion(null);
    }

    public abstract <I, O> void onLaunch(int r1, ActivityResultContract<I, O> r2, I r3, ActivityOptionsCompat r4);

    public ActivityResultRegistry() {
        this.rcToKey = new LinkedHashMap();
        this.keyToRc = new LinkedHashMap();
        this.keyToLifecycleContainers = new LinkedHashMap();
        this.launchedKeys = new ArrayList();
        this.keyToCallback = new LinkedHashMap();
        this.parsedPendingResults = new LinkedHashMap();
        this.pendingResults = new Bundle();
    }

    public static final /* synthetic */ Map access$getKeyToRc$p(ActivityResultRegistry r0) {
        return r0.keyToRc;
    }

    public static final /* synthetic */ List access$getLaunchedKeys$p(ActivityResultRegistry r0) {
        return r0.launchedKeys;
    }

    public final <I, O> ActivityResultLauncher<I> register(final String r4, LifecycleOwner r5, final ActivityResultContract<I, O> r6, final ActivityResultCallback<O> r7) {
        Intrinsics.checkNotNullParameter(r4, "key");
        Intrinsics.checkNotNullParameter(r5, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(r6, "contract");
        Intrinsics.checkNotNullParameter(r7, "callback");
        Lifecycle r0 = r5.getLifecycle();
        if (r0.getCurrentState().isAtLeast(Lifecycle.State.STARTED) == true) goto L10;
        registerKey(r4);
        LifecycleContainer r8 = this.keyToLifecycleContainers.get(r4);
        if (r8 != null) goto L7;
        r8 = new LifecycleContainer(r0);
    L7:
        r8.addObserver(new ActivityResultRegistry$$ExternalSyntheticLambda0(this, r4, r7, r6));
        this.keyToLifecycleContainers.put(r4, r8);
        return new AnonymousClass2(this, r4, r6);
    L10:
        throw new IllegalStateException(("LifecycleOwner " + r5 + " is attempting to register while current state is " + r0.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    private static final void register$lambda$1(ActivityResultRegistry r1, String r2, ActivityResultCallback r3, ActivityResultContract r4, LifecycleOwner r5, Lifecycle.Event r6) {
        Intrinsics.checkNotNullParameter(r5, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(r6, "event");
        if (Lifecycle.Event.ON_START != r6) goto L12;
        r1.keyToCallback.put(r2, new CallbackAndContract(r3, r4));
        if (r1.parsedPendingResults.containsKey(r2) == false) goto L7;
        Object r7 = r1.parsedPendingResults.get(r2);
        r1.parsedPendingResults.remove(r2);
        r3.onActivityResult(r7);
    L7:
        ActivityResult r8 = (ActivityResult) BundleCompat.getParcelable(r1.pendingResults, r2, ActivityResult.class);
        if (r8 == null) goto L19;
        r1.pendingResults.remove(r2);
        r3.onActivityResult(r4.parseResult(r8.getResultCode(), r8.getData()));
        return;
    L19:
        return;
    L12:
        if (Lifecycle.Event.ON_STOP != r6) goto L16;
        r1.keyToCallback.remove(r2);
        return;
    L16:
        if (Lifecycle.Event.ON_DESTROY != r6) goto L20;
        r1.unregister$activity_release(r2);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> ActivityResultLauncher<I> register(final String r3, final ActivityResultContract<I, O> r4, ActivityResultCallback<O> r5) {
        Intrinsics.checkNotNullParameter(r3, "key");
        Intrinsics.checkNotNullParameter(r4, "contract");
        Intrinsics.checkNotNullParameter(r5, "callback");
        registerKey(r3);
        this.keyToCallback.put(r3, new CallbackAndContract(r5, r4));
        if (this.parsedPendingResults.containsKey(r3) == false) goto L5;
        Object r0 = this.parsedPendingResults.get(r3);
        this.parsedPendingResults.remove(r3);
        r5.onActivityResult(r0);
    L5:
        ActivityResult r1 = (ActivityResult) BundleCompat.getParcelable(this.pendingResults, r3, ActivityResult.class);
        if (r1 == null) goto L9;
        this.pendingResults.remove(r3);
        r5.onActivityResult(r4.parseResult(r1.getResultCode(), r1.getData()));
    L9:
        return new AnonymousClass3(this, r3, r4);
    }

    public final void unregister$activity_release(String r6) {
        Intrinsics.checkNotNullParameter(r6, "key");
        if (this.launchedKeys.contains(r6) == true) goto L7;
        Integer r0 = this.keyToRc.remove(r6);
        if (r0 == null) goto L7;
        this.rcToKey.remove(r0);
    L7:
        this.keyToCallback.remove(r6);
        if (this.parsedPendingResults.containsKey(r6) == false) goto L11;
        Log.w(LOG_TAG, "Dropping pending result for request " + r6 + ": " + this.parsedPendingResults.get(r6));
        this.parsedPendingResults.remove(r6);
    L11:
        if (this.pendingResults.containsKey(r6) == false) goto L13;
        Log.w(LOG_TAG, "Dropping pending result for request " + r6 + ": " + ((ActivityResult) BundleCompat.getParcelable(this.pendingResults, r6, ActivityResult.class)));
        this.pendingResults.remove(r6);
    L13:
        LifecycleContainer r1 = this.keyToLifecycleContainers.get(r6);
        if (r1 == null) goto L17;
        r1.clearObservers();
        this.keyToLifecycleContainers.remove(r6);
        return;
    }

    public final void onSaveInstanceState(Bundle r3) {
        Intrinsics.checkNotNullParameter(r3, "outState");
        r3.putIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, new ArrayList(this.keyToRc.values()));
        r3.putStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, new ArrayList(this.keyToRc.keySet()));
        r3.putStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, new ArrayList(this.launchedKeys));
        r3.putBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS, new Bundle(this.pendingResults));
    }

    public final void onRestoreInstanceState(Bundle r7) {
        if (r7 == null) goto L27;
        ArrayList<Integer> r0 = r7.getIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS);
        ArrayList<String> r1 = r7.getStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS);
        if (r1 == null) goto L22;
        if (r0 == null) goto L28;
        ArrayList<String> r2 = r7.getStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS);
        if (r2 == null) goto L11;
        this.launchedKeys.addAll(r2);
    L11:
        Bundle r8 = r7.getBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS);
        if (r8 == null) goto L14;
        this.pendingResults.putAll(r8);
    L14:
        int r9 = r1.size();
        int r3 = 0;
    L15:
        if (r3 >= r9) goto L29;
        String r4 = r1.get(r3);
        if (this.keyToRc.containsKey(r4) == false) goto L21;
        Integer r5 = this.keyToRc.remove(r4);
        if (this.pendingResults.containsKey(r4) == true) goto L21;
        TypeIntrinsics.asMutableMap(this.rcToKey).remove(r5);
    L21:
        Integer r6 = r0.get(r3);
        Intrinsics.checkNotNullExpressionValue(r6, "rcs[i]");
        int r10 = r6.intValue();
        String r11 = r1.get(r3);
        Intrinsics.checkNotNullExpressionValue(r11, "keys[i]");
        bindRcKey(r10, r11);
        r3 = r3 + 1;
        goto L15
    L29:
        return;
    L28:
        return;
    L22:
        return;
    }

    public final boolean dispatchResult(int r2, int r3, Intent r4) {
        String r5 = this.rcToKey.get(Integer.valueOf(r2));
        if (r5 != null) goto L6;
        return false;
    L6:
        doDispatch(r5, r3, r4, this.keyToCallback.get(r5));
        return true;
    }

    public final <O> boolean dispatchResult(int r3, O r4) {
        String r5 = this.rcToKey.get(Integer.valueOf(r3));
        if (r5 != null) goto L6;
        return false;
    L6:
        CallbackAndContract<?> r0 = this.keyToCallback.get(r5);
        if (r0 == null) goto L9;
        ActivityResultCallback<?> r1 = r0.getCallback();
    L10:
        if (r1 != null) goto L12;
        this.pendingResults.remove(r5);
        this.parsedPendingResults.put(r5, r4);
        return true;
    L12:
        ActivityResultCallback<?> r2 = r0.getCallback();
        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (this.launchedKeys.remove(r5) == false) goto L18;
        r2.onActivityResult(r4);
        return true;
    L18:
        return true;
    L9:
        r1 = null;
        goto L10
    }

    private final <O> void doDispatch(String r2, int r3, Intent r4, CallbackAndContract<O> r5) {
        if (r5 == null) goto L4;
        ActivityResultCallback<O> r0 = r5.getCallback();
    L5:
        if (r0 != null) goto L7;
    L10:
        this.parsedPendingResults.remove(r2);
        this.pendingResults.putParcelable(r2, new ActivityResult(r3, r4));
        return;
    L7:
        if (this.launchedKeys.contains(r2) == false) goto L10;
        r5.getCallback().onActivityResult(r5.getContract().parseResult(r3, r4));
        this.launchedKeys.remove(r2);
        return;
    L4:
        r0 = null;
        goto L5
    }

    private final void registerKey(String r2) {
        if (this.keyToRc.get(r2) == null) goto L5;
        return;
    L5:
        bindRcKey(generateRandomNumber(), r2);
    }

    private final int generateRandomNumber() {
        Iterator r0 = SequencesKt.generateSequence(AnonymousClass1.INSTANCE).iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Number r1 = (Number) r0.next();
        int r2 = r1.intValue();
        if (this.rcToKey.containsKey(Integer.valueOf(r2)) == true) goto L4;
        return r1.intValue();
    L10:
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    private final void bindRcKey(int r3, String r4) {
        Integer r0 = Integer.valueOf(r3);
        this.rcToKey.put(r0, r4);
        Integer r5 = Integer.valueOf(r3);
        this.keyToRc.put(r4, r5);
    }
}
