package com.allegion.accesssdk.models;

import com.allegion.accesssdk.interfaces.DeviceSearchDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/allegion/accesssdk/models/DeviceSearchContext;", "", "searchDurationSeconds", "", "delegate", "Lcom/allegion/accesssdk/interfaces/DeviceSearchDelegate;", "(ILcom/allegion/accesssdk/interfaces/DeviceSearchDelegate;)V", "getDelegate", "()Lcom/allegion/accesssdk/interfaces/DeviceSearchDelegate;", "getSearchDurationSeconds", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeviceSearchContext {

    @NotNull
    private final DeviceSearchDelegate delegate;
    private final int searchDurationSeconds;

    public static /* synthetic */ DeviceSearchContext copy$default(DeviceSearchContext deviceSearchContext, int i, DeviceSearchDelegate deviceSearchDelegate, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = deviceSearchContext.searchDurationSeconds;
        }
        if ((i2 & 2) != 0) {
            deviceSearchDelegate = deviceSearchContext.delegate;
        }
        return deviceSearchContext.copy(i, deviceSearchDelegate);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSearchDurationSeconds() {
        return this.searchDurationSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeviceSearchDelegate getDelegate() {
        return this.delegate;
    }

    @NotNull
    public final DeviceSearchContext copy(int searchDurationSeconds, @NotNull DeviceSearchDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new DeviceSearchContext(searchDurationSeconds, delegate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceSearchContext)) {
            return false;
        }
        DeviceSearchContext deviceSearchContext = (DeviceSearchContext) other;
        return this.searchDurationSeconds == deviceSearchContext.searchDurationSeconds && Intrinsics.areEqual(this.delegate, deviceSearchContext.delegate);
    }

    public int hashCode() {
        return (Integer.hashCode(this.searchDurationSeconds) * 31) + this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return "DeviceSearchContext(searchDurationSeconds=" + this.searchDurationSeconds + ", delegate=" + this.delegate + ")";
    }

    public DeviceSearchContext(int i, @NotNull DeviceSearchDelegate deviceSearchDelegate) {
        Intrinsics.checkNotNullParameter(deviceSearchDelegate, "delegate");
        this.searchDurationSeconds = i;
        this.delegate = deviceSearchDelegate;
    }

    @NotNull
    public final DeviceSearchDelegate getDelegate() {
        return this.delegate;
    }

    public final int getSearchDurationSeconds() {
        return this.searchDurationSeconds;
    }
}
