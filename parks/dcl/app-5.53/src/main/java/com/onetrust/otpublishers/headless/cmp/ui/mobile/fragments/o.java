package com.onetrust.otpublishers.headless.cmp.ui.mobile.fragments;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class o extends Lambda implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ n a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(n nVar) {
        super(2);
        this.a = nVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b bVar = (com.onetrust.otpublishers.headless.cmp.ui.mobile.viewmodel.b) this.a.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.b;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(str, zBooleanValue);
        }
        bVar.l.add(str);
        String strA = bVar.j.a(str);
        if (strA != null) {
        }
        bVar.b();
        if (zBooleanValue) {
            bVar.f();
        } else {
            bVar.r.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
