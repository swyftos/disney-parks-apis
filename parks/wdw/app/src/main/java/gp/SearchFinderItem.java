package gp;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facilityui.o2;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gp.c0, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001&B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0014J\u0011\u0010#\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010\u0014J\u0011\u0010$\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b$\u0010\u0014J\u0011\u0010%\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010\u0014J\u0011\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b&\u0010\u0014J\u0011\u0010'\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b'\u0010\u0014J\u0011\u0010(\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b(\u0010\u0014J\u0011\u0010)\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b)\u0010\u0014J\u0011\u0010*\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b*\u0010\u0014J\u0011\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b+\u0010\u0014J\u0011\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b,\u0010\u0014J\u0011\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010\u0014J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b1\u0010\u0014J\u0011\u00102\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b2\u0010\u0014J\u000f\u00103\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00100J\u0015\u00104\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\u0004\b4\u0010\nJ\u0010\u00105\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b5\u0010\nJ\u0010\u00107\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u0010;\u001a\u00020.2\b\u0010:\u001a\u0004\u0018\u000109HÖ\u0003¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010=¨\u0006?"}, d2 = {"Lgp/c0;", "Lgp/x;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/facility/model/SearchItem;", "searchItem", "<init>", "(Lcom/disney/wdpro/facility/model/SearchItem;)V", "", "kotlin.jvm.PlatformType", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getType", "()Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getName", "Lcom/disney/wdpro/facility/model/CTAConfigurable;", "getCTA", "()Lcom/disney/wdpro/facility/model/CTAConfigurable;", "", "o", "()Ljava/lang/Void;", "Lgp/e;", "q", "()Lgp/e;", "Landroid/content/Context;", "context", "getFinderIcon", "(Landroid/content/Context;)Ljava/lang/String;", "getSmallImageUrl", "r", "", "getLatitude", "()D", "getLongitude", "j", "f", "g", "h", "a", "k", "m", "l", "i", "b", "d", "c", "", "hasFastPass", "()Z", "e", "p", "hasPOIs", "n", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/SearchItem;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchFinderItem implements x, Serializable {

    @NotNull
    public static final String HEX_PREFIX = "0x";

    @NotNull
    private final SearchItem searchItem;

    public SearchFinderItem(@NotNull SearchItem searchItem) {
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        this.searchItem = searchItem;
    }

    @Nullable
    public Void a() {
        return null;
    }

    @Nullable
    public Void b() {
        return null;
    }

    @Nullable
    public Void c() {
        return null;
    }

    @Nullable
    public Void d() {
        return null;
    }

    @Nullable
    public Void e() {
        return null;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchFinderItem) && Intrinsics.areEqual(this.searchItem, ((SearchFinderItem) other).searchItem);
    }

    @Nullable
    public Void f() {
        return null;
    }

    @Nullable
    public Void g() {
        return null;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorEntertainmentVenue() {
        return (String) a();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorEntertainmentVenueId() {
        return (String) b();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorFacilityId() {
        return (String) c();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorFacilityName() {
        return (String) d();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorLand() {
        return (String) e();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorResort() {
        return (String) f();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorResortArea() {
        return (String) g();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorResortAreaId() {
        return (String) h();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorResortId() {
        return (String) i();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorThemePark() {
        return (String) j();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorThemeParkId() {
        return (String) k();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorWaterPark() {
        return (String) l();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorWaterParkId() {
        return (String) m();
    }

    @Override // gp.x
    @Nullable
    public CTAConfigurable getCTA() {
        return null;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getDescription() {
        return (String) o();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ List getFacets() {
        return (List) p();
    }

    @Override // gp.x
    @NotNull
    public String getFinderIcon(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(this.searchItem.getIconId())) {
            String string = context.getString(o2.icon_all_categories);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String iconId = this.searchItem.getIconId();
        Intrinsics.checkNotNullExpressionValue(iconId, "getIconId(...)");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(iconId, "0x"), 16);
        return String.valueOf(intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : null);
    }

    @Override // gp.x
    public String getId() {
        return this.searchItem.getId();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getLargeImageUrl() {
        return (String) r();
    }

    @Override // gp.x
    public double getLatitude() {
        return 0.0d;
    }

    @Override // gp.x
    public double getLongitude() {
        return 0.0d;
    }

    @Override // gp.x
    public String getName() {
        return this.searchItem.getTitle();
    }

    @Override // gp.x
    public String getSmallImageUrl() {
        return this.searchItem.getListImageUrl();
    }

    @Override // gp.x
    @NotNull
    public Facility.FacilityDataType getType() {
        return Facility.FacilityDataType.UNKNOWN;
    }

    @Nullable
    public Void h() {
        return null;
    }

    @Override // gp.x
    public boolean hasFastPass() {
        return false;
    }

    @Override // gp.x
    public boolean hasPOIs() {
        return false;
    }

    public int hashCode() {
        return this.searchItem.hashCode();
    }

    @Nullable
    public Void i() {
        return null;
    }

    @Nullable
    public Void j() {
        return null;
    }

    @Nullable
    public Void k() {
        return null;
    }

    @Nullable
    public Void l() {
        return null;
    }

    @Nullable
    public Void m() {
        return null;
    }

    public final String n() {
        return this.searchItem.getDeepLinkUrl();
    }

    @Nullable
    public Void o() {
        return null;
    }

    @Nullable
    public Void p() {
        return null;
    }

    @Override // gp.x
    @NotNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public e getBuildingFacilityType() {
        return e.UNKNOWN;
    }

    @Nullable
    public Void r() {
        return null;
    }

    @NotNull
    public String toString() {
        return "SearchFinderItem(searchItem=" + this.searchItem + ")";
    }
}
