package au;

import android.content.Context;
import android.text.TextUtils;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.SearchItem;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ls.n2;

/* JADX INFO: renamed from: au.b0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001%B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\n \b*\u0004\u0018\u00010\u00070\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0014J\u0011\u0010#\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b#\u0010\u0014J\u0011\u0010$\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b$\u0010\u0014J\u0011\u0010%\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010\u0014J\u0011\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b&\u0010\u0014J\u0011\u0010'\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b'\u0010\u0014J\u0011\u0010(\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b(\u0010\u0014J\u0011\u0010)\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b)\u0010\u0014J\u0011\u0010*\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b*\u0010\u0014J\u0011\u0010+\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b+\u0010\u0014J\u0011\u0010,\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b,\u0010\u0014J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b0\u0010\u0014J\u0011\u00101\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b1\u0010\u0014J\u000f\u00102\u001a\u00020-H\u0016¢\u0006\u0004\b2\u0010/J\u0015\u00103\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\u0004\b3\u0010\nJ\u0010\u00104\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b4\u0010\nJ\u0010\u00106\u001a\u000205HÖ\u0001¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u00020-2\b\u00109\u001a\u0004\u0018\u000108HÖ\u0003¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010<¨\u0006>"}, d2 = {"Lau/b0;", "Lau/x;", "Ljava/io/Serializable;", "Lcom/disney/wdpro/facility/model/SearchItem;", "searchItem", "<init>", "(Lcom/disney/wdpro/facility/model/SearchItem;)V", "", "kotlin.jvm.PlatformType", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getType", "()Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getName", "Lcom/disney/wdpro/facility/model/CTAConfigurable;", "E1", "()Lcom/disney/wdpro/facility/model/CTAConfigurable;", "", "n", "()Ljava/lang/Void;", "Lau/e;", "p", "()Lau/e;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "M1", "(Landroid/content/Context;)Ljava/lang/String;", "i1", "q", "", "getLatitude", "()D", "getLongitude", "i", "f", "g", "a", "j", "l", "k", "h", "b", "d", "c", "", "hasFastPass", "()Z", "e", "o", "m0", "m", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/SearchItem;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SearchFinderItem implements x, Serializable {
    private final SearchItem searchItem;

    public SearchFinderItem(SearchItem searchItem) {
        Intrinsics.checkNotNullParameter(searchItem, "searchItem");
        this.searchItem = searchItem;
    }

    @Override // au.x
    public CTAConfigurable E1() {
        return null;
    }

    @Override // au.x
    public String M1(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        if (TextUtils.isEmpty(this.searchItem.getIconId())) {
            String string = context.getString(n2.icon_all_categories);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String iconId = this.searchItem.getIconId();
        Intrinsics.checkNotNullExpressionValue(iconId, "getIconId(...)");
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.removePrefix(iconId, "0x"), 16);
        return String.valueOf(intOrNull != null ? Character.valueOf((char) intOrNull.intValue()) : null);
    }

    public Void a() {
        return null;
    }

    public Void b() {
        return null;
    }

    public Void c() {
        return null;
    }

    public Void d() {
        return null;
    }

    public Void e() {
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchFinderItem) && Intrinsics.areEqual(this.searchItem, ((SearchFinderItem) other).searchItem);
    }

    public Void f() {
        return null;
    }

    public Void g() {
        return null;
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorEntertainmentVenue() {
        return (String) a();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorEntertainmentVenueId() {
        return (String) b();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorFacilityName() {
        return (String) d();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorLand() {
        return (String) e();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorResort() {
        return (String) f();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorResortAreaId() {
        return (String) g();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorResortId() {
        return (String) h();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorThemePark() {
        return (String) i();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorThemeParkId() {
        return (String) j();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorWaterPark() {
        return (String) k();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getAncestorWaterParkId() {
        return (String) l();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String getDescription() {
        return (String) n();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ List getFacets() {
        return (List) o();
    }

    @Override // au.x
    public String getId() {
        return this.searchItem.getId();
    }

    @Override // au.x
    public double getLatitude() {
        return 0.0d;
    }

    @Override // au.x
    public double getLongitude() {
        return 0.0d;
    }

    @Override // au.x
    public String getName() {
        return this.searchItem.getTitle();
    }

    @Override // au.x
    public Facility.FacilityDataType getType() {
        return Facility.FacilityDataType.UNKNOWN;
    }

    public Void h() {
        return null;
    }

    @Override // au.x
    public boolean hasFastPass() {
        return false;
    }

    public int hashCode() {
        return this.searchItem.hashCode();
    }

    public Void i() {
        return null;
    }

    @Override // au.x
    public String i1() {
        return this.searchItem.getListImageUrl();
    }

    public Void j() {
        return null;
    }

    public Void k() {
        return null;
    }

    public Void l() {
        return null;
    }

    public final String m() {
        return this.searchItem.getDeepLinkUrl();
    }

    @Override // au.x
    public boolean m0() {
        return false;
    }

    public Void n() {
        return null;
    }

    public Void o() {
        return null;
    }

    @Override // au.x
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public e F1() {
        return e.UNKNOWN;
    }

    public Void q() {
        return null;
    }

    public String toString() {
        return "SearchFinderItem(searchItem=" + this.searchItem + ")";
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String w0() {
        return (String) q();
    }

    @Override // au.x
    public /* bridge */ /* synthetic */ String x1() {
        return (String) c();
    }
}
