package le;

import android.content.Context;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class a {

    public static final class b {
        private final Context a;

        private b(Context context) {
            this.a = context;
        }

        public a a() {
            Context context = this.a;
            if (context != null) {
                return new le.b(context);
            }
            throw new IllegalArgumentException("Please provide a valid Context.");
        }
    }

    public static b c(Context context) {
        return new b(context);
    }

    public abstract void a();

    public abstract d b() throws RemoteException;

    public abstract void d(c cVar);
}
