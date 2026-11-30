package y60;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.CacheEvict;
import com.disney.wdpro.reservations_linking_ui.model.i;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public interface a extends CacheContextModifier<a> {
    i a(String str, String str2) throws IOException;

    @CacheEvict(regions = {"ticketsAndPasses_reservations", "MyPlans"})
    boolean c(String str, String str2, String str3, String str4, Map<String, String> map) throws IOException;

    @CacheEvict(regions = {"ticketsAndPasses_reservations", "MyPlans"})
    boolean e(String str, String str2, String str3, String str4) throws IOException;

    com.disney.wdpro.reservations_linking_ui.model.f g(String str, String str2) throws IOException;
}
