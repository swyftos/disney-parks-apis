package com.snap.camerakit.internal;

import com.looksery.sdk.io.LensCoreResources;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mk5 extends ec2 implements hc {
    public final /* synthetic */ tn1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk5(tn1 tn1Var) {
        super(0);
        this.b = tn1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Closeable closeableChainResolverForScheme = LensCoreResources.chainResolverForScheme("content", this.b, LensCoreResources.Chaining.HEAD);
        vc0.i(closeableChainResolverForScheme, "chainResolverForScheme(\n…s.Chaining.HEAD\n        )");
        return closeableChainResolverForScheme;
    }
}
