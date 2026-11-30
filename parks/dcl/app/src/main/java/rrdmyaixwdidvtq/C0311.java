package rrdmyaixwdidvtq;

import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰνννΰν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/LackingDisclosure;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "disclosure", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "(Lcom/inmobile/MMEConstants$DISCLOSURES;)V", "getDisclosure", "()Lcom/inmobile/MMEConstants$DISCLOSURES;", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0311 implements InterfaceC0297 {

    /* JADX INFO: renamed from: ѵ04750475ѵѵ04750475, reason: contains not printable characters */
    public static int f28220475047504750475 = 1;

    /* JADX INFO: renamed from: ѵ0475ѵѵѵ04750475, reason: contains not printable characters */
    public static int f2823047504750475 = 95;

    /* JADX INFO: renamed from: ѵѵ0475ѵѵ04750475, reason: contains not printable characters */
    public static int f2824047504750475 = 0;

    /* JADX INFO: renamed from: ѵѵѵ0475ѵ04750475, reason: contains not printable characters */
    public static int f2825047504750475 = 2;

    /* JADX INFO: renamed from: С0421042104210421С0421, reason: contains not printable characters */
    private final MMEConstants.DISCLOSURES f282604210421042104210421;

    public C0311(MMEConstants.DISCLOSURES disclosure) {
        Intrinsics.checkNotNullParameter(disclosure, "disclosure");
        this.f282604210421042104210421 = disclosure;
    }

    /* JADX INFO: renamed from: ѵ0475ѵ0475ѵ04750475, reason: contains not printable characters */
    public static int m93700475047504750475() {
        return 3;
    }

    /* JADX INFO: renamed from: ѵѵ04750475ѵ04750475, reason: contains not printable characters */
    public static int m93710475047504750475() {
        return 1;
    }

    public String toString() {
        int i = f2823047504750475;
        if ((i * (f28220475047504750475 + i)) % f2825047504750475 != 0) {
            f2823047504750475 = 47;
            f2824047504750475 = m93700475047504750475();
        }
        MMEConstants.DISCLOSURES disclosures = this.f282604210421042104210421;
        int i2 = f2823047504750475;
        if ((i2 * (m93710475047504750475() + i2)) % f2825047504750475 != 0) {
            f2823047504750475 = m93700475047504750475();
            f2824047504750475 = 66;
        }
        return "Disclosure required: " + disclosures;
    }

    /* JADX INFO: renamed from: У0423У0423У04230423, reason: contains not printable characters */
    public final MMEConstants.DISCLOSURES m93720423042304230423() {
        int i = f2823047504750475;
        int i2 = f28220475047504750475;
        int i3 = (i + i2) * i;
        int i4 = f2825047504750475;
        if (i3 % i4 != f2824047504750475) {
            f2823047504750475 = 19;
            f2824047504750475 = 32;
            if ((19 * (i2 + 19)) % i4 != 0) {
                f2823047504750475 = m93700475047504750475();
                f2824047504750475 = 33;
            }
        }
        return this.f282604210421042104210421;
    }
}
