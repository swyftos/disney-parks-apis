package com.disney.cruise.disneycruise.cache;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
