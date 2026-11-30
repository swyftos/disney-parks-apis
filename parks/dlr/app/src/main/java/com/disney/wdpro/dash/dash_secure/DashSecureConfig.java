package com.disney.wdpro.dash.dash_secure;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dash.dash_secure.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/dash/dash_secure/e;", "", "", "databaseName", "", "Lcom/disney/wdpro/dash/couchbase/i;", "channels", "", "privateDatabaseEnabled", "<init>", "(Ljava/lang/String;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ljava/util/List;", "a", "()Ljava/util/List;", "Z", "c", "()Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DashSecureConfig {

    @NotNull
    private final List<com.disney.wdpro.dash.couchbase.i> channels;

    @NotNull
    private final String databaseName;
    private final boolean privateDatabaseEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public DashSecureConfig(@NotNull String str, @NotNull List<? extends com.disney.wdpro.dash.couchbase.i> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "databaseName");
        Intrinsics.checkNotNullParameter(list, "channels");
        this.databaseName = str;
        this.channels = list;
        this.privateDatabaseEnabled = z;
    }

    @NotNull
    public final List<com.disney.wdpro.dash.couchbase.i> a() {
        return this.channels;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDatabaseName() {
        return this.databaseName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPrivateDatabaseEnabled() {
        return this.privateDatabaseEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DashSecureConfig)) {
            return false;
        }
        DashSecureConfig dashSecureConfig = (DashSecureConfig) other;
        return Intrinsics.areEqual(this.databaseName, dashSecureConfig.databaseName) && Intrinsics.areEqual(this.channels, dashSecureConfig.channels) && this.privateDatabaseEnabled == dashSecureConfig.privateDatabaseEnabled;
    }

    public int hashCode() {
        return (((this.databaseName.hashCode() * 31) + this.channels.hashCode()) * 31) + Boolean.hashCode(this.privateDatabaseEnabled);
    }

    @NotNull
    public String toString() {
        return "DashSecureConfig(databaseName=" + this.databaseName + ", channels=" + this.channels + ", privateDatabaseEnabled=" + this.privateDatabaseEnabled + ")";
    }
}
