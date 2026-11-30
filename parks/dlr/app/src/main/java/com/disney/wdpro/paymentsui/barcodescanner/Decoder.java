package com.disney.wdpro.paymentsui.barcodescanner;

import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.p;
import com.google.zxing.r;
import com.google.zxing.t;
import com.google.zxing.u;
import id0.m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class Decoder implements u {
    private List<t> possibleResultPoints = new ArrayList();
    private p reader;

    public Decoder(p pVar) {
        this.reader = pVar;
    }

    public r decode(j jVar) {
        return decode(toBitmap(jVar));
    }

    public void foundPossibleResultPoint(t tVar) {
        this.possibleResultPoints.add(tVar);
    }

    public List<t> getPossibleResultPoints() {
        return new ArrayList(this.possibleResultPoints);
    }

    protected p getReader() {
        return this.reader;
    }

    protected com.google.zxing.c toBitmap(j jVar) {
        return new com.google.zxing.c(new m(jVar));
    }

    protected r decode(com.google.zxing.c cVar) {
        this.possibleResultPoints.clear();
        try {
            k kVar = this.reader;
            return kVar instanceof k ? kVar.d(cVar) : kVar.b(cVar);
        } catch (Exception unused) {
            return null;
        } finally {
            this.reader.reset();
        }
    }
}
