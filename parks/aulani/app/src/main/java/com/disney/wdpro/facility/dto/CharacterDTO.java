package com.disney.wdpro.facility.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class CharacterDTO {
    List<Entry> entries;

    public static class CharacterLarge extends MediaUrl {
    }

    public static class CharacterSmall extends MediaUrl {
    }

    public static class FinderDetailMobileHero extends MediaUrl {
    }

    public static class FinderListMobileQuare extends MediaUrl {
    }

    public List<Entry> getEntries() {
        return this.entries;
    }

    public static class Entry {
        private List<CharacterAppearance> appearances;
        private List<Descriptions> descriptions;
        private String id;
        private Media media;
        private String name;

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public List<Descriptions> getDescriptions() {
            return this.descriptions;
        }

        public Media getMedia() {
            return this.media;
        }

        public List<CharacterAppearance> getAppearances() {
            return this.appearances;
        }
    }

    public static class CharacterAppearance {
        private String endTime;
        private List<Location> locations;
        private String startTime;

        public String getStartTime() {
            return this.startTime;
        }

        public String getEndTime() {
            return this.endTime;
        }

        public List<Location> getLocations() {
            return this.locations;
        }
    }

    public static class Location {
        private List<Ancestors> ancestors;
        private Coordinates coordinates;
        private String name;

        public Coordinates getCoordinates() {
            return this.coordinates;
        }

        public String getName() {
            return this.name;
        }

        public List<Ancestors> getAncestors() {
            return this.ancestors;
        }
    }

    public static class Ancestors {
        private String id;
        private String type;

        public String getId() {
            return this.id;
        }

        public String getType() {
            return this.type;
        }
    }

    public static class Coordinates {

        @SerializedName("Guest Entrance")
        private GuestEntrance guestEntrance;

        public GuestEntrance getGuestEntrance() {
            return this.guestEntrance;
        }
    }

    public static class GuestEntrance {
        private Gps gps;

        public Gps getGps() {
            return this.gps;
        }
    }

    public static class Gps {
        private double latitude;
        private double longitude;

        public double getLatitude() {
            return this.latitude;
        }

        public double getLongitude() {
            return this.longitude;
        }
    }

    public static class Descriptions {
        private String text;
        private String type;

        public String getText() {
            return this.text;
        }

        public String getType() {
            return this.type;
        }
    }

    public static class Media {
        private CharacterLarge characterLarge;
        private CharacterSmall characterSmall;
        private FinderDetailMobileHero finderDetailMobileHero;
        private FinderListMobileQuare finderListMobileSquare;

        public FinderListMobileQuare getFinderListMobileSquare() {
            return this.finderListMobileSquare;
        }

        public FinderDetailMobileHero getFinderDetailMobileHero() {
            return this.finderDetailMobileHero;
        }

        public CharacterLarge getCharacterLarge() {
            return this.characterLarge;
        }

        public CharacterSmall getCharacterSmall() {
            return this.characterSmall;
        }
    }

    public static class MediaUrl {
        private String url;

        public String getUrl() {
            return this.url;
        }
    }
}
