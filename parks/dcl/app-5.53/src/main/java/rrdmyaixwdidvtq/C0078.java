package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.MMEConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰΰνννΰν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/LackingDisclosure;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "disclosure", "Lcom/inmobile/MMEConstants$DISCLOSURES;", "(Lcom/inmobile/MMEConstants$DISCLOSURES;)V", "getDisclosure", "()Lcom/inmobile/MMEConstants$DISCLOSURES;", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0078 implements InterfaceC0064 {

    /* JADX INFO: renamed from: ѵ04750475ѵѵ04750475, reason: contains not printable characters */
    public static int f1590475047504750475 = 1;

    /* JADX INFO: renamed from: ѵ0475ѵѵѵ04750475, reason: contains not printable characters */
    public static int f160047504750475 = 95;

    /* JADX INFO: renamed from: ѵѵ0475ѵѵ04750475, reason: contains not printable characters */
    public static int f161047504750475 = 0;

    /* JADX INFO: renamed from: ѵѵѵ0475ѵ04750475, reason: contains not printable characters */
    public static int f162047504750475 = 2;

    /* JADX INFO: renamed from: С0421042104210421С0421, reason: contains not printable characters */
    private final MMEConstants.DISCLOSURES f16304210421042104210421;

    public C0078(MMEConstants.DISCLOSURES disclosures) {
        Intrinsics.checkNotNullParameter(disclosures, "disclosure");
        this.f16304210421042104210421 = disclosures;
    }

    /* JADX INFO: renamed from: ѵ0475ѵ0475ѵ04750475, reason: contains not printable characters */
    public static int m20400475047504750475() {
        return 3;
    }

    /* JADX INFO: renamed from: ѵѵ04750475ѵ04750475, reason: contains not printable characters */
    public static int m20410475047504750475() {
        return 1;
    }

    public String toString() {
        int i = f160047504750475;
        if ((i * (f1590475047504750475 + i)) % f162047504750475 != 0) {
            f160047504750475 = 47;
            f161047504750475 = m20400475047504750475();
        }
        MMEConstants.DISCLOSURES disclosures = this.f16304210421042104210421;
        int i2 = f160047504750475;
        if ((i2 * (m20410475047504750475() + i2)) % f162047504750475 != 0) {
            f160047504750475 = m20400475047504750475();
            f161047504750475 = 66;
        }
        return "Disclosure required: " + disclosures;
    }

    /* JADX INFO: renamed from: У0423У0423У04230423, reason: contains not printable characters */
    public final MMEConstants.DISCLOSURES m20420423042304230423() {
        int i = f160047504750475;
        int i2 = f1590475047504750475;
        int i3 = (i + i2) * i;
        int i4 = f162047504750475;
        if (i3 % i4 != f161047504750475) {
            f160047504750475 = 19;
            f161047504750475 = 32;
            if ((19 * (i2 + 19)) % i4 != 0) {
                f160047504750475 = m20400475047504750475();
                f161047504750475 = 33;
            }
        }
        return this.f16304210421042104210421;
    }
}
