package com.baidu.location.b;

import android.annotation.TargetApi;
import android.location.GnssNavigationMessage;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f11109a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f11110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f11111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f11112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11113e = false;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                Bundle data = message.getData();
                try {
                    Location location = (Location) data.getParcelable("loc");
                    data.getInt("satnum");
                    if (location != null) {
                        k.a().a(location);
                        return;
                    }
                    return;
                } catch (Exception e7) {
                    e7.printStackTrace();
                    return;
                }
            }
            if (i6 == 2) {
                b0.a(x.c(), com.baidu.location.c.h.a().r(), x.d(), x.a(), x.e());
                return;
            }
            if (i6 == 3) {
                b0.a(x.c(), (com.baidu.location.c.m) null, x.d(), d.a().c(), x.e());
                return;
            }
            if (i6 == 4) {
                boolean zL = com.baidu.location.c.h.a().l();
                if (com.baidu.location.e.i.b()) {
                    zL = false;
                }
                if (zL) {
                    m.a().d();
                }
                try {
                    if (b.this.f11112d != null) {
                        b.this.f11112d.sendEmptyMessageDelayed(4, com.baidu.location.e.i.u);
                    }
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                a0.a().b();
                return;
            }
            if (i6 == 7) {
                b0.a().c();
                return;
            }
            if (i6 == 8 || i6 == 9) {
                message.getData();
                return;
            }
            if (i6 != 11) {
                return;
            }
            Bundle data2 = message.getData();
            try {
                a0.a().a((GnssNavigationMessage) data2.getParcelable("gnss_navigation_message"), data2.getLong("gps_time"));
            } catch (Exception unused) {
            }
        }
    }

    b() {
    }

    public void b() {
        if (this.f11113e) {
            try {
                Handler handler = this.f11112d;
                if (handler != null) {
                    handler.obtainMessage(3).sendToTarget();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    public void c() {
        if (this.f11113e) {
            try {
                Handler handler = this.f11112d;
                if (handler != null) {
                    handler.obtainMessage(2).sendToTarget();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    public void d() {
        if (this.f11113e) {
            try {
                Handler handler = this.f11112d;
                if (handler != null) {
                    handler.obtainMessage(7).sendToTarget();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    public void e() {
        if (this.f11113e) {
            return;
        }
        this.f11113e = true;
        if (this.f11111c == null) {
            HandlerThread handlerThread = new HandlerThread("LocUploadThreadManager");
            this.f11111c = handlerThread;
            handlerThread.start();
            if (this.f11111c != null) {
                this.f11112d = new a(this.f11111c.getLooper());
            }
        }
        try {
            Handler handler = this.f11112d;
            if (handler != null) {
                handler.obtainMessage(5).sendToTarget();
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        try {
            Handler handler2 = this.f11112d;
            if (handler2 != null) {
                handler2.sendEmptyMessageDelayed(4, com.baidu.location.e.i.u);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public void f() {
        if (this.f11113e) {
            k.a().b();
            try {
                Handler handler = this.f11112d;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            this.f11112d = null;
            try {
                HandlerThread handlerThread = this.f11111c;
                if (handlerThread != null) {
                    handlerThread.quit();
                    this.f11111c.interrupt();
                }
            } catch (Exception e8) {
                e8.printStackTrace();
            }
            this.f11111c = null;
            this.f11113e = false;
        }
    }

    public static b a() {
        b bVar;
        synchronized (f11109a) {
            try {
                if (f11110b == null) {
                    f11110b = new b();
                }
                bVar = f11110b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    @TargetApi(24)
    public void a(GnssNavigationMessage gnssNavigationMessage, long j6) {
        if (!this.f11113e || gnssNavigationMessage == null) {
            return;
        }
        try {
            Handler handler = this.f11112d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(11);
                Bundle bundle = new Bundle();
                bundle.putParcelable("gnss_navigation_message", gnssNavigationMessage);
                bundle.putLong("gps_time", j6);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void a(Location location, int i6) {
        if (!this.f11113e || location == null) {
            return;
        }
        try {
            Handler handler = this.f11112d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage(1);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loc", new Location(location));
                bundle.putInt("satnum", i6);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.sendToTarget();
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
