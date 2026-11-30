package b8;

import e6.w;
import j7.r;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public interface b {
    void a(int i, int i2, r rVar) throws IOException;

    void endMasterElement(int i) throws w;

    void floatElement(int i, double d) throws w;

    int getElementType(int i);

    void integerElement(int i, long j) throws w;

    boolean isLevel1Element(int i);

    void startMasterElement(int i, long j, long j2) throws w;

    void stringElement(int i, String str) throws w;
}
