package com.braze.events.internal;

import com.braze.models.inappmessage.IInAppMessage;
import com.braze.support.JsonUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.b f14476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.triggers.actions.h f14477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IInAppMessage f14478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14479d;

    public m(com.braze.triggers.events.b bVar, com.braze.triggers.actions.h hVar, IInAppMessage iInAppMessage, String str) {
        kotlin.jvm.internal.t.f(bVar, "triggerEvent");
        kotlin.jvm.internal.t.f(hVar, "triggeredAction");
        kotlin.jvm.internal.t.f(iInAppMessage, "inAppMessage");
        this.f14476a = bVar;
        this.f14477b = hVar;
        this.f14478c = iInAppMessage;
        this.f14479d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.t.a(this.f14476a, mVar.f14476a) && kotlin.jvm.internal.t.a(this.f14477b, mVar.f14477b) && kotlin.jvm.internal.t.a(this.f14478c, mVar.f14478c) && kotlin.jvm.internal.t.a(this.f14479d, mVar.f14479d);
    }

    public final int hashCode() {
        int iHashCode = (this.f14478c.hashCode() + ((this.f14477b.hashCode() + (this.f14476a.hashCode() * 31)) * 31)) * 31;
        String str = this.f14479d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return Ua.s.j("\n             " + JsonUtils.getPrettyPrintedString(this.f14478c.getJsonObject()) + "\n             Triggered Action Id: " + this.f14477b.c() + "\n             Trigger Event: " + this.f14476a + "\n             User Id: " + this.f14479d + "\n        ");
    }
}
