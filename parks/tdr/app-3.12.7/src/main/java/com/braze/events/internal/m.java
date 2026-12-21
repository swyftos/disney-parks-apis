package com.braze.events.internal;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f23954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.h f23955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IInAppMessage f23956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23957d;

    public m(com.braze.triggers.events.b triggerEvent, com.braze.triggers.actions.h triggeredAction, IInAppMessage inAppMessage, String str) {
        C4448t.f(triggerEvent, "triggerEvent");
        C4448t.f(triggeredAction, "triggeredAction");
        C4448t.f(inAppMessage, "inAppMessage");
        this.f23954a = triggerEvent;
        this.f23955b = triggeredAction;
        this.f23956c = inAppMessage;
        this.f23957d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return C4448t.a(this.f23954a, mVar.f23954a) && C4448t.a(this.f23955b, mVar.f23955b) && C4448t.a(this.f23956c, mVar.f23956c) && C4448t.a(this.f23957d, mVar.f23957d);
    }

    public final int hashCode() {
        int iHashCode = (this.f23956c.hashCode() + ((this.f23955b.hashCode() + (this.f23954a.hashCode() * 31)) * 31)) * 31;
        String str = this.f23957d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Ua.s.j("\n             " + JsonUtils.getPrettyPrintedString(this.f23956c.getKey()) + "\n             Triggered Action Id: " + this.f23955b.c() + "\n             Trigger Event: " + this.f23954a + "\n             User Id: " + this.f23957d + "\n        ");
    }
}
