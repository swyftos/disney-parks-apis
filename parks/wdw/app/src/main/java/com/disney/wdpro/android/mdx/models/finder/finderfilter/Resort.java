package com.disney.wdpro.android.mdx.models.finder.finderfilter;

import gp.b0;
import vk.k;

/* JADX INFO: loaded from: classes33.dex */
public enum Resort implements b0 {
    BAYLAKE_TOWER(k.bay_lake_tower, "1;entityType=resort"),
    COPPER_CREEK(k.copper_creek_cabins_villas, "18390992;entityType=resort"),
    ALL_STAR_MOVIES(k.all_star_movies_resort, "80010402;entityType=resort"),
    ALL_STAR_MUSIC(k.all_star_music_resort, "80010400;entityType=resort"),
    ALL_STAR_SPORTS(k.all_star_sports_resort, "80010401;entityType=resort"),
    ANIMAL_KINGDOM_LODGE(k.animal_kingdom_lodge, "80010395;entityType=resort"),
    ANIMAL_KINGDOM_VILLAS_JAMBO(k.animal_kingdom_villas_jambo_house, "5;entityType=resort"),
    ANIMAL_KINGDOM_VILLAS_KIDANI(k.animal_kingdom_villas_kidani_village, "273239;entityType=resort"),
    ART_OF_ANIMATION(k.art_animation_resort, "80010404;entityType=resort"),
    BEACH_CLUB_RESORT(k.beach_club_resort, "80010389;entityType=resort"),
    BEACH_CLUB_VILLAS(k.beach_club_villas, "80010407;entityType=resort"),
    BOARDWALK_INN(k.boardwalk_inn, "80010386;entityType=resort"),
    BOARDWALK_VILLAS(k.boardwalk_villas, "80010391;entityType=resort"),
    CARIBBEAN_BEACH_RESORT(k.caribbean_beach_resort, "80010399;entityType=resort"),
    CORONADO_SPRINGS_RESORT(k.coronado_springs_resort, "80010396;entityType=resort"),
    CONTEMPORARY_RESORT(k.contemporary_resort, "80010385;entityType=resort"),
    GRAND_FLORIDIAN_RESORT(k.grand_floridian_resort_spa, "80010384;entityType=resort"),
    OLD_KEY_WEST_RESORT(k.old_key_west_resort, "80010387;entityType=resort"),
    POP_CENTURY(k.pop_century_resort, "80010403;entityType=resort"),
    POLYNESIAN_VILLAGE_RESORT(k.polynesian_village_resort, "80010388;entityType=resort"),
    POLYNESIAN_VILLAGE_BUNGALOWS(k.polynesian_villas_bungalows, "17797842;entityType=resort"),
    PORT_ORLEANS_FRENCH_QUARTER(k.port_orleans_resort_french_quarter, "80010398;entityType=resort"),
    PORT_ORLEANS_RIVERSIDE(k.port_orleans_resort_riverside, "80010397;entityType=resort"),
    SARATOGA_SPRINGS_RESORT(k.saratoga_springs_resort_spa, "80010383;entityType=resort"),
    RIVIERA_RESORT(k.wdw_riviera_resort, "18995875;entityType=resort"),
    WILDERNESS_LODGE(k.wilderness_lodge, "80010394;entityType=resort"),
    YACHT_CLUB_RESORT(k.yacht_club_resort, "80010390;entityType=resort"),
    WILDERNESS_RESORT_CABINS(k.cabins_fort_wilderness, "80010408;entityType=resort"),
    WILDERNESS_RESORT_CAMPSITE(k.campsites_fort_wilderness, "80010392;entityType=resort"),
    WILDERNESS_VILLAS(k.villas_wilderness_logde, "80010393;entityType=resort"),
    GRAND_FLORIDIAN_VILLAS(k.villas_grand_floridian_resort_spa, "16491822;entityType=resort"),
    DOLPHIN_RESORT(k.wdw_dolphin_hotel, "80069788;entityType=resort"),
    SWAN_RESORT(k.wdw_swan_hotel, "80069789;entityType=resort");

    private String facilityId;
    private int nameResourceId;

    Resort(int i, String str) {
        this.nameResourceId = i;
        this.facilityId = str;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public int getNameResourceId() {
        return this.nameResourceId;
    }
}
