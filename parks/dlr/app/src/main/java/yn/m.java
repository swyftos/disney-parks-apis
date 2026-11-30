package yn;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public interface m {
    @Cacheable
    com.disney.wdpro.dash.g<WaitTimeInfo> a() throws IOException;

    com.disney.wdpro.dash.g<WaitTimeInfo> b(String... strArr);
}
