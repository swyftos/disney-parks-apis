package com.disney.wdpro.commons.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Process;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class SharedPreferenceProxy implements SharedPreferences {
    private static final String TAG = "SharedPreferenceProxy";
    private static AtomicInteger processFlag = new AtomicInteger(0);
    private static Map<String, SharedPreferenceProxy> sharedPreferenceProxyMap;
    private Context ctx;
    private String preferName;

    public class EditorImpl implements SharedPreferences.Editor {
        private ArrayList<OperationEntry> mModified = new ArrayList<>();

        public EditorImpl() {
        }

        private SharedPreferences.Editor addOps(OperationEntry operationEntry) {
            synchronized (this) {
                this.mModified.add(operationEntry);
            }
            return this;
        }

        private ArrayList<Bundle> convertBundleList() {
            ArrayList<Bundle> arrayList;
            synchronized (this) {
                try {
                    arrayList = new ArrayList<>(this.mModified.size());
                    Iterator<OperationEntry> it = this.mModified.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getBundle());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return arrayList;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(SharedPreferenceUtility.KEY_VALUES, convertBundleList());
            bundle.putInt(OperationEntry.KEY_OP_TYPE, 6);
            try {
                SharedPreferenceProxy.this.ctx.getContentResolver().call(SharedPreferenceUtility.URI, SharedPreferenceUtility.METHOD_EIDIT_VALUE, SharedPreferenceProxy.this.preferName, bundle);
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            return addOps(OperationEntry.obtainClear());
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            Bundle bundleCall;
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(SharedPreferenceUtility.KEY_VALUES, convertBundleList());
            bundle.putInt(OperationEntry.KEY_OP_TYPE, 5);
            try {
                bundleCall = SharedPreferenceProxy.this.ctx.getContentResolver().call(SharedPreferenceUtility.URI, SharedPreferenceUtility.METHOD_EIDIT_VALUE, SharedPreferenceProxy.this.preferName, bundle);
            } catch (Exception e) {
                e.getMessage();
                bundleCall = null;
            }
            if (bundleCall == null) {
                return false;
            }
            return bundleCall.getBoolean(SharedPreferenceUtility.KEY_VALUES, false);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            return addOps(OperationEntry.obtainPutOperation(str).setBooleanValue(z));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            return addOps(OperationEntry.obtainPutOperation(str).setFloatValue(f));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            return addOps(OperationEntry.obtainPutOperation(str).setIntValue(i));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            return addOps(OperationEntry.obtainPutOperation(str).setLongValue(j));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            return addOps(OperationEntry.obtainPutOperation(str).setStringValue(str2));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            return addOps(OperationEntry.obtainPutOperation(str).setStringSettingsValue(set));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            return addOps(OperationEntry.obtainRemoveOperation(str));
        }
    }

    private SharedPreferenceProxy(Context context, String str) {
        this.ctx = context.getApplicationContext();
        this.preferName = str;
    }

    private static SharedPreferences getFromLocalProcess(Context context, String str) {
        return ContextUtil.getSaveContext(context, str).getSharedPreferences(str, 0);
    }

    private static SharedPreferences getFromRemoteProcess(Context context, String str) {
        SharedPreferenceProxy sharedPreferenceProxy;
        synchronized (SharedPreferenceProxy.class) {
            try {
                if (sharedPreferenceProxyMap == null) {
                    sharedPreferenceProxyMap = new ArrayMap();
                }
                sharedPreferenceProxy = sharedPreferenceProxyMap.get(str);
                if (sharedPreferenceProxy == null) {
                    sharedPreferenceProxy = new SharedPreferenceProxy(context.getApplicationContext(), str);
                    sharedPreferenceProxyMap.put(str, sharedPreferenceProxy);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferenceProxy;
    }

    private OperationEntry getResult(OperationEntry operationEntry) {
        try {
            return new OperationEntry(this.ctx.getContentResolver().call(SharedPreferenceUtility.URI, SharedPreferenceUtility.METHOD_QUERY_VALUE, this.preferName, operationEntry.getBundle()));
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static SharedPreferences getSharedPreferences(Context context, String str) {
        if (processFlag.get() != 0) {
            return processFlag.get() > 0 ? getFromLocalProcess(context, str) : getFromRemoteProcess(context, str);
        }
        Bundle bundleCall = context.getContentResolver().call(SharedPreferenceUtility.URI, SharedPreferenceUtility.METHOD_QUERY_PID, "", (Bundle) null);
        int i = bundleCall != null ? bundleCall.getInt(SharedPreferenceUtility.KEY_VALUES) : 0;
        if (i == 0) {
            return getFromLocalProcess(context, str);
        }
        processFlag.set(Process.myPid() == i ? 1 : -1);
        return getSharedPreferences(context, str);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(OperationEntry.KEY_KEY, str);
        try {
            return this.ctx.getContentResolver().call(SharedPreferenceUtility.URI, SharedPreferenceUtility.METHOD_CONTAIN_KEY, this.preferName, bundle).getBoolean(SharedPreferenceUtility.KEY_VALUES);
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new EditorImpl();
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Not support method getAll");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setBooleanValue(z));
        return result == null ? z : result.getBooleanValue(z);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setFloatValue(f));
        return result == null ? f : result.getFloatValue(f);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setIntValue(i));
        return result == null ? i : result.getIntValue(i);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setLongValue(j));
        return result == null ? j : result.getLongValue(j);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setStringValue(str2));
        return result == null ? str2 : result.getStringValue(str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> stringSet;
        OperationEntry result = getResult(OperationEntry.obtainGetOperation(str).setStringSettingsValue(set));
        return (result == null || (stringSet = result.getStringSet()) == null) ? set : stringSet;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException();
    }
}
