package YU;

import NXm.Mus;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes.dex */
public class FU {
    static String izgIif;
    static String wrcYJc;
    private final FF eLjrzr;
    private final Mus evPjWY;
    private Map nfmRTd = new HashMap();

    private class FF implements Observer {
        static String FBDdpf;
        static String izgIif;

        static {
            AFd(false);
        }

        private FF() {
        }

        public static /* synthetic */ void AFd(boolean z) {
            if (z) {
                AFd(false);
            }
            FBDdpf = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&TPLI\\KDGS[\u001bt^SZE\u0015W[{Gob\u001dLznlu");
            izgIif = CircleProgressBar.zw("Z\\YIBJYXaIAqaAoBDX_R\\");
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            if (obj != null) {
                try {
                    if (obj instanceof UO) {
                        UO uo = (UO) obj;
                        if (FU.this.nfmRTd.containsKey(Integer.valueOf(uo.getId())) || FU.this.nfmRTd.size() < 15) {
                            FU.this.nfmRTd.put(Integer.valueOf(uo.getId()), new UO(uo.getId(), uo.getTotalLength(), uo.getSpecialCharactersCount(), uo.getLettersCount(), uo.getDigitsCount()));
                        }
                    }
                } catch (Exception e) {
                    O.w(izgIif, FBDdpf, e);
                    UB.logException(e);
                }
            }
        }
    }

    static {
        UtA(false);
    }

    public FU() {
        FF ff = new FF();
        this.eLjrzr = ff;
        P p = new P();
        this.evPjWY = p;
        p.addObserver(ff);
    }

    public static /* synthetic */ void UtA(boolean z) {
        if (z) {
            UtA(false);
        }
        wrcYJc = CircleProgressBar.zw("\\}|j]]EDL\u0001Iq&CGWhX[\\IOSN\\UuYS[@");
        izgIif = CircleProgressBar.zw("Z\\YIBJYXaIAqaAoBDX_R\\");
    }

    public String getEditFieldMetaData() {
        try {
            StringBuilder sb = new StringBuilder();
            for (UO uo : this.nfmRTd.values()) {
                sb.append(uo.getId());
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(uo.getTotalLength());
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(uo.getSpecialCharactersCount());
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(uo.getLettersCount());
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(uo.getDigitsCount());
                sb.append(Constants.SEMICOLON);
            }
            return sb.toString();
        } catch (Exception e) {
            O.e(izgIif, wrcYJc, e);
            UB.logException(e);
            return "";
        }
    }

    public P getFocusListener() {
        return this.evPjWY;
    }

    public void reset() {
        this.nfmRTd.clear();
    }
}
