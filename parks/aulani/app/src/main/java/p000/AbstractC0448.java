package p000;

import com.assaabloy.seos.access.domain.SeosTag;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕψψψ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public abstract class AbstractC0448 {

    /* JADX INFO: renamed from: ѸѸ04780478ѸѸѸ, reason: contains not printable characters */
    public final Map<SeosTag, byte[]> f207804780478;

    /* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ψψψϕψψψ$ψϕψϕψψψ, reason: contains not printable characters */
    public static class C0449 {

        /* JADX INFO: renamed from: Ѹ047804780478ѸѸѸ, reason: contains not printable characters */
        private final SeosTag f2079047804780478;

        /* JADX INFO: renamed from: ѸѸѸѸ0478ѸѸ, reason: contains not printable characters */
        private final byte[] f20800478;

        public C0449(SeosTag seosTag, byte[] bArr) {
            this.f2079047804780478 = seosTag;
            this.f20800478 = ArrayUtils.copy(bArr);
        }
    }

    public AbstractC0448(SeosTag seosTag, byte[] bArr) {
        HashMap map = new HashMap();
        this.f207804780478 = map;
        map.put(seosTag, ArrayUtils.copy(bArr));
    }

    public AbstractC0448(List<C0449> list) {
        this.f207804780478 = new HashMap();
        for (C0449 c0449 : list) {
            this.f207804780478.put(c0449.f2079047804780478, c0449.f20800478);
        }
    }

    /* JADX INFO: renamed from: о043Eо043Eооо, reason: contains not printable characters */
    public boolean m1640043E043E(SeosTag seosTag) {
        return this.f207804780478.containsKey(seosTag);
    }

    /* JADX INFO: renamed from: оо043E043Eооо, reason: contains not printable characters */
    public byte[] m1641043E043E(SeosTag seosTag) {
        return ArrayUtils.copy(this.f207804780478.get(seosTag));
    }
}
