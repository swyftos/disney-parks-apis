package p017b2;

import Rb.a;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p003a2.c;

/* JADX INFO: compiled from: WebViewProviderAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WebViewProviderBoundaryInterface f22643a;

    public h(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f22643a = webViewProviderBoundaryInterface;
    }

    public void a(long j10, c.b bVar) {
        this.f22643a.insertVisualStateCallback(j10, a.c(new d(bVar)));
    }
}
