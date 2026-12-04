package com.deploygate.sdk;

/* JADX INFO: compiled from: CustomLogConfiguration.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f16088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16089b;

    /* JADX INFO: compiled from: CustomLogConfiguration.java */
    public enum b {
        PRESERVE_BUFFER,
        DROP_BUFFER_BY_OLDEST
    }

    /* JADX INFO: compiled from: CustomLogConfiguration.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f16093a = b.DROP_BUFFER_BY_OLDEST;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f16094b = 150;

        public d a() {
            return new d(this.f16093a, this.f16094b);
        }
    }

    private d(b bVar, int i5) {
        this.f16088a = bVar;
        this.f16089b = i5;
    }
}
