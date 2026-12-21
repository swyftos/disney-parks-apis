package p335z8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FutureMultiAssignScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lz8/w;", "Lv8/a;", "<init>", "()V", "b", "a", "Lz8/w$a;", "Lz8/w$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5818w implements a {

    /* JADX INFO: renamed from: z8.w$a, reason: from toString */
    /* JADX INFO: compiled from: FutureMultiAssignScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/w$a;", "Lz8/w;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "response", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FutureMultiAssignRegistered extends AbstractC5818w {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final FutureMultiAssignResponse response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FutureMultiAssignRegistered(FutureMultiAssignResponse response) {
            super(null);
            C4448t.f(response, "response");
            this.response = response;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FutureMultiAssignResponse getResponse() {
            return this.response;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FutureMultiAssignRegistered) && C4448t.a(this.response, ((FutureMultiAssignRegistered) other).response);
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "FutureMultiAssignRegistered(response=" + this.response + ")";
        }
    }

    /* JADX INFO: renamed from: z8.w$b, reason: from toString */
    /* JADX INFO: compiled from: FutureMultiAssignScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/w$b;", "Lz8/w;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "response", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FutureMultiAssignUpdated extends AbstractC5818w {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final FutureMultiAssignResponse response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FutureMultiAssignUpdated(FutureMultiAssignResponse response) {
            super(null);
            C4448t.f(response, "response");
            this.response = response;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FutureMultiAssignResponse getResponse() {
            return this.response;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FutureMultiAssignUpdated) && C4448t.a(this.response, ((FutureMultiAssignUpdated) other).response);
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "FutureMultiAssignUpdated(response=" + this.response + ")";
        }
    }

    public /* synthetic */ AbstractC5818w(C4440k c4440k) {
        this();
    }

    private AbstractC5818w() {
    }
}
