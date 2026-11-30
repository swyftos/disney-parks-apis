package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.storage.LocalStorage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u001c\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/id/android/core/utilities/IdentityServerTimeHolder;", "Lcom/disney/id/android/core/utilities/ServerTimeHolder;", "deviceClock", "Lcom/disney/id/android/core/utilities/DeviceClock;", "unsecureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "<init>", "(Lcom/disney/id/android/core/utilities/DeviceClock;Lcom/disney/id/android/storage/LocalStorage;)V", "anchor", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/disney/id/android/core/utilities/IdentityServerTimeHolder$Anchor;", "loadPersistedAnchor", "recordServerTime", C4Constants.LogDomain.DEFAULT, "serverEpochMillis", C4Constants.LogDomain.DEFAULT, "confirmsCurrentProjection", C4Constants.LogDomain.DEFAULT, "currentElapsedMillis", "recordServerTimeFromHeader", "dateHeaderValue", C4Constants.LogDomain.DEFAULT, "ageHeaderValue", "correctedNowMillis", "correctedNowSeconds", "parseHttpDateMillis", "value", "(Ljava/lang/String;)Ljava/lang/Long;", "Anchor", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nServerTimeHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerTimeHolder.kt\ncom/disney/id/android/core/utilities/IdentityServerTimeHolder\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n111#2:129\n91#2:130\n1#3:131\n*S KotlinDebug\n*F\n+ 1 ServerTimeHolder.kt\ncom/disney/id/android/core/utilities/IdentityServerTimeHolder\n*L\n73#1:129\n87#1:130\n*E\n"})
public final class IdentityServerTimeHolder implements ServerTimeHolder {

    @Deprecated
    public static final long ANCHOR_REFRESH_THRESHOLD_MILLIS = 2000;

    @Deprecated
    @NotNull
    public static final String ANCHOR_STORAGE_KEY = "com.identity.servertimeanchor";

    @Deprecated
    @NotNull
    public static final String HTTP_DATE_FORMAT = "EEE, dd MMM yyyy HH:mm:ss zzz";

    @Deprecated
    public static final long MILLIS_PER_SECOND = 1000;

    @NotNull
    private final AtomicReference<Anchor> anchor;

    @NotNull
    private final DeviceClock deviceClock;

    @NotNull
    private final LocalStorage unsecureStorage;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/id/android/core/utilities/IdentityServerTimeHolder$Anchor;", C4Constants.LogDomain.DEFAULT, "serverEpochMillis", C4Constants.LogDomain.DEFAULT, "elapsedRealtimeAtCaptureMillis", "bootCount", C4Constants.LogDomain.DEFAULT, "<init>", "(JJLjava/lang/Integer;)V", "getServerEpochMillis", "()J", "getElapsedRealtimeAtCaptureMillis", "getBootCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(JJLjava/lang/Integer;)Lcom/disney/id/android/core/utilities/IdentityServerTimeHolder$Anchor;", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class Anchor {
        public static final int $stable = 0;

        @Nullable
        private final Integer bootCount;
        private final long elapsedRealtimeAtCaptureMillis;
        private final long serverEpochMillis;

        public Anchor(long j, long j2, @Nullable Integer num) {
            this.serverEpochMillis = j;
            this.elapsedRealtimeAtCaptureMillis = j2;
            this.bootCount = num;
        }

