package com.onetrust.otpublishers.headless.UI.fragment;

import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class s1 extends Lambda implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ r1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(r1 r1Var) {
        super(2);
        this.a = r1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.a.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(str, DistributedTracing.NR_ID_ATTRIBUTE);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.b;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(str, zBooleanValue);
        }
        bVar.l.add(str);
        String strC = bVar.j.c(str);
        if (strC != null) {
        }
        bVar.H();
        if (zBooleanValue) {
            bVar.L();
        } else {
            bVar.r.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
