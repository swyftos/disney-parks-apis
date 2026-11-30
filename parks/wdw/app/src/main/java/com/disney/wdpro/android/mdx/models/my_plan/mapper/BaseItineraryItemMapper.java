package com.disney.wdpro.android.mdx.models.my_plan.mapper;

import android.text.TextUtils;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItem;
import com.disney.wdpro.android.mdx.models.my_plan.ItineraryItemsDTO;
import com.disney.wdpro.facility.model.Avatar;
import com.disney.wdpro.facility.model.MobileThumbnailUrl;
import com.disney.wdpro.friendsservices.model.Friend;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class BaseItineraryItemMapper {
    private static final String OWNNER = "OWNER";
    private static final String SELF_LINK = "self";
    private static final String XID_TYPE = ";type=xid";
    private Map<String, ItineraryItemsDTO.Asset> assets;
    private Map<String, ItineraryItemsDTO.Friend> friends;
    private Map<String, ItineraryItemsDTO.Profile> profiles;

    public BaseItineraryItemMapper(Map<String, ItineraryItemsDTO.Friend> map, Map<String, ItineraryItemsDTO.Profile> map2, Map<String, ItineraryItemsDTO.Asset> map3) {
        this.friends = map;
        this.profiles = map2;
        this.assets = map3;
    }

    private boolean doesProfileExist(ItineraryItemsDTO.Guest guest) {
        Map<String, ItineraryItemsDTO.Profile> map;
        return (guest == null || TextUtils.isEmpty(guest.id) || (map = this.profiles) == null || !map.containsKey(guest.id)) ? false : true;
    }

    private String findSelfLink(Map<String, ItineraryItemsDTO.Link> map) {
        return (map == null || map.get("self") == null) ? "" : map.get("self").href;
    }

    private boolean isOwnerOnly(ItineraryItemsDTO.Guest guest) {
        List<String> list = guest.roles;
        return list != null && list.size() == 1 && list.get(0).equals(OWNNER);
    }

    private Friend mapGuest(ItineraryItemsDTO.Guest guest) {
        if (!doesProfileExist(guest) || isOwnerOnly(guest)) {
            return null;
        }
        Friend friend = new Friend();
        ItineraryItemsDTO.Profile profile = this.profiles.get(guest.id);
        ItineraryItemsDTO.Name name = profile.name;
        if (name != null) {
            friend.setFirstName(name.firstName);
            friend.setLastName(profile.name.lastName);
        }
        friend.setAge(profile.age);
        friend.setSwid(profile.swid);
        friend.setXid(createXid(profile.id));
        friend.setGuestType(profile.type);
        friend.setRedemptionsAllowed(guest.redemptionsAllowed);
        friend.setRedemptionsRemaining(guest.redemptionsRemaining);
        friend.setRoles(guest.roles);
        ItineraryItemsDTO.Friend friend2 = this.friends.get(profile.id);
        if (friend2 != null) {
            friend.setGroupClassification(friend2.groupClassificationCode);
            friend.setAccessClassification(friend2.accessClassificationCode);
        }
        HashMap mapT = t1.t();
        MobileThumbnailUrl mobileThumbnailUrlMapGuestMedia = mapGuestMedia(profile.avatarId);
        if (mobileThumbnailUrlMapGuestMedia != null) {
            mapT.put(Avatar.AvatarMedia.AVATAR_MOBILE_SQUARE.toString(), mobileThumbnailUrlMapGuestMedia);
        }
        friend.setAvatar(new Avatar(profile.avatarId, "", mapT));
        return friend;
    }

    private MobileThumbnailUrl mapGuestMedia(String str) {
        Map<String, ItineraryItemsDTO.Media> map;
        ItineraryItemsDTO.Media media;
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(str);
        if (assetFindAsset == null || (map = assetFindAsset.media) == null || (media = map.get("small")) == null) {
            return null;
        }
        return new MobileThumbnailUrl(media.url, media.type, "");
    }

    protected final String createXid(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace(XID_TYPE, "");
    }

    protected final ItineraryItemsDTO.Asset findAsset(String str) {
        Map<String, ItineraryItemsDTO.Asset> map;
        if (TextUtils.isEmpty(str) || (map = this.assets) == null) {
            return null;
        }
        return map.get(str);
    }

    protected final String findLandFromAssets(String str) {
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(str);
        return assetFindAsset != null ? findNameFromAssets(assetFindAsset.land) : "";
    }

    protected final String findLocationFromAssets(String str) {
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(str);
        return assetFindAsset != null ? findNameFromAssets(assetFindAsset.location) : "";
    }

    protected final String findNameFromAssets(String str) {
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(str);
        return assetFindAsset != null ? assetFindAsset.name : "";
    }

    protected final void mapCommon(ItineraryItem itineraryItem, ItineraryItemsDTO.Item item) {
        s.s(itineraryItem);
        s.s(item);
        itineraryItem.setId(item.id);
        itineraryItem.setManageable(item.manageable);
        String str = item.ownerId;
        if (str != null) {
            itineraryItem.setOwnerId(createXid(str));
        }
        itineraryItem.setStartDateTime(item.startDateTime);
        itineraryItem.setEndDateTime(item.endDateTime);
        itineraryItem.setFacilityId(item.facility);
        itineraryItem.setGuests(mapGuests(item.guests));
        itineraryItem.setName(findNameFromAssets(item.asset));
        itineraryItem.setLocation(findLocationFromAssets(item.facility));
        itineraryItem.setSelfLink(findSelfLink(item.links));
        ItineraryItemsDTO.Asset assetFindAsset = findAsset(item.asset);
        if (assetFindAsset != null) {
            itineraryItem.setLandId(assetFindAsset.land);
            itineraryItem.setLocationId(assetFindAsset.location);
        }
        itineraryItem.setLand(findLandFromAssets(item.asset));
    }

    protected final List<Friend> mapGuests(List<ItineraryItemsDTO.Guest> list) {
        ArrayList arrayListI = q1.i();
        if (list != null) {
            Iterator<ItineraryItemsDTO.Guest> it = list.iterator();
            while (it.hasNext()) {
                Friend friendMapGuest = mapGuest(it.next());
                if (friendMapGuest != null && !arrayListI.contains(friendMapGuest)) {
                    arrayListI.add(friendMapGuest);
                }
            }
        }
        return arrayListI;
    }
}
