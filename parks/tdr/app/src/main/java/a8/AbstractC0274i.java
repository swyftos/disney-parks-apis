package A8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: A8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EatTabScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"LA8/i;", "Lw8/a;", "<init>", "()V", "c", "b", "a", "LA8/i$a;", "LA8/i$b;", "LA8/i$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class AbstractC0274i implements p066w8.a {

    /* JADX INFO: renamed from: A8.i$a, reason: from toString */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/i$a;", "LA8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfoList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RecommendFoodsGot extends AbstractC0274i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<RecommendFoodsInfo> recommendFoodsInfoList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommendFoodsGot(List<? extends RecommendFoodsInfo> recommendFoodsInfoList) {
            super(null);
            C1346t.f(recommendFoodsInfoList, "recommendFoodsInfoList");
            this.recommendFoodsInfoList = recommendFoodsInfoList;
        }

        public final List<RecommendFoodsInfo> a() {
            return this.recommendFoodsInfoList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendFoodsGot) && C1346t.a(this.recommendFoodsInfoList, ((RecommendFoodsGot) other).recommendFoodsInfoList);
        }

        public int hashCode() {
            return this.recommendFoodsInfoList.hashCode();
        }

        public String toString() {
            return "RecommendFoodsGot(recommendFoodsInfoList=" + this.recommendFoodsInfoList + ")";
        }
    }

    /* JADX INFO: renamed from: A8.i$b */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/i$b;", "LA8/i;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends AbstractC0274i {
        public static final b a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.i$c, reason: from toString */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"LA8/i$c;", "LA8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurants", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "<init>", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class SortedRestaurantsLoaded extends AbstractC0274i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<Restaurant> restaurants;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final LatLng latLng;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SortedRestaurantsLoaded(List<? extends Restaurant> restaurants, LatLng latLng) {
            super(null);
            C1346t.f(restaurants, "restaurants");
            C1346t.f(latLng, "latLng");
            this.restaurants = restaurants;
            this.latLng = latLng;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LatLng getLatLng() {
            return this.latLng;
        }

        public final List<Restaurant> b() {
            return this.restaurants;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SortedRestaurantsLoaded)) {
                return false;
            }
            SortedRestaurantsLoaded sortedRestaurantsLoaded = (SortedRestaurantsLoaded) other;
            return C1346t.a(this.restaurants, sortedRestaurantsLoaded.restaurants) && C1346t.a(this.latLng, sortedRestaurantsLoaded.latLng);
        }

        public int hashCode() {
            return (this.restaurants.hashCode() * 31) + this.latLng.hashCode();
        }

        public String toString() {
            return "SortedRestaurantsLoaded(restaurants=" + this.restaurants + ", latLng=" + this.latLng + ")";
        }
    }

    public /* synthetic */ AbstractC0274i(C1338k c1338k) {
        this();
    }

    private AbstractC0274i() {
    }
}
