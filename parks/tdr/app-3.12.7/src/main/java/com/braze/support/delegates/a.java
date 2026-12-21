package com.braze.support.delegates;

import Qa.m;
import com.braze.support.BrazeLogger;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.properties.d;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f24842a;

    public static final String a(Object obj, m mVar) {
        return "Cannot assign " + obj + " to only-set-once property " + mVar.getName();
    }

    @Override // p144kotlin.properties.d, p144kotlin.properties.c
    public final Object getValue(Object thisRef, m property) {
        C4448t.f(thisRef, "thisRef");
        C4448t.f(property, "property");
        return this.f24842a;
    }

    @Override // p144kotlin.properties.d
    public final void setValue(Object thisRef, final m property, final Object obj) {
        C4448t.f(thisRef, "thisRef");
        C4448t.f(property, "property");
        Object obj2 = this.f24842a;
        if (obj2 == null) {
            this.f24842a = obj;
        } else {
            if (C4448t.a(obj2, obj)) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: c3.a
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.support.delegates.a.a(obj, property);
                }
            }, 7, (Object) null);
        }
    }
}
