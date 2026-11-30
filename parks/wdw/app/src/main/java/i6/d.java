package i6;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import h6.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class d {
    public final int a;

    public static final class b extends d {
        public final long b;
        public final List<c> c;
        public final List<b> d;

        public b(int i, long j) {
            super(i);
            this.b = j;
            this.c = new ArrayList();
            this.d = new ArrayList();
        }

        public void b(b bVar) {
            this.d.add(bVar);
        }

        public void c(c cVar) {
            this.c.add(cVar);
        }

        public b d(int i) {
            int size = this.d.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.d.get(i2);
                if (bVar.a == i) {
                    return bVar;
                }
            }
            return null;
        }

        public c e(int i) {
            int size = this.c.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar = this.c.get(i2);
                if (cVar.a == i) {
                    return cVar;
                }
            }
            return null;
        }

        @Override // i6.d
        public String toString() {
            return d.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
        }
    }

    public static final class c extends d {
        public final c0 b;

        public c(int i, c0 c0Var) {
            super(i);
            this.b = c0Var;
        }
    }

    public static String a(int i) {
        return ResidentOffersDataFactory.EMPTY_STRING + ((char) ((i >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH)) + ((char) ((i >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH)) + ((char) ((i >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH)) + ((char) (i & ApduCommand.APDU_DATA_MAX_LENGTH));
    }

    public String toString() {
        return a(this.a);
    }

    private d(int i) {
        this.a = i;
    }
}
