package com.appdynamics.eumagent.runtime.p000private;

import android.view.View;
import android.widget.EditText;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class cb {
    final am b;
    public bi c;
    public final Map<View, ArrayList<View.OnFocusChangeListener>> a = Collections.synchronizedMap(new WeakHashMap());
    private final View.OnFocusChangeListener d = new a(this, 0);
    private final ThreadLocal<Boolean> e = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.cb.1
        @Override // java.lang.ThreadLocal
        protected final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    public cb(am amVar, bi biVar) {
        this.b = amVar;
        this.c = biVar;
    }

    public final void a(View view, View.OnFocusChangeListener onFocusChangeListener) {
        if (!this.e.get().booleanValue()) {
            this.e.set(Boolean.TRUE);
            try {
                if (onFocusChangeListener == this.d) {
                    return;
                }
                if (view != null) {
                    if (!this.a.containsKey(view)) {
                        this.a.put(view, new ArrayList<>());
                    }
                    if (onFocusChangeListener != null) {
                        this.a.get(view).add(onFocusChangeListener);
                    }
                }
                view.setOnFocusChangeListener(this.d);
                return;
            } finally {
                this.e.set(Boolean.FALSE);
            }
        }
        ADLog.logWarning("setOnFocusChangeListener detected recursion.");
    }

    class a implements View.OnFocusChangeListener {
        private final ThreadLocal<Boolean> a;

        private a() {
            this.a = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.cb.a.1
                @Override // java.lang.ThreadLocal
                protected final /* bridge */ /* synthetic */ Boolean initialValue() {
                    return Boolean.FALSE;
                }
            };
        }

        /* synthetic */ a(cb cbVar, byte b) {
            this();
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            ArrayList<View.OnFocusChangeListener> arrayList;
            Throwable th;
            if ((view instanceof EditText) && cb.this.c != null) {
                if (z) {
                    bi.a(true);
                } else {
                    bi.a(false);
                }
            }
            if (!this.a.get().booleanValue()) {
                this.a.set(Boolean.TRUE);
                try {
                    arrayList = cb.this.a.get(view);
                    try {
                        if (z) {
                            ADLog.logVerbose("UI event - edit text focused is created.");
                        } else {
                            ADLog.logVerbose("UI event - edit text unfocused is created.");
                        }
                        cb.this.b.a(cg.a((EditText) view, new cs(), z));
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ADLog.logAgentError("Exception in onFocusChange", th);
                        } finally {
                            this.a.set(Boolean.FALSE);
                        }
                    }
                } catch (Throwable th3) {
                    arrayList = null;
                    th = th3;
                }
                if (arrayList != null) {
                    for (View.OnFocusChangeListener onFocusChangeListener : arrayList) {
                        if (onFocusChangeListener != null) {
                            onFocusChangeListener.onFocusChange(view, z);
                        }
                    }
                }
                return;
            }
            ADLog.logWarning("onFocusChangeListenerWrapper detected recursion.");
        }
    }
}
