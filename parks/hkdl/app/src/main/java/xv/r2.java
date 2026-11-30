package xv;

import com.disney.wdpro.park.model.ContactUsValidator;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class r2 implements dl0.e<ContactUsValidator> {
    private final c2 module;

    private r2(c2 c2Var) {
        this.module = c2Var;
    }

    public static r2 a(c2 c2Var) {
        return new r2(c2Var);
    }

    public static ContactUsValidator c(c2 c2Var) {
        return (ContactUsValidator) dl0.i.e(c2Var.o());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ContactUsValidator get() {
        return c(this.module);
    }
}
