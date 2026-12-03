package A8;

import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RecommendFoodsDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"LA8/a0;", "Lw8/a;", "<init>", "()V", "b", "a", "LA8/a0$a;", "LA8/a0$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class a0 implements p066w8.a {

    /* JADX INFO: renamed from: A8.a0$a, reason: from toString */
    /* JADX INFO: compiled from: RecommendFoodsDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/a0$a;", "LA8/a0;", "", "hasMobileOrderFacility", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class HasMobileOrderFacility extends a0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean hasMobileOrderFacility;

        public HasMobileOrderFacility(boolean z) {
            super(null);
            this.hasMobileOrderFacility = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getHasMobileOrderFacility() {
            return this.hasMobileOrderFacility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HasMobileOrderFacility) && this.hasMobileOrderFacility == ((HasMobileOrderFacility) other).hasMobileOrderFacility;
        }

        public int hashCode() {
            return Boolean.hashCode(this.hasMobileOrderFacility);
        }

        public String toString() {
            return "HasMobileOrderFacility(hasMobileOrderFacility=" + this.hasMobileOrderFacility + ")";
        }
    }

    /* JADX INFO: renamed from: A8.a0$b, reason: from toString */
    /* JADX INFO: compiled from: RecommendFoodsDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/a0$b;", "LA8/a0;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfo", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "()Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Initialized extends a0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final RecommendFoodsInfo recommendFoodsInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Initialized(RecommendFoodsInfo recommendFoodsInfo) {
            super(null);
            C1346t.f(recommendFoodsInfo, "recommendFoodsInfo");
            this.recommendFoodsInfo = recommendFoodsInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final RecommendFoodsInfo getRecommendFoodsInfo() {
            return this.recommendFoodsInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Initialized) && C1346t.a(this.recommendFoodsInfo, ((Initialized) other).recommendFoodsInfo);
        }

        public int hashCode() {
            return this.recommendFoodsInfo.hashCode();
        }

        public String toString() {
            return "Initialized(recommendFoodsInfo=" + this.recommendFoodsInfo + ")";
        }
    }

    public /* synthetic */ a0(C1338k c1338k) {
        this();
    }

    private a0() {
    }
}
