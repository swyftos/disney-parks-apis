package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class SharedPreferencesCache<T> {
    protected SharedPreferences prefs;

    protected abstract T onLoadData(SharedPreferences prefs);

    protected abstract void onSaveData(SharedPreferences prefs, T t);

    public SharedPreferencesCache(Context context, String name) {
        this.prefs = context.getSharedPreferences(name, 0);
    }

    private void setEmpty(boolean flag) {
        SharedPreferences.Editor editorEdit = this.prefs.edit();
        editorEdit.putBoolean("isEmptyFlag", flag);
        editorEdit.apply();
    }

    public void clear() {
        setEmpty(true);
    }

    public void saveData(T t) {
        setEmpty(false);
        onSaveData(this.prefs, t);
    }

    public T loadData() {
        return onLoadData(this.prefs);
    }
}
