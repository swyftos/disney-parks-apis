package com.snap.camerakit.internal;

import com.snap.camerakit.extension.profiling.Profiler;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class sd5 {
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public static final boolean a(Profiler.Configuration configuration, Class cls) {
        vc0.j(configuration, "<this>");
        vc0.j(cls, "eventClass");
        Set withEvents = configuration.getWithEvents();
        if (withEvents.contains(cls)) {
            return true;
        }
        for (Object obj : withEvents) {
            if (((Class) obj).isAssignableFrom(cls)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }
}
