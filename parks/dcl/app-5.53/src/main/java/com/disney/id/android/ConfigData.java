package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneIDSCALPBundle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/ConfigData;", "", "", "bundleVersion", "bundlerURL", "", "previousState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBundleVersion", "getBundlerURL", "Z", "getPreviousState", "()Z", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ConfigData {
    private final String bundleVersion;
    private final String bundlerURL;
    private final boolean previousState;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) other;
        return Intrinsics.areEqual(this.bundleVersion, configData.bundleVersion) && Intrinsics.areEqual(this.bundlerURL, configData.bundlerURL) && this.previousState == configData.previousState;
    }

    public int hashCode() {
        return (((this.bundleVersion.hashCode() * 31) + this.bundlerURL.hashCode()) * 31) + Boolean.hashCode(this.previousState);
    }

    public String toString() {
        return "ConfigData(bundleVersion=" + this.bundleVersion + ", bundlerURL=" + this.bundlerURL + ", previousState=" + this.previousState + ")";
    }

    public ConfigData(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "bundleVersion");
        Intrinsics.checkNotNullParameter(str2, "bundlerURL");
        this.bundleVersion = str;
        this.bundlerURL = str2;
        this.previousState = z;
    }

    public final String getBundleVersion() {
        return this.bundleVersion;
    }

    public final String getBundlerURL() {
        return this.bundlerURL;
    }

    public final boolean getPreviousState() {
        return this.previousState;
    }
}
