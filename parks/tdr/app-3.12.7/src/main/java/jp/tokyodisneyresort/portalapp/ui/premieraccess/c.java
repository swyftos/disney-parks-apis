package jp.tokyodisneyresort.portalapp.ui.premieraccess;

import L7.PremierAccessArea;
import L7.PremierAccessAvailablePerformance;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: PremierAccessRecycleViewItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "", "<init>", "()V", "b", "a", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.c$a, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessRecycleViewItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c$a;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "LL7/b0;", "premierAccessArea", "<init>", "(LL7/b0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/b0;", "()LL7/b0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AreaView extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PremierAccessArea premierAccessArea;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AreaView(PremierAccessArea premierAccessArea) {
            super(null);
            C4448t.f(premierAccessArea, "premierAccessArea");
            this.premierAccessArea = premierAccessArea;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PremierAccessArea getPremierAccessArea() {
            return this.premierAccessArea;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AreaView) && C4448t.a(this.premierAccessArea, ((AreaView) other).premierAccessArea);
        }

        public int hashCode() {
            return this.premierAccessArea.hashCode();
        }

        public String toString() {
            return "AreaView(premierAccessArea=" + this.premierAccessArea + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.premieraccess.c$b, reason: from toString */
    /* JADX INFO: compiled from: PremierAccessRecycleViewItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c$b;", "Ljp/tokyodisneyresort/portalapp/ui/premieraccess/c;", "LL7/d0;", "premierAccessAvailablePerformance", "<init>", "(LL7/d0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LL7/d0;", "()LL7/d0;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TimeView extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PremierAccessAvailablePerformance premierAccessAvailablePerformance;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeView(PremierAccessAvailablePerformance premierAccessAvailablePerformance) {
            super(null);
            C4448t.f(premierAccessAvailablePerformance, "premierAccessAvailablePerformance");
            this.premierAccessAvailablePerformance = premierAccessAvailablePerformance;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PremierAccessAvailablePerformance getPremierAccessAvailablePerformance() {
            return this.premierAccessAvailablePerformance;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TimeView) && C4448t.a(this.premierAccessAvailablePerformance, ((TimeView) other).premierAccessAvailablePerformance);
        }

        public int hashCode() {
            return this.premierAccessAvailablePerformance.hashCode();
        }

        public String toString() {
            return "TimeView(premierAccessAvailablePerformance=" + this.premierAccessAvailablePerformance + ")";
        }
    }

    public /* synthetic */ c(C4440k c4440k) {
        this();
    }

    private c() {
    }
}
