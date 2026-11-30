package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class d0 extends s {
    public d0() {
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) throws IOException {
        pVar.a(48);
        pVar.a(BmTrackAnimation.TRACK_MOVE_FORWARD);
        Enumeration enumerationElements = this.a.elements();
        while (enumerationElements.hasMoreElements()) {
            pVar.a((d) enumerationElements.nextElement());
        }
        pVar.a(0);
        pVar.a(0);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() throws IOException {
        Enumeration enumerationElements = this.a.elements();
        int iE = 0;
        while (enumerationElements.hasMoreElements()) {
            iE += ((d) enumerationElements.nextElement()).c().e();
        }
        return iE + 4;
    }

    public d0(e eVar) {
        super(eVar);
    }
}
