package com.disney.wdpro.glimmer.action.actions;

import com.disney.wdpro.glimmer.action.GlimmerAction;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RouteWithURLAction implements GlimmerAction {
    private final boolean isNavigateToHomeTab(String str) {
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "tabbar?path=", false, 2, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0009, code lost:
    
        r4 = new org.json.JSONObject(r4).getString("url");
     */
    @Override // com.disney.wdpro.glimmer.action.GlimmerAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAction(java.lang.String r4, com.disney.wdpro.glimmer.action.listener.GlimmerListener r5) throws org.json.JSONException {
        /*
            r3 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 != 0) goto L9
            goto L55
        L9:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r4)
            java.lang.String r4 = "url"
            java.lang.String r4 = r0.getString(r4)
            if (r4 == 0) goto L55
            int r0 = r4.length()
            if (r0 != 0) goto L1e
            goto L55
        L1e:
            android.content.Intent r0 = new android.content.Intent
            androidx.fragment.app.FragmentActivity r1 = r5.getGlimmerActivity()
            java.lang.Class<com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity> r2 = com.disney.wdpro.shdr.deeplink.DeepLinkDispatcherActivity.class
            r0.<init>(r1, r2)
            java.lang.String r1 = "UTF-8"
            java.lang.String r4 = java.net.URLDecoder.decode(r4, r1)     // Catch: java.io.UnsupportedEncodingException -> L31
            goto L35
        L31:
            r1 = move-exception
            r1.printStackTrace()
        L35:
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 != 0) goto L55
            android.net.Uri r1 = android.net.Uri.parse(r4)
            r0.setData(r1)
            androidx.fragment.app.FragmentActivity r5 = r5.getGlimmerActivity()
            r5.startActivity(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            boolean r3 = r3.isNavigateToHomeTab(r4)
            if (r3 == 0) goto L55
            r5.finish()
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.glimmer.action.actions.RouteWithURLAction.onAction(java.lang.String, com.disney.wdpro.glimmer.action.listener.GlimmerListener):void");
    }
}
