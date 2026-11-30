package ot;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {StringUtils.EMPTY, "Lot/j;", "b", "(I)Lot/j;", "hawkeye-headless-ble_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {
    /* JADX INFO: Access modifiers changed from: private */
    public static final j b(int i) {
        if (i == 0) {
            return null;
        }
        if (i != 5) {
            if (i == 8) {
                return j.e.INSTANCE;
            }
            if (i != 15) {
                if (i == 19) {
                    return j.d.INSTANCE;
                }
                if (i == 62 || i == 133) {
                    return j.c.INSTANCE;
                }
                return i != 256 ? new j.Unknown(i) : j.b.INSTANCE;
            }
        }
        return j.a.INSTANCE;
    }
}
