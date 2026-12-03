package p112x;

import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.Set;
import p098u.C1395p;

/* JADX INFO: renamed from: x.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface InterfaceC1462x {

    /* JADX INFO: renamed from: x.x$a */
    /* JADX INFO: compiled from: CameraFactory.java */
    public interface a {
        InterfaceC1462x a(Context context, F f5, C1395p c1395p, long j5) throws InitializationException;
    }

    InterfaceC1464z a(String str) throws CameraUnavailableException;

    Set<String> b();

    Object c();

    p103v.a d();
}
