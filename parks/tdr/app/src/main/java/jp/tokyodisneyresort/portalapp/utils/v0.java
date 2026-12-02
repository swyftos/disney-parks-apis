package jp.tokyodisneyresort.portalapp.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PauseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\u000b\u0010\nR8\u0010\u0010\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00070\u0007 \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/v0;", "Landroid/os/Handler;", "<init>", "()V", "Lza/G;", "c", "a", "Landroid/os/Message;", "message", "handleMessage", "(Landroid/os/Message;)V", "b", "", "kotlin.jvm.PlatformType", "", "Ljava/util/List;", "messageQueue", "", "Z", "isResumed", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class v0 extends Handler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<Message> messageQueue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isResumed;

    public v0() {
        super(Looper.getMainLooper());
        this.messageQueue = Collections.synchronizedList(new ArrayList());
    }

    public final synchronized void a() {
        this.isResumed = false;
    }

    protected abstract void b(Message message);

    public final synchronized void c() {
        this.isResumed = true;
        while (this.messageQueue.size() > 0) {
            Message message = this.messageQueue.get(0);
            this.messageQueue.remove(0);
            sendMessage(message);
        }
    }

    @Override // android.os.Handler
    public synchronized void handleMessage(Message message) {
        try {
            C1346t.f(message, "message");
            if (this.isResumed) {
                b(message);
            } else {
                Message message2 = new Message();
                message2.copyFrom(message);
                this.messageQueue.add(message2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
