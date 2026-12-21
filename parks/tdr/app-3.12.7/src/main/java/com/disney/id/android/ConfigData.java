package com.disney.id.android;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: com.disney.id.android.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: OneIDSCALPBundle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/id/android/e;", "", "", "useVersion", "bundlerURL", "", "previousState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Z", "()Z", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class ConfigData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String useVersion;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String bundlerURL;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean previousState;

    public ConfigData(String useVersion, String bundlerURL, boolean z10) {
        C4448t.f(useVersion, "useVersion");
        C4448t.f(bundlerURL, "bundlerURL");
        this.useVersion = useVersion;
        this.bundlerURL = bundlerURL;
        this.previousState = z10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBundlerURL() {
        return this.bundlerURL;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getPreviousState() {
        return this.previousState;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getUseVersion() {
        return this.useVersion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) other;
        return C4448t.a(this.useVersion, configData.useVersion) && C4448t.a(this.bundlerURL, configData.bundlerURL) && this.previousState == configData.previousState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((this.useVersion.hashCode() * 31) + this.bundlerURL.hashCode()) * 31;
        boolean z10 = this.previousState;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode + r10;
    }

    public String toString() {
        return "ConfigData(useVersion=" + this.useVersion + ", bundlerURL=" + this.bundlerURL + ", previousState=" + this.previousState + ")";
    }
}
