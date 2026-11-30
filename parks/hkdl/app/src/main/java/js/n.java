package js;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface n {
    @Cacheable
    dp.g<WaitTimeInfo> a() throws IOException;

    dp.g<WaitTimeInfo> b(String... strArr);
}
