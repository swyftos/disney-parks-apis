package q6;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import android.os.SystemClock;
import h6.q0;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class x {
    public static j0.b a(j6.f fVar, String str, byte[] bArr, Map<String, String> map) throws Throwable {
        j6.j jVar;
        j6.h hVar;
        j6.w wVar = new j6.w(fVar);
        j6.j jVarA = new j6.j.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i = 0;
        j6.j jVarA2 = jVarA;
        while (true) {
            try {
                j6.h hVar2 = new j6.h(wVar, jVarA2);
                try {
                    byte[] bArrB = ja0.c.b(hVar2);
                    try {
                        jVar = jVarA;
                        hVar = hVar2;
                        try {
                            try {
                                j0.b bVarC = new j0.b.a(bArrB).d(new b7.y(-1L, jVar, wVar.f(), wVar.g(), SystemClock.elapsedRealtime(), 0L, bArrB.length)).c();
                                q0.m(hVar);
                                return bVarC;
                            } catch (j6.s e) {
                                e = e;
                                String strC = c(e, i);
                                if (strC == null) {
                                    throw e;
                                }
                                i++;
                                jVarA2 = jVarA2.a().j(strC).a();
                                try {
                                    q0.m(hVar);
                                    jVarA = jVar;
                                } catch (Exception e2) {
                                    e = e2;
                                    throw new k0(jVar, wVar.f(), wVar.getResponseHeaders(), wVar.d(), e);
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            q0.m(hVar);
                            throw th;
                        }
                    } catch (j6.s e3) {
                        e = e3;
                        jVar = jVarA;
                        hVar = hVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        hVar = hVar2;
                        q0.m(hVar);
                        throw th;
                    }
                } catch (j6.s e4) {
                    e = e4;
                    hVar = hVar2;
                    jVar = jVarA;
                } catch (Throwable th4) {
                    th = th4;
                    hVar = hVar2;
                }
                jVarA = jVar;
            } catch (Exception e5) {
                e = e5;
                jVar = jVarA;
            }
        }
    }

    public static int b(Throwable th2, int i) {
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            return q0.c0(q0.d0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        }
        if (th2 instanceof MediaDrmResetException) {
            return 6006;
        }
        if ((th2 instanceof NotProvisionedException) || d(th2)) {
            return 6002;
        }
        if (th2 instanceof DeniedByServerException) {
            return 6007;
        }
        if (th2 instanceof l0) {
            return 6001;
        }
        if (th2 instanceof h.e) {
            return 6003;
        }
        if (th2 instanceof i0) {
            return 6008;
        }
        if (i == 1) {
            return 6006;
        }
        if (i == 2) {
            return 6004;
        }
        if (i == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }

    private static String c(j6.s sVar, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = sVar.d;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = sVar.f) == null || (list = map.get(com.disney.wdpro.analytics.f.ACTION_TRACK_LOCATION)) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static boolean d(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean e(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
