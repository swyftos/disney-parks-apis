package y60;

import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import java.io.IOException;

/* JADX INFO: loaded from: classes26.dex */
public interface d extends CacheContextModifier<d> {
    @Cacheable
    Profile getProfile() throws IOException;
}
