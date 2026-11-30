package iw;

import android.location.Location;
import b30.j;
import com.disney.wdpro.facility.model.SAYTItemResultsData;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facility.model.SelectionRequest;
import gs.h;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001e¨\u0006\u001f"}, d2 = {"Liw/a;", "Lgs/h;", "delegate", "Lb30/j;", "geofenceProvider", "<init>", "(Lgs/h;Lb30/j;)V", "", "latitude", "longitude", "Landroid/location/Location;", "e", "(DD)Landroid/location/Location;", "", "destination", "query", "Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "a", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SAYTItemResultsData;", "Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "c", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "b", "(Ljava/lang/String;Ljava/lang/String;DD)Lcom/disney/wdpro/facility/model/SearchItemResultsData;", "Lcom/disney/wdpro/facility/model/SelectionRequest;", "request", "", "d", "(Lcom/disney/wdpro/facility/model/SelectionRequest;)V", "Lgs/h;", "Lb30/j;", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements h {
    private final h delegate;
    private final j geofenceProvider;

    public a(h hVar, j jVar) {
        Intrinsics.checkNotNullParameter(hVar, "delegate");
        Intrinsics.checkNotNullParameter(jVar, "geofenceProvider");
        this.delegate = hVar;
        this.geofenceProvider = jVar;
    }

    private final Location e(double latitude, double longitude) {
        try {
            Location location = new Location("gps");
            location.setLatitude(latitude);
            location.setLongitude(longitude);
            return this.geofenceProvider.a(location);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // gs.h
    public SAYTItemResultsData a(String destination, String query) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(query, "query");
        SAYTItemResultsData sAYTItemResultsDataA = this.delegate.a(destination, query);
        Intrinsics.checkNotNullExpressionValue(sAYTItemResultsDataA, "searchAsYouType(...)");
        return sAYTItemResultsDataA;
    }

    @Override // gs.h
    public SearchItemResultsData b(String destination, String query, double latitude, double longitude) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(query, "query");
        Location locationE = e(latitude, longitude);
        if (locationE != null) {
            SearchItemResultsData searchItemResultsDataB = this.delegate.b(destination, query, locationE.getLatitude(), locationE.getLongitude());
            Intrinsics.checkNotNull(searchItemResultsDataB);
            return searchItemResultsDataB;
        }
        SearchItemResultsData searchItemResultsDataC = this.delegate.c(destination, query);
        Intrinsics.checkNotNull(searchItemResultsDataC);
        return searchItemResultsDataC;
    }

    @Override // gs.h
    public SearchItemResultsData c(String destination, String query) throws IOException {
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(query, "query");
        SearchItemResultsData searchItemResultsDataC = this.delegate.c(destination, query);
        Intrinsics.checkNotNullExpressionValue(searchItemResultsDataC, "search(...)");
        return searchItemResultsDataC;
    }

    @Override // gs.h
    public void d(SelectionRequest request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        this.delegate.d(request);
    }
}
