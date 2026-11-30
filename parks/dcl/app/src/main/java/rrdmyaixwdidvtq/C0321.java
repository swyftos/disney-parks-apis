package rrdmyaixwdidvtq;

import com.inmobile.InMobileException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ΰνΰννΰν, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/inmobile/sse/datacollection/providers/InMobileCollectionError;", "Lcom/inmobile/sse/datacollection/providers/CollectionResult;", "exception", "Lcom/inmobile/InMobileException;", "(Lcom/inmobile/InMobileException;)V", "getException", "()Lcom/inmobile/InMobileException;", "toString", "", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class C0321 implements InterfaceC0297 {

    /* JADX INFO: renamed from: ѵ04750475ѵ0475ѵ0475, reason: contains not printable characters */
    public static int f28900475047504750475 = 49;

    /* JADX INFO: renamed from: ѵѵ047504750475ѵ0475, reason: contains not printable characters */
    public static int f28910475047504750475 = 2;

    /* JADX INFO: renamed from: ѵѵѵ04750475ѵ0475, reason: contains not printable characters */
    public static int f2892047504750475 = 0;

    /* JADX INFO: renamed from: ѵѵѵѵѵ04750475, reason: contains not printable characters */
    public static int f289304750475 = 1;

    /* JADX INFO: renamed from: СС042104210421С0421, reason: contains not printable characters */
    private final InMobileException f28940421042104210421;

    public C0321(InMobileException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.f28940421042104210421 = exception;
    }

    /* JADX INFO: renamed from: ѵ0475047504750475ѵ0475, reason: contains not printable characters */
    public static int m941004750475047504750475() {
        return 50;
    }

    /* JADX INFO: renamed from: ѵ0475ѵ04750475ѵ0475, reason: contains not printable characters */
    public static int m94110475047504750475() {
        return 1;
    }

    public String toString() {
        int i = f28900475047504750475;
        int i2 = f289304750475;
        int i3 = f28910475047504750475;
        int i4 = ((i + i2) * i) % i3;
        int i5 = f2892047504750475;
        if (i4 != i5) {
            if (((i2 + i) * i) % i3 != i5) {
                f28900475047504750475 = m941004750475047504750475();
                f2892047504750475 = m941004750475047504750475();
            }
            f28900475047504750475 = 42;
            f2892047504750475 = m941004750475047504750475();
        }
        return this.f28940421042104210421.toString();
    }

    /* JADX INFO: renamed from: УУУ0423У04230423, reason: contains not printable characters */
    public final InMobileException m9412042304230423() {
        InMobileException inMobileException = this.f28940421042104210421;
        int iM94110475047504750475 = f28900475047504750475 + m94110475047504750475();
        int i = f28900475047504750475;
        int i2 = f28910475047504750475;
        int i3 = (iM94110475047504750475 * i) % i2;
        int i4 = f2892047504750475;
        if ((i * (f289304750475 + i)) % i2 != 0) {
            f28900475047504750475 = 20;
            f2892047504750475 = m941004750475047504750475();
        }
        if (i3 != i4) {
            f28900475047504750475 = 55;
            f2892047504750475 = m941004750475047504750475();
        }
        return inMobileException;
    }
}
