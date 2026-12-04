package com.appdynamics.eumagent.runtime.p000private;

import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.work.WorkRequest;
import com.appdynamics.eumagent.runtime.logging.ADLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class bp implements am.b {
    private final am c;
    private final q d;
    private int e;
    private int f;
    private final SparseArray<List<bo>> b = new SparseArray<>();
    private View g = null;
    private cs h = null;
    private String i = null;
    private String j = null;
    private long k = 0;
    long a = 0;

    public bp(am amVar, q qVar) {
        this.d = qVar;
        this.c = amVar;
        amVar.a.a(bd.class, this);
        amVar.a.a(be.class, this);
        amVar.a(new am.d(new a(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    @Override // com.appdynamics.eumagent.runtime.private.am.b
    public final void a(Object obj) {
        int i = 0;
        if (obj instanceof bd) {
            bd bdVar = (bd) obj;
            q qVar = this.d;
            if (qVar.a() && qVar.a.c.booleanValue()) {
                int i2 = 1;
                if (this.f == 0 || this.e == 0) {
                    this.e = this.g.getWidth();
                    this.f = this.g.getHeight();
                    ADLog.log(1, "viewWidth: %d, viewHeight: %d", Integer.valueOf(this.e), Integer.valueOf(this.f));
                    if (this.f == 0 || this.e == 0) {
                        ADLog.logAgentError("View size is zero, even when a touch is happening");
                        return;
                    }
                }
                MotionEvent motionEvent = bdVar.a;
                long eventTime = motionEvent.getEventTime();
                if (this.h == null) {
                    this.h = new cs(eventTime, System.currentTimeMillis() - (SystemClock.uptimeMillis() - eventTime));
                }
                int pointerCount = motionEvent.getPointerCount();
                int actionIndex = motionEvent.getActionIndex();
                int actionMasked = motionEvent.getActionMasked();
                long j = eventTime - this.h.a;
                MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                while (i < pointerCount) {
                    int pointerId = motionEvent.getPointerId(i);
                    List<bo> arrayList = this.b.get(pointerId);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.b.put(pointerId, arrayList);
                    }
                    motionEvent.getPointerCoords(i, pointerCoords);
                    bo boVar = new bo();
                    boVar.a = j;
                    boVar.c = pointerCoords.x / this.e;
                    boVar.d = pointerCoords.y / this.f;
                    String str = "moved";
                    if (i == actionIndex) {
                        if (actionMasked == 0) {
                            str = "began";
                        } else if (actionMasked == i2) {
                            str = "ended";
                        } else if (actionMasked != 2) {
                            if (actionMasked == 3) {
                                str = "canceled";
                            } else if (actionMasked == 5) {
                                str = "began";
                            } else if (actionMasked == 6 || actionMasked == 9) {
                                str = "ended";
                            }
                        }
                        boVar.b = str;
                    } else {
                        boVar.b = "moved";
                    }
                    arrayList.add(boVar);
                    this.k++;
                    i++;
                    i2 = 1;
                }
                if (actionMasked == 0) {
                    this.i = bdVar.b;
                    this.j = bdVar.c;
                    return;
                } else {
                    if (actionMasked == 1 || actionMasked == 3 || this.k >= 1000) {
                        a();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (obj instanceof be) {
            this.g = ((be) obj).a;
            this.e = 0;
            this.f = 0;
            a();
            this.i = null;
        }
    }

    final void a() {
        if (this.i == null && this.j == null) {
            ADLog.logVerbose("Current screenshot == null, no need to beaconize touches");
            return;
        }
        int size = this.b.size();
        if (size != 0) {
            ADLog.log(1, "Beaconizing %d tracks", size);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                List<bo> listValueAt = this.b.valueAt(i);
                arrayList.add(listValueAt);
                if (ADLog.isVerboseLoggingEnabled()) {
                    ADLog.log(1, "Track #%d has %d points", Integer.valueOf(i), Integer.valueOf(listValueAt.size()));
                }
            }
            this.c.a(new bq(this.h, arrayList, this.i, this.j));
        } else {
            ADLog.logVerbose("Not flushing touches because none recorded since last flush");
        }
        this.b.clear();
        this.h = null;
        this.a = SystemClock.uptimeMillis();
        this.k = 0L;
    }

    class a implements Runnable {
        a() {
        }

        public final String toString() {
            return "FlushTouchesRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (SystemClock.uptimeMillis() > bp.this.a + WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                ADLog.logVerbose("Triggering periodic touch flush");
                bp.this.a();
            } else {
                ADLog.logVerbose("Not triggering periodic touch flush, not enough time has passed");
            }
        }
    }
}
