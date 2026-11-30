package com.squareup.picasso;

import com.disney.wdpro.park.monitor.d;
import com.disney.wdpro.park.monitor.j;
import com.snap.camerakit.internal.n36;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "Lokhttp3/EventListener;", "eventListener", "(Lcom/disney/wdpro/park/monitor/j;)Lokhttp3/EventListener;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class PicassoDownloaderKt {
    public static final /* synthetic */ EventListener access$eventListener(j jVar) {
        return eventListener(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener eventListener(final j jVar) {
        return new EventListener() { // from class: com.squareup.picasso.PicassoDownloaderKt.eventListener.1
            public void callEnd(Call call) {
                Intrinsics.checkNotNullParameter(call, "call");
                super.callEnd(call);
                jVar.j();
            }

            public void callStart(Call call) {
                Intrinsics.checkNotNullParameter(call, "call");
                super.callStart(call);
                jVar.i(d.IMAGE);
            }
        };
    }
}
