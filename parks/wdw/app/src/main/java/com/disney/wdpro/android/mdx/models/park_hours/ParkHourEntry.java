package com.disney.wdpro.android.mdx.models.park_hours;

import gp.a0;
import vk.c;
import vk.e;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum ParkHourEntry implements a0 {
    MAGIC_KINGDOM("80007944;entityType=theme-park", k.icon_magic_kingdom, k.park_hours_magic_kingdom, e.magickingdom_color, e.magickingdom_outline, c.magickingdom_tab_indicator_color),
    EPCOT("80007838;entityType=theme-park", k.icon_epcot, k.park_hours_epcot, e.epcot_color, e.epcot_outline, c.epcot_tab_indicator_color),
    HOLLYWOOD_STUDIOS("80007998;entityType=theme-park", k.icon_hollywood_studios, k.park_hours_hollywood_studios, e.hollywood_color, e.hollywood_outline, c.hollywood_tab_indicator_color),
    ANIMAL_KINGDOM("80007823;entityType=theme-park", k.icon_animal_kingdom, k.park_hours_animal_kingdom, e.animalkingdom_color, e.animalkingdom_outline, c.animalkingdom_tab_indicator_color),
    TYPHOON_LAGOON("80007981;entityType=water-park", k.icon_typhoon_lagoon, k.park_hours_typhoon_lagoon),
    BLIZZARD_BEACH("80007834;entityType=water-park", k.icon_blizzard_beach, k.park_hours_blizzard_beach),
    BOARDWALK("80008259;entityType=Entertainment-Venue", k.icon_disney_boardwalk, k.park_hours_board_walk),
    ESPN_SPORTS_COMPLEX("80008033;entityType=Entertainment-Venue", k.icon_espn_wide_world_sports, k.park_hours_espn),
    DISNEY_SPRINGS("10460;entityType=Entertainment-Venue", k.icon_disney_springs, k.park_hours_disney_springs);

    private String facilityId;
    private int iconId;
    private int nameResourceId;
    private int selectedTodaysInfoIcon;
    private int todaysInfoTabIndicatorColor;
    private int unselectedTodaysInfoIcon;

    ParkHourEntry(String str, int i, int i2, int i3, int i4, int i5) {
        this.facilityId = str;
        this.iconId = i;
        this.nameResourceId = i2;
        this.selectedTodaysInfoIcon = i3;
        this.unselectedTodaysInfoIcon = i4;
        this.todaysInfoTabIndicatorColor = i5;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getIconResourceId() {
        return this.iconId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }

    public int getSelectedTodaysInfoIcon() {
        return this.selectedTodaysInfoIcon;
    }

    public int getTodaysInfoTabIndicatorColor() {
        return this.todaysInfoTabIndicatorColor;
    }

    public int getUnselectedTodaysInfoIcon() {
        return this.unselectedTodaysInfoIcon;
    }

    ParkHourEntry(String str, int i, int i2) {
        this(str, i, i2, -1, -1, -1);
    }
}
