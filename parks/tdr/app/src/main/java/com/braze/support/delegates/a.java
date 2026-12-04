package com.braze.support.delegates;

import Qa.m;
import com.braze.support.BrazeLogger;
import kotlin.jvm.internal.t;
import kotlin.properties.d;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15364a;

    public static final String a(Object obj, m mVar) {
        return "Cannot assign " + obj + " to only-set-once property " + mVar.getName();
    }

    public final Object getValue(Object obj, m mVar) {
        t.f(obj, "thisRef");
        t.f(mVar, "property");
        return this.f15364a;
    }

    public final void setValue(Object obj, final m mVar, final Object obj2) {
        t.f(obj, "thisRef");
        t.f(mVar, "property");
        Object obj3 = this.f15364a;
        if (obj3 == null) {
            this.f15364a = obj2;
        } else {
            if (t.a(obj3, obj2)) {
                return;
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: d3.a
                public final Object invoke() {
                    return com.braze.support.delegates.a.a(obj2, mVar);
                }
            }, 7, (Object) null);
        }
    }
}
