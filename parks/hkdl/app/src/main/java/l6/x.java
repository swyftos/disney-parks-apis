package l6;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import android.os.SystemClock;
import com.baidu.platform.comapi.map.NodeType;
import java.util.List;
import java.util.Map;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x {
    public static j0.b a(c6.g gVar, String str, byte[] bArr, Map<String, String> map) throws Throwable {
        c6.k kVar;
        c6.i iVar;
        c6.b0 b0Var = new c6.b0(gVar);
        c6.k kVarA = new c6.k.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i = 0;
        c6.k kVarA2 = kVarA;
        while (true) {
            try {
                c6.i iVar2 = new c6.i(b0Var, kVarA2);
                try {
                    byte[] bArrB = kb0.c.b(iVar2);
                    try {
                        kVar = kVarA;
                        iVar = iVar2;
                        try {
                            j0.b bVarC = new j0.b.a(bArrB).d(new z6.y(-1L, kVar, b0Var.q(), b0Var.r(), SystemClock.elapsedRealtime(), 0L, bArrB.length)).c();
                            t0.m(iVar);
                            return bVarC;
                        } catch (c6.u e) {
                            e = e;
                            try {
                                String strC = c(e, i);
                                if (strC == null) {
                                    throw e;
                                }
                                i++;
                                kVarA2 = kVarA2.a().j(strC).a();
                                try {
                                    t0.m(iVar);
                                    kVarA = kVar;
                                } catch (Exception e2) {
                                    e = e2;
                                    throw new k0(kVar, b0Var.q(), b0Var.getResponseHeaders(), b0Var.k(), e);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                t0.m(iVar);
                                throw th;
                            }
                        }
                    } catch (c6.u e3) {
                        e = e3;
                        kVar = kVarA;
                        iVar = iVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        iVar = iVar2;
                        t0.m(iVar);
                        throw th;
                    }
                } catch (c6.u e4) {
                    e = e4;
                    iVar = iVar2;
                    kVar = kVarA;
                } catch (Throwable th4) {
                    th = th4;
                    iVar = iVar2;
                }
                kVarA = kVar;
            } catch (Exception e5) {
                e = e5;
                kVar = kVarA;
            }
        }
    }

    public static int b(Throwable th2, int i) {
        if (th2 instanceof MediaDrm.MediaDrmStateException) {
            return t0.c0(t0.d0(((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo()));
        }
        if (th2 instanceof MediaDrmResetException) {
            return 6006;
        }
        if ((th2 instanceof NotProvisionedException) || d(th2)) {
            return NodeType.E_TRAFFIC_UGC;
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
            return NodeType.E_TRAFFIC_UGC;
        }
        throw new IllegalArgumentException();
    }

    private static String c(c6.u uVar, int i) {
        Map map;
        List list;
        int i2 = uVar.d;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = uVar.f) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    public static boolean d(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean e(Throwable th2) {
        return Build.VERSION.SDK_INT == 34 && (th2 instanceof NoSuchMethodError) && th2.getMessage() != null && th2.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
