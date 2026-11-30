package com.baidu.location.b;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f11525a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static u f11526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f11527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SharedPreferences f11528d = null;

    public u() {
        this.f11527c = null;
        if (com.baidu.location.f.getServiceContext() != null) {
            this.f11527c = a(com.baidu.location.f.getServiceContext());
        }
    }

    public synchronized long a(String str, long j6) {
        SharedPreferences sharedPreferences = this.f11527c;
        if (sharedPreferences != null) {
            try {
                j6 = sharedPreferences.getLong(str, j6);
            } catch (Exception unused) {
            }
        }
        return j6;
    }

    public SharedPreferences b(Context context) {
        if (this.f11528d == null && context != null) {
            try {
                this.f11528d = context.getSharedPreferences("MapCoreServicePregck", 0);
            } catch (Exception e7) {
                e7.printStackTrace();
                this.f11528d = null;
            }
        }
        return this.f11528d;
    }

    public static SharedPreferences a(Context context) {
        if (context != null) {
            try {
                return context.getSharedPreferences("MapCoreServicePreIA", 0);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return null;
    }

    public synchronized void b(String str, long j6) {
        SharedPreferences sharedPreferences = this.f11527c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j6);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public static u a() {
        u uVar;
        synchronized (f11525a) {
            try {
                if (f11526b == null) {
                    f11526b = new u();
                }
                uVar = f11526b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return uVar;
    }

    public synchronized void b(String str, String str2) {
        SharedPreferences sharedPreferences = this.f11527c;
        if (sharedPreferences != null) {
            try {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str, str2);
                editorEdit.commit();
            } catch (Exception unused) {
            }
        }
    }

    public synchronized String a(String str, String str2) {
        SharedPreferences sharedPreferences = this.f11527c;
        if (sharedPreferences != null) {
            try {
                str2 = sharedPreferences.getString(str, str2);
            } catch (Exception unused) {
            }
        }
        return str2;
    }
}
