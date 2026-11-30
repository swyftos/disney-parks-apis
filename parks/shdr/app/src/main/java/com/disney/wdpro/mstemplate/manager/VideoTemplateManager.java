package com.disney.wdpro.mstemplate.manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010J\u0006\u0010\u0011\u001a\u00020\nJ\u001e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0012\u0010\u0011\u001a\u00020\n2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0010J\u0006\u0010\u0019\u001a\u00020\nJ\u0014\u0010\u001a\u001a\u00020\n2\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010J\u0006\u0010\u001b\u001a\u00020\bJ.\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0012\u0010\u0018\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J0\u0010\u001c\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J4\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010 \u001a\u00020\bJ<\u0010\u001f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\bJ\u000e\u0010'\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\"\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/disney/wdpro/mstemplate/manager/VideoTemplateManager;", "", "<init>", "()V", "activityList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Landroid/app/Activity;", "activityState", "", "addActivity", "", ActionFloatingViewItem.a, "currentActivity", "isTopActivity", "", "c", "Ljava/lang/Class;", "finishActivity", "finishActivityByCallBack", "intent", "Landroid/content/Intent;", "bundle", "Landroid/os/Bundle;", "removeActivity", "cls", "finishAllActivity", "backToActivity", "activietySizes", "jumpActivity", "context", "Landroid/content/Context;", "jumpActivityForResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, "isClearTop", "activitySize", "getActivitySize", "()I", "isBackground", "()Z", "setActivityState", "clear", "msTemplate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoTemplateManager {
    public static final VideoTemplateManager INSTANCE = new VideoTemplateManager();
    private static final CopyOnWriteArrayList<Activity> activityList = new CopyOnWriteArrayList<>();
    private static int activityState;

    private VideoTemplateManager() {
    }

    public static /* synthetic */ void jumpActivity$default(VideoTemplateManager videoTemplateManager, Activity activity, Class cls, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        videoTemplateManager.jumpActivity(activity, (Class<? extends Activity>) cls, bundle);
    }

    public final int activietySizes() {
        return activityList.size();
    }

    public final void addActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityList.add(activity);
    }

    public final void backToActivity(Class<?> cls) {
        if (cls == null) {
            finishActivity();
            return;
        }
        for (Activity activity : CollectionsKt.reversed(CollectionsKt.toList(activityList))) {
            if (!Intrinsics.areEqual(activity.getClass().getCanonicalName(), cls.getCanonicalName())) {
                activityList.remove(activity);
                activity.finish();
            }
        }
    }

    public final void clear() {
        activityList.clear();
    }

    public final Activity currentActivity() {
        return (Activity) CollectionsKt.lastOrNull((List) activityList);
    }

    public final void finishActivity() {
        Activity activity = (Activity) CollectionsKt.lastOrNull((List) activityList);
        if (activity == null) {
            return;
        }
        finishActivity(activity);
    }

    public final void finishActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityList.remove(activity);
        if (activity.isFinishing()) {
            return;
        }
        activity.finish();
    }

    public final void finishActivity(Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        for (Activity activity : CollectionsKt.toList(activityList)) {
            if (Intrinsics.areEqual(activity.getClass(), cls)) {
                Intrinsics.checkNotNull(activity);
                finishActivity(activity);
            }
        }
    }

    public final void finishActivityByCallBack(Intent intent, Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        intent.putExtras(bundle);
        activity.setResult(-1, intent);
        finishActivity(activity);
    }

    public final void finishAllActivity() {
        Iterator it = CollectionsKt.toList(activityList).iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
        activityList.clear();
    }

    public final int getActivitySize() {
        return activityList.size();
    }

    public final boolean isBackground() {
        return activityState == 0;
    }

    public final boolean isTopActivity(Class<?> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Activity activityCurrentActivity = currentActivity();
        return Intrinsics.areEqual(activityCurrentActivity != null ? activityCurrentActivity.getClass() : null, c);
    }

    public final void jumpActivity(Activity activity, Class<? extends Activity> cls) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        jumpActivity$default(this, activity, cls, null, 4, null);
    }

    public final void jumpActivity(Activity activity, Class<? extends Activity> cls, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, cls);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        activity.startActivity(intent);
    }

    public final void jumpActivity(Context context, Class<? extends Activity> cls, Bundle bundle) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, cls);
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
    }

    public final void jumpActivityForResult(Activity activity, Class<? extends Activity> cls, Bundle bundle, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        jumpActivityForResult(activity, cls, bundle, false, requestCode);
    }

    public final void jumpActivityForResult(Activity activity, Class<? extends Activity> cls, Bundle bundle, boolean isClearTop, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, cls);
        if (isClearTop) {
            intent.setFlags(67108864);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        activity.startActivityForResult(intent, requestCode);
    }

    public final void removeActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activityList.remove(activity);
    }

    public final void setActivityState(int activityState2) {
        activityState = activityState2;
    }
}
