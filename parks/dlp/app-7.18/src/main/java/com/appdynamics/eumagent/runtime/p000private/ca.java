package com.appdynamics.eumagent.runtime.p000private;

import android.view.View;
import android.widget.Button;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class ca {
    final am b;
    public final Map<View, LinkedHashSet<View.OnClickListener>> a = Collections.synchronizedMap(new WeakHashMap());
    private final View.OnClickListener c = new a(this, 0);
    private final ThreadLocal<Boolean> d = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.ca.1
        @Override // java.lang.ThreadLocal
        protected final /* bridge */ /* synthetic */ Boolean initialValue() {
            return Boolean.FALSE;
        }
    };

    public ca(am amVar) {
        this.b = amVar;
    }

    public final void a(View view, View.OnClickListener onClickListener) {
        if (!this.d.get().booleanValue()) {
            this.d.set(Boolean.TRUE);
            try {
                if (onClickListener == this.c) {
                    return;
                }
                if (onClickListener == null) {
                    this.a.remove(view);
                    view.setOnClickListener(null);
                } else {
                    if (view != null) {
                        if (!this.a.containsKey(view)) {
                            this.a.put(view, new LinkedHashSet<>());
                        }
                        this.a.get(view).add(onClickListener);
                    }
                    view.setOnClickListener(this.c);
                }
                return;
            } finally {
                this.d.set(Boolean.FALSE);
            }
        }
        ADLog.logWarning("SetOnClickListener detected recursion.");
    }

    class a implements View.OnClickListener {
        private final ThreadLocal<Boolean> a;

        private a() {
            this.a = new ThreadLocal<Boolean>() { // from class: com.appdynamics.eumagent.runtime.private.ca.a.1
                @Override // java.lang.ThreadLocal
                protected final /* bridge */ /* synthetic */ Boolean initialValue() {
                    return Boolean.FALSE;
                }
            };
        }

        /* synthetic */ a(ca caVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.a.get().booleanValue()) {
                this.a.set(Boolean.TRUE);
                Object[] array = null;
                try {
                    try {
                        array = ca.this.a.get(view).toArray();
                        if (array != null && view.isPressed()) {
                            ADLog.logVerbose("UI event - button click is created.");
                            Button button = (Button) view;
                            for (Object obj : array) {
                                ca.this.b.a(cg.a(button, obj.getClass().getName(), new cs()));
                            }
                        }
                    } catch (Throwable th) {
                        ADLog.logAgentError("Exception in onClick", th);
                    }
                    if (array != null) {
                        for (Object obj2 : array) {
                            if (obj2 instanceof View.OnClickListener) {
                                ((View.OnClickListener) obj2).onClick(view);
                            }
                        }
                    }
                    return;
                } finally {
                    this.a.set(Boolean.FALSE);
                }
            }
            ADLog.logWarning("OnClickListenerWrapper detected recursion.");
        }
    }
}
