package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class BlockOutLocationDTO {
    private List<BlockOutDTO> blockouts;
    private String id;

    public String getId() {
        return this.id;
    }

    public List<BlockOutDTO> getBlockouts() {
        return this.blockouts;
    }

    public static class BlockOutDTO {
        private List<String> date;
        private String type;

        public String getType() {
            return this.type;
        }

        public List<String> getDates() {
            return this.date;
        }
    }
}
