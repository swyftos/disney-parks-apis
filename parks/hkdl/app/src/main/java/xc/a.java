package xc;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.o;
import apptentive.com.android.feedback.survey.viewmodel.MultiChoiceQuestionListItem;
import ed.k0;
import ed.t;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import zc.j;
import zc.k;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJC\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0010\u0010\b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0007\u0018\u00010\u00062\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lxc/a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "Ljava/lang/Class;", "Landroid/app/Activity;", "trackerActivityClass", "Landroid/content/BroadcastReceiver;", "broadcastReceiverClass", "Landroidx/core/app/o$e;", "a", "(Landroid/content/Intent;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/o$e;", "Landroid/content/Context;", "context", "Lcd/b;", "notificationData", "b", "(Landroid/content/Context;Lcd/b;Ljava/lang/Class;Ljava/lang/Class;)Landroidx/core/app/o$e;", "notificationbuilder_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {
    public static final a a = new a();

    /* JADX INFO: renamed from: xc.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class C0111a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yc.d.values().length];
            try {
                iArr[yc.d.BASIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yc.d.CAROUSEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yc.d.ZERO_BEZEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[yc.d.INPUT_BOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[yc.d.PRODUCT_CATALOG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[yc.d.PRODUCT_RATING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[yc.d.TIMER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[yc.d.MULTI_ICON.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[yc.d.UNKNOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    private a() {
    }

    @JvmStatic
    public static final o.e a(Intent intent, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws b, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            throw new b("Application context is null, cannot build a notification.");
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new b("Intent extras are null, cannot re-build the notification.");
        }
        return a.b(applicationContext, new cd.a(extras, intent.getAction()), trackerActivityClass, broadcastReceiverClass);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final o.e b(Context context, cd.b notificationData, Class<? extends Activity> trackerActivityClass, Class<? extends BroadcastReceiver> broadcastReceiverClass) throws NoWhenBranchMatchedException {
        switch (C0111a.a[yc.d.INSTANCE.a(notificationData.getString("adb_template_type")).ordinal()]) {
            case 1:
                return zc.c.a.a(context, new bd.c(notificationData), trackerActivityClass, broadcastReceiverClass);
            case 2:
                bd.d dVarB = bd.d.INSTANCE.b(notificationData);
                if (dVarB instanceof bd.b) {
                    return zc.b.a.a(context, (bd.b) dVarB, trackerActivityClass, broadcastReceiverClass);
                }
                if (dVarB instanceof bd.f) {
                    return zc.f.a.a(context, (bd.f) dVarB, trackerActivityClass, broadcastReceiverClass);
                }
                t.f("PushTemplates", "NotificationBuilder", "Unknown carousel push template type, creating a legacy style notification.", new Object[0]);
                return zc.e.a.a(context, new bd.c(notificationData), trackerActivityClass);
            case 3:
                return k.a.a(context, new bd.k(notificationData), trackerActivityClass);
            case MultiChoiceQuestionListItem.MASK_SELECTED_ITEMS /* 4 */:
                return zc.d.a.b(context, new bd.e(notificationData), trackerActivityClass, broadcastReceiverClass);
            case 5:
                return zc.h.a.a(context, new bd.h(notificationData), trackerActivityClass, broadcastReceiverClass);
            case 6:
                return zc.i.a.a(context, new bd.i(notificationData), trackerActivityClass, broadcastReceiverClass);
            case 7:
                return j.a.a(context, new bd.j(notificationData), trackerActivityClass, broadcastReceiverClass);
            case 8:
                return zc.g.a.a(context, new bd.g(notificationData), trackerActivityClass);
            case 9:
                return zc.e.a.a(context, new bd.c(notificationData), trackerActivityClass);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
