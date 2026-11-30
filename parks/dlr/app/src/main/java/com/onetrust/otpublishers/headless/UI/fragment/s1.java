package com.onetrust.otpublishers.headless.UI.fragment;

import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class s1 extends Lambda implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ r1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(r1 r1Var) {
        super(2);
        this.l = r1Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(str, "id");
        com.onetrust.otpublishers.headless.UI.viewmodel.b bVar = (com.onetrust.otpublishers.headless.UI.viewmodel.b) this.l.b.getValue();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(str, "id");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = bVar.c;
        if (oTPublishersHeadlessSDK != null) {
            oTPublishersHeadlessSDK.updateSDKConsentStatus(str, zBooleanValue);
        }
        bVar.m.add(str);
        String strC = bVar.k.c(str);
        if (strC != null) {
        }
        bVar.u();
        if (zBooleanValue) {
            bVar.y();
        } else {
            bVar.s.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }
}
