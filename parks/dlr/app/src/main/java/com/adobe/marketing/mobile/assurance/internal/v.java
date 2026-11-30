package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
class v implements q {
    private x a = null;
    private d b;

    class a implements d {
        a() {
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.v.d
        public void a(Bitmap bitmap) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
            v.this.j(byteArrayOutputStream);
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ d b;

        b(Activity activity, d dVar) {
            this.a = activity;
            this.b = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            View rootView = this.a.getWindow().getDecorView().getRootView();
            rootView.setDrawingCacheEnabled(true);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rootView.getDrawingCache());
            rootView.setDrawingCacheEnabled(false);
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(bitmapCreateBitmap);
            }
        }
    }

    class c implements com.adobe.marketing.mobile.assurance.internal.b.InterfaceC0023b {
        c() {
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.b.InterfaceC0023b
        public void a(String str) {
            HashMap map = new HashMap();
            map.put("blobId", "");
            map.put("error", str);
            k kVar = new k("blob", map);
            String str2 = String.format("Error while taking screenshot - Description: %s", str);
            ld.t.b("Assurance", "AssurancePluginScreenshot", str2, new Object[0]);
            if (v.this.a != null) {
                v.this.a.o(j.LOW, str2);
                v.this.a.u(kVar);
            }
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.b.InterfaceC0023b
        public void b(String str) {
            HashMap map = new HashMap();
            map.put("blobId", str);
            map.put("mimeType", "image/png");
            k kVar = new k("blob", map);
            if (v.this.a == null) {
                ld.t.f("Assurance", "AssurancePluginScreenshot", "Assurance Session instance is null for AssurancePluginScreenshot, Cannot send the screenshot event.", new Object[0]);
            } else {
                v.this.a.o(j.LOW, "Screenshot taken");
                v.this.a.u(kVar);
            }
        }
    }

    interface d {
        void a(Bitmap bitmap);
    }

    v() {
    }

    private void i(d dVar) {
        if (this.a == null) {
            ld.t.b("Assurance", "AssurancePluginScreenshot", "Unable to take screenshot, Assurance session instance unavailable.", new Object[0]);
            return;
        }
        Activity activityC = ld.k0.f().a().c();
        if (activityC != null) {
            activityC.runOnUiThread(new b(activityC, dVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(ByteArrayOutputStream byteArrayOutputStream) {
        if (this.a == null) {
            ld.t.b("Assurance", "AssurancePluginScreenshot", "Unable to send screenshot, Assurance session instance unavailable", new Object[0]);
        } else {
            com.adobe.marketing.mobile.assurance.internal.b.c(byteArrayOutputStream.toByteArray(), "image/jpeg", this.a, new c());
        }
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void a() {
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void b() {
        this.a = null;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String c() {
        return "screenshot";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void d(x xVar) {
        this.a = xVar;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public String e() {
        return "com.adobe.griffon.mobile";
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void f(int i) {
        this.b = null;
    }

    @Override // com.adobe.marketing.mobile.assurance.internal.q
    public void onEventReceived(k kVar) {
        a aVar = new a();
        this.b = aVar;
        i(aVar);
    }
}
