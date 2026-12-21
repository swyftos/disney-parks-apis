package P4;

import android.location.Location;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.identity.M;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final DecimalFormat f9773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DecimalFormat f9774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final StringBuilder f9775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f9776d = 0;

    static {
        Locale locale = Locale.ROOT;
        f9773a = new DecimalFormat(".000000", DecimalFormatSymbols.getInstance(locale));
        DecimalFormat decimalFormat = new DecimalFormat(".##", DecimalFormatSymbols.getInstance(locale));
        f9774b = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.DOWN);
        f9775c = new StringBuilder();
    }

    public static StringBuilder a(Location location, StringBuilder sb2) {
        sb2.ensureCapacity(100);
        if (location == null) {
            sb2.append((String) null);
            return sb2;
        }
        sb2.append("{");
        sb2.append(location.getProvider());
        sb2.append(", ");
        if (p067f0.a.h(location)) {
            sb2.append("mock, ");
        }
        DecimalFormat decimalFormat = f9773a;
        sb2.append(decimalFormat.format(location.getLatitude()));
        sb2.append(",");
        sb2.append(decimalFormat.format(location.getLongitude()));
        if (location.hasAccuracy()) {
            sb2.append("±");
            sb2.append(f9774b.format(location.getAccuracy()));
            sb2.append("m");
        }
        if (location.hasAltitude()) {
            sb2.append(", alt=");
            DecimalFormat decimalFormat2 = f9774b;
            sb2.append(decimalFormat2.format(location.getAltitude()));
            if (p067f0.a.g(location)) {
                sb2.append("±");
                sb2.append(decimalFormat2.format(p067f0.a.d(location)));
            }
            sb2.append("m");
        }
        if (location.hasSpeed()) {
            sb2.append(", spd=");
            DecimalFormat decimalFormat3 = f9774b;
            sb2.append(decimalFormat3.format(location.getSpeed()));
            if (p067f0.a.f(location)) {
                sb2.append("±");
                sb2.append(decimalFormat3.format(p067f0.a.c(location)));
            }
            sb2.append("m/s");
        }
        if (location.hasBearing()) {
            sb2.append(", brg=");
            DecimalFormat decimalFormat4 = f9774b;
            sb2.append(decimalFormat4.format(location.getBearing()));
            if (p067f0.a.e(location)) {
                sb2.append("±");
                sb2.append(decimalFormat4.format(p067f0.a.a(location)));
            }
            sb2.append("°");
        }
        Bundle extras = location.getExtras();
        String string = extras != null ? extras.getString("floorLabel") : null;
        if (string != null) {
            sb2.append(", fl=");
            sb2.append(string);
        }
        Bundle extras2 = location.getExtras();
        String string2 = extras2 != null ? extras2.getString("levelId") : null;
        if (string2 != null) {
            sb2.append(", lv=");
            sb2.append(string2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        sb2.append(", ert=");
        sb2.append(M.a(p067f0.a.b(location) + jCurrentTimeMillis));
        sb2.append('}');
        return sb2;
    }
}
