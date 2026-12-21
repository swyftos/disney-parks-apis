package K9;

import android.os.Bundle;
import kotlin.InterfaceC1658f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: K9.f, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckInNoticeFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \t2\u00020\u0001:\u0001\u0014B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0018"}, d2 = {"LK9/f;", "LN1/f;", "", "id", "", "noticeId", "<init>", "(Ljava/lang/String;I)V", "Landroid/os/Bundle;", "c", "()Landroid/os/Bundle;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckInNoticeFragmentArgs implements InterfaceC1658f {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int noticeId;

    /* JADX INFO: renamed from: K9.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: OnlineCheckInNoticeFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LK9/f$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "LK9/f;", "a", "(Landroid/os/Bundle;)LK9/f;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final OnlineCheckInNoticeFragmentArgs a(Bundle bundle) {
            C4448t.f(bundle, "bundle");
            bundle.setClassLoader(OnlineCheckInNoticeFragmentArgs.class.getClassLoader());
            return new OnlineCheckInNoticeFragmentArgs(bundle.containsKey("id") ? bundle.getString("id") : null, bundle.containsKey("noticeId") ? bundle.getInt("noticeId") : -1);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckInNoticeFragmentArgs() {
        this(null, 0, 3, 0 == true ? 1 : 0);
    }

    public static final OnlineCheckInNoticeFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getNoticeId() {
        return this.noticeId;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.id);
        bundle.putInt("noticeId", this.noticeId);
        return bundle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckInNoticeFragmentArgs)) {
            return false;
        }
        OnlineCheckInNoticeFragmentArgs onlineCheckInNoticeFragmentArgs = (OnlineCheckInNoticeFragmentArgs) other;
        return C4448t.a(this.id, onlineCheckInNoticeFragmentArgs.id) && this.noticeId == onlineCheckInNoticeFragmentArgs.noticeId;
    }

    public int hashCode() {
        String str = this.id;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.noticeId);
    }

    public String toString() {
        return "OnlineCheckInNoticeFragmentArgs(id=" + this.id + ", noticeId=" + this.noticeId + ")";
    }

    public OnlineCheckInNoticeFragmentArgs(String str, int i10) {
        this.id = str;
        this.noticeId = i10;
    }

    public /* synthetic */ OnlineCheckInNoticeFragmentArgs(String str, int i10, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? -1 : i10);
    }
}
