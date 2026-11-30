package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dx3 {
    public static final bv0 g = new bv0("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    public final Long a;
    public final Boolean b;
    public final Integer c;
    public final Integer d;
    public final li e;
    public final jk0 f;

    public dx3(Map map, boolean z, int i, int i2) {
        Boolean bool;
        li liVar;
        this.a = l30.h("timeout", map);
        jk0 jk0Var = null;
        if (map.containsKey("waitForReady")) {
            Object obj = map.get("waitForReady");
            if (!(obj instanceof Boolean)) {
                throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, "waitForReady", map));
            }
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        this.b = bool;
        Integer numE = l30.e("maxResponseMessageBytes", map);
        this.c = numE;
        if (numE != null) {
            gt0.e(numE, "maxInboundMessageSize %s exceeds bounds", numE.intValue() >= 0);
        }
        Integer numE2 = l30.e("maxRequestMessageBytes", map);
        this.d = numE2;
        if (numE2 != null) {
            gt0.e(numE2, "maxOutboundMessageSize %s exceeds bounds", numE2.intValue() >= 0);
        }
        Map mapF = z ? l30.f("retryPolicy", map) : null;
        if (mapF == null) {
            liVar = null;
        } else {
            Integer num = (Integer) gt0.a(l30.e("maxAttempts", mapF), "maxAttempts cannot be empty");
            int iIntValue = num.intValue();
            if (!(iIntValue >= 2)) {
                throw new IllegalArgumentException(yv3.a("maxAttempts must be greater than 1: %s", num));
            }
            int iMin = Math.min(iIntValue, i);
            Long l = (Long) gt0.a(l30.h("initialBackoff", mapF), "initialBackoff cannot be empty");
            long jLongValue = l.longValue();
            if (!(jLongValue > 0)) {
                throw new IllegalArgumentException(yv3.a("initialBackoffNanos must be greater than 0: %s", l));
            }
            Long l2 = (Long) gt0.a(l30.h("maxBackoff", mapF), "maxBackoff cannot be empty");
            long jLongValue2 = l2.longValue();
            if (!(jLongValue2 > 0)) {
                throw new IllegalArgumentException(yv3.a("maxBackoff must be greater than 0: %s", l2));
            }
            Double d = (Double) gt0.a(l30.d("backoffMultiplier", mapF), "backoffMultiplier cannot be empty");
            double dDoubleValue = d.doubleValue();
            gt0.e(d, "backoffMultiplier must be greater than 0: %s", dDoubleValue > 0.0d);
            Long lH = l30.h("perAttemptRecvTimeout", mapF);
            gt0.e(lH, "perAttemptRecvTimeout cannot be negative: %s", lH == null || lH.longValue() >= 0);
            Set setD = x73.d("retryableStatusCodes", mapF);
            vq5.a("retryableStatusCodes", "%s is required in retry policy", setD != null);
            vq5.a("retryableStatusCodes", "%s must not contain OK", !setD.contains(om1.OK));
            if (!((lH == null && setD.isEmpty()) ? false : true)) {
                throw new IllegalArgumentException("retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            }
            liVar = new li(iMin, jLongValue, jLongValue2, dDoubleValue, lH, setD);
        }
        this.e = liVar;
        Map mapF2 = z ? l30.f("hedgingPolicy", map) : null;
        if (mapF2 != null) {
            Integer num2 = (Integer) gt0.a(l30.e("maxAttempts", mapF2), "maxAttempts cannot be empty");
            int iIntValue2 = num2.intValue();
            if (!(iIntValue2 >= 2)) {
                throw new IllegalArgumentException(yv3.a("maxAttempts must be greater than 1: %s", num2));
            }
            int iMin2 = Math.min(iIntValue2, i2);
            Long l3 = (Long) gt0.a(l30.h("hedgingDelay", mapF2), "hedgingDelay cannot be empty");
            long jLongValue3 = l3.longValue();
            if (!(jLongValue3 >= 0)) {
                throw new IllegalArgumentException(yv3.a("hedgingDelay must not be negative: %s", l3));
            }
            Set setD2 = x73.d("nonFatalStatusCodes", mapF2);
            if (setD2 == null) {
                setD2 = Collections.unmodifiableSet(EnumSet.noneOf(om1.class));
            } else {
                vq5.a("nonFatalStatusCodes", "%s must not contain OK", true ^ setD2.contains(om1.OK));
            }
            jk0Var = new jk0(iMin2, jLongValue3, setD2);
        }
        this.f = jk0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dx3)) {
            return false;
        }
        dx3 dx3Var = (dx3) obj;
        return ur3.a(this.a, dx3Var.a) && ur3.a(this.b, dx3Var.b) && ur3.a(this.c, dx3Var.c) && ur3.a(this.d, dx3Var.d) && ur3.a(this.e, dx3Var.e) && ur3.a(this.f, dx3Var.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f});
    }

    public final String toString() {
        return new lx0(dx3.class.getSimpleName()).a(this.a, "timeoutNanos").a(this.b, "waitForReady").a(this.c, "maxInboundMessageSize").a(this.d, "maxOutboundMessageSize").a(this.e, "retryPolicy").a(this.f, "hedgingPolicy").toString();
    }
}
