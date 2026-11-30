package od0;

import com.newrelic.agent.android.analytics.AnalyticsEvent;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b implements g {
    b() {
    }

    private static char c(char c, int i) {
        int i2 = c + ((i * 149) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 - 256);
    }

    @Override // od0.g
    public void a(h hVar) {
        StringBuilder sb = new StringBuilder();
        sb.append((char) 0);
        while (hVar.i()) {
            sb.append(hVar.c());
            hVar.f++;
            if (j.n(hVar.d(), hVar.f, b()) != b()) {
                hVar.o(0);
                break;
            }
        }
        int length = sb.length() - 1;
        int iA = hVar.a() + length + 1;
        hVar.q(iA);
        boolean z = hVar.g().a() - iA > 0;
        if (hVar.i() || z) {
            if (length <= 249) {
                sb.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb.setCharAt(0, (char) ((length / AnalyticsEvent.EVENT_TYPE_LIMIT) + 249));
                sb.insert(1, (char) (length % AnalyticsEvent.EVENT_TYPE_LIMIT));
            }
        }
        int length2 = sb.length();
        for (int i = 0; i < length2; i++) {
            hVar.r(c(sb.charAt(i), hVar.a() + 1));
        }
    }

    public int b() {
        return 5;
    }
}
