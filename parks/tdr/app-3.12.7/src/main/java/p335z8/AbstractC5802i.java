package p335z8;

import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: renamed from: z8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EatTabScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lz8/i;", "Lv8/a;", "<init>", "()V", "c", "b", "a", "Lz8/i$a;", "Lz8/i$b;", "Lz8/i$c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5802i implements a {

    /* JADX INFO: renamed from: z8.i$a, reason: from toString */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Lz8/i$a;", "Lz8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfoList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RecommendFoodsGot extends AbstractC5802i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<RecommendFoodsInfo> recommendFoodsInfoList;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RecommendFoodsGot(List<? extends RecommendFoodsInfo> recommendFoodsInfoList) {
            super(null);
            C4448t.f(recommendFoodsInfoList, "recommendFoodsInfoList");
            this.recommendFoodsInfoList = recommendFoodsInfoList;
        }

        public final List<RecommendFoodsInfo> a() {
            return this.recommendFoodsInfoList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RecommendFoodsGot) && C4448t.a(this.recommendFoodsInfoList, ((RecommendFoodsGot) other).recommendFoodsInfoList);
        }

        public int hashCode() {
            return this.recommendFoodsInfoList.hashCode();
        }

        public String toString() {
            return "RecommendFoodsGot(recommendFoodsInfoList=" + this.recommendFoodsInfoList + ")";
        }
    }

    /* JADX INFO: renamed from: z8.i$b */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/i$b;", "Lz8/i;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends AbstractC5802i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f61702a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.i$c, reason: from toString */
    /* JADX INFO: compiled from: EatTabScreenAction.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Lz8/i$c;", "Lz8/i;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "restaurants", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "<init>", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lcom/google/android/gms/maps/model/LatLng;", "()Lcom/google/android/gms/maps/model/LatLng;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SortedRestaurantsLoaded extends AbstractC5802i {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Restaurant> restaurants;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final LatLng latLng;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SortedRestaurantsLoaded(List<? extends Restaurant> restaurants, LatLng latLng) {
            super(null);
            C4448t.f(restaurants, "restaurants");
            C4448t.f(latLng, "latLng");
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
            return C4448t.a(this.restaurants, sortedRestaurantsLoaded.restaurants) && C4448t.a(this.latLng, sortedRestaurantsLoaded.latLng);
        }

        public int hashCode() {
            return (this.restaurants.hashCode() * 31) + this.latLng.hashCode();
        }

        public String toString() {
            return "SortedRestaurantsLoaded(restaurants=" + this.restaurants + ", latLng=" + this.latLng + ")";
        }
    }

    public /* synthetic */ AbstractC5802i(C4440k c4440k) {
        this();
    }

    private AbstractC5802i() {
    }
}