        public static /* synthetic */ Anchor copy$default(Anchor anchor, long j, long j2, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                j = anchor.serverEpochMillis;
            }
            long j3 = j;
            if ((i & 2) != 0) {
                j2 = anchor.elapsedRealtimeAtCaptureMillis;
            }
            long j4 = j2;
            if ((i & 4) != 0) {
                num = anchor.bootCount;
            }
            return anchor.copy(j3, j4, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getServerEpochMillis() {
            return this.serverEpochMillis;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getElapsedRealtimeAtCaptureMillis() {
            return this.elapsedRealtimeAtCaptureMillis;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getBootCount() {
            return this.bootCount;
        }

        @NotNull
        public final Anchor copy(long serverEpochMillis, long elapsedRealtimeAtCaptureMillis, @Nullable Integer bootCount) {
            return new Anchor(serverEpochMillis, elapsedRealtimeAtCaptureMillis, bootCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) other;
            return this.serverEpochMillis == anchor.serverEpochMillis && this.elapsedRealtimeAtCaptureMillis == anchor.elapsedRealtimeAtCaptureMillis && Intrinsics.areEqual(this.bootCount, anchor.bootCount);
        }

        @Nullable
        public final Integer getBootCount() {
            return this.bootCount;
        }

        public final long getElapsedRealtimeAtCaptureMillis() {
            return this.elapsedRealtimeAtCaptureMillis;
        }

        public final long getServerEpochMillis() {
            return this.serverEpochMillis;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.serverEpochMillis) * 31) + Long.hashCode(this.elapsedRealtimeAtCaptureMillis)) * 31;
            Integer num = this.bootCount;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Anchor(serverEpochMillis=" + this.serverEpochMillis + ", elapsedRealtimeAtCaptureMillis=" + this.elapsedRealtimeAtCaptureMillis + ", bootCount=" + this.bootCount + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/id/android/core/utilities/IdentityServerTimeHolder$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ANCHOR_REFRESH_THRESHOLD_MILLIS", C4Constants.LogDomain.DEFAULT, "HTTP_DATE_FORMAT", C4Constants.LogDomain.DEFAULT, "ANCHOR_STORAGE_KEY", "MILLIS_PER_SECOND", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public IdentityServerTimeHolder(@NotNull DeviceClock deviceClock, @NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(deviceClock, "deviceClock");
        Intrinsics.checkNotNullParameter(localStorage, "unsecureStorage");
        this.deviceClock = deviceClock;
        this.unsecureStorage = localStorage;
        this.anchor = new AtomicReference<>(loadPersistedAnchor());
    }

    private final boolean confirmsCurrentProjection(long serverEpochMillis, long currentElapsedMillis) {
        Anchor anchor = this.anchor.get();
        return anchor != null && currentElapsedMillis >= anchor.getElapsedRealtimeAtCaptureMillis() && Math.abs((anchor.getServerEpochMillis() + (currentElapsedMillis - anchor.getElapsedRealtimeAtCaptureMillis())) - serverEpochMillis) < ANCHOR_REFRESH_THRESHOLD_MILLIS;
    }

    private final Anchor loadPersistedAnchor() {
        Anchor anchor = (Anchor) this.unsecureStorage.getOptional(ANCHOR_STORAGE_KEY, null, Anchor.class, null);
        if (anchor == null) {
            return null;
        }
        Integer numBootCount = this.deviceClock.bootCount();
        if (numBootCount != null && Intrinsics.areEqual(anchor.getBootCount(), numBootCount)) {
            return anchor;
        }
        LocalStorage.remove$default(this.unsecureStorage, ANCHOR_STORAGE_KEY, null, 2, null);
        return null;
    }

    private final Long parseHttpDateMillis(String value) {
        Object obj;
        if (value == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(HTTP_DATE_FORMAT, Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            Date date = simpleDateFormat.parse(value);
            obj = Result.constructor-impl(date != null ? Long.valueOf(date.getTime()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Long) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.disney.id.android.core.utilities.ServerTimeHolder
    public long correctedNowMillis() {
        Anchor anchor = this.anchor.get();
        if (anchor == null) {
            return this.deviceClock.wallClockMillis();
        }
        long jElapsedRealtimeMillis = this.deviceClock.elapsedRealtimeMillis();
        if (jElapsedRealtimeMillis >= anchor.getElapsedRealtimeAtCaptureMillis()) {
            return anchor.getServerEpochMillis() + (jElapsedRealtimeMillis - anchor.getElapsedRealtimeAtCaptureMillis());
        }
        this.anchor.set(null);
        LocalStorage.remove$default(this.unsecureStorage, ANCHOR_STORAGE_KEY, null, 2, null);
        return this.deviceClock.wallClockMillis();
    }

    @Override // com.disney.id.android.core.utilities.ServerTimeHolder
    public long correctedNowSeconds() {
        return correctedNowMillis() / 1000;
    }

    @Override // com.disney.id.android.core.utilities.ServerTimeHolder
    public void recordServerTime(long serverEpochMillis) {
        long jElapsedRealtimeMillis = this.deviceClock.elapsedRealtimeMillis();
        if (confirmsCurrentProjection(serverEpochMillis, jElapsedRealtimeMillis)) {
            return;
        }
        Anchor anchor = new Anchor(serverEpochMillis, jElapsedRealtimeMillis, this.deviceClock.bootCount());
        this.anchor.set(anchor);
        this.unsecureStorage.put(ANCHOR_STORAGE_KEY, anchor, Anchor.class, null);
    }

    @Override // com.disney.id.android.core.utilities.ServerTimeHolder
    public void recordServerTimeFromHeader(@Nullable String dateHeaderValue, @Nullable String ageHeaderValue) {
        String string;
        Long longOrNull;
        Long httpDateMillis = parseHttpDateMillis(dateHeaderValue);
        if (httpDateMillis != null) {
            long jLongValue = httpDateMillis.longValue();
            long jLongValue2 = 0;
            if (ageHeaderValue != null && (string = StringsKt.trim(ageHeaderValue).toString()) != null && (longOrNull = StringsKt.toLongOrNull(string)) != null) {
                if (longOrNull.longValue() < 0) {
                    longOrNull = null;
                }
                if (longOrNull != null) {
                    jLongValue2 = longOrNull.longValue();
                }
            }
            recordServerTime(jLongValue + (jLongValue2 * 1000));
        }
    }
}
