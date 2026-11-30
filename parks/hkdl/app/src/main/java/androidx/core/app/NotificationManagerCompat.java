package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class NotificationManagerCompat {
    public static final String ACTION_BIND_SIDE_CHANNEL = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";
    private static final String CHECK_OP_NO_THROW = "checkOpNoThrow";
    public static final String EXTRA_USE_SIDE_CHANNEL = "android.support.useSideChannel";
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MAX = 5;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;
    public static final int INTERRUPTION_FILTER_ALARMS = 4;
    public static final int INTERRUPTION_FILTER_ALL = 1;
    public static final int INTERRUPTION_FILTER_NONE = 3;
    public static final int INTERRUPTION_FILTER_PRIORITY = 2;
    public static final int INTERRUPTION_FILTER_UNKNOWN = 0;
    private static final String OP_POST_NOTIFICATION = "OP_POST_NOTIFICATION";
    private static final String SETTING_ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final int SIDE_CHANNEL_RETRY_BASE_INTERVAL_MS = 1000;
    private static final int SIDE_CHANNEL_RETRY_MAX_COUNT = 6;
    private static final String TAG = "NotifManCompat";
    private static String sEnabledNotificationListeners;
    private static k sSideChannelManager;
    private final Context mContext;
    private final NotificationManager mNotificationManager;
    private static final Object sEnabledNotificationListenersLock = new Object();
    private static Set<String> sEnabledNotificationListenerPackages = new HashSet();
    private static final Object sLock = new Object();

    static class a {
        static List<StatusBarNotification> a(NotificationManager notificationManager) {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
        }
    }

    static class b {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    static class c {
        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static NotificationChannel h(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static List<NotificationChannelGroup> i(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        static List<NotificationChannel> j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    static class d {
        static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    static class e {
        static NotificationChannel a(NotificationManager notificationManager, String str, String str2) {
            return notificationManager.getNotificationChannel(str, str2);
        }

        static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }
    }

    static class f {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.canUseFullScreenIntent();
        }
    }

    static class g {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.canPostPromotedNotifications();
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f7203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Notification f7205c;
    }

    private static class i implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f7206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f7208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f7209d;

        i(String str, int i6, String str2, Notification notification) {
            this.f7206a = str;
            this.f7207b = i6;
            this.f7208c = str2;
            this.f7209d = notification;
        }

        @Override // androidx.core.app.NotificationManagerCompat.l
        public void a(c.a aVar) throws RemoteException {
            aVar.B(this.f7206a, this.f7207b, this.f7208c, this.f7209d);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.f7206a + ", id:" + this.f7207b + ", tag:" + this.f7208c + "]";
        }
    }

    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f7210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f7211b;

        j(ComponentName componentName, IBinder iBinder) {
            this.f7210a = componentName;
            this.f7211b = iBinder;
        }
    }

    private static class k implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f7213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f7214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<ComponentName, a> f7215d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set<String> f7216e = new HashSet();

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f7217a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            c.a f7219c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f7218b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque<l> f7220d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f7221e = 0;

            a(ComponentName componentName) {
                this.f7217a = componentName;
            }
        }

        k(Context context) {
            this.f7212a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f7213b = handlerThread;
            handlerThread.start();
            this.f7214c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f7218b) {
                return true;
            }
            boolean zBindService = this.f7212a.bindService(new Intent(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL).setComponent(aVar.f7217a), this, 33);
            aVar.f7218b = zBindService;
            if (zBindService) {
                aVar.f7221e = 0;
            } else {
                Objects.toString(aVar.f7217a);
                this.f7212a.unbindService(this);
            }
            return aVar.f7218b;
        }

        private void b(a aVar) {
            if (aVar.f7218b) {
                this.f7212a.unbindService(this);
                aVar.f7218b = false;
            }
            aVar.f7219c = null;
        }

        private void c(l lVar) {
            j();
            for (a aVar : this.f7215d.values()) {
                aVar.f7220d.add(lVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f7215d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f7215d.get(componentName);
            if (aVar != null) {
                aVar.f7219c = c.a.AbstractBinderC0144a.Y(iBinder);
                aVar.f7221e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f7215d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                Objects.toString(aVar.f7217a);
                aVar.f7220d.size();
            }
            if (aVar.f7220d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f7219c == null) {
                i(aVar);
                return;
            }
            while (true) {
                l lVarPeek = aVar.f7220d.peek();
                if (lVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                        lVarPeek.toString();
                    }
                    lVarPeek.a(aVar.f7219c);
                    aVar.f7220d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                        Objects.toString(aVar.f7217a);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(aVar.f7217a);
                }
            }
            if (aVar.f7220d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f7214c.hasMessages(3, aVar.f7217a)) {
                return;
            }
            int i6 = aVar.f7221e;
            int i7 = i6 + 1;
            aVar.f7221e = i7;
            if (i7 <= 6) {
                this.f7214c.sendMessageDelayed(this.f7214c.obtainMessage(3, aVar.f7217a), (1 << i6) * 1000);
            } else {
                aVar.f7220d.size();
                Objects.toString(aVar.f7217a);
                aVar.f7220d.clear();
            }
        }

        private void j() {
            Set<String> enabledListenerPackages = NotificationManagerCompat.getEnabledListenerPackages(this.f7212a);
            if (enabledListenerPackages.equals(this.f7216e)) {
                return;
            }
            this.f7216e = enabledListenerPackages;
            List<ResolveInfo> listQueryIntentServices = this.f7212a.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName.toString();
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f7215d.containsKey(componentName2)) {
                    if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                        Objects.toString(componentName2);
                    }
                    this.f7215d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f7215d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                        Objects.toString(next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(l lVar) {
            this.f7214c.obtainMessage(0, lVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 0) {
                c((l) message.obj);
                return true;
            }
            if (i6 == 1) {
                j jVar = (j) message.obj;
                e(jVar.f7210a, jVar.f7211b);
                return true;
            }
            if (i6 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i6 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                Objects.toString(componentName);
            }
            this.f7214c.obtainMessage(1, new j(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable(NotificationManagerCompat.TAG, 3)) {
                Objects.toString(componentName);
            }
            this.f7214c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    private interface l {
        void a(c.a aVar) throws RemoteException;
    }

    private NotificationManagerCompat(Context context) {
        this.mContext = context;
        this.mNotificationManager = (NotificationManager) context.getSystemService("notification");
    }

    public static NotificationManagerCompat from(Context context) {
        return new NotificationManagerCompat(context);
    }

    public static Set<String> getEnabledListenerPackages(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), SETTING_ENABLED_NOTIFICATION_LISTENERS);
        synchronized (sEnabledNotificationListenersLock) {
            if (string != null) {
                try {
                    if (!string.equals(sEnabledNotificationListeners)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        sEnabledNotificationListenerPackages = hashSet;
                        sEnabledNotificationListeners = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = sEnabledNotificationListenerPackages;
        }
        return set;
    }

    private void pushSideChannelQueue(l lVar) {
        synchronized (sLock) {
            try {
                if (sSideChannelManager == null) {
                    sSideChannelManager = new k(this.mContext.getApplicationContext());
                }
                sSideChannelManager.h(lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean useSideChannelForNotification(Notification notification) {
        Bundle bundleA = o.a(notification);
        return bundleA != null && bundleA.getBoolean(EXTRA_USE_SIDE_CHANNEL);
    }

    public boolean areNotificationsEnabled() {
        return b.a(this.mNotificationManager);
    }

    public boolean canPostPromotedNotifications() {
        if (Build.VERSION.SDK_INT >= 36) {
            return g.a(this.mNotificationManager);
        }
        return false;
    }

    public boolean canUseFullScreenIntent() {
        if (Build.VERSION.SDK_INT < 34) {
            return this.mContext.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0;
        }
        return f.a(this.mNotificationManager);
    }

    public void cancel(int i6) {
        cancel(null, i6);
    }

    public void cancelAll() {
        this.mNotificationManager.cancelAll();
    }

    public void createNotificationChannel(NotificationChannel notificationChannel) {
        c.a(this.mNotificationManager, notificationChannel);
    }

    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup) {
        c.b(this.mNotificationManager, notificationChannelGroup);
    }

    public void createNotificationChannelGroups(List<NotificationChannelGroup> list) {
        c.c(this.mNotificationManager, list);
    }

    public void createNotificationChannelGroupsCompat(List<n> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<n> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        c.c(this.mNotificationManager, arrayList);
    }

    public void createNotificationChannels(List<NotificationChannel> list) {
        c.d(this.mNotificationManager, list);
    }

    public void createNotificationChannelsCompat(List<m> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<m> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a());
        }
        c.d(this.mNotificationManager, arrayList);
    }

    public void deleteNotificationChannel(String str) {
        c.e(this.mNotificationManager, str);
    }

    public void deleteNotificationChannelGroup(String str) {
        c.f(this.mNotificationManager, str);
    }

    public void deleteUnlistedNotificationChannels(Collection<String> collection) {
        for (NotificationChannel notificationChannel : c.j(this.mNotificationManager)) {
            if (!collection.contains(c.g(notificationChannel)) && (Build.VERSION.SDK_INT < 30 || !collection.contains(e.b(notificationChannel)))) {
                c.e(this.mNotificationManager, c.g(notificationChannel));
            }
        }
    }

    public List<StatusBarNotification> getActiveNotifications() {
        return a.a(this.mNotificationManager);
    }

    public int getCurrentInterruptionFilter() {
        return this.mNotificationManager.getCurrentInterruptionFilter();
    }

    public int getImportance() {
        return b.b(this.mNotificationManager);
    }

    public NotificationChannel getNotificationChannel(String str) {
        return c.h(this.mNotificationManager, str);
    }

    public m getNotificationChannelCompat(String str) {
        NotificationChannel notificationChannel = getNotificationChannel(str);
        if (notificationChannel != null) {
            return new m(notificationChannel);
        }
        return null;
    }

    public NotificationChannelGroup getNotificationChannelGroup(String str) {
        return d.a(this.mNotificationManager, str);
    }

    public n getNotificationChannelGroupCompat(String str) {
        NotificationChannelGroup notificationChannelGroup = getNotificationChannelGroup(str);
        if (notificationChannelGroup != null) {
            return new n(notificationChannelGroup);
        }
        return null;
    }

    public List<NotificationChannelGroup> getNotificationChannelGroups() {
        return c.i(this.mNotificationManager);
    }

    public List<n> getNotificationChannelGroupsCompat() {
        List<NotificationChannelGroup> notificationChannelGroups = getNotificationChannelGroups();
        if (notificationChannelGroups.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(notificationChannelGroups.size());
        Iterator<NotificationChannelGroup> it = notificationChannelGroups.iterator();
        while (it.hasNext()) {
            arrayList.add(new n(it.next()));
        }
        return arrayList;
    }

    public List<NotificationChannel> getNotificationChannels() {
        return c.j(this.mNotificationManager);
    }

    public List<m> getNotificationChannelsCompat() {
        List<NotificationChannel> notificationChannels = getNotificationChannels();
        if (notificationChannels.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(notificationChannels.size());
        Iterator<NotificationChannel> it = notificationChannels.iterator();
        while (it.hasNext()) {
            arrayList.add(new m(it.next()));
        }
        return arrayList;
    }

    public void notify(int i6, Notification notification) {
        notify(null, i6, notification);
    }

    public void cancel(String str, int i6) {
        this.mNotificationManager.cancel(str, i6);
    }

    public void createNotificationChannel(m mVar) {
        createNotificationChannel(mVar.a());
    }

    public void createNotificationChannelGroup(n nVar) {
        createNotificationChannelGroup(nVar.b());
    }

    public NotificationChannel getNotificationChannel(String str, String str2) {
        return Build.VERSION.SDK_INT >= 30 ? e.a(this.mNotificationManager, str, str2) : getNotificationChannel(str);
    }

    public void notify(String str, int i6, Notification notification) {
        if (!useSideChannelForNotification(notification)) {
            this.mNotificationManager.notify(str, i6, notification);
        } else {
            pushSideChannelQueue(new i(this.mContext.getPackageName(), i6, str, notification));
            this.mNotificationManager.cancel(str, i6);
        }
    }

    public m getNotificationChannelCompat(String str, String str2) {
        NotificationChannel notificationChannel = getNotificationChannel(str, str2);
        if (notificationChannel != null) {
            return new m(notificationChannel);
        }
        return null;
    }

    NotificationManagerCompat(NotificationManager notificationManager, Context context) {
        this.mContext = context;
        this.mNotificationManager = notificationManager;
    }

    public void notify(List<h> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = list.get(i6);
            notify(hVar.f7203a, hVar.f7204b, hVar.f7205c);
        }
    }
}
