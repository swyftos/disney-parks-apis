package ts;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR,\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u001a\u0082\u0001\u0004\u001b\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lts/k;", "Lcom/disney/wdpro/commons/adapter/g;", "<init>", "()V", "", NotificationCenterActivity.NOTIFICATION_ID, "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lts/l;", "primaryCta", "Lts/l;", "b", "()Lts/l;", "c", "(Lts/l;)V", "Lkotlin/Lazy;", "moduleCta", "Lkotlin/Lazy;", "a", "()Lkotlin/Lazy;", "setModuleCta", "(Lkotlin/Lazy;)V", "sortingKey", "getSortingKey", "setSortingKey", "(Ljava/lang/String;)V", "Lts/d;", "Lts/e;", "Lts/r;", "Lts/s;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class k implements com.disney.wdpro.commons.adapter.g {
    private final transient String id;
    private transient Lazy<MapPinCTA> moduleCta;
    private transient MapPinCTA primaryCta;
    private transient String sortingKey;

    public /* synthetic */ k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Lazy<MapPinCTA> a() {
        return this.moduleCta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public MapPinCTA getPrimaryCta() {
        return this.primaryCta;
    }

    public void c(MapPinCTA mapPinCTA) {
        this.primaryCta = mapPinCTA;
    }

    public String getId() {
        return this.id;
    }

    private k() {
        this.sortingKey = "";
    }
}
