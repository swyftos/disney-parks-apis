package com.squareup.picasso;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/park/monitor/j;", "speedTracker", "Lokhttp3/EventListener;", "b", "(Lcom/disney/wdpro/park/monitor/j;)Lokhttp3/EventListener;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class x {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/squareup/picasso/x$a", "Lokhttp3/EventListener;", "Lokhttp3/Call;", "call", Utils.Str.EMPTY_STRING, "callStart", "(Lokhttp3/Call;)V", "callEnd", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class a extends EventListener {
        final /* synthetic */ com.disney.wdpro.park.monitor.j a;

        a(com.disney.wdpro.park.monitor.j jVar) {
            this.a = jVar;
        }

        public void callEnd(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            super.callEnd(call);
            this.a.j();
        }

        public void callStart(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            super.callStart(call);
            this.a.i(com.disney.wdpro.park.monitor.d.IMAGE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventListener b(com.disney.wdpro.park.monitor.j jVar) {
        return new a(jVar);
    }
}
