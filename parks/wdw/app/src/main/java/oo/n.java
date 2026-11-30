package oo;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface n {
    @Cacheable
    com.disney.wdpro.dash.g<WaitTimeInfo> a() throws IOException;

    com.disney.wdpro.dash.g<WaitTimeInfo> b(String... strArr);

    default com.disney.wdpro.dash.g<WaitTimeInfo> c(String... strArr) {
        return null;
    }
}
