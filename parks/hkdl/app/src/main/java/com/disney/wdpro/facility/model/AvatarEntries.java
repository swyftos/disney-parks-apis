package com.disney.wdpro.facility.model;

import com.google.common.collect.u0;
import com.google.common.collect.v0;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class AvatarEntries {

    @SerializedName("entries")
    private List<Avatar> avatars;

    public AvatarEntries(List<Avatar> list) {
        List list2 = Collections.EMPTY_LIST;
        this.avatars = list;
    }

    private List<Avatar> filter(com.google.common.base.q<Avatar> qVar) {
        List<Avatar> list = this.avatars;
        return list == null ? u0.h() : u0.i(com.google.common.collect.q.b(list, qVar));
    }

    public List<Avatar> filterByAvatarMedia(final String str) {
        return filter(new com.google.common.base.q<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.2
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.getMedia() == null || !avatar.getMedia().keySet().contains(str)) ? false : true;
            }
        });
    }

    public Map<String, Avatar> filterByAvatarMediaAsMap(String str) {
        HashMap mapN = v0.n();
        List<Avatar> list = this.avatars;
        if (list != null && !list.isEmpty()) {
            for (Avatar avatar : this.avatars) {
                if (avatar != null && avatar.getMedia() != null) {
                    Iterator<Map.Entry<String, MobileThumbnailUrl>> it = avatar.getMedia().entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getKey().equals(str)) {
                            mapN.put(avatar.getId(), avatar);
                        }
                    }
                }
            }
        }
        return mapN;
    }

    public List<Avatar> filterDefaultEmptyAvatars() {
        return filter(new com.google.common.base.q<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.1
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.isDefault()) ? false : true;
            }
        });
    }

    public List<Avatar> getEntries() {
        return this.avatars;
    }
}
