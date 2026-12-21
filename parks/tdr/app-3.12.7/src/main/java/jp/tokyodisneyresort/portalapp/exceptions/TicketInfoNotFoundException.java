package jp.tokyodisneyresort.portalapp.exceptions;

import java.util.List;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketInfoNotFoundException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u000b\u0018\u00002\u00060\u0001j\u0002`\u0002B'\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0011"}, d2 = {"Ljp/tokyodisneyresort/portalapp/exceptions/TicketInfoNotFoundException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "", "missingTicketEncryptNos", "", "returnedTicketEncryptNos", "<init>", "(Ljava/util/List;Ljava/util/Set;)V", "a", "Ljava/util/List;", "getMissingTicketEncryptNos", "()Ljava/util/List;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketInfoNotFoundException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<String> missingTicketEncryptNos;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Set<String> returnedTicketEncryptNos;

    /* JADX WARN: Multi-variable type inference failed */
    public TicketInfoNotFoundException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Set<String> a() {
        return this.returnedTicketEncryptNos;
    }

    public /* synthetic */ TicketInfoNotFoundException(List list, Set set, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? C4423q.k() : list, (i10 & 2) != 0 ? U.d() : set);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TicketInfoNotFoundException(List<String> missingTicketEncryptNos, Set<String> returnedTicketEncryptNos) {
        List<String> list;
        String str;
        C4448t.f(missingTicketEncryptNos, "missingTicketEncryptNos");
        C4448t.f(returnedTicketEncryptNos, "returnedTicketEncryptNos");
        if (missingTicketEncryptNos.isEmpty()) {
            str = "TicketInfo Not Found";
            list = missingTicketEncryptNos;
        } else {
            list = missingTicketEncryptNos;
            str = "TicketInfo Not Found: " + C4423q.v0(list, null, null, null, 0, null, null, 63, null);
        }
        super(str);
        this.missingTicketEncryptNos = list;
        this.returnedTicketEncryptNos = returnedTicketEncryptNos;
    }
}
