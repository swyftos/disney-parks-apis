package com.deploygate.sdk;

/* JADX INFO: compiled from: CustomLogConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f25566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25567b;

    /* JADX INFO: compiled from: CustomLogConfiguration.java */
    public enum b {
        PRESERVE_BUFFER,
        DROP_BUFFER_BY_OLDEST
    }

    /* JADX INFO: compiled from: CustomLogConfiguration.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f25571a = b.DROP_BUFFER_BY_OLDEST;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f25572b = 150;

        public d a() {
            return new d(this.f25571a, this.f25572b);
        }
    }

    private d(b bVar, int i10) {
        this.f25566a = bVar;
        this.f25567b = i10;
    }
}
