package com.braze.triggers.events;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24920f;

    public d(String str) {
        this.f24919e = i.a(str);
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "iam_click";
    }

    public d(String str, String str2) {
        this.f24919e = i.a(str);
        this.f24920f = str2;
    }
}
