package com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/k;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "a", "(J)J", StringUtils.EMPTY, "d", "(J)Ljava/lang/String;", StringUtils.EMPTY, "c", "(J)I", "other", StringUtils.EMPTY, "b", "(JLjava/lang/Object;)Z", "J", "getValue", "()J", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
final class k {
    private final long value;

    public static long a(long j) {
        return j;
    }

    public static boolean b(long j, Object obj) {
        return (obj instanceof k) && j == ((k) obj).getValue();
    }

    public static int c(long j) {
        return Long.hashCode(j);
    }

    public static String d(long j) {
        return "TimeoutMillis(value=" + j + ")";
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }

    public boolean equals(Object obj) {
        return b(this.value, obj);
    }

    public int hashCode() {
        return c(this.value);
    }

    public String toString() {
        return d(this.value);
    }
}
