package A8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FunderfulQRScanScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"LA8/v;", "Lw8/a;", "<init>", "()V", "a", "LA8/v$a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0289v implements p066w8.a {

    /* JADX INFO: renamed from: A8.v$a, reason: from toString */
    /* JADX INFO: compiled from: FunderfulQRScanScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/v$a;", "LA8/v;", "LG7/f;", "qPlatformLicenseResponse", "<init>", "(LG7/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/f;", "()LG7/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class QPlatformLicenseRequested extends AbstractC0289v {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.f qPlatformLicenseResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QPlatformLicenseRequested(G7.f qPlatformLicenseResponse) {
            super(null);
            C1346t.f(qPlatformLicenseResponse, "qPlatformLicenseResponse");
            this.qPlatformLicenseResponse = qPlatformLicenseResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.f getQPlatformLicenseResponse() {
            return this.qPlatformLicenseResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QPlatformLicenseRequested) && C1346t.a(this.qPlatformLicenseResponse, ((QPlatformLicenseRequested) other).qPlatformLicenseResponse);
        }

        public int hashCode() {
            return this.qPlatformLicenseResponse.hashCode();
        }

        public String toString() {
            return "QPlatformLicenseRequested(qPlatformLicenseResponse=" + this.qPlatformLicenseResponse + ")";
        }
    }

    public /* synthetic */ AbstractC0289v(C1338k c1338k) {
        this();
    }

    private AbstractC0289v() {
    }
}
