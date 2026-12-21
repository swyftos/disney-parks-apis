package com.google.gson.internal.sql;

import java.sql.Timestamp;
import java.util.Date;
import p165m6.w;

/* JADX INFO: compiled from: SqlTypesSupport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f32278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.gson.internal.bind.a.b<? extends Date> f32279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.gson.internal.bind.a.b<? extends Date> f32280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f32281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w f32282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w f32283f;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SqlTypesSupport.java */
    class C0310a extends com.google.gson.internal.bind.a.b<java.sql.Date> {
        C0310a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.a.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public java.sql.Date d(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* JADX INFO: compiled from: SqlTypesSupport.java */
    class b extends com.google.gson.internal.bind.a.b<Timestamp> {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.gson.internal.bind.a.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp d(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f32278a = z10;
        if (z10) {
            f32279b = new C0310a(java.sql.Date.class);
            f32280c = new b(Timestamp.class);
            f32281d = SqlDateTypeAdapter.f32272b;
            f32282e = SqlTimeTypeAdapter.f32274b;
            f32283f = SqlTimestampTypeAdapter.f32276b;
            return;
        }
        f32279b = null;
        f32280c = null;
        f32281d = null;
        f32282e = null;
        f32283f = null;
    }
}
