package com.onetrust.otpublishers.headless.cmp.api;

import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.json.JSONArray;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class j extends Lambda implements Function0<Unit> {
    public final /* synthetic */ b l;
    public final /* synthetic */ String p;
    public final /* synthetic */ OTPublishersHeadlessSDK q;
    public final /* synthetic */ OTCallback r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, String str, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, OTCallback oTCallback) {
        super(0);
        this.l = bVar;
        this.p = str;
        this.q = oTPublishersHeadlessSDK;
        this.r = oTCallback;
    }

    public final Object invoke() {
        JSONArray jSONArray = new JSONArray();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        kotlinx.coroutines.i.d(q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.b())), g1.a(), (r0) null, new i(this.l, this.p, this.q, jSONArray, booleanRef, this.r, null), 2, (Object) null);
        return Unit.INSTANCE;
    }
}
