package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    private static volatile f a;
    private boolean b = false;
    private boolean c = true;
    private final List<e> d = new ArrayList();
    private e e = null;

    private f() {
    }

    public static f b() {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new f();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return a;
    }

    public e a() {
        return this.e;
    }

    public e a(Context context) {
        String string = context.getSharedPreferences("map_pref", 0).getString("PREFFERED_SD_CARD", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        for (e eVar : this.d) {
            if (eVar.c().equals(string)) {
                return eVar;
            }
        }
        return null;
    }

    public boolean a(Context context, e eVar) {
        String strC = eVar.c();
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("map_pref", 0).edit();
        editorEdit.putString("PREFFERED_SD_CARD", strC);
        return editorEdit.commit();
    }

    public void b(Context context) {
        if (this.b || context == null) {
            return;
        }
        this.b = true;
        try {
            this.c = false;
            this.e = new e(context);
            this.d.clear();
            this.d.add(this.e);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.d.size() > 0) {
                e eVar = null;
                int i = 0;
                for (e eVar2 : this.d) {
                    if (new File(eVar2.a()).exists()) {
                        i++;
                        eVar = eVar2;
                    }
                }
                if (i == 0) {
                    e eVarA = a(context);
                    this.e = eVarA;
                    if (eVarA == null) {
                        for (e eVar3 : this.d) {
                            if (a(context, eVar3)) {
                                this.e = eVar3;
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (a(context, eVar)) {
                        this.e = eVar;
                    }
                } else {
                    this.e = a(context);
                }
                if (this.e == null) {
                    this.e = this.d.get(0);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (this.e == null) {
                this.c = false;
                this.e = new e(context);
                this.d.clear();
                this.d.add(this.e);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
