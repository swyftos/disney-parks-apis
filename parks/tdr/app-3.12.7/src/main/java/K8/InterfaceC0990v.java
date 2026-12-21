package K8;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: K8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeepLinkTargetActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"LK8/v;", "", "LK8/v$a;", "launchType", "launchInfo", "", "z0", "(LK8/v$a;Ljava/lang/Object;)Z", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC0990v {

    /* JADX INFO: renamed from: K8.v$a */
    /* JADX INFO: compiled from: DeepLinkTargetActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"LK8/v$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a {
        DEEP_LINK_MOBILE_ORDER_DETAIL,
        DEEP_LINK_RESTAURANT_DETAIL,
        DEEP_LINK_ATTRACTION_DETAIL;


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f5053e = Ea.b.a(a());
    }

    boolean z0(a launchType, Object launchInfo);
}
