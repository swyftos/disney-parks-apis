package com.disney.wdpro.service.dto;

import com.google.common.collect.v0;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class DineOfferConflictsDTO implements Serializable {
    private static final long serialVersionUID = 1;
    private Map<String, ItineraryDTO.AssetDTO> assets;
    private boolean conflict;
    private List<DineConflictItemsDTO> conflictItems = Collections.EMPTY_LIST;
    private Map<String, LinkDTO> links = v0.n();

    public static class DineConflictItemsDTO implements Serializable {
        private static final long serialVersionUID = 1;
        private boolean cancelEligible;
        private ItineraryDTO.ItemDTO conflictItem;
        private boolean isOwner;
        private boolean modifyEligible;
        private String ownerSwid;

        public ItineraryDTO.ItemDTO getConflictItem() {
            return this.conflictItem;
        }

        public String getOwnerSwid() {
            return this.ownerSwid;
        }

        public boolean isCancelEligible() {
            return this.cancelEligible;
        }

        public boolean isModifyEligible() {
            return this.modifyEligible;
        }

        public boolean isOwner() {
            return this.isOwner;
        }
    }

    public Map<String, ItineraryDTO.AssetDTO> getAssets() {
        return this.assets;
    }

    public List<DineConflictItemsDTO> getConflictItems() {
        return this.conflictItems;
    }

    public Map<String, LinkDTO> getLinks() {
        return this.links;
    }

    public boolean isConflict() {
        return this.conflict;
    }
}
