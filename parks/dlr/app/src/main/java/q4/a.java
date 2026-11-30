package q4;

import android.location.Location;
import android.location.LocationListener;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public interface a extends LocationListener {
    @Override // android.location.LocationListener
    default void onFlushComplete(int i6) {
    }

    @Override // android.location.LocationListener
    default void onLocationChanged(List<Location> list) {
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            onLocationChanged(list.get(i6));
        }
    }
}
