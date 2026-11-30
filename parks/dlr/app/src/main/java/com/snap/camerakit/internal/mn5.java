package com.snap.camerakit.internal;

import com.looksery.sdk.LSCoreManagerWrapper;
import com.looksery.sdk.listener.ClientInterfaceListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mn5 implements b03 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public final ec6 b;
    public final sc3 c;
    public final /* synthetic */ gb2 d;
    public final /* synthetic */ l76 e;

    public mn5(gb2 gb2Var, l76 l76Var) {
        this.d = gb2Var;
        this.e = l76Var;
        gb2Var.getClass();
        this.b = ec6.a;
        this.c = gb2Var.a;
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object a(Object obj) {
        return d(obj);
    }

    @Override // com.snap.camerakit.internal.b03
    public final wj3 b(Object obj, hc hcVar, hx hxVar) {
        vc0.j(hcVar, "onStarted");
        vc0.j(hxVar, "onFinished");
        return this.d.i ? wj3.m(u92.a) : wj3.o(new m74(this.d, hcVar, this, obj, hxVar));
    }

    @Override // com.snap.camerakit.internal.b03
    public final Object c(jf jfVar) {
        return d(jfVar);
    }

    public final Object d(Object obj) throws Exception {
        u92 u92Var;
        ClientInterfaceListener.InterfaceControl interfaceControl;
        gb2 gb2Var = this.d;
        u92 u92Var2 = u92.a;
        boolean zIsEmpty = this.a.isEmpty();
        long jA = !zIsEmpty ? this.b.a(TimeUnit.MILLISECONDS) : 0L;
        boolean z = gb2Var.i;
        rb6 rb6Var = gb2Var.c;
        if (z) {
            u92Var = null;
        } else {
            zs zsVar = (zs) rb6Var.e.getValue();
            if (zsVar.c != Thread.currentThread().getId()) {
                throw new IllegalStateException(w95.a(tx.a(new StringBuilder("Called on a thread with id ["), "] while expecting id ["), zsVar.c, ']'));
            }
            LSCoreManagerWrapper lSCoreManagerWrapper = zsVar.a;
            rb6.b(rb6Var, lSCoreManagerWrapper);
            String str = ((h85) obj).a.a;
            l76 l76Var = this.e;
            Object obj2 = vd0.a;
            l76Var.getClass();
            if (obj2.equals(obj2)) {
                interfaceControl = ClientInterfaceListener.InterfaceControl.PLAY_BUTTON;
            } else if (obj2.equals(fo0.a)) {
                interfaceControl = ClientInterfaceListener.InterfaceControl.SNAP_BUTTON;
            } else if (obj2.equals(iy0.a)) {
                interfaceControl = ClientInterfaceListener.InterfaceControl.TOGGLE_CAMERA_BUTTON;
            } else if (obj2.equals(cs5.a)) {
                interfaceControl = ClientInterfaceListener.InterfaceControl.LENS_ATTACHMENT_BUTTON;
            } else if (obj2.equals(e26.a)) {
                interfaceControl = ClientInterfaceListener.InterfaceControl.LINK_BITMOJI_CALL_TO_ACTION;
            } else {
                if (!obj2.equals(hi5.a)) {
                    throw new Exception("Unsupported interface control " + l76Var);
                }
                interfaceControl = ClientInterfaceListener.InterfaceControl.ALL;
            }
            lSCoreManagerWrapper.handleClientInterfaceAction(str, interfaceControl, ClientInterfaceListener.InterfaceAction.TRIGGER);
            u92Var = u92Var2;
        }
        if (u92Var != null) {
            u92Var2 = u92Var;
        }
        if (!zIsEmpty) {
            long jA2 = this.b.a(TimeUnit.MILLISECONDS) - jA;
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((ai0) it.next()).c(jA2);
            }
        }
        return u92Var2;
    }

    public final String toString() {
        return fn.a(new StringBuilder("Operation[name: DefaultClientInterfaceProcessor#trigger, defaultValue: "), u92.a, ", trace: false]");
    }

    @Override // com.snap.camerakit.internal.b03
    public final bd4 a(long j, TimeUnit timeUnit) {
        vc0.j(timeUnit, "timeUnit");
        return bd4.r(new ot4(this)).v0(new od5(j, timeUnit, this));
    }
}
