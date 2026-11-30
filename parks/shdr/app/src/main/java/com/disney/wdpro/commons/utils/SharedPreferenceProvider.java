package com.disney.wdpro.commons.utils;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.util.ArrayMap;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class SharedPreferenceProvider extends ContentProvider {
    private Map<String, MethodProcess> processerMap = new ArrayMap();
    private MethodProcess methodQueryPid = new MethodProcess() { // from class: com.disney.wdpro.commons.utils.SharedPreferenceProvider.1
        @Override // com.disney.wdpro.commons.utils.SharedPreferenceProvider.MethodProcess
        public Bundle process(String str, Bundle bundle) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(SharedPreferenceUtility.KEY_VALUES, Process.myPid());
            return bundle2;
        }
    };
    private MethodProcess methodQueryValues = new MethodProcess() { // from class: com.disney.wdpro.commons.utils.SharedPreferenceProvider.2
        @Override // com.disney.wdpro.commons.utils.SharedPreferenceProvider.MethodProcess
        public Bundle process(String str, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("methodQueryValues, extras is null!");
            }
            Context context = SharedPreferenceProvider.this.getContext();
            if (context == null) {
                throw new IllegalArgumentException("methodQueryValues, ctx is null!");
            }
            String string = bundle.getString(OperationEntry.KEY_KEY);
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            int i = bundle.getInt(OperationEntry.KEY_VALUE_TYPE);
            switch (i) {
                case 1:
                    bundle.putString(OperationEntry.KEY_VALUE, sharedPreferences.getString(string, bundle.getString(OperationEntry.KEY_VALUE)));
                    return bundle;
                case 2:
                    bundle.putInt(OperationEntry.KEY_VALUE, sharedPreferences.getInt(string, bundle.getInt(OperationEntry.KEY_VALUE)));
                    return bundle;
                case 3:
                    bundle.putLong(OperationEntry.KEY_VALUE, sharedPreferences.getLong(string, bundle.getLong(OperationEntry.KEY_VALUE)));
                    return bundle;
                case 4:
                    bundle.putFloat(OperationEntry.KEY_VALUE, sharedPreferences.getFloat(string, bundle.getFloat(OperationEntry.KEY_VALUE)));
                    return bundle;
                case 5:
                    bundle.putBoolean(OperationEntry.KEY_VALUE, sharedPreferences.getBoolean(string, bundle.getBoolean(OperationEntry.KEY_VALUE)));
                    return bundle;
                case 6:
                    Set<String> stringSet = sharedPreferences.getStringSet(string, null);
                    bundle.putStringArrayList(OperationEntry.KEY_VALUE, stringSet != null ? new ArrayList<>(stringSet) : null);
                    return bundle;
                default:
                    throw new IllegalArgumentException("unknown valueType:" + i);
            }
        }
    };
    private MethodProcess methodContainKey = new MethodProcess() { // from class: com.disney.wdpro.commons.utils.SharedPreferenceProvider.3
        @Override // com.disney.wdpro.commons.utils.SharedPreferenceProvider.MethodProcess
        public Bundle process(String str, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("methodQueryValues, extras is null!");
            }
            Context context = SharedPreferenceProvider.this.getContext();
            if (context == null) {
                throw new IllegalArgumentException("methodQueryValues, ctx is null!");
            }
            bundle.putBoolean(SharedPreferenceUtility.KEY_VALUES, context.getSharedPreferences(str, 0).contains(bundle.getString(OperationEntry.KEY_KEY)));
            return bundle;
        }
    };
    private MethodProcess methodEditor = new MethodProcess() { // from class: com.disney.wdpro.commons.utils.SharedPreferenceProvider.4
        private SharedPreferences.Editor editValue(SharedPreferences.Editor editor, Bundle bundle) {
            String string = bundle.getString(OperationEntry.KEY_KEY);
            int i = bundle.getInt(OperationEntry.KEY_VALUE_TYPE);
            switch (i) {
                case 1:
                    return editor.putString(string, bundle.getString(OperationEntry.KEY_VALUE));
                case 2:
                    return editor.putInt(string, bundle.getInt(OperationEntry.KEY_VALUE));
                case 3:
                    return editor.putLong(string, bundle.getLong(OperationEntry.KEY_VALUE));
                case 4:
                    return editor.putFloat(string, bundle.getFloat(OperationEntry.KEY_VALUE));
                case 5:
                    return editor.putBoolean(string, bundle.getBoolean(OperationEntry.KEY_VALUE));
                case 6:
                    ArrayList<String> stringArrayList = bundle.getStringArrayList(OperationEntry.KEY_VALUE);
                    return stringArrayList == null ? editor.putStringSet(string, null) : editor.putStringSet(string, new HashSet(stringArrayList));
                default:
                    throw new IllegalArgumentException("unknown valueType:" + i);
            }
        }

        @Override // com.disney.wdpro.commons.utils.SharedPreferenceProvider.MethodProcess
        public Bundle process(String str, Bundle bundle) {
            if (bundle == null) {
                throw new IllegalArgumentException("methodQueryValues, extras is null!");
            }
            Context context = SharedPreferenceProvider.this.getContext();
            if (context == null) {
                throw new IllegalArgumentException("methodQueryValues, ctx is null!");
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(SharedPreferenceUtility.KEY_VALUES);
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList();
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            for (Bundle bundle2 : parcelableArrayList) {
                int i = bundle2.getInt(OperationEntry.KEY_OP_TYPE);
                if (i == 2) {
                    editorEdit = editValue(editorEdit, bundle2);
                } else if (i == 3) {
                    editorEdit = editorEdit.clear();
                } else {
                    if (i != 4) {
                        throw new IllegalArgumentException("unkonw op type:" + i);
                    }
                    editorEdit = editorEdit.remove(bundle2.getString(OperationEntry.KEY_KEY));
                }
            }
            int i2 = bundle.getInt(OperationEntry.KEY_OP_TYPE);
            if (i2 == 6) {
                editorEdit.apply();
                return null;
            }
            if (i2 == 5) {
                boolean zCommit = editorEdit.commit();
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean(SharedPreferenceUtility.KEY_VALUES, zCommit);
                return bundle3;
            }
            throw new IllegalArgumentException("unknown applyOrCommit:" + i2);
        }
    };

    public interface MethodProcess {
        Bundle process(String str, Bundle bundle);
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        NBSRunnableInstrumentation.preRunMethod(this);
        MethodProcess methodProcess = this.processerMap.get(str);
        Bundle bundleProcess = methodProcess == null ? null : methodProcess.process(str2, bundle);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bundleProcess;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.processerMap.put(SharedPreferenceUtility.METHOD_QUERY_VALUE, this.methodQueryValues);
        this.processerMap.put(SharedPreferenceUtility.METHOD_CONTAIN_KEY, this.methodContainKey);
        this.processerMap.put(SharedPreferenceUtility.METHOD_EIDIT_VALUE, this.methodEditor);
        this.processerMap.put(SharedPreferenceUtility.METHOD_QUERY_PID, this.methodQueryPid);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
