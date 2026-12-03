package p014c2;

import Rb.a;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p009b2.c;

/* JADX INFO: compiled from: WebViewProviderAdapter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WebViewProviderBoundaryInterface f13760a;

    public h(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f13760a = webViewProviderBoundaryInterface;
    }

    public void a(long j5, c.b bVar) {
        this.f13760a.insertVisualStateCallback(j5, a.c(new d(bVar)));
    }
}
