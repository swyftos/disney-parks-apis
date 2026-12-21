package com.appdynamics.eumagent.runtime.p000private;

import android.view.View;
import android.widget.AdapterView;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class bx {
    final am b;
    public final Map<AdapterView, AdapterView.OnItemClickListener> a = Collections.synchronizedMap(new WeakHashMap());
    private final AdapterView.OnItemClickListener c = new a(this, 0);
    private final ThreadLocal<Boolean> d = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.bx.1
        @Override // java.lang.ThreadLocal
        protected final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    public bx(am amVar) {
        this.b = amVar;
    }

    public final void a(AdapterView adapterView, AdapterView.OnItemClickListener onItemClickListener) {
        if (!this.d.get().booleanValue()) {
            this.d.set(Boolean.TRUE);
            try {
                if (onItemClickListener == this.c) {
                    return;
                }
                if (onItemClickListener == null) {
                    this.a.remove(adapterView);
                    adapterView.setOnItemClickListener(null);
                } else {
                    this.a.put(adapterView, onItemClickListener);
                    adapterView.setOnItemClickListener(this.c);
                }
                return;
            } finally {
                this.d.set(Boolean.FALSE);
            }
        }
        ADLog.logWarning("SetOnItemClickListener detected recursion.");
    }

    class a implements AdapterView.OnItemClickListener {
        private final ThreadLocal<Boolean> a;

        private a() {
            this.a = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.bx.a.1
                @Override // java.lang.ThreadLocal
                protected final /* bridge */ /* synthetic */ Boolean initialValue() {
                    return Boolean.FALSE;
                }
            };
        }

        /* synthetic */ a(bx bxVar, byte b) {
            this();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
            AdapterView.OnItemClickListener onItemClickListener;
            Throwable th;
            if (!this.a.get().booleanValue()) {
                this.a.set(Boolean.TRUE);
                try {
                    onItemClickListener = bx.this.a.get(adapterView);
                    try {
                        if (onItemClickListener != null) {
                            bx.this.b.a(cg.a(adapterView, view, i, onItemClickListener.getClass().getName(), new cs()));
                        } else {
                            ADLog.logAgentError("Cannot find original item click listener for view: " + view.getClass().getSimpleName());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ADLog.logAgentError("Exception in onItemClick", th);
                        } finally {
                            this.a.set(Boolean.FALSE);
                        }
                    }
                } catch (Throwable th3) {
                    onItemClickListener = null;
                    th = th3;
                }
                AdapterView.OnItemClickListener onItemClickListener2 = onItemClickListener;
                if (onItemClickListener2 != null) {
                    onItemClickListener2.onItemClick(adapterView, view, i, j);
                }
                return;
            }
            ADLog.logWarning("OnItemClickListenerWrapper detected recursion.");
        }
    }
}
