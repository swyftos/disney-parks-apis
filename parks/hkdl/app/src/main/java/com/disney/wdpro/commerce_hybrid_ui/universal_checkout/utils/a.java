package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/a;", "", "<init>", "()V", "", "activityRequestCode", "a", "(I)I", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final a INSTANCE = new a();

    private a() {
    }

    public final int a(int activityRequestCode) {
        return 65535 & activityRequestCode;
    }
}
