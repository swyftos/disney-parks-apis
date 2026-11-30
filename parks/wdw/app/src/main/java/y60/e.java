package y60;

import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.friendsservices.model.ContactInfo;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.disney.wdpro.service.util.URLUtils;
import com.google.common.collect.t1;
import java.io.IOException;
import java.util.HashMap;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes26.dex */
public class e implements d {
    private final AuthenticationManager authenticationManager;
    private final z60.a environment;
    private final x httpApiClient;

    @Inject
    public e(x xVar, z60.a aVar, AuthenticationManager authenticationManager) {
        this.httpApiClient = xVar;
        this.environment = aVar;
        this.authenticationManager = authenticationManager;
    }

    private Avatar r(com.disney.wdpro.service.model.Avatar avatar) {
        HashMap mapT = t1.t();
        String imageAvatar = avatar.getImageAvatar();
        Avatar.AvatarMedia avatarMedia = Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE;
        mapT.put(avatarMedia.getKey(), new MobileThumbnailUrl(imageAvatar, avatarMedia.getKey(), ""));
        return new Avatar(avatar.getId(), avatar.getName(), mapT);
    }

    @Override // y60.d
    public Profile getProfile() throws IOException {
        h.a aVar = new h.a();
        aVar.a().registerTypeAdapter(ContactInfo.class, new ContactInfo.ContactInfoDeserializer());
        Profile profile = (Profile) this.httpApiClient.c(String.format("%s/guest/id;swid=%s/profile", this.environment.getGamAssemblyServiceUrl(), URLUtils.urlEncode(this.authenticationManager.getUserSwid())), Profile.class).b().y(aVar).i().c();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null && userMinimumProfile.getAvatar() != null) {
            profile.setAvatar(r(userMinimumProfile.getAvatar()));
        }
        return profile;
    }

    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public d noCache() {
        return null;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public d preload() {
        return null;
    }
}
