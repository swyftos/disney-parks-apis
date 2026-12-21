package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.inmobile.InMobileException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνΰννΰν, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/InMobileCollectionError;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "exception", "Lcom/inmobile/InMobileException;", "(Lcom/inmobile/InMobileException;)V", "getException", "()Lcom/inmobile/InMobileException;", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0088 implements InterfaceC0064 {

    /* JADX INFO: renamed from: ѵ04750475ѵ0475ѵ0475, reason: contains not printable characters */
    public static int f2270475047504750475 = 49;

    /* JADX INFO: renamed from: ѵѵ047504750475ѵ0475, reason: contains not printable characters */
    public static int f2280475047504750475 = 2;

    /* JADX INFO: renamed from: ѵѵѵ04750475ѵ0475, reason: contains not printable characters */
    public static int f229047504750475 = 0;

    /* JADX INFO: renamed from: ѵѵѵѵѵ04750475, reason: contains not printable characters */
    public static int f23004750475 = 1;

    /* JADX INFO: renamed from: СС042104210421С0421, reason: contains not printable characters */
    private final InMobileException f2310421042104210421;

    public C0088(InMobileException inMobileException) {
        Intrinsics.checkNotNullParameter(inMobileException, "exception");
        this.f2310421042104210421 = inMobileException;
    }

    /* JADX INFO: renamed from: ѵ0475047504750475ѵ0475, reason: contains not printable characters */
    public static int m208004750475047504750475() {
        return 50;
    }

    /* JADX INFO: renamed from: ѵ0475ѵ04750475ѵ0475, reason: contains not printable characters */
    public static int m20810475047504750475() {
        return 1;
    }

    public String toString() {
        int i = f2270475047504750475;
        int i2 = f23004750475;
        int i3 = f2280475047504750475;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f229047504750475;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f2270475047504750475 = m208004750475047504750475();
                f229047504750475 = m208004750475047504750475();
            }
            f2270475047504750475 = 42;
            f229047504750475 = m208004750475047504750475();
        }
        return this.f2310421042104210421.toString();
    }

    /* JADX INFO: renamed from: УУУ0423У04230423, reason: contains not printable characters */
    public final InMobileException m2082042304230423() {
        InMobileException inMobileException = this.f2310421042104210421;
        int iM20810475047504750475 = f2270475047504750475 + m20810475047504750475();
        int i = f2270475047504750475;
        int i2 = f2280475047504750475;
        int i3 = (iM20810475047504750475 * i) % i2;
        int i4 = f229047504750475;
        if ((i * (f23004750475 + i)) % i2 != 0) {
            f2270475047504750475 = 20;
            f229047504750475 = m208004750475047504750475();
        }
        if (i3 != i4) {
            f2270475047504750475 = 55;
            f229047504750475 = m208004750475047504750475();
        }
        return inMobileException;
    }
}
