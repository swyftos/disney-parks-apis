package com.disney.wdpro.facility.model;

import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class AvatarEntries {

    @SerializedName("entries")
    private List<Avatar> avatars;

    public AvatarEntries(List<Avatar> list) {
        List list2 = Collections.EMPTY_LIST;
        this.avatars = list;
    }

    private List<Avatar> filter(com.google.common.base.t<Avatar> tVar) {
        List<Avatar> list = this.avatars;
        return list == null ? n1.i() : n1.j(com.google.common.collect.s.b(list, tVar));
    }

    public List<Avatar> filterByAvatarMedia(final String str) {
        return filter(new com.google.common.base.t<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.2
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.getMedia() == null || !avatar.getMedia().keySet().contains(str)) ? false : true;
            }
        });
    }

    public Map<String, Avatar> filterByAvatarMediaAsMap(String str) {
        HashMap mapT = q1.t();
        List<Avatar> list = this.avatars;
        if (list != null && !list.isEmpty()) {
            for (Avatar avatar : this.avatars) {
                if (avatar != null && avatar.getMedia() != null) {
                    Iterator<Map.Entry<String, MobileThumbnailUrl>> it = avatar.getMedia().entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getKey().equals(str)) {
                            mapT.put(avatar.getId(), avatar);
                        }
                    }
                }
            }
        }
        return mapT;
    }

    public List<Avatar> filterDefaultEmptyAvatars() {
        return filter(new com.google.common.base.t<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.1
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.isDefault()) ? false : true;
            }
        });
    }

    public List<Avatar> getEntries() {
        return this.avatars;
    }
}
