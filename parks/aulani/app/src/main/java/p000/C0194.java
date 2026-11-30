package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδαδδα, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0194 {

    /* JADX INFO: renamed from: њ045Aњ045Aњњњ, reason: contains not printable characters */
    private int f698045A045A;

    /* JADX INFO: renamed from: њњњ045Aњњњ, reason: contains not printable characters */
    private List<C0214> f699045A = new ArrayList();

    /* JADX INFO: renamed from: ѓ0453045304530453ѓ0453, reason: contains not printable characters */
    public void m98404530453045304530453(byte[] bArr, C0197 c0197) {
        this.f699045A = c0197.m995045304530453(bArr);
        this.f698045A045A = 0;
    }

    /* JADX INFO: renamed from: ѓ04530453ѓ0453ѓ0453, reason: contains not printable characters */
    public int m9850453045304530453() {
        return this.f698045A045A;
    }

    /* JADX INFO: renamed from: ѓ0453ѓ04530453ѓ0453, reason: contains not printable characters */
    public C0214 m9860453045304530453() {
        List<C0214> list = this.f699045A;
        int i = this.f698045A045A;
        this.f698045A045A = i + 1;
        return list.get(i);
    }

    /* JADX INFO: renamed from: ѓ0453ѓѓѓ04530453, reason: contains not printable characters */
    public void m987045304530453(int i) {
        if (i >= this.f699045A.size()) {
            throw new IllegalArgumentException(C0441.m1559040F040F040F("n\u000b~{\u0001|~yw2w\u0003puzqy~)v|sgiu\"fxbcb`n\u001agmdXZf\u0013aW\u0010PdNUWKKTL\u0006KVDINEMRP", (char) (C0418.m1516046D046D046D() ^ 1672317446), (char) (C0420.m1522046D046D() ^ 831682819)));
        }
        this.f698045A045A = i;
    }

    /* JADX INFO: renamed from: ѓѓ045304530453ѓ0453, reason: contains not printable characters */
    public void m9880453045304530453(C0210 c0210, C0197 c0197) {
        this.f699045A = c0197.m997045304530453(c0210);
        this.f698045A045A = 0;
    }

    /* JADX INFO: renamed from: ѓѓ0453ѓ0453ѓ0453, reason: contains not printable characters */
    public boolean m989045304530453() {
        return this.f698045A045A == this.f699045A.size();
    }

    /* JADX INFO: renamed from: ѓѓѓ04530453ѓ0453, reason: contains not printable characters */
    public boolean m990045304530453() {
        return this.f698045A045A == 0 && !this.f699045A.isEmpty();
    }

    /* JADX INFO: renamed from: ѓѓѓѓѓ04530453, reason: contains not printable characters */
    public void m99104530453() {
        this.f699045A = new ArrayList();
        this.f698045A045A = 0;
    }
}
