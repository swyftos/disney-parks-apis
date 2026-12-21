package com.go.disney.disneycruise.onboard.util;

import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.cache.VoyageShipData;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ShipImageUtils {
    private static final String ADVENTURE_SHIP = "adventure";
    private static final String DESTINY_SHIP = "destiny";
    private static final String DREAM_SHIP = "dream";
    private static final String FANTASY_SHIP = "fantasy";
    private static final String MAGIC_SHIP = "magic";
    private static final String TREASURE_SHIP = "treasure";
    private static final String WISH_SHIP = "wish";
    private static final String WONDER_SHIP = "wonder";
    private final VoyageShipData voyageShipData;

    public ShipImageUtils(VoyageShipData voyageShipData) {
        this.voyageShipData = voyageShipData;
    }

    public int getPlaceHolderImageIdForShip() {
        return resolveShipPlaceholderImage(this.voyageShipData.getShipName());
    }

    public static int resolveShipPlaceholderImage(String shipName) {
        if (FANTASY_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.fantasy_placeholder;
        }
        if (WONDER_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.wonder_placeholder;
        }
        if (DREAM_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.dream_placeholder;
        }
        if (MAGIC_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.magic_placeholder;
        }
        if (WISH_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.wish_placeholder;
        }
        if (TREASURE_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.treasure_placeholder;
        }
        if (ADVENTURE_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.adventure_placeholder;
        }
        if (DESTINY_SHIP.equalsIgnoreCase(shipName)) {
            return R$drawable.destiny_placeholder;
        }
        return R$drawable.image_not_available_hero;
    }
}
