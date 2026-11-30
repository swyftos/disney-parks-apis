package pv;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lpv/c;", "", "La10/n;", "mobileAdobeCampaignHelper", "<init>", "(La10/n;)V", "", "a", "()V", "b", "La10/n;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    private final a10.n mobileAdobeCampaignHelper;

    @Inject
    public c(a10.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "mobileAdobeCampaignHelper");
        this.mobileAdobeCampaignHelper = nVar;
    }

    public final void a() {
        this.mobileAdobeCampaignHelper.u();
    }

    public final void b() {
        this.mobileAdobeCampaignHelper.v();
    }
}
