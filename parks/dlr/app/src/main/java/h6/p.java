package h6;

import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface p {

    public interface a {
        void sendToTarget();
    }

    boolean a(a aVar);

    Looper getLooper();

    boolean hasMessages(int i);

    a obtainMessage(int i);

    a obtainMessage(int i, int i2, int i3);

    a obtainMessage(int i, int i2, int i3, Object obj);

    a obtainMessage(int i, Object obj);

    boolean post(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j);

    void removeCallbacksAndMessages(Object obj);

    void removeMessages(int i);

    boolean sendEmptyMessage(int i);

    boolean sendEmptyMessageAtTime(int i, long j);

    boolean sendEmptyMessageDelayed(int i, int i2);
}
