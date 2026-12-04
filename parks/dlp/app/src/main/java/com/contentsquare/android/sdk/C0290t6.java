package com.contentsquare.android.sdk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0290t6 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ C0201k6 a;
    public final /* synthetic */ F5.b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0290t6(C0201k6 c0201k6, F5.b bVar) {
        super(1);
        this.a = c0201k6;
        this.b = bVar;
    }

    public final Object invoke(Object obj) {
        Y5 y5 = null;
        if (((Boolean) obj).booleanValue()) {
            Y5 y6 = this.a.a;
            if (y6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                y5 = y6;
            }
            F5 f5 = y5.g;
            F5.b bVar = this.b;
            synchronized (f5) {
                f5.a.add(bVar);
            }
        } else {
            Y5 y7 = this.a.a;
            if (y7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                y5 = y7;
            }
            y5.g.a(this.b);
        }
        return Unit.INSTANCE;
    }
}
