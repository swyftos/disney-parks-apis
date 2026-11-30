package com.disney.wdpro.http.monitor.api;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HttpMonitorAgent {
    public static final Companion Companion = new Companion(null);
    private static HttpMonitorAgent INSTANCE;
    private boolean showNotification = true;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HttpMonitorAgent getInstance() {
            if (HttpMonitorAgent.INSTANCE == null) {
                synchronized (Reflection.getOrCreateKotlinClass(HttpMonitorAgent.class)) {
                    try {
                        if (HttpMonitorAgent.INSTANCE == null) {
                            HttpMonitorAgent.INSTANCE = new HttpMonitorAgent();
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            HttpMonitorAgent httpMonitorAgent = HttpMonitorAgent.INSTANCE;
            Intrinsics.checkNotNull(httpMonitorAgent);
            return httpMonitorAgent;
        }
    }

    public static final class Options {
        private Set<String> ignorePaths = new LinkedHashSet();
        private Set<String> ignoreDomains = new LinkedHashSet();

        public final Set getIgnoreDomains() {
            return this.ignoreDomains;
        }

        public final void setIgnoreDomains(Set set) {
            Intrinsics.checkNotNullParameter(set, "<set-?>");
            this.ignoreDomains = set;
        }
    }

    public final void initSDK(Context context, Options options) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setShowNotification(boolean z) {
        this.showNotification = z;
    }
}
