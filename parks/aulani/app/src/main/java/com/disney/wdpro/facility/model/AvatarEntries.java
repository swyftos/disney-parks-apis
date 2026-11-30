package com.disney.wdpro.facility.model;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AvatarEntries {

    @SerializedName("entries")
    private List<Avatar> avatars;

    public AvatarEntries(List<Avatar> list) {
        Collections.emptyList();
        this.avatars = list;
    }

    public List<Avatar> getEntries() {
        return this.avatars;
    }

    private List<Avatar> filter(Predicate<Avatar> predicate) {
        List<Avatar> list = this.avatars;
        if (list == null) {
            return Lists.newArrayList();
        }
        return Lists.newArrayList(Collections2.filter(list, predicate));
    }

    public List<Avatar> filterDefaultEmptyAvatars() {
        return filter(new Predicate<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.1
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.isDefault()) ? false : true;
            }
        });
    }

    public List<Avatar> filterByAvatarMedia(final String str) {
        return filter(new Predicate<Avatar>() { // from class: com.disney.wdpro.facility.model.AvatarEntries.2
            public boolean apply(Avatar avatar) {
                return (avatar == null || avatar.getMedia() == null || !avatar.getMedia().keySet().contains(str)) ? false : true;
            }
        });
    }

    public Map<String, Avatar> filterByAvatarMediaAsMap(String str) {
        HashMap mapNewHashMap = Maps.newHashMap();
        List<Avatar> list = this.avatars;
        if (list != null && !list.isEmpty()) {
            for (Avatar avatar : this.avatars) {
                if (avatar != null && avatar.getMedia() != null) {
                    Iterator<Map.Entry<String, MobileThumbnailUrl>> it = avatar.getMedia().entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getKey().equals(str)) {
                            mapNewHashMap.put(avatar.getId(), avatar);
                        }
                    }
                }
            }
        }
        return mapNewHashMap;
    }
}
