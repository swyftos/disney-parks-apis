package br;

import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0012"}, d2 = {"Lbr/f;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/m0;", "Lcr/a;", "F", "()Landroidx/lifecycle/m0;", "", "facilityId", "confirmationNumber", "", "G", "(Ljava/lang/String;Ljava/lang/String;)V", "E", "()V", "Laq/a;", "stateLiveData", "Laq/a;", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f extends r1 {
    private String confirmationNumber;
    private String facilityId;
    private final aq.a<cr.a> stateLiveData;

    public final void E() {
        if (StringsKt.isBlank(this.facilityId) || StringsKt.isBlank(this.confirmationNumber)) {
            return;
        }
        new iq.a.C0088a(null, null, this.facilityId, this.confirmationNumber, 3, null);
        throw null;
    }

    public final m0<cr.a> F() {
        return this.stateLiveData;
    }

    public final void G(String facilityId, String confirmationNumber) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        this.facilityId = facilityId;
        this.confirmationNumber = confirmationNumber;
        throw null;
    }
}
