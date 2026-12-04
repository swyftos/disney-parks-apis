package com.braze.triggers.events;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f15441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f15442f;

    public d(String str) {
        this.f15441e = i.a(str);
    }

    @Override // com.braze.triggers.events.b
    public final String a() {
        return "iam_click";
    }

    public d(String str, String str2) {
        this.f15441e = i.a(str);
        this.f15442f = str2;
    }
}
