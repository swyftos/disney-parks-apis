package p300x;

import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.Set;
import p261u.C5144p;

/* JADX INFO: renamed from: x.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface InterfaceC5675x {

    /* JADX INFO: renamed from: x.x$a */
    /* JADX INFO: compiled from: CameraFactory.java */
    public interface a {
        InterfaceC5675x a(Context context, F f10, C5144p c5144p, long j10) throws InitializationException;
    }

    InterfaceC5677z a(String str) throws CameraUnavailableException;

    Set<String> b();

    Object c();

    p274v.a d();
}
