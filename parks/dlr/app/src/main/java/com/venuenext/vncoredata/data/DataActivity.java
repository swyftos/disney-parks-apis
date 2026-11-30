package com.venuenext.vncoredata.data;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.venuenext.vncoredata.utils.Utils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class DataActivity implements AppActivity {
    protected Application m_Context;
    protected Map<Listener, Void> m_Listerners = new HashMap();
    protected int m_Status = 0;
    protected boolean m_StorageSucceeded = false;

    public static class Listener {
        public void onStatusChanged() {
        }
    }

    public static class Status {
        public static final int Failed = 4;
        public static final int Initialized = 1;
        public static final int Loading = 2;
        public static final int Succeeded = 3;
        public static final int Unknown = 0;
    }

    public DataActivity(Application application) {
        this.m_Context = null;
        this.m_Context = application;
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void activate() {
    }

    public void addListener(Listener listener) {
        this.m_Listerners.put(listener, null);
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void clear() {
        this.m_Status = 0;
        this.m_StorageSucceeded = false;
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void deactivate() {
        clear();
    }

    public Context getContext() {
        return this.m_Context;
    }

    protected Class getListenerClass() {
        return Listener.class;
    }

    public int getStatus() {
        int i = this.m_Status;
        if (i == 0 && this.m_StorageSucceeded) {
            return 1;
        }
        return i;
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void initFromStorage() {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void initOnline(boolean z) {
    }

    public boolean isStorageSucceeded() {
        return this.m_StorageSucceeded;
    }

    protected void notifyListeners(String str) {
        Method method;
        Class listenerClass = getListenerClass();
        if (listenerClass != null) {
            try {
                method = listenerClass.getMethod(str, null);
            } catch (Exception unused) {
                method = null;
            }
        } else {
            method = null;
        }
        if (method == null || this.m_Listerners == null) {
            return;
        }
        Iterator it = new HashSet(this.m_Listerners.keySet()).iterator();
        while (it.hasNext()) {
            try {
                method.invoke((Listener) it.next(), null);
            } catch (Exception unused2) {
            }
        }
    }

    protected void notifyListenersOnUiThread(final String str) {
        if (Utils.Thread.isUiThread()) {
            notifyListeners(str);
        } else {
            Utils.Thread.runOnUiThread(getContext(), new Runnable() { // from class: com.venuenext.vncoredata.data.DataActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    DataActivity.this.notifyListeners(str);
                }
            });
        }
    }

    protected void notifyStatusChange() {
        notifyListenersOnUiThread("onStatusChanged");
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onCreate(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onDestroy(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onFCMMessageReceived(Map map) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onLowMemory(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onPause(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onResume(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onStart(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void onStop(Activity activity) {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void refresh() {
    }

    @Override // com.venuenext.vncoredata.data.AppActivity
    public void reload() {
        this.m_Status = 0;
    }

    public void removeListener(Listener listener) {
        this.m_Listerners.remove(listener);
    }

    protected void setStatus(int i) {
        if (this.m_Status != i) {
            this.m_Status = i;
            notifyListenersOnUiThread("onStatusChanged");
        }
    }

    protected void setStorageSucceeded() {
        this.m_StorageSucceeded = true;
    }

    protected void notifyListenersOnUiThread(final String str, final Object obj) {
        if (Utils.Thread.isUiThread()) {
            notifyListeners(str, obj);
        } else {
            Utils.Thread.runOnUiThread(getContext(), new Runnable() { // from class: com.venuenext.vncoredata.data.DataActivity.2
                @Override // java.lang.Runnable
                public void run() {
                    DataActivity.this.notifyListeners(str, obj);
                }
            });
        }
    }

    protected void notifyListeners(String str, Object obj) {
        Class listenerClass = getListenerClass();
        Method method = null;
        Class<?> cls = obj != null ? obj.getClass() : null;
        if (listenerClass != null && cls != null) {
            try {
                method = listenerClass.getMethod(str, cls);
            } catch (Exception unused) {
            }
        }
        if (method == null || this.m_Listerners == null) {
            return;
        }
        Iterator it = new HashSet(this.m_Listerners.keySet()).iterator();
        while (it.hasNext()) {
            try {
                method.invoke((Listener) it.next(), obj);
            } catch (Exception unused2) {
            }
        }
    }
}
